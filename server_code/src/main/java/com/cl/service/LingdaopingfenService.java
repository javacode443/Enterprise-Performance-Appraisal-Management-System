package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.LingdaopingfenEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.LingdaopingfenView;


/**
 * 领导评分
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface LingdaopingfenService extends IService<LingdaopingfenEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LingdaopingfenView> selectListView(Wrapper<LingdaopingfenEntity> wrapper);
   	
   	LingdaopingfenView selectView(@Param("ew") Wrapper<LingdaopingfenEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LingdaopingfenEntity> wrapper);
   	

}

