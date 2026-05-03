package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.VehiclegroupbuyingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.VehiclegroupbuyingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.VehiclegroupbuyingView;


/**
 * 车辆拼团
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface VehiclegroupbuyingService extends IService<VehiclegroupbuyingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<VehiclegroupbuyingVO> selectListVO(Wrapper<VehiclegroupbuyingEntity> wrapper);
   	
   	VehiclegroupbuyingVO selectVO(@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);
   	
   	List<VehiclegroupbuyingView> selectListView(Wrapper<VehiclegroupbuyingEntity> wrapper);
   	
   	VehiclegroupbuyingView selectView(@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<VehiclegroupbuyingEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<VehiclegroupbuyingEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<VehiclegroupbuyingEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<VehiclegroupbuyingEntity> wrapper);



}

