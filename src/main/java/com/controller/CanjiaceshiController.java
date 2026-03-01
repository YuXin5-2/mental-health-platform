package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.CanjiaceshiEntity;
import com.entity.view.CanjiaceshiView;

import com.service.CanjiaceshiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 参加测试
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
@RestController
@RequestMapping("/canjiaceshi")
public class CanjiaceshiController {
    @Autowired
    private CanjiaceshiService canjiaceshiService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CanjiaceshiEntity canjiaceshi,
		HttpServletRequest request){
        EntityWrapper<CanjiaceshiEntity> ew = new EntityWrapper<CanjiaceshiEntity>();

		PageUtils page = canjiaceshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canjiaceshi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CanjiaceshiEntity canjiaceshi, 
		HttpServletRequest request){
        EntityWrapper<CanjiaceshiEntity> ew = new EntityWrapper<CanjiaceshiEntity>();

		PageUtils page = canjiaceshiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canjiaceshi), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CanjiaceshiEntity canjiaceshi){
       	EntityWrapper<CanjiaceshiEntity> ew = new EntityWrapper<CanjiaceshiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( canjiaceshi, "canjiaceshi")); 
        return R.ok().put("data", canjiaceshiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CanjiaceshiEntity canjiaceshi){
        EntityWrapper< CanjiaceshiEntity> ew = new EntityWrapper< CanjiaceshiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( canjiaceshi, "canjiaceshi")); 
		CanjiaceshiView canjiaceshiView =  canjiaceshiService.selectView(ew);
		return R.ok("查询参加测试成功").put("data", canjiaceshiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CanjiaceshiEntity canjiaceshi = canjiaceshiService.selectById(id);
        return R.ok().put("data", canjiaceshi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CanjiaceshiEntity canjiaceshi = canjiaceshiService.selectById(id);
        return R.ok().put("data", canjiaceshi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CanjiaceshiEntity canjiaceshi, HttpServletRequest request){
        if(canjiaceshiService.selectCount(new EntityWrapper<CanjiaceshiEntity>().eq("biaoti", canjiaceshi.getBiaoti()))>0) {
            return R.error("标题已存在");
        }
    	//ValidatorUtils.validateEntity(canjiaceshi);
        canjiaceshiService.insert(canjiaceshi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CanjiaceshiEntity canjiaceshi, HttpServletRequest request){
        if(canjiaceshiService.selectCount(new EntityWrapper<CanjiaceshiEntity>().eq("biaoti", canjiaceshi.getBiaoti()))>0) {
            return R.error("标题已存在");
        }
    	//ValidatorUtils.validateEntity(canjiaceshi);
        canjiaceshiService.insert(canjiaceshi);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CanjiaceshiEntity canjiaceshi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(canjiaceshi);
        if(canjiaceshiService.selectCount(new EntityWrapper<CanjiaceshiEntity>().ne("id", canjiaceshi.getId()).eq("biaoti", canjiaceshi.getBiaoti()))>0) {
            return R.error("标题已存在");
        }
        canjiaceshiService.updateById(canjiaceshi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        canjiaceshiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
