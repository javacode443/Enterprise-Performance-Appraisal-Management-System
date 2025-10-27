package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.KaohexiangmuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaohexiangmuView;


/**
 * 考核项目
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaohexiangmuService extends IService<KaohexiangmuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KaohexiangmuView> selectListView(Wrapper<KaohexiangmuEntity> wrapper);
   	
   	KaohexiangmuView selectView(@Param("ew") Wrapper<KaohexiangmuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KaohexiangmuEntity> wrapper);
   	

}

