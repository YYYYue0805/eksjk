package com.eksjk.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 实验室组合项目字典
 * <p>对应数据库表 lab_panel_item，定义各组合检查包含的标准项目</p>
 *
 * @author eksjk
 */
@Data
@TableName("lab_panel_item")
public class LabPanelItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 组合编码：BLOOD/URINE/LIVER/THYROID/HEPB */
    private String panelCode;

    /** 项目编码 */
    private String itemCode;

    /** 项目名称 */
    private String itemName;

    /** 单位 */
    private String unit;

    /** 参考区间 */
    private String refRange;

    /** 值类型：NUMERIC数值/QUALITATIVE定性/TEXT文本 */
    private String valueType;

    /** 排序号 */
    private Integer sortNo;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
