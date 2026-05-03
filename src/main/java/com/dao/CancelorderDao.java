package com.dao;

import com.entity.CancelorderEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.CancelorderVO;
import com.entity.view.CancelorderView;


/**
 * 取消订单
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface CancelorderDao extends BaseMapper<CancelorderEntity> {
	
	List<CancelorderVO> selectListVO(@Param("ew") Wrapper<CancelorderEntity> wrapper);
	
	CancelorderVO selectVO(@Param("ew") Wrapper<CancelorderEntity> wrapper);
	
	List<CancelorderView> selectListView(@Param("ew") Wrapper<CancelorderEntity> wrapper);

	List<CancelorderView> selectListView(Pagination page,@Param("ew") Wrapper<CancelorderEntity> wrapper);

	
	CancelorderView selectView(@Param("ew") Wrapper<CancelorderEntity> wrapper);
	

}
