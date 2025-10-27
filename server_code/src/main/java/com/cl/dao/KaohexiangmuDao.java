package com.cl.dao;

import com.cl.entity.KaohexiangmuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaohexiangmuView;


/**
 * 考核项目
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaohexiangmuDao extends BaseMapper<KaohexiangmuEntity> {
	
	List<KaohexiangmuView> selectListView(@Param("ew") Wrapper<KaohexiangmuEntity> wrapper);

	List<KaohexiangmuView> selectListView(Pagination page,@Param("ew") Wrapper<KaohexiangmuEntity> wrapper);
	
	KaohexiangmuView selectView(@Param("ew") Wrapper<KaohexiangmuEntity> wrapper);
	

}
