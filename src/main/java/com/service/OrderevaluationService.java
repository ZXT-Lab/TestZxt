package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.OrderevaluationEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.OrderevaluationVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.OrderevaluationView;


/**
 * 订单评价
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:36
 */
public interface OrderevaluationService extends IService<OrderevaluationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<OrderevaluationVO> selectListVO(Wrapper<OrderevaluationEntity> wrapper);
   	
   	OrderevaluationVO selectVO(@Param("ew") Wrapper<OrderevaluationEntity> wrapper);
   	
   	List<OrderevaluationView> selectListView(Wrapper<OrderevaluationEntity> wrapper);
   	
   	OrderevaluationView selectView(@Param("ew") Wrapper<OrderevaluationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<OrderevaluationEntity> wrapper);

   	

}

