package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XinliceshiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XinliceshiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XinliceshiView;


/**
 * 心理测试
 *
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
public interface XinliceshiService extends IService<XinliceshiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XinliceshiVO> selectListVO(Wrapper<XinliceshiEntity> wrapper);
   	
   	XinliceshiVO selectVO(@Param("ew") Wrapper<XinliceshiEntity> wrapper);
   	
   	List<XinliceshiView> selectListView(Wrapper<XinliceshiEntity> wrapper);
   	
   	XinliceshiView selectView(@Param("ew") Wrapper<XinliceshiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XinliceshiEntity> wrapper);

   	

}

