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

import com.entity.VehicleinformationEntity;
import com.entity.view.VehicleinformationView;

import com.service.VehicleinformationService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 车辆信息
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@RestController
@RequestMapping("/vehicleinformation")
public class VehicleinformationController {
    @Autowired
    private VehicleinformationService vehicleinformationService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,VehicleinformationEntity vehicleinformation,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("drivers")) {
			vehicleinformation.setDriveraccountnumber((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<VehicleinformationEntity> ew = new EntityWrapper<VehicleinformationEntity>();


        //查询结果
		PageUtils page = vehicleinformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehicleinformation), params), params));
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
    public R list(@RequestParam Map<String, Object> params,VehicleinformationEntity vehicleinformation,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<VehicleinformationEntity> ew = new EntityWrapper<VehicleinformationEntity>();

        //查询结果
		PageUtils page = vehicleinformationService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehicleinformation), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( VehicleinformationEntity vehicleinformation){
       	EntityWrapper<VehicleinformationEntity> ew = new EntityWrapper<VehicleinformationEntity>();
      	ew.allEq(MPUtil.allEQMapPre( vehicleinformation, "vehicleinformation"));
        return R.ok().put("data", vehicleinformationService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(VehicleinformationEntity vehicleinformation){
        EntityWrapper< VehicleinformationEntity> ew = new EntityWrapper< VehicleinformationEntity>();
 		ew.allEq(MPUtil.allEQMapPre( vehicleinformation, "vehicleinformation"));
		VehicleinformationView vehicleinformationView =  vehicleinformationService.selectView(ew);
		return R.ok("查询车辆信息成功").put("data", vehicleinformationView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        VehicleinformationEntity vehicleinformation = vehicleinformationService.selectById(id);
        vehicleinformation = vehicleinformationService.selectView(new EntityWrapper<VehicleinformationEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(vehicleinformation,deSens);
        return R.ok().put("data", vehicleinformation);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        VehicleinformationEntity vehicleinformation = vehicleinformationService.selectById(id);
        vehicleinformation = vehicleinformationService.selectView(new EntityWrapper<VehicleinformationEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(vehicleinformation,deSens);
        return R.ok().put("data", vehicleinformation);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody VehicleinformationEntity vehicleinformation, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(vehicleinformationService.selectCount(new EntityWrapper<VehicleinformationEntity>().eq("licenseplatenumber", vehicleinformation.getLicenseplatenumber()))>0) {
            return R.error("车牌号已存在");
        }
        //ValidatorUtils.validateEntity(vehicleinformation);

        vehicleinformationService.insert(vehicleinformation);
        return R.ok().put("data",vehicleinformation.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody VehicleinformationEntity vehicleinformation, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(vehicleinformationService.selectCount(new EntityWrapper<VehicleinformationEntity>().eq("licenseplatenumber", vehicleinformation.getLicenseplatenumber()))>0) {
            return R.error("车牌号已存在");
        }
    	//ValidatorUtils.validateEntity(vehicleinformation);

        vehicleinformationService.insert(vehicleinformation);
        return R.ok().put("data",vehicleinformation.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody VehicleinformationEntity vehicleinformation, HttpServletRequest request){
        //ValidatorUtils.validateEntity(vehicleinformation);
        //验证字段唯一性，否则返回错误信息
        if(vehicleinformationService.selectCount(new EntityWrapper<VehicleinformationEntity>().ne("id", vehicleinformation.getId()).eq("licenseplatenumber", vehicleinformation.getLicenseplatenumber()))>0) {
            return R.error("车牌号已存在");
        }
        //全部更新
        vehicleinformationService.updateById(vehicleinformation);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<VehicleinformationEntity> list = new ArrayList<VehicleinformationEntity>();
        for(Long id : ids) {
            VehicleinformationEntity vehicleinformation = vehicleinformationService.selectById(id);
            vehicleinformation.setSfsh(sfsh);
            vehicleinformation.setShhf(shhf);
            list.add(vehicleinformation);
        }
        vehicleinformationService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        vehicleinformationService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
