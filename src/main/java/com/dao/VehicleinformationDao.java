package com.dao;

import com.entity.VehicleinformationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.VehicleinformationVO;
import com.entity.view.VehicleinformationView;


/**
 * 车辆信息
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface VehicleinformationDao extends BaseMapper<VehicleinformationEntity> {
	
	List<VehicleinformationVO> selectListVO(@Param("ew") Wrapper<VehicleinformationEntity> wrapper);
	
	VehicleinformationVO selectVO(@Param("ew") Wrapper<VehicleinformationEntity> wrapper);
	
	List<VehicleinformationView> selectListView(@Param("ew") Wrapper<VehicleinformationEntity> wrapper);

	List<VehicleinformationView> selectListView(Pagination page,@Param("ew") Wrapper<VehicleinformationEntity> wrapper);

	
	VehicleinformationView selectView(@Param("ew") Wrapper<VehicleinformationEntity> wrapper);
	

}
