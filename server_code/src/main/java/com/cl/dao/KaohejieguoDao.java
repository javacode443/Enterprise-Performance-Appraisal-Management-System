package com.cl.dao;

import com.cl.entity.KaohejieguoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaohejieguoView;


/**
 * 考核结果
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaohejieguoDao extends BaseMapper<KaohejieguoEntity> {
	
	List<KaohejieguoView> selectListView(@Param("ew") Wrapper<KaohejieguoEntity> wrapper);

	List<KaohejieguoView> selectListView(Pagination page,@Param("ew") Wrapper<KaohejieguoEntity> wrapper);
	
	KaohejieguoView selectView(@Param("ew") Wrapper<KaohejieguoEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KaohejieguoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KaohejieguoEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KaohejieguoEntity> wrapper);



}
