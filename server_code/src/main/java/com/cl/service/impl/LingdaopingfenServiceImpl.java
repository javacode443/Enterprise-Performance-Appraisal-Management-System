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


import com.cl.dao.LingdaopingfenDao;
import com.cl.entity.LingdaopingfenEntity;
import com.cl.service.LingdaopingfenService;
import com.cl.entity.view.LingdaopingfenView;

@Service("lingdaopingfenService")
public class LingdaopingfenServiceImpl extends ServiceImpl<LingdaopingfenDao, LingdaopingfenEntity> implements LingdaopingfenService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LingdaopingfenEntity> page = this.selectPage(
                new Query<LingdaopingfenEntity>(params).getPage(),
                new EntityWrapper<LingdaopingfenEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LingdaopingfenEntity> wrapper) {
		  Page<LingdaopingfenView> page =new Query<LingdaopingfenView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<LingdaopingfenView> selectListView(Wrapper<LingdaopingfenEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LingdaopingfenView selectView(Wrapper<LingdaopingfenEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
