package com.entity.model;

import com.entity.DriversEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
 

/**
 * 司机
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public class DriversModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 密码
	 */
	
	private String password;
		
	/**
	 * 司机姓名
	 */
	
	private String driverslastname;
		
	/**
	 * 性别
	 */
	
	private String gender;
		
	/**
	 * 年龄
	 */
	
	private Integer age;
		
	/**
	 * 联系电话
	 */
	
	private String contactnumber;
		
	/**
	 * 身份证号
	 */
	
	private String idnumbernumber;
		
	/**
	 * 驾驶证
	 */
	
	private String headportrait;
		
	/**
	 * 是否审核
	 */
	
	private String sfsh;
		
	/**
	 * 审核回复
	 */
	
	private String shhf;
				
	
	/**
	 * 设置：密码
	 */
	 
	public void setPassword(String password) {
		this.password = password;
	}
	
	/**
	 * 获取：密码
	 */
	public String getPassword() {
		return password;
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
	 * 设置：性别
	 */
	 
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	/**
	 * 获取：性别
	 */
	public String getGender() {
		return gender;
	}
				
	
	/**
	 * 设置：年龄
	 */
	 
	public void setAge(Integer age) {
		this.age = age;
	}
	
	/**
	 * 获取：年龄
	 */
	public Integer getAge() {
		return age;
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
	 * 设置：身份证号
	 */
	 
	public void setIdnumbernumber(String idnumbernumber) {
		this.idnumbernumber = idnumbernumber;
	}
	
	/**
	 * 获取：身份证号
	 */
	public String getIdnumbernumber() {
		return idnumbernumber;
	}
				
	
	/**
	 * 设置：驾驶证
	 */
	 
	public void setHeadportrait(String headportrait) {
		this.headportrait = headportrait;
	}
	
	/**
	 * 获取：驾驶证
	 */
	public String getHeadportrait() {
		return headportrait;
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
