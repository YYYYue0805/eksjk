package com.eksjk.web.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.eksjk.common.result.R;
import com.eksjk.model.dto.LabPanelSaveDTO;
import com.eksjk.model.vo.LabPanelDetailVO;
import com.eksjk.service.LabPanelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 常规实验室检查组合项目明细 Controller
 *
 * @author eksjk
 */
@RestController
@RequestMapping("/api/lab-panels")
@RequiredArgsConstructor
@SaCheckLogin
public class LabPanelController {

    private final LabPanelService labPanelService;

    /**
     * 获取组合项目明细（未录入项按字典返回空值）
     */
    @GetMapping("/{panelCode}")
    public R<LabPanelDetailVO> detail(@PathVariable String panelCode,
                                      @RequestParam String patientId,
                                      @RequestParam(required = false) String followupId) {
        return R.ok(labPanelService.getDetail(patientId, followupId, panelCode));
    }

    /**
     * 保存组合项目明细（一期手工录入，后续供图文识别写入）
     */
    @PostMapping("/{panelCode}")
    public R<Void> save(@PathVariable String panelCode, @RequestBody LabPanelSaveDTO saveDTO) {
        labPanelService.save(panelCode, saveDTO);
        return R.ok();
    }
}
