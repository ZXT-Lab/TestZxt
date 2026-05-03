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

import com.entity.VehiclemodelsEntity;
import com.entity.view.VehiclemodelsView;

import com.service.VehiclemodelsService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 车型
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@RestController
@RequestMapping("/vehiclemodels")
public class VehiclemodelsController {
    @Autowired
    private VehiclemodelsService vehiclemodelsService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,VehiclemodelsEntity vehiclemodels,
		HttpServletRequest request){

        //设置查询条件
        EntityWrapper<VehiclemodelsEntity> ew = new EntityWrapper<VehiclemodelsEntity>();


        //查询结果
		PageUtils page = vehiclemodelsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehiclemodels), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,VehiclemodelsEntity vehiclemodels,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<VehiclemodelsEntity> ew = new EntityWrapper<VehiclemodelsEntity>();

        //查询结果
		PageUtils page = vehiclemodelsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehiclemodels), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( VehiclemodelsEntity vehiclemodels){
       	EntityWrapper<VehiclemodelsEntity> ew = new EntityWrapper<VehiclemodelsEntity>();
      	ew.allEq(MPUtil.allEQMapPre( vehiclemodels, "vehiclemodels"));
        return R.ok().put("data", vehiclemodelsService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(VehiclemodelsEntity vehiclemodels){
        EntityWrapper< VehiclemodelsEntity> ew = new EntityWrapper< VehiclemodelsEntity>();
 		ew.allEq(MPUtil.allEQMapPre( vehiclemodels, "vehiclemodels"));
		VehiclemodelsView vehiclemodelsView =  vehiclemodelsService.selectView(ew);
		return R.ok("查询车型成功").put("data", vehiclemodelsView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        VehiclemodelsEntity vehiclemodels = vehiclemodelsService.selectById(id);
        vehiclemodels = vehiclemodelsService.selectView(new EntityWrapper<VehiclemodelsEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(vehiclemodels,deSens);
        return R.ok().put("data", vehiclemodels);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        VehiclemodelsEntity vehiclemodels = vehiclemodelsService.selectById(id);
        vehiclemodels = vehiclemodelsService.selectView(new EntityWrapper<VehiclemodelsEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(vehiclemodels,deSens);
        return R.ok().put("data", vehiclemodels);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody VehiclemodelsEntity vehiclemodels, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(vehiclemodelsService.selectCount(new EntityWrapper<VehiclemodelsEntity>().eq("vehiclemodel", vehiclemodels.getVehiclemodel()))>0) {
            return R.error("车型已存在");
        }
        //ValidatorUtils.validateEntity(vehiclemodels);

        vehiclemodelsService.insert(vehiclemodels);
        return R.ok().put("data",vehiclemodels.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody VehiclemodelsEntity vehiclemodels, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(vehiclemodelsService.selectCount(new EntityWrapper<VehiclemodelsEntity>().eq("vehiclemodel", vehiclemodels.getVehiclemodel()))>0) {
            return R.error("车型已存在");
        }
    	//ValidatorUtils.validateEntity(vehiclemodels);

        vehiclemodelsService.insert(vehiclemodels);
        return R.ok().put("data",vehiclemodels.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody VehiclemodelsEntity vehiclemodels, HttpServletRequest request){
        //ValidatorUtils.validateEntity(vehiclemodels);
        //验证字段唯一性，否则返回错误信息
        if(vehiclemodelsService.selectCount(new EntityWrapper<VehiclemodelsEntity>().ne("id", vehiclemodels.getId()).eq("vehiclemodel", vehiclemodels.getVehiclemodel()))>0) {
            return R.error("车型已存在");
        }
        //全部更新
        vehiclemodelsService.updateById(vehiclemodels);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        vehiclemodelsService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
