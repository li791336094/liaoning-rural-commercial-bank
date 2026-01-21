package com.cn.lnrcc.mshop.dock.inside.directc.ibis;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--生物识别平台--活体检测--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcIbisLivbCheckInterface {

//  /** 金信微金融--对接服务层--内部直连--生物识别平台--活体检测--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcIbisLivbCheckInterface mshopDockInsideDirectcIbisLivbCheckInterface;
    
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
    		String equipmentNo, String tellerNo, String livenessData) throws Exception;

}
