package com.cl.entity.view;

import com.cl.entity.ChengjigonggaoEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
 

/**
 * 成绩公告
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@TableName("chengjigonggao")
public class ChengjigonggaoView  extends ChengjigonggaoEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ChengjigonggaoView(){
	}
 
 	public ChengjigonggaoView(ChengjigonggaoEntity chengjigonggaoEntity){
 	try {
			BeanUtils.copyProperties(this, chengjigonggaoEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}

}
