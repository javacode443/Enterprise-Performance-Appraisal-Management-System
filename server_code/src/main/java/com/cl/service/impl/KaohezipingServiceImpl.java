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


import com.cl.dao.KaohezipingDao;
import com.cl.entity.KaohezipingEntity;
import com.cl.service.KaohezipingService;
import com.cl.entity.view.KaohezipingView;

@Service("kaohezipingService")
public class KaohezipingServiceImpl extends ServiceImpl<KaohezipingDao, KaohezipingEntity> implements KaohezipingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KaohezipingEntity> page = this.selectPage(
                new Query<KaohezipingEntity>(params).getPage(),
                new EntityWrapper<KaohezipingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KaohezipingEntity> wrapper) {
		  Page<KaohezipingView> page =new Query<KaohezipingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KaohezipingView> selectListView(Wrapper<KaohezipingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KaohezipingView selectView(Wrapper<KaohezipingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
