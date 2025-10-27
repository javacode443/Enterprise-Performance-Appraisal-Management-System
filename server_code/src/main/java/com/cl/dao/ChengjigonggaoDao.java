package com.cl.dao;

import com.cl.entity.ChengjigonggaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChengjigonggaoView;


/**
 * 成绩公告
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface ChengjigonggaoDao extends BaseMapper<ChengjigonggaoEntity> {
	
	List<ChengjigonggaoView> selectListView(@Param("ew") Wrapper<ChengjigonggaoEntity> wrapper);

	List<ChengjigonggaoView> selectListView(Pagination page,@Param("ew") Wrapper<ChengjigonggaoEntity> wrapper);
	
	ChengjigonggaoView selectView(@Param("ew") Wrapper<ChengjigonggaoEntity> wrapper);
	

}
