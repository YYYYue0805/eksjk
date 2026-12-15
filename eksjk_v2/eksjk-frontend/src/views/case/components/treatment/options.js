// 诊疗方案共享选项与标签映射（末尾 custom 选项表示手工输入）

export const laghDrugOptions = [
  { value: '11', label: '金赛增（金培生长激素注射液）' },
  { value: '12', label: '益佩生（怡培生长激素注射液）' },
  { value: '13', label: '维臻高（隆培生长激素注射液）' },
  { value: '14', label: '诺泽优（帕西生长激素注射液）' },
  { value: 'custom', label: '自定义药品' }
]

export const rhghDrugOptions = [
  { value: '21', label: '赛增粉剂' },
  { value: '22', label: '赛增水剂' },
  { value: '23', label: '诺泽粉剂' },
  { value: '24', label: '诺泽水剂' },
  { value: '25', label: '安苏萌粉剂' },
  { value: '26', label: '安苏萌水剂' },
  { value: '27', label: '海之元粉剂' },
  { value: '28', label: '海之元水剂' },
  { value: '29', label: '珍怡粉剂' },
  { value: 'custom', label: '自定义药品' }
]

// GnRHa 详细药品选项（V1 预设，label 含药品+剂量+周期）
export const gnrhaDrugOptions = [
  { value: '1', label: '达菲林针3.75mg，每28天1次' },
  { value: '7', label: '达菲林针3.75mg，每14天1次' },
  { value: '8', label: '达菲林针3.75mg，每21天1次' },
  { value: '9', label: '达菲林针3.75mg，每35天1次' },
  { value: '10', label: '达菲林针15mg，每84天1次' },
  { value: '11', label: '达必佳针3.75mg，每21天1次' },
  { value: '2', label: '达必佳针3.75mg，每28天1次' },
  { value: '3', label: '抑那通针3.75mg，每28天1次' },
  { value: '4', label: '抑那通针11.25mg，每12周1次' },
  { value: '5', label: '伯恩若康针3.75mg，每28天1次' },
  { value: '6', label: '贝依针3.75mg，每28天1次' },
  { value: 'custom', label: '自定义药品' }
]

// 芳香化酶抑制剂：药品
export const aiDrugOptions = [
  { value: 'anastrozole', label: '阿那曲唑' },
  { value: 'letrozole', label: '来曲唑' },
  { value: 'custom', label: '自定义药品' }
]

// 芳香化酶抑制剂：剂量
export const aiDoseOptions = [
  { value: '0.5', label: '一次0.5片' },
  { value: '1', label: '一次1片' },
  { value: '1.5', label: '一次1.5片' },
  { value: '2', label: '一次2片' },
  { value: 'custom', label: '自定义剂量' }
]

// 芳香化酶抑制剂：用药次数
export const aiFreqOptions = [
  { value: 'QD', label: 'QD（每日1次）' },
  { value: 'BID', label: 'BID（每日2次）' },
  { value: 'TID', label: 'TID（每日3次）' },
  { value: 'QID', label: 'QID（每日4次）' },
  { value: 'custom', label: '自定义次数' }
]

// 只读展示用标签映射
export const laghDrugLabels = {
  '11': '金赛增', '12': '益佩生', '13': '维臻高', '14': '诺泽优'
}

export const rhghDrugLabels = {
  '21': '赛增粉剂', '22': '赛增水剂', '23': '诺泽粉剂', '24': '诺泽水剂',
  '25': '安苏萌粉剂', '26': '安苏萌水剂', '27': '海之元粉剂', '28': '海之元水剂', '29': '珍怡粉剂'
}

export const gnrhaDrugLabels = Object.fromEntries(
  gnrhaDrugOptions.filter(o => o.value !== 'custom').map(o => [o.value, o.label])
)

export const aiDrugLabels = {
  anastrozole: '阿那曲唑',
  letrozole: '来曲唑'
}
