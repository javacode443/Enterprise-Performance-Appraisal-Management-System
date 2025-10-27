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

import com.cl.entity.XiaozupingfenEntity;
import com.cl.entity.view.XiaozupingfenView;

import com.cl.service.XiaozupingfenService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 小组评分
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@RestController
@RequestMapping("/xiaozupingfen")
public class XiaozupingfenController {
    @Autowired
    private XiaozupingfenService xiaozupingfenService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XiaozupingfenEntity xiaozupingfen,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			xiaozupingfen.setYuangongzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("zuzhang")) {
			xiaozupingfen.setZuzhangzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("danweilingdao")) {
			xiaozupingfen.setLingdaozhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<XiaozupingfenEntity> ew = new EntityWrapper<XiaozupingfenEntity>();

		PageUtils page = xiaozupingfenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiaozupingfen), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XiaozupingfenEntity xiaozupingfen, 
		HttpServletRequest request){
        EntityWrapper<XiaozupingfenEntity> ew = new EntityWrapper<XiaozupingfenEntity>();

		PageUtils page = xiaozupingfenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xiaozupingfen), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XiaozupingfenEntity xiaozupingfen){
       	EntityWrapper<XiaozupingfenEntity> ew = new EntityWrapper<XiaozupingfenEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xiaozupingfen, "xiaozupingfen")); 
        return R.ok().put("data", xiaozupingfenService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XiaozupingfenEntity xiaozupingfen){
        EntityWrapper< XiaozupingfenEntity> ew = new EntityWrapper< XiaozupingfenEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xiaozupingfen, "xiaozupingfen")); 
		XiaozupingfenView xiaozupingfenView =  xiaozupingfenService.selectView(ew);
		return R.ok("查询小组评分成功").put("data", xiaozupingfenView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XiaozupingfenEntity xiaozupingfen = xiaozupingfenService.selectById(id);
        return R.ok().put("data", xiaozupingfen);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XiaozupingfenEntity xiaozupingfen = xiaozupingfenService.selectById(id);
        return R.ok().put("data", xiaozupingfen);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody XiaozupingfenEntity xiaozupingfen, HttpServletRequest request){
    	xiaozupingfen.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(xiaozupingfen);
        xiaozupingfenService.insert(xiaozupingfen);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody XiaozupingfenEntity xiaozupingfen, HttpServletRequest request){
    	xiaozupingfen.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(xiaozupingfen);
        xiaozupingfenService.insert(xiaozupingfen);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody XiaozupingfenEntity xiaozupingfen, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xiaozupingfen);
        xiaozupingfenService.updateById(xiaozupingfen);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<XiaozupingfenEntity> list = new ArrayList<XiaozupingfenEntity>();
        for(Long id : ids) {
            XiaozupingfenEntity xiaozupingfen = xiaozupingfenService.selectById(id);
            xiaozupingfen.setSfsh(sfsh);
            xiaozupingfen.setShhf(shhf);
            list.add(xiaozupingfen);
        }
        xiaozupingfenService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        xiaozupingfenService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
