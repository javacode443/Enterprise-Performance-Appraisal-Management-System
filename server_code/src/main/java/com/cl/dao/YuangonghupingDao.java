package com.cl.dao;

import com.cl.entity.YuangonghupingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YuangonghupingView;


/**
 * 员工互评
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface YuangonghupingDao extends BaseMapper<YuangonghupingEntity> {
	
	List<YuangonghupingView> selectListView(@Param("ew") Wrapper<YuangonghupingEntity> wrapper);

	List<YuangonghupingView> selectListView(Pagination page,@Param("ew") Wrapper<YuangonghupingEntity> wrapper);
	
	YuangonghupingView selectView(@Param("ew") Wrapper<YuangonghupingEntity> wrapper);
	

}
