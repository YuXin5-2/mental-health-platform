package com.entity.model;

import com.entity.CanjiaceshiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 参加测试
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
public class CanjiaceshiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 封面
	 */
	
	private String fengmian;
		
	/**
	 * 测试内容
	 */
	
	private String ceshineirong;
		
	/**
	 * 参加时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date canjiashijian;
		
	/**
	 * 备注
	 */
	
	private String beizhu;
				
	
	/**
	 * 设置：封面
	 */
	 
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
	}
				
	
	/**
	 * 设置：测试内容
	 */
	 
	public void setCeshineirong(String ceshineirong) {
		this.ceshineirong = ceshineirong;
	}
	
	/**
	 * 获取：测试内容
	 */
	public String getCeshineirong() {
		return ceshineirong;
	}
				
	
	/**
	 * 设置：参加时间
	 */
	 
	public void setCanjiashijian(Date canjiashijian) {
		this.canjiashijian = canjiashijian;
	}
	
	/**
	 * 获取：参加时间
	 */
	public Date getCanjiashijian() {
		return canjiashijian;
	}
				
	
	/**
	 * 设置：备注
	 */
	 
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	
	/**
	 * 获取：备注
	 */
	public String getBeizhu() {
		return beizhu;
	}
			
}
