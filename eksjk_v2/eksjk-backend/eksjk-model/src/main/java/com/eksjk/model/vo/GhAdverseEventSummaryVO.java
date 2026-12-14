package com.eksjk.model.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * GH不良事件汇总 VO
 * <p>用于工作台「不良反应上报次数」下钻的全局分页列表，附带患者/医院/医生摘要</p>
 *
 * @author eksjk
 */
@Data
public class GhAdverseEventSummaryVO {

    /** 不良事件ID（Hashids编码） */
    private String id;

    /** 病例主表ID（Hashids编码） */
    private String patientId;

    /** 患者姓名 */
    private String patientName;

    /** 疾病分类编码（用于前端跳转对应病种详情） */
    private String disClass;

    /** 医院名称 */
    private String hospitalName;

    /** 录入医生 */
    private String doctorName;

    /** 发生时间 */
    private LocalDate occurrenceDate;

    /** 发生症状 */
    private String symptoms;

    /** 严重程度 */
    private String severity;

    /** GH关联性评价 */
    private String ghCausality;

    /** 上报（创建）时间 */
    private LocalDateTime createTime;
}
