-- ============================================================
-- 40-lab-panel-detail.sql
-- 常规实验室检查：组合项目明细（字典 + 每次检查结果）
-- 可重复执行
-- ============================================================

CREATE TABLE IF NOT EXISTS lab_panel_item (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  panel_code  VARCHAR(32)  NOT NULL COMMENT '组合编码：BLOOD/URINE/LIVER/THYROID/HEPB',
  item_code   VARCHAR(64)  NOT NULL COMMENT '项目编码',
  item_name   VARCHAR(64)  NOT NULL COMMENT '项目名称',
  unit        VARCHAR(32)  NULL COMMENT '单位',
  ref_range   VARCHAR(64)  NULL COMMENT '参考区间',
  value_type  VARCHAR(16)  NOT NULL DEFAULT 'NUMERIC' COMMENT 'NUMERIC数值/QUALITATIVE定性/TEXT文本',
  sort_no     INT          NOT NULL DEFAULT 0 COMMENT '排序号',
  create_time DATETIME     DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_panel_item (panel_code, item_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实验室组合项目字典';

CREATE TABLE IF NOT EXISTS lab_panel_result (
  id            BIGINT AUTO_INCREMENT PRIMARY KEY,
  patient_id    BIGINT      NOT NULL COMMENT '病例ID',
  followup_id   BIGINT      NOT NULL DEFAULT 0 COMMENT '随访ID，0表示基线',
  panel_code    VARCHAR(32) NOT NULL COMMENT '组合编码',
  item_code     VARCHAR(64) NOT NULL COMMENT '项目编码（自定义项目为 CUSTOM_ 前缀）',
  item_name     VARCHAR(64) NULL COMMENT '项目名称快照',
  unit          VARCHAR(32) NULL COMMENT '单位快照',
  ref_range     VARCHAR(64) NULL COMMENT '参考区间快照',
  value_type    VARCHAR(16) NULL DEFAULT 'NUMERIC' COMMENT 'NUMERIC数值/QUALITATIVE定性/TEXT文本',
  sort_no       INT         NOT NULL DEFAULT 0 COMMENT '排序号',
  result_value  VARCHAR(128) NULL COMMENT '结果值',
  result_flag   VARCHAR(16) NULL COMMENT 'NORMAL/HIGH/LOW/ABNORMAL',
  source        VARCHAR(16) NOT NULL DEFAULT 'MANUAL' COMMENT 'MANUAL/OCR',
  check_date    VARCHAR(20) NULL COMMENT '检查日期',
  removed       TINYINT     NOT NULL DEFAULT 0 COMMENT '1=用户删除的标准项目（不再展示）',
  create_time   DATETIME    DEFAULT CURRENT_TIMESTAMP,
  update_time   DATETIME    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uk_panel_result (patient_id, followup_id, panel_code, item_code),
  KEY idx_panel_result_patient (patient_id, followup_id, panel_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实验室组合项目检查结果明细';

-- ==================== 血常规（19 项） ====================
INSERT INTO lab_panel_item (panel_code, item_code, item_name, unit, ref_range, value_type, sort_no) VALUES
('BLOOD', 'WBC',          '白细胞计数',           '10E9/L',  '4.3-11.3',    'NUMERIC', 1),
('BLOOD', 'NEUT_PCT',     '中性粒细胞(%)',        '%',       '31.0-70.0',   'NUMERIC', 2),
('BLOOD', 'LYMPH_PCT',    '淋巴细胞(%)',          '%',       '23.0-59.0',   'NUMERIC', 3),
('BLOOD', 'MONO_PCT',     '单核细胞(%)',          '%',       '2.0-11.0',    'NUMERIC', 4),
('BLOOD', 'EO_PCT',       '嗜酸性粒细胞(%)',      '%',       '0.0-9.0',     'NUMERIC', 5),
('BLOOD', 'BASO_PCT',     '嗜碱性粒细胞(%)',      '%',       '0.0-1.0',     'NUMERIC', 6),
('BLOOD', 'NEUT',         '中性粒细胞',           '10E9/L',  '1.6-7.8',     'NUMERIC', 7),
('BLOOD', 'LYMPH',        '淋巴细胞',             '10E9/L',  '1.5-4.6',     'NUMERIC', 8),
('BLOOD', 'MONO',         '单核细胞',             '10E9/L',  '0.13-0.76',   'NUMERIC', 9),
('BLOOD', 'EO',           '嗜酸性粒细胞',         '10E9/L',  '0.00-0.68',   'NUMERIC', 10),
('BLOOD', 'BASO',         '嗜碱性粒细胞',         '10E9/L',  '0.00-0.07',   'NUMERIC', 11),
('BLOOD', 'RBC',          '红细胞计数',           '10E12/L', '4.2-5.7',     'NUMERIC', 12),
('BLOOD', 'HGB',          '血红蛋白',             'g/L',     '118-156',     'NUMERIC', 13),
('BLOOD', 'HCT',          '红细胞压积',           '%',       '36.0-46.0',   'NUMERIC', 14),
('BLOOD', 'MCV',          '平均红细胞体积',       'fl',      '77.0-92.0',   'NUMERIC', 15),
('BLOOD', 'MCH',          '平均血红蛋白含量',     'pg',      '25.0-34.0',   'NUMERIC', 16),
('BLOOD', 'MCHC',         '平均血红蛋白浓度',     'g/L',     '310-355',     'NUMERIC', 17),
('BLOOD', 'RDW',          '红细胞分布宽度',       '%',       '11.5-14.5',   'NUMERIC', 18),
('BLOOD', 'PLT',          '血小板计数',           '10E9/L',  '150-407',     'NUMERIC', 19)
ON DUPLICATE KEY UPDATE item_name = VALUES(item_name), unit = VALUES(unit), ref_range = VALUES(ref_range),
                        value_type = VALUES(value_type), sort_no = VALUES(sort_no);

-- ==================== 尿常规（18 项） ====================
INSERT INTO lab_panel_item (panel_code, item_code, item_name, unit, ref_range, value_type, sort_no) VALUES
('URINE', 'BLD',            '隐血',                 'Ery/μL',  '阴性',         'QUALITATIVE', 1),
('URINE', 'LEU_EST',        '白细胞酯酶',           'leu/μL',  '阴性',         'QUALITATIVE', 2),
('URINE', 'PRO',            '蛋白质',               'g/L',     '阴性',         'QUALITATIVE', 3),
('URINE', 'BIL',            '胆红素',               'umol/L',  '阴性',         'QUALITATIVE', 4),
('URINE', 'URO',            '尿胆原',               'umol/L',  '正常',         'QUALITATIVE', 5),
('URINE', 'KET',            '酮体',                 'mmol/L',  '阴性',         'QUALITATIVE', 6),
('URINE', 'NIT',            '亚硝酸盐',             '',        '阴性',         'QUALITATIVE', 7),
('URINE', 'GLU',            '葡萄糖',               'mmol/L',  '阴性',         'QUALITATIVE', 8),
('URINE', 'PH',             'pH值',                 '',        '4.5-8.0',      'NUMERIC', 9),
('URINE', 'SG',             '比重',                 '',        '1.003-1.030',  'NUMERIC', 10),
('URINE', 'CLARITY',        '浊度',                 '',        '清澈',         'TEXT', 11),
('URINE', 'COLOR',          '颜色',                 '',        '淡黄色',       'TEXT', 12),
('URINE', 'RBC',            '红细胞',               '/μL',     '0-8',          'NUMERIC', 13),
('URINE', 'WBC',            '白细胞',               '/μL',     '0-10',         'NUMERIC', 14),
('URINE', 'HYALINE_CAST',   '透明管型',             '/μL',     '0-1',          'NUMERIC', 15),
('URINE', 'SQUAMOUS_EPI',   '鳞状上皮细胞',         '/μL',     '0-2',          'NUMERIC', 16),
('URINE', 'NON_SQUAMOUS_EPI','非鳞状上皮细胞',      '/μL',     '0-1',          'NUMERIC', 17),
('URINE', 'CA_OXALATE',     '草酸钙结晶',           '/μL',     '',             'NUMERIC', 18)
ON DUPLICATE KEY UPDATE item_name = VALUES(item_name), unit = VALUES(unit), ref_range = VALUES(ref_range),
                        value_type = VALUES(value_type), sort_no = VALUES(sort_no);

-- ==================== 肝肾糖电解质（19 项，血糖/电解质待补充） ====================
INSERT INTO lab_panel_item (panel_code, item_code, item_name, unit, ref_range, value_type, sort_no) VALUES
('LIVER', 'TP',              '总蛋白',               'g/L',     '68-88',        'NUMERIC', 1),
('LIVER', 'ALB',             '白蛋白',               'g/L',     '42-56',        'NUMERIC', 2),
('LIVER', 'GLB',             '球蛋白',               'g/L',     '19-40',        'NUMERIC', 3),
('LIVER', 'AG_RATIO',        '白球比例',             '',        '1.2-2.5',      'NUMERIC', 4),
('LIVER', 'ALT',             '谷丙转氨酶',           'U/L',     '7-43',         'NUMERIC', 5),
('LIVER', 'AST',             '谷草转氨酶',           'U/L',     '12-37',        'NUMERIC', 6),
('LIVER', 'AST_ALT_RATIO',   '谷草谷丙比值',         '',        '1.0-3.0',      'NUMERIC', 7),
('LIVER', 'ALP',             '碱性磷酸酶',           'U/L',     '160-610',      'NUMERIC', 8),
('LIVER', 'CHE',             '胆碱酯酶',             'U/L',     '5000-12000',   'NUMERIC', 9),
('LIVER', 'TBA',             '总胆汁酸',             'umol/L',  '0.0-10.0',     'NUMERIC', 10),
('LIVER', 'TBIL',            '总胆红素',             'umol/L',  '0.0-26.0',     'NUMERIC', 11),
('LIVER', 'DBIL',            '直接胆红素',           'umol/L',  '0.0-8.0',      'NUMERIC', 12),
('LIVER', 'IBIL',            '间接胆红素',           'umol/L',  '3.0-14.0',     'NUMERIC', 13),
('LIVER', 'ADA',             '腺苷脱氨酶',           'U/L',     '0-20',         'NUMERIC', 14),
('LIVER', 'GGT',             '谷氨酰转肽酶',         'U/L',     '8-40',         'NUMERIC', 15),
('LIVER', 'CREA',            '肌酐',                 'umol/L',  '37-93',        'NUMERIC', 16),
('LIVER', 'UREA',            '尿素',                 'mmol/L',  '2.70-7.00',    'NUMERIC', 17),
('LIVER', 'UREA_CREA_RATIO', '尿素氮/肌酐',          '',        '',             'NUMERIC', 18),
('LIVER', 'UA',              '尿酸',                 'umol/L',  '208-428',      'NUMERIC', 19)
ON DUPLICATE KEY UPDATE item_name = VALUES(item_name), unit = VALUES(unit), ref_range = VALUES(ref_range),
                        value_type = VALUES(value_type), sort_no = VALUES(sort_no);

-- ==================== 甲状腺功能（5 项） ====================
INSERT INTO lab_panel_item (panel_code, item_code, item_name, unit, ref_range, value_type, sort_no) VALUES
('THYROID', 'TT4', '四碘甲状腺原氨酸',   'nmol/L', '62.68-150.84', 'NUMERIC', 1),
('THYROID', 'TT3', '三碘甲状腺原氨酸',   'nmol/L', '0.98-2.33',    'NUMERIC', 2),
('THYROID', 'TSH', '促甲状腺素',         'mIU/L',  '0.350-4.940',  'NUMERIC', 3),
('THYROID', 'FT4', '游离甲状腺素',       'pmol/L', '9.01-19.05',   'NUMERIC', 4),
('THYROID', 'FT3', '游离三碘甲状腺原氨酸','pmol/L', '2.43-6.01',    'NUMERIC', 5)
ON DUPLICATE KEY UPDATE item_name = VALUES(item_name), unit = VALUES(unit), ref_range = VALUES(ref_range),
                        value_type = VALUES(value_type), sort_no = VALUES(sort_no);

-- ==================== 乙肝三系（5 项，定性） ====================
INSERT INTO lab_panel_item (panel_code, item_code, item_name, unit, ref_range, value_type, sort_no) VALUES
('HEPB', 'HBSAG', '乙肝表面抗原',   '', '阴性', 'QUALITATIVE', 1),
('HEPB', 'HBSAB', '乙肝表面抗体',   '', '阴性', 'QUALITATIVE', 2),
('HEPB', 'HBEAG', '乙肝e抗原',      '', '阴性', 'QUALITATIVE', 3),
('HEPB', 'HBEAB', '乙肝e抗体',      '', '阴性', 'QUALITATIVE', 4),
('HEPB', 'HBCAB', '乙肝核心抗体',   '', '阴性', 'QUALITATIVE', 5)
ON DUPLICATE KEY UPDATE item_name = VALUES(item_name), unit = VALUES(unit), ref_range = VALUES(ref_range),
                        value_type = VALUES(value_type), sort_no = VALUES(sort_no);
