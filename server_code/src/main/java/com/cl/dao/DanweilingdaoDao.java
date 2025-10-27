package com.cl.dao;

import com.cl.entity.DanweilingdaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DanweilingdaoView;


/**
 * 单位领导
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface DanweilingdaoDao extends BaseMapper<DanweilingdaoEntity> {
	
	List<DanweilingdaoView> selectListView(@Param("ew") Wrapper<DanweilingdaoEntity> wrapper);

	List<DanweilingdaoView> selectListView(Pagination page,@Param("ew") Wrapper<DanweilingdaoEntity> wrapper);
	
	DanweilingdaoView selectView(@Param("ew") Wrapper<DanweilingdaoEntity> wrapper);
	

}
