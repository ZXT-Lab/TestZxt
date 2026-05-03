<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
			>
			<el-form-item class="add-item" label="拼车号" prop="carpoolingnumber">
				<el-input v-model="ruleForm.carpoolingnumber" 
					placeholder="拼车号" clearable :disabled=" false  ||ro.carpoolingnumber"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="订单状态" prop="orderstatus">
				<el-select v-model="ruleForm.orderstatus" placeholder="请选择订单状态" :disabled="true  ||ro.orderstatus" >
					<el-option
						v-for="(item,index) in orderstatusOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="出发地" prop="departureplace">
				<el-input v-model="ruleForm.departureplace" 
					placeholder="出发地" clearable :disabled=" false  ||ro.departureplace"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="目的地" prop="destination">
				<el-input v-model="ruleForm.destination" 
					placeholder="目的地" clearable :disabled=" false  ||ro.destination"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="出发时间" prop="departuretime">
				<el-input v-model="ruleForm.departuretime" 
					placeholder="出发时间" clearable :disabled=" false  ||ro.departuretime"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="拼团价" prop="groupingprice">
				<el-input v-model.number="ruleForm.groupingprice" 
					placeholder="拼团价" clearable :disabled="true  ||ro.groupingprice"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="车型" prop="vehiclemodel">
				<el-input v-model="ruleForm.vehiclemodel" 
					placeholder="车型" clearable :disabled=" false  ||ro.vehiclemodel"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="车牌号" prop="licenseplatenumber">
				<el-input v-model="ruleForm.licenseplatenumber" 
					placeholder="车牌号" clearable :disabled=" false  ||ro.licenseplatenumber"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="车辆照片" v-if="type!='cross' || (type=='cross' && !ro.vehiclephoto)" prop="vehiclephoto">
				<file-upload
					tip="点击上传车辆照片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:fileUrls="ruleForm.vehiclephoto?ruleForm.vehiclephoto:''"
					@change="vehiclephotoUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="车辆照片" prop="vehiclephoto">
				<img v-if="ruleForm.vehiclephoto.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.vehiclephoto.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.vehiclephoto.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="司机账号" prop="driveraccountnumber">
				<el-input v-model="ruleForm.driveraccountnumber" 
					placeholder="司机账号" clearable :disabled=" false  ||ro.driveraccountnumber"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="司机姓名" prop="driverslastname">
				<el-input v-model="ruleForm.driverslastname" 
					placeholder="司机姓名" clearable :disabled=" false  ||ro.driverslastname"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="联系电话" prop="contactnumber">
				<el-input v-model="ruleForm.contactnumber" 
					placeholder="联系电话" clearable :disabled=" false  ||ro.contactnumber"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="学号" prop="studentnumber">
				<el-input v-model="ruleForm.studentnumber" 
					placeholder="学号" clearable :disabled=" false  ||ro.studentnumber"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="学生姓名" prop="studentname">
				<el-input v-model="ruleForm.studentname" 
					placeholder="学生姓名" clearable :disabled=" false  ||ro.studentname"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="手机号" prop="mobilenumber">
				<el-input v-model="ruleForm.mobilenumber" 
					placeholder="手机号" clearable :disabled=" false  ||ro.mobilenumber"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="下单时间" prop="ordertime">
				<el-date-picker
					:disabled="true  ||ro.ordertime"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.ordertime" 
					type="datetime"
					placeholder="下单时间">
				</el-date-picker>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont icon-kaitongfuwu"></span>
					<span class="text">确定</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu1"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					carpoolingnumber : false,
					orderstatus : false,
					departureplace : false,
					destination : false,
					departuretime : false,
					groupingprice : false,
					vehiclemodel : false,
					licenseplatenumber : false,
					vehiclephoto : false,
					driveraccountnumber : false,
					driverslastname : false,
					contactnumber : false,
					studentnumber : false,
					studentname : false,
					mobilenumber : false,
					ordertime : false,
					sfsh : false,
					shhf : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					carpoolingnumber: '',
					orderstatus: '已拼单' ,
					departureplace: '',
					destination: '',
					departuretime: '',
					groupingprice: '',
					vehiclemodel: '',
					licenseplatenumber: '',
					vehiclephoto: '',
					driveraccountnumber: '',
					driverslastname: '',
					contactnumber: '',
					studentnumber: '',
					studentname: '',
					mobilenumber: '',
					ordertime: '',
				},
				orderstatusOptions: [],


				rules: {
					carpoolingnumber: [
					],
					orderstatus: [
					],
					departureplace: [
					],
					destination: [
					],
					departuretime: [
					],
					groupingprice: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					vehiclemodel: [
					],
					licenseplatenumber: [
					],
					vehiclephoto: [
					],
					driveraccountnumber: [
					],
					driverslastname: [
					],
					contactnumber: [
						{ validator: this.$validate.isMobile, trigger: 'blur' },
					],
					studentnumber: [
					],
					studentname: [
					],
					mobilenumber: [
						{ validator: this.$validate.isMobile, trigger: 'blur' },
					],
					ordertime: [
					],
					sfsh: [
					],
					shhf: [
					],
				},
				centerType: false,
			};
		},
		computed: {



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
			this.ruleForm.ordertime = this.getCurDateTime()
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='carpoolingnumber'){
							this.ruleForm.carpoolingnumber = obj[o];
							this.ro.carpoolingnumber = true;
							continue;
						}
						if(o=='orderstatus'){
							this.ruleForm.orderstatus = obj[o];
							this.ro.orderstatus = true;
							continue;
						}
						if(o=='departureplace'){
							this.ruleForm.departureplace = obj[o];
							this.ro.departureplace = true;
							continue;
						}
						if(o=='destination'){
							this.ruleForm.destination = obj[o];
							this.ro.destination = true;
							continue;
						}
						if(o=='departuretime'){
							this.ruleForm.departuretime = obj[o];
							this.ro.departuretime = true;
							continue;
						}
						if(o=='groupingprice'){
							this.ruleForm.groupingprice = obj[o];
							this.ro.groupingprice = true;
							continue;
						}
						if(o=='vehiclemodel'){
							this.ruleForm.vehiclemodel = obj[o];
							this.ro.vehiclemodel = true;
							continue;
						}
						if(o=='licenseplatenumber'){
							this.ruleForm.licenseplatenumber = obj[o];
							this.ro.licenseplatenumber = true;
							continue;
						}
						if(o=='vehiclephoto'){
							this.ruleForm.vehiclephoto = obj[o].split(",")[0];
							this.ro.vehiclephoto = true;
							continue;
						}
						if(o=='driveraccountnumber'){
							this.ruleForm.driveraccountnumber = obj[o];
							this.ro.driveraccountnumber = true;
							continue;
						}
						if(o=='driverslastname'){
							this.ruleForm.driverslastname = obj[o];
							this.ro.driverslastname = true;
							continue;
						}
						if(o=='contactnumber'){
							this.ruleForm.contactnumber = obj[o];
							this.ro.contactnumber = true;
							continue;
						}
						if(o=='studentnumber'){
							this.ruleForm.studentnumber = obj[o];
							this.ro.studentnumber = true;
							continue;
						}
						if(o=='studentname'){
							this.ruleForm.studentname = obj[o];
							this.ro.studentname = true;
							continue;
						}
						if(o=='mobilenumber'){
							this.ruleForm.mobilenumber = obj[o];
							this.ro.mobilenumber = true;
							continue;
						}
						if(o=='ordertime'){
							this.ruleForm.ordertime = obj[o];
							this.ro.ordertime = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if((json.studentnumber!=''&&json.studentnumber) || json.studentnumber==0){
							this.ruleForm.studentnumber = json.studentnumber;
							this.ro.studentnumber = true;
						}
						if((json.studentname!=''&&json.studentname) || json.studentname==0){
							this.ruleForm.studentname = json.studentname;
							this.ro.studentname = true;
						}
						if((json.mobilenumber!=''&&json.mobilenumber) || json.mobilenumber==0){
							this.ruleForm.mobilenumber = json.mobilenumber;
							this.ro.mobilenumber = true;
						}
					}
				});
				this.orderstatusOptions = "已取消,已拼单".split(',')

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit()
					}, 300)
				}
			},

			// 多级联动参数
			// 多级联动参数
			info() {
				this.$http.get(`groupbuyinginformation/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}


						await this.$http.post(`groupbuyinginformation/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			vehiclephotoUploadChange(fileUrls) {
				this.ruleForm.vehiclephoto = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 0 0 20px;
		margin: 0px auto;
		color: #666;
		background: #fff;
		width: 1200px;
		font-size: 16px;
		position: relative;
		.add-update-form {
			margin: 20px 0 0;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				padding: 0 0 10px;
				margin: 0 0 10px;
				background: none;
				border-color: #ccc;
				border-width: 0 0 1px;
				border-style: dashed;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #000000;
					font-weight: 500;
					width: 180px;
					font-size: inherit;
					line-height: 40px;
					text-align: center;
				}
				/deep/ .el-form-item__content {
					margin-left: 180px;
				}
				.el-input {
					width: auto;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: rgba(85, 85, 127, 1.0);
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					color: rgba(85, 85, 127, 1.0);
					background: none;
					width: auto;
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
					width: auto;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 10px;
					color: inherit;
					width: 100%;
					font-size: 16px;
					min-width: inherit !important;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor {
					width: auto;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: auto;
					font-size: 16px;
					height: 40px;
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
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					object-fit: cover;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					object-fit: cover;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #ddd;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					background: #fff;
					object-fit: cover;
					width: 80px;
					font-size: 26px;
					line-height: 60px;
					text-align: center;
					height: 60px;
				}
				/deep/ .el-upload__tip {
					color: #888;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #ddd;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					color: inherit;
					width: auto;
					font-size: 16px;
					min-height: 150px;
					min-width: 48%;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0px solid #ddd;
					cursor: not-allowed;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					color: inherit;
					background: none;
					width: auto;
					font-size: 16px;
					min-height: 150px;
					min-width: 50%;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #9E9E9E;
					font-size: inherit;
				}
				/deep/ textarea::placeholder {
					color: #9E9E9E;
					font-size: inherit;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 80%;
					min-height: 250px;
					border-color: #ccc;
					border-width: 1px;
					border-style: solid;
					height: auto;
				}
				.upload-img {
					object-fit: cover;
					width: 100px;
					height: 100px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					border-radius: 0px;
					padding: 0 20px;
					margin: 0;
					color: #333;
					background: #03abe930;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 34px;
					height: 34px;
				}
				.viewBtn:hover {
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #333;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 0px;
					outline: none;
					background: #ddd;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					background: #eee;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 30px 0;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					padding: 0 15px;
					margin: 0 20px 0 0;
					display: inline-block;
					font-size: 16px;
					line-height: 40px;
					border-radius: 2px;
					background: #66B9BB;
					width: auto;
					text-align: center;
					min-width: 120px;
					height: 40px;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.submitBtn:hover {
					opacity: 0.8;
					.icon {
					}
					.text {
					}
				}
				.closeBtn {
					border: 0px solid #ddd;
					cursor: pointer;
					padding: 0 15px;
					margin: 0 100px 0 0;
					display: inline-block;
					font-size: 16px;
					line-height: 40px;
					border-radius: 2px;
					background: #858585;
					width: auto;
					text-align: center;
					min-width: 110px;
					height: 40px;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn:hover {
					opacity: 0.8;
					.icon {
					}
					.text {
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
