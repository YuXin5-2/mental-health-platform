package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.HuodongfankuiDao;
import com.entity.HuodongfankuiEntity;
import com.service.HuodongfankuiService;
import com.entity.vo.HuodongfankuiVO;
import com.entity.view.HuodongfankuiView;

@Service("huodongfankuiService")
public class HuodongfankuiServiceImpl extends ServiceImpl<HuodongfankuiDao, HuodongfankuiEntity> implements HuodongfankuiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuodongfankuiEntity> page = this.selectPage(
                new Query<HuodongfankuiEntity>(params).getPage(),
                new EntityWrapper<HuodongfankuiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HuodongfankuiEntity> wrapper) {
		  Page<HuodongfankuiView> page =new Query<HuodongfankuiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<HuodongfankuiVO> selectListVO(Wrapper<HuodongfankuiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuodongfankuiVO selectVO(Wrapper<HuodongfankuiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuodongfankuiView> selectListView(Wrapper<HuodongfankuiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuodongfankuiView selectView(Wrapper<HuodongfankuiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
