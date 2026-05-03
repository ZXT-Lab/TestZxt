package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.StudentsEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.StudentsVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.StudentsView;


/**
 * 学生
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:34
 */
public interface StudentsService extends IService<StudentsEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<StudentsVO> selectListVO(Wrapper<StudentsEntity> wrapper);
   	
   	StudentsVO selectVO(@Param("ew") Wrapper<StudentsEntity> wrapper);
   	
   	List<StudentsView> selectListView(Wrapper<StudentsEntity> wrapper);
   	
   	StudentsView selectView(@Param("ew") Wrapper<StudentsEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<StudentsEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<StudentsEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<StudentsEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<StudentsEntity> wrapper);



}

