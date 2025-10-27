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


import com.cl.dao.KaoheleibieDao;
import com.cl.entity.KaoheleibieEntity;
import com.cl.service.KaoheleibieService;
import com.cl.entity.view.KaoheleibieView;

@Service("kaoheleibieService")
public class KaoheleibieServiceImpl extends ServiceImpl<KaoheleibieDao, KaoheleibieEntity> implements KaoheleibieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KaoheleibieEntity> page = this.selectPage(
                new Query<KaoheleibieEntity>(params).getPage(),
                new EntityWrapper<KaoheleibieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KaoheleibieEntity> wrapper) {
		  Page<KaoheleibieView> page =new Query<KaoheleibieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KaoheleibieView> selectListView(Wrapper<KaoheleibieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KaoheleibieView selectView(Wrapper<KaoheleibieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
