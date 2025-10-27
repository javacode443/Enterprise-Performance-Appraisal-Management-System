package com.cl.dao;

import com.cl.entity.LingdaopingfenEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.LingdaopingfenView;


/**
 * 领导评分
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface LingdaopingfenDao extends BaseMapper<LingdaopingfenEntity> {
	
	List<LingdaopingfenView> selectListView(@Param("ew") Wrapper<LingdaopingfenEntity> wrapper);

	List<LingdaopingfenView> selectListView(Pagination page,@Param("ew") Wrapper<LingdaopingfenEntity> wrapper);
	
	LingdaopingfenView selectView(@Param("ew") Wrapper<LingdaopingfenEntity> wrapper);
	

}
