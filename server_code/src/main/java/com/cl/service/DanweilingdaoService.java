package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DanweilingdaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DanweilingdaoView;


/**
 * 单位领导
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface DanweilingdaoService extends IService<DanweilingdaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DanweilingdaoView> selectListView(Wrapper<DanweilingdaoEntity> wrapper);
   	
   	DanweilingdaoView selectView(@Param("ew") Wrapper<DanweilingdaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DanweilingdaoEntity> wrapper);
   	

}

