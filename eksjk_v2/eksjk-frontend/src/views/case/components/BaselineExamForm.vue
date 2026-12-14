<template>
  <div class="baseline-exam-form">
    <!-- 性激素及相关 -->
    <div class="section-title">性激素及相关</div>
    <el-row :gutter="16">
      <el-col v-if="showBasicHormones" :span="8">
        <el-form-item label="LH (mIU/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.lh" :disabled="disabled" placeholder="LH" class="exam-val" />
            <el-date-picker v-model="localData.lhCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showBasicHormones" :span="8">
        <el-form-item label="FSH (mIU/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.fsh" :disabled="disabled" placeholder="FSH" class="exam-val" />
            <el-date-picker v-model="localData.fshCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showBasicHormones" :span="8">
        <el-form-item label="E2 (pg/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.e2" :disabled="disabled" placeholder="E2" class="exam-val" />
            <el-date-picker v-model="localData.e2CheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showBasicHormones" :span="8">
        <el-form-item label="T (ng/dL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.t" :disabled="disabled" placeholder="T" class="exam-val" />
            <el-date-picker v-model="localData.tCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showBasicHormones" :span="8">
        <el-form-item label="PRL (ng/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.prl" :disabled="disabled" placeholder="PRL" class="exam-val" />
            <el-date-picker v-model="localData.prlCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showDsdHormones" :span="8">
        <el-form-item label="DHT (ng/dL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.dht" :disabled="disabled" placeholder="DHT" class="exam-val" />
            <el-date-picker v-model="localData.dhtCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showDsdHormones" :span="8">
        <el-form-item label="FT (ng/dL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.ft" :disabled="disabled" placeholder="FT" class="exam-val" />
            <el-date-picker v-model="localData.ftCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showDsdHormones" :span="8">
        <el-form-item label="SHBG (nmol/L)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.shbg" :disabled="disabled" placeholder="SHBG" class="exam-val" />
            <el-date-picker v-model="localData.shbgCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showDsdHormones" :span="8">
        <el-form-item label="AMH (ng/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.amh" :disabled="disabled" placeholder="AMH" class="exam-val" />
            <el-date-picker v-model="localData.amhCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="showDsdHormones" :span="8">
        <el-form-item label="INHB (pg/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.inhb" :disabled="disabled" placeholder="INHB" class="exam-val" />
            <el-date-picker v-model="localData.inhbCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
    </el-row>

    <!-- 生长因子与代谢 -->
    <div class="section-title">生长因子与代谢</div>
    <el-row :gutter="16">
      <el-col :span="8">
        <el-form-item label="IGF-1 (ng/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.igf1" :disabled="disabled" placeholder="IGF-1" class="exam-val" />
            <el-date-picker v-model="localData.igf1CheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="IGFBP-3 (ug/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.igfbp3" :disabled="disabled" placeholder="IGFBP-3" class="exam-val" />
            <el-date-picker v-model="localData.igfbp3CheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="空腹血糖 (mmol/L)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.fasBloodGlu" :disabled="disabled" placeholder="空腹血糖" class="exam-val" />
            <el-date-picker v-model="localData.fasBloodGluCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="空腹胰岛素 (uIU/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.fasInsulin" :disabled="disabled" placeholder="空腹胰岛素" class="exam-val" />
            <el-date-picker v-model="localData.fasInsulinCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="糖化血红蛋白 (%)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.glyHem" :disabled="disabled" placeholder="糖化血红蛋白" class="exam-val" />
            <el-date-picker v-model="localData.glyHemCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="糖化血红蛋白A1c (%)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.glyHemA" :disabled="disabled" placeholder="糖化血红蛋白A1c" class="exam-val" />
            <el-date-picker v-model="localData.glyHemACheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
    </el-row>

    <!-- 肾上腺激素 -->
    <div class="section-title" v-if="showAdrenal">肾上腺激素</div>
    <el-row v-if="showAdrenal" :gutter="16">
      <el-col :span="8">
        <el-form-item label="ACTH (8am) (pg/ml)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.acth" :disabled="disabled" placeholder="ACTH" class="exam-val" />
            <el-date-picker v-model="localData.acthCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="皮质醇 (8am) (ug/dl)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.cortisol" :disabled="disabled" placeholder="皮质醇" class="exam-val" />
            <el-date-picker v-model="localData.cortisolCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="isDsd || isEltm" :span="8">
        <el-form-item label="17-OHP (nmol/l)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.ohp" :disabled="disabled" placeholder="17-OHP" class="exam-val" />
            <el-date-picker v-model="localData.ohpCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="DHEA-S (ug/dL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.dheas" :disabled="disabled" placeholder="DHEA-S" class="exam-val" />
            <el-date-picker v-model="localData.dheasCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col v-if="isDsd" :span="8">
        <el-form-item label="雄烯二酮 (ng/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.androstenedione" :disabled="disabled" placeholder="雄烯二酮" class="exam-val" />
            <el-date-picker v-model="localData.androstenedioneCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <!-- 肿瘤标志物 -->
      <el-col :span="8">
        <el-form-item label="甲胎蛋白 (ng/ml)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.afp" :disabled="disabled" placeholder="甲胎蛋白" class="exam-val" />
            <el-date-picker v-model="localData.afpCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="癌胚抗原 (ng/ml)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.cea" :disabled="disabled" placeholder="癌胚抗原" class="exam-val" />
            <el-date-picker v-model="localData.ceaCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
    </el-row>

    <!-- 激发试验 -->
    <div class="section-title" v-if="showProvocation">激发试验</div>
    <el-row v-if="showProvocation" :gutter="16">
      <!-- HCG 激发 (DSD) -->
      <template v-if="isDsd">
        <el-col :span="8">
          <el-form-item label="HCG 激发前 T" class="exam-with-date">
            <div class="exam-row">
              <el-input v-model="localData.hcg" :disabled="disabled" class="exam-val" />
              <el-date-picker v-model="localData.hcgCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="HCG 激发后 T" class="exam-with-date">
            <div class="exam-row">
              <el-input v-model="localData.hcgt" :disabled="disabled" class="exam-val" />
              <el-date-picker v-model="localData.hcgtCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="HCG 激发后 DHT" class="exam-with-date">
            <div class="exam-row">
              <el-input v-model="localData.hcgdht" :disabled="disabled" class="exam-val" />
              <el-date-picker v-model="localData.hcgdhtCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
            </div>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="HCG 激发后 AD" class="exam-with-date">
            <div class="exam-row">
              <el-input v-model="localData.hcgad" :disabled="disabled" class="exam-val" />
              <el-date-picker v-model="localData.hcgadCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
            </div>
          </el-form-item>
        </el-col>
      </template>
      <!-- GnRH 激发 (DSD, CPP) -->
      <el-col :span="8">
        <el-form-item label="GnRH 激发 LHmax" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.lhMax" :disabled="disabled" class="exam-val" />
            <el-date-picker v-model="localData.lhMaxCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="GnRH 激发 FSHmax" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.fshMax" :disabled="disabled" class="exam-val" />
            <el-date-picker v-model="localData.fshMaxCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <!-- GH 药物激发试验 -->
      <template v-if="showGhExcitation">
        <el-col :span="8">
          <el-form-item label="GH 药物激发试验 - GH 峰值 (ng/ml)" class="exam-with-date">
            <div class="exam-row">
              <el-input v-model="localData.gh" :disabled="disabled" class="exam-val" />
              <el-date-picker v-model="localData.ghCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
            </div>
          </el-form-item>
        </el-col>
      </template>
    </el-row>

    <!-- 甲状腺功能 -->
    <div class="section-title" v-if="showThyroid">甲状腺功能</div>
    <el-row v-if="showThyroid" :gutter="16">
      <el-col :span="8">
        <el-form-item label="TSH (uIU/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.tsh" :disabled="disabled" class="exam-val" />
            <el-date-picker v-model="localData.tshCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="FT3 (pg/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.ft3" :disabled="disabled" class="exam-val" />
            <el-date-picker v-model="localData.ft3CheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="FT4 (ng/dL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.ft4" :disabled="disabled" class="exam-val" />
            <el-date-picker v-model="localData.ft4CheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="TPOAb (IU/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.tpoab" :disabled="disabled" class="exam-val" />
            <el-date-picker v-model="localData.tpoabCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="TgAb (IU/mL)" class="exam-with-date">
          <div class="exam-row">
            <el-input v-model="localData.tgab" :disabled="disabled" class="exam-val" />
            <el-date-picker v-model="localData.tgabCheckDate" :disabled="disabled" type="date" value-format="YYYY-MM-DD" placeholder="日期" class="exam-dt" />
          </div>
        </el-form-item>
      </el-col>
    </el-row>

    <!-- 常规实验室检查 -->
    <div class="section-title">常规实验室检查</div>
    <el-row :gutter="16">
      <el-col :span="12">
        <el-form-item label="血常规">
          <el-radio-group v-model="bloodState.result" :disabled="disabled" @change="syncRoutineState">
            <el-radio value="1">正常</el-radio>
            <el-radio value="2">异常</el-radio>
          </el-radio-group>
          <el-button link type="primary" size="small" style="margin-left: 12px" :disabled="false" @click="openLabPanel('BLOOD')">查看详情</el-button>
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <el-form-item label="尿常规">
          <el-radio-group v-model="urineState.result" :disabled="disabled" @change="syncRoutineState">
            <el-radio value="1">正常</el-radio>
            <el-radio value="2">异常</el-radio>
          </el-radio-group>
          <el-button link type="primary" size="small" style="margin-left: 12px" :disabled="false" @click="openLabPanel('URINE')">查看详情</el-button>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row v-if="bloodState.result === '2'" :gutter="16">
      <el-col :span="24">
        <el-form-item label="血常规异常">
          <el-input v-model="bloodState.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入血常规异常描述" @input="syncRoutineState" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row v-if="urineState.result === '2'" :gutter="16">
      <el-col :span="24">
        <el-form-item label="尿常规异常">
          <el-input v-model="urineState.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入尿常规异常描述" @input="syncRoutineState" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row :gutter="16">
      <el-col :span="12">
        <el-form-item label="乙肝三系">
          <el-radio-group v-model="hepatitisBState.result" :disabled="disabled" @change="syncHepatitisB">
            <el-radio value="1">正常</el-radio>
            <el-radio value="2">异常</el-radio>
          </el-radio-group>
          <el-button link type="primary" size="small" style="margin-left: 12px" :disabled="false" @click="openLabPanel('HEPB')">查看详情</el-button>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row v-if="hepatitisBState.result === '2'" :gutter="16">
      <el-col :span="12">
        <el-form-item label="乙肝三系异常">
          <el-select v-model="hepatitisBState.subtype" :disabled="disabled" placeholder="请选择" @change="syncHepatitisB">
            <el-option label="小三阳" value="小三阳" />
            <el-option label="大三阳" value="大三阳" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
      </el-col>
      <el-col v-if="hepatitisBState.subtype === '其他'" :span="12">
        <el-form-item label="异常说明">
          <el-input v-model="hepatitisBState.description" :disabled="disabled" maxlength="20"
                    placeholder="请输入异常说明" @input="syncHepatitisB" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row :gutter="16">
      <el-col :span="12">
        <el-form-item label="肝肾糖电解质">
          <el-radio-group v-model="liverKidneyState.result" :disabled="disabled" @change="syncLiverKidneyState">
            <el-radio value="1">正常</el-radio>
            <el-radio value="2">异常</el-radio>
          </el-radio-group>
          <el-button link type="primary" size="small" style="margin-left: 12px" :disabled="false" @click="openLabPanel('LIVER')">查看详情</el-button>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row v-if="liverKidneyState.result === '2'" :gutter="16">
      <el-col :span="24">
        <el-form-item label="肝肾糖电解质异常">
          <el-input v-model="liverKidneyState.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入肝肾糖电解质异常描述（支持OCR识别文本粘贴）" @input="syncLiverKidneyState" />
        </el-form-item>
      </el-col>
    </el-row>
    <el-row :gutter="16">
      <el-col :span="12">
        <el-form-item label="甲状腺功能">
          <el-radio-group v-model="thyroidFunctionState.result" :disabled="disabled" @change="syncThyroidFunctionState">
            <el-radio value="1">正常</el-radio>
            <el-radio value="2">异常</el-radio>
          </el-radio-group>
          <el-button link type="primary" size="small" style="margin-left: 12px" :disabled="false" @click="openLabPanel('THYROID')">查看详情</el-button>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row v-if="thyroidFunctionState.result === '2'" :gutter="16">
      <el-col :span="24">
        <el-form-item label="甲状腺功能异常">
          <el-input v-model="thyroidFunctionState.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入甲状腺功能异常描述" @input="syncThyroidFunctionState" />
        </el-form-item>
      </el-col>
    </el-row>

    <!-- 影像检查 -->
    <div class="section-title">影像检查</div>

    <!-- 甲状腺B超（左右侧详细评估） -->
    <template v-if="showGonBUlt">
      <div class="sub-section-title">甲状腺B超</div>

      <!-- 左侧甲状腺B超 -->
      <el-row :gutter="16">
        <el-col :span="24"><div class="sub-item-title">左侧甲状腺B超</div></el-col>
      </el-row>
      <el-row :gutter="16">
        <el-col :span="24">
          <el-form-item label="左侧甲状腺">
            <el-radio-group v-model="thyroidUltDetail.leftResult" :disabled="disabled" @change="syncThyroidUltDetail">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
      </el-row>
      <template v-if="thyroidUltDetail.leftResult === '2'">
        <el-row :gutter="16">
          <el-col :span="8">
            <el-form-item label="甲状腺结节">
              <el-select v-model="thyroidUltDetail.leftNoduleGrade" :disabled="disabled" placeholder="请选择分级" @change="syncThyroidUltDetail">
                <el-option label="一级" value="1" />
                <el-option label="二级" value="2" />
                <el-option label="三级" value="3" />
                <el-option label="四级" value="4" />
                <el-option label="五级" value="5" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="大小">
              <el-input v-model="thyroidUltDetail.leftSize" :disabled="disabled" placeholder="请输入大小" @input="syncThyroidUltDetail" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="弥漫性病变">
              <el-input v-model="thyroidUltDetail.leftDiffuseLesion" :disabled="disabled" placeholder="请输入弥漫性病变" @input="syncThyroidUltDetail" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="其他">
              <el-input v-model="thyroidUltDetail.leftOther" :disabled="disabled" placeholder="请输入其他" @input="syncThyroidUltDetail" />
            </el-form-item>
          </el-col>
        </el-row>
      </template>

      <!-- 右侧甲状腺B超 -->
      <el-row :gutter="16">
        <el-col :span="24"><div class="sub-item-title">右侧甲状腺B超</div></el-col>
      </el-row>
      <el-row :gutter="16">
        <el-col :span="24">
          <el-form-item label="右侧甲状腺">
            <el-radio-group v-model="thyroidUltDetail.rightResult" :disabled="disabled" @change="syncThyroidUltDetail">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
      </el-row>
      <template v-if="thyroidUltDetail.rightResult === '2'">
        <el-row :gutter="16">
          <el-col :span="8">
            <el-form-item label="甲状腺结节">
              <el-select v-model="thyroidUltDetail.rightNoduleGrade" :disabled="disabled" placeholder="请选择分级" @change="syncThyroidUltDetail">
                <el-option label="一级" value="1" />
                <el-option label="二级" value="2" />
                <el-option label="三级" value="3" />
                <el-option label="四级" value="4" />
                <el-option label="五级" value="5" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="大小">
              <el-input v-model="thyroidUltDetail.rightSize" :disabled="disabled" placeholder="请输入大小" @input="syncThyroidUltDetail" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="弥漫性病变">
              <el-input v-model="thyroidUltDetail.rightDiffuseLesion" :disabled="disabled" placeholder="请输入弥漫性病变" @input="syncThyroidUltDetail" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="其他">
              <el-input v-model="thyroidUltDetail.rightOther" :disabled="disabled" placeholder="请输入其他" @input="syncThyroidUltDetail" />
            </el-form-item>
          </el-col>
        </el-row>
      </template>
    </template>

    <!-- 性腺B超尺寸 -->
    <template v-if="showGonBUlt">
      <div class="sub-section-title">性腺B超</div>

      <!-- 男性 -->
      <template v-if="patientSex === '1'">
        <el-row :gutter="16">
          <el-col :span="24"><div class="sub-item-title">睾丸大小</div></el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="6">
            <el-form-item label="右侧长(cm)"><el-input v-model="gonBUltDetail.rightTestisLength" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="右侧宽(cm)"><el-input v-model="gonBUltDetail.rightTestisWidth" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="右侧高(cm)"><el-input v-model="gonBUltDetail.rightTestisHeight" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="右侧长径(cm)"><el-input v-model="gonBUltDetail.rightTestisLongDiameter" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="6">
            <el-form-item label="左侧长(cm)"><el-input v-model="gonBUltDetail.leftTestisLength" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="左侧宽(cm)"><el-input v-model="gonBUltDetail.leftTestisWidth" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="左侧高(cm)"><el-input v-model="gonBUltDetail.leftTestisHeight" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="左侧长径(cm)"><el-input v-model="gonBUltDetail.leftTestisLongDiameter" :disabled="disabled" @input="syncGonBUltDetail" /></el-form-item>
          </el-col>
        </el-row>
      </template>

      <!-- 女性 -->
      <template v-if="patientSex === '2'">
        <div class="gonbult-line">
          <span class="gonbult-label">检查时间：</span>
          <el-date-picker v-model="gonBUltDetail.checkDate" type="date" value-format="YYYY-MM-DD" placeholder="选择日期" :disabled="disabled" style="width: 160px" @change="syncGonBUltDetail" />
        </div>
        <div class="gonbult-line">
          <span class="gonbult-label">子宫三径约：</span>
          <el-input v-model="gonBUltDetail.uterusLength" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-x">×</span>
          <el-input v-model="gonBUltDetail.uterusWidth" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-x">×</span>
          <el-input v-model="gonBUltDetail.uterusHeight" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-unit">cm</span>
          <span class="gonbult-label">，宫颈长约：</span>
          <el-input v-model="gonBUltDetail.cervixLength" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-unit">cm</span>
          <span class="gonbult-label">，内膜厚度：</span>
          <el-input v-model="gonBUltDetail.endometriumThickness" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-unit">cm</span>
        </div>
        <div class="gonbult-line">
          <span class="gonbult-label">左侧卵巢大小约：</span>
          <el-input v-model="gonBUltDetail.leftOvaryLength" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-x">×</span>
          <el-input v-model="gonBUltDetail.leftOvaryWidth" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-x">×</span>
          <el-input v-model="gonBUltDetail.leftOvaryHeight" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-unit">cm</span>
        </div>
        <div class="gonbult-line">
          <span class="gonbult-label">右侧卵巢大小约：</span>
          <el-input v-model="gonBUltDetail.rightOvaryLength" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-x">×</span>
          <el-input v-model="gonBUltDetail.rightOvaryWidth" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-x">×</span>
          <el-input v-model="gonBUltDetail.rightOvaryHeight" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-unit">cm</span>
        </div>
        <div class="gonbult-line">
          <span class="gonbult-label">最大滤泡直径大小：</span>
          <el-input v-model="gonBUltDetail.maxFollicleDiameter" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
          <span class="gonbult-unit">cm</span>
        </div>
        <div class="gonbult-line">
          <span class="gonbult-label">有无囊肿：</span>
          <el-select v-model="gonBUltDetail.hasCyst" :disabled="disabled" style="width: 120px" @change="syncGonBUltDetail">
            <el-option label="无" value="0" />
            <el-option label="有" value="1" />
          </el-select>
        </div>
        <template v-if="gonBUltDetail.hasCyst === '1'">
          <div class="gonbult-line">
            <span class="gonbult-label">囊肿位置：</span>
            <el-input v-model="gonBUltDetail.cystSide" class="gonbult-text" :disabled="disabled" placeholder="如：左/右侧" @input="syncGonBUltDetail" />
            <span class="gonbult-label">，大小约：</span>
            <el-input v-model="gonBUltDetail.cystLength" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
            <span class="gonbult-x">×</span>
            <el-input v-model="gonBUltDetail.cystWidth" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
            <span class="gonbult-x">×</span>
            <el-input v-model="gonBUltDetail.cystHeight" class="gonbult-num" :disabled="disabled" @input="syncGonBUltDetail" />
            <span class="gonbult-unit">cm</span>
          </div>
        </template>
      </template>
    </template>

    <!-- 卵巢囊肿 -->
    <el-row v-if="showOvarianCyst" :gutter="16">
      <el-col :span="24">
        <el-form-item label="卵巢囊肿">
          <el-radio-group v-model="imagingState.ovarianCyst.result" :disabled="disabled" @change="syncImagingToData('ovarianCyst')">
            <el-radio value="1">正常</el-radio>
            <el-radio value="2">异常</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-col>
    </el-row>

    <!-- 垂体MRI -->
    <template v-if="showPituitaryMri">
      <div class="sub-section-title">垂体MRI</div>
      <el-row :gutter="16">
        <el-col :span="24">
          <el-form-item label="垂体MRI">
            <el-radio-group v-model="imagingState.pituitaryMri.result" :disabled="disabled" @change="syncImagingToData('pituitaryMri')">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col v-if="imagingState.pituitaryMri.result === '2'" :span="24">
          <el-form-item>
            <el-input v-model="imagingState.pituitaryMri.description" type="textarea" :rows="3"
              :disabled="disabled" placeholder="请输入垂体MRI异常描述" @input="syncImagingToData('pituitaryMri')" />
          </el-form-item>
        </el-col>
      </el-row>
    </template>

    <!-- 骨密度 -->
    <el-row v-if="showBonMinDen" :gutter="16">
      <el-col :span="24">
        <el-form-item label="骨密度">
          <el-radio-group v-model="imagingState.bonMinDen.result" :disabled="disabled" @change="syncImagingToData('bonMinDen')">
            <el-radio value="1">正常</el-radio>
            <el-radio value="2">异常</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-col>
      <el-col v-if="imagingState.bonMinDen.result === '2'" :span="24">
        <el-form-item>
          <el-input v-model="imagingState.bonMinDen.description" type="textarea" :rows="3"
            :disabled="disabled" placeholder="请输入骨密度异常描述" @input="syncImagingToData('bonMinDen')" />
        </el-form-item>
      </el-col>
    </el-row>

    <!-- ==================== MAS 专属影像 ==================== -->
    <template v-if="isMas">
      <div class="section-sub-title">MAS 专项影像</div>

      <el-row :gutter="16">
        <el-col :span="24">
          <el-form-item label="肾上腺B超">
            <el-radio-group v-model="imagingState.adrenalUlt.result" :disabled="disabled" @change="syncImagingToData('adrenalUlt')">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col v-if="imagingState.adrenalUlt.result === '2'" :span="24">
          <el-form-item><el-input v-model="imagingState.adrenalUlt.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入肾上腺B超异常描述" @input="syncImagingToData('adrenalUlt')" /></el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="16">
        <el-col :span="24">
          <el-form-item label="肾脏B超">
            <el-radio-group v-model="imagingState.renalUlt.result" :disabled="disabled" @change="syncImagingToData('renalUlt')">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col v-if="imagingState.renalUlt.result === '2'" :span="24">
          <el-form-item><el-input v-model="imagingState.renalUlt.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入肾脏B超异常描述" @input="syncImagingToData('renalUlt')" /></el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="16">
        <el-col :span="24">
          <el-form-item label="骨骼X线">
            <el-radio-group v-model="imagingState.boneXRay.result" :disabled="disabled" @change="syncImagingToData('boneXRay')">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col v-if="imagingState.boneXRay.result === '2'" :span="24">
          <el-form-item><el-input v-model="imagingState.boneXRay.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入骨骼X线异常描述" @input="syncImagingToData('boneXRay')" /></el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="16">
        <el-col :span="24">
          <el-form-item label="心脏B超">
            <el-radio-group v-model="imagingState.cardiacUlt.result" :disabled="disabled" @change="syncImagingToData('cardiacUlt')">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col v-if="imagingState.cardiacUlt.result === '2'" :span="24">
          <el-form-item><el-input v-model="imagingState.cardiacUlt.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入心脏B超异常描述" @input="syncImagingToData('cardiacUlt')" /></el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="16">
        <el-col :span="8">
          <el-form-item label="MR部位">
            <el-select v-model="imagingState.mrPart.raw" :disabled="disabled" placeholder="请选择" @change="syncImagingToData('mrPart')">
              <el-option label="头颅" value="头颅" />
              <el-option label="脊柱" value="脊柱" />
              <el-option label="四肢" value="四肢" />
              <el-option label="其他" value="其他" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="MR结果">
            <el-radio-group v-model="imagingState.mrResult.result" :disabled="disabled" @change="syncImagingToData('mrResult')">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col v-if="imagingState.mrResult.result === '2'" :span="24">
          <el-form-item><el-input v-model="imagingState.mrResult.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入MR异常描述" @input="syncImagingToData('mrResult')" /></el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="16">
        <el-col :span="8">
          <el-form-item label="CT部位">
            <el-select v-model="imagingState.ctPart.raw" :disabled="disabled" placeholder="请选择" @change="syncImagingToData('ctPart')">
              <el-option label="头颅" value="头颅" />
              <el-option label="脊柱" value="脊柱" />
              <el-option label="四肢" value="四肢" />
              <el-option label="其他" value="其他" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="CT结果">
            <el-radio-group v-model="imagingState.ctResult.result" :disabled="disabled" @change="syncImagingToData('ctResult')">
              <el-radio value="1">正常</el-radio>
              <el-radio value="2">异常</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col v-if="imagingState.ctResult.result === '2'" :span="24">
          <el-form-item><el-input v-model="imagingState.ctResult.description" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入CT异常描述" @input="syncImagingToData('ctResult')" /></el-form-item>
        </el-col>
      </el-row>
    </template>

    <!-- 影像放射检查（分模块上传） -->
    <div class="section-title">影像放射检查</div>

    <!-- 心电图：图片 + 备注 + 检查时间 -->
    <div class="imaging-block">
      <div class="imaging-block__title">心电图</div>
      <FileUpload :patient-id="patientId" category="ecg" :disabled="disabled" />
      <el-form-item label="心电图备注" class="imaging-block__item" label-width="100px">
        <el-input v-model="localData.ecgNote" type="textarea" :rows="2" :disabled="disabled" placeholder="请输入心电图备注" />
      </el-form-item>
      <el-form-item label="检查时间" class="imaging-block__item" label-width="100px">
        <el-date-picker
          v-model="localData.ecgCheckDate"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="选择心电图检查时间"
          :disabled="disabled"
        />
      </el-form-item>
    </div>

    <!-- 骨龄图片 -->
    <div class="imaging-block">
      <div class="imaging-block__title">骨龄图片</div>
      <FileUpload :patient-id="patientId" category="bone_age" :disabled="disabled" />
    </div>

    <!-- 脊柱全长片 -->
    <div class="imaging-block">
      <div class="imaging-block__title">脊柱全长片</div>
      <FileUpload :patient-id="patientId" category="spine" :disabled="disabled" />
    </div>

    <!-- 其他 -->
    <div class="imaging-block">
      <div class="imaging-block__title">其他</div>
      <FileUpload :patient-id="patientId" category="image" :disabled="disabled" />
    </div>

    <LabPanelDetailDialog v-model="labDialogVisible" :panel-code="activeLabPanel"
                          :patient-id="patientId" :readonly="disabled" />
  </div>
</template>

<script setup>
import { ref, reactive, computed, watch } from 'vue'
import FileUpload from '@/views/case/components/FileUpload.vue'
import LabPanelDetailDialog from '@/views/case/components/LabPanelDetailDialog.vue'

const props = defineProps({
  modelValue: { type: Object, default: () => ({}) },
  diseaseData: { type: Object, default: () => ({}) },
  disabled: { type: Boolean, default: false },
  diseaseType: { type: String, default: '' },
  patientId: { type: String, default: '' },
  patientSex: { type: String, default: '' }
})

const emit = defineEmits(['update:modelValue', 'update:diseaseData'])

// 疾病类型判断
const isDsd = computed(() => props.diseaseType === 'dsd')
const isCpp = computed(() => props.diseaseType === 'cpp')
const isFss = computed(() => props.diseaseType === 'fss')
const isSga = computed(() => props.diseaseType === 'sga')
const isSss = computed(() => props.diseaseType === 'sss')
const isMas = computed(() => props.diseaseType === 'mas')
const isEltm = computed(() => props.diseaseType === 'eltm')

// 区块条件显示
const showBasicHormones = computed(() => ['dsd', 'cpp', 'fss', 'sga', 'sss', 'eltm'].includes(props.diseaseType))
const showDsdHormones = computed(() => isDsd.value)
const showAdrenal = computed(() => ['dsd', 'fss', 'sga', 'sss', 'eltm'].includes(props.diseaseType))
const showProvocation = computed(() => ['dsd', 'cpp', 'eltm'].includes(props.diseaseType))
const showGhExcitation = computed(() => ['dsd', 'cpp', 'fss', 'sga', 'sss', 'eltm'].includes(props.diseaseType))
const showThyroid = computed(() => ['mas', 'eltm'].includes(props.diseaseType))
const showGonBUlt = computed(() => ['dsd', 'cpp', 'fss', 'sga', 'sss', 'mas', 'eltm'].includes(props.diseaseType))
const showPituitaryMri = computed(() => ['dsd', 'cpp', 'fss', 'sga', 'sss', 'mas', 'eltm'].includes(props.diseaseType))
const showThyroidUlt = computed(() => ['cpp', 'fss', 'sga', 'sss', 'mas', 'eltm'].includes(props.diseaseType))
const showBonMinDen = computed(() => ['fss', 'sga', 'sss'].includes(props.diseaseType))
const showOvarianCyst = computed(() => ['cpp', 'fss', 'sga', 'sss'].includes(props.diseaseType))

// 编码/解码：合并存储 "状态|描述"；历史“未查(0)”统一按“正常(1)”处理
function parseField(raw) {
  if (!raw) return { result: '1', description: '' }
  const idx = raw.indexOf('|')
  if (idx === -1) return { result: '1', description: raw } // 兼容旧纯文本数据
  const r = raw.substring(0, idx) || '1'
  return {
    result: r === '0' ? '1' : r,
    description: raw.substring(idx + 1)
  }
}
function encodeField(result, desc) {
  if (result === '2') return `2|${desc || ''}`
  return '1|'
}

// 影像检查状态（result + description 分离，默认正常）
function makeImagingState() {
  return {
    gonBUlt: { result: '1', description: '' },
    ovarianCyst: { result: '1', description: '' },
    pituitaryMri: { result: '1', description: '' },
    thyroidUlt: { result: '1', description: '' },
    bonMinDen: { result: '1', description: '' },
    adrenalUlt: { result: '1', description: '' },
    renalUlt: { result: '1', description: '' },
    boneXRay: { result: '1', description: '' },
    cardiacUlt: { result: '1', description: '' },
    mrPart: { raw: '' },
    mrResult: { result: '1', description: '' },
    ctPart: { raw: '' },
    ctResult: { result: '1', description: '' }
  }
}
const imagingState = reactive(makeImagingState())

const gonBUltDetail = reactive({
  // 检查时间
  checkDate: '',
  // 子宫（女性）
  uterusLength: '', uterusWidth: '', uterusHeight: '',
  cervixLength: '', endometriumThickness: '',
  // 卵巢（女性）
  leftOvaryLength: '', leftOvaryWidth: '', leftOvaryHeight: '',
  rightOvaryLength: '', rightOvaryWidth: '', rightOvaryHeight: '',
  maxFollicleDiameter: '',
  hasCyst: '0', cystSide: '', cystLength: '', cystWidth: '', cystHeight: '',
  // 睾丸（男性）
  rightTestisLength: '', rightTestisWidth: '', rightTestisHeight: '', rightTestisLongDiameter: '',
  leftTestisLength: '', leftTestisWidth: '', leftTestisHeight: '', leftTestisLongDiameter: ''
})

// 血常规/尿常规状态（默认正常）
const bloodState = reactive({ result: '1', description: '' })
const urineState = reactive({ result: '1', description: '' })

// 肝肾糖电解质状态（默认正常）
const liverKidneyState = reactive({ result: '1', description: '' })

function syncLiverKidneyState() {
  localData.liverKidneyElectrolyte = encodeField(liverKidneyState.result, liverKidneyState.description)
}

// 兼容旧纯文本数据：非空且无分隔符时按“异常+描述”保留
function parseLiverKidney(raw) {
  if (!raw) return { result: '1', description: '' }
  if (raw.indexOf('|') === -1) return { result: '2', description: raw }
  return parseField(raw)
}

function loadLiverKidneyState() {
  const l = parseLiverKidney(localData.liverKidneyElectrolyte)
  liverKidneyState.result = l.result
  liverKidneyState.description = l.description
}

// 甲状腺功能状态（默认正常，复用 thyroidFunction 字段）
const thyroidFunctionState = reactive({ result: '1', description: '' })

function syncThyroidFunctionState() {
  localData.thyroidFunction = encodeField(thyroidFunctionState.result, thyroidFunctionState.description)
}

function parseThyroidFunction(raw) {
  if (!raw) return { result: '1', description: '' }
  if (raw.indexOf('|') === -1) return { result: '2', description: raw }
  return parseField(raw)
}

function loadThyroidFunctionState() {
  const t = parseThyroidFunction(localData.thyroidFunction)
  thyroidFunctionState.result = t.result
  thyroidFunctionState.description = t.description
}

// 组合项目明细弹窗
const labDialogVisible = ref(false)
const activeLabPanel = ref('')

function openLabPanel(panelCode) {
  activeLabPanel.value = panelCode
  labDialogVisible.value = true
}

// 乙肝三系状态（兼容旧值：阴性/HBSAb阳性/小三阳/大三阳）
const hepatitisBState = reactive({ result: '1', subtype: '', description: '' })

function syncHepatitisB() {
  if (hepatitisBState.result === '2') {
    if (hepatitisBState.subtype === '其他') {
      localData.hepatitisB = hepatitisBState.description
        ? '其他：' + hepatitisBState.description
        : '其他'
    } else {
      localData.hepatitisB = hepatitisBState.subtype || '异常'
    }
  } else {
    // 正常（含历史“未查”）统一存为阴性
    localData.hepatitisB = '阴性'
  }
}

function parseHepatitisB(raw) {
  if (!raw || raw === '未查') return { result: '1', subtype: '', description: '' }
  if (raw === '阴性' || raw === 'HBSAb阳性' || raw === '正常') return { result: '1', subtype: '', description: '' }
  if (raw === '小三阳' || raw === '大三阳') return { result: '2', subtype: raw, description: '' }
  if (raw === '异常') return { result: '2', subtype: '', description: '' }
  if (raw === '其他') return { result: '2', subtype: '其他', description: '' }
  if (raw.startsWith('其他：')) return { result: '2', subtype: '其他', description: raw.substring(3) }
  return { result: '2', subtype: '其他', description: raw }
}

function loadHepatitisBState() {
  const h = parseHepatitisB(localData.hepatitisB)
  hepatitisBState.result = h.result
  hepatitisBState.subtype = h.subtype
  hepatitisBState.description = h.description
}

function syncRoutineState() {
  localData.bloodRoutine = encodeField(bloodState.result, bloodState.description)
  localData.urineRoutine = encodeField(urineState.result, urineState.description)
}

function loadRoutineState() {
  const b = parseField(localData.bloodRoutine)
  bloodState.result = b.result
  bloodState.description = b.description
  const u = parseField(localData.urineRoutine)
  urineState.result = u.result
  urineState.description = u.description
}

// 甲状腺B超左右侧细节（CPP，默认正常）
const thyroidUltDetail = reactive({
  leftResult: '1',
  leftNoduleGrade: '',
  leftSize: '',
  leftDiffuseLesion: '',
  leftOther: '',
  rightResult: '1',
  rightNoduleGrade: '',
  rightSize: '',
  rightDiffuseLesion: '',
  rightOther: ''
})

function syncGonBUltDetail() {
  localData.gonBUltDetail = JSON.stringify({ ...gonBUltDetail })
}

function parseGonBUltDetail(json) {
  if (!json) return
  try {
    const obj = JSON.parse(json)
    Object.keys(gonBUltDetail).forEach(k => {
      if (obj[k] !== undefined) gonBUltDetail[k] = obj[k]
    })
  } catch { /* ignore parse errors */ }
}

function syncThyroidUltDetail() {
  // 非异常状态时清空隐藏的异常明细，避免残留旧数据
  if (thyroidUltDetail.leftResult !== '2') {
    thyroidUltDetail.leftNoduleGrade = ''
    thyroidUltDetail.leftSize = ''
    thyroidUltDetail.leftDiffuseLesion = ''
    thyroidUltDetail.leftOther = ''
  }
  if (thyroidUltDetail.rightResult !== '2') {
    thyroidUltDetail.rightNoduleGrade = ''
    thyroidUltDetail.rightSize = ''
    thyroidUltDetail.rightDiffuseLesion = ''
    thyroidUltDetail.rightOther = ''
  }
  localData.thyroidUltDetail = JSON.stringify({ ...thyroidUltDetail })
}

function parseThyroidUltDetail(json) {
  if (!json) return
  try {
    const obj = JSON.parse(json)
    Object.keys(thyroidUltDetail).forEach(k => {
      if (obj[k] !== undefined) thyroidUltDetail[k] = obj[k]
    })
  } catch { /* ignore parse errors */ }
}

// 从 localData（4个主表字段）加载到 imagingState
function loadImagingFromLocalData() {
  ;['gonBUlt', 'pituitaryMri', 'thyroidUlt', 'bonMinDen'].forEach(field => {
    const parsed = parseField(localData[field])
    imagingState[field].result = parsed.result
    imagingState[field].description = parsed.description
  })
}
// 从 diseaseData（MAS字段）加载到 imagingState
function loadImagingFromDiseaseData() {
  const masFields = ['adrenalUlt', 'renalUlt', 'boneXRay', 'cardiacUlt', 'mrResult', 'ctResult']
  masFields.forEach(field => {
    const raw = props.diseaseData[field]
    if (raw !== undefined && raw !== null) {
      const parsed = parseField(raw)
      imagingState[field].result = parsed.result
      imagingState[field].description = parsed.description
    }
  })
  // MR/CT 部位（plain text, no encoding）
  if (props.diseaseData.mrPart) imagingState.mrPart.raw = props.diseaseData.mrPart
  if (props.diseaseData.ctPart) imagingState.ctPart.raw = props.diseaseData.ctPart
}

// 同步影像状态到对应存储
function syncImagingToData(field) {
  // 4个主表字段 → localData → modelValue
  if (['gonBUlt', 'pituitaryMri', 'thyroidUlt', 'bonMinDen'].includes(field)) {
    localData[field] = encodeField(imagingState[field].result, imagingState[field].description)
    return
  }
  // MR/CT 部位
  if (field === 'mrPart' || field === 'ctPart') {
    emit('update:diseaseData', { ...props.diseaseData, [field]: imagingState[field].raw })
    return
  }
  // MAS 影像字段 → diseaseData
  const encoded = encodeField(imagingState[field].result, imagingState[field].description)
  emit('update:diseaseData', { ...props.diseaseData, [field]: encoded })
}

const localData = reactive({
  lh: '', lhCheckDate: '',
  fsh: '', fshCheckDate: '',
  e2: '', e2CheckDate: '',
  t: '', tCheckDate: '',
  prl: '', prlCheckDate: '',
  dht: '', dhtCheckDate: '',
  ft: '', ftCheckDate: '',
  shbg: '', shbgCheckDate: '',
  amh: '', amhCheckDate: '',
  inhb: '', inhbCheckDate: '',
  igf1: '', igf1CheckDate: '',
  igfbp3: '', igfbp3CheckDate: '',
  fasBloodGlu: '', fasBloodGluCheckDate: '',
  fasInsulin: '', fasInsulinCheckDate: '',
  glyHem: '', glyHemCheckDate: '', glyHemA: '', glyHemACheckDate: '',
  acth: '', acthCheckDate: '',
  cortisol: '', cortisolCheckDate: '',
  ohp: '', ohpCheckDate: '',
  dheas: '', dheasCheckDate: '',
  androstenedione: '', androstenedioneCheckDate: '',
  afp: '', afpCheckDate: '', cea: '', ceaCheckDate: '',
  hcg: '', hcgCheckDate: '',
  hcgt: '', hcgtCheckDate: '',
  hcgdht: '', hcgdhtCheckDate: '',
  hcgad: '', hcgadCheckDate: '',
  lhMax: '', lhMaxCheckDate: '',
  fshMax: '', fshMaxCheckDate: '',
  gh: '', ghCheckDate: '',
  tsh: '', tshCheckDate: '',
  ft3: '', ft3CheckDate: '',
  ft4: '', ft4CheckDate: '',
  tpoab: '', tpoabCheckDate: '',
  tgab: '', tgabCheckDate: '',
  gonBUlt: '1|', pituitaryMri: '1|', thyroidUlt: '1|', bonMinDen: '1|',
  gonBUltDetail: '',
  thyroidUltDetail: '',
  thyroidFunction: '1|',
  bloodRoutine: '1|', urineRoutine: '1|', hepatitisB: '阴性', liverKidneyElectrolyte: '1|',
  ecgNote: '', ecgCheckDate: ''
})

watch(() => props.modelValue, (val) => {
  if (val && typeof val === 'object') {
    Object.keys(localData).forEach(key => {
      if (val[key] !== undefined && val[key] !== null) {
        localData[key] = val[key]
      }
    })
    // 主表状态字段：历史“未查(0)/空”按“正常(1)”归一化
    ;['gonBUlt', 'pituitaryMri', 'thyroidUlt', 'bonMinDen', 'bloodRoutine', 'urineRoutine'].forEach(field => {
      const p = parseField(localData[field])
      localData[field] = encodeField(p.result, p.description)
    })
    loadImagingFromLocalData()
    loadRoutineState()
    loadHepatitisBState()
    // 肝肾糖电解质：编码归一化（旧纯文本按异常保留）
    const liver = parseLiverKidney(localData.liverKidneyElectrolyte)
    localData.liverKidneyElectrolyte = encodeField(liver.result, liver.description)
    loadLiverKidneyState()
    // 甲状腺功能：编码归一化（旧纯文本按异常保留）
    const thyroid = parseThyroidFunction(localData.thyroidFunction)
    localData.thyroidFunction = encodeField(thyroid.result, thyroid.description)
    loadThyroidFunctionState()
    // 乙肝：非异常（含历史未查）统一归一为“阴性”
    if (hepatitisBState.result !== '2') {
      localData.hepatitisB = '阴性'
    }
    parseGonBUltDetail(val.gonBUltDetail)
    parseThyroidUltDetail(val.thyroidUltDetail)
  }
}, { immediate: true, deep: true })

// 监听 diseaseData 变化（MAS影像字段加载）
watch(() => props.diseaseData, (val) => {
  if (val && typeof val === 'object') {
    loadImagingFromDiseaseData()
  }
}, { immediate: true, deep: true })

watch(localData, () => {
  emit('update:modelValue', { ...localData })
}, { deep: true })
</script>

<style scoped>
.baseline-exam-form {
  padding: 0;
}

.section-title {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin: 16px 0 12px 0;
  padding-left: 10px;
  border-left: 3px solid #409eff;
}

.sub-section-title {
  font-size: 13px;
  font-weight: 500;
  color: #606266;
  margin: 12px 0 8px 0;
  padding-left: 10px;
  border-left: 2px solid #67c23a;
}

.sub-item-title {
  font-size: 12px;
  font-weight: 500;
  color: #909399;
  margin: 8px 0 4px 0;
  padding-left: 6px;
}

.gonbult-line {
  display: flex;
  align-items: center;
  gap: 4px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}

.gonbult-label {
  color: #606266;
  font-size: 14px;
  white-space: nowrap;
}

.gonbult-x {
  color: #909399;
  margin: 0 2px;
}

.gonbult-unit {
  color: #606266;
  margin-left: 4px;
  white-space: nowrap;
}

.gonbult-num {
  width: 80px;
}

.gonbult-text {
  width: 140px;
}

.exam-row {
  display: flex;
  gap: 6px;
  width: 100%;
}

.exam-val {
  flex: 1;
  min-width: 0;
}

.exam-dt {
  flex-shrink: 0;
  width: 140px;
}
.imaging-block {
  margin-bottom: 18px;
  padding: 12px 14px;
  border: 1px solid #ebeef5;
  border-radius: 6px;
}
.imaging-block__title {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 10px;
}
.imaging-block__item {
  margin-top: 10px;
  margin-bottom: 0;
}
</style>
