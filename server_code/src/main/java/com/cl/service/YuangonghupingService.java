package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YuangonghupingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YuangonghupingView;


/**
 * 员工互评
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface YuangonghupingService extends IService<YuangonghupingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YuangonghupingView> selectListView(Wrapper<YuangonghupingEntity> wrapper);
   	
   	YuangonghupingView selectView(@Param("ew") Wrapper<YuangonghupingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YuangonghupingEntity> wrapper);
   	

}

