package com.cn.lnrcc.mshop.dock.inside.directc.ibis;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--生物识别平台--生物验证--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcIbisAuthtcInterface {

//  /** 金信微金融--对接服务层--内部直连--生物识别平台--生物验证--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcIbisAuthtcInterface mshopDockInsideDirectcIbisAuthtcInterface;
    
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
    		String regfileData, String netCheckStatus, String netCheckFileData, String netCheckImgType) throws Exception;

}
