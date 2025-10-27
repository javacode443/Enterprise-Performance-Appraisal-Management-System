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


import com.cl.dao.YuangonghupingDao;
import com.cl.entity.YuangonghupingEntity;
import com.cl.service.YuangonghupingService;
import com.cl.entity.view.YuangonghupingView;

@Service("yuangonghupingService")
public class YuangonghupingServiceImpl extends ServiceImpl<YuangonghupingDao, YuangonghupingEntity> implements YuangonghupingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YuangonghupingEntity> page = this.selectPage(
                new Query<YuangonghupingEntity>(params).getPage(),
                new EntityWrapper<YuangonghupingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YuangonghupingEntity> wrapper) {
		  Page<YuangonghupingView> page =new Query<YuangonghupingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YuangonghupingView> selectListView(Wrapper<YuangonghupingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YuangonghupingView selectView(Wrapper<YuangonghupingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
