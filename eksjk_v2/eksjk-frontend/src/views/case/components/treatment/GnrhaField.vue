<template>
  <div class="gnrha-field">
    <el-select
      v-model="model.rhGH"
      :disabled="disabled"
      :size="size"
      style="width:100%"
      filterable
      @change="onDrugChange"
    >
      <el-option v-for="opt in gnrhaDrugOptions" :key="opt.value" :label="opt.label" :value="opt.value" />
    </el-select>
    <div v-if="model.rhGH === 'custom'" class="custom-fields">
      <el-input
        v-model="model.gnrhaCustomDrug"
        :disabled="disabled"
        :size="size"
        placeholder="自定义药品名称"
      />
      <div class="cycle-row">
        <el-input v-model="model.gnrhaCustomDose" :disabled="disabled" :size="size" placeholder="剂量">
          <template #append>mg</template>
        </el-input>
        <span class="cycle-text">每</span>
        <el-input v-model="model.gnrhaCycleDays" :disabled="disabled" :size="size" placeholder="X天" style="width:76px" />
        <span class="cycle-text">天</span>
        <el-input v-model="model.gnrhaCycleTimes" :disabled="disabled" :size="size" placeholder="X次" style="width:76px" />
        <span class="cycle-text">次</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { gnrhaDrugOptions } from './options.js'

// GnRHa 药品选择：预设组合选项 + 自定义（药品名/剂量/周期）
// 直接修改传入的 model 对象（顶层表单数据或联合治疗表格行）
const props = defineProps({
  model: { type: Object, required: true },
  disabled: { type: Boolean, default: false },
  size: { type: String, default: '' }
})

function onDrugChange(val) {
  // 切回预设选项时清空自定义字段
  if (val !== 'custom') {
    props.model.gnrhaCustomDrug = ''
    props.model.gnrhaCustomDose = ''
    props.model.gnrhaCycleDays = ''
    props.model.gnrhaCycleTimes = ''
  }
}
</script>

<style scoped>
.custom-fields {
  margin-top: 4px;
}

.cycle-row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  margin-top: 4px;
  gap: 4px 2px;
}

.cycle-text {
  font-size: 12px;
  color: #606266;
  white-space: nowrap;
  margin: 0 2px;
}
</style>
