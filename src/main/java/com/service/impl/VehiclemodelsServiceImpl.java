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


import com.dao.VehiclemodelsDao;
import com.entity.VehiclemodelsEntity;
import com.service.VehiclemodelsService;
import com.entity.vo.VehiclemodelsVO;
import com.entity.view.VehiclemodelsView;

@Service("vehiclemodelsService")
public class VehiclemodelsServiceImpl extends ServiceImpl<VehiclemodelsDao, VehiclemodelsEntity> implements VehiclemodelsService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<VehiclemodelsEntity> page = this.selectPage(
                new Query<VehiclemodelsEntity>(params).getPage(),
                new EntityWrapper<VehiclemodelsEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<VehiclemodelsEntity> wrapper) {
		  Page<VehiclemodelsView> page =new Query<VehiclemodelsView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<VehiclemodelsVO> selectListVO(Wrapper<VehiclemodelsEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public VehiclemodelsVO selectVO(Wrapper<VehiclemodelsEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<VehiclemodelsView> selectListView(Wrapper<VehiclemodelsEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public VehiclemodelsView selectView(Wrapper<VehiclemodelsEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
