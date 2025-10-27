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


import com.cl.dao.DanweilingdaoDao;
import com.cl.entity.DanweilingdaoEntity;
import com.cl.service.DanweilingdaoService;
import com.cl.entity.view.DanweilingdaoView;

@Service("danweilingdaoService")
public class DanweilingdaoServiceImpl extends ServiceImpl<DanweilingdaoDao, DanweilingdaoEntity> implements DanweilingdaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DanweilingdaoEntity> page = this.selectPage(
                new Query<DanweilingdaoEntity>(params).getPage(),
                new EntityWrapper<DanweilingdaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DanweilingdaoEntity> wrapper) {
		  Page<DanweilingdaoView> page =new Query<DanweilingdaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DanweilingdaoView> selectListView(Wrapper<DanweilingdaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DanweilingdaoView selectView(Wrapper<DanweilingdaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
