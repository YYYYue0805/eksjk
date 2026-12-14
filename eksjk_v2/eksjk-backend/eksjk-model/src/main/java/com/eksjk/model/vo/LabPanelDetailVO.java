package com.eksjk.model.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 实验室组合项目明细 VO
 *
 * @author eksjk
 */
@Data
public class LabPanelDetailVO {

    /** 组合编码 */
    private String panelCode;

    /** 组合名称 */
    private String panelName;

    /** 检查日期 */
    private String checkDate;

    /** 明细项（按字典顺序返回，未录入的为空值） */
    private List<Item> items = new ArrayList<>();

    @Data
    public static class Item {

        private String itemCode;

        private String itemName;

        private String unit;

        private String refRange;

        /** NUMERIC数值/QUALITATIVE定性/TEXT文本 */
        private String valueType;

        private Integer sortNo;

        private String resultValue;

        private String resultFlag;

        /** 是否为自定义项目（不在字典中） */
        private Boolean custom;
    }
}
