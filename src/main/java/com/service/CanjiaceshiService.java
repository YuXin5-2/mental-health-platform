package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.CanjiaceshiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.CanjiaceshiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.CanjiaceshiView;


/**
 * 参加测试
 *
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
public interface CanjiaceshiService extends IService<CanjiaceshiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CanjiaceshiVO> selectListVO(Wrapper<CanjiaceshiEntity> wrapper);
   	
   	CanjiaceshiVO selectVO(@Param("ew") Wrapper<CanjiaceshiEntity> wrapper);
   	
   	List<CanjiaceshiView> selectListView(Wrapper<CanjiaceshiEntity> wrapper);
   	
   	CanjiaceshiView selectView(@Param("ew") Wrapper<CanjiaceshiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CanjiaceshiEntity> wrapper);

   	

}

