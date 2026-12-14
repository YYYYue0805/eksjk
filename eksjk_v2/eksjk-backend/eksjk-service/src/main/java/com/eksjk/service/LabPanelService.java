package com.eksjk.service;

import com.eksjk.model.dto.LabPanelSaveDTO;
import com.eksjk.model.vo.LabPanelDetailVO;

/**
 * 实验室组合项目明细服务接口
 *
 * @author eksjk
 */
public interface LabPanelService {

    /**
     * 获取组合项目明细（按字典返回全部项目，未录入项为空）
     *
     * @param patientId 病例ID（Hashids编码）
     * @param followupId 随访ID（Hashids编码），空表示基线
     * @param panelCode 组合编码
     */
    LabPanelDetailVO getDetail(String patientId, String followupId, String panelCode);

    /**
     * 保存组合项目明细
     */
    void save(String panelCode, LabPanelSaveDTO saveDTO);
}
