package com.cl.dao;

import com.cl.entity.ShenqingfupingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShenqingfupingView;


/**
 * 申请复评
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface ShenqingfupingDao extends BaseMapper<ShenqingfupingEntity> {
	
	List<ShenqingfupingView> selectListView(@Param("ew") Wrapper<ShenqingfupingEntity> wrapper);

	List<ShenqingfupingView> selectListView(Pagination page,@Param("ew") Wrapper<ShenqingfupingEntity> wrapper);
	
	ShenqingfupingView selectView(@Param("ew") Wrapper<ShenqingfupingEntity> wrapper);
	

}
