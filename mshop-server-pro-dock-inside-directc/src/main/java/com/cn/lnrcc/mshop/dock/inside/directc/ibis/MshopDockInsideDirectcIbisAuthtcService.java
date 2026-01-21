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
 * @金信微金融--对接服务层--内部直连--生物识别平台--生物验证--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcIbisAuthtcInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcIbisAuthtcService extends MshopDockInsideDirectcIbisCommonService implements MshopDockInsideDirectcIbisAuthtcInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcIbisAuthtcService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @特征注册
     * @param tradingCode 交易类型 0600-注册、0601-登陆、0602-转账、0603-取款、0604-修改密码
     * @param orgCode 法人机构代码
     * @param organizationNo 机构号
     * @param equipmentNo 设备号
     * @param tellerNo 柜员号
     * @param ctfno 证件号码(默认证件号必填，通过配置人员唯一标识开关可实现必填和选填切换，1：证件号必填/核心客户号选填  2：证件号选填/核心客户号必填)
     * @param ctfname 姓名
     * @param ctftype 证件类型 0200-身份证、0201-护照、0202-港澳通行证、0203-台胞证、0204-户口簿
     * @param customerId 核心客户号(默认证件号必填，通过配置人员唯一标识开关可实现必填和选填切换，1：证件号必填/核心客户号选填  2：证件号选填/核心客户号必填)
     * @param property 客户属性 0400-普通客户、0401-VIP、0402-内部员工
     * @param regfileData 注册生物文件，base64编码(人脸图片默认高清)
     * @param netCheckStatus 联网核查状态，1：表示需要联网核查获取客户注册文件，0：表示使用regfileData进行注册
     * @param netCheckFileData 核查图片，当联网核查状态为1时，该字段不为空时，使用该图片数据进行注册
     * @param netCheckImgType 核查照类型，当netCheckFileData不为空时，该参数为必输，联网核查照类型，1高清 2水印
     * @return mpResp errorCode-返回状态码 0-成功 0以外-报错、errorMsg-返回信息
     * @throws Exception
     */
    public Map<String, Object> charttcRegister( String tradingCode, String orgCode, String organizationNo, String equipmentNo, 
    		String tellerNo, String ctfno, String ctfname, String ctftype, String customerId, String property, 
    		String regfileData, String netCheckStatus, String netCheckFileData, String netCheckImgType) throws Exception {
        logger.info("特征注册业务开始");
        // 请求到三方系统的参数
		Map<String, Object> mpParam = super.getParam("reg", "ver001", "cyface", tradingCode, orgCode, organizationNo, equipmentNo, tellerNo);
		// 证件号码(默认证件号必填，通过配置人员唯一标识开关可实现必填和选填切换，1：证件号必填/核心客户号选填  2：证件号选填/核心客户号必填)
		mpParam.put("ctfno", ctfno);
		// 姓名
		mpParam.put("ctfname", ctfname);
		// 证件类型 0200-身份证、0201-护照、0202-港澳通行证、0203-台胞证、0204-户口簿
		mpParam.put("ctftype", ctftype);
		// 核心客户号(默认证件号必填，通过配置人员唯一标识开关可实现必填和选填切换，1：证件号必填/核心客户号选填  2：证件号选填/核心客户号必填)
		mpParam.put("customerId", customerId);
		// 客户属性 0400-普通客户、0401-VIP、0402-内部员工
		mpParam.put("property", property);
		// 注册生物文件，base64编码(人脸图片默认高清)
		mpParam.put("regfileData", regfileData);
		// 联网核查状态，1：表示需要联网核查获取客户注册文件，0：表示使用regfileData进行注册
		mpParam.put("netCheckStatus", netCheckStatus);
		// 核查图片，当联网核查状态为1时，该字段不为空时，使用该图片数据进行注册
		mpParam.put("netCheckFileData", netCheckFileData);
		// 核查照类型，当netCheckFileData不为空时，该参数为必输，联网核查照类型，1高清 2水印
		mpParam.put("netCheckImgType", netCheckImgType);
		// 银行卡号
		mpParam.put("bankcardNo", "");
		
		return super.ibisHttp(mpParam);
    }
}