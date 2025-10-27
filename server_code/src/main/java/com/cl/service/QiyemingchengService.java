package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.QiyemingchengEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QiyemingchengView;


/**
 * 企业名称
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface QiyemingchengService extends IService<QiyemingchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QiyemingchengView> selectListView(Wrapper<QiyemingchengEntity> wrapper);
   	
   	QiyemingchengView selectView(@Param("ew") Wrapper<QiyemingchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiyemingchengEntity> wrapper);
   	

}

