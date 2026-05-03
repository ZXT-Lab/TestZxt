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


import com.dao.StudentsDao;
import com.entity.StudentsEntity;
import com.service.StudentsService;
import com.entity.vo.StudentsVO;
import com.entity.view.StudentsView;

@Service("studentsService")
public class StudentsServiceImpl extends ServiceImpl<StudentsDao, StudentsEntity> implements StudentsService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<StudentsEntity> page = this.selectPage(
                new Query<StudentsEntity>(params).getPage(),
                new EntityWrapper<StudentsEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<StudentsEntity> wrapper) {
		  Page<StudentsView> page =new Query<StudentsView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<StudentsVO> selectListVO(Wrapper<StudentsEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public StudentsVO selectVO(Wrapper<StudentsEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<StudentsView> selectListView(Wrapper<StudentsEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public StudentsView selectView(Wrapper<StudentsEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<StudentsEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<StudentsEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<StudentsEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }



}
