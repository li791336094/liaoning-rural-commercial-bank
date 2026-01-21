package com.cn.lnrcc.mshop.dock.inside.directc.ibis;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--生物识别平台--OCR--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcIbisOcrInterface {

//  /** 金信微金融--对接服务层--内部直连--生物识别平台--OCR--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcIbisOcrInterface mshopDockInsideDirectcIbisOcrInterface;
    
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
    		String tellerNo, String frontImge, String backImge) throws Exception;
    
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
    		String tellerNo, String bankCardImg) throws Exception;

}
