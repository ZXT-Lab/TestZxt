package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.CompletedorderEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.CompletedorderVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.CompletedorderView;


/**
 * 完成订单
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:36
 */
public interface CompletedorderService extends IService<CompletedorderEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CompletedorderVO> selectListVO(Wrapper<CompletedorderEntity> wrapper);
   	
   	CompletedorderVO selectVO(@Param("ew") Wrapper<CompletedorderEntity> wrapper);
   	
   	List<CompletedorderView> selectListView(Wrapper<CompletedorderEntity> wrapper);
   	
   	CompletedorderView selectView(@Param("ew") Wrapper<CompletedorderEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CompletedorderEntity> wrapper);

   	

}

