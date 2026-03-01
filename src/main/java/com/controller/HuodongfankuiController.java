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

import com.entity.HuodongfankuiEntity;
import com.entity.view.HuodongfankuiView;

import com.service.HuodongfankuiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 活动反馈
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-10 19:11:25
 */
@RestController
@RequestMapping("/huodongfankui")
public class HuodongfankuiController {
    @Autowired
    private HuodongfankuiService huodongfankuiService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuodongfankuiEntity huodongfankui,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			huodongfankui.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<HuodongfankuiEntity> ew = new EntityWrapper<HuodongfankuiEntity>();

		PageUtils page = huodongfankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huodongfankui), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuodongfankuiEntity huodongfankui, 
		HttpServletRequest request){
        EntityWrapper<HuodongfankuiEntity> ew = new EntityWrapper<HuodongfankuiEntity>();

		PageUtils page = huodongfankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huodongfankui), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuodongfankuiEntity huodongfankui){
       	EntityWrapper<HuodongfankuiEntity> ew = new EntityWrapper<HuodongfankuiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huodongfankui, "huodongfankui")); 
        return R.ok().put("data", huodongfankuiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuodongfankuiEntity huodongfankui){
        EntityWrapper< HuodongfankuiEntity> ew = new EntityWrapper< HuodongfankuiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huodongfankui, "huodongfankui")); 
		HuodongfankuiView huodongfankuiView =  huodongfankuiService.selectView(ew);
		return R.ok("查询活动反馈成功").put("data", huodongfankuiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuodongfankuiEntity huodongfankui = huodongfankuiService.selectById(id);
        return R.ok().put("data", huodongfankui);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuodongfankuiEntity huodongfankui = huodongfankuiService.selectById(id);
        return R.ok().put("data", huodongfankui);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuodongfankuiEntity huodongfankui, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huodongfankui);
        huodongfankuiService.insert(huodongfankui);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuodongfankuiEntity huodongfankui, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(huodongfankui);
        huodongfankuiService.insert(huodongfankui);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuodongfankuiEntity huodongfankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huodongfankui);
        huodongfankuiService.updateById(huodongfankui);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huodongfankuiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
