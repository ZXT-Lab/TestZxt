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


import com.dao.GroupbuyinginformationDao;
import com.entity.GroupbuyinginformationEntity;
import com.service.GroupbuyinginformationService;
import com.entity.vo.GroupbuyinginformationVO;
import com.entity.view.GroupbuyinginformationView;

@Service("groupbuyinginformationService")
public class GroupbuyinginformationServiceImpl extends ServiceImpl<GroupbuyinginformationDao, GroupbuyinginformationEntity> implements GroupbuyinginformationService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GroupbuyinginformationEntity> page = this.selectPage(
                new Query<GroupbuyinginformationEntity>(params).getPage(),
                new EntityWrapper<GroupbuyinginformationEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GroupbuyinginformationEntity> wrapper) {
		  Page<GroupbuyinginformationView> page =new Query<GroupbuyinginformationView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<GroupbuyinginformationVO> selectListVO(Wrapper<GroupbuyinginformationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public GroupbuyinginformationVO selectVO(Wrapper<GroupbuyinginformationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<GroupbuyinginformationView> selectListView(Wrapper<GroupbuyinginformationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GroupbuyinginformationView selectView(Wrapper<GroupbuyinginformationEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
