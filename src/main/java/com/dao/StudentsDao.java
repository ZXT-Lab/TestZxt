package com.dao;

import com.entity.StudentsEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.StudentsVO;
import com.entity.view.StudentsView;


/**
 * 学生
 * 
 * @author 
 * @email 
 * @date 2028-12-31 14:43:34
 */
public interface StudentsDao extends BaseMapper<StudentsEntity> {
	
	List<StudentsVO> selectListVO(@Param("ew") Wrapper<StudentsEntity> wrapper);
	
	StudentsVO selectVO(@Param("ew") Wrapper<StudentsEntity> wrapper);
	
	List<StudentsView> selectListView(@Param("ew") Wrapper<StudentsEntity> wrapper);

	List<StudentsView> selectListView(Pagination page,@Param("ew") Wrapper<StudentsEntity> wrapper);

	
	StudentsView selectView(@Param("ew") Wrapper<StudentsEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params")Map<String, Object> params,@Param("ew") Wrapper<StudentsEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<StudentsEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<StudentsEntity> wrapper);



}
