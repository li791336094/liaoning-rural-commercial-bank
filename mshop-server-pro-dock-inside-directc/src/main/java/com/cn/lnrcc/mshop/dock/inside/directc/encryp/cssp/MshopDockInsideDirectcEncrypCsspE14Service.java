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
 * @金信微金融--对接服务层--内部直连--加密平台--加密算法--PIN验证服务--服务类
 * @author 包洪利
 * @ jiang66 2022-08-29 初版更新  根据客户手机号或者证件号查询客户标签接口  querycustlabel
 */
@Service(interfaceClass = MshopDockInsideDirectcEncrypCsspE14Interface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcEncrypCsspE14Service extends MshopDockInsideDirectcEncrypCsspCommonService implements MshopDockInsideDirectcEncrypCsspE14Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcEncrypCsspE14Service.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
	
	/**
	 * @功能:服务E142转加密PIN
	 * @param pinBlock 密文PIN
	 * @param accNo1 源账号
	 * @param accNo2 目的账号
	 * @param keyName1 密码PIN的密钥名
	 * @param keyName2 转PIN后的密钥名
	 * @return 密文
	 */
	public String unionAPIServiceE142(String pinBlock, String accNo1, String accNo2, String keyName1, String keyName2) throws Exception {
		logger.info("功能:服务E142转加密PIN业务开始--pinBlock:" + pinBlock + "--accNo1:" + accNo1 + "--accNo2:" + accNo2
				+ "--keyName1:" + keyName1 + "--keyName2:" + keyName2);
		String pinBlock0 = null;
		super.initUnionCSSP();
		String zmkKeyName = "";
		String checkData = "";
		String decimalFlag = "";
		String decimalTable = "";
		
		Recv recv = cssp.servE142(pinBlock, zmkKeyName, keyName1, keyName2, accNo1, accNo2, dockInsideDirectcConfig.getFormat1E142(),
				dockInsideDirectcConfig.getFormat2E142(), dockInsideDirectcConfig.getCheckFlagE142(), checkData, decimalFlag, decimalTable);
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
		logger.info("功能:服务E142转加密PIN业务结束");
		return pinBlock0;
	}
	
	/**
	 * @功能:服务E149弱密码检查(只支持交易密码)
	 * @param keyName 密码PIN的密钥名
	 * @param pinBlock 密文PIN
	 * @param accNo 账号
	 * @param phone 手机号
	 * @param identityCard 证件号码
	 * @param verifyData1 校验数据1（允许为空）
	 * @param verifyData2 校验数据2（允许为空）
	 * @return true-通过 false-密码过于简单
	 */
	public boolean unionAPIServiceE149(String keyName, String pinBlock, String accNo, String phone,
			String identityCard, String verifyData1, String verifyData2) throws Exception {
		logger.info("功能:服务E149弱密码检查(只支持交易密码)业务开始--pinBlock:" + pinBlock + "--accNo:" + accNo
				+ "--phone:" + phone + "--identityCard:" + identityCard + "--verifyData1:" + verifyData1 + "--verifyData2:" + verifyData2);
		boolean bl = false;
		super.initUnionCSSP();
		Recv recv = cssp.servE149(keyName, dockInsideDirectcConfig.getFormatE149(), accNo, phone, identityCard, verifyData1, verifyData2, pinBlock);
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				if ("0".equals(recv.getResultFlag())) {
					bl = true;
				} else {
					logger.info(MessageConst.RETURN_MSG_2000130008 + "--resultFlag:" + recv.getResultFlag());
				}
			} else {
				logger.info(MessageConst.RETURN_MSG_2000130007 + "--ResponseCode:" + recv.getResponseCode()
							+ "--ResponseRemark:" + recv.getResponseRemark());
			}
		} else {
			logger.info(MessageConst.RETURN_MSG_2000130007);
		}
		logger.info("功能:服务E149弱密码检查(只支持交易密码)业务结束--" + bl);
		return bl;
	}
}


