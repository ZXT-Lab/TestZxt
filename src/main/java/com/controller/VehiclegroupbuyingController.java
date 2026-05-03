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
import com.utils.UserBasedCollaborativeFiltering;
import com.service.GroupbuyinginformationService;
import com.entity.GroupbuyinginformationEntity;

import com.entity.VehiclegroupbuyingEntity;
import com.entity.view.VehiclegroupbuyingView;

import com.service.VehiclegroupbuyingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

/**
 * 车辆拼团
 * 后端接口
 * @author 
 * @email 
 * @date 2028-12-31 14:43:35
 */
@RestController
@RequestMapping("/vehiclegroupbuying")
public class VehiclegroupbuyingController {
    @Autowired
    private VehiclegroupbuyingService vehiclegroupbuyingService;




    @Autowired
    private GroupbuyinginformationService groupbuyinginformationService;





    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,VehiclegroupbuyingEntity vehiclegroupbuying,
                @RequestParam(required = false) Double groupingpricestart,
                @RequestParam(required = false) Double groupingpriceend,
		HttpServletRequest request){

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("drivers")) {
			vehiclegroupbuying.setDriveraccountnumber((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        if(groupingpricestart!=null) ew.ge("groupingprice", groupingpricestart);
        if(groupingpriceend!=null) ew.le("groupingprice", groupingpriceend);


        //查询结果
		PageUtils page = vehiclegroupbuyingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehiclegroupbuying), params), params));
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
    public R list(@RequestParam Map<String, Object> params,VehiclegroupbuyingEntity vehiclegroupbuying,
                @RequestParam(required = false) Double groupingpricestart,
                @RequestParam(required = false) Double groupingpriceend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        if(groupingpricestart!=null) ew.ge("groupingprice", groupingpricestart);
        if(groupingpriceend!=null) ew.le("groupingprice", groupingpriceend);

        //查询结果
		PageUtils page = vehiclegroupbuyingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehiclegroupbuying), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( VehiclegroupbuyingEntity vehiclegroupbuying){
       	EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( vehiclegroupbuying, "vehiclegroupbuying"));
        return R.ok().put("data", vehiclegroupbuyingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(VehiclegroupbuyingEntity vehiclegroupbuying){
        EntityWrapper< VehiclegroupbuyingEntity> ew = new EntityWrapper< VehiclegroupbuyingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( vehiclegroupbuying, "vehiclegroupbuying"));
		VehiclegroupbuyingView vehiclegroupbuyingView =  vehiclegroupbuyingService.selectView(ew);
		return R.ok("查询车辆拼团成功").put("data", vehiclegroupbuyingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        VehiclegroupbuyingEntity vehiclegroupbuying = vehiclegroupbuyingService.selectById(id);
        if(null==vehiclegroupbuying.getClicknum()){
            vehiclegroupbuying.setClicknum(0);
        }
		vehiclegroupbuying.setClicknum(vehiclegroupbuying.getClicknum()+1);
		vehiclegroupbuyingService.updateById(vehiclegroupbuying);
        vehiclegroupbuying = vehiclegroupbuyingService.selectView(new EntityWrapper<VehiclegroupbuyingEntity>().eq("id", id));
				Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(vehiclegroupbuying,deSens);
        return R.ok().put("data", vehiclegroupbuying);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        VehiclegroupbuyingEntity vehiclegroupbuying = vehiclegroupbuyingService.selectById(id);
        if(null==vehiclegroupbuying.getClicknum()){
            vehiclegroupbuying.setClicknum(0);
        }
		vehiclegroupbuying.setClicknum(vehiclegroupbuying.getClicknum()+1);
		vehiclegroupbuyingService.updateById(vehiclegroupbuying);
        vehiclegroupbuying = vehiclegroupbuyingService.selectView(new EntityWrapper<VehiclegroupbuyingEntity>().eq("id", id));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(vehiclegroupbuying,deSens);
        return R.ok().put("data", vehiclegroupbuying);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody VehiclegroupbuyingEntity vehiclegroupbuying, HttpServletRequest request){
        //ValidatorUtils.validateEntity(vehiclegroupbuying);

        vehiclegroupbuyingService.insert(vehiclegroupbuying);
        return R.ok().put("data",vehiclegroupbuying.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody VehiclegroupbuyingEntity vehiclegroupbuying, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(vehiclegroupbuying);

        vehiclegroupbuyingService.insert(vehiclegroupbuying);
        return R.ok().put("data",vehiclegroupbuying.getId());
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody VehiclegroupbuyingEntity vehiclegroupbuying, HttpServletRequest request){
        //ValidatorUtils.validateEntity(vehiclegroupbuying);
        //全部更新
        vehiclegroupbuyingService.updateById(vehiclegroupbuying);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<VehiclegroupbuyingEntity> list = new ArrayList<VehiclegroupbuyingEntity>();
        for(Long id : ids) {
            VehiclegroupbuyingEntity vehiclegroupbuying = vehiclegroupbuyingService.selectById(id);
            vehiclegroupbuying.setSfsh(sfsh);
            vehiclegroupbuying.setShhf(shhf);
            list.add(vehiclegroupbuying);
        }
        vehiclegroupbuyingService.updateBatchById(list);
        return R.ok();
    }



    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        vehiclegroupbuyingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,VehiclegroupbuyingEntity vehiclegroupbuying, HttpServletRequest request,String pre){
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicknum");

        params.put("order", "desc");
		PageUtils page = vehiclegroupbuyingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehiclegroupbuying), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 协同算法（基于用户的协同算法）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,VehiclegroupbuyingEntity vehiclegroupbuying, HttpServletRequest request){
        String userName = (String)request.getSession().getAttribute("username");
        Integer limit = params.get("limit")==null?10:Integer.parseInt(params.get("limit").toString());
        List<GroupbuyinginformationEntity> groupbuyinginformationList = groupbuyinginformationService.selectList(new EntityWrapper<GroupbuyinginformationEntity>());
        Map<String, Map<String, Double>> ratings = new HashMap<>();
        if(groupbuyinginformationList!=null && groupbuyinginformationList.size()>0) {
            for(GroupbuyinginformationEntity groupbuyinginformation : groupbuyinginformationList) {
                Map<String, Double> userRatings = null;
                if(ratings.containsKey(groupbuyinginformation.getStudentnumber().toString())) {
                    userRatings = ratings.get(groupbuyinginformation.getStudentnumber().toString());
                } else {
                    userRatings = new HashMap<>();
                    ratings.put(groupbuyinginformation.getStudentnumber().toString(), userRatings);
                }
                if(userRatings.containsKey(groupbuyinginformation.getVehiclemodel().toString())) {
                    userRatings.put(groupbuyinginformation.getVehiclemodel().toString(), userRatings.get(groupbuyinginformation.getVehiclemodel().toString())+1.0);
                } else {
                    userRatings.put(groupbuyinginformation.getVehiclemodel().toString(), 1.0);
                }
            }
        }
        // 创建协同过滤对象
        UserBasedCollaborativeFiltering filter = new UserBasedCollaborativeFiltering(ratings);

        // 为指定用户推荐物品
        String targetUser = userName;
        int numRecommendations = limit;
        List<String> recommendations = filter.recommendItems(targetUser, numRecommendations);

        // 输出推荐结果
        System.out.println("Recommendations for " + targetUser + ":");
        for (String item : recommendations) {
            System.out.println(item);
        }

        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        ew.in("vehiclemodel", String.join(",", recommendations));
        if(recommendations!=null && recommendations.size()>0) {
            ew.last("order by FIELD(vehiclemodel, "+"'"+String.join("','", recommendations)+"'"+")");
        }

        // 根据协同结果查询结果并返回
        PageUtils page = vehiclegroupbuyingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehiclegroupbuying), params), params));
        List<VehiclegroupbuyingEntity> pageList = (List<VehiclegroupbuyingEntity>)page.getList();
        if(pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            ew = new EntityWrapper<VehiclegroupbuyingEntity>();
            ew.notIn("vehiclemodel", recommendations);
            ew.orderBy("id", false);
            ew.last("limit "+toAddNum);
            pageList.addAll(vehiclegroupbuyingService.selectList(ew));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);

        return R.ok().put("data", page);
    }





    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) throws IOException {
        //读取文件，如果文件存在，则优先返回文件内容
        java.nio.file.Path path = java.nio.file.Paths.get("value_vehiclegroupbuying_" + xColumnName + "_" + yColumnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        //构建查询统计条件
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("drivers")) {
            ew.eq("driveraccountnumber", (String)request.getSession().getAttribute("username"));
        }
        //获取结果
        List<Map<String, Object>> result = vehiclegroupbuyingService.selectValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("value_vehiclegroupbuying_" + xColumnName + "_" + yColumnNameMul + "_timeType.json");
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
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("drivers")) {
            ew.eq("driveraccountnumber", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = vehiclegroupbuyingService.selectValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("value_vehiclegroupbuying_" + xColumnName + "_" + yColumnName + "_"+timeStatType+".json");
        if(java.nio.file.Files.exists(path)) {
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        //构建查询统计条件
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("drivers")) {
            ew.eq("driveraccountnumber", (String)request.getSession().getAttribute("username"));
        }
        List<Map<String, Object>> result = vehiclegroupbuyingService.selectTimeStatValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("value_vehiclegroupbuying_" + xColumnName + "_" + yColumnNameMul + "_" + timeStatType + ".json");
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
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("drivers")) {
            ew.eq("driveraccountnumber", (String)request.getSession().getAttribute("username"));
        }
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = vehiclegroupbuyingService.selectTimeStatValue(params, ew);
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
        java.nio.file.Path path = java.nio.file.Paths.get("group_vehiclegroupbuying_" + columnName + "_timeType.json");
        if(java.nio.file.Files.exists(path)){
            String content = new String(java.nio.file.Files.readAllBytes(path), java.nio.charset.StandardCharsets.UTF_8);
            return R.ok().put("data", (new org.json.JSONArray(content)).toList());
        }
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        //构建查询统计条件
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("drivers")) {
            ew.eq("driveraccountnumber", (String)request.getSession().getAttribute("username"));
        }
        List<Map<String, Object>> result = vehiclegroupbuyingService.selectGroup(params, ew);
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
    public R count(@RequestParam Map<String, Object> params,VehiclegroupbuyingEntity vehiclegroupbuying, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("drivers")) {
            vehiclegroupbuying.setDriveraccountnumber((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<VehiclegroupbuyingEntity> ew = new EntityWrapper<VehiclegroupbuyingEntity>();
        int count = vehiclegroupbuyingService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, vehiclegroupbuying), params), params));
        return R.ok().put("data", count);
    }

}
