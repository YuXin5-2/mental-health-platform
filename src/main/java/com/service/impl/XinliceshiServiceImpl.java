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


import com.dao.XinliceshiDao;
import com.entity.XinliceshiEntity;
import com.service.XinliceshiService;
import com.entity.vo.XinliceshiVO;
import com.entity.view.XinliceshiView;

@Service("xinliceshiService")
public class XinliceshiServiceImpl extends ServiceImpl<XinliceshiDao, XinliceshiEntity> implements XinliceshiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XinliceshiEntity> page = this.selectPage(
                new Query<XinliceshiEntity>(params).getPage(),
                new EntityWrapper<XinliceshiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XinliceshiEntity> wrapper) {
		  Page<XinliceshiView> page =new Query<XinliceshiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XinliceshiVO> selectListVO(Wrapper<XinliceshiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XinliceshiVO selectVO(Wrapper<XinliceshiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XinliceshiView> selectListView(Wrapper<XinliceshiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XinliceshiView selectView(Wrapper<XinliceshiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
