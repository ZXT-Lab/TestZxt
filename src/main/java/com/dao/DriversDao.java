package com.dao;

import com.entity.DriversEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DriversVO;
import com.entity.view.DriversView;


/**
 * 司机
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface DriversDao extends BaseMapper<DriversEntity> {
	
	List<DriversVO> selectListVO(@Param("ew") Wrapper<DriversEntity> wrapper);
	
	DriversVO selectVO(@Param("ew") Wrapper<DriversEntity> wrapper);
	
	List<DriversView> selectListView(@Param("ew") Wrapper<DriversEntity> wrapper);

	List<DriversView> selectListView(Pagination page,@Param("ew") Wrapper<DriversEntity> wrapper);

	
	DriversView selectView(@Param("ew") Wrapper<DriversEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params")Map<String, Object> params,@Param("ew") Wrapper<DriversEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DriversEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DriversEntity> wrapper);



}
