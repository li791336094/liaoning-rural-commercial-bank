package com.cn.lnrcc.mshop.dock.inside.directc.open;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.service.BaseDockCommonService;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.MshopDockInsideDirectcCommonService;

/**
 * @对接服务层--金信微金融对接服务层内部直连开发平台系统服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockInsideDirectcOpenCommonService extends MshopDockInsideDirectcCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcOpenCommonService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;
    
    /**
     * @jiang66 2022-08-01 version1.0
     * 获取时间间隔
     * @param timeSegmt
     * @return
     */
    public int getTimeOut(String timeSegmt){
    	int timeOut = 0;
    	switch(timeSegmt){
    	//1-近7天  
    	case "1":
    		timeOut = 7;
    		break;
    	//2-近30天 
    	case "2":
    		timeOut = 30;
    		break;
    	//3-近180天
    	case "3":
    		timeOut = 180;
    		break;
    	}
    	return timeOut;
    }

}
