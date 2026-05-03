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


import com.dao.VehicleinformationDao;
import com.entity.VehicleinformationEntity;
import com.service.VehicleinformationService;
import com.entity.vo.VehicleinformationVO;
import com.entity.view.VehicleinformationView;

@Service("vehicleinformationService")
public class VehicleinformationServiceImpl extends ServiceImpl<VehicleinformationDao, VehicleinformationEntity> implements VehicleinformationService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<VehicleinformationEntity> page = this.selectPage(
                new Query<VehicleinformationEntity>(params).getPage(),
                new EntityWrapper<VehicleinformationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<VehicleinformationEntity> wrapper) {
		  Page<VehicleinformationView> page =new Query<VehicleinformationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<VehicleinformationVO> selectListVO(Wrapper<VehicleinformationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public VehicleinformationVO selectVO(Wrapper<VehicleinformationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<VehicleinformationView> selectListView(Wrapper<VehicleinformationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public VehicleinformationView selectView(Wrapper<VehicleinformationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
