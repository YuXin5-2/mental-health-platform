package com.entity.model;

import com.entity.CanyuhuodongEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 参与活动
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
public class CanyuhuodongModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 活动名称
	 */
	
	private String huodongmingcheng;
		
	/**
	 * 活动分类
	 */
	
	private String huodongfenlei;
		
	/**
	 * 活动照片
	 */
	
	private String huodongzhaopian;
		
	/**
	 * 活动地点
	 */
	
	private String huodongdidian;
		
	/**
	 * 参与时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date canyushijian;
		
	/**
	 * 参与备注
	 */
	
	private String canyubeizhu;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 姓名
	 */
	
	private String xingming;
				
	
	/**
	 * 设置：活动名称
	 */
	 
	public void setHuodongmingcheng(String huodongmingcheng) {
		this.huodongmingcheng = huodongmingcheng;
	}
	
	/**
	 * 获取：活动名称
	 */
	public String getHuodongmingcheng() {
		return huodongmingcheng;
	}
				
	
	/**
	 * 设置：活动分类
	 */
	 
	public void setHuodongfenlei(String huodongfenlei) {
		this.huodongfenlei = huodongfenlei;
	}
	
	/**
	 * 获取：活动分类
	 */
	public String getHuodongfenlei() {
		return huodongfenlei;
	}
				
	
	/**
	 * 设置：活动照片
	 */
	 
	public void setHuodongzhaopian(String huodongzhaopian) {
		this.huodongzhaopian = huodongzhaopian;
	}
	
	/**
	 * 获取：活动照片
	 */
	public String getHuodongzhaopian() {
		return huodongzhaopian;
	}
				
	
	/**
	 * 设置：活动地点
	 */
	 
	public void setHuodongdidian(String huodongdidian) {
		this.huodongdidian = huodongdidian;
	}
	
	/**
	 * 获取：活动地点
	 */
	public String getHuodongdidian() {
		return huodongdidian;
	}
				
	
	/**
	 * 设置：参与时间
	 */
	 
	public void setCanyushijian(Date canyushijian) {
		this.canyushijian = canyushijian;
	}
	
	/**
	 * 获取：参与时间
	 */
	public Date getCanyushijian() {
		return canyushijian;
	}
				
	
	/**
	 * 设置：参与备注
	 */
	 
	public void setCanyubeizhu(String canyubeizhu) {
		this.canyubeizhu = canyubeizhu;
	}
	
	/**
	 * 获取：参与备注
	 */
	public String getCanyubeizhu() {
		return canyubeizhu;
	}
				
	
	/**
	 * 设置：账号
	 */
	 
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
				
	
	/**
	 * 设置：姓名
	 */
	 
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	
	/**
	 * 获取：姓名
	 */
	public String getXingming() {
		return xingming;
	}
			
}
