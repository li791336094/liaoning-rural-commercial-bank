package com.cn.lnrcc.mshop.dock.inside.directc.wgs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.socket.SocketUtil;
import com.cn.lnrcc.utils.xml.XmlUtil;

/**
 * @金信微金融--对接服务层--内部直连--wgs--吃货地图--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcWgsFoodMapInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcWgsFoodMapService extends MshopDockInsideDirectcWgsCommonService implements MshopDockInsideDirectcWgsFoodMapInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcWgsFoodMapService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

       /**
     * @获取附近商户列表
     * @param mpParam
     * @throws Exception
     */
    public Map<String, Object> getNearbyMchntList(Map<String, Object> mpParam) throws Exception {
        logger.info("普惠金融--对接服务层--内部直连--wgs--吃货地图--服务类--获取附近商户列表开始--" + mpParam.toString());
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        Map<String, Object> headerObj = new HashMap<String, Object>();
        Map<String, Object> bodyObj = new HashMap<String, Object>();
        headerObj.put("serviceCode", "740023");
        // 距离等级
        bodyObj.put("distanceLevel", mpParam.get("distanceGrade"));
        // 纬度
        bodyObj.put("lat", mpParam.get("latitude"));
        // 经度
        bodyObj.put("lng", mpParam.get("longitude"));
        // 一级标签
        bodyObj.put("labelOne", mpParam.get("oneLevelTag"));
        // 二级标签
        bodyObj.put("labelTwo", mpParam.get("twoLevelTag"));
        param.put("header", headerObj);
        param.put("body", bodyObj);
        //SocketUtil.sendMessage(ip, port, sendStr, timeout, encode);
        Map<String, Object> respJson = super.getData(param);
        if (super.isNotEmpty(respJson.get("eatMapPmuInfo"))) {
            logger.info("普惠金融--对接服务层--内部直连--wgs--吃货地图--服务类--获取附近商户列表--返回--eatMapPmuInfo--:" + respJson.get("eatMapPmuInfo"));
            List eatMapPmuInfo = super.getAttributes(respJson.get("eatMapPmuInfo").toString());
            mpResp.put("nearbyMchntList", eatMapPmuInfo);
            logger.info("普惠金融--对接服务层--内部直连--wgs--吃货地图--服务类--获取附近商户列表--返回--eatMapPmuInfo转为List--:" + eatMapPmuInfo);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } else {
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
        }
        logger.info("普惠金融--对接服务层--内部直连--wgs--吃货地图--服务类--获取附近商户列表结束--" + mpResp.toString());
        return mpResp;
    }
    
}


