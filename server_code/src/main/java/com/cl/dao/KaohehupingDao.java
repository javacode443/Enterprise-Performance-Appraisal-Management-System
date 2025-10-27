package com.cl.dao;

import com.cl.entity.KaohehupingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaohehupingView;


/**
 * 考核互评
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaohehupingDao extends BaseMapper<KaohehupingEntity> {
	
	List<KaohehupingView> selectListView(@Param("ew") Wrapper<KaohehupingEntity> wrapper);

	List<KaohehupingView> selectListView(Pagination page,@Param("ew") Wrapper<KaohehupingEntity> wrapper);
	
	KaohehupingView selectView(@Param("ew") Wrapper<KaohehupingEntity> wrapper);
	

}
