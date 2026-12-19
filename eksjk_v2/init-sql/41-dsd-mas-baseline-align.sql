-- ============================================================
-- 41-dsd-mas-baseline-align.sql
-- DSD(10000001) / MAS(10000004) 基线-临床信息与其他病种对齐：
--   1. 结构化既往史字段（与 FSS/SGA/SSS/ELTM 一致）
--   2. 诊疗方案 dia_trea_plan 字段（JSON）
--   3. 存量患者级 past_his 迁移到结构化「其他既往史」
-- 可重复执行
-- ============================================================

DELIMITER $$
DROP PROCEDURE IF EXISTS eksjk_add_column_if_not_exists$$
CREATE PROCEDURE eksjk_add_column_if_not_exists(IN tbl VARCHAR(64), IN col VARCHAR(64), IN ddl TEXT)
BEGIN
  IF NOT EXISTS (
    SELECT 1 FROM information_schema.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = tbl AND COLUMN_NAME = col
  ) THEN
    SET @eksjk_ddl = CONCAT('ALTER TABLE `', tbl, '` ADD COLUMN ', ddl);
    PREPARE eksjk_stmt FROM @eksjk_ddl;
    EXECUTE eksjk_stmt;
    DEALLOCATE PREPARE eksjk_stmt;
  END IF;
END$$

DELIMITER ;

-- DSD (datamain_case)
CALL eksjk_add_column_if_not_exists('datamain_case', 'dia_trea_plan', 'dia_trea_plan TEXT NULL COMMENT ''诊疗方案JSON''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'mot_dev_back', 'mot_dev_back VARCHAR(32) NULL COMMENT ''运动发育落后 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'sport', 'sport VARCHAR(255) NULL COMMENT ''运动发育落后描述''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'lan_dev_back', 'lan_dev_back VARCHAR(32) NULL COMMENT ''语言发育落后 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'language', '`language` VARCHAR(255) NULL COMMENT ''语言发育落后描述''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'int_dev_back', 'int_dev_back VARCHAR(32) NULL COMMENT ''智力发育落后 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'intelligence', 'intelligence VARCHAR(255) NULL COMMENT ''智力发育落后描述''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'abn_hear', 'abn_hear VARCHAR(32) NULL COMMENT ''听力异常 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'hear', 'hear VARCHAR(255) NULL COMMENT ''听力异常描述''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'rec_inf_his', 'rec_inf_his VARCHAR(32) NULL COMMENT ''反复感染史 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'infection', 'infection VARCHAR(255) NULL COMMENT ''反复感染史描述''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'con_his', 'con_his VARCHAR(32) NULL COMMENT ''抽搐史 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_case', 'past_other', 'past_other VARCHAR(500) NULL COMMENT ''其他既往史''');

-- MAS (datamain_mas)
CALL eksjk_add_column_if_not_exists('datamain_mas', 'dia_trea_plan', 'dia_trea_plan TEXT NULL COMMENT ''诊疗方案JSON''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'mot_dev_back', 'mot_dev_back VARCHAR(32) NULL COMMENT ''运动发育落后 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'sport', 'sport VARCHAR(255) NULL COMMENT ''运动发育落后描述''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'lan_dev_back', 'lan_dev_back VARCHAR(32) NULL COMMENT ''语言发育落后 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'language', '`language` VARCHAR(255) NULL COMMENT ''语言发育落后描述''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'int_dev_back', 'int_dev_back VARCHAR(32) NULL COMMENT ''智力发育落后 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'intelligence', 'intelligence VARCHAR(255) NULL COMMENT ''智力发育落后描述''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'abn_hear', 'abn_hear VARCHAR(32) NULL COMMENT ''听力异常 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'hear', 'hear VARCHAR(255) NULL COMMENT ''听力异常描述''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'rec_inf_his', 'rec_inf_his VARCHAR(32) NULL COMMENT ''反复感染史 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'infection', 'infection VARCHAR(255) NULL COMMENT ''反复感染史描述''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'con_his', 'con_his VARCHAR(32) NULL COMMENT ''抽搐史 1=无 2=有''');
CALL eksjk_add_column_if_not_exists('datamain_mas', 'past_other', 'past_other VARCHAR(500) NULL COMMENT ''其他既往史''');

DROP PROCEDURE IF EXISTS eksjk_add_column_if_not_exists;

-- 存量患者级 past_his → 结构化「其他既往史」
-- DSD (10000001)
UPDATE datamain_case c
JOIN datamain_patient p ON p.id = c.patient_id
SET c.past_other = p.past_his
WHERE p.dis_class = '10000001' AND p.del_flg = '1'
  AND p.past_his IS NOT NULL AND p.past_his <> ''
  AND (c.past_other IS NULL OR c.past_other = '');

INSERT INTO datamain_case (patient_id, past_other)
SELECT p.id, p.past_his
FROM datamain_patient p
LEFT JOIN datamain_case c ON c.patient_id = p.id
WHERE p.dis_class = '10000001' AND p.del_flg = '1' AND c.id IS NULL
  AND p.past_his IS NOT NULL AND p.past_his <> '';

-- MAS (10000004)
UPDATE datamain_mas m
JOIN datamain_patient p ON p.id = m.patient_id
SET m.past_other = p.past_his
WHERE p.dis_class = '10000004' AND p.del_flg = '1'
  AND p.past_his IS NOT NULL AND p.past_his <> ''
  AND (m.past_other IS NULL OR m.past_other = '');

INSERT INTO datamain_mas (patient_id, past_other)
SELECT p.id, p.past_his
FROM datamain_patient p
LEFT JOIN datamain_mas m ON m.patient_id = p.id
WHERE p.dis_class = '10000004' AND p.del_flg = '1' AND m.id IS NULL
  AND p.past_his IS NOT NULL AND p.past_his <> '';
