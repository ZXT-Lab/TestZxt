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

import com.entity.OrderevaluationEntity;
import com.entity.view.OrderevaluationView;

import com.service.OrderevaluationService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 订单评价
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:36
 */
@RestController
@RequestMapping("/orderevaluation")
public class OrderevaluationController {
    @Autowired
    private OrderevaluationService orderevaluationService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,OrderevaluationEntity orderevaluation,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("drivers")) {
			orderevaluation.setDriveraccountnumber((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("students")) {
			orderevaluation.setStudentnumber((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<OrderevaluationEntity> ew = new EntityWrapper<OrderevaluationEntity>();


        //查询结果
		PageUtils page = orderevaluationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, orderevaluation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,OrderevaluationEntity orderevaluation,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<OrderevaluationEntity> ew = new EntityWrapper<OrderevaluationEntity>();

        //查询结果
		PageUtils page = orderevaluationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, orderevaluation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( OrderevaluationEntity orderevaluation){
       	EntityWrapper<OrderevaluationEntity> ew = new EntityWrapper<OrderevaluationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( orderevaluation, "orderevaluation"));
        return R.ok().put("data", orderevaluationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(OrderevaluationEntity orderevaluation){
        EntityWrapper< OrderevaluationEntity> ew = new EntityWrapper< OrderevaluationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( orderevaluation, "orderevaluation"));
		OrderevaluationView orderevaluationView =  orderevaluationService.selectView(ew);
		return R.ok("查询订单评价成功").put("data", orderevaluationView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        OrderevaluationEntity orderevaluation = orderevaluationService.selectById(id);
        orderevaluation = orderevaluationService.selectView(new EntityWrapper<OrderevaluationEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(orderevaluation,deSens);
        return R.ok().put("data", orderevaluation);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        OrderevaluationEntity orderevaluation = orderevaluationService.selectById(id);
        orderevaluation = orderevaluationService.selectView(new EntityWrapper<OrderevaluationEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(orderevaluation,deSens);
        return R.ok().put("data", orderevaluation);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody OrderevaluationEntity orderevaluation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(orderevaluation);

        orderevaluationService.insert(orderevaluation);
        return R.ok().put("data",orderevaluation.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody OrderevaluationEntity orderevaluation, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(orderevaluation);

        orderevaluationService.insert(orderevaluation);
        return R.ok().put("data",orderevaluation.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody OrderevaluationEntity orderevaluation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(orderevaluation);
        //全部更新
        orderevaluationService.updateById(orderevaluation);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        orderevaluationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
