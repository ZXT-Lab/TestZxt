package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.OrderevaluationDao;
import com.entity.OrderevaluationEntity;
import com.service.OrderevaluationService;
import com.entity.vo.OrderevaluationVO;
import com.entity.view.OrderevaluationView;

@Service("orderevaluationService")
public class OrderevaluationServiceImpl extends ServiceImpl<OrderevaluationDao, OrderevaluationEntity> implements OrderevaluationService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<OrderevaluationEntity> page = this.selectPage(
                new Query<OrderevaluationEntity>(params).getPage(),
                new EntityWrapper<OrderevaluationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<OrderevaluationEntity> wrapper) {
		  Page<OrderevaluationView> page =new Query<OrderevaluationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<OrderevaluationVO> selectListVO(Wrapper<OrderevaluationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public OrderevaluationVO selectVO(Wrapper<OrderevaluationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<OrderevaluationView> selectListView(Wrapper<OrderevaluationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public OrderevaluationView selectView(Wrapper<OrderevaluationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
