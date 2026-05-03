<template>
	<div :style='{"width":"100%","padding":"20px 20px 20px 30px","fontSize":"15px"}'>
		<el-form
			:style='{"padding":"40px 25% 40px 10%","borderColor":"#eee","borderStyle":"solid","borderWidth":"0px 0 0","background":"none"}'
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			label-width="180px"
		>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='students'"  label="学号" prop="studentnumber">
					<el-input v-model="ruleForm.studentnumber" readonly						placeholder="学号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='students'"  label="学生姓名" prop="studentname">
					<el-input v-model="ruleForm.studentname" 						placeholder="学生姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}' v-if="flag=='students'"  label="性别" prop="gender">
					<el-select v-model="ruleForm.gender"  placeholder="请选择性别">
						<el-option
							v-for="(item,index) in studentsgenderOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='students'"  label="年龄" prop="age">
					<el-input v-model="ruleForm.age" 						placeholder="年龄" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='students'"  label="专业" prop="specialty">
					<el-input v-model="ruleForm.specialty" 						placeholder="专业" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='students'"  label="手机号" prop="mobilenumber">
					<el-input v-model="ruleForm.mobilenumber" 						placeholder="手机号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}' v-if="flag=='students'" label="学生证" prop="headportrait">
					<file-upload
						tip="点击上传学生证"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
						@change="studentsheadportraitUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='drivers'"  label="司机账号" prop="driveraccountnumber">
					<el-input v-model="ruleForm.driveraccountnumber" readonly						placeholder="司机账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='drivers'"  label="司机姓名" prop="driverslastname">
					<el-input v-model="ruleForm.driverslastname" 						placeholder="司机姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}' v-if="flag=='drivers'"  label="性别" prop="gender">
					<el-select v-model="ruleForm.gender"  placeholder="请选择性别">
						<el-option
							v-for="(item,index) in driversgenderOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='drivers'"  label="年龄" prop="age">
					<el-input v-model="ruleForm.age" 						placeholder="年龄" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='drivers'"  label="联系电话" prop="contactnumber">
					<el-input v-model="ruleForm.contactnumber" 						placeholder="联系电话" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}'   v-if="flag=='drivers'"  label="身份证号" prop="idnumbernumber">
					<el-input v-model="ruleForm.idnumbernumber" 						placeholder="身份证号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}' v-if="flag=='drivers'" label="驾驶证" prop="headportrait">
					<file-upload
						tip="点击上传驾驶证"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
						@change="driversheadportraitUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}' v-if="flag=='users'" label="用户名" prop="username">
					<el-input v-model="ruleForm.username" placeholder="用户名"></el-input>
				</el-form-item>
				<el-form-item :style='{"border":"0px solid #eee","width":"100%","padding":"0","margin":"0 0 26px 0","display":"inline-block"}' v-if="flag=='users'" label="头像" prop="image">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.image?ruleForm.image:''"
						@change="usersimageUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"padding":"0","margin":"20px 0 0"}'>
					<el-button class="btn3" :style='{"border":"0px solid #ccc","cursor":"pointer","padding":"0 10px","margin":"0 10px 0 0","color":"#fff","borderRadius":"4px","background":"#32c67a","width":"auto","fontSize":"16px","minWidth":"110px","height":"40px"}' type="primary" @click="onUpdateHandler">
						<span class="icon iconfont icon-xihuan" :style='{"margin":"0 2px","fontSize":"14px","color":"#fff","display":"none","height":"40px"}'></span>
						确定
					</el-button>
				</el-form-item>
		</el-form>
	</div>
</template>
<script>
// 校验引入
import { 
	isIntNumer,
	isMobile,
	checkIdCard,
} from "@/utils/validate";

export default {
	data() {
		return {
			ruleForm: {},
			flag: '',
			usersFlag: false,
			studentsgenderOptions: [],
			driversgenderOptions: [],
		};
	},
	mounted() {
		var table = this.$storage.get("sessionTable");
		this.flag = table;
		this.$http({
			url: `${this.$storage.get("sessionTable")}/session`,
			method: "get"
		}).then(({ data }) => {
			if (data && data.code === 0) {
				this.ruleForm = data.data;
			} else {
				this.$message.error(data.msg);
			}
		});
		this.studentsgenderOptions = "男,女".split(',')
		this.driversgenderOptions = "男,女".split(',')
	},
	methods: {
		studentsheadportraitUploadChange(fileUrls) {
			this.ruleForm.headportrait = fileUrls;
		},
		driversheadportraitUploadChange(fileUrls) {
			this.ruleForm.headportrait = fileUrls;
		},
		usersimageUploadChange(fileUrls) {
			this.ruleForm.image = fileUrls;
		},
		onUpdateHandler() {
			if((!this.ruleForm.studentnumber)&& 'students'==this.flag){
				this.$message.error('学号不能为空');
				return
			}


			if((!this.ruleForm.password)&& 'students'==this.flag){
				this.$message.error('密码不能为空');
				return
			}

			if((!this.ruleForm.studentname)&& 'students'==this.flag){
				this.$message.error('学生姓名不能为空');
				return
			}






			if( 'students' ==this.flag && this.ruleForm.age&&(!isIntNumer(this.ruleForm.age))){
				this.$message.error(`年龄应输入整数`);
				return
			}




			if( 'students' ==this.flag && this.ruleForm.mobilenumber&&(!isMobile(this.ruleForm.mobilenumber))){
				this.$message.error(`手机号应输入手机格式`);
				return
			}


			if(this.ruleForm.headportrait!=null) {
				this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
			}




			if((!this.ruleForm.driveraccountnumber)&& 'drivers'==this.flag){
				this.$message.error('司机账号不能为空');
				return
			}


			if((!this.ruleForm.password)&& 'drivers'==this.flag){
				this.$message.error('密码不能为空');
				return
			}

			if((!this.ruleForm.driverslastname)&& 'drivers'==this.flag){
				this.$message.error('司机姓名不能为空');
				return
			}






			if( 'drivers' ==this.flag && this.ruleForm.age&&(!isIntNumer(this.ruleForm.age))){
				this.$message.error(`年龄应输入整数`);
				return
			}


			if( 'drivers' ==this.flag && this.ruleForm.contactnumber&&(!isMobile(this.ruleForm.contactnumber))){
				this.$message.error(`联系电话应输入手机格式`);
				return
			}
			if((!this.ruleForm.idnumbernumber)&& 'drivers'==this.flag){
				this.$message.error('身份证号不能为空');
				return
			}


			if( 'drivers' ==this.flag && this.ruleForm.idnumbernumber&&(!checkIdCard(this.ruleForm.idnumbernumber))){
				this.$message.error(`身份证号应输入身份证格式`);
				return
			}


			if(this.ruleForm.headportrait!=null) {
				this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
			}




			if('users'==this.flag && this.ruleForm.username.trim().length<1) {
				this.$message.error(`用户名不能为空`);
				return	
			}
			if(this.flag=='users'){
				this.ruleForm.image = this.ruleForm.image.replace(new RegExp(this.$base.url,"g"),"")
			}
			this.$http({
				url: `${this.$storage.get("sessionTable")}/update`,
				method: "post",
				data: this.ruleForm
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.$message({
						message: "修改信息成功",
						type: "success",
						duration: 1500,
						onClose: () => {
							if(this.flag=='users'){
								this.$storage.set('headportrait',this.ruleForm.image)
							}
						}
					});
				} else {
					this.$message.error(data.msg);
				}
			});
		}
	}
};
</script>
<style lang="scss" scoped>
	.el-date-editor.el-input {
		width: auto;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
				padding: 0 10px 0 0;
				color: #6e6e6e;
				font-weight: 500;
				width: 180px;
				font-size: 15px;
				line-height: 40px;
				text-align: right;
			}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin-left: 180px;
	}
	
	.add-update-preview .el-input /deep/ .el-input__inner {
				border: 1px solid #E8E8E8;
				border-radius: 0px;
				padding: 0 12px;
				color: #666;
				width: 100%;
				font-size: 15px;
				min-width: 50%;
				height: 40px;
			}
	
	.add-update-preview .el-select /deep/ .el-input__inner {
				border: 1px solid #E8E8E8;
				border-radius: 0px;
				padding: 0 10px;
				color: #666;
				width: 100%;
				font-size: 15px;
				height: 40px;
			}
	
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
				border: 1px solid #E8E8E8;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #666;
				background: #fff;
				width: 100%;
				font-size: 15px;
				height: 40px;
			}
	
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
				border: 1px solid #E8E8E8;
				cursor: pointer;
				border-radius: 0px;
				color: #666;
				background: #fff;
				width: 90px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
				border: 1px solid #E8E8E8;
				cursor: pointer;
				border-radius: 0px;
				color: #666;
				background: #fff;
				width: 90px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
				border: 1px solid #E8E8E8;
				border-radius: 0px;
				padding: 12px;
				color: #666;
				background: #fff;
				width: auto;
				font-size: 15px;
				min-width: 100%;
				height: 120px;
			}
	
	.add-update-preview .btn3 {
				border: 0px solid #ccc;
				cursor: pointer;
				border-radius: 4px;
				padding: 0 10px;
				margin: 0 10px 0 0;
				color: #fff;
				background: #32c67a;
				width: auto;
				font-size: 16px;
				min-width: 110px;
				height: 40px;
			}
	
	.add-update-preview .btn3:hover {
				opacity: 0.8;
			}
	
	.editor>.avatar-uploader {
		line-height: 0;
		height: 0;
	}
</style>
