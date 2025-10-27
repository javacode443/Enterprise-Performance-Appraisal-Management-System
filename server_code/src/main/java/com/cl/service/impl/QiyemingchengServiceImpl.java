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


import com.cl.dao.QiyemingchengDao;
import com.cl.entity.QiyemingchengEntity;
import com.cl.service.QiyemingchengService;
import com.cl.entity.view.QiyemingchengView;

@Service("qiyemingchengService")
public class QiyemingchengServiceImpl extends ServiceImpl<QiyemingchengDao, QiyemingchengEntity> implements QiyemingchengService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QiyemingchengEntity> page = this.selectPage(
                new Query<QiyemingchengEntity>(params).getPage(),
                new EntityWrapper<QiyemingchengEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QiyemingchengEntity> wrapper) {
		  Page<QiyemingchengView> page =new Query<QiyemingchengView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<QiyemingchengView> selectListView(Wrapper<QiyemingchengEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QiyemingchengView selectView(Wrapper<QiyemingchengEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
