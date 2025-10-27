package com.cl.entity.view;

import com.cl.entity.KaoheleibieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
 

/**
 * 考核类别
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@TableName("kaoheleibie")
public class KaoheleibieView  extends KaoheleibieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public KaoheleibieView(){
	}
 
 	public KaoheleibieView(KaoheleibieEntity kaoheleibieEntity){
 	try {
			BeanUtils.copyProperties(this, kaoheleibieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}

}
