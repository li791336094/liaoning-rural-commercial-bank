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
 * @金信微金融--对接服务层--内部直连--生物识别平台--OCR引擎--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcIbisOcrEngineInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcIbisOcrEngineService extends MshopDockInsideDirectcIbisCommonService implements MshopDockInsideDirectcIbisOcrEngineInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcIbisOcrEngineService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @身份证识别-引擎
     * @param img 图片数据(base64 编码),原始图片建议小于 3M,格式限定为 jpg|bmp|png 三种格式
     * @param getFace 可选 是否返回正面身份证上的人脸图片(非必填) 1:返回人脸图片 空或非 1:不返回人脸图片
     * @param checkPrint 可选 是否需要进行身份证质检（非必填）1:需要进行身份证质检 空或非 1:不进行身份证质检
     * @param getIdCardImg 可选 是否需要返回对齐后身份证图片（非必填）1:需要返回对齐后的身份证图片 空或非 1:不需要返回对齐后的身份证图片
     * @return mpResp errorCode-返回状态码 0-成功 0以外-报错、errorMsg-返回信息、
     *                face-图片中所有人脸信息-getFace为1的情况下才返回{left-人脸在身份证中x坐标、top-人脸在身份证中y坐标、width-人脸宽度、height-人脸高度、image-人脸图片(base64 编码)}
     *                code-身份证介质和质量检测类型（checkPrint为1的情况下才返回）{0:正常身份证、1:黑白复印件、2:临时身份证、3:彩色复印件、4:翻拍、5:ps、6:身份证裁剪、7:曝光不足、8:过度曝光、9:图片模糊、-1：介质检测错误未知}
     *                detailes-Object[]-身份证介质和质量检测详细结果（checkPrint为1的情况下才返回）{
     *                  Crop-身份证是否裁剪（whole-完整、crop-裁剪）、
     *                  Dielectric-身份证介质（real-原件、color-彩色复印件、black- 黑白复印件、fanpai-翻拍）、
     *                  Blur-清晰度（vivid-清晰、blur-模糊）、
     *                  Crop-是否裁剪（whole-完整的身份证、crop-裁剪）、
     *                  Exposure-曝光度（underexposed-曝光不足、overexposed-过度曝光、properexposure-曝光适中）、
     *                  PS（origin-原件、ps-ps图片）、
     *                  Type-身份证类型（face-人像面、emblem-国徽面、temporary-临时身份证）}、
     *                address-地址、name-姓名、folk-民族、idCardImg-返回的对齐后的身份证图片（getIdCardImg 为 1 的情况下才返回）、cardno-身份证号码、birthday-生日、sex-性别，男或女、type-传入的身份证图片类型（1为身份证正面,0为反面）、province-省(市)，如重庆市、city-市(区)，如九龙坡区、validdate1-有效期起yyyymmdd，如20100223、validdate2-有效期止yyyymmdd，如20100223、authority-签发机关、version-算法版本
     * @throws Exception
     */
    public Map<String, Object> pidDistEngine(String img, String getFace, String checkPrint, String getIdCardImg) throws Exception {
        logger.info("身份证识别-引擎业务开始");
        // 请求到三方系统的参数
		Map<String, Object> mpParam = super.getParamEngine();
		// 图片数据(base64 编码),原始图片建议小于 3M,格式限定为 jpg|bmp|png 三种格式
		mpParam.put("img", img);
		// 是否返回正面身份证上的人脸图片(非必填) 1:返回人脸图片 空或非 1:不返回人脸图片
		mpParam.put("getFace", getFace);
		// 可选 是否需要进行身份证质检（非必填）1:需要进行身份证质检 空或非 1:不进行身份证质检
		mpParam.put("checkPrint", checkPrint);
		// 可选 是否需要返回对齐后身份证图片（非必填）1:需要返回对齐后的身份证图片 空或非 1:不需要返回对齐后的身份证图片
		mpParam.put("getIdCardImg", getIdCardImg);
		
		return super.ibisHttpEngine(mpParam, dockInsideDirectcConfig.getHttpUrlPidEngineIbis());
    }
    
    /**
     * @银行卡识别-引擎
     * @param img 图片数据(base64 编码),原始图片建议小于 3M,格式限定为 jpg|bmp|png 三种格式
     * @return mpResp errorCode-返回状态码 0-成功 0以外-报错、errorMsg-返回信息、bankName-发卡行、cardNum-卡号、cardName-卡片名称、
     *                cardType-卡片类型、validDate1-有效期限1、validDate2-有效期限2（若银行卡只有一个有效期，则只返回validDate1；存在两个有效期，才同时返回validDate1 和 validDate2）
     * @throws Exception
     */
    public Map<String, Object> bankCardDistEngine(String img) throws Exception {
        logger.info("银行卡识别-引擎业务开始");
        // 请求到三方系统的参数
		Map<String, Object> mpParam = super.getParamEngine();
		// 图片数据(base64 编码),原始图片建议小于 3M,格式限定为 jpg|bmp|png 三种格式
		mpParam.put("img", img);
		
		return super.ibisHttpEngine(mpParam, dockInsideDirectcConfig.getHttpUrlBankCardEngineIbis());
    }
}