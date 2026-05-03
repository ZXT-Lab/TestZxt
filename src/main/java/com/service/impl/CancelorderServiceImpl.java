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


import com.dao.CancelorderDao;
import com.entity.CancelorderEntity;
import com.service.CancelorderService;
import com.entity.vo.CancelorderVO;
import com.entity.view.CancelorderView;

@Service("cancelorderService")
public class CancelorderServiceImpl extends ServiceImpl<CancelorderDao, CancelorderEntity> implements CancelorderService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CancelorderEntity> page = this.selectPage(
                new Query<CancelorderEntity>(params).getPage(),
                new EntityWrapper<CancelorderEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CancelorderEntity> wrapper) {
		  Page<CancelorderView> page =new Query<CancelorderView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<CancelorderVO> selectListVO(Wrapper<CancelorderEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CancelorderVO selectVO(Wrapper<CancelorderEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CancelorderView> selectListView(Wrapper<CancelorderEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CancelorderView selectView(Wrapper<CancelorderEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
