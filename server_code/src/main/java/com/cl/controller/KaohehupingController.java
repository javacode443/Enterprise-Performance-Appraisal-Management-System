package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.cl.utils.ValidatorUtils;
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
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.KaohehupingEntity;
import com.cl.entity.view.KaohehupingView;

import com.cl.service.KaohehupingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 考核互评
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@RestController
@RequestMapping("/kaohehuping")
public class KaohehupingController {
    @Autowired
    private KaohehupingService kaohehupingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KaohehupingEntity kaohehuping,
		HttpServletRequest request){
        EntityWrapper<KaohehupingEntity> ew = new EntityWrapper<KaohehupingEntity>();

        String tableName = request.getSession().getAttribute("tableName").toString();
        ew.andNew();
        if(tableName.equals("yuangong")) {
            ew.eq("yuangongzhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("zuzhang")) {
            ew.or();
            ew.eq("zuzhangzhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("yuangong")) {
            ew.or();
            ew.eq("hupingyuangong", (String)request.getSession().getAttribute("username"));
        }
		PageUtils page = kaohehupingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaohehuping), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KaohehupingEntity kaohehuping, 
		HttpServletRequest request){
        EntityWrapper<KaohehupingEntity> ew = new EntityWrapper<KaohehupingEntity>();

		PageUtils page = kaohehupingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaohehuping), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KaohehupingEntity kaohehuping){
       	EntityWrapper<KaohehupingEntity> ew = new EntityWrapper<KaohehupingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kaohehuping, "kaohehuping")); 
        return R.ok().put("data", kaohehupingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KaohehupingEntity kaohehuping){
        EntityWrapper< KaohehupingEntity> ew = new EntityWrapper< KaohehupingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kaohehuping, "kaohehuping")); 
		KaohehupingView kaohehupingView =  kaohehupingService.selectView(ew);
		return R.ok("查询考核互评成功").put("data", kaohehupingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KaohehupingEntity kaohehuping = kaohehupingService.selectById(id);
        return R.ok().put("data", kaohehuping);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KaohehupingEntity kaohehuping = kaohehupingService.selectById(id);
        return R.ok().put("data", kaohehuping);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KaohehupingEntity kaohehuping, HttpServletRequest request){
    	kaohehuping.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(kaohehuping);
        kaohehupingService.insert(kaohehuping);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KaohehupingEntity kaohehuping, HttpServletRequest request){
    	kaohehuping.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(kaohehuping);
        kaohehupingService.insert(kaohehuping);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KaohehupingEntity kaohehuping, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kaohehuping);
        kaohehupingService.updateById(kaohehuping);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kaohehupingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
