package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp;

import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.service.BaseDockCommonService;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.MshopDockInsideDirectcCommonService;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionCSSP;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @对接服务层--金信微金融对接服务层内部直连crm系统服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockInsideDirectcEncrypCsspCommonService extends MshopDockInsideDirectcCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcEncrypCsspCommonService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

	protected UnionCSSP cssp = null;
	
	protected void initUnionCSSP() {
		if (cssp == null) {
			cssp = new UnionCSSP(dockInsideDirectcConfig.getEncrypConfigFile());
		}
	}
    
    /**
     * @获取Header头信息
     * @param custMngTellerNo
     * @return
     * @throws Exception
     */
    protected Map<String, Object> getHeadInfo(String custMngTellerNo) throws Exception {
		//三方请求参数为json格式字符串
		Map<String, Object> mpHeader = new HashMap<String, Object>();
		Map<String, Object> mpHeaderInfo = new HashMap<String, Object>();
		mpHeaderInfo.put("userTellerNo", custMngTellerNo);
		mpHeader.put("JA-Authorized-Detail", URLEncoder.encode(JsonUtil.mapToJson(mpHeaderInfo)));
		mpHeader.put("Content-Type", "application/json; charset=UTF-8");
    	logger.info("获取Header头信息--" + mpHeader.toString());
		return mpHeader;
    }
    
    /**
     * @获取GET方式的参数
     * @param url
     * @param valueN
     * @return
     * @throws Exception
     */
    protected String getCondition(Map<String, Object> mpCondition) throws Exception {
    	StringBuilder sbValue = new StringBuilder();
    	sbValue.append("&condition=");
    	String condition = JsonUtil.mapToJson(mpCondition);
    	logger.info("获取GET方式的Condition参数--" + condition);
    	sbValue.append(URLEncoder.encode(condition));
    	logger.info("获取GET方式的Condition参数--" + sbValue.toString());
    	return sbValue.toString();
    }
    
    /**
     * @获取GET方式的参数
     * @param url
     * @param valueN
     * @return
     * @throws Exception
     */
    protected String getDynamicParam(String url, String... valueN) throws Exception {
    	StringBuilder sbValue = new StringBuilder();
    	sbValue.append(url);
    	if (valueN != null && valueN.length > 0) {
        	sbValue.append("?");
        	for (String value : valueN) {
            	sbValue.append(value);
        	}
    	}
    	logger.info("获取GET方式的参数--" + sbValue.toString());
    	return sbValue.toString();
    }
    
    /**
     * @获取GET方式的参数
     * @param url
     * @param valueN
     * @return
     * @throws Exception
     */
    protected String getUrlAndParam(String url, String... valueN) throws Exception {
    	StringBuilder sbValue = new StringBuilder();
    	sbValue.append(url);
    	if (valueN != null && valueN.length > 0) {
        	sbValue.append("?");
        	for (String value : valueN) {
            	sbValue.append(value);
        	}
    	}
    	logger.info("获取GET方式的参数--" + sbValue.toString());
    	return sbValue.toString();
    }
    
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
