package com.dao;

import com.entity.CanjiaceshiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.CanjiaceshiVO;
import com.entity.view.CanjiaceshiView;


/**
 * 参加测试
 * 
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
public interface CanjiaceshiDao extends BaseMapper<CanjiaceshiEntity> {
	
	List<CanjiaceshiVO> selectListVO(@Param("ew") Wrapper<CanjiaceshiEntity> wrapper);
	
	CanjiaceshiVO selectVO(@Param("ew") Wrapper<CanjiaceshiEntity> wrapper);
	
	List<CanjiaceshiView> selectListView(@Param("ew") Wrapper<CanjiaceshiEntity> wrapper);

	List<CanjiaceshiView> selectListView(Pagination page,@Param("ew") Wrapper<CanjiaceshiEntity> wrapper);

	
	CanjiaceshiView selectView(@Param("ew") Wrapper<CanjiaceshiEntity> wrapper);
	

}
