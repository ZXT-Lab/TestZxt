<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'"  label="拼车号" prop="carpoolingnumber" >
					<el-input v-model="ruleForm.carpoolingnumber" placeholder="拼车号" clearable  :readonly="ro.carpoolingnumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="拼车号" prop="carpoolingnumber" >
					<el-input v-model="ruleForm.carpoolingnumber" placeholder="拼车号" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="订单状态" prop="orderstatus" >
					<el-select :disabled="ro.orderstatus" v-model="ruleForm.orderstatus" placeholder="请选择订单状态" >
						<el-option
							v-for="(item,index) in orderstatusOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="订单状态" prop="orderstatus" >
					<el-input v-model="ruleForm.orderstatus"
						placeholder="订单状态" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="出发地" prop="departureplace" >
					<el-input v-model="ruleForm.departureplace" placeholder="出发地" clearable  :readonly="ro.departureplace"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="出发地" prop="departureplace" >
					<el-input v-model="ruleForm.departureplace" placeholder="出发地" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="目的地" prop="destination" >
					<el-input v-model="ruleForm.destination" placeholder="目的地" clearable  :readonly="ro.destination"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="目的地" prop="destination" >
					<el-input v-model="ruleForm.destination" placeholder="目的地" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="出发时间" prop="departuretime" >
					<el-input v-model="ruleForm.departuretime" placeholder="出发时间" clearable  :readonly="ro.departuretime"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="出发时间" prop="departuretime" >
					<el-input v-model="ruleForm.departuretime" placeholder="出发时间" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="拼团价" prop="groupingprice" >
					<el-input v-model.number="ruleForm.groupingprice" placeholder="拼团价" clearable  :readonly="ro.groupingprice"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="拼团价" prop="groupingprice" >
					<el-input v-model="ruleForm.groupingprice" placeholder="拼团价" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="车型" prop="vehiclemodel" >
					<el-input v-model="ruleForm.vehiclemodel" placeholder="车型" clearable  :readonly="ro.vehiclemodel"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="车型" prop="vehiclemodel" >
					<el-input v-model="ruleForm.vehiclemodel" placeholder="车型" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="车牌号" prop="licenseplatenumber" >
					<el-input v-model="ruleForm.licenseplatenumber" placeholder="车牌号" clearable  :readonly="ro.licenseplatenumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="车牌号" prop="licenseplatenumber" >
					<el-input v-model="ruleForm.licenseplatenumber" placeholder="车牌号" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.vehiclephoto" label="车辆照片" prop="vehiclephoto" >
					<file-upload
						tip="点击上传车辆照片"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.vehiclephoto?ruleForm.vehiclephoto:''"
						@change="vehiclephotoUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.vehiclephoto" label="车辆照片" prop="vehiclephoto" >
					<img v-if="ruleForm.vehiclephoto.substring(0,4)=='http'&&ruleForm.vehiclephoto.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.vehiclephoto" width="100" height="100">
					<img v-else-if="ruleForm.vehiclephoto.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.vehiclephoto.split(',')[0]" width="100" height="100">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.vehiclephoto.split(',')" :src="$base.url+item" width="100" height="100">
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="司机账号" prop="driveraccountnumber" >
					<el-input v-model="ruleForm.driveraccountnumber" placeholder="司机账号" clearable  :readonly="ro.driveraccountnumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="司机账号" prop="driveraccountnumber" >
					<el-input v-model="ruleForm.driveraccountnumber" placeholder="司机账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="司机姓名" prop="driverslastname" >
					<el-input v-model="ruleForm.driverslastname" placeholder="司机姓名" clearable  :readonly="ro.driverslastname"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="司机姓名" prop="driverslastname" >
					<el-input v-model="ruleForm.driverslastname" placeholder="司机姓名" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="联系电话" prop="contactnumber" >
					<el-input v-model="ruleForm.contactnumber" placeholder="联系电话" clearable  :readonly="ro.contactnumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="联系电话" prop="contactnumber" >
					<el-input v-model="ruleForm.contactnumber" placeholder="联系电话" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="学号" prop="studentnumber" >
					<el-input v-model="ruleForm.studentnumber" placeholder="学号" clearable  :readonly="ro.studentnumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="学号" prop="studentnumber" >
					<el-input v-model="ruleForm.studentnumber" placeholder="学号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="学生姓名" prop="studentname" >
					<el-input v-model="ruleForm.studentname" placeholder="学生姓名" clearable  :readonly="ro.studentname"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="学生姓名" prop="studentname" >
					<el-input v-model="ruleForm.studentname" placeholder="学生姓名" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="手机号" prop="mobilenumber" >
					<el-input v-model="ruleForm.mobilenumber" placeholder="手机号" clearable  :readonly="ro.mobilenumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="手机号" prop="mobilenumber" >
					<el-input v-model="ruleForm.mobilenumber" placeholder="手机号" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="下单时间" prop="ordertime" >
					<el-date-picker
						value-format="yyyy-MM-dd HH:mm:ss"
						v-model="ruleForm.ordertime" 
						type="datetime"
						:readonly="ro.ordertime"
						placeholder="下单时间"
					></el-date-picker>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.ordertime" label="下单时间" prop="ordertime" >
					<el-input v-model="ruleForm.ordertime" placeholder="下单时间" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-xihuan"></span>
					确定
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	import { 
		isIntNumer,
		isMobile,
	} from "@/utils/validate";
	export default {
		data() {
			var validateMobile = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isMobile(value)) {
					callback(new Error("请输入正确的手机号码"));
				} else {
					callback();
				}
			};
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("请输入整数"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				type: '',
			
			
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
			
				ruleForm: {
					carpoolingnumber: '',
					orderstatus: '已拼单',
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
					shhf: '',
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
						{ validator: validateIntNumber, trigger: 'blur' },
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
						{ validator: validateMobile, trigger: 'blur' },
					],
					studentnumber: [
					],
					studentname: [
					],
					mobilenumber: [
						{ validator: validateMobile, trigger: 'blur' },
					],
					ordertime: [
					],
					sfsh: [
					],
					shhf: [
					],
				},
			};
		},
		props: ["parent"],
		computed: {



		},
		components: {
		},
		created() {
			this.ruleForm.ordertime = this.getCurDateTime()
		},
		methods: {
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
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
							this.ruleForm.vehiclephoto = obj[o];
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
					this.ruleForm.orderstatus = '已拼单'; 				}
				// 获取用户信息
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						if(this.$storage.get("role")!="管理员") {
							this.ro.orderstatus = true;
						}
						if(this.$storage.get("role")!="管理员") {
							this.ro.groupingprice = true;
						}
						if(((json.studentnumber!=''&&json.studentnumber) || json.studentnumber==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.studentnumber = json.studentnumber
							this.ro.studentnumber = true;
						}
						if(((json.studentname!=''&&json.studentname) || json.studentname==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.studentname = json.studentname
							this.ro.studentname = true;
						}
						if(((json.mobilenumber!=''&&json.mobilenumber) || json.mobilenumber==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.mobilenumber = json.mobilenumber
							this.ro.mobilenumber = true;
						}
						if(this.$storage.get("role")!="管理员") {
							this.ro.ordertime = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.orderstatusOptions = "已取消,已拼单".split(',')
			
			},
			// 多级联动参数

			info(id) {
				this.$http({
					url: `groupbuyinginformation/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					if(this.ruleForm.vehiclephoto!=null) {
						this.ruleForm.vehiclephoto = this.ruleForm.vehiclephoto.replace(new RegExp(this.$base.url,"g"),"");
					}
					var objcross = this.$storage.getObj('crossObj');
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
									}
								}
							}
							
							await this.$http({
								url: `groupbuyinginformation/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.groupbuyinginformationCrossAddOrUpdateFlag = false;
											this.parent.search();
											this.parent.contentStyleChange();
										}
									});
								} else {
									this.$message.error(data.msg);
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
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.groupbuyinginformationCrossAddOrUpdateFlag = false;
				this.parent.contentStyleChange();
			},
			vehiclephotoUploadChange(fileUrls) {
				this.ruleForm.vehiclephoto = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		padding: 30px;
	}
	.add-update-preview {
		padding: 40px 25% 40px 10%;
		background: none;
		border-color: #eee;
		border-width: 0px 0 0;
		border-style: solid;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		border: 0px solid #eee;
		padding: 0;
		margin: 0 0 26px 0;
		display: inline-block;
		width: 100%;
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
	.add-update-preview .el-form-item span.text {
		padding: 0 10px;
		color: #666;
		background: none;
		font-weight: 500;
		display: inline-block;
		font-size: 15px;
		line-height: 40px;
		min-width: 100%;
	}
	
	.add-update-preview .el-input {
		width: 100%;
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
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border: 0px solid #ccc;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: none;
		width: auto;
		font-size: 15px;
		height: 40px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		width: 100%;
		font-size: 15px;
		min-width: 50%;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border: 0px solid #ccc;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: none;
		width: auto;
		font-size: 15px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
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
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 10px;
		color: #666;
		background: none;
		width: auto;
		font-size: 15px;
		height: 34px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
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
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border: 0;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 10px 0 30px;
		color: #666;
		background: none;
		width: auto;
		font-size: 15px;
		height: 40px;
	}
	.add-update-preview .viewBtn {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #666;
		background: #fff;
		width: auto;
		font-size: 15px;
		line-height: 34px;
		height: 34px;
		.iconfont {
			margin: 0 2px;
			color: #666;
			font-size: 16px;
			height: 34px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #666;
		background: #fff;
		width: auto;
		font-size: 15px;
		line-height: 34px;
		height: 34px;
		.iconfont {
			margin: 0 2px;
			color: #666;
			font-size: 16px;
			height: 34px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 0px;
		margin: 0 20px 0 0;
		outline: none;
		color: #999;
		background: none;
		width: auto;
		font-size: 15px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 34px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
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
	
	.add-update-preview /deep/ .upload .upload-img {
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
	.add-update-preview /deep/ .el-upload__tip {
		color: #666;
		font-size: 15px;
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
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
				border: 0;
				cursor: not-allowed;
				border-radius: 0px;
				padding: 12px;
				color: #666;
				background: none;
				width: auto;
				font-size: 15px;
				min-width: 400px;
				height: auto;
			}
	.add-update-preview .el-form-item.btn {
		padding: 0;
		margin: 20px 0 0;
		.btn1 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #1a3194;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #1fc3cb;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 34px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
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
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #b3b3b3;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #156286;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
</style>
