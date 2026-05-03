package com.entity.view;

import com.entity.StudentsEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 学生
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2028-12-31 14:43:34
 */
@TableName("students")
public class StudentsView  extends StudentsEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public StudentsView(){
	}
 
 	public StudentsView(StudentsEntity studentsEntity){
 	try {
			BeanUtils.copyProperties(this, studentsEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
