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
 * 车辆拼团
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@TableName("vehiclegroupbuying")
public class VehiclegroupbuyingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public VehiclegroupbuyingEntity() {
		
	}
	
	public VehiclegroupbuyingEntity(T t) {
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
	 * 路过站
	 */
					
	private String passingstation;
	
	/**
	 * 目的地
	 */
					
	private String destination;
	
	/**
	 * 出发时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date departuretime;
	
	/**
	 * 拼车人数
	 */
					
	private Integer numberofcarpoolers;
	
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
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
					
	private Integer clicknum;
	
	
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
	 * 设置：路过站
	 */
	public void setPassingstation(String passingstation) {
		this.passingstation = passingstation;
	}
	/**
	 * 获取：路过站
	 */
	public String getPassingstation() {
		return passingstation;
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
	public void setDeparturetime(Date departuretime) {
		this.departuretime = departuretime;
	}
	/**
	 * 获取：出发时间
	 */
	public Date getDeparturetime() {
		return departuretime;
	}
	/**
	 * 设置：拼车人数
	 */
	public void setNumberofcarpoolers(Integer numberofcarpoolers) {
		this.numberofcarpoolers = numberofcarpoolers;
	}
	/**
	 * 获取：拼车人数
	 */
	public Integer getNumberofcarpoolers() {
		return numberofcarpoolers;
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
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：点击次数
	 */
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
	}

}
