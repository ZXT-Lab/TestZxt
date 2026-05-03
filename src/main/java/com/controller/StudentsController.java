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

import com.entity.StudentsEntity;
import com.entity.view.StudentsView;

import com.service.StudentsService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 学生
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:34
 */
@RestController
@RequestMapping("/students")
public class StudentsController {
    @Autowired
    private StudentsService studentsService;






	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
        // 根据登录查询用户信息
        StudentsEntity u = studentsService.selectOne(new EntityWrapper<StudentsEntity>().eq("studentnumber", username));
        // 当用户不存在或验证密码不通过时
		if(u==null || !u.getPassword().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 如果用户是待审核状态，返回请联系管理员审核提示
		if(!"是".equals(u.getSfsh())) return R.error("账号已锁定，请联系管理员审核。");
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"students",  "students" );
        //返回token
		return R.ok().put("token", token);
	}


	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody StudentsEntity students){
    	//ValidatorUtils.validateEntity(students);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	StudentsEntity u = studentsService.selectOne(new EntityWrapper<StudentsEntity>().eq("studentnumber", students.getStudentnumber()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        if(studentsService.selectCount(new EntityWrapper<StudentsEntity>().eq("studentnumber", students.getStudentnumber()))>0) {
            return R.error("学号已存在");
        }
		Long uId = new Date().getTime();
		students.setId(uId);
        //保存用户
        studentsService.insert(students);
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
        StudentsEntity u = studentsService.selectById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
        //根据登录账号判断是否存在用户信息，否则返回错误信息
        StudentsEntity u = studentsService.selectOne(new EntityWrapper<StudentsEntity>().eq("studentnumber", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
    	u.setPassword("123456");
        studentsService.updateById(u);
        return R.ok("密码已重置为：123456");
    }



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,StudentsEntity students,
		HttpServletRequest request){

        //设置查询条件
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();


        //查询结果
		PageUtils page = studentsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, students), params), params));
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
    public R list(@RequestParam Map<String, Object> params,StudentsEntity students,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();

        //查询结果
		PageUtils page = studentsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, students), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( StudentsEntity students){
       	EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();
      	ew.allEq(MPUtil.allEQMapPre( students, "students"));
        return R.ok().put("data", studentsService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(StudentsEntity students){
        EntityWrapper< StudentsEntity> ew = new EntityWrapper< StudentsEntity>();
 		ew.allEq(MPUtil.allEQMapPre( students, "students"));
		StudentsView studentsView =  studentsService.selectView(ew);
		return R.ok("查询学生成功").put("data", studentsView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        StudentsEntity students = studentsService.selectById(id);
        students = studentsService.selectView(new EntityWrapper<StudentsEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(students,deSens);
        return R.ok().put("data", students);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        StudentsEntity students = studentsService.selectById(id);
        students = studentsService.selectView(new EntityWrapper<StudentsEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(students,deSens);
        return R.ok().put("data", students);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody StudentsEntity students, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(studentsService.selectCount(new EntityWrapper<StudentsEntity>().eq("studentnumber", students.getStudentnumber()))>0) {
            return R.error("学号已存在");
        }
        //ValidatorUtils.validateEntity(students);
        //验证账号唯一性，否则返回错误信息
        StudentsEntity u = studentsService.selectOne(new EntityWrapper<StudentsEntity>().eq("studentnumber", students.getStudentnumber()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	students.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());

		students.setId(new Date().getTime());
        studentsService.insert(students);
        return R.ok().put("data",students.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody StudentsEntity students, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(studentsService.selectCount(new EntityWrapper<StudentsEntity>().eq("studentnumber", students.getStudentnumber()))>0) {
            return R.error("学号已存在");
        }
    	//ValidatorUtils.validateEntity(students);
        //验证账号唯一性，否则返回错误信息
    	StudentsEntity u = studentsService.selectOne(new EntityWrapper<StudentsEntity>().eq("studentnumber", students.getStudentnumber()));
		if(u!=null) {
			return R.error("用户已存在");
		}
        students.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());

		students.setId(new Date().getTime());
        studentsService.insert(students);
        return R.ok().put("data",students.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody StudentsEntity students, HttpServletRequest request){
        //ValidatorUtils.validateEntity(students);
        //验证字段唯一性，否则返回错误信息
        if(studentsService.selectCount(new EntityWrapper<StudentsEntity>().ne("id", students.getId()).eq("studentnumber", students.getStudentnumber()))>0) {
            return R.error("学号已存在");
        }
        //全部更新
        studentsService.updateById(students);
    if(null!=students.getStudentnumber()){
        // 修改token
        TokenEntity tokenEntity = new TokenEntity();
        tokenEntity.setUsername(students.getStudentnumber());
        tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", students.getId()));
    }
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<StudentsEntity> list = new ArrayList<StudentsEntity>();
        for(Long id : ids) {
            StudentsEntity students = studentsService.selectById(id);
            students.setSfsh(sfsh);
            students.setShhf(shhf);
            list.add(students);
        }
        studentsService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        studentsService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }








    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_students_" + xColumnName + "_" + yColumnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        //构建查询统计条件
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();
        //获取结果
        List<Map<String, Object>> result = studentsService.selectValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("value_students_" + xColumnName + "_" + yColumnNameMul + "_timeType.json");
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
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = studentsService.selectValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("value_students_" + xColumnName + "_" + yColumnName + "_"+timeStatType+".json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        //构建查询统计条件
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();
        List<Map<String, Object>> result = studentsService.selectTimeStatValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("value_students_" + xColumnName + "_" + yColumnNameMul + "_" + timeStatType + ".json");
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
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = studentsService.selectTimeStatValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("group_students_" + columnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)){
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        //构建查询统计条件
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();
        List<Map<String, Object>> result = studentsService.selectGroup(params, ew);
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
    public R count(@RequestParam Map<String, Object> params,StudentsEntity students, HttpServletRequest request){
        EntityWrapper<StudentsEntity> ew = new EntityWrapper<StudentsEntity>();
        int count = studentsService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, students), params), params));
        return R.ok().put("data", count);
    }

}
