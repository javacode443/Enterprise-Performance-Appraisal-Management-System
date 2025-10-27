package com.cl.dao;

import com.cl.entity.XiaozupingfenEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XiaozupingfenView;


/**
 * 小组评分
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface XiaozupingfenDao extends BaseMapper<XiaozupingfenEntity> {
	
	List<XiaozupingfenView> selectListView(@Param("ew") Wrapper<XiaozupingfenEntity> wrapper);

	List<XiaozupingfenView> selectListView(Pagination page,@Param("ew") Wrapper<XiaozupingfenEntity> wrapper);
	
	XiaozupingfenView selectView(@Param("ew") Wrapper<XiaozupingfenEntity> wrapper);
	

}
