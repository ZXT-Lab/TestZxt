package com.dao;

import com.entity.GroupbuyinginformationEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.GroupbuyinginformationVO;
import com.entity.view.GroupbuyinginformationView;


/**
 * 拼单信息
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface GroupbuyinginformationDao extends BaseMapper<GroupbuyinginformationEntity> {
	
	List<GroupbuyinginformationVO> selectListVO(@Param("ew") Wrapper<GroupbuyinginformationEntity> wrapper);
	
	GroupbuyinginformationVO selectVO(@Param("ew") Wrapper<GroupbuyinginformationEntity> wrapper);
	
	List<GroupbuyinginformationView> selectListView(@Param("ew") Wrapper<GroupbuyinginformationEntity> wrapper);

	List<GroupbuyinginformationView> selectListView(Pagination page,@Param("ew") Wrapper<GroupbuyinginformationEntity> wrapper);

	
	GroupbuyinginformationView selectView(@Param("ew") Wrapper<GroupbuyinginformationEntity> wrapper);
	

}
