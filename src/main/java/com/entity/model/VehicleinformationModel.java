package com.entity.model;

import com.entity.VehicleinformationEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
 

/**
 * 车辆信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public class VehicleinformationModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 车辆照片
	 */
	
	private String vehiclephoto;
		
	/**
	 * 车型
	 */
	
	private String vehiclemodel;
		
	/**
	 * 座位数
	 */
	
	private String numberofseats;
		
	/**
	 * 行驶证
	 */
	
	private String drivingpermit;
		
	/**
	 * 司机账号
	 */
	
	private String driveraccountnumber;
		
	/**
	 * 司机姓名
	 */
	
	private String driverslastname;
		
	/**
	 * 联系电话
	 */
	
	private String contactnumber;
		
	/**
	 * 车辆详情
	 */
	
	private String vehicledetails;
		
	/**
	 * 登记时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date registrationtime;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：车辆照片
	 */
	 
	public void setVehiclephoto(String vehiclephoto) {
		this.vehiclephoto = vehiclephoto;
	}
	
	/**
	 * 获取：车辆照片
	 */
	public String getVehiclephoto() {
		return vehiclephoto;
	}
				
	
	/**
	 * 设置：车型
	 */
	 
	public void setVehiclemodel(String vehiclemodel) {
		this.vehiclemodel = vehiclemodel;
	}
	
	/**
	 * 获取：车型
	 */
	public String getVehiclemodel() {
		return vehiclemodel;
	}
				
	
	/**
	 * 设置：座位数
	 */
	 
	public void setNumberofseats(String numberofseats) {
		this.numberofseats = numberofseats;
	}
	
	/**
	 * 获取：座位数
	 */
	public String getNumberofseats() {
		return numberofseats;
	}
				
	
	/**
	 * 设置：行驶证
	 */
	 
	public void setDrivingpermit(String drivingpermit) {
		this.drivingpermit = drivingpermit;
	}
	
	/**
	 * 获取：行驶证
	 */
	public String getDrivingpermit() {
		return drivingpermit;
	}
				
	
	/**
	 * 设置：司机账号
	 */
	 
	public void setDriveraccountnumber(String driveraccountnumber) {
		this.driveraccountnumber = driveraccountnumber;
	}
	
	/**
	 * 获取：司机账号
	 */
	public String getDriveraccountnumber() {
		return driveraccountnumber;
	}
				
	
	/**
	 * 设置：司机姓名
	 */
	 
	public void setDriverslastname(String driverslastname) {
		this.driverslastname = driverslastname;
	}
	
	/**
	 * 获取：司机姓名
	 */
	public String getDriverslastname() {
		return driverslastname;
	}
				
	
	/**
	 * 设置：联系电话
	 */
	 
	public void setContactnumber(String contactnumber) {
		this.contactnumber = contactnumber;
	}
	
	/**
	 * 获取：联系电话
	 */
	public String getContactnumber() {
		return contactnumber;
	}
				
	
	/**
	 * 设置：车辆详情
	 */
	 
	public void setVehicledetails(String vehicledetails) {
		this.vehicledetails = vehicledetails;
	}
	
	/**
	 * 获取：车辆详情
	 */
	public String getVehicledetails() {
		return vehicledetails;
	}
				
	
	/**
	 * 设置：登记时间
	 */
	 
	public void setRegistrationtime(Date registrationtime) {
		this.registrationtime = registrationtime;
	}
	
	/**
	 * 获取：登记时间
	 */
	public Date getRegistrationtime() {
		return registrationtime;
	}
				
	
	/**
	 * 设置：是否审核
	 */
	 
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
				
	
	/**
	 * 设置：审核回复
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}
			
}
