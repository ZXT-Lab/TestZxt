package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.CancelorderEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.CancelorderVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.CancelorderView;


/**
 * 取消订单
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface CancelorderService extends IService<CancelorderEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CancelorderVO> selectListVO(Wrapper<CancelorderEntity> wrapper);
   	
   	CancelorderVO selectVO(@Param("ew") Wrapper<CancelorderEntity> wrapper);
   	
   	List<CancelorderView> selectListView(Wrapper<CancelorderEntity> wrapper);
   	
   	CancelorderView selectView(@Param("ew") Wrapper<CancelorderEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CancelorderEntity> wrapper);

   	

}

