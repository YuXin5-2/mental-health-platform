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


import com.dao.CanjiaceshiDao;
import com.entity.CanjiaceshiEntity;
import com.service.CanjiaceshiService;
import com.entity.vo.CanjiaceshiVO;
import com.entity.view.CanjiaceshiView;

@Service("canjiaceshiService")
public class CanjiaceshiServiceImpl extends ServiceImpl<CanjiaceshiDao, CanjiaceshiEntity> implements CanjiaceshiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CanjiaceshiEntity> page = this.selectPage(
                new Query<CanjiaceshiEntity>(params).getPage(),
                new EntityWrapper<CanjiaceshiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CanjiaceshiEntity> wrapper) {
		  Page<CanjiaceshiView> page =new Query<CanjiaceshiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<CanjiaceshiVO> selectListVO(Wrapper<CanjiaceshiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CanjiaceshiVO selectVO(Wrapper<CanjiaceshiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CanjiaceshiView> selectListView(Wrapper<CanjiaceshiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CanjiaceshiView selectView(Wrapper<CanjiaceshiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
