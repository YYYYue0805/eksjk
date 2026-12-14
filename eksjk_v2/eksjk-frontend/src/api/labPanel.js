/**
 * 常规实验室检查组合项目明细 API
 */
import request from '@/utils/request'

/**
 * 获取组合项目明细
 * @param {string} panelCode - 组合编码：BLOOD/URINE/LIVER/THYROID/HEPB
 * @param {Object} params - { patientId, followupId }
 */
export function getLabPanelDetail(panelCode, params) {
  return request({
    url: `/api/lab-panels/${panelCode}`,
    method: 'get',
    params
  })
}

/**
 * 保存组合项目明细
 * @param {string} panelCode - 组合编码
 * @param {Object} data - { patientId, followupId, checkDate, items }
 */
export function saveLabPanelDetail(panelCode, data) {
  return request({
    url: `/api/lab-panels/${panelCode}`,
    method: 'post',
    data
  })
}
