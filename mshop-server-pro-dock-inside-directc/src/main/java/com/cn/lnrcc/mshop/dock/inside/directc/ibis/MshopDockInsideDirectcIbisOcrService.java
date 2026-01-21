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
 * @金信微金融--对接服务层--内部直连--生物识别平台--OCR--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcIbisOcrInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcIbisOcrService extends MshopDockInsideDirectcIbisCommonService implements MshopDockInsideDirectcIbisOcrInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcIbisOcrService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @身份证识别
     * @param tradingCode 交易类型 0600-注册、0601-登陆、0602-转账、0603-取款、0604-修改密码
     * @param orgCode 法人机构代码
     * @param organizationNo 机构号
     * @param equipmentNo 设备号
     * @param tellerNo 柜员号
     * @param frontImge 身份证正面照，base64编码
     * @param backImge 身份证反面照，base64编码
     * @return mpResp address-身份证地址、authority-颁发机构、birthday-生日、ctfname-姓名、ctfno-身份证号码、folk-民族、headImg-头像、sex-性别、validdate-有效期
     * @throws Exception
     */
    public Map<String, Object> pidDist(String tradingCode, String orgCode, String organizationNo, String equipmentNo, 
    		String tellerNo, String frontImge, String backImge) throws Exception {
        logger.info("身份证识别业务开始");
        // 请求到三方系统的参数
		Map<String, Object> mpParam = super.getParam("ocr", "ver001", "cyface", tradingCode, orgCode, organizationNo, equipmentNo, tellerNo);
		// 身份证正面照，base64编码
		mpParam.put("frontImge", frontImge);
		// 身份证反面照，base64编码
		mpParam.put("backImge", backImge);
		// 银行卡号
		mpParam.put("bankcardNo", "");
		
		return super.ibisHttp(mpParam);
    }
    
    /**
     * @银行卡识别
     * @param tradingCode 交易类型 0600-注册、0601-登陆、0602-转账、0603-取款、0604-修改密码
     * @param orgCode 法人机构代码
     * @param organizationNo 机构号
     * @param equipmentNo 设备号
     * @param tellerNo 柜员号
     * @param bankCardImg 银行卡图片，base64编码
     * @return mpResp bankName-开户行名称、cardNum-银行卡号
     * @throws Exception
     */
    public Map<String, Object> bankCardDist(String tradingCode, String orgCode, String organizationNo, String equipmentNo, 
    		String tellerNo, String bankCardImg) throws Exception {
        logger.info("银行卡识别业务开始");
        // 请求到三方系统的参数
		Map<String, Object> mpParam = super.getParam("ocrBankCard", "ver001", "cyface", tradingCode, orgCode, organizationNo, equipmentNo, tellerNo);
		// 银行卡图片，base64编码
		mpParam.put("bankCardImg", bankCardImg);
		// 银行卡号
		mpParam.put("bankcardNo", "");
		
		return super.ibisHttp(mpParam);
    }
}