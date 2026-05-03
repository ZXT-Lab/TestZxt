package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DriversEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DriversVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DriversView;


/**
 * 司机
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface DriversService extends IService<DriversEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DriversVO> selectListVO(Wrapper<DriversEntity> wrapper);
   	
   	DriversVO selectVO(@Param("ew") Wrapper<DriversEntity> wrapper);
   	
   	List<DriversView> selectListView(Wrapper<DriversEntity> wrapper);
   	
   	DriversView selectView(@Param("ew") Wrapper<DriversEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DriversEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<DriversEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<DriversEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<DriversEntity> wrapper);



}

