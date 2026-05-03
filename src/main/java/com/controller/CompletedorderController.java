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

import com.entity.CompletedorderEntity;
import com.entity.view.CompletedorderView;

import com.service.CompletedorderService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 完成订单
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:36
 */
@RestController
@RequestMapping("/completedorder")
public class CompletedorderController {
    @Autowired
    private CompletedorderService completedorderService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CompletedorderEntity completedorder,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("drivers")) {
			completedorder.setDriveraccountnumber((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("students")) {
			completedorder.setStudentnumber((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<CompletedorderEntity> ew = new EntityWrapper<CompletedorderEntity>();


        //查询结果
		PageUtils page = completedorderService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, completedorder), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CompletedorderEntity completedorder,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<CompletedorderEntity> ew = new EntityWrapper<CompletedorderEntity>();

        //查询结果
		PageUtils page = completedorderService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, completedorder), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CompletedorderEntity completedorder){
       	EntityWrapper<CompletedorderEntity> ew = new EntityWrapper<CompletedorderEntity>();
      	ew.allEq(MPUtil.allEQMapPre( completedorder, "completedorder"));
        return R.ok().put("data", completedorderService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CompletedorderEntity completedorder){
        EntityWrapper< CompletedorderEntity> ew = new EntityWrapper< CompletedorderEntity>();
 		ew.allEq(MPUtil.allEQMapPre( completedorder, "completedorder"));
		CompletedorderView completedorderView =  completedorderService.selectView(ew);
		return R.ok("查询完成订单成功").put("data", completedorderView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CompletedorderEntity completedorder = completedorderService.selectById(id);
        completedorder = completedorderService.selectView(new EntityWrapper<CompletedorderEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(completedorder,deSens);
        return R.ok().put("data", completedorder);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CompletedorderEntity completedorder = completedorderService.selectById(id);
        completedorder = completedorderService.selectView(new EntityWrapper<CompletedorderEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(completedorder,deSens);
        return R.ok().put("data", completedorder);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CompletedorderEntity completedorder, HttpServletRequest request){
        //ValidatorUtils.validateEntity(completedorder);

        completedorderService.insert(completedorder);
        return R.ok().put("data",completedorder.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CompletedorderEntity completedorder, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(completedorder);

        completedorderService.insert(completedorder);
        return R.ok().put("data",completedorder.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CompletedorderEntity completedorder, HttpServletRequest request){
        //ValidatorUtils.validateEntity(completedorder);
        //全部更新
        completedorderService.updateById(completedorder);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        completedorderService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
