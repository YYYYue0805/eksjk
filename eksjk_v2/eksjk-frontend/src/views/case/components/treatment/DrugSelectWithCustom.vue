<template>
  <div class="drug-select-with-custom">
    <el-select
      :model-value="modelValue"
      :disabled="disabled"
      :size="size"
      style="width:100%"
      filterable
      @update:model-value="onSelect"
    >
      <el-option v-for="opt in options" :key="opt.value" :label="opt.label" :value="opt.value" />
    </el-select>
    <el-input
      v-if="modelValue === 'custom'"
      :model-value="customText"
      :disabled="disabled"
      :size="size"
      :placeholder="placeholder"
      style="margin-top:4px"
      @update:model-value="onInput"
    />
  </div>
</template>

<script setup>
// 下拉选择 + 自定义文本输入的通用组件
const props = defineProps({
  modelValue: { type: String, default: '' },
  customText: { type: String, default: '' },
  options: { type: Array, default: () => [] },
  disabled: { type: Boolean, default: false },
  size: { type: String, default: '' },
  placeholder: { type: String, default: '请输入自定义内容' }
})

const emit = defineEmits(['update:modelValue', 'update:customText'])

function onSelect(val) {
  emit('update:modelValue', val)
  // 切回预设选项时清空自定义内容
  if (val !== 'custom') emit('update:customText', '')
}

function onInput(val) {
  emit('update:customText', val)
}
</script>

<style scoped>
.drug-select-with-custom {
  width: 100%;
}
</style>
