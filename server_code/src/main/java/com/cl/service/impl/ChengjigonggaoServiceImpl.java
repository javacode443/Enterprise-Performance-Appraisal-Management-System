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


import com.cl.dao.ChengjigonggaoDao;
import com.cl.entity.ChengjigonggaoEntity;
import com.cl.service.ChengjigonggaoService;
import com.cl.entity.view.ChengjigonggaoView;

@Service("chengjigonggaoService")
public class ChengjigonggaoServiceImpl extends ServiceImpl<ChengjigonggaoDao, ChengjigonggaoEntity> implements ChengjigonggaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChengjigonggaoEntity> page = this.selectPage(
                new Query<ChengjigonggaoEntity>(params).getPage(),
                new EntityWrapper<ChengjigonggaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChengjigonggaoEntity> wrapper) {
		  Page<ChengjigonggaoView> page =new Query<ChengjigonggaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChengjigonggaoView> selectListView(Wrapper<ChengjigonggaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChengjigonggaoView selectView(Wrapper<ChengjigonggaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
