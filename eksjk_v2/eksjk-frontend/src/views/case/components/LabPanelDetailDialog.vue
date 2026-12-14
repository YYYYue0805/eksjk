<template>
  <el-dialog v-model="visible" :title="dialogTitle" width="980px" append-to-body destroy-on-close>
    <div class="lab-panel-toolbar">
      <span class="toolbar-label">检查日期</span>
      <el-date-picker v-model="checkDate" type="date" value-format="YYYY-MM-DD" :disabled="readonly"
                      placeholder="请选择检查日期" style="width: 180px" />
      <el-button v-if="!readonly" type="primary" plain size="small" @click="addItem">添加项目</el-button>
      <span v-if="!readonly" class="toolbar-tip">项目、单位、参考区间可手动修改，也可添加或删除项目</span>
    </div>
    <el-table v-loading="loading" :data="items" border stripe size="small" max-height="520">
      <el-table-column label="项目" min-width="180">
        <template #default="{ row }">
          <el-input v-model="row.itemName" :disabled="readonly" size="small" placeholder="项目名称" />
        </template>
      </el-table-column>
      <el-table-column label="结果" min-width="150">
        <template #default="{ row }">
          <el-select v-if="row.valueType === 'QUALITATIVE'" v-model="row.resultValue" :disabled="readonly"
                     placeholder="请选择" clearable size="small" style="width: 100%" @change="onValueChange(row)">
            <el-option label="阴性" value="阴性" />
            <el-option label="阳性" value="阳性" />
            <el-option label="弱阳性" value="弱阳性" />
          </el-select>
          <el-input v-else v-model="row.resultValue" :disabled="readonly" size="small" clearable
                    placeholder="请输入结果" @input="onValueChange(row)" />
        </template>
      </el-table-column>
      <el-table-column label="单位" width="90">
        <template #default="{ row }">
          <el-input v-model="row.unit" :disabled="readonly" size="small" placeholder="单位" />
        </template>
      </el-table-column>
      <el-table-column label="参考区间" width="120">
        <template #default="{ row }">
          <el-input v-model="row.refRange" :disabled="readonly" size="small" placeholder="如 4.3-11.3"
                    @input="onValueChange(row)" />
        </template>
      </el-table-column>
      <el-table-column label="类型" width="100">
        <template #default="{ row }">
          <el-select v-model="row.valueType" :disabled="readonly || !row.custom" size="small"
                     style="width: 100%" @change="onTypeChange(row)">
            <el-option label="数值" value="NUMERIC" />
            <el-option label="定性" value="QUALITATIVE" />
            <el-option label="文本" value="TEXT" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="状态" width="70" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.resultFlag === 'HIGH'" type="danger" size="small">偏高</el-tag>
          <el-tag v-else-if="row.resultFlag === 'LOW'" type="warning" size="small">偏低</el-tag>
          <el-tag v-else-if="row.resultFlag === 'NORMAL'" type="success" size="small">正常</el-tag>
          <span v-else class="status-empty">—</span>
        </template>
      </el-table-column>
      <el-table-column v-if="!readonly" label="操作" width="70" align="center">
        <template #default="{ row }">
          <el-button link type="danger" size="small" @click="removeItem(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <template #footer>
      <el-button @click="visible = false">关闭</el-button>
      <el-button v-if="!readonly" type="primary" :loading="saving" @click="handleSave">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { getLabPanelDetail, saveLabPanelDetail } from '@/api/labPanel'

const props = defineProps({
  modelValue: { type: Boolean, default: false },
  panelCode: { type: String, default: '' },
  patientId: { type: String, required: true },
  followupId: { type: String, default: '' },
  readonly: { type: Boolean, default: false }
})

const emit = defineEmits(['update:modelValue', 'saved'])

const PANEL_NAMES = {
  BLOOD: '血常规',
  URINE: '尿常规',
  LIVER: '肝肾糖电解质',
  THYROID: '甲状腺功能',
  HEPB: '乙肝三系'
}

const visible = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
})

const loading = ref(false)
const saving = ref(false)
const items = ref([])
const removedItems = ref([])
const checkDate = ref('')
const panelName = ref('')
let customSeq = 0

const dialogTitle = computed(() => {
  const name = panelName.value || PANEL_NAMES[props.panelCode] || '检查'
  return `${name}详细数据`
})

watch(() => props.modelValue, (val) => {
  if (val) loadDetail()
})

async function loadDetail() {
  if (!props.patientId || !props.panelCode) return
  loading.value = true
  removedItems.value = []
  try {
    const res = await getLabPanelDetail(props.panelCode, {
      patientId: props.patientId,
      followupId: props.followupId || undefined
    })
    const data = res.data || {}
    panelName.value = data.panelName || ''
    checkDate.value = data.checkDate || ''
    items.value = (data.items || []).map(item => ({ ...item, custom: !!item.custom }))
  } catch (error) {
    console.error('加载检查明细失败', error)
  } finally {
    loading.value = false
  }
}

function addItem() {
  const maxSort = items.value.reduce((max, item) => Math.max(max, item.sortNo || 0), 0)
  items.value.push({
    itemCode: `CUSTOM_${Date.now()}_${++customSeq}`,
    itemName: '',
    unit: '',
    refRange: '',
    valueType: 'NUMERIC',
    sortNo: maxSort + 1,
    resultValue: '',
    resultFlag: null,
    custom: true
  })
}

function removeItem(row) {
  if (props.readonly) return
  const index = items.value.indexOf(row)
  if (index === -1) return
  items.value.splice(index, 1)
  removedItems.value.push({ itemCode: row.itemCode })
}

function onValueChange(row) {
  row.resultFlag = computeFlag(row)
}

function onTypeChange(row) {
  row.resultFlag = computeFlag(row)
}

function computeFlag(row) {
  if (row.valueType !== 'NUMERIC' || !row.refRange || !row.resultValue) return null
  const value = parseFloat(row.resultValue)
  if (Number.isNaN(value)) return null
  const parts = String(row.refRange).split('-')
  if (parts.length !== 2) return null
  const low = parseFloat(parts[0])
  const high = parseFloat(parts[1])
  if (Number.isNaN(low) || Number.isNaN(high)) return null
  if (value < low) return 'LOW'
  if (value > high) return 'HIGH'
  return 'NORMAL'
}

async function handleSave() {
  saving.value = true
  try {
    const payloadItems = items.value.map(item => ({
      itemCode: item.itemCode,
      itemName: item.itemName || '',
      unit: item.unit || '',
      refRange: item.refRange || '',
      valueType: item.valueType,
      sortNo: item.sortNo,
      resultValue: item.resultValue || '',
      removed: false
    }))
    removedItems.value.forEach(item => {
      payloadItems.push({ itemCode: item.itemCode, removed: true })
    })
    await saveLabPanelDetail(props.panelCode, {
      patientId: props.patientId,
      followupId: props.followupId || '',
      checkDate: checkDate.value || '',
      items: payloadItems
    })
    ElMessage.success('明细保存成功')
    emit('saved')
    visible.value = false
  } catch (error) {
    console.error('保存检查明细失败', error)
  } finally {
    saving.value = false
  }
}
</script>

<style scoped>
.lab-panel-toolbar {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}
.toolbar-label {
  font-size: 14px;
  color: #606266;
}
.toolbar-tip {
  font-size: 12px;
  color: #909399;
}
.status-empty {
  color: #c0c4cc;
}
</style>
