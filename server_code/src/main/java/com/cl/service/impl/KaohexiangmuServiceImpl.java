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


import com.cl.dao.KaohexiangmuDao;
import com.cl.entity.KaohexiangmuEntity;
import com.cl.service.KaohexiangmuService;
import com.cl.entity.view.KaohexiangmuView;

@Service("kaohexiangmuService")
public class KaohexiangmuServiceImpl extends ServiceImpl<KaohexiangmuDao, KaohexiangmuEntity> implements KaohexiangmuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KaohexiangmuEntity> page = this.selectPage(
                new Query<KaohexiangmuEntity>(params).getPage(),
                new EntityWrapper<KaohexiangmuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KaohexiangmuEntity> wrapper) {
		  Page<KaohexiangmuView> page =new Query<KaohexiangmuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KaohexiangmuView> selectListView(Wrapper<KaohexiangmuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KaohexiangmuView selectView(Wrapper<KaohexiangmuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
