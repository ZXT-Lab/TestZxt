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


import com.dao.VehiclegroupbuyingDao;
import com.entity.VehiclegroupbuyingEntity;
import com.service.VehiclegroupbuyingService;
import com.entity.vo.VehiclegroupbuyingVO;
import com.entity.view.VehiclegroupbuyingView;

@Service("vehiclegroupbuyingService")
public class VehiclegroupbuyingServiceImpl extends ServiceImpl<VehiclegroupbuyingDao, VehiclegroupbuyingEntity> implements VehiclegroupbuyingService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<VehiclegroupbuyingEntity> page = this.selectPage(
                new Query<VehiclegroupbuyingEntity>(params).getPage(),
                new EntityWrapper<VehiclegroupbuyingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<VehiclegroupbuyingEntity> wrapper) {
		  Page<VehiclegroupbuyingView> page =new Query<VehiclegroupbuyingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<VehiclegroupbuyingVO> selectListVO(Wrapper<VehiclegroupbuyingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public VehiclegroupbuyingVO selectVO(Wrapper<VehiclegroupbuyingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<VehiclegroupbuyingView> selectListView(Wrapper<VehiclegroupbuyingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public VehiclegroupbuyingView selectView(Wrapper<VehiclegroupbuyingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<VehiclegroupbuyingEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<VehiclegroupbuyingEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<VehiclegroupbuyingEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }



}
