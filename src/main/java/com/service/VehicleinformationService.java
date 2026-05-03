package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.VehicleinformationEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.VehicleinformationVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.VehicleinformationView;


/**
 * 车辆信息
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface VehicleinformationService extends IService<VehicleinformationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<VehicleinformationVO> selectListVO(Wrapper<VehicleinformationEntity> wrapper);
   	
   	VehicleinformationVO selectVO(@Param("ew") Wrapper<VehicleinformationEntity> wrapper);
   	
   	List<VehicleinformationView> selectListView(Wrapper<VehicleinformationEntity> wrapper);
   	
   	VehicleinformationView selectView(@Param("ew") Wrapper<VehicleinformationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<VehicleinformationEntity> wrapper);

   	

}

