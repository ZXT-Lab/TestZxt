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


import com.dao.CompletedorderDao;
import com.entity.CompletedorderEntity;
import com.service.CompletedorderService;
import com.entity.vo.CompletedorderVO;
import com.entity.view.CompletedorderView;

@Service("completedorderService")
public class CompletedorderServiceImpl extends ServiceImpl<CompletedorderDao, CompletedorderEntity> implements CompletedorderService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CompletedorderEntity> page = this.selectPage(
                new Query<CompletedorderEntity>(params).getPage(),
                new EntityWrapper<CompletedorderEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CompletedorderEntity> wrapper) {
		  Page<CompletedorderView> page =new Query<CompletedorderView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<CompletedorderVO> selectListVO(Wrapper<CompletedorderEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CompletedorderVO selectVO(Wrapper<CompletedorderEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CompletedorderView> selectListView(Wrapper<CompletedorderEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CompletedorderView selectView(Wrapper<CompletedorderEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
