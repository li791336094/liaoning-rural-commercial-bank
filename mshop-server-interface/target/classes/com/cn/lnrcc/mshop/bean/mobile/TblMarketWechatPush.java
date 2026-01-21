package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--营销微信推送表
 * @author 包洪利
 * @date 2022-08-30 17:59:07
 */
public class TblMarketWechatPush extends TblMarketWechatPushKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务类型 1001-叫号营销 */
    private String serviceType = null;

    /** 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理 */
    private String marketStatus = null;

    /** 营销信息 填写错误信息 */
    private String marketInfo = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 消息模板ID */
    private String newsMouldId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

    /** 手机号 */
    private String phone = null;

    /** 证件号 */
    private String certNo = null;

    /** 交易日期 */
    private String transDate = null;

    /** 交易时间 */
    private String transTime = null;

    /** 网点机构 */
    private String outletsOrg = null;

    /** 法人机构 */
    private String artifOrg = null;

    /** 法人代码 */
    private String artifCode = null;

    /** 推送话术 */
    private String pushScript = null;

    /** 所属客户经理 */
    private String belongCustMng = null;

    /** 所属机构 */
    private String belongOrg = null;

    /** 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户 */
    private String custGrade = null;

    /** 三个月手机银行交易次数 */
    private String threemsPhoneBankTransCount = null;

    /** 手机银行年交易次数 */
    private String phoneBankYearTransCount = null;

    /** 标识存款客户 0-是 1-否 */
    private String identDepositCust = null;

    /** 标识贷款客户 0-是 1-否 */
    private String identLoanCust = null;

    /** 标识活期存款 0-是 1-否 */
    private String identCurrentDeposit = null;

    /** 标识代发工资客户 0-是 1-否 */
    private String identIoboSalaryCust = null;

    /** 标识手机银行 0-是 1-否 */
    private String identPhoneBank = null;

    /** 标识网银 0-是 1-否 */
    private String identEbank = null;

    /** 标识短信 0-是 1-否 */
    private String identMsg = null;

    /** 标识云闪付 0-是 1-否 */
    private String identYunshanfu = null;

    /** 标识支付宝 0-是 1-否 */
    private String identAlipay = null;

    /** 标识微信银行 0-是 1-否 */
    private String identWechatBank = null;

    /** 标识抖音快手 0-是 1-否 */
    private String identDouyinKuaishou = null;

    /** 标识金信微金融 0-是 1-否 */
    private String identMshop = null;

    /** 标识借记卡 0-是 1-否 */
    private String identDebitCard = null;

    /** 标识收单商户 0-是 1-否 */
    private String identReceiptMchnt = null;

    /** 标识购买保险(全省） 0-是 1-否 */
    private String identBuyInsure = null;

    /** 标识购买贵金属(全省） 0-是 1-否 */
    private String identBuyNmetal = null;

    /** 标识一个月定期 0-是 1-否 */
    private String identOnemsRegular = null;

    /** 标识已授信未用信 0-是 1-否 */
    private String identFinishCreditNotLetter = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 预留4 */
    private String reserve4 = null;

    /** 预留5 */
    private String reserve5 = null;

    /** 预留6 */
    private String reserve6 = null;

    /** 预留7 */
    private String reserve7 = null;

    /** 预留8 */
    private String reserve8 = null;

    /** 预留9 */
    private String reserve9 = null;

    /** 预留10 */
    private String reserve10 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

    /** 更新时间 */
    private String updateTime = null;

    /** 更新用户 */
    private String updateUser = null;

	/**
	 * @return 业务类型 1001-叫号营销
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 1001-叫号营销
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理
	 */
	public String getMarketStatus() {
		return this.marketStatus;
	}

	/**
	 * @param 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理
	 */
	public void setMarketStatus(String marketStatus) {
		this.marketStatus = marketStatus;
	}

	/**
	 * @return 营销信息 填写错误信息
	 */
	public String getMarketInfo() {
		return this.marketInfo;
	}

	/**
	 * @param 营销信息 填写错误信息
	 */
	public void setMarketInfo(String marketInfo) {
		this.marketInfo = marketInfo;
	}

	/**
	 * @return 微信APPID
	 */
	public String getWechatAppId() {
		return this.wechatAppId;
	}

	/**
	 * @param 微信APPID
	 */
	public void setWechatAppId(String wechatAppId) {
		this.wechatAppId = wechatAppId;
	}

	/**
	 * @return 消息模板ID
	 */
	public String getNewsMouldId() {
		return this.newsMouldId;
	}

	/**
	 * @param 消息模板ID
	 */
	public void setNewsMouldId(String newsMouldId) {
		this.newsMouldId = newsMouldId;
	}

	/**
	 * @return 微信OPENID
	 */
	public String getWechatOpenId() {
		return this.wechatOpenId;
	}

	/**
	 * @param 微信OPENID
	 */
	public void setWechatOpenId(String wechatOpenId) {
		this.wechatOpenId = wechatOpenId;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * @return 证件号
	 */
	public String getCertNo() {
		return this.certNo;
	}

	/**
	 * @param 证件号
	 */
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	/**
	 * @return 交易日期
	 */
	public String getTransDate() {
		return this.transDate;
	}

	/**
	 * @param 交易日期
	 */
	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}

	/**
	 * @return 交易时间
	 */
	public String getTransTime() {
		return this.transTime;
	}

	/**
	 * @param 交易时间
	 */
	public void setTransTime(String transTime) {
		this.transTime = transTime;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * @return 法人机构
	 */
	public String getArtifOrg() {
		return this.artifOrg;
	}

	/**
	 * @param 法人机构
	 */
	public void setArtifOrg(String artifOrg) {
		this.artifOrg = artifOrg;
	}

	/**
	 * @return 法人代码
	 */
	public String getArtifCode() {
		return this.artifCode;
	}

	/**
	 * @param 法人代码
	 */
	public void setArtifCode(String artifCode) {
		this.artifCode = artifCode;
	}

	/**
	 * @return 推送话术
	 */
	public String getPushScript() {
		return this.pushScript;
	}

	/**
	 * @param 推送话术
	 */
	public void setPushScript(String pushScript) {
		this.pushScript = pushScript;
	}

	/**
	 * @return 所属客户经理
	 */
	public String getBelongCustMng() {
		return this.belongCustMng;
	}

	/**
	 * @param 所属客户经理
	 */
	public void setBelongCustMng(String belongCustMng) {
		this.belongCustMng = belongCustMng;
	}

	/**
	 * @return 所属机构
	 */
	public String getBelongOrg() {
		return this.belongOrg;
	}

	/**
	 * @param 所属机构
	 */
	public void setBelongOrg(String belongOrg) {
		this.belongOrg = belongOrg;
	}

	/**
	 * @return 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户
	 */
	public String getCustGrade() {
		return this.custGrade;
	}

	/**
	 * @param 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户
	 */
	public void setCustGrade(String custGrade) {
		this.custGrade = custGrade;
	}

	/**
	 * @return 三个月手机银行交易次数
	 */
	public String getThreemsPhoneBankTransCount() {
		return this.threemsPhoneBankTransCount;
	}

	/**
	 * @param 三个月手机银行交易次数
	 */
	public void setThreemsPhoneBankTransCount(String threemsPhoneBankTransCount) {
		this.threemsPhoneBankTransCount = threemsPhoneBankTransCount;
	}

	/**
	 * @return 手机银行年交易次数
	 */
	public String getPhoneBankYearTransCount() {
		return this.phoneBankYearTransCount;
	}

	/**
	 * @param 手机银行年交易次数
	 */
	public void setPhoneBankYearTransCount(String phoneBankYearTransCount) {
		this.phoneBankYearTransCount = phoneBankYearTransCount;
	}

	/**
	 * @return 标识存款客户 0-是 1-否
	 */
	public String getIdentDepositCust() {
		return this.identDepositCust;
	}

	/**
	 * @param 标识存款客户 0-是 1-否
	 */
	public void setIdentDepositCust(String identDepositCust) {
		this.identDepositCust = identDepositCust;
	}

	/**
	 * @return 标识贷款客户 0-是 1-否
	 */
	public String getIdentLoanCust() {
		return this.identLoanCust;
	}

	/**
	 * @param 标识贷款客户 0-是 1-否
	 */
	public void setIdentLoanCust(String identLoanCust) {
		this.identLoanCust = identLoanCust;
	}

	/**
	 * @return 标识活期存款 0-是 1-否
	 */
	public String getIdentCurrentDeposit() {
		return this.identCurrentDeposit;
	}

	/**
	 * @param 标识活期存款 0-是 1-否
	 */
	public void setIdentCurrentDeposit(String identCurrentDeposit) {
		this.identCurrentDeposit = identCurrentDeposit;
	}

	/**
	 * @return 标识代发工资客户 0-是 1-否
	 */
	public String getIdentIoboSalaryCust() {
		return this.identIoboSalaryCust;
	}

	/**
	 * @param 标识代发工资客户 0-是 1-否
	 */
	public void setIdentIoboSalaryCust(String identIoboSalaryCust) {
		this.identIoboSalaryCust = identIoboSalaryCust;
	}

	/**
	 * @return 标识手机银行 0-是 1-否
	 */
	public String getIdentPhoneBank() {
		return this.identPhoneBank;
	}

	/**
	 * @param 标识手机银行 0-是 1-否
	 */
	public void setIdentPhoneBank(String identPhoneBank) {
		this.identPhoneBank = identPhoneBank;
	}

	/**
	 * @return 标识网银 0-是 1-否
	 */
	public String getIdentEbank() {
		return this.identEbank;
	}

	/**
	 * @param 标识网银 0-是 1-否
	 */
	public void setIdentEbank(String identEbank) {
		this.identEbank = identEbank;
	}

	/**
	 * @return 标识短信 0-是 1-否
	 */
	public String getIdentMsg() {
		return this.identMsg;
	}

	/**
	 * @param 标识短信 0-是 1-否
	 */
	public void setIdentMsg(String identMsg) {
		this.identMsg = identMsg;
	}

	/**
	 * @return 标识云闪付 0-是 1-否
	 */
	public String getIdentYunshanfu() {
		return this.identYunshanfu;
	}

	/**
	 * @param 标识云闪付 0-是 1-否
	 */
	public void setIdentYunshanfu(String identYunshanfu) {
		this.identYunshanfu = identYunshanfu;
	}

	/**
	 * @return 标识支付宝 0-是 1-否
	 */
	public String getIdentAlipay() {
		return this.identAlipay;
	}

	/**
	 * @param 标识支付宝 0-是 1-否
	 */
	public void setIdentAlipay(String identAlipay) {
		this.identAlipay = identAlipay;
	}

	/**
	 * @return 标识微信银行 0-是 1-否
	 */
	public String getIdentWechatBank() {
		return this.identWechatBank;
	}

	/**
	 * @param 标识微信银行 0-是 1-否
	 */
	public void setIdentWechatBank(String identWechatBank) {
		this.identWechatBank = identWechatBank;
	}

	/**
	 * @return 标识抖音快手 0-是 1-否
	 */
	public String getIdentDouyinKuaishou() {
		return this.identDouyinKuaishou;
	}

	/**
	 * @param 标识抖音快手 0-是 1-否
	 */
	public void setIdentDouyinKuaishou(String identDouyinKuaishou) {
		this.identDouyinKuaishou = identDouyinKuaishou;
	}

	/**
	 * @return 标识金信微金融 0-是 1-否
	 */
	public String getIdentMshop() {
		return this.identMshop;
	}

	/**
	 * @param 标识金信微金融 0-是 1-否
	 */
	public void setIdentMshop(String identMshop) {
		this.identMshop = identMshop;
	}

	/**
	 * @return 标识借记卡 0-是 1-否
	 */
	public String getIdentDebitCard() {
		return this.identDebitCard;
	}

	/**
	 * @param 标识借记卡 0-是 1-否
	 */
	public void setIdentDebitCard(String identDebitCard) {
		this.identDebitCard = identDebitCard;
	}

	/**
	 * @return 标识收单商户 0-是 1-否
	 */
	public String getIdentReceiptMchnt() {
		return this.identReceiptMchnt;
	}

	/**
	 * @param 标识收单商户 0-是 1-否
	 */
	public void setIdentReceiptMchnt(String identReceiptMchnt) {
		this.identReceiptMchnt = identReceiptMchnt;
	}

	/**
	 * @return 标识购买保险(全省） 0-是 1-否
	 */
	public String getIdentBuyInsure() {
		return this.identBuyInsure;
	}

	/**
	 * @param 标识购买保险(全省） 0-是 1-否
	 */
	public void setIdentBuyInsure(String identBuyInsure) {
		this.identBuyInsure = identBuyInsure;
	}

	/**
	 * @return 标识购买贵金属(全省） 0-是 1-否
	 */
	public String getIdentBuyNmetal() {
		return this.identBuyNmetal;
	}

	/**
	 * @param 标识购买贵金属(全省） 0-是 1-否
	 */
	public void setIdentBuyNmetal(String identBuyNmetal) {
		this.identBuyNmetal = identBuyNmetal;
	}

	/**
	 * @return 标识一个月定期 0-是 1-否
	 */
	public String getIdentOnemsRegular() {
		return this.identOnemsRegular;
	}

	/**
	 * @param 标识一个月定期 0-是 1-否
	 */
	public void setIdentOnemsRegular(String identOnemsRegular) {
		this.identOnemsRegular = identOnemsRegular;
	}

	/**
	 * @return 标识已授信未用信 0-是 1-否
	 */
	public String getIdentFinishCreditNotLetter() {
		return this.identFinishCreditNotLetter;
	}

	/**
	 * @param 标识已授信未用信 0-是 1-否
	 */
	public void setIdentFinishCreditNotLetter(String identFinishCreditNotLetter) {
		this.identFinishCreditNotLetter = identFinishCreditNotLetter;
	}

	/**
	 * @return 预留1
	 */
	public String getReserve1() {
		return this.reserve1;
	}

	/**
	 * @param 预留1
	 */
	public void setReserve1(String reserve1) {
		this.reserve1 = reserve1;
	}

	/**
	 * @return 预留2
	 */
	public String getReserve2() {
		return this.reserve2;
	}

	/**
	 * @param 预留2
	 */
	public void setReserve2(String reserve2) {
		this.reserve2 = reserve2;
	}

	/**
	 * @return 预留3
	 */
	public String getReserve3() {
		return this.reserve3;
	}

	/**
	 * @param 预留3
	 */
	public void setReserve3(String reserve3) {
		this.reserve3 = reserve3;
	}

	/**
	 * @return 预留4
	 */
	public String getReserve4() {
		return this.reserve4;
	}

	/**
	 * @param 预留4
	 */
	public void setReserve4(String reserve4) {
		this.reserve4 = reserve4;
	}

	/**
	 * @return 预留5
	 */
	public String getReserve5() {
		return this.reserve5;
	}

	/**
	 * @param 预留5
	 */
	public void setReserve5(String reserve5) {
		this.reserve5 = reserve5;
	}

	/**
	 * @return 预留6
	 */
	public String getReserve6() {
		return this.reserve6;
	}

	/**
	 * @param 预留6
	 */
	public void setReserve6(String reserve6) {
		this.reserve6 = reserve6;
	}

	/**
	 * @return 预留7
	 */
	public String getReserve7() {
		return this.reserve7;
	}

	/**
	 * @param 预留7
	 */
	public void setReserve7(String reserve7) {
		this.reserve7 = reserve7;
	}

	/**
	 * @return 预留8
	 */
	public String getReserve8() {
		return this.reserve8;
	}

	/**
	 * @param 预留8
	 */
	public void setReserve8(String reserve8) {
		this.reserve8 = reserve8;
	}

	/**
	 * @return 预留9
	 */
	public String getReserve9() {
		return this.reserve9;
	}

	/**
	 * @param 预留9
	 */
	public void setReserve9(String reserve9) {
		this.reserve9 = reserve9;
	}

	/**
	 * @return 预留10
	 */
	public String getReserve10() {
		return this.reserve10;
	}

	/**
	 * @param 预留10
	 */
	public void setReserve10(String reserve10) {
		this.reserve10 = reserve10;
	}

	/**
	 * @return 创建时间
	 */
	public String getCreateTime() {
		return this.createTime;
	}

	/**
	 * @param 创建时间
	 */
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	/**
	 * @return 创建用户
	 */
	public String getCreateUser() {
		return this.createUser;
	}

	/**
	 * @param 创建用户
	 */
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	/**
	 * @return 更新时间
	 */
	public String getUpdateTime() {
		return this.updateTime;
	}

	/**
	 * @param 更新时间
	 */
	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * @return 更新用户
	 */
	public String getUpdateUser() {
		return this.updateUser;
	}

	/**
	 * @param 更新用户
	 */
	public void setUpdateUser(String updateUser) {
		this.updateUser = updateUser;
	}

}
