package com.cl.dao;

import com.cl.entity.ZuzhangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZuzhangView;


/**
 * 组长
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:32
 */
public interface ZuzhangDao extends BaseMapper<ZuzhangEntity> {
	
	List<ZuzhangView> selectListView(@Param("ew") Wrapper<ZuzhangEntity> wrapper);

	List<ZuzhangView> selectListView(Pagination page,@Param("ew") Wrapper<ZuzhangEntity> wrapper);
	
	ZuzhangView selectView(@Param("ew") Wrapper<ZuzhangEntity> wrapper);
	

}
