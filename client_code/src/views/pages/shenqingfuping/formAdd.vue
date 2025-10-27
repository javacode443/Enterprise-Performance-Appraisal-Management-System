
<template>
	<div class="app-contain" :style='{"minHeight":"100vh","padding":"0","margin":"20px auto 60px","borderRadius":"0px","background":"#fff","width":"76%","position":"relative","height":"100%"}'>
		<div class="bread_view">
			<el-breadcrumb separator=">" class="breadcrumb">
				<el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
				<el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
			</el-breadcrumb>
		</div>
		<el-form ref="formRef" :model="form" class="add_form" label-width="120px" :rules="rules">
			<el-row>
				<el-col :span="8">
					<el-form-item label="项目名称" prop="xiangmumingcheng">
						<el-input class="list_inp" v-model="form.xiangmumingcheng" placeholder="项目名称"
							 type="text" 							:readonly="!isAdd||disabledForm.xiangmumingcheng?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="考核类别" prop="kaoheleibie">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.kaoheleibie?true:false"
							v-model="form.kaoheleibie" 
							placeholder="请选择考核类别"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in kaoheleibieLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="项目图片" prop="xiangmutupian">
						<uploads
							:disabled="!isAdd||disabledForm.xiangmutupian?true:false"
							action="file/upload" 
							tip="请上传项目图片" 
							:limit="3" 
							style="width: 100%;text-align: left;"
							:fileUrls="form.xiangmutupian?form.xiangmutupian:''" 
							@change="xiangmutupianUploadSuccess">
						</uploads>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="自评评分" prop="zipingpingfen">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.zipingpingfen?true:false"
							v-model="form.zipingpingfen" 
							placeholder="请选择自评评分"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in zipingpingfenLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="员工账号" prop="yuangongzhanghao">
						<el-input class="list_inp" v-model="form.yuangongzhanghao" placeholder="员工账号"
							 type="text" 							:readonly="!isAdd||disabledForm.yuangongzhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="员工姓名" prop="yuangongxingming">
						<el-input class="list_inp" v-model="form.yuangongxingming" placeholder="员工姓名"
							 type="text" 							:readonly="!isAdd||disabledForm.yuangongxingming?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="企业名称" prop="qiyemingcheng">
						<el-input class="list_inp" v-model="form.qiyemingcheng" placeholder="企业名称"
							 type="text" 							:readonly="!isAdd||disabledForm.qiyemingcheng?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="互评分数" prop="hupingfenshu">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.hupingfenshu?true:false"
							v-model="form.hupingfenshu" 
							placeholder="请选择互评分数"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in hupingfenshuLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="互评员工" prop="hupingyuangong">
						<el-input class="list_inp" v-model="form.hupingyuangong" placeholder="互评员工"
							 type="text" 							:readonly="!isAdd||disabledForm.hupingyuangong?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="组长账号" prop="zuzhangzhanghao">
						<el-input class="list_inp" v-model="form.zuzhangzhanghao" placeholder="组长账号"
							 type="text" 							:readonly="!isAdd||disabledForm.zuzhangzhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="组长姓名" prop="zuzhangxingming">
						<el-input class="list_inp" v-model="form.zuzhangxingming" placeholder="组长姓名"
							 type="text" 							:readonly="!isAdd||disabledForm.zuzhangxingming?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="小组扣分" prop="xiaozukoufen">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.xiaozukoufen?true:false"
							v-model="form.xiaozukoufen" 
							placeholder="请选择小组扣分"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in xiaozukoufenLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="领导账号" prop="lingdaozhanghao">
						<el-input class="list_inp" v-model="form.lingdaozhanghao" placeholder="领导账号"
							 type="text" 							:readonly="!isAdd||disabledForm.lingdaozhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="领导姓名" prop="lingdaoxingming">
						<el-input class="list_inp" v-model="form.lingdaoxingming" placeholder="领导姓名"
							 type="text" 							:readonly="!isAdd||disabledForm.lingdaoxingming?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="领导评分" prop="lingdaopingfen">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.lingdaopingfen?true:false"
							v-model="form.lingdaopingfen" 
							placeholder="请选择领导评分"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in lingdaopingfenLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="分数统计" prop="fenshutongji">
						<el-input class="list_inp" v-model="form.fenshutongji" placeholder="分数统计"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshutongji?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="考核结果" prop="kaohejieguo">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.kaohejieguo?true:false"
							v-model="form.kaohejieguo" 
							placeholder="请选择考核结果"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in kaohejieguoLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="项目说明" prop="xiangmushuoming">
						<el-input v-model="form.xiangmushuoming" placeholder="项目说明" type="textarea"
						:readonly="!isAdd||disabledForm.xiangmushuoming?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="自评依据" prop="zipingyiju">
						<el-input v-model="form.zipingyiju" placeholder="自评依据" type="textarea"
						:readonly="!isAdd||disabledForm.zipingyiju?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="互评依据" prop="hupingyiju">
						<el-input v-model="form.hupingyiju" placeholder="互评依据" type="textarea"
						:readonly="!isAdd||disabledForm.hupingyiju?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="扣分依据" prop="koufenyiju">
						<el-input v-model="form.koufenyiju" placeholder="扣分依据" type="textarea"
						:readonly="!isAdd||disabledForm.koufenyiju?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="评分依据" prop="pingfenyiju">
						<el-input v-model="form.pingfenyiju" placeholder="评分依据" type="textarea"
						:readonly="!isAdd||disabledForm.pingfenyiju?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="复核依据" prop="fuheyiju">
						<el-input v-model="form.fuheyiju" placeholder="复核依据" type="textarea"
						:readonly="!isAdd||disabledForm.fuheyiju?true:false"
						/>
					</el-form-item>
				</el-col>
			</el-row>
			<div class="formModel_btn_box">
				<el-button class="formModel_cancel" @click="backClick">取消</el-button>
				<el-button class="formModel_confirm" @click="save"
					type="success"
					>
					保存
				</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		watch,
		onUnmounted,
		onMounted,
		nextTick,
		computed
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const route = useRoute()
	const router = useRouter()
	//基础信息
	const tableName = 'shenqingfuping'
	const formName = '申请复评'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//form表单
	const form = ref({
		xiangmumingcheng: '',
		kaoheleibie: '',
		xiangmutupian: '',
		xiangmushuoming: '',
		zipingpingfen: '',
		zipingyiju: '',
		yuangongzhanghao: '',
		yuangongxingming: '',
		qiyemingcheng: '',
		hupingfenshu: '',
		hupingyiju: '',
		hupingyuangong: '',
		zuzhangzhanghao: '',
		zuzhangxingming: '',
		xiaozukoufen: '',
		koufenyiju: '',
		sfsh: '待审核',
		shhf: '',
		lingdaozhanghao: '',
		lingdaoxingming: '',
		lingdaopingfen: '',
		pingfenyiju: '',
		fenshutongji: '',
		kaohejieguo: '',
		fuheyiju: '',
	})
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const disabledForm = ref({
		xiangmumingcheng : false,
		kaoheleibie : false,
		xiangmutupian : false,
		xiangmushuoming : false,
		zipingpingfen : false,
		zipingyiju : false,
		yuangongzhanghao : false,
		yuangongxingming : false,
		qiyemingcheng : false,
		hupingfenshu : false,
		hupingyiju : false,
		hupingyuangong : false,
		zuzhangzhanghao : false,
		zuzhangxingming : false,
		xiaozukoufen : false,
		koufenyiju : false,
		sfsh : false,
		shhf : false,
		lingdaozhanghao : false,
		lingdaoxingming : false,
		lingdaopingfen : false,
		pingfenyiju : false,
		fenshutongji : false,
		kaohejieguo : false,
		fuheyiju : false,
	})
	const isAdd = ref(false)
	//表单验证
	//匹配整数
	const validateIntNumber = (rule, value, callback) => {
		if (!value) {
			callback();
		} else if (!context?.$toolUtil.isIntNumer(value)) {
			callback(new Error("请输入整数"));
		} else {
			callback();
		}
	}
	//匹配数字
	const validateNumber = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isNumber(value)) {
			callback(new Error("请输入数字"));
		} else {
			callback();
		}
	}
	//匹配手机号码
	const validateMobile = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isMobile(value)) {
			callback(new Error("请输入正确的手机号码"));
		} else {
			callback();
		}
	}
	//匹配电话号码
	const validatePhone = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isPhone(value)) {
			callback(new Error("请输入正确的电话号码"));
		} else {
			callback();
		}
	}
	//匹配邮箱
	const validateEmail = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isEmail(value)) {
			callback(new Error("请输入正确的邮箱地址"));
		} else {
			callback();
		}
	}
	//匹配身份证
	const validateIdCard = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.checkIdCard(value)) {
			callback(new Error("请输入正确的身份证号码"));
		} else {
			callback();
		}
	}
	//匹配网站地址
	const validateUrl = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isURL(value)) {
			callback(new Error("请输入正确的URL地址"));
		} else {
			callback();
		}
	}
	const rules = ref({
		xiangmumingcheng: [
		],
		kaoheleibie: [
		],
		xiangmutupian: [
		],
		xiangmushuoming: [
		],
		zipingpingfen: [
			{ validator: validateIntNumber, trigger: 'blur' },
		],
		zipingyiju: [
		],
		yuangongzhanghao: [
		],
		yuangongxingming: [
		],
		qiyemingcheng: [
		],
		hupingfenshu: [
		],
		hupingyiju: [
		],
		hupingyuangong: [
		],
		zuzhangzhanghao: [
		],
		zuzhangxingming: [
		],
		xiaozukoufen: [
		],
		koufenyiju: [
		],
		sfsh: [
		],
		shhf: [
		],
		lingdaozhanghao: [
		],
		lingdaoxingming: [
		],
		lingdaopingfen: [
		],
		pingfenyiju: [
		],
		fenshutongji: [
		],
		kaohejieguo: [
		],
		fuheyiju: [
		],
	})
	//考核类别列表
	const kaoheleibieLists = ref([])
	//项目图片上传回调
	const xiangmutupianUploadSuccess=(e)=>{
		form.value.xiangmutupian = e
	}
	//自评评分列表
	const zipingpingfenLists = ref([])
	//互评分数列表
	const hupingfenshuLists = ref([])
	//小组扣分列表
	const xiaozukoufenLists = ref([])
	//领导评分列表
	const lingdaopingfenLists = ref([])
	//考核结果列表
	const kaohejieguoLists = ref([])
	//methods

	//methods
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init = (formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null) => {
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			getInfo()
		}else if(formType == 'logistics'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'reply'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'cross'){
			isAdd.value = true
			// getInfo()
			for(let x in row){
				if(x=='xiangmumingcheng'){
					form.value.xiangmumingcheng = row[x];
					disabledForm.value.xiangmumingcheng = true;
					continue;
				}
				if(x=='kaoheleibie'){
					form.value.kaoheleibie = row[x];
					disabledForm.value.kaoheleibie = true;
					continue;
				}
				if(x=='xiangmutupian'){
					form.value.xiangmutupian = row[x];
					disabledForm.value.xiangmutupian = true;
					continue;
				}
				if(x=='xiangmushuoming'){
					form.value.xiangmushuoming = row[x];
					disabledForm.value.xiangmushuoming = true;
					continue;
				}
				if(x=='zipingpingfen'){
					form.value.zipingpingfen = row[x];
					disabledForm.value.zipingpingfen = true;
					continue;
				}
				if(x=='zipingyiju'){
					form.value.zipingyiju = row[x];
					disabledForm.value.zipingyiju = true;
					continue;
				}
				if(x=='yuangongzhanghao'){
					form.value.yuangongzhanghao = row[x];
					disabledForm.value.yuangongzhanghao = true;
					continue;
				}
				if(x=='yuangongxingming'){
					form.value.yuangongxingming = row[x];
					disabledForm.value.yuangongxingming = true;
					continue;
				}
				if(x=='qiyemingcheng'){
					form.value.qiyemingcheng = row[x];
					disabledForm.value.qiyemingcheng = true;
					continue;
				}
				if(x=='hupingfenshu'){
					form.value.hupingfenshu = row[x];
					disabledForm.value.hupingfenshu = true;
					continue;
				}
				if(x=='hupingyiju'){
					form.value.hupingyiju = row[x];
					disabledForm.value.hupingyiju = true;
					continue;
				}
				if(x=='hupingyuangong'){
					form.value.hupingyuangong = row[x];
					disabledForm.value.hupingyuangong = true;
					continue;
				}
				if(x=='zuzhangzhanghao'){
					form.value.zuzhangzhanghao = row[x];
					disabledForm.value.zuzhangzhanghao = true;
					continue;
				}
				if(x=='zuzhangxingming'){
					form.value.zuzhangxingming = row[x];
					disabledForm.value.zuzhangxingming = true;
					continue;
				}
				if(x=='xiaozukoufen'){
					form.value.xiaozukoufen = row[x];
					disabledForm.value.xiaozukoufen = true;
					continue;
				}
				if(x=='koufenyiju'){
					form.value.koufenyiju = row[x];
					disabledForm.value.koufenyiju = true;
					continue;
				}
				if(x=='lingdaozhanghao'){
					form.value.lingdaozhanghao = row[x];
					disabledForm.value.lingdaozhanghao = true;
					continue;
				}
				if(x=='lingdaoxingming'){
					form.value.lingdaoxingming = row[x];
					disabledForm.value.lingdaoxingming = true;
					continue;
				}
				if(x=='lingdaopingfen'){
					form.value.lingdaopingfen = row[x];
					disabledForm.value.lingdaopingfen = true;
					continue;
				}
				if(x=='pingfenyiju'){
					form.value.pingfenyiju = row[x];
					disabledForm.value.pingfenyiju = true;
					continue;
				}
				if(x=='fenshutongji'){
					form.value.fenshutongji = row[x];
					disabledForm.value.fenshutongji = true;
					continue;
				}
				if(x=='kaohejieguo'){
					form.value.kaohejieguo = row[x];
					disabledForm.value.kaohejieguo = true;
					continue;
				}
				if(x=='fuheyiju'){
					form.value.fuheyiju = row[x];
					disabledForm.value.fuheyiju = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
			form.value.sfsh='待审核'
		}
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('yuangongzhanghao') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.yuangongzhanghao = json.yuangongzhanghao
				disabledForm.value.yuangongzhanghao = true;
			}
			if(json.hasOwnProperty('yuangongxingming') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.yuangongxingming = json.yuangongxingming
				disabledForm.value.yuangongxingming = true;
			}
			if(json.hasOwnProperty('qiyemingcheng') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.qiyemingcheng = json.qiyemingcheng
				disabledForm.value.qiyemingcheng = true;
			}
			if(json.hasOwnProperty('lingdaozhanghao') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.lingdaozhanghao = json.lingdaozhanghao
				disabledForm.value.lingdaozhanghao = true;
			}
			if(json.hasOwnProperty('lingdaoxingming') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.lingdaoxingming = json.lingdaoxingming
				disabledForm.value.lingdaoxingming = true;
			}
		})
		context?.$http({
			url: `option/kaoheleibie/kaoheleibie`,
			method: 'get'
		}).then(res=>{
			kaoheleibieLists.value = res.data.data
		})
		zipingpingfenLists.value = "1,2,3,4,5".split(',')
		hupingfenshuLists.value = "1,2,3,4,5".split(',')
		xiaozukoufenLists.value = "-1,-2,-3,-4,-5".split(',')
		lingdaopingfenLists.value = "1,2,3,4,5".split(',')
		kaohejieguoLists.value = "A,B,C,D".split(',')
	}
	//初始化
	//取消
	const backClick = () => {
		history.back()
	}
	//提交
	const save=()=>{
		if(form.value.xiangmutupian!=null) {
			form.value.xiangmutupian = form.value.xiangmutupian.replace(new RegExp(context?.$config.url,"g"),"");
		}
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = context?.$toolUtil.storageGet('userid')
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(res=>{
								context?.$toolUtil.message(`操作成功`,'success',()=>{
									history.back()
								})
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(res=>{
						context?.$toolUtil.message(`操作成功`,'success',()=>{
							history.back()
						})
					})
				}
			}
		})
	}
	//修改跨表数据
	const changeCrossData=(row)=>{
		context?.$http({
			url: `${crossTable.value}/update`,
			method: 'post',
			data: row
		}).then(res=>{})
	}
	onMounted(()=>{
		type.value = route.query.type?route.query.type:'add'
		let row = null
		let table = null
		let statusColumnName = null
		let tips = null
		let statusColumnValue = null
		if(type.value == 'cross'){
			row = context?.$toolUtil.storageGet('crossObj')?JSON.parse(context?.$toolUtil.storageGet('crossObj')):{}
			table = context?.$toolUtil.storageGet('crossTable')
			statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
			tips = context?.$toolUtil.storageGet('crossTips')
			statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
		}
		init(route.query.id?route.query.id:null, type.value,'', row, table, statusColumnName, tips, statusColumnValue)
	})
	
</script>
<style lang="scss" scoped>
	// 面包屑盒子
	.bread_view {
		border-radius: 0px;
		padding: 12px 0px;
		margin: 0px auto;
		background: none;
		width: 100%;
		border-color: #eee;
		border-width: 0 0 0px;
		position: relative;
		border-style: solid;
		:deep(.breadcrumb) {
			font-size: 14px;
			line-height: 1;
			.el-breadcrumb__separator {
				margin: 0 9px;
				color: #999;
				font-weight: 500;
			}
			.first_breadcrumb {
				.el-breadcrumb__inner {
					color: #333;
					display: inline-block;
				}
			}
			.second_breadcrumb {
				.el-breadcrumb__inner {
					color: #999;
					display: inline-block;
				}
			}
		}
	}
	// 表单
	.add_form{
		border: 1px solid #ddd;
		border-radius: 0px;
		padding: 40px 7% 50px;
		background: #fff;
		// form item
		:deep(.el-form-item) {
			border: 0px solid #eee;
			padding: 6px 0;
			margin: 0 0 20px 0;
			background: none;
			display: flex;
			//label
			.el-form-item__label {
			 background: none;
			 display: block;
			 width: auto;
			 min-width: 150px;
			 text-align: right;
			}
			// 内容盒子
			.el-form-item__content {
				display: flex;
				width: calc(100% - 150px);
				justify-content: flex-start;
				align-items: center;
				flex-wrap: wrap;
				// 输入框
				.list_inp {
					padding: 0 10px;
					background: #fff;
					width: auto;
					border-color: #ccc;
					border-width: 1px;
					line-height: 36px;
					box-sizing: border-box;
					border-style: solid;
					min-width: 100%;
					height: 36px;
					//去掉默认样式
					.el-input__wrapper{
						border: none;
						box-shadow: none;
						background: none;
						border-radius: 0;
						height: 100%;
						padding: 0;
					}
					.is-focus {
						box-shadow: none !important;
					}
				}
				// 下拉框
				.list_sel {
					border-radius: 0px;
					padding: 0 10px;
					background: #fff;
					width: auto;
					border-color: #ccc;
					border-width: 1px;
					line-height: 36px;
					box-sizing: border-box;
					border-style: solid;
					min-width: 100%;
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
							.el-input__wrapper{
								border: none;
								box-shadow: none;
								background: none;
								border-radius: 0;
								height: 100%;
								padding: 0;
							}
							.is-focus {
								box-shadow: none !important;
							}
						}
					}
				}
				// 长文本
				.el-textarea__inner {
					border: 1px solid #ccc;
					border-radius: 0px;
					padding: 12px;
					color: #666;
					background: #fff;
					width: 100%;
					font-size: 14px;
					min-height: 120px;
				}
				//图片上传样式
				.el-upload-list  {
					//提示语
					.el-upload__tip {
						margin: 7px 0 0;
						color: #999;
						display: flex;
						font-size: 14px;
						justify-content: flex-start;
						align-items: center;
					}
					//外部盒子
					.el-upload--picture-card {
						border: 1px solid #ccc;
						cursor: pointer;
						border-radius: 0px;
						background: #fff;
						width: 150px;
						line-height: 90px;
						text-align: center;
						height: 80px;
						//图标
						.el-icon{
							color: #999;
							font-weight: 600;
							font-size: 24px;
						}
					}
					.el-upload-list__item {
						border: 1px solid #ccc;
						cursor: pointer;
						border-radius: 0px;
						background: #fff;
						width: 150px;
						line-height: 90px;
						text-align: center;
						height: 80px;
					}
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		padding: 0 150px;
		display: flex;
		width: 100%;
		justify-content: center;
		align-items: center;
		.formModel_cancel {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 0px;
			padding: 0 40px;
			margin: 0 20px 0 0;
			color: #fff;
			background: rgb(45, 152, 243);
			width: auto;
			font-size: 14px;
			line-height: 40px;
			transition: all 0.3s;
			height: 40px;
		}
		.formModel_cancel:hover {
		}
		
		.formModel_confirm {
			border: 0px solid #11396190;
			cursor: pointer;
			border-radius: 0px;
			padding: 0 40px;
			margin: 0 20px 0 0;
			color: #fff;
			background: #f03d36;
			width: auto;
			font-size: 14px;
			line-height: 40px;
			transition: all 0.3s;
			height: 40px;
		}
		.formModel_confirm:hover {
		}
	}
</style>