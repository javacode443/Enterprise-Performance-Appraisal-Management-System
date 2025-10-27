package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.KaohejieguoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaohejieguoView;


/**
 * 考核结果
 *
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
public interface KaohejieguoService extends IService<KaohejieguoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KaohejieguoView> selectListView(Wrapper<KaohejieguoEntity> wrapper);
   	
   	KaohejieguoView selectView(@Param("ew") Wrapper<KaohejieguoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KaohejieguoEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<KaohejieguoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<KaohejieguoEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<KaohejieguoEntity> wrapper);



}

