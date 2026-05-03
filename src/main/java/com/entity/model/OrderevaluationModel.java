package com.entity.model;

import com.entity.OrderevaluationEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
 

/**
 * 订单评价
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2028-12-31 14:43:36
 */
public class OrderevaluationModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 目的地
	 */
	
	private String destination;
		
	/**
	 * 车型
	 */
	
	private String vehiclemodel;
		
	/**
	 * 车牌号
	 */
	
	private String licenseplatenumber;
		
	/**
	 * 车辆照片
	 */
	
	private String vehiclephoto;
		
	/**
	 * 司机账号
	 */
	
	private String driveraccountnumber;
		
	/**
	 * 司机姓名
	 */
	
	private String driverslastname;
		
	/**
	 * 学号
	 */
	
	private String studentnumber;
		
	/**
	 * 学生姓名
	 */
	
	private String studentname;
		
	/**
	 * 车内环境
	 */
	
	private String interiorenvironment;
		
	/**
	 * 乘车体验
	 */
	
	private String rideexperience;
		
	/**
	 * 是否准时
	 */
	
	private String whetherontime;
		
	/**
	 * 总体评分
	 */
	
	private String overallscore;
		
	/**
	 * 评价
	 */
	
	private String evaluation;
		
	/**
	 * 评价时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date evaluationtime;
		
	/**
	 * 跨表用户id
	 */
	
	private Long crossuserid;
		
	/**
	 * 跨表主键id
	 */
	
	private Long crossrefid;
				
	
	/**
	 * 设置：目的地
	 */
	 
	public void setDestination(String destination) {
		this.destination = destination;
	}
	
	/**
	 * 获取：目的地
	 */
	public String getDestination() {
		return destination;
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
	 * 设置：车牌号
	 */
	 
	public void setLicenseplatenumber(String licenseplatenumber) {
		this.licenseplatenumber = licenseplatenumber;
	}
	
	/**
	 * 获取：车牌号
	 */
	public String getLicenseplatenumber() {
		return licenseplatenumber;
	}
				
	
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
	 * 设置：学号
	 */
	 
	public void setStudentnumber(String studentnumber) {
		this.studentnumber = studentnumber;
	}
	
	/**
	 * 获取：学号
	 */
	public String getStudentnumber() {
		return studentnumber;
	}
				
	
	/**
	 * 设置：学生姓名
	 */
	 
	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}
	
	/**
	 * 获取：学生姓名
	 */
	public String getStudentname() {
		return studentname;
	}
				
	
	/**
	 * 设置：车内环境
	 */
	 
	public void setInteriorenvironment(String interiorenvironment) {
		this.interiorenvironment = interiorenvironment;
	}
	
	/**
	 * 获取：车内环境
	 */
	public String getInteriorenvironment() {
		return interiorenvironment;
	}
				
	
	/**
	 * 设置：乘车体验
	 */
	 
	public void setRideexperience(String rideexperience) {
		this.rideexperience = rideexperience;
	}
	
	/**
	 * 获取：乘车体验
	 */
	public String getRideexperience() {
		return rideexperience;
	}
				
	
	/**
	 * 设置：是否准时
	 */
	 
	public void setWhetherontime(String whetherontime) {
		this.whetherontime = whetherontime;
	}
	
	/**
	 * 获取：是否准时
	 */
	public String getWhetherontime() {
		return whetherontime;
	}
				
	
	/**
	 * 设置：总体评分
	 */
	 
	public void setOverallscore(String overallscore) {
		this.overallscore = overallscore;
	}
	
	/**
	 * 获取：总体评分
	 */
	public String getOverallscore() {
		return overallscore;
	}
				
	
	/**
	 * 设置：评价
	 */
	 
	public void setEvaluation(String evaluation) {
		this.evaluation = evaluation;
	}
	
	/**
	 * 获取：评价
	 */
	public String getEvaluation() {
		return evaluation;
	}
				
	
	/**
	 * 设置：评价时间
	 */
	 
	public void setEvaluationtime(Date evaluationtime) {
		this.evaluationtime = evaluationtime;
	}
	
	/**
	 * 获取：评价时间
	 */
	public Date getEvaluationtime() {
		return evaluationtime;
	}
				
	
	/**
	 * 设置：跨表用户id
	 */
	 
	public void setCrossuserid(Long crossuserid) {
		this.crossuserid = crossuserid;
	}
	
	/**
	 * 获取：跨表用户id
	 */
	public Long getCrossuserid() {
		return crossuserid;
	}
				
	
	/**
	 * 设置：跨表主键id
	 */
	 
	public void setCrossrefid(Long crossrefid) {
		this.crossrefid = crossrefid;
	}
	
	/**
	 * 获取：跨表主键id
	 */
	public Long getCrossrefid() {
		return crossrefid;
	}
			
}
