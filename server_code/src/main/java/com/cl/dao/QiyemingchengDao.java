package com.cl.dao;

import com.cl.entity.QiyemingchengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QiyemingchengView;


/**
 * 企业名称
 * 
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface QiyemingchengDao extends BaseMapper<QiyemingchengEntity> {
	
	List<QiyemingchengView> selectListView(@Param("ew") Wrapper<QiyemingchengEntity> wrapper);

	List<QiyemingchengView> selectListView(Pagination page,@Param("ew") Wrapper<QiyemingchengEntity> wrapper);
	
	QiyemingchengView selectView(@Param("ew") Wrapper<QiyemingchengEntity> wrapper);
	

}
