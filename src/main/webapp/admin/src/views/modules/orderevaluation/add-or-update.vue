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
				<el-form-item class="input" v-if="type!='info'"  label="目的地" prop="destination" >
					<el-input v-model="ruleForm.destination" placeholder="目的地" clearable  :readonly="ro.destination"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="目的地" prop="destination" >
					<el-input v-model="ruleForm.destination" placeholder="目的地" readonly></el-input>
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
				<el-form-item class="select" v-if="type!='info'"  label="车内环境" prop="interiorenvironment" >
					<el-select :disabled="ro.interiorenvironment" v-model="ruleForm.interiorenvironment" placeholder="请选择车内环境" >
						<el-option
							v-for="(item,index) in interiorenvironmentOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="车内环境" prop="interiorenvironment" >
					<el-input v-model="ruleForm.interiorenvironment"
						placeholder="车内环境" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="乘车体验" prop="rideexperience" >
					<el-select :disabled="ro.rideexperience" v-model="ruleForm.rideexperience" placeholder="请选择乘车体验" >
						<el-option
							v-for="(item,index) in rideexperienceOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="乘车体验" prop="rideexperience" >
					<el-input v-model="ruleForm.rideexperience"
						placeholder="乘车体验" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="是否准时" prop="whetherontime" >
					<el-select :disabled="ro.whetherontime" v-model="ruleForm.whetherontime" placeholder="请选择是否准时" >
						<el-option
							v-for="(item,index) in whetherontimeOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="是否准时" prop="whetherontime" >
					<el-input v-model="ruleForm.whetherontime"
						placeholder="是否准时" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="总体评分" prop="overallscore" >
					<el-select :disabled="ro.overallscore" v-model="ruleForm.overallscore" placeholder="请选择总体评分" >
						<el-option
							v-for="(item,index) in overallscoreOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="总体评分" prop="overallscore" >
					<el-input v-model="ruleForm.overallscore"
						placeholder="总体评分" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="评价时间" prop="evaluationtime" >
					<el-date-picker
						value-format="yyyy-MM-dd HH:mm:ss"
						v-model="ruleForm.evaluationtime" 
						type="datetime"
						:readonly="ro.evaluationtime"
						placeholder="评价时间"
					></el-date-picker>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.evaluationtime" label="评价时间" prop="evaluationtime" >
					<el-input v-model="ruleForm.evaluationtime" placeholder="评价时间" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item v-if="type!='info'"  label="评价" prop="evaluation" >
				<editor 
					style="min-width: 200px; max-width: 600px;"
					v-model="ruleForm.evaluation" 
					class="editor" 
					action="file/upload">
				</editor>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.evaluation" label="评价" prop="evaluation" >
				<span class="text ql-snow ql-editor" v-html="ruleForm.evaluation"></span>
			</el-form-item>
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
	export default {
		data() {
			return {
				id: '',
				type: '',
			
			
				ro:{
					carpoolingnumber : false,
					destination : false,
					vehiclemodel : false,
					licenseplatenumber : false,
					vehiclephoto : false,
					driveraccountnumber : false,
					driverslastname : false,
					studentnumber : false,
					studentname : false,
					interiorenvironment : false,
					rideexperience : false,
					whetherontime : false,
					overallscore : false,
					evaluation : false,
					evaluationtime : false,
					crossuserid : false,
					crossrefid : false,
				},
			
				ruleForm: {
					carpoolingnumber: '',
					destination: '',
					vehiclemodel: '',
					licenseplatenumber: '',
					vehiclephoto: '',
					driveraccountnumber: '',
					driverslastname: '',
					studentnumber: '',
					studentname: '',
					interiorenvironment: '',
					rideexperience: '',
					whetherontime: '',
					overallscore: '',
					evaluation: '',
					evaluationtime: '',
					crossuserid: '',
					crossrefid: '',
				},
				interiorenvironmentOptions: [],
				rideexperienceOptions: [],
				whetherontimeOptions: [],
				overallscoreOptions: [],

				rules: {
					carpoolingnumber: [
					],
					destination: [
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
					studentnumber: [
					],
					studentname: [
					],
					interiorenvironment: [
						{ required: true, message: '车内环境不能为空', trigger: 'blur' },
					],
					rideexperience: [
						{ required: true, message: '乘车体验不能为空', trigger: 'blur' },
					],
					whetherontime: [
						{ required: true, message: '是否准时不能为空', trigger: 'blur' },
					],
					overallscore: [
						{ required: true, message: '总体评分不能为空', trigger: 'blur' },
					],
					evaluation: [
					],
					evaluationtime: [
					],
					crossuserid: [
					],
					crossrefid: [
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
			this.ruleForm.evaluationtime = this.getCurDateTime()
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
						if(o=='destination'){
							this.ruleForm.destination = obj[o];
							this.ro.destination = true;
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
						if(o=='interiorenvironment'){
							this.ruleForm.interiorenvironment = obj[o];
							this.ro.interiorenvironment = true;
							continue;
						}
						if(o=='rideexperience'){
							this.ruleForm.rideexperience = obj[o];
							this.ro.rideexperience = true;
							continue;
						}
						if(o=='whetherontime'){
							this.ruleForm.whetherontime = obj[o];
							this.ro.whetherontime = true;
							continue;
						}
						if(o=='overallscore'){
							this.ruleForm.overallscore = obj[o];
							this.ro.overallscore = true;
							continue;
						}
						if(o=='evaluation'){
							this.ruleForm.evaluation = obj[o];
							this.ro.evaluation = true;
							continue;
						}
						if(o=='evaluationtime'){
							this.ruleForm.evaluationtime = obj[o];
							this.ro.evaluationtime = true;
							continue;
						}
						if(o=='crossuserid'){
							this.ruleForm.crossuserid = obj[o];
							this.ro.crossuserid = true;
							continue;
						}
						if(o=='crossrefid'){
							this.ruleForm.crossrefid = obj[o];
							this.ro.crossrefid = true;
							continue;
						}
					}
				}
				// 获取用户信息
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						if(this.$storage.get("role")!="管理员") {
							this.ro.evaluationtime = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.interiorenvironmentOptions = "1,2,3,4,5".split(',')
				this.rideexperienceOptions = "1,2,3,4,5".split(',')
				this.whetherontimeOptions = "是,否".split(',')
				this.overallscoreOptions = "1,2,3,4,5".split(',')
			
			},
			// 多级联动参数

			info(id) {
				this.$http({
					url: `orderevaluation/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
						this.ruleForm.evaluation = this.ruleForm.evaluation.replace(reg,'../../../ssm8e3xx834/upload');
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
					//更新跨表属性
					var crossuserid;
					var crossrefid;
					var crossoptnum;
					var finishNum = 0;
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
									else {
										crossuserid=this.$storage.get('userid');
										crossrefid=obj['id'];
										crossoptnum=this.$storage.get('statusColumnName');
										crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
									}
								}
								if(crossrefid && crossuserid) {
									this.ruleForm.crossuserid = crossuserid;
									this.ruleForm.crossrefid = crossrefid;
									let params = { 
										page: 1, 
										limit: 10, 
										crossuserid:this.ruleForm.crossuserid,
										crossrefid:this.ruleForm.crossrefid,
									} 
									await this.$http({ 
										url: "orderevaluation/page", 
										method: "get", 
										params: params 
									}).then(({ 
										data 
									}) => { 
										if (data && data.code === 0) {
											finishNum = data.data.total
										}
									})
								}
								if(finishNum>=crossoptnum) {
									this.$message.error(this.$storage.get('tips'));
									return false;
								}
							}
							
							await this.$http({
								url: `orderevaluation/${!this.ruleForm.id ? "save" : "update"}`,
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
											this.parent.orderevaluationCrossAddOrUpdateFlag = false;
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
				this.parent.orderevaluationCrossAddOrUpdateFlag = false;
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
