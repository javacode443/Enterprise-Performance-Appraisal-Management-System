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

import com.cl.entity.LingdaopingfenEntity;
import com.cl.entity.view.LingdaopingfenView;

import com.cl.service.LingdaopingfenService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 领导评分
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@RestController
@RequestMapping("/lingdaopingfen")
public class LingdaopingfenController {
    @Autowired
    private LingdaopingfenService lingdaopingfenService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LingdaopingfenEntity lingdaopingfen,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yuangong")) {
			lingdaopingfen.setYuangongzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("zuzhang")) {
			lingdaopingfen.setZuzhangzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("danweilingdao")) {
			lingdaopingfen.setLingdaozhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<LingdaopingfenEntity> ew = new EntityWrapper<LingdaopingfenEntity>();

		PageUtils page = lingdaopingfenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingdaopingfen), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LingdaopingfenEntity lingdaopingfen, 
		HttpServletRequest request){
        EntityWrapper<LingdaopingfenEntity> ew = new EntityWrapper<LingdaopingfenEntity>();

		PageUtils page = lingdaopingfenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingdaopingfen), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LingdaopingfenEntity lingdaopingfen){
       	EntityWrapper<LingdaopingfenEntity> ew = new EntityWrapper<LingdaopingfenEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lingdaopingfen, "lingdaopingfen")); 
        return R.ok().put("data", lingdaopingfenService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LingdaopingfenEntity lingdaopingfen){
        EntityWrapper< LingdaopingfenEntity> ew = new EntityWrapper< LingdaopingfenEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lingdaopingfen, "lingdaopingfen")); 
		LingdaopingfenView lingdaopingfenView =  lingdaopingfenService.selectView(ew);
		return R.ok("查询领导评分成功").put("data", lingdaopingfenView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LingdaopingfenEntity lingdaopingfen = lingdaopingfenService.selectById(id);
        return R.ok().put("data", lingdaopingfen);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LingdaopingfenEntity lingdaopingfen = lingdaopingfenService.selectById(id);
        return R.ok().put("data", lingdaopingfen);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LingdaopingfenEntity lingdaopingfen, HttpServletRequest request){
    	lingdaopingfen.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(lingdaopingfen);
        lingdaopingfenService.insert(lingdaopingfen);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LingdaopingfenEntity lingdaopingfen, HttpServletRequest request){
    	lingdaopingfen.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(lingdaopingfen);
        lingdaopingfenService.insert(lingdaopingfen);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LingdaopingfenEntity lingdaopingfen, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lingdaopingfen);
        lingdaopingfenService.updateById(lingdaopingfen);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<LingdaopingfenEntity> list = new ArrayList<LingdaopingfenEntity>();
        for(Long id : ids) {
            LingdaopingfenEntity lingdaopingfen = lingdaopingfenService.selectById(id);
            lingdaopingfen.setSfsh(sfsh);
            lingdaopingfen.setShhf(shhf);
            list.add(lingdaopingfen);
        }
        lingdaopingfenService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lingdaopingfenService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
