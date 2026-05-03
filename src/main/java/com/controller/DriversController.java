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

import com.entity.TokenEntity;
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

import com.entity.DriversEntity;
import com.entity.view.DriversView;

import com.service.DriversService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 司机
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@RestController
@RequestMapping("/drivers")
public class DriversController {
    @Autowired
    private DriversService driversService;






	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
        // 根据登录查询用户信息
        DriversEntity u = driversService.selectOne(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", username));
        // 当用户不存在或验证密码不通过时
		if(u==null || !u.getPassword().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 如果用户是待审核状态，返回请联系管理员审核提示
		if(!"是".equals(u.getSfsh())) return R.error("账号已锁定，请联系管理员审核。");
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"drivers",  "drivers" );
        //返回token
		return R.ok().put("token", token);
	}


	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody DriversEntity drivers){
    	//ValidatorUtils.validateEntity(drivers);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	DriversEntity u = driversService.selectOne(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", drivers.getDriveraccountnumber()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        if(driversService.selectCount(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", drivers.getDriveraccountnumber()))>0) {
            return R.error("司机账号已存在");
        }
		Long uId = new Date().getTime();
		drivers.setId(uId);
        //保存用户
        driversService.insert(drivers);
        return R.ok();
    }


	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}

	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        DriversEntity u = driversService.selectById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
        //根据登录账号判断是否存在用户信息，否则返回错误信息
        DriversEntity u = driversService.selectOne(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
    	u.setPassword("123456");
        driversService.updateById(u);
        return R.ok("密码已重置为：123456");
    }



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DriversEntity drivers,
		HttpServletRequest request){

        //设置查询条件
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();


        //查询结果
		PageUtils page = driversService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, drivers), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DriversEntity drivers,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();

        //查询结果
		PageUtils page = driversService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, drivers), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DriversEntity drivers){
       	EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();
      	ew.allEq(MPUtil.allEQMapPre( drivers, "drivers"));
        return R.ok().put("data", driversService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DriversEntity drivers){
        EntityWrapper< DriversEntity> ew = new EntityWrapper< DriversEntity>();
 		ew.allEq(MPUtil.allEQMapPre( drivers, "drivers"));
		DriversView driversView =  driversService.selectView(ew);
		return R.ok("查询司机成功").put("data", driversView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DriversEntity drivers = driversService.selectById(id);
        drivers = driversService.selectView(new EntityWrapper<DriversEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(drivers,deSens);
        return R.ok().put("data", drivers);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DriversEntity drivers = driversService.selectById(id);
        drivers = driversService.selectView(new EntityWrapper<DriversEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(drivers,deSens);
        return R.ok().put("data", drivers);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DriversEntity drivers, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(driversService.selectCount(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", drivers.getDriveraccountnumber()))>0) {
            return R.error("司机账号已存在");
        }
        //ValidatorUtils.validateEntity(drivers);
        //验证账号唯一性，否则返回错误信息
        DriversEntity u = driversService.selectOne(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", drivers.getDriveraccountnumber()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	drivers.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());

		drivers.setId(new Date().getTime());
        driversService.insert(drivers);
        return R.ok().put("data",drivers.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DriversEntity drivers, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(driversService.selectCount(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", drivers.getDriveraccountnumber()))>0) {
            return R.error("司机账号已存在");
        }
    	//ValidatorUtils.validateEntity(drivers);
        //验证账号唯一性，否则返回错误信息
    	DriversEntity u = driversService.selectOne(new EntityWrapper<DriversEntity>().eq("driveraccountnumber", drivers.getDriveraccountnumber()));
		if(u!=null) {
			return R.error("用户已存在");
		}
        drivers.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());

		drivers.setId(new Date().getTime());
        driversService.insert(drivers);
        return R.ok().put("data",drivers.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DriversEntity drivers, HttpServletRequest request){
        //ValidatorUtils.validateEntity(drivers);
        //验证字段唯一性，否则返回错误信息
        if(driversService.selectCount(new EntityWrapper<DriversEntity>().ne("id", drivers.getId()).eq("driveraccountnumber", drivers.getDriveraccountnumber()))>0) {
            return R.error("司机账号已存在");
        }
        //全部更新
        driversService.updateById(drivers);
    if(null!=drivers.getDriveraccountnumber()){
        // 修改token
        TokenEntity tokenEntity = new TokenEntity();
        tokenEntity.setUsername(drivers.getDriveraccountnumber());
        tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", drivers.getId()));
    }
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<DriversEntity> list = new ArrayList<DriversEntity>();
        for(Long id : ids) {
            DriversEntity drivers = driversService.selectById(id);
            drivers.setSfsh(sfsh);
            drivers.setShhf(shhf);
            list.add(drivers);
        }
        driversService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        driversService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }








    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_drivers_" + xColumnName + "_" + yColumnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        //构建查询统计条件
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();
        //获取结果
        List<Map<String, Object>> result = driversService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        Collections.sort(result, (map1, map2) -> {
            // 假设 total 总是存在并且是数值类型
            Number total1 = (Number) map1.get("total");
            Number total2 = (Number) map2.get("total");
            if(total1==null)
            {
                total1 = 0;
            }
            if(total2==null)
            {
                total2 = 0;
            }
            return Double.compare(total2.doubleValue(), total1.doubleValue());
        });
        return R.ok().put("data", result);
    }

    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public R valueMul(@PathVariable("xColumnName") String xColumnName,@RequestParam String yColumnNameMul, HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_drivers_" + xColumnName + "_" + yColumnNameMul + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //构建查询统计条件
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = driversService.selectValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * （按值统计）时间统计类型
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}/{timeStatType}")
    public R valueDay(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_drivers_" + xColumnName + "_" + yColumnName + "_"+timeStatType+".json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        //构建查询统计条件
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();
        List<Map<String, Object>> result = driversService.selectTimeStatValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计）时间统计类型(多)
     */
    @RequestMapping("/valueMul/{xColumnName}/{timeStatType}")
    public R valueMulDay(@PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,@RequestParam String yColumnNameMul,HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_drivers_" + xColumnName + "_" + yColumnNameMul + "_" + timeStatType + ".json");
        if (java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        //构建查询统计条件
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = driversService.selectTimeStatValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * 分组统计
     */
    @RequestMapping("/group/{columnName}")
    public R group(@PathVariable("columnName") String columnName,HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("group_drivers_" + columnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)){
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        //构建查询统计条件
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();
        List<Map<String, Object>> result = driversService.selectGroup(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }




    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,DriversEntity drivers, HttpServletRequest request){
        EntityWrapper<DriversEntity> ew = new EntityWrapper<DriversEntity>();
        int count = driversService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, drivers), params), params));
        return R.ok().put("data", count);
    }

}
