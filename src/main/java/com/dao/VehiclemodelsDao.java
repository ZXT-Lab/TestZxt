package com.dao;

import com.entity.VehiclemodelsEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.VehiclemodelsVO;
import com.entity.view.VehiclemodelsView;


/**
 * 车型
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface VehiclemodelsDao extends BaseMapper<VehiclemodelsEntity> {
	
	List<VehiclemodelsVO> selectListVO(@Param("ew") Wrapper<VehiclemodelsEntity> wrapper);
	
	VehiclemodelsVO selectVO(@Param("ew") Wrapper<VehiclemodelsEntity> wrapper);
	
	List<VehiclemodelsView> selectListView(@Param("ew") Wrapper<VehiclemodelsEntity> wrapper);

	List<VehiclemodelsView> selectListView(Pagination page,@Param("ew") Wrapper<VehiclemodelsEntity> wrapper);

	
	VehiclemodelsView selectView(@Param("ew") Wrapper<VehiclemodelsEntity> wrapper);
	

}
