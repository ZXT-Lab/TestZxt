<template>
	<div>
		<div class="register-container">
			<el-form v-if="pageFlag=='register'" ref="ruleForm" class="rgs-form animate__animated animate__" :model="ruleForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">基于SSM的同窗行校园拼车系统的设计与实现</div>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('studentnumber')?'required':''">学号：</div>
						<el-input  v-model="ruleForm.studentnumber"  autocomplete="off" placeholder="学号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('password')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.password"  autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.password2" autocomplete="off" placeholder="确认密码" type="password" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('studentname')?'required':''">学生姓名：</div>
						<el-input  v-model="ruleForm.studentname"  autocomplete="off" placeholder="学生姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('gender')?'required':''">性别：</div>
						<el-select v-model="ruleForm.gender" placeholder="请选择性别" >
							<el-option
								v-for="(item,index) in studentsgenderOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('age')?'required':''">年龄：</div>
						<el-input  v-model.number="ruleForm.age"  autocomplete="off" placeholder="年龄"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('specialty')?'required':''">专业：</div>
						<el-input  v-model="ruleForm.specialty"  autocomplete="off" placeholder="专业"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('mobilenumber')?'required':''">手机号：</div>
						<el-input  v-model="ruleForm.mobilenumber"  autocomplete="off" placeholder="手机号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'">
						<div class="lable" :class="changeRules('headportrait')?'required':''">学生证：</div>
						<file-upload
							tip="点击上传学生证"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
							@change="studentsheadportraitUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('driveraccountnumber')?'required':''">司机账号：</div>
						<el-input  v-model="ruleForm.driveraccountnumber"  autocomplete="off" placeholder="司机账号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('password')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.password"  autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.password2" autocomplete="off" placeholder="确认密码" type="password" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('driverslastname')?'required':''">司机姓名：</div>
						<el-input  v-model="ruleForm.driverslastname"  autocomplete="off" placeholder="司机姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('gender')?'required':''">性别：</div>
						<el-select v-model="ruleForm.gender" placeholder="请选择性别" >
							<el-option
								v-for="(item,index) in driversgenderOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('age')?'required':''">年龄：</div>
						<el-input  v-model.number="ruleForm.age"  autocomplete="off" placeholder="年龄"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('contactnumber')?'required':''">联系电话：</div>
						<el-input  v-model="ruleForm.contactnumber"  autocomplete="off" placeholder="联系电话"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('idnumbernumber')?'required':''">身份证号：</div>
						<el-input  v-model="ruleForm.idnumbernumber"  autocomplete="off" placeholder="身份证号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'">
						<div class="lable" :class="changeRules('headportrait')?'required':''">驾驶证：</div>
						<file-upload
							tip="点击上传驾驶证"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.headportrait?ruleForm.headportrait:''"
							@change="driversheadportraitUploadChange"
						></file-upload>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<button type="button" class="r-btn" @click="login()">注册</button>
						</div>
						<div class="register-btn2">
							<div class="r-login" @click="close()">已有账号，直接登录</div>
						</div>
					</div>
				</div>
			</el-form>
		</div>
	</div>
</template>

<script>
	import 'animate.css'
export default {
	data() {
		return {
			ruleForm: {
			},
			forgetForm: {},
            pageFlag : '',
			tableName:"",
			rules: {},
            studentsgenderOptions: [],
            driversgenderOptions: [],
		};
	},
	mounted(){
		this.pageFlag = this.$route.query.pageFlag
		if(this.$route.query.pageFlag=='register'){
			
			let table = this.$storage.get("loginTable");
			this.tableName = table;
			if(this.tableName=='students'){
				this.ruleForm = {
					studentnumber: '',
					password: '',
					studentname: '',
					gender: '',
					age: '',
					specialty: '',
					mobilenumber: '',
					headportrait: '',
					sfsh: '',
					shhf: '',
				}
			}
			if(this.tableName=='drivers'){
				this.ruleForm = {
					driveraccountnumber: '',
					password: '',
					driverslastname: '',
					gender: '',
					age: '',
					contactnumber: '',
					idnumbernumber: '',
					headportrait: '',
					sfsh: '',
					shhf: '',
				}
			}
			if ('students' == this.tableName) {
				this.rules.studentnumber = [{ required: true, message: '请输入学号', trigger: 'blur' }]
			}
			if ('students' == this.tableName) {
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('students' == this.tableName) {
				this.rules.studentname = [{ required: true, message: '请输入学生姓名', trigger: 'blur' }]
			}
			if ('drivers' == this.tableName) {
				this.rules.driveraccountnumber = [{ required: true, message: '请输入司机账号', trigger: 'blur' }]
			}
			if ('drivers' == this.tableName) {
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('drivers' == this.tableName) {
				this.rules.driverslastname = [{ required: true, message: '请输入司机姓名', trigger: 'blur' }]
			}
			if ('drivers' == this.tableName) {
				this.rules.idnumbernumber = [{ required: true, message: '请输入身份证号', trigger: 'blur' }]
			}
			this.studentsgenderOptions = "男,女".split(',')
			this.driversgenderOptions = "男,女".split(',')
		}
	},
	created() {
	},
	destroyed() {
		  	},
	methods: {
		changeRules(name){
			if(this.rules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
		close(){
			this.$router.push({ path: "/login" });
		},
        studentsheadportraitUploadChange(fileUrls) {
            this.ruleForm.headportrait = fileUrls;
        },
        driversheadportraitUploadChange(fileUrls) {
            this.ruleForm.headportrait = fileUrls;
        },

        // 多级联动参数


		// 注册
		login() {
			var url=this.tableName+"/register";
			  if(this.tableName=='students'){
				  this.ruleForm.sfsh = '待审核'
			  }
			if((!this.ruleForm.studentnumber) && `students` == this.tableName){
				this.$message.error(`学号不能为空`);
				return
			}
			if((!this.ruleForm.password) && `students` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.password!=this.ruleForm.password2) && `students` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.studentname) && `students` == this.tableName){
				this.$message.error(`学生姓名不能为空`);
				return
			}
			if(`students` == this.tableName && this.ruleForm.age &&(!this.$validate.isIntNumer(this.ruleForm.age))){
				this.$message.error(`年龄应输入整数`);
				return
			}
			if(`students` == this.tableName && this.ruleForm.mobilenumber &&(!this.$validate.isMobile(this.ruleForm.mobilenumber))){
				this.$message.error(`手机号应输入手机格式`);
				return
			}
            if(this.ruleForm.headportrait!=null) {
                this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
            }
			  if(this.tableName=='drivers'){
				  this.ruleForm.sfsh = '待审核'
			  }
			if((!this.ruleForm.driveraccountnumber) && `drivers` == this.tableName){
				this.$message.error(`司机账号不能为空`);
				return
			}
			if((!this.ruleForm.password) && `drivers` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.password!=this.ruleForm.password2) && `drivers` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.driverslastname) && `drivers` == this.tableName){
				this.$message.error(`司机姓名不能为空`);
				return
			}
			if(`drivers` == this.tableName && this.ruleForm.age &&(!this.$validate.isIntNumer(this.ruleForm.age))){
				this.$message.error(`年龄应输入整数`);
				return
			}
			if(`drivers` == this.tableName && this.ruleForm.contactnumber &&(!this.$validate.isMobile(this.ruleForm.contactnumber))){
				this.$message.error(`联系电话应输入手机格式`);
				return
			}
			if((!this.ruleForm.idnumbernumber) && `drivers` == this.tableName){
				this.$message.error(`身份证号不能为空`);
				return
			}
			if(`drivers` == this.tableName && this.ruleForm.idnumbernumber &&(!this.$validate.checkIdCard(this.ruleForm.idnumbernumber))){
				this.$message.error(`身份证号应输入身份证格式`);
				return
			}
            if(this.ruleForm.headportrait!=null) {
                this.ruleForm.headportrait = this.ruleForm.headportrait.replace(new RegExp(this.$base.url,"g"),"");
            }
			this.$http({
				url: url,
				method: "post",
				data:this.ruleForm
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.$message({
						message: "注册成功",
						type: "success",
						duration: 1500,
						onClose: () => {
							this.$router.replace({ path: "/login" });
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
.register-container {
	position: relative;
	background: url(http://codegen.caihongy.cn/20240923/485f888d6fd7472b921f33d2bc986e70.jpg) no-repeat center center / 100% 100%;
	background: url(http://codegen.caihongy.cn/20240923/485f888d6fd7472b921f33d2bc986e70.jpg) no-repeat center center / 100% 100%;
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: flex-end;
	align-items: center;
	position: relative !important;
	.rgs-form {
		.rgs-form2 {
		margin: 20px 0;
		width: 100%;
		}
		border-radius: 0;
		padding: 0 6% 0 10%;
		margin: 0;
		z-index: 1000;
		background: #dee9ff;
		display: flex;
		width: 43%;
		min-height: 100vh;
		align-items: center;
		position: relative;
		flex-wrap: wrap;
		height: auto;
		.title {
			padding: 0 80px;
			margin: 0 0 20px 0;
			color: #333;
			background: none;
			font-weight: 600;
			width: 100%;
			font-size: 26px;
			line-height: 40px;
			text-align: left;
		}
		.list-item {
			padding: 0 0 0 0px;
			margin: 0 0 10px;
			width: 100%;
			border-color: #36527d;
			border-width: 0 0 2px;
			position: relative;
			border-style: solid;
			height: auto;
			/deep/ .el-form-item__content {
			}
			.lable {
				padding: 0;
				color: #333;
				left: -130px;
				width: 130px;
				font-size: 16px;
				line-height: 40px;
				position: absolute !important;
				text-align: right;
			}
			.el-input {
				width: 100%;
			}
			.el-input /deep/ .el-input__inner {
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
			.el-input /deep/ .el-input__inner:focus {
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px;
				outline: none;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
			.el-input-number {
				width: 100%;
			}
			.el-input-number /deep/ .el-input__inner {
				text-align: center;
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
			.el-input-number /deep/ .el-input__inner:focus {
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px;
				outline: none;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 40px;
			}
			.el-input-number /deep/ .el-input-number__decrease {
				display: none;
			}
			.el-input-number /deep/ .el-input-number__increase {
				display: none;
			}
			.el-select {
				width: 100%;
			}
			.el-select /deep/ .el-input__inner {
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 38px;
			}
			.el-select /deep/ .el-input__inner:focus {
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px;
				outline: none;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 38px;
			}
			.el-date-editor {
				width: 100%;
			}
			.el-date-editor /deep/ .el-input__inner {
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 38px;
			}
			.el-date-editor /deep/ .el-input__inner:focus {
				border: 0px solid #e6e6e6;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				outline: none;
				color: #666;
				background: none;
				width: 100%;
				font-size: 16px;
				height: 38px;
			}
			.el-date-editor.el-input {
				width: 100%;
			}
			/deep/ .el-upload--picture-card {
				background: transparent;
				border: 0;
				border-radius: 0;
				width: auto;
				height: auto;
				line-height: initial;
				vertical-align: middle;
			}
			/deep/ .upload .upload-img {
				border: 2px solid #36527d80;
				cursor: pointer;
				border-radius: 0px;
				color: #36527d;
				background: none;
				width: 90px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload-list .el-upload-list__item {
				border: 2px solid #36527d80;
				cursor: pointer;
				border-radius: 0px;
				color: #36527d;
				background: none;
				width: 90px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload .el-icon-plus {
				border: 2px solid #36527d80;
				cursor: pointer;
				border-radius: 0px;
				color: #36527d;
				background: none;
				width: 90px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload__tip {
				color: #666;
				font-size: 15px;
			}
			/deep/ .el-input__inner::placeholder {
				color: #999;
				font-size: 16px;
			}
			.required {
				position: relative;
			}
			.required::after{
				color: red;
				left: 125px;
				line-height: 42px;
				position: inherit;
				content: "*";
				order: -1;
			}
			.editor {
				background: none;
				width: 100%;
				height: auto;
			}
			.editor>.avatar-uploader {
				line-height: 0;
				height: 0;
			}
		}
		.list-item.email {
			input {
				border: 0px solid #e6e6e6;
				border-radius: 0px 0 0 0px;
				padding: 0 10px;
				margin: 0;
				color: #666;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 14px;
				height: 38px;
			}
			input:focus {
				border: 0px solid #e6e6e6;
				border-radius: 0px 0 0 0px !important;
				padding: 0 10px;
				outline: none;
				color: #666;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 38px;
			}
			input::placeholder {
				color: #999;
				font-size: 16px;
			}
			button {
				border: 0px solid #e6e6e6;
				cursor: pointer;
				border-radius: 0 0px 0px 0;
				padding: 0;
				margin: 0 0 0 10px;
				color: #fff;
				background: #1a3194;
				width: 120px;
				font-size: 15px;
				height: 38px;
			}
			button:hover {
				opacity: 0.8;
			}
		}
		.register-btn {
			display: flex;
			width: 100%;
			flex-wrap: wrap;
		}
		.register-btn1 {
			width: 100%;
			text-align: center;
			order: 3;
		}
		.register-btn2 {
			width: 100%;
		}
		.r-btn {
			border: 15px solid #152981;
			cursor: pointer;
			border-radius: 100%;
			padding: 0 10px;
			margin: 0 auto 10px;
			color: #fff;
			background: #1a3194;
			font-weight: 600;
			width: 130px;
			font-size: 22px;
			min-width: 68px;
			height: 130px;
		}
		.r-btn:hover {
			border: 0px solid rgba(0, 0, 0, 1);
			opacity: 0.8;
		}
		.r-login {
			cursor: pointer;
			padding: 0;
			color: #333;
			display: inline-block;
			width: 100%;
			font-size: 15px;
			line-height: 40px;
			text-align: right;
		}
		.r-login:hover {
			opacity: 1;
		}
	}
}
	
	::-webkit-scrollbar {
	  display: none;
	}
</style>
