package com.dao;

import com.entity.VehiclegroupbuyingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.VehiclegroupbuyingVO;
import com.entity.view.VehiclegroupbuyingView;


/**
 * 车辆拼团
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface VehiclegroupbuyingDao extends BaseMapper<VehiclegroupbuyingEntity> {
	
	List<VehiclegroupbuyingVO> selectListVO(@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);
	
	VehiclegroupbuyingVO selectVO(@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);
	
	List<VehiclegroupbuyingView> selectListView(@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);

	List<VehiclegroupbuyingView> selectListView(Pagination page,@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);

	
	VehiclegroupbuyingView selectView(@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params")Map<String, Object> params,@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<VehiclegroupbuyingEntity> wrapper);



}
