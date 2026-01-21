package com.cn.lnrcc.mshop.dock.inside.directc.ibis;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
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
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

/**
 * @金信微金融--对接服务层--内部直连--生物识别平台--活体检测--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcIbisLivbCheckInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcIbisLivbCheckService extends MshopDockInsideDirectcIbisCommonService implements MshopDockInsideDirectcIbisLivbCheckInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcIbisLivbCheckService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @后端动作活体检测
     * @param tradingCode 交易类型 0600-注册、0601-登陆、0602-转账、0603-取款、0604-修改密码
     * @param orgCode 法人机构代码
     * @param organizationNo 机构号
     * @param equipmentNo 设备号
     * @param tellerNo 柜员号
     * @param livenessData 前端sdk获取的活体数据
     * @return mpResp errorCode-返回状态码 0-成功 0以外-报错、errorMsg-返回信息
     * @throws Exception
     */
    public Map<String, Object> afterEndAction(String tradingCode, String orgCode, String organizationNo,
    		String equipmentNo, String tellerNo, String livenessData) throws Exception {
        logger.info("后端动作活体检测业务开始");
        // 请求到三方系统的参数
		Map<String, Object> mpParam = super.getParam("checkLiveness", "ver001", "cyface", tradingCode, orgCode, organizationNo, equipmentNo, tellerNo);
		// 前端sdk获取的活体数据
		mpParam.put("livenessData", livenessData);
		// 银行卡号
		mpParam.put("bankcardNo", "");
		
		return super.ibisHttp(mpParam);
    }
}