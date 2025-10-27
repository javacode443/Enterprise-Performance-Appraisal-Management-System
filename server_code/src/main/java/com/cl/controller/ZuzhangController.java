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

import com.cl.entity.ZuzhangEntity;
import com.cl.entity.view.ZuzhangView;

import com.cl.service.ZuzhangService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MD5Util;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 组长
 * 后端接口
 * @author 
 * @email 
 * @date 2023-12-30 01:50:32
 */
@RestController
@RequestMapping("/zuzhang")
public class ZuzhangController {
    @Autowired
    private ZuzhangService zuzhangService;



    
	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		ZuzhangEntity u = zuzhangService.selectOne(new EntityWrapper<ZuzhangEntity>().eq("zuzhangzhanghao", username));
		if(u==null || !u.getZuzhangmima().equals(MD5Util.md5(password))) {
			return R.error("账号或密码不正确");
		}
		String token = tokenService.generateToken(u.getId(), username,"zuzhang",  "组长" );
		return R.ok().put("token", token);
	}

	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody ZuzhangEntity zuzhang){
    	//ValidatorUtils.validateEntity(zuzhang);
    	ZuzhangEntity u = zuzhangService.selectOne(new EntityWrapper<ZuzhangEntity>().eq("zuzhangzhanghao", zuzhang.getZuzhangzhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		zuzhang.setId(uId);
                zuzhang.setZuzhangmima(MD5Util.md5(zuzhang.getZuzhangmima()));
        zuzhangService.insert(zuzhang);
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
        ZuzhangEntity u = zuzhangService.selectById(id);
        return R.ok().put("data", u);
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	ZuzhangEntity u = zuzhangService.selectOne(new EntityWrapper<ZuzhangEntity>().eq("zuzhangzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setZuzhangmima(MD5Util.md5("123456"));
        zuzhangService.updateById(u);
        return R.ok("密码已重置为：123456");
    }


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZuzhangEntity zuzhang,
		HttpServletRequest request){
        EntityWrapper<ZuzhangEntity> ew = new EntityWrapper<ZuzhangEntity>();

		PageUtils page = zuzhangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuzhang), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZuzhangEntity zuzhang, 
		HttpServletRequest request){
        EntityWrapper<ZuzhangEntity> ew = new EntityWrapper<ZuzhangEntity>();

		PageUtils page = zuzhangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuzhang), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZuzhangEntity zuzhang){
       	EntityWrapper<ZuzhangEntity> ew = new EntityWrapper<ZuzhangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zuzhang, "zuzhang")); 
        return R.ok().put("data", zuzhangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZuzhangEntity zuzhang){
        EntityWrapper< ZuzhangEntity> ew = new EntityWrapper< ZuzhangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zuzhang, "zuzhang")); 
		ZuzhangView zuzhangView =  zuzhangService.selectView(ew);
		return R.ok("查询组长成功").put("data", zuzhangView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZuzhangEntity zuzhang = zuzhangService.selectById(id);
        return R.ok().put("data", zuzhang);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZuzhangEntity zuzhang = zuzhangService.selectById(id);
        return R.ok().put("data", zuzhang);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZuzhangEntity zuzhang, HttpServletRequest request){
    	zuzhang.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(zuzhang);
    	ZuzhangEntity u = zuzhangService.selectOne(new EntityWrapper<ZuzhangEntity>().eq("zuzhangzhanghao", zuzhang.getZuzhangzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		zuzhang.setId(new Date().getTime());
                zuzhang.setZuzhangmima(MD5Util.md5(zuzhang.getZuzhangmima())); 
        zuzhangService.insert(zuzhang);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZuzhangEntity zuzhang, HttpServletRequest request){
    	zuzhang.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(zuzhang);
    	ZuzhangEntity u = zuzhangService.selectOne(new EntityWrapper<ZuzhangEntity>().eq("zuzhangzhanghao", zuzhang.getZuzhangzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		zuzhang.setId(new Date().getTime());
                zuzhang.setZuzhangmima(MD5Util.md5(zuzhang.getZuzhangmima()));
        zuzhangService.insert(zuzhang);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZuzhangEntity zuzhang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zuzhang);
	ZuzhangEntity zuzhangEntity = zuzhangService.selectById(zuzhang.getId());
        if(StringUtils.isNotBlank(zuzhang.getZuzhangmima()) && !zuzhang.getZuzhangmima().equals(zuzhangEntity.getZuzhangmima())) {
                zuzhang.setZuzhangmima(MD5Util.md5(zuzhang.getZuzhangmima()));
        }
        zuzhangService.updateById(zuzhang);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zuzhangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
