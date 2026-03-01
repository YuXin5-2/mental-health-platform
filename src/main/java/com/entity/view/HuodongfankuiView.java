package com.entity.view;

import com.entity.HuodongfankuiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 活动反馈
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
@TableName("huodongfankui")
public class HuodongfankuiView  extends HuodongfankuiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public HuodongfankuiView(){
	}
 
 	public HuodongfankuiView(HuodongfankuiEntity huodongfankuiEntity){
 	try {
			BeanUtils.copyProperties(this, huodongfankuiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
