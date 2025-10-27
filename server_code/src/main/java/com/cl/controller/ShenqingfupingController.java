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

import com.cl.entity.ShenqingfupingEntity;
import com.cl.entity.view.ShenqingfupingView;

import com.cl.service.ShenqingfupingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 申请复评
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@RestController
@RequestMapping("/shenqingfuping")
public class ShenqingfupingController {
    @Autowired
    private ShenqingfupingService shenqingfupingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShenqingfupingEntity shenqingfuping,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			shenqingfuping.setYuangongzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("zuzhang")) {
			shenqingfuping.setZuzhangzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("danweilingdao")) {
			shenqingfuping.setLingdaozhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<ShenqingfupingEntity> ew = new EntityWrapper<ShenqingfupingEntity>();

		PageUtils page = shenqingfupingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shenqingfuping), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShenqingfupingEntity shenqingfuping, 
		HttpServletRequest request){
        EntityWrapper<ShenqingfupingEntity> ew = new EntityWrapper<ShenqingfupingEntity>();

		PageUtils page = shenqingfupingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shenqingfuping), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShenqingfupingEntity shenqingfuping){
       	EntityWrapper<ShenqingfupingEntity> ew = new EntityWrapper<ShenqingfupingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shenqingfuping, "shenqingfuping")); 
        return R.ok().put("data", shenqingfupingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShenqingfupingEntity shenqingfuping){
        EntityWrapper< ShenqingfupingEntity> ew = new EntityWrapper< ShenqingfupingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shenqingfuping, "shenqingfuping")); 
		ShenqingfupingView shenqingfupingView =  shenqingfupingService.selectView(ew);
		return R.ok("查询申请复评成功").put("data", shenqingfupingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShenqingfupingEntity shenqingfuping = shenqingfupingService.selectById(id);
        return R.ok().put("data", shenqingfuping);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShenqingfupingEntity shenqingfuping = shenqingfupingService.selectById(id);
        return R.ok().put("data", shenqingfuping);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShenqingfupingEntity shenqingfuping, HttpServletRequest request){
    	shenqingfuping.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shenqingfuping);
        shenqingfupingService.insert(shenqingfuping);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShenqingfupingEntity shenqingfuping, HttpServletRequest request){
    	shenqingfuping.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shenqingfuping);
        shenqingfupingService.insert(shenqingfuping);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShenqingfupingEntity shenqingfuping, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shenqingfuping);
        shenqingfupingService.updateById(shenqingfuping);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ShenqingfupingEntity> list = new ArrayList<ShenqingfupingEntity>();
        for(Long id : ids) {
            ShenqingfupingEntity shenqingfuping = shenqingfupingService.selectById(id);
            shenqingfuping.setSfsh(sfsh);
            shenqingfuping.setShhf(shhf);
            list.add(shenqingfuping);
        }
        shenqingfupingService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shenqingfupingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
