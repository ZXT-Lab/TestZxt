<template>
	<div>

		<div class="container">
			<el-form class='rgs-form animate__animated animate__fadeInDown' v-if="pageFlag=='register'" ref="registerForm" :model="registerForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">基于SSM的同窗行校园拼车系统的设计与实现</p></div>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="studentnumber">
						<div class="label" :class="changeRules('studentnumber')?'required':''">学号：</div>
						<el-input v-model="registerForm.studentnumber"  placeholder="请输入学号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="password">
						<div class="label" :class="changeRules('password')?'required':''">密码：</div>
						<el-input v-model="registerForm.password" type="password" placeholder="请输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="password2">
						<div class="label" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.password2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="studentname">
						<div class="label" :class="changeRules('studentname')?'required':''">学生姓名：</div>
						<el-input v-model="registerForm.studentname"  placeholder="请输入学生姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="gender">
						<div class="label" :class="changeRules('gender')?'required':''">性别：</div>
						<el-select v-model="registerForm.gender" placeholder="请选择性别" >
							<el-option
								v-for="(item,index) in studentsgenderOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="age">
						<div class="label" :class="changeRules('age')?'required':''">年龄：</div>
						<el-input v-model.number="registerForm.age"  placeholder="请输入年龄" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="specialty">
						<div class="label" :class="changeRules('specialty')?'required':''">专业：</div>
						<el-input v-model="registerForm.specialty"  placeholder="请输入专业" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="mobilenumber">
						<div class="label" :class="changeRules('mobilenumber')?'required':''">手机号：</div>
						<el-input v-model="registerForm.mobilenumber"  placeholder="请输入手机号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='students'" prop="headportrait">
						<div class="label" :class="changeRules('headportrait')?'required':''">学生证：</div>
						<file-upload
							tip="点击上传学生证"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.headportrait?registerForm.headportrait:''"
							@change="studentsheadportraitUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="driveraccountnumber">
						<div class="label" :class="changeRules('driveraccountnumber')?'required':''">司机账号：</div>
						<el-input v-model="registerForm.driveraccountnumber"  placeholder="请输入司机账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="password">
						<div class="label" :class="changeRules('password')?'required':''">密码：</div>
						<el-input v-model="registerForm.password" type="password" placeholder="请输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="password2">
						<div class="label" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.password2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="driverslastname">
						<div class="label" :class="changeRules('driverslastname')?'required':''">司机姓名：</div>
						<el-input v-model="registerForm.driverslastname"  placeholder="请输入司机姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="gender">
						<div class="label" :class="changeRules('gender')?'required':''">性别：</div>
						<el-select v-model="registerForm.gender" placeholder="请选择性别" >
							<el-option
								v-for="(item,index) in driversgenderOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="age">
						<div class="label" :class="changeRules('age')?'required':''">年龄：</div>
						<el-input v-model.number="registerForm.age"  placeholder="请输入年龄" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="contactnumber">
						<div class="label" :class="changeRules('contactnumber')?'required':''">联系电话：</div>
						<el-input v-model="registerForm.contactnumber"  placeholder="请输入联系电话" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="idnumbernumber">
						<div class="label" :class="changeRules('idnumbernumber')?'required':''">身份证号：</div>
						<el-input v-model="registerForm.idnumbernumber"  placeholder="请输入身份证号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='drivers'" prop="headportrait">
						<div class="label" :class="changeRules('headportrait')?'required':''">驾驶证：</div>
						<file-upload
							tip="点击上传驾驶证"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.headportrait?registerForm.headportrait:''"
							@change="driversheadportraitUploadChange"
						></file-upload>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<el-button class="register_btn" type="primary" @click="submitForm('registerForm')">注册</el-button>
						</div>
						<div class="register-btn2">
							<router-link class="has_btn" to="/login">已有账号，直接登录</router-link>
						</div>
					</div>
				</div>
				<div class="idea1"></div>
				<div class="idea2"></div>
			</el-form>
		</div>
	</div>
</div>
</template>

<script>
	import 'animate.css';

export default {
    //数据集合
    data() {
		return {
            pageFlag : '',
			tableName: '',
			registerForm: {},
			forgetForm: {},
			rules: {},
			requiredRules: {},
            studentsgenderOptions: [],
            driversgenderOptions: [],
		}
    },
	mounted() {
		if(this.$route.query.pageFlag=='register'){
			this.tableName = this.$route.query.role;
			if(this.tableName=='students'){
				this.registerForm = {
					studentnumber: '',
					password: '',
					password2: '',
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
				this.registerForm = {
					driveraccountnumber: '',
					password: '',
					password2: '',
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
				this.rules.studentnumber = [{ required: true, message: '请输入学号', trigger: 'blur' }];
				this.requiredRules.studentnumber = [{ required: true, message: '请输入学号', trigger: 'blur' }]
			}
			if ('students' == this.tableName) {
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('students' == this.tableName) {
				this.rules.studentname = [{ required: true, message: '请输入学生姓名', trigger: 'blur' }];
				this.requiredRules.studentname = [{ required: true, message: '请输入学生姓名', trigger: 'blur' }]
			}
			this.studentsgenderOptions = "男,女".split(',');
			if ('students' == this.tableName) {
				this.rules.age = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
			}
			if ('students' == this.tableName) {
				this.rules.mobilenumber = [{ required: true, validator: this.$validate.isMobile, trigger: 'blur' }];
			}
			if ('drivers' == this.tableName) {
				this.rules.driveraccountnumber = [{ required: true, message: '请输入司机账号', trigger: 'blur' }];
				this.requiredRules.driveraccountnumber = [{ required: true, message: '请输入司机账号', trigger: 'blur' }]
			}
			if ('drivers' == this.tableName) {
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('drivers' == this.tableName) {
				this.rules.driverslastname = [{ required: true, message: '请输入司机姓名', trigger: 'blur' }];
				this.requiredRules.driverslastname = [{ required: true, message: '请输入司机姓名', trigger: 'blur' }]
			}
			this.driversgenderOptions = "男,女".split(',');
			if ('drivers' == this.tableName) {
				this.rules.age = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
			}
			if ('drivers' == this.tableName) {
				this.rules.contactnumber = [{ required: true, validator: this.$validate.isMobile, trigger: 'blur' }];
			}
			if ('drivers' == this.tableName) {
				this.rules.idnumbernumber = [{ required: true, validator: this.$validate.isIdCardNotNull, trigger: 'blur' }];
				this.requiredRules.idnumbernumber = [{ required: true, message: '请输入身份证号', trigger: 'blur' }]
			}
		}
	},
    created() {
		this.pageFlag = this.$route.query.pageFlag;
    },
    //方法集合
    methods: {
		changeRules(name){
			if(this.requiredRules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
        // 下二随
		studentsheadportraitUploadChange(fileUrls) {
			this.registerForm.headportrait = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		driversheadportraitUploadChange(fileUrls) {
			this.registerForm.headportrait = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},

		// 多级联动参数


		submitForm(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					var url=this.tableName+"/register";
					if(this.tableName=='students'){
						this.registerForm.sfsh = '待审核'
					}
					if(`students` == this.tableName && this.registerForm.password!=this.registerForm.password2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(this.tableName=='drivers'){
						this.registerForm.sfsh = '待审核'
					}
					if(`drivers` == this.tableName && this.registerForm.password!=this.registerForm.password2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					this.$http.post(url, this.registerForm).then(res => {
						if (res.data.code === 0) {
							this.$message({
								message: '注册成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.$router.push('/login');
								}
							});
						} else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
		resetForm(formName) {
			this.$refs[formName].resetFields();
		}
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		background-repeat: no-repeat;
		background: url(http://codegen.caihongy.cn/20241104/f36a96ebedfc4cbb9a6cfb7e1443ebb5.webp);
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: center;
		align-items: center;
		background-position: center center;
		position: relative;
		background: url(http://codegen.caihongy.cn/20241104/f36a96ebedfc4cbb9a6cfb7e1443ebb5.webp);
		.rgs-form {
			scrollbar-width: thin;
			border-radius: 20px;
			padding: 0;
			margin: 0;
			overflow: auto;
			background: #fff;
			width: auto;
			overflow-x: hidden;
			height: calc(100vh - 100px);
			.rgs-form2 {
				padding: 0 40px;
				margin: 0;
				background: #FFF;
				width: 750px;
				.title {
					margin: 30px 0 20px -40px;
					color: #000;
					font-weight: 700;
					width: calc(100% + 80px);
					font-size: 18px;
					line-height: auto;
					text-align: center;
				}
				.subtitle {
					margin: 0 0 10px 0;
					text-shadow: 4px 4px 2px rgba(64, 158, 255, .5);
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 20px;
					line-height: 44px;
					text-align: center;
				}
				.list-item {
					border: 1px solid #CACACA;
					border-radius: 30px;
					box-shadow: inset 0px 4px 10px 0px rgba(0,0,0,0.3);
					margin: 0 0 30px 0;
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					flex-wrap: wrap;
					/deep/.el-form-item__content {
						padding: 0 0 0 120px;
						display: block;
						width: calc(100% - 0px);
						.label {
							padding: 0 5px 0 0;
							z-index: 9;
							color: #333;
							left: 0;
							width: 120px;
							font-size: 16px;
							line-height: 60px;
							position: absolute !important;
							text-align: right;
						}
						
						.required {
							position: relative;
						}
						.required::after{
							margin: 0 10px 0 0;
							color: red;
							left: 110px;
							position: inherit;
							content: "*";
						}
						.el-input {
							flex: 1;
							width: 100%;
						}
						.el-input .el-input__inner {
							border: 0px solid #ddd;
							padding: 0 10px;
							color: #000000;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-input .el-input__inner:focus {
							border: 0px solid #ddd;
							padding: 0 10px;
							color: #000000;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-input-number {
							flex: 1;
							width: 100%;
						}
						.el-input-number .el-input__inner {
							text-align: left;
							border: 0px solid #ddd;
							padding: 0 10px;
							color: #000000;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-input-number .el-input-number__decrease {
							display: none;
						}
						.el-input-number .el-input-number__increase {
							display: none;
						}
						.el-select {
							flex: 1;
							width: 100%;
						}
						.el-select .el-input__inner {
							border: 0px solid #ddd;
							padding: 0 10px;
							color: #000000;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-select .el-input__inner:focus {
							border: 0px solid #ddd;
							padding: 0 10px;
							color: #000000;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-date-editor {
							flex: 1;
							width: 100%;
						}
						.el-date-editor .el-input__inner {
							border: 0px solid #ddd;
							padding: 0 10px 0 40px;
							color: #000000;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-date-editor .el-input__inner:focus {
							border: 0px solid #ddd;
							padding: 0 10px 0 40px;
							color: #000000;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-upload--picture-card {
							background: transparent;
							border: 0;
							border-radius: 0;
							width: auto;
							height: auto;
							line-height: initial;
							vertical-align: middle;
						}
						.upload .upload-img {
							border: 1px solid #ddd;
							cursor: pointer;
							border-radius: 0px;
							margin: 10px 0 0;
							color: #999;
							background: #fff;
							object-fit: cover;
							width: 80px;
							font-size: 24px;
							line-height: 60px;
							text-align: center;
							height: 60px;
						}
						.el-upload-list .el-upload-list__item {
							border: 1px solid #ddd;
							cursor: pointer;
							border-radius: 0px;
							margin: 10px 0 0;
							color: #999;
							background: #fff;
							object-fit: cover;
							width: 80px;
							font-size: 24px;
							line-height: 60px;
							text-align: center;
							height: 60px;
							font-size: 14px;
							line-height: 1.8;
						}
						.el-upload .el-icon-plus {
							border: 1px solid #ddd;
							cursor: pointer;
							border-radius: 0px;
							margin: 10px 0 0;
							color: #999;
							background: #fff;
							object-fit: cover;
							width: 80px;
							font-size: 24px;
							line-height: 60px;
							text-align: center;
							height: 60px;
						}
						.el-upload__tip {
							margin: 0;
							color: #666;
							font-size: 15px;
						}
						.emailInput {
							border: 0px solid #ddd;
							padding: 0 10px;
							outline: none;
							color: #000000;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.emailInput:focus {
							border: 0px solid #ddd;
							padding: 0 10px;
							color: #000000;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 15px;
							height: 60px;
						}
						.el-btn {
							border: none;
							cursor: pointer;
							border-radius: 0 30px 30px 0;
							padding: 0 10px;
							margin: 0;
							color: #fff;
							background: #5DB5B7;
							width: 110px;
							font-size: 15px;
							border-width: 1px 1px 1px 0;
							float: right;
							height: 60px;
						}
						.el-btn:hover {
							background: #2d7173;
						}
						
						.el-input__inner::placeholder {
							color: #e9e9e9;
							font-size: 15px;
						}
						input::placeholder {
							color: #e9e9e9;
							font-size: 15px;
						}
						.editor {
							border-radius: 30px;
							padding: 20px;
							margin: 0 0 0 0px;
							background: none;
							width: calc(100% - 0px);
							height: auto;
						}
					}
				}
				.register-btn {
					margin: 0;
					flex-direction: column;
					display: flex;
					width: 100%;
				}
				.register-btn1 {
					padding: 20px 0 30px 0;
					width: 100%;
					order: 2;
				}
				.register-btn2 {
					padding: 0;
					margin: 0;
					width: 100%;
					text-align: center;
				}
				.register_btn {
					border: 0;
					cursor: pointer;
					border-radius: 30px;
					padding: 0 30px;
					margin: 0 0px;
					color: #fff;
					background: #5DB5B7;
					width: 100%;
					font-size: 24px;
					height: 60px;
				}
				.register_btn:hover {
					background: #2d7173;
				}
				.has_btn {
					cursor: pointer;
					padding: 0;
					color: #555;
					display: inline-block;
					text-decoration: none;
					font-size: 15px;
					line-height: 30px;
				}
				.has_btn:hover {
					color: #5db5b7;
				}
			}
			.idea1 {
				background: red;
				display: none;
				width: 100%;
				height: 40px;
			}
			.idea2 {
				background: blue;
				display: none;
				width: 100%;
				height: 40px;
			}
		}
	}
	
	::-webkit-scrollbar {
		display: none;
	}
</style>
