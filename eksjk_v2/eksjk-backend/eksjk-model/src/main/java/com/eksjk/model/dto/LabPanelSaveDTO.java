package com.eksjk.model.dto;

import lombok.Data;

import java.util.List;

/**
 * 实验室组合项目明细保存 DTO
 *
 * @author eksjk
 */
@Data
public class LabPanelSaveDTO {

    /** 病例ID（Hashids编码） */
    private String patientId;

    /** 随访ID（Hashids编码），空表示基线 */
    private String followupId;

    /** 检查日期 */
    private String checkDate;

    /** 明细项 */
    private List<Item> items;

    @Data
    public static class Item {

        /** 项目编码（自定义项目由前端生成 CUSTOM_ 前缀） */
        private String itemCode;

        /** 项目名称（自定义项目必填；标准项目可修改） */
        private String itemName;

        /** 单位 */
        private String unit;

        /** 参考区间 */
        private String refRange;

        /** 值类型：NUMERIC/QUALITATIVE/TEXT（标准项目以字典为准） */
        private String valueType;

        /** 排序号 */
        private Integer sortNo;

        /** 结果值 */
        private String resultValue;

        /** 标记删除（标准项目隐藏、自定义项目物理删除） */
        private Boolean removed;
    }
}
