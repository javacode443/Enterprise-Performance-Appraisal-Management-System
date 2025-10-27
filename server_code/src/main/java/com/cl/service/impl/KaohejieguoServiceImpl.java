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


import com.cl.dao.KaohejieguoDao;
import com.cl.entity.KaohejieguoEntity;
import com.cl.service.KaohejieguoService;
import com.cl.entity.view.KaohejieguoView;

@Service("kaohejieguoService")
public class KaohejieguoServiceImpl extends ServiceImpl<KaohejieguoDao, KaohejieguoEntity> implements KaohejieguoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KaohejieguoEntity> page = this.selectPage(
                new Query<KaohejieguoEntity>(params).getPage(),
                new EntityWrapper<KaohejieguoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KaohejieguoEntity> wrapper) {
		  Page<KaohejieguoView> page =new Query<KaohejieguoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KaohejieguoView> selectListView(Wrapper<KaohejieguoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KaohejieguoView selectView(Wrapper<KaohejieguoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<KaohejieguoEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<KaohejieguoEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<KaohejieguoEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
