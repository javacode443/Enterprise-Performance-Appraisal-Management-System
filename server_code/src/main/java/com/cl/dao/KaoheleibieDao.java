package com.cl.dao;

import com.cl.entity.KaoheleibieEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaoheleibieView;


/**
 * 考核类别
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaoheleibieDao extends BaseMapper<KaoheleibieEntity> {
	
	List<KaoheleibieView> selectListView(@Param("ew") Wrapper<KaoheleibieEntity> wrapper);

	List<KaoheleibieView> selectListView(Pagination page,@Param("ew") Wrapper<KaoheleibieEntity> wrapper);
	
	KaoheleibieView selectView(@Param("ew") Wrapper<KaoheleibieEntity> wrapper);
	

}
