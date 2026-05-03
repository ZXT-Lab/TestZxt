package com.dao;

import com.entity.OrderevaluationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.OrderevaluationVO;
import com.entity.view.OrderevaluationView;


/**
 * 订单评价
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:36
 */
public interface OrderevaluationDao extends BaseMapper<OrderevaluationEntity> {
	
	List<OrderevaluationVO> selectListVO(@Param("ew") Wrapper<OrderevaluationEntity> wrapper);
	
	OrderevaluationVO selectVO(@Param("ew") Wrapper<OrderevaluationEntity> wrapper);
	
	List<OrderevaluationView> selectListView(@Param("ew") Wrapper<OrderevaluationEntity> wrapper);

	List<OrderevaluationView> selectListView(Pagination page,@Param("ew") Wrapper<OrderevaluationEntity> wrapper);

	
	OrderevaluationView selectView(@Param("ew") Wrapper<OrderevaluationEntity> wrapper);
	

}
