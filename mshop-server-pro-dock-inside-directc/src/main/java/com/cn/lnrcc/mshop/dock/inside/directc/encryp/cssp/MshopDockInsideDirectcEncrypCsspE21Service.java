package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionCSSP.Recv;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

/**
 * @金信微金融--对接服务层--内部直连--加密平台--加密算法--E21--服务类
 * @author 包洪利
 * @ jiang66 2022-08-29 初版更新  根据客户手机号或者证件号查询客户标签接口  querycustlabel
 */
@Service(interfaceClass = MshopDockInsideDirectcEncrypCsspE21Interface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcEncrypCsspE21Service extends MshopDockInsideDirectcEncrypCsspCommonService implements MshopDockInsideDirectcEncrypCsspE21Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcEncrypCsspE21Service.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
	
	/**
	 * @功能:服务E214特殊PIN转换
	 * @param pinBlock 密文PIN
	 * @param accNo 账号
	 * @param clientRandom 客户端随机数
	 * @param serverRandom 服务端随机数
	 * @param keyName1 密码PIN的密钥名
	 * @param keyName2 转PIN后的密钥名
	 * @return 密文
	 */
	public String unionAPIServiceE214(String pinBlock, String accNo, String clientRandom, String serverRandom, 
			String keyName1, String keyName2) throws Exception {
		logger.info("功能:服务E214特殊PIN转换业务开始--pinBlock:" + pinBlock + "--accNo:" + accNo 
				+ "--clientRandom:" + clientRandom + "--serverRandom:" + serverRandom + "--keyName1:" + keyName1 + "--keyName2:" + keyName2);
		String pinBlock0 = null;
		super.initUnionCSSP();
		Recv recv = cssp.servE214(keyName1, clientRandom, dockInsideDirectcConfig.getPinModeE214(), pinBlock, serverRandom, keyName2, accNo, dockInsideDirectcConfig.getFormatE214());
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				pinBlock0 = recv.getPinBlock();
			} else {
				logger.info(MessageConst.RETURN_MSG_2000130007 + "--ResponseCode:" + recv.getResponseCode()
							+ "--ResponseRemark:" + recv.getResponseRemark());
				return null;
			}
		} else {
			logger.info(MessageConst.RETURN_MSG_2000130007);
			return null;
		}
		logger.info("功能:服务E214特殊PIN转换业务结束--" + pinBlock0);
		return pinBlock0;
	}
	
	/**
	 * @功能:服务E215CFCA控件转加密接口
	 * @param pinBlock 密文PIN
	 * @param accNo 账号
	 * @param clientRandom 客户端随机数
	 * @param serverRandom 服务端随机数
	 * @param keyName1 密码PIN的密钥名
	 * @param keyName2 转PIN后的密钥名
	 * @return true-通过 false-密码过于简单
	 */
	public String unionAPIServiceE215(String pinBlock, String accNo, 
			String clientRandom, String serverRandom, String keyName1, String keyName2) throws Exception {
		logger.info("功能:服务E215CFCA控件转加密接口业务开始--pinBlock:" + pinBlock + "--accNo:" + accNo
				+ "--clientRandom:" + clientRandom + "--serverRandom:" + serverRandom + "--keyName1:" + keyName1 + "--keyName2:" + keyName2);
        String pinBlock0 = null;
		super.initUnionCSSP();
        String clientRandomLen = String.valueOf(clientRandom.length());
		String fillMode = "1";
        String keyName3 = "";
        String lenOfSalt = "";
        String salt = "";
		Recv recv = cssp.servE215(dockInsideDirectcConfig.getModeE215(), fillMode, keyName1, clientRandomLen, clientRandom, 
				pinBlock, serverRandom, accNo, keyName2, dockInsideDirectcConfig.getFormatE215(), keyName3, lenOfSalt, salt);
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				pinBlock0 = recv.getPinBlock();
			} else {
				logger.info(MessageConst.RETURN_MSG_2000130007 + "--ResponseCode:" + recv.getResponseCode()
							+ "--ResponseRemark:" + recv.getResponseRemark());
				return null;
			}
		} else {
			logger.info(MessageConst.RETURN_MSG_2000130007);
			return null;
		}
		logger.info("功能:服务E215CFCA控件转加密接口业务结束--" + pinBlock0);
		return pinBlock0;
	}
}