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

import com.entity.CancelorderEntity;
import com.entity.view.CancelorderView;

import com.service.CancelorderService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 取消订单
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@RestController
@RequestMapping("/cancelorder")
public class CancelorderController {
    @Autowired
    private CancelorderService cancelorderService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CancelorderEntity cancelorder,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("drivers")) {
			cancelorder.setDriveraccountnumber((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("students")) {
			cancelorder.setStudentnumber((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<CancelorderEntity> ew = new EntityWrapper<CancelorderEntity>();


        //查询结果
		PageUtils page = cancelorderService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cancelorder), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CancelorderEntity cancelorder,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<CancelorderEntity> ew = new EntityWrapper<CancelorderEntity>();

        //查询结果
		PageUtils page = cancelorderService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cancelorder), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CancelorderEntity cancelorder){
       	EntityWrapper<CancelorderEntity> ew = new EntityWrapper<CancelorderEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cancelorder, "cancelorder"));
        return R.ok().put("data", cancelorderService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CancelorderEntity cancelorder){
        EntityWrapper< CancelorderEntity> ew = new EntityWrapper< CancelorderEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cancelorder, "cancelorder"));
		CancelorderView cancelorderView =  cancelorderService.selectView(ew);
		return R.ok("查询取消订单成功").put("data", cancelorderView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CancelorderEntity cancelorder = cancelorderService.selectById(id);
        cancelorder = cancelorderService.selectView(new EntityWrapper<CancelorderEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(cancelorder,deSens);
        return R.ok().put("data", cancelorder);
    }

    /**
     * 前台详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CancelorderEntity cancelorder = cancelorderService.selectById(id);
        cancelorder = cancelorderService.selectView(new EntityWrapper<CancelorderEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(cancelorder,deSens);
        return R.ok().put("data", cancelorder);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CancelorderEntity cancelorder, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cancelorder);

        cancelorderService.insert(cancelorder);
        return R.ok().put("data",cancelorder.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CancelorderEntity cancelorder, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(cancelorder);

        cancelorderService.insert(cancelorder);
        return R.ok().put("data",cancelorder.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CancelorderEntity cancelorder, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cancelorder);
        //全部更新
        cancelorderService.updateById(cancelorder);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<CancelorderEntity> list = new ArrayList<CancelorderEntity>();
        for(Long id : ids) {
            CancelorderEntity cancelorder = cancelorderService.selectById(id);
            cancelorder.setSfsh(sfsh);
            cancelorder.setShhf(shhf);
            list.add(cancelorder);
        }
        cancelorderService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cancelorderService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
