package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.KaohehupingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaohehupingView;


/**
 * 考核互评
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaohehupingService extends IService<KaohehupingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KaohehupingView> selectListView(Wrapper<KaohehupingEntity> wrapper);
   	
   	KaohehupingView selectView(@Param("ew") Wrapper<KaohehupingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KaohehupingEntity> wrapper);
   	

}

