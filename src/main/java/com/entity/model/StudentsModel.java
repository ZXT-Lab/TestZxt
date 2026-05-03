package com.entity.model;

import com.entity.StudentsEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;
 

/**
 * 学生
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2028-12-31 14:43:34
 */
public class StudentsModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 密码
	 */
	
	private String password;
		
	/**
	 * 学生姓名
	 */
	
	private String studentname;
		
	/**
	 * 性别
	 */
	
	private String gender;
		
	/**
	 * 年龄
	 */
	
	private Integer age;
		
	/**
	 * 专业
	 */
	
	private String specialty;
		
	/**
	 * 手机号
	 */
	
	private String mobilenumber;
		
	/**
	 * 学生证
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
	 * 设置：专业
	 */
	 
	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}
	
	/**
	 * 获取：专业
	 */
	public String getSpecialty() {
		return specialty;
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
	 * 设置：学生证
	 */
	 
	public void setHeadportrait(String headportrait) {
		this.headportrait = headportrait;
	}
	
	/**
	 * 获取：学生证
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
