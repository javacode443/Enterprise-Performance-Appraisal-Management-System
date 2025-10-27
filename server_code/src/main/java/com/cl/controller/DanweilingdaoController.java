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

import com.cl.entity.DanweilingdaoEntity;
import com.cl.entity.view.DanweilingdaoView;

import com.cl.service.DanweilingdaoService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 单位领导
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@RestController
@RequestMapping("/danweilingdao")
public class DanweilingdaoController {
    @Autowired
    private DanweilingdaoService danweilingdaoService;



    
	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		DanweilingdaoEntity u = danweilingdaoService.selectOne(new EntityWrapper<DanweilingdaoEntity>().eq("lingdaozhanghao", username));
		if(u==null || !u.getLingdaomima().equals(MD5Util.md5(password))) {
			return R.error("账号或密码不正确");
		}
		String token = tokenService.generateToken(u.getId(), username,"danweilingdao",  "单位领导" );
		return R.ok().put("token", token);
	}

	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody DanweilingdaoEntity danweilingdao){
    	//ValidatorUtils.validateEntity(danweilingdao);
    	DanweilingdaoEntity u = danweilingdaoService.selectOne(new EntityWrapper<DanweilingdaoEntity>().eq("lingdaozhanghao", danweilingdao.getLingdaozhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		danweilingdao.setId(uId);
                danweilingdao.setLingdaomima(MD5Util.md5(danweilingdao.getLingdaomima()));
        danweilingdaoService.insert(danweilingdao);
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
        DanweilingdaoEntity u = danweilingdaoService.selectById(id);
        return R.ok().put("data", u);
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	DanweilingdaoEntity u = danweilingdaoService.selectOne(new EntityWrapper<DanweilingdaoEntity>().eq("lingdaozhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setLingdaomima(MD5Util.md5("123456"));
        danweilingdaoService.updateById(u);
        return R.ok("密码已重置为：123456");
    }


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DanweilingdaoEntity danweilingdao,
		HttpServletRequest request){
        EntityWrapper<DanweilingdaoEntity> ew = new EntityWrapper<DanweilingdaoEntity>();

		PageUtils page = danweilingdaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, danweilingdao), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DanweilingdaoEntity danweilingdao, 
		HttpServletRequest request){
        EntityWrapper<DanweilingdaoEntity> ew = new EntityWrapper<DanweilingdaoEntity>();

		PageUtils page = danweilingdaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, danweilingdao), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DanweilingdaoEntity danweilingdao){
       	EntityWrapper<DanweilingdaoEntity> ew = new EntityWrapper<DanweilingdaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( danweilingdao, "danweilingdao")); 
        return R.ok().put("data", danweilingdaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DanweilingdaoEntity danweilingdao){
        EntityWrapper< DanweilingdaoEntity> ew = new EntityWrapper< DanweilingdaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( danweilingdao, "danweilingdao")); 
		DanweilingdaoView danweilingdaoView =  danweilingdaoService.selectView(ew);
		return R.ok("查询单位领导成功").put("data", danweilingdaoView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DanweilingdaoEntity danweilingdao = danweilingdaoService.selectById(id);
        return R.ok().put("data", danweilingdao);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DanweilingdaoEntity danweilingdao = danweilingdaoService.selectById(id);
        return R.ok().put("data", danweilingdao);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DanweilingdaoEntity danweilingdao, HttpServletRequest request){
    	danweilingdao.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(danweilingdao);
    	DanweilingdaoEntity u = danweilingdaoService.selectOne(new EntityWrapper<DanweilingdaoEntity>().eq("lingdaozhanghao", danweilingdao.getLingdaozhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		danweilingdao.setId(new Date().getTime());
                danweilingdao.setLingdaomima(MD5Util.md5(danweilingdao.getLingdaomima())); 
        danweilingdaoService.insert(danweilingdao);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DanweilingdaoEntity danweilingdao, HttpServletRequest request){
    	danweilingdao.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(danweilingdao);
    	DanweilingdaoEntity u = danweilingdaoService.selectOne(new EntityWrapper<DanweilingdaoEntity>().eq("lingdaozhanghao", danweilingdao.getLingdaozhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		danweilingdao.setId(new Date().getTime());
                danweilingdao.setLingdaomima(MD5Util.md5(danweilingdao.getLingdaomima()));
        danweilingdaoService.insert(danweilingdao);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DanweilingdaoEntity danweilingdao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(danweilingdao);
	DanweilingdaoEntity danweilingdaoEntity = danweilingdaoService.selectById(danweilingdao.getId());
        if(StringUtils.isNotBlank(danweilingdao.getLingdaomima()) && !danweilingdao.getLingdaomima().equals(danweilingdaoEntity.getLingdaomima())) {
                danweilingdao.setLingdaomima(MD5Util.md5(danweilingdao.getLingdaomima()));
        }
        danweilingdaoService.updateById(danweilingdao);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        danweilingdaoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
