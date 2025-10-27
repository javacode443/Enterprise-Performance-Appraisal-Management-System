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

import com.cl.entity.KaoheleibieEntity;
import com.cl.entity.view.KaoheleibieView;

import com.cl.service.KaoheleibieService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 考核类别
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@RestController
@RequestMapping("/kaoheleibie")
public class KaoheleibieController {
    @Autowired
    private KaoheleibieService kaoheleibieService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KaoheleibieEntity kaoheleibie,
		HttpServletRequest request){
        EntityWrapper<KaoheleibieEntity> ew = new EntityWrapper<KaoheleibieEntity>();

		PageUtils page = kaoheleibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaoheleibie), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KaoheleibieEntity kaoheleibie, 
		HttpServletRequest request){
        EntityWrapper<KaoheleibieEntity> ew = new EntityWrapper<KaoheleibieEntity>();

		PageUtils page = kaoheleibieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kaoheleibie), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KaoheleibieEntity kaoheleibie){
       	EntityWrapper<KaoheleibieEntity> ew = new EntityWrapper<KaoheleibieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kaoheleibie, "kaoheleibie")); 
        return R.ok().put("data", kaoheleibieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KaoheleibieEntity kaoheleibie){
        EntityWrapper< KaoheleibieEntity> ew = new EntityWrapper< KaoheleibieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kaoheleibie, "kaoheleibie")); 
		KaoheleibieView kaoheleibieView =  kaoheleibieService.selectView(ew);
		return R.ok("查询考核类别成功").put("data", kaoheleibieView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KaoheleibieEntity kaoheleibie = kaoheleibieService.selectById(id);
        return R.ok().put("data", kaoheleibie);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KaoheleibieEntity kaoheleibie = kaoheleibieService.selectById(id);
        return R.ok().put("data", kaoheleibie);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KaoheleibieEntity kaoheleibie, HttpServletRequest request){
    	kaoheleibie.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(kaoheleibie);
        kaoheleibieService.insert(kaoheleibie);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KaoheleibieEntity kaoheleibie, HttpServletRequest request){
    	kaoheleibie.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(kaoheleibie);
        kaoheleibieService.insert(kaoheleibie);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KaoheleibieEntity kaoheleibie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kaoheleibie);
        kaoheleibieService.updateById(kaoheleibie);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kaoheleibieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
