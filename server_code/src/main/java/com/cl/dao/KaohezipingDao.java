package com.cl.dao;

import com.cl.entity.KaohezipingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaohezipingView;


/**
 * 考核自评
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaohezipingDao extends BaseMapper<KaohezipingEntity> {
	
	List<KaohezipingView> selectListView(@Param("ew") Wrapper<KaohezipingEntity> wrapper);

	List<KaohezipingView> selectListView(Pagination page,@Param("ew") Wrapper<KaohezipingEntity> wrapper);
	
	KaohezipingView selectView(@Param("ew") Wrapper<KaohezipingEntity> wrapper);
	

}
