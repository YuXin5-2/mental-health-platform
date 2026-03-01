package com.dao;

import com.entity.HuodongfankuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HuodongfankuiVO;
import com.entity.view.HuodongfankuiView;


/**
 * 活动反馈
 * 
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
public interface HuodongfankuiDao extends BaseMapper<HuodongfankuiEntity> {
	
	List<HuodongfankuiVO> selectListVO(@Param("ew") Wrapper<HuodongfankuiEntity> wrapper);
	
	HuodongfankuiVO selectVO(@Param("ew") Wrapper<HuodongfankuiEntity> wrapper);
	
	List<HuodongfankuiView> selectListView(@Param("ew") Wrapper<HuodongfankuiEntity> wrapper);

	List<HuodongfankuiView> selectListView(Pagination page,@Param("ew") Wrapper<HuodongfankuiEntity> wrapper);

	
	HuodongfankuiView selectView(@Param("ew") Wrapper<HuodongfankuiEntity> wrapper);
	

}
