package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.GroupbuyinginformationEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.GroupbuyinginformationVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.GroupbuyinginformationView;


/**
 * 拼单信息
 *
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
public interface GroupbuyinginformationService extends IService<GroupbuyinginformationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GroupbuyinginformationVO> selectListVO(Wrapper<GroupbuyinginformationEntity> wrapper);
   	
   	GroupbuyinginformationVO selectVO(@Param("ew") Wrapper<GroupbuyinginformationEntity> wrapper);
   	
   	List<GroupbuyinginformationView> selectListView(Wrapper<GroupbuyinginformationEntity> wrapper);
   	
   	GroupbuyinginformationView selectView(@Param("ew") Wrapper<GroupbuyinginformationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GroupbuyinginformationEntity> wrapper);

   	

}

