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


import com.cl.dao.XiaozupingfenDao;
import com.cl.entity.XiaozupingfenEntity;
import com.cl.service.XiaozupingfenService;
import com.cl.entity.view.XiaozupingfenView;

@Service("xiaozupingfenService")
public class XiaozupingfenServiceImpl extends ServiceImpl<XiaozupingfenDao, XiaozupingfenEntity> implements XiaozupingfenService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XiaozupingfenEntity> page = this.selectPage(
                new Query<XiaozupingfenEntity>(params).getPage(),
                new EntityWrapper<XiaozupingfenEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XiaozupingfenEntity> wrapper) {
		  Page<XiaozupingfenView> page =new Query<XiaozupingfenView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<XiaozupingfenView> selectListView(Wrapper<XiaozupingfenEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XiaozupingfenView selectView(Wrapper<XiaozupingfenEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
