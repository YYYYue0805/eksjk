<template>
  <div class="case-list">
    <PageHeader :title="pageTitle">
      <template #actions>
        <el-dropdown v-if="diseaseType === 'eltm'" @command="handleCreateByType">
          <el-button type="primary">
            <el-icon><Plus /></el-icon>新建病例<el-icon class="el-icon--right"><ArrowDown /></el-icon>
          </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item v-for="(item, key) in diseaseTypes" :key="key" :command="key">
                {{ item.name }}
              </el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
        <el-button v-else type="primary" @click="handleCreate">
          <el-icon><Plus /></el-icon>新建病例
        </el-button>
        <el-button @click="handleExport">
          <el-icon><Download /></el-icon>导出Excel
        </el-button>
        <el-button v-if="diseaseType === 'eltm'" type="success" @click="handleSync" :loading="syncing">
          <el-icon><Refresh /></el-icon>同步数据
        </el-button>
        <el-button v-if="diseaseType === 'eltm'" type="success" plain @click="handleConsentSync" :loading="consentSyncing">
          <el-icon><Document /></el-icon>同步知情同意书
        </el-button>
      </template>
    </PageHeader>

    <!-- 搜索区 -->
    <SearchForm :model="queryForm" @search="handleSearch" @reset="handleReset">
      <el-form-item label="病例编号">
        <el-input v-model="queryForm.caseNum" placeholder="请输入病例编号" clearable
                  @keyup.enter="handleSearch" />
      </el-form-item>
      <el-form-item label="姓名">
        <el-input v-model="queryForm.name" placeholder="请输入患者姓名" clearable
                  @keyup.enter="handleSearch" />
      </el-form-item>
      <el-form-item label="性别">
        <el-select v-model="queryForm.sex" placeholder="全部" clearable>
          <el-option label="男" value="1" />
          <el-option label="女" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="身高(cm)">
        <el-input v-model="queryForm.minHeight" placeholder="最小" clearable
                  style="width: 45%" @keyup.enter="handleSearch" />
        <el-input v-model="queryForm.maxHeight" placeholder="最大" clearable
                  style="width: 45%; margin-left: 4%" @keyup.enter="handleSearch" />
      </el-form-item>
      <el-form-item label="年龄(岁)">
        <el-input v-model="queryForm.minAge" placeholder="最小" clearable
                  style="width: 45%" @keyup.enter="handleSearch" />
        <el-input v-model="queryForm.maxAge" placeholder="最大" clearable
                  style="width: 45%; margin-left: 4%" @keyup.enter="handleSearch" />
      </el-form-item>
      <template #collapse>
        <el-form-item label="病历号">
          <el-input v-model="queryForm.medrecNum" placeholder="请输入病历号" clearable />
        </el-form-item>
        <el-form-item label="上传时间">
          <el-date-picker v-model="dateRange" type="daterange"
                          range-separator="至" start-placeholder="开始日期"
                          end-placeholder="结束日期" value-format="YYYY-MM-DD" />
        </el-form-item>
      </template>
    </SearchForm>

    <!-- 数据表格 -->
    <DataTable :data="tableData" :loading="loading" :total="total"
               :page-num="queryForm.pageNum" :page-size="queryForm.pageSize"
               @page-change="handlePageChange" @row-dblclick="handleView">
      <el-table-column type="selection" width="50" />
      <el-table-column v-if="diseaseType === 'eltm'" prop="disClassName" label="疾病类型" width="160" />
      <el-table-column prop="caseNum" label="病例编号" width="160" show-overflow-tooltip>
        <template #default="{ row }">
          <span>{{ row.caseNum }}</span>
          <el-tag v-if="row.auditStatus === 'draft'" type="info" size="small" style="margin-left: 6px">草稿</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="name" label="姓名" width="100" />
      <el-table-column prop="sexName" label="性别" width="70" align="center" />
      <el-table-column prop="age" label="年龄" width="80" />
      <el-table-column v-if="diseaseType !== 'eltm'" prop="medrecNum" label="病历号" width="130" show-overflow-tooltip />
      <el-table-column prop="height" label="身高(cm)" width="90" align="center" />
      <el-table-column prop="weight" label="体重(kg)" width="90" align="center" />
      <el-table-column prop="bmi" label="BMI" width="80" align="center" />
      <el-table-column v-if="diseaseType !== 'eltm'" prop="chiCom" label="主诉" min-width="150" show-overflow-tooltip />
      <el-table-column label="ICD" width="200" show-overflow-tooltip>
        <template #default="{ row }">
          {{ row.icd || '' }}
        </template>
      </el-table-column>
      <el-table-column v-if="diseaseType === 'eltm'" prop="auditStatus" label="基线审核状态" width="120" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.auditStatus === 'released'" type="success" size="small">已发放</el-tag>
          <el-tag v-else-if="row.auditStatus === 'pending_review'" type="warning" size="small">待审核</el-tag>
          <el-tag v-else-if="row.auditStatus === 'pending_release'" type="primary" size="small">待发放</el-tag>
          <el-tag v-else-if="row.auditStatus === 'rejected'" type="danger" size="small">已驳回</el-tag>
          <el-tag v-else-if="row.auditStatus === 'draft'" type="info" size="small">草稿</el-tag>
          <el-tag v-else-if="row.auditStatus === 'pending_upload'" type="info" size="small">未上传</el-tag>
          <span v-else style="color: #909399">未知</span>
        </template>
      </el-table-column>
      <el-table-column v-if="diseaseType === 'eltm'" prop="followUpAuditStatus" label="随访审核状态" width="120" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.followUpAuditStatus === 'released'" type="success" size="small">已发放</el-tag>
          <el-tag v-else-if="row.followUpAuditStatus === 'pending_review'" type="warning" size="small">待审核</el-tag>
          <el-tag v-else-if="row.followUpAuditStatus === 'pending_release'" type="primary" size="small">待发放</el-tag>
          <el-tag v-else-if="row.followUpAuditStatus === 'rejected'" type="danger" size="small">已驳回</el-tag>
          <span v-else style="color: #909399">暂无随访</span>
        </template>
      </el-table-column>
      <el-table-column prop="impPer" label="导入人员" width="100" />
      <el-table-column prop="cTime" label="上传时间" width="170">
        <template #default="{ row }">
          {{ formatDate(row.cTime) }}
        </template>
      </el-table-column>
      <el-table-column label="知情同意书" width="100" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.informedConsentStatus === 'signed'" type="success" size="small">已签署</el-tag>
          <span v-else style="color:#c0c4cc">未签署</span>
        </template>
      </el-table-column>
      <el-table-column prop="doctorName" label="医生" width="100" show-overflow-tooltip />
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" size="small" @click="handleView(row)">
            查看
          </el-button>
          <el-button v-if="row.auditStatus === 'pending_upload'" link type="success" size="small"
                     :loading="uploadingId === row.id" @click="handleSubmitAudit(row)">
            上传
          </el-button>
          <el-button link type="primary" size="small" @click="handleEdit(row)">
            编辑
          </el-button>
          <el-popconfirm title="确定删除该病例吗？" @confirm="handleDelete(row)">
            <template #reference>
              <el-button link type="danger" size="small">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </DataTable>
  </div>
</template>

<script setup>
import { shallowRef, reactive, computed, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Download, Refresh, ArrowDown, Document } from '@element-plus/icons-vue'
import PageHeader from '@/components/PageHeader.vue'
import SearchForm from '@/components/SearchForm.vue'
import DataTable from '@/components/DataTable.vue'
import { getPatientList, deletePatient, exportPatientExcel, diseaseTypes, getDisClassByType, getDiseaseTypeByCode, submitPatientAudit } from '@/api/patient'
import { syncEltmDataAsync, getEltmSyncStatus } from '@/api/eltm'
import { syncInformedConsent } from '@/api/informedConsent'

const route = useRoute()
const router = useRouter()

// 当前疾病类型
const diseaseType = computed(() => route.params.type)
const pageTitle = computed(() => {
  return diseaseTypes[diseaseType.value]?.name || '病例管理'
})

// 查询表单
const queryForm = reactive({
  disClass: '',
  caseNum: '',
  name: '',
  sex: '',
  medrecNum: '',
  minHeight: '',
  maxHeight: '',
  minAge: '',
  maxAge: '',
  startTime: '',
  endTime: '',
  pageNum: 1,
  pageSize: 20
})

const dateRange = ref(null)
const tableData = shallowRef([])
const total = ref(0)
const loading = ref(false)
const syncing = ref(false)
const consentSyncing = ref(false)
const uploadingId = ref('')

// 监听日期范围变化
watch(dateRange, (val) => {
  if (val) {
    queryForm.startTime = val[0] + ' 00:00:00'
    queryForm.endTime = val[1] + ' 23:59:59'
  } else {
    queryForm.startTime = ''
    queryForm.endTime = ''
  }
})

// 监听路由参数变化（切换疾病类型）
watch(() => route.params.type, (newType) => {
  if (newType) {
    queryForm.disClass = getDisClassByType(newType)
    queryForm.pageNum = 1
    loadData()
  }
}, { immediate: true })

/**
 * 加载数据
 */
async function loadData() {
  loading.value = true
  try {
    const res = await getPatientList(queryForm)
    const records = res.data?.records || []
    tableData.value = records.map(r => Object.freeze(r))
    total.value = res.data?.total || 0
  } catch (error) {
    console.error('加载病例列表失败', error)
  } finally {
    loading.value = false
  }
}

function handleSearch() {
  queryForm.pageNum = 1
  loadData()
}

function handleReset() {
  queryForm.caseNum = ''
  queryForm.name = ''
  queryForm.sex = ''
  queryForm.medrecNum = ''
  queryForm.minHeight = ''
  queryForm.maxHeight = ''
  queryForm.minAge = ''
  queryForm.maxAge = ''
  queryForm.startTime = ''
  queryForm.endTime = ''
  dateRange.value = null
  queryForm.pageNum = 1
  loadData()
}

function handlePageChange({ pageNum, pageSize }) {
  queryForm.pageNum = pageNum
  queryForm.pageSize = pageSize
  loadData()
}

function handleCreate() {
  router.push(`/case/${diseaseType.value}/create`)
}

function handleCreateByType(type) {
  router.push(`/case/${type}/create`)
}

function getTypeByRow(row) {
  return getDiseaseTypeByCode(row.disClass) || diseaseType.value
}

function handleView(row) {
  router.push(`/case/${getTypeByRow(row)}/${row.id}`)
}

function handleEdit(row) {
  router.push(`/case/${getTypeByRow(row)}/${row.id}/edit`)
}

async function handleDelete(row) {
  try {
    await deletePatient(row.id)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    console.error('删除失败', error)
  }
}

async function handleSubmitAudit(row) {
  try {
    await ElMessageBox.confirm(
      '上传后该病例将进入审核发放模块，由审核人员进一步审核，是否继续？',
      '上传审核',
      { type: 'info', confirmButtonText: '上传' }
    )
  } catch { return }
  uploadingId.value = row.id
  try {
    await submitPatientAudit(row.id)
    ElMessage.success('已上传，等待审核')
    loadData()
  } catch (error) {
    console.error('上传失败', error)
  } finally {
    uploadingId.value = ''
  }
}

async function handleSync() {
  try {
    await ElMessageBox.confirm('将从外部系统同步ELTM数据，是否继续？', '确认同步', { type: 'info' })
  } catch { return }
  syncing.value = true
  try {
    await syncEltmDataAsync()
    ElMessage.success('同步任务已启动，正在后台执行，请稍后刷新列表查看')
    pollSyncStatus()
  } catch (error) {
    ElMessage.error('同步启动失败，请检查外部系统连接')
  } finally {
    syncing.value = false
  }
}

async function pollSyncStatus() {
  let sawRunning = false
  for (let i = 0; i < 120; i++) {
    await new Promise(resolve => setTimeout(resolve, 5000))
    try {
      const res = await getEltmSyncStatus()
      const log = res.data?.lastSyncLog
      if (!log) continue
      if (log.status === 'RUNNING') {
        sawRunning = true
        continue
      }
      if (sawRunning) {
        ElMessage.success(`同步完成：新增 ${log.newCount || 0} 条，更新 ${log.updatedCount || 0} 条，跳过 ${log.skippedCount || 0} 条，失败 ${log.failedCount || 0} 条`)
        loadData()
        return
      }
      if (i >= 11) {
        ElMessage.info('同步任务已启动，请稍后刷新列表查看结果')
        return
      }
    } catch (error) {
      // 忽略轮询错误，继续等待
    }
  }
  ElMessage.warning('同步仍在后台执行，请稍后刷新列表查看')
}

async function handleConsentSync() {
  try {
    await ElMessageBox.confirm('将从 E路童萌 同步知情同意书数据，是否继续？', '确认同步', { type: 'info' })
  } catch { return }
  consentSyncing.value = true
  try {
    const res = await syncInformedConsent()
    const data = res.data || {}
    ElMessage.success(`同步完成：新增 ${data.newCount || 0} 条，更新 ${data.updatedCount || 0} 条，失败 ${data.failedCount || 0} 条`)
    loadData()
  } catch (error) {
    ElMessage.error('同步知情同意书失败，请检查外部系统连接')
  } finally {
    consentSyncing.value = false
  }
}

async function handleExport() {
  try {
    const res = await exportPatientExcel(queryForm)
    const blob = new Blob([res], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `${pageTitle.value}_${new Date().toISOString().slice(0, 10)}.xlsx`
    link.click()
    window.URL.revokeObjectURL(url)
    ElMessage.success('导出成功')
  } catch (error) {
    console.error('导出失败', error)
  }
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleString('zh-CN', {
    year: 'numeric', month: '2-digit', day: '2-digit',
    hour: '2-digit', minute: '2-digit'
  })
}
</script>

<style scoped>
.case-list {
  padding: 0;
}
</style>