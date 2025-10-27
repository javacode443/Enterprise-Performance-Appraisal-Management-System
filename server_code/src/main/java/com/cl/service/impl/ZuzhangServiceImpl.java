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


import com.cl.dao.ZuzhangDao;
import com.cl.entity.ZuzhangEntity;
import com.cl.service.ZuzhangService;
import com.cl.entity.view.ZuzhangView;

@Service("zuzhangService")
public class ZuzhangServiceImpl extends ServiceImpl<ZuzhangDao, ZuzhangEntity> implements ZuzhangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZuzhangEntity> page = this.selectPage(
                new Query<ZuzhangEntity>(params).getPage(),
                new EntityWrapper<ZuzhangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZuzhangEntity> wrapper) {
		  Page<ZuzhangView> page =new Query<ZuzhangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZuzhangView> selectListView(Wrapper<ZuzhangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZuzhangView selectView(Wrapper<ZuzhangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
