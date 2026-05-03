package com.entity.view;

import com.entity.CancelorderEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 取消订单
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@TableName("cancelorder")
public class CancelorderView  extends CancelorderEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CancelorderView(){
	}
 
 	public CancelorderView(CancelorderEntity cancelorderEntity){
 	try {
			BeanUtils.copyProperties(this, cancelorderEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
