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

import com.cl.entity.KaohexiangmuEntity;
import com.cl.entity.view.KaohexiangmuView;

import com.cl.service.KaohexiangmuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 考核项目
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@RestController
@RequestMapping("/kaohexiangmu")
public class KaohexiangmuController {
    @Autowired
    private KaohexiangmuService kaohexiangmuService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KaohexiangmuEntity kaohexiangmu,
		HttpServletRequest request){
        EntityWrapper<KaohexiangmuEntity> ew = new EntityWrapper<KaohexiangmuEntity>();

		PageUtils page = kaohexiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaohexiangmu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KaohexiangmuEntity kaohexiangmu, 
		HttpServletRequest request){
        EntityWrapper<KaohexiangmuEntity> ew = new EntityWrapper<KaohexiangmuEntity>();

		PageUtils page = kaohexiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaohexiangmu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KaohexiangmuEntity kaohexiangmu){
       	EntityWrapper<KaohexiangmuEntity> ew = new EntityWrapper<KaohexiangmuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kaohexiangmu, "kaohexiangmu")); 
        return R.ok().put("data", kaohexiangmuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KaohexiangmuEntity kaohexiangmu){
        EntityWrapper< KaohexiangmuEntity> ew = new EntityWrapper< KaohexiangmuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kaohexiangmu, "kaohexiangmu")); 
		KaohexiangmuView kaohexiangmuView =  kaohexiangmuService.selectView(ew);
		return R.ok("查询考核项目成功").put("data", kaohexiangmuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KaohexiangmuEntity kaohexiangmu = kaohexiangmuService.selectById(id);
        return R.ok().put("data", kaohexiangmu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KaohexiangmuEntity kaohexiangmu = kaohexiangmuService.selectById(id);
        return R.ok().put("data", kaohexiangmu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KaohexiangmuEntity kaohexiangmu, HttpServletRequest request){
    	kaohexiangmu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(kaohexiangmu);
        kaohexiangmuService.insert(kaohexiangmu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KaohexiangmuEntity kaohexiangmu, HttpServletRequest request){
    	kaohexiangmu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(kaohexiangmu);
        kaohexiangmuService.insert(kaohexiangmu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KaohexiangmuEntity kaohexiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kaohexiangmu);
        kaohexiangmuService.updateById(kaohexiangmu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kaohexiangmuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
