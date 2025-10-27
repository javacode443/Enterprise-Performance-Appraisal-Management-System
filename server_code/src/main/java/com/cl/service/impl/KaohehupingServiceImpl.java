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


import com.cl.dao.KaohehupingDao;
import com.cl.entity.KaohehupingEntity;
import com.cl.service.KaohehupingService;
import com.cl.entity.view.KaohehupingView;

@Service("kaohehupingService")
public class KaohehupingServiceImpl extends ServiceImpl<KaohehupingDao, KaohehupingEntity> implements KaohehupingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KaohehupingEntity> page = this.selectPage(
                new Query<KaohehupingEntity>(params).getPage(),
                new EntityWrapper<KaohehupingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KaohehupingEntity> wrapper) {
		  Page<KaohehupingView> page =new Query<KaohehupingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KaohehupingView> selectListView(Wrapper<KaohehupingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KaohehupingView selectView(Wrapper<KaohehupingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
