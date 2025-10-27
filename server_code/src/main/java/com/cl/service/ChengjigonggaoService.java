package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChengjigonggaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChengjigonggaoView;


/**
 * 成绩公告
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface ChengjigonggaoService extends IService<ChengjigonggaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChengjigonggaoView> selectListView(Wrapper<ChengjigonggaoEntity> wrapper);
   	
   	ChengjigonggaoView selectView(@Param("ew") Wrapper<ChengjigonggaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChengjigonggaoEntity> wrapper);
   	

}

