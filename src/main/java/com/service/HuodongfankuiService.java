package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HuodongfankuiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HuodongfankuiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HuodongfankuiView;


/**
 * 活动反馈
 *
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
public interface HuodongfankuiService extends IService<HuodongfankuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuodongfankuiVO> selectListVO(Wrapper<HuodongfankuiEntity> wrapper);
   	
   	HuodongfankuiVO selectVO(@Param("ew") Wrapper<HuodongfankuiEntity> wrapper);
   	
   	List<HuodongfankuiView> selectListView(Wrapper<HuodongfankuiEntity> wrapper);
   	
   	HuodongfankuiView selectView(@Param("ew") Wrapper<HuodongfankuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuodongfankuiEntity> wrapper);

   	

}

