package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 取消订单
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@TableName("cancelorder")
public class CancelorderEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public CancelorderEntity() {
		
	}
	
	public CancelorderEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 拼车号
	 */
					
	private String carpoolingnumber;
	
	/**
	 * 出发地
	 */
					
	private String departureplace;
	
	/**
	 * 目的地
	 */
					
	private String destination;
	
	/**
	 * 出发时间
	 */
					
	private String departuretime;
	
	/**
	 * 拼团价
	 */
					
	private Integer groupingprice;
	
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
	 * 联系电话
	 */
					
	private String contactnumber;
	
	/**
	 * 学号
	 */
					
	private String studentnumber;
	
	/**
	 * 学生姓名
	 */
					
	private String studentname;
	
	/**
	 * 手机号
	 */
					
	private String mobilenumber;
	
	/**
	 * 取消时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date cancellationtime;
	
	/**
	 * 取消说明
	 */
					
	private String cancellationdescription;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：拼车号
	 */
	public void setCarpoolingnumber(String carpoolingnumber) {
		this.carpoolingnumber = carpoolingnumber;
	}
	/**
	 * 获取：拼车号
	 */
	public String getCarpoolingnumber() {
		return carpoolingnumber;
	}
	/**
	 * 设置：出发地
	 */
	public void setDepartureplace(String departureplace) {
		this.departureplace = departureplace;
	}
	/**
	 * 获取：出发地
	 */
	public String getDepartureplace() {
		return departureplace;
	}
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
	 * 设置：出发时间
	 */
	public void setDeparturetime(String departuretime) {
		this.departuretime = departuretime;
	}
	/**
	 * 获取：出发时间
	 */
	public String getDeparturetime() {
		return departuretime;
	}
	/**
	 * 设置：拼团价
	 */
	public void setGroupingprice(Integer groupingprice) {
		this.groupingprice = groupingprice;
	}
	/**
	 * 获取：拼团价
	 */
	public Integer getGroupingprice() {
		return groupingprice;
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
	 * 设置：手机号
	 */
	public void setMobilenumber(String mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	/**
	 * 获取：手机号
	 */
	public String getMobilenumber() {
		return mobilenumber;
	}
	/**
	 * 设置：取消时间
	 */
	public void setCancellationtime(Date cancellationtime) {
		this.cancellationtime = cancellationtime;
	}
	/**
	 * 获取：取消时间
	 */
	public Date getCancellationtime() {
		return cancellationtime;
	}
	/**
	 * 设置：取消说明
	 */
	public void setCancellationdescription(String cancellationdescription) {
		this.cancellationdescription = cancellationdescription;
	}
	/**
	 * 获取：取消说明
	 */
	public String getCancellationdescription() {
		return cancellationdescription;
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
