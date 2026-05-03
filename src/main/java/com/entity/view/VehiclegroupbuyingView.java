package com.entity.view;

import com.entity.VehiclegroupbuyingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 车辆拼团
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@TableName("vehiclegroupbuying")
public class VehiclegroupbuyingView  extends VehiclegroupbuyingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public VehiclegroupbuyingView(){
	}
 
 	public VehiclegroupbuyingView(VehiclegroupbuyingEntity vehiclegroupbuyingEntity){
 	try {
			BeanUtils.copyProperties(this, vehiclegroupbuyingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
