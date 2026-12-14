package com.eksjk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.eksjk.common.exception.BusinessException;
import com.eksjk.common.util.HashidsUtil;
import com.eksjk.common.util.SecurityUtil;
import com.eksjk.mapper.LabPanelItemMapper;
import com.eksjk.mapper.LabPanelResultMapper;
import com.eksjk.mapper.PatientFollowUpMapper;
import com.eksjk.mapper.PatientMapper;
import com.eksjk.model.dto.LabPanelSaveDTO;
import com.eksjk.model.entity.LabPanelItem;
import com.eksjk.model.entity.LabPanelResult;
import com.eksjk.model.entity.Patient;
import com.eksjk.model.entity.PatientFollowUp;
import com.eksjk.model.vo.LabPanelDetailVO;
import com.eksjk.service.LabPanelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 实验室组合项目明细服务实现
 * <p>明细支持手工修改、添加自定义项目与删除标准项目（删除标记，不再展示）</p>
 *
 * @author eksjk
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LabPanelServiceImpl implements LabPanelService {

    private static final Map<String, String> PANEL_NAMES = Map.of(
            "BLOOD", "血常规",
            "URINE", "尿常规",
            "LIVER", "肝肾糖电解质",
            "THYROID", "甲状腺功能",
            "HEPB", "乙肝三系"
    );

    private final LabPanelItemMapper labPanelItemMapper;
    private final LabPanelResultMapper labPanelResultMapper;
    private final PatientMapper patientMapper;
    private final PatientFollowUpMapper followUpMapper;

    @Override
    public LabPanelDetailVO getDetail(String patientId, String followupId, String panelCode) {
        String code = normalizePanelCode(panelCode);
        Long patientDbId = HashidsUtil.decode(patientId);
        Long followupDbId = resolveFollowupId(patientDbId, followupId);

        List<LabPanelItem> defs = listDefs(code);
        List<LabPanelResult> results = labPanelResultMapper.selectList(
                new LambdaQueryWrapper<LabPanelResult>()
                        .eq(LabPanelResult::getPatientId, patientDbId)
                        .eq(LabPanelResult::getFollowupId, followupDbId)
                        .eq(LabPanelResult::getPanelCode, code));
        Map<String, LabPanelResult> resultMap = results.stream()
                .collect(Collectors.toMap(LabPanelResult::getItemCode, Function.identity(), (a, b) -> a));

        LabPanelDetailVO vo = new LabPanelDetailVO();
        vo.setPanelCode(code);
        vo.setPanelName(PANEL_NAMES.get(code));
        for (LabPanelResult result : results) {
            if (!isRemoved(result) && !StringUtils.hasText(vo.getCheckDate())
                    && StringUtils.hasText(result.getCheckDate())) {
                vo.setCheckDate(result.getCheckDate());
            }
        }

        // 标准项目：字典顺序，套用明细中的名称/单位/参考区间快照；已删除的不返回
        for (LabPanelItem def : defs) {
            LabPanelResult result = resultMap.remove(def.getItemCode());
            if (result != null && isRemoved(result)) {
                continue;
            }
            LabPanelDetailVO.Item item = new LabPanelDetailVO.Item();
            item.setItemCode(def.getItemCode());
            item.setItemName(pick(result == null ? null : result.getItemName(), def.getItemName()));
            item.setUnit(pick(result == null ? null : result.getUnit(), def.getUnit()));
            item.setRefRange(pick(result == null ? null : result.getRefRange(), def.getRefRange()));
            item.setValueType(pick(result == null ? null : result.getValueType(), def.getValueType()));
            item.setSortNo(result != null && result.getSortNo() != null ? result.getSortNo() : def.getSortNo());
            item.setCustom(false);
            if (result != null) {
                item.setResultValue(result.getResultValue());
                item.setResultFlag(result.getResultFlag());
            }
            vo.getItems().add(item);
        }

        // 自定义项目：字典之外的明细行
        resultMap.values().stream()
                .filter(result -> !isRemoved(result))
                .sorted(Comparator.comparing(result -> result.getSortNo() == null ? Integer.MAX_VALUE : result.getSortNo()))
                .forEach(result -> {
                    LabPanelDetailVO.Item item = new LabPanelDetailVO.Item();
                    item.setItemCode(result.getItemCode());
                    item.setItemName(result.getItemName());
                    item.setUnit(result.getUnit());
                    item.setRefRange(result.getRefRange());
                    item.setValueType(StringUtils.hasText(result.getValueType()) ? result.getValueType() : "NUMERIC");
                    item.setSortNo(result.getSortNo());
                    item.setResultValue(result.getResultValue());
                    item.setResultFlag(result.getResultFlag());
                    item.setCustom(true);
                    vo.getItems().add(item);
                });
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(String panelCode, LabPanelSaveDTO saveDTO) {
        String code = normalizePanelCode(panelCode);
        if (!StringUtils.hasText(saveDTO.getPatientId())) {
            throw new BusinessException("患者ID不能为空");
        }
        Long patientId = HashidsUtil.decode(saveDTO.getPatientId());
        Patient patient = patientMapper.selectById(patientId);
        if (patient == null || "0".equals(patient.getDelFlg())) {
            throw new BusinessException("关联的病例不存在");
        }
        Long followupId = resolveFollowupId(patientId, saveDTO.getFollowupId());

        List<LabPanelItem> defs = listDefs(code);
        Map<String, LabPanelItem> defMap = defs.stream()
                .collect(Collectors.toMap(LabPanelItem::getItemCode, Function.identity(), (a, b) -> a));

        String checkDate = saveDTO.getCheckDate() == null ? null : saveDTO.getCheckDate().trim();
        List<LabPanelSaveDTO.Item> items = saveDTO.getItems() == null ? List.of() : saveDTO.getItems();
        LocalDateTime now = LocalDateTime.now();
        int customSort = defs.size();
        long customSeq = 0;
        for (LabPanelSaveDTO.Item item : items) {
            String itemCode = item.getItemCode() == null ? "" : item.getItemCode().trim();
            LabPanelItem def = defMap.get(itemCode);
            boolean isDict = def != null;
            if (!isDict && itemCode.isEmpty()) {
                itemCode = "CUSTOM_" + System.currentTimeMillis() + "_" + (++customSeq);
            }
            LabPanelResult existing = labPanelResultMapper.selectOne(
                    new LambdaQueryWrapper<LabPanelResult>()
                            .eq(LabPanelResult::getPatientId, patientId)
                            .eq(LabPanelResult::getFollowupId, followupId)
                            .eq(LabPanelResult::getPanelCode, code)
                            .eq(LabPanelResult::getItemCode, itemCode));

            if (Boolean.TRUE.equals(item.getRemoved())) {
                if (isDict) {
                    // 标准项目：保留删除标记，不再展示
                    LabPanelResult row = existing != null ? existing : new LabPanelResult();
                    bindBase(row, patientId, followupId, code, itemCode, checkDate, now);
                    row.setItemName(def.getItemName());
                    row.setUnit(def.getUnit());
                    row.setRefRange(def.getRefRange());
                    row.setValueType(def.getValueType());
                    row.setSortNo(def.getSortNo());
                    row.setResultValue(null);
                    row.setResultFlag(null);
                    row.setRemoved(1);
                    saveRow(row, existing);
                } else if (existing != null) {
                    labPanelResultMapper.deleteById(existing.getId());
                }
                continue;
            }
            if (!isDict && !StringUtils.hasText(item.getItemName())) {
                // 自定义项目必须有名称
                continue;
            }

            String value = item.getResultValue() == null ? "" : item.getResultValue().trim();
            LabPanelResult row = existing != null ? existing : new LabPanelResult();
            bindBase(row, patientId, followupId, code, itemCode, checkDate, now);
            row.setItemName(StringUtils.hasText(item.getItemName())
                    ? item.getItemName().trim()
                    : (def != null ? def.getItemName() : itemCode));
            row.setUnit(StringUtils.hasText(item.getUnit())
                    ? item.getUnit().trim()
                    : (def != null ? def.getUnit() : null));
            row.setRefRange(StringUtils.hasText(item.getRefRange())
                    ? item.getRefRange().trim()
                    : (def != null ? def.getRefRange() : null));
            row.setValueType(def != null
                    ? def.getValueType()
                    : (StringUtils.hasText(item.getValueType()) ? item.getValueType() : "NUMERIC"));
            row.setSortNo(item.getSortNo() != null
                    ? item.getSortNo()
                    : (def != null ? def.getSortNo() : ++customSort));
            row.setResultValue(value.length() > 128 ? value.substring(0, 128) : value);
            row.setResultFlag(computeFlag(row.getValueType(), row.getRefRange(), row.getResultValue()));
            row.setRemoved(0);
            saveRow(row, existing);
        }
        log.info("保存实验室组合明细: panel={}, patientId={}, followupId={}, operator={}",
                code, patientId, followupId, SecurityUtil.getCurrentUsername());
    }

    private void bindBase(LabPanelResult row, Long patientId, Long followupId, String panelCode,
                          String itemCode, String checkDate, LocalDateTime now) {
        row.setPatientId(patientId);
        row.setFollowupId(followupId);
        row.setPanelCode(panelCode);
        row.setItemCode(itemCode);
        row.setSource("MANUAL");
        row.setCheckDate(checkDate);
        row.setUpdateTime(now);
    }

    private void saveRow(LabPanelResult row, LabPanelResult existing) {
        if (existing != null) {
            labPanelResultMapper.updateById(row);
        } else {
            row.setCreateTime(row.getUpdateTime());
            labPanelResultMapper.insert(row);
        }
    }

    private boolean isRemoved(LabPanelResult result) {
        return Integer.valueOf(1).equals(result.getRemoved());
    }

    private String pick(String override, String fallback) {
        return StringUtils.hasText(override) ? override : fallback;
    }

    private String normalizePanelCode(String panelCode) {
        if (!StringUtils.hasText(panelCode)) {
            throw new BusinessException("检查组合不能为空");
        }
        String code = panelCode.trim().toUpperCase();
        if (!PANEL_NAMES.containsKey(code)) {
            throw new BusinessException("未知的检查组合: " + panelCode);
        }
        return code;
    }

    private List<LabPanelItem> listDefs(String panelCode) {
        List<LabPanelItem> defs = labPanelItemMapper.selectList(
                new LambdaQueryWrapper<LabPanelItem>()
                        .eq(LabPanelItem::getPanelCode, panelCode)
                        .orderByAsc(LabPanelItem::getSortNo));
        if (defs.isEmpty()) {
            throw new BusinessException("检查组合字典未初始化: " + panelCode);
        }
        return defs;
    }

    /**
     * 随访ID：空表示基线（0）；非空时校验随访存在且属于该病例
     */
    private Long resolveFollowupId(Long patientId, String followupIdHash) {
        if (!StringUtils.hasText(followupIdHash)) {
            return 0L;
        }
        long followupId = HashidsUtil.decode(followupIdHash);
        PatientFollowUp followUp = followUpMapper.selectById(followupId);
        if (followUp == null || "0".equals(followUp.getDelFlg()) || !patientId.equals(followUp.getPatientId())) {
            throw new BusinessException("随访记录不存在或与病例不匹配");
        }
        return followupId;
    }

    /**
     * 数值型项目按参考区间（a-b）计算高低标识；定性/文本不自动判定
     */
    private String computeFlag(String valueType, String refRange, String value) {
        if (!"NUMERIC".equals(valueType) || !StringUtils.hasText(refRange) || !StringUtils.hasText(value)) {
            return null;
        }
        try {
            double num = Double.parseDouble(value);
            String[] parts = refRange.trim().split("-");
            if (parts.length == 2) {
                double low = Double.parseDouble(parts[0].trim());
                double high = Double.parseDouble(parts[1].trim());
                if (num < low) {
                    return "LOW";
                }
                if (num > high) {
                    return "HIGH";
                }
                return "NORMAL";
            }
        } catch (NumberFormatException ignored) {
        }
        return null;
    }
}
