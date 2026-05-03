package com.dao;

import com.entity.CompletedorderEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.CompletedorderVO;
import com.entity.view.CompletedorderView;


/**
 * 完成订单
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:36
 */
public interface CompletedorderDao extends BaseMapper<CompletedorderEntity> {
	
	List<CompletedorderVO> selectListVO(@Param("ew") Wrapper<CompletedorderEntity> wrapper);
	
	CompletedorderVO selectVO(@Param("ew") Wrapper<CompletedorderEntity> wrapper);
	
	List<CompletedorderView> selectListView(@Param("ew") Wrapper<CompletedorderEntity> wrapper);

	List<CompletedorderView> selectListView(Pagination page,@Param("ew") Wrapper<CompletedorderEntity> wrapper);

	
	CompletedorderView selectView(@Param("ew") Wrapper<CompletedorderEntity> wrapper);
	

}
