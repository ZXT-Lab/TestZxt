package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.VehiclemodelsEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.VehiclemodelsVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.VehiclemodelsView;


/**
 * 车型
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface VehiclemodelsService extends IService<VehiclemodelsEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<VehiclemodelsVO> selectListVO(Wrapper<VehiclemodelsEntity> wrapper);
   	
   	VehiclemodelsVO selectVO(@Param("ew") Wrapper<VehiclemodelsEntity> wrapper);
   	
   	List<VehiclemodelsView> selectListView(Wrapper<VehiclemodelsEntity> wrapper);
   	
   	VehiclemodelsView selectView(@Param("ew") Wrapper<VehiclemodelsEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<VehiclemodelsEntity> wrapper);

   	

}

