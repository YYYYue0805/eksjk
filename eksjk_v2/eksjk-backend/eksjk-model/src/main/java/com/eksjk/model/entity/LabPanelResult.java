package com.eksjk.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 实验室组合项目检查结果明细
 * <p>对应数据库表 lab_panel_result，followupId=0 表示基线检查</p>
 *
 * @author eksjk
 */
@Data
@TableName("lab_panel_result")
public class LabPanelResult implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 病例ID */
    private Long patientId;

    /** 随访ID，0 表示基线 */
    private Long followupId;

    /** 组合编码 */
    private String panelCode;

    /** 项目编码 */
    private String itemCode;

    /** 项目名称快照 */
    private String itemName;

    /** 单位快照 */
    private String unit;

    /** 参考区间快照 */
    private String refRange;

    /** 值类型：NUMERIC数值/QUALITATIVE定性/TEXT文本 */
    private String valueType;

    /** 排序号 */
    private Integer sortNo;

    /** 结果值 */
    private String resultValue;

    /** 结果标识：NORMAL/HIGH/LOW/ABNORMAL */
    private String resultFlag;

    /** 数据来源：MANUAL/OCR */
    private String source;

    /** 检查日期 */
    private String checkDate;

    /** 1=用户删除的标准项目（不再展示） */
    private Integer removed;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
