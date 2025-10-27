package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZuzhangEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZuzhangView;


/**
 * 组长
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:32
 */
public interface ZuzhangService extends IService<ZuzhangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZuzhangView> selectListView(Wrapper<ZuzhangEntity> wrapper);
   	
   	ZuzhangView selectView(@Param("ew") Wrapper<ZuzhangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZuzhangEntity> wrapper);
   	

}

