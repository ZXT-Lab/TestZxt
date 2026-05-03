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


import com.dao.DriversDao;
import com.entity.DriversEntity;
import com.service.DriversService;
import com.entity.vo.DriversVO;
import com.entity.view.DriversView;

@Service("driversService")
public class DriversServiceImpl extends ServiceImpl<DriversDao, DriversEntity> implements DriversService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DriversEntity> page = this.selectPage(
                new Query<DriversEntity>(params).getPage(),
                new EntityWrapper<DriversEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DriversEntity> wrapper) {
		  Page<DriversView> page =new Query<DriversView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DriversVO> selectListVO(Wrapper<DriversEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DriversVO selectVO(Wrapper<DriversEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DriversView> selectListView(Wrapper<DriversEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DriversView selectView(Wrapper<DriversEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<DriversEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<DriversEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<DriversEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }



}
