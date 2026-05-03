package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.GroupbuyinginformationEntity;
import com.entity.view.GroupbuyinginformationView;

import com.service.GroupbuyinginformationService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 拼单信息
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@RestController
@RequestMapping("/groupbuyinginformation")
public class GroupbuyinginformationController {
    @Autowired
    private GroupbuyinginformationService groupbuyinginformationService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GroupbuyinginformationEntity groupbuyinginformation,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("drivers")) {
			groupbuyinginformation.setDriveraccountnumber((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("students")) {
			groupbuyinginformation.setStudentnumber((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<GroupbuyinginformationEntity> ew = new EntityWrapper<GroupbuyinginformationEntity>();


        //查询结果
		PageUtils page = groupbuyinginformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, groupbuyinginformation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GroupbuyinginformationEntity groupbuyinginformation,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<GroupbuyinginformationEntity> ew = new EntityWrapper<GroupbuyinginformationEntity>();

        //查询结果
		PageUtils page = groupbuyinginformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, groupbuyinginformation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GroupbuyinginformationEntity groupbuyinginformation){
       	EntityWrapper<GroupbuyinginformationEntity> ew = new EntityWrapper<GroupbuyinginformationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( groupbuyinginformation, "groupbuyinginformation"));
        return R.ok().put("data", groupbuyinginformationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GroupbuyinginformationEntity groupbuyinginformation){
        EntityWrapper< GroupbuyinginformationEntity> ew = new EntityWrapper< GroupbuyinginformationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( groupbuyinginformation, "groupbuyinginformation"));
		GroupbuyinginformationView groupbuyinginformationView =  groupbuyinginformationService.selectView(ew);
		return R.ok("查询拼单信息成功").put("data", groupbuyinginformationView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GroupbuyinginformationEntity groupbuyinginformation = groupbuyinginformationService.selectById(id);
        groupbuyinginformation = groupbuyinginformationService.selectView(new EntityWrapper<GroupbuyinginformationEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(groupbuyinginformation,deSens);
        return R.ok().put("data", groupbuyinginformation);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GroupbuyinginformationEntity groupbuyinginformation = groupbuyinginformationService.selectById(id);
        groupbuyinginformation = groupbuyinginformationService.selectView(new EntityWrapper<GroupbuyinginformationEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(groupbuyinginformation,deSens);
        return R.ok().put("data", groupbuyinginformation);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GroupbuyinginformationEntity groupbuyinginformation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(groupbuyinginformation);

        groupbuyinginformationService.insert(groupbuyinginformation);
        return R.ok().put("data",groupbuyinginformation.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GroupbuyinginformationEntity groupbuyinginformation, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(groupbuyinginformation);

        groupbuyinginformationService.insert(groupbuyinginformation);
        return R.ok().put("data",groupbuyinginformation.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GroupbuyinginformationEntity groupbuyinginformation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(groupbuyinginformation);
        //全部更新
        groupbuyinginformationService.updateById(groupbuyinginformation);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<GroupbuyinginformationEntity> list = new ArrayList<GroupbuyinginformationEntity>();
        for(Long id : ids) {
            GroupbuyinginformationEntity groupbuyinginformation = groupbuyinginformationService.selectById(id);
            groupbuyinginformation.setSfsh(sfsh);
            groupbuyinginformation.setShhf(shhf);
            list.add(groupbuyinginformation);
        }
        groupbuyinginformationService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        groupbuyinginformationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
