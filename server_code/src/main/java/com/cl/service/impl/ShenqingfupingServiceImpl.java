package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.ShenqingfupingDao;
import com.cl.entity.ShenqingfupingEntity;
import com.cl.service.ShenqingfupingService;
import com.cl.entity.view.ShenqingfupingView;

@Service("shenqingfupingService")
public class ShenqingfupingServiceImpl extends ServiceImpl<ShenqingfupingDao, ShenqingfupingEntity> implements ShenqingfupingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShenqingfupingEntity> page = this.selectPage(
                new Query<ShenqingfupingEntity>(params).getPage(),
                new EntityWrapper<ShenqingfupingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShenqingfupingEntity> wrapper) {
		  Page<ShenqingfupingView> page =new Query<ShenqingfupingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ShenqingfupingView> selectListView(Wrapper<ShenqingfupingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShenqingfupingView selectView(Wrapper<ShenqingfupingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
