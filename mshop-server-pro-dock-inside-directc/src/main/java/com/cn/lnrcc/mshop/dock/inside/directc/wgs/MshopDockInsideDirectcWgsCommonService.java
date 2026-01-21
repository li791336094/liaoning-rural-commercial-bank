package com.cn.lnrcc.mshop.dock.inside.directc.wgs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
 * @对接服务层--金信微金融对接服务层内部直连网格化系统服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockInsideDirectcWgsCommonService extends MshopDockInsideDirectcCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcWgsCommonService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /**
     * @网格化数据接口封装
     * @param encode
     */
    protected Map<String, Object> getData(Map<String, Object> mpParam){
    	// 三方请求参数为json格式字符串
        String reqJson = JsonUtil.mapToJson(mpParam);
        logger.info("普惠金融--对接服务层--内部直连--wgs--网格化数据接口封装--请求--实体--请求报文:"+reqJson);
        String encode = Sm4Utils.encode(reqJson);
        logger.info("普惠金融--对接服务层--内部直连--wgs--网格化数据接口封装--请求--实体--请求报文加密:" + encode);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpWgsUrl() + dockInsideDirectcConfig.getHttpWghSisPCustFrontlineServlet(),
                encode, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpWgsTimeOut());
        logger.info("普惠金融--对接服务层--内部直连--wgs---网格化数据接口封装---应答--实体--应答报文:" + respJson);
        Map<String, Object> mpResp = new HashMap<String, Object>();
        if (super.isEmpty(respJson)) {
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_0000000001);
            logger.info("普惠金融--对接服务层--内部直连--wgs--网格化数据接口封装-结束--" + mpResp.toString());
            return mpResp;
        }
        String decode = Sm4Utils.decode(respJson);
        if (super.isEmpty(decode)) {
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_0000000001);
            logger.info("普惠金融--对接服务层--内部直连--wgs--网格化数据接口封装-结束--" + mpResp.toString());
            return mpResp;
        }else {
            Map<String, Object> mpResp0 = JsonUtil.jsonToMap(decode);
            Map<String, Object> mpHeader = (Map<String, Object>) mpResp0.get("header");
            if (!super.isEmpty(mpHeader.get("rspCode")) && "000000".equals(mpHeader.get("rspCode"))) {
                mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
                mpResp.putAll((Map<String, Object>) mpResp0.get("body"));
                logger.info("普惠金融--对接服务层--内部直连--wgs--网格化数据接口封装-结束--" + mpResp.toString());
                return mpResp;
            } else {
                mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                if (super.isEmpty(mpHeader.get("rspMsg"))) {
                    mpResp.put("errorMsg", MessageConst.RETURN_MSG_1000000002);
                } else {
                    mpResp.put("errorMsg", mpHeader.get("rspMsg"));
                }
                logger.info("普惠金融--对接服务层--内部直连--wgs--网格化数据接口封装-结束--" + mpResp.toString());
                return mpResp;
            }
        }
    }

    /**
     * @企业微信网格化统计任务列表返回信息格式处理
     * @param attributes
     */
    protected List getAttributes(String attributes) {
        String replace = attributes.replace("[", "");
        String replace2 = replace.replace("]","");
        String[] split = replace2.split(",");
        ArrayList arrayList = new ArrayList<>();
        for (String s:split) {
            if(s.isEmpty()||s==null){
                continue;
            }
            Map<String, Object> kvAll = getAttribute(s);
            arrayList.add(kvAll);
        }
        return arrayList;
    }
    
    protected Map<String, Object> getAttribute(String str) {
        Map<String, Object> kvAll = new HashMap<String, Object>();
        String s = str.replace("[", "").replace("]", "");
        String[] split1 = s.split(" ");
        for (String s2:split1){
            if(s2.isEmpty() || s2==null){
                continue;
            }
            Map<String, Object> kv = new HashMap<String, Object>();
            String[] split2 = s2.split("=");
            String key = split2[0];
            String val = split2[1];
            kv.put(key,val);
            kvAll.putAll(kv);
        }
        return kvAll;
    }
    
}
