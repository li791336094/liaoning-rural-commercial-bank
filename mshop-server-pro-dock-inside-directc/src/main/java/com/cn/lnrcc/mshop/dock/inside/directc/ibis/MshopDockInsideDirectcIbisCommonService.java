package com.cn.lnrcc.mshop.dock.inside.directc.ibis;

import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.MshopDockInsideDirectcCommonService;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockInsideDirectcIbisCommonService extends MshopDockInsideDirectcCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcIbisCommonService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;
    
    /**
     * @生物平台通讯报文-引擎
     * @param mpParam
     * @return
     * @throws Exception
     */
    protected Map<String, Object> ibisHttpEngine(Map<String, Object> mpParam,String url) throws Exception {
    	
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文-引擎--请求--实体--请求报文:" + mpParam.toString());
		// 三方请求参数为json格式字符串
		String reqJson = JsonUtil.mapToJson(mpParam);
        // 请求到三方系统的参数
		Map<String, Object> mpResp = new HashMap<String, Object>();
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文-引擎--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(url, reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文-引擎--应答--实体--应答报文:" + respJson);
        // respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文-引擎--应答--实体--业务结束--" + MessageConst.RETURN_MSG_2000000005);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        // 处理状态 1-整个交易成功，0表示失败
        int code = (int) rspParam.get("result");
        if (code != 0) {
            String message = (String) rspParam.get("info");
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文-引擎--应答--实体--业务结束--" + message);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
            // 业务状态码
            mpResp.put("errorMsg", message);
            return mpResp;
        }
        mpResp.putAll(rspParam);
    	// 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
		return mpResp;
    }
    
    /**
     * @生物平台通讯报文
     * @param mpParam
     * @return
     * @throws Exception
     */
    protected Map<String, Object> ibisHttp(Map<String, Object> mpParam) throws Exception {
    	
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文--请求--实体--请求报文:" + mpParam.toString());
		// 三方请求参数为json格式字符串
		String reqJson = JsonUtil.mapToJson(mpParam);
        // 请求到三方系统的参数
		Map<String, Object> mpResp = new HashMap<String, Object>();
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpUrlPlatfIbis(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文--应答--实体--应答报文:" + respJson);
        // respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文--应答--实体--业务结束--" + MessageConst.RETURN_MSG_2000000005);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        // 处理状态 1-整个交易成功，0表示失败
        int code = (int) rspParam.get("code");
        if (code != 1) {
            String message = (String) rspParam.get("message");
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文--应答--实体--业务结束--" + message);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
            // 业务状态码
            mpResp.put("errorMsg", message);
            return mpResp;
        }
        Map<String, Object> result = (Map<String, Object>) rspParam.get("result");
        // 处理状态 0000-当前交易成功，其他表示失败
        String code1 = (String) result.get("code");
        if (!"0000".equals(code1)) {
            String message = (String) result.get("message");
        	logger.error("金信微金融--对接服务层--金信微金融对接服务层内部直连生物识别平台系统服务群通用模块--生物平台通讯报文--应答--实体--业务结束--" + message);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
            // 业务状态码
            mpResp.put("errorMsg", message);
            return mpResp;
        }
        mpResp.putAll((Map<String, Object>) result.get("data"));
    	// 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
		return mpResp;
    }
    
    /**
     * @获取参数
     * @param buscode 对应第8章接口引擎代码定义，表格中的接口代码列
     * @param verCode 对应第8章接口引擎代码定义，表格中的版本代码列
     * @param engineCode 对应第8章接口引擎代码定义，表格中的引擎代码列
     * @param tradingCode 交易代码，对应数据字典
     * @param orgCode 法人机构代码
     * @param organizationNo 机构号
     * @param equipmentNo 设备号
     * @param tellerNo 柜员号
     * @return
     * @throws Exception
     */
    protected Map<String, Object> getParam(String buscode, String verCode, String engineCode, String tradingCode, 
    		String orgCode, String organizationNo, String equipmentNo, String tellerNo) throws Exception {
        //请求到三方系统的参数
		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 对应第8章接口引擎代码定义，表格中的接口代码列
		mpParam.put("buscode", buscode);
		// 对应第8章接口引擎代码定义，表格中的版本代码列
		mpParam.put("verCode", verCode);
		// 法人机构代码
		mpParam.put("orgCode", orgCode);
		// 渠道号，对应数据字典
		mpParam.put("channel", dockInsideDirectcConfig.getChannelTypeIbis());
		// 交易代码，对应数据字典
		mpParam.put("tradingCode", tradingCode);
		// 对应第8章接口引擎代码定义，表格中的引擎代码列
		mpParam.put("engineCode", engineCode);
		// 业务交易流水号
		mpParam.put("tradingFlowNO", super.getKey0_Z("IBIS", 32));
		// 业务交易日期
		mpParam.put("tradingDate", super.getDate());
		// 业务交易时间
		mpParam.put("tradingTime", super.getHhmmss());
		// 设备号
		mpParam.put("equipmentNo", equipmentNo);
		// 机构号
		mpParam.put("organizationNo", organizationNo);
		// 柜员号
		mpParam.put("tellerNo", tellerNo);
		return mpParam;
    }

    public static void main(String[] args) {
        StringBuilder sbMchntOrderNo = new StringBuilder();
        sbMchntOrderNo.append("IBIS");
        try {
            SimpleDateFormat sf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
            String strReturn = sf.format(new Date());
            sbMchntOrderNo.append(strReturn);
            if (32 > sbMchntOrderNo.length()) {
                int length = 32 - sbMchntOrderNo.length();
                String a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
                String val ="";
                int i;
                int rand;
                try {
                    SecureRandom random = SecureRandom.getInstance("SHA1PRNG");

                    for(i = 0; i < length; ++i) {
                        rand = random.nextInt(a.length());
                        val = val + String.valueOf(a.charAt(rand));
                    }
                } catch (Exception var7) {
                    var7.printStackTrace();
                    val = "";

                    for(i = 0; i < length; ++i) {
                        rand = (int)(Math.random() * (double)a.length());
                        val = val + String.valueOf(a.charAt(rand));
                    }
                }
                sbMchntOrderNo.append(val);
                System.out.println(sbMchntOrderNo.toString());
            }
        } catch (Exception var4) {
            var4.printStackTrace();
        }

    }
    /**
     * @获取参数-引擎
     * @return
     * @throws Exception
     */
    protected Map<String, Object> getParamEngine() throws Exception {
        //请求到三方系统的参数
		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 应用访问账号
		mpParam.put("app_id", dockInsideDirectcConfig.getAppIdIbis());
		// 应用访问密码
		mpParam.put("app_secret", dockInsideDirectcConfig.getAppSecretIbis());
		// 会话序号(非必填)
		mpParam.put("seq", super.getKey0_Z("IBISE", 32));
		return mpParam;
    }
}
