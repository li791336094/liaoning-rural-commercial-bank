package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 身份证确认请求报文 */
public class IdCardAffirmRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 证件照片（前）-1 */
	private String befBase64_1 = null;

	/** 证件照片（前）-2 */
	private String befBase64_2 = null;

	/** 证件照片（后）-1 */
	private String aftBase64_1 = null;

	/** 证件照片（后）-2 */
	private String aftBase64_2 = null;

	/** 身份证号 */
	private String identNo = null;

	/** 身份证姓名 */
	private String customname = null;

	/** 性别 */
	private String gender = null;

	/** 民族 */
	private String nationality = null;

	/** 出生日期 */
	private String birthday = null;

	/** 地址 */
	private String adr = null;

	/** 签发机关 */
	private String identOrg = null;

	/** 证件生效日期 */
	private String identEffectiveDate = null;

	/** 证件失效日期 */
	private String identExpiredDate = null;

	/** 证件照片（前）头像-1 */
	private String idcardImgBase641 = null;

	/** 证件照片（前）头像-2 */
	private String idcardImgBase642 = null;

	/** 设备号（用户id） */
	private String deviceNum = null;

	/** 坐席柜员号 */
	private String tellerNo = null;

	/** 交易码 */
	private String tradeCode = null;

	/** 设备IP */
	private String devIp = null;

	/** 设备指纹 */
	private String devFingerprint = null;

	/**
	 * @return 随机字符串
	 */
	public String getNonceStr() {
		return this.nonceStr;
	}

	/**
	 * @param 随机字符串
	 */
	public void setNonceStr(String nonceStr) {
		this.nonceStr = nonceStr;
	}

	/**
	 * @return 商户号
	 */
	public String getMchntNo() {
		return this.mchntNo;
	}

	/**
	 * @param 商户号
	 */
	public void setMchntNo(String mchntNo) {
		this.mchntNo = mchntNo;
	}

	/**
	 * @return 客户唯一标识
	 */
	public String getCustTokenId() {
		return this.custTokenId;
	}

	/**
	 * @param 客户唯一标识
	 */
	public void setCustTokenId(String custTokenId) {
		this.custTokenId = custTokenId;
	}

	/**
	 * @return 证件照片（前）-1
	 */
	public String getBefBase64_1() {
		return this.befBase64_1;
	}

	/**
	 * @param 证件照片（前）-1
	 */
	public void setBefBase64_1(String befBase64_1) {
		this.befBase64_1 = befBase64_1;
	}

	/**
	 * @return 证件照片（前）-2
	 */
	public String getBefBase64_2() {
		return this.befBase64_2;
	}

	/**
	 * @param 证件照片（前）-2
	 */
	public void setBefBase64_2(String befBase64_2) {
		this.befBase64_2 = befBase64_2;
	}

	/**
	 * @return 证件照片（后）-1
	 */
	public String getAftBase64_1() {
		return this.aftBase64_1;
	}

	/**
	 * @param 证件照片（后）-1
	 */
	public void setAftBase64_1(String aftBase64_1) {
		this.aftBase64_1 = aftBase64_1;
	}

	/**
	 * @return 证件照片（后）-2
	 */
	public String getAftBase64_2() {
		return this.aftBase64_2;
	}

	/**
	 * @param 证件照片（后）-2
	 */
	public void setAftBase64_2(String aftBase64_2) {
		this.aftBase64_2 = aftBase64_2;
	}

	/**
	 * @return 身份证号
	 */
	public String getIdentNo() {
		return this.identNo;
	}

	/**
	 * @param 身份证号
	 */
	public void setIdentNo(String identNo) {
		this.identNo = identNo;
	}

	/**
	 * @return 身份证姓名
	 */
	public String getCustomname() {
		return this.customname;
	}

	/**
	 * @param 身份证姓名
	 */
	public void setCustomname(String customname) {
		this.customname = customname;
	}

	/**
	 * @return 性别
	 */
	public String getGender() {
		return this.gender;
	}

	/**
	 * @param 性别
	 */
	public void setGender(String gender) {
		this.gender = gender;
	}

	/**
	 * @return 民族
	 */
	public String getNationality() {
		return this.nationality;
	}

	/**
	 * @param 民族
	 */
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	/**
	 * @return 出生日期
	 */
	public String getBirthday() {
		return this.birthday;
	}

	/**
	 * @param 出生日期
	 */
	public void setBirthday(String birthday) {
		this.birthday = birthday;
	}

	/**
	 * @return 地址
	 */
	public String getAdr() {
		return this.adr;
	}

	/**
	 * @param 地址
	 */
	public void setAdr(String adr) {
		this.adr = adr;
	}

	/**
	 * @return 签发机关
	 */
	public String getIdentOrg() {
		return this.identOrg;
	}

	/**
	 * @param 签发机关
	 */
	public void setIdentOrg(String identOrg) {
		this.identOrg = identOrg;
	}

	/**
	 * @return 证件生效日期
	 */
	public String getIdentEffectiveDate() {
		return this.identEffectiveDate;
	}

	/**
	 * @param 证件生效日期
	 */
	public void setIdentEffectiveDate(String identEffectiveDate) {
		this.identEffectiveDate = identEffectiveDate;
	}

	/**
	 * @return 证件失效日期
	 */
	public String getIdentExpiredDate() {
		return this.identExpiredDate;
	}

	/**
	 * @param 证件失效日期
	 */
	public void setIdentExpiredDate(String identExpiredDate) {
		this.identExpiredDate = identExpiredDate;
	}

	/**
	 * @return 证件照片（前）头像-1
	 */
	public String getIdcardImgBase641() {
		return this.idcardImgBase641;
	}

	/**
	 * @param 证件照片（前）头像-1
	 */
	public void setIdcardImgBase641(String idcardImgBase641) {
		this.idcardImgBase641 = idcardImgBase641;
	}

	/**
	 * @return 证件照片（前）头像-2
	 */
	public String getIdcardImgBase642() {
		return this.idcardImgBase642;
	}

	/**
	 * @param 证件照片（前）头像-2
	 */
	public void setIdcardImgBase642(String idcardImgBase642) {
		this.idcardImgBase642 = idcardImgBase642;
	}

	/**
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.tradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String tradeCode) {
		this.tradeCode = tradeCode;
	}

	/**
	 * @return 设备IP
	 */
	public String getDevIp() {
		return this.devIp;
	}

	/**
	 * @param 设备IP
	 */
	public void setDevIp(String devIp) {
		this.devIp = devIp;
	}

	/**
	 * @return 设备指纹
	 */
	public String getDevFingerprint() {
		return this.devFingerprint;
	}

	/**
	 * @param 设备指纹
	 */
	public void setDevFingerprint(String devFingerprint) {
		this.devFingerprint = devFingerprint;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static IdCardAffirmRequestEntity getIdCardAffirmRequestEntity(String appKey, Map<String, Object> mpParam) {
		IdCardAffirmRequestEntity idCardAffirmRequestEntity = new IdCardAffirmRequestEntity();
		idCardAffirmRequestEntity.setAppKey(appKey);
		idCardAffirmRequestEntity.setIdCardAffirmRequestEntityMap(mpParam);
		return idCardAffirmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getIdCardAffirmRequestEntityMap() {

		Map<String, Object> idCardAffirmRequestEntityMap = new HashMap<String, Object>();
		idCardAffirmRequestEntityMap.put("header", this.getIdCardAffirmRequestEntityHeaderMap());
		idCardAffirmRequestEntityMap.put("body", this.getIdCardAffirmRequestEntityBodyMap());
		return idCardAffirmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getIdCardAffirmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getIdCardAffirmRequestEntityBodyMap() {

		Map<String, Object> idCardAffirmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			idCardAffirmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			idCardAffirmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			idCardAffirmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.befBase64_1)) {
			// 证件照片（前）1
			idCardAffirmRequestEntityBodyMap.put("befBase64_1", this.befBase64_1);
		}
		if (super.isNotEmpty(this.befBase64_2)) {
			// 证件照片（前）2
			idCardAffirmRequestEntityBodyMap.put("befBase64_2", this.befBase64_2);
		}
		if (super.isNotEmpty(this.aftBase64_1)) {
			// 证件照片（后）1
			idCardAffirmRequestEntityBodyMap.put("aftBase64_1", this.aftBase64_1);
		}
		if (super.isNotEmpty(this.aftBase64_2)) {
			// 证件照片（后）2
			idCardAffirmRequestEntityBodyMap.put("aftBase64_2", this.aftBase64_2);
		}
		if (super.isNotEmpty(this.identNo)) {
			// 身份证号
			idCardAffirmRequestEntityBodyMap.put("identNo", this.identNo);
		}
		if (super.isNotEmpty(this.customname)) {
			// 身份证姓名
			idCardAffirmRequestEntityBodyMap.put("customname", this.customname);
		}
		if (super.isNotEmpty(this.gender)) {
			// 性别
			idCardAffirmRequestEntityBodyMap.put("gender", this.gender);
		}
		if (super.isNotEmpty(this.nationality)) {
			// 民族
			idCardAffirmRequestEntityBodyMap.put("nationality", this.nationality);
		}
		if (super.isNotEmpty(this.birthday)) {
			// 出生日期
			idCardAffirmRequestEntityBodyMap.put("birthday", this.birthday);
		}
		if (super.isNotEmpty(this.adr)) {
			// 地址
			idCardAffirmRequestEntityBodyMap.put("adr", this.adr);
		}
		if (super.isNotEmpty(this.identOrg)) {
			// 签发机关
			idCardAffirmRequestEntityBodyMap.put("identOrg", this.identOrg);
		}
		if (super.isNotEmpty(this.identEffectiveDate)) {
			// 证件生效日期
			idCardAffirmRequestEntityBodyMap.put("identEffectiveDate", this.identEffectiveDate);
		}
		if (super.isNotEmpty(this.identExpiredDate)) {
			// 证件失效日期
			idCardAffirmRequestEntityBodyMap.put("identExpiredDate", this.identExpiredDate);
		}
		if (super.isNotEmpty(this.idcardImgBase641)) {
			// 证件照片（前）头像1
			idCardAffirmRequestEntityBodyMap.put("idcardImgBase641", this.idcardImgBase641);
		}
		if (super.isNotEmpty(this.idcardImgBase642)) {
			// 证件照片（前）头像2
			idCardAffirmRequestEntityBodyMap.put("idcardImgBase642", this.idcardImgBase642);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			idCardAffirmRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			idCardAffirmRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			idCardAffirmRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		if (super.isNotEmpty(this.devIp)) {
			// 设备IP
			idCardAffirmRequestEntityBodyMap.put("devIp", this.devIp);
		}
		if (super.isNotEmpty(this.devFingerprint)) {
			// 设备指纹
			idCardAffirmRequestEntityBodyMap.put("devFingerprint", this.devFingerprint);
		}
		return idCardAffirmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setIdCardAffirmRequestEntityMap(Map<String, Object> idCardAffirmRequestEntityMap) {

        this.setIdCardAffirmRequestEntityHeaderMap((Map<String, Object>) idCardAffirmRequestEntityMap.get("header"));
        this.setIdCardAffirmRequestEntityBodyMap((Map<String, Object>) idCardAffirmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setIdCardAffirmRequestEntityHeaderMap(Map<String, Object> idCardAffirmRequestEntityHeaderMap) {

        super.setReqEntityMap(idCardAffirmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setIdCardAffirmRequestEntityBodyMap(Map<String, Object> idCardAffirmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(idCardAffirmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(idCardAffirmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(idCardAffirmRequestEntityBodyMap.get("custTokenId"));
		}

		// 证件照片（前）1
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("befBase64_1"))) {
			this.befBase64_1 = objToString(idCardAffirmRequestEntityBodyMap.get("befBase64_1"));
		}

		// 证件照片（前）2
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("befBase64_2"))) {
			this.befBase64_2 = objToString(idCardAffirmRequestEntityBodyMap.get("befBase64_2"));
		}

		// 证件照片（后）1
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("aftBase64_1"))) {
			this.aftBase64_1 = objToString(idCardAffirmRequestEntityBodyMap.get("aftBase64_1"));
		}

		// 证件照片（后）2
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("aftBase64_2"))) {
			this.aftBase64_2 = objToString(idCardAffirmRequestEntityBodyMap.get("aftBase64_2"));
		}

		// 身份证号
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("identNo"))) {
			this.identNo = objToString(idCardAffirmRequestEntityBodyMap.get("identNo"));
		}

		// 身份证姓名
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("customname"))) {
			this.customname = objToString(idCardAffirmRequestEntityBodyMap.get("customname"));
		}

		// 性别
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("gender"))) {
			this.gender = objToString(idCardAffirmRequestEntityBodyMap.get("gender"));
		}

		// 民族
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("nationality"))) {
			this.nationality = objToString(idCardAffirmRequestEntityBodyMap.get("nationality"));
		}

		// 出生日期
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("birthday"))) {
			this.birthday = objToString(idCardAffirmRequestEntityBodyMap.get("birthday"));
		}

		// 地址
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("adr"))) {
			this.adr = objToString(idCardAffirmRequestEntityBodyMap.get("adr"));
		}

		// 签发机关
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("identOrg"))) {
			this.identOrg = objToString(idCardAffirmRequestEntityBodyMap.get("identOrg"));
		}

		// 证件生效日期
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("identEffectiveDate"))) {
			this.identEffectiveDate = objToString(idCardAffirmRequestEntityBodyMap.get("identEffectiveDate"));
		}

		// 证件失效日期
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("identExpiredDate"))) {
			this.identExpiredDate = objToString(idCardAffirmRequestEntityBodyMap.get("identExpiredDate"));
		}

		// 证件照片（前）头像1
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("idcardImgBase641"))) {
			this.idcardImgBase641 = objToString(idCardAffirmRequestEntityBodyMap.get("idcardImgBase641"));
		}

		// 证件照片（前）头像2
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("idcardImgBase642"))) {
			this.idcardImgBase642 = objToString(idCardAffirmRequestEntityBodyMap.get("idcardImgBase642"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(idCardAffirmRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(idCardAffirmRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(idCardAffirmRequestEntityBodyMap.get("tradeCode"));
		}

		// 设备IP
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("devIp"))) {
			this.devIp = objToString(idCardAffirmRequestEntityBodyMap.get("devIp"));
		}

		// 设备指纹
		if (super.isNotEmpty(idCardAffirmRequestEntityBodyMap.get("devFingerprint"))) {
			this.devFingerprint = objToString(idCardAffirmRequestEntityBodyMap.get("devFingerprint"));
		}

	}

	/**
	 * 对报文摘要信息校验
	 * @return true:校验摘要信息正常 false:校验摘要信息异常
	 */
	public boolean checkDigest() {
		String digest = this.toString() + "&timestamp=" + super.getTimestamp() + super.getAppKey();
		return super.checkDigest(digest);
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		if (this.isEmpty(this.mchntNo)) {
			super.setMessage("该请求参数mchntNo为空！");
			return false;
		}
		if (this.isEmpty(this.custTokenId)) {
			super.setMessage("该请求参数custTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.befBase64_1)) {
			super.setMessage("该请求参数befBase64_1为空！");
			return false;
		}
		if (this.isEmpty(this.befBase64_2)) {
			super.setMessage("该请求参数befBase64_2为空！");
			return false;
		}
		if (this.isEmpty(this.aftBase64_1)) {
			super.setMessage("该请求参数aftBase64_1为空！");
			return false;
		}
		if (this.isEmpty(this.aftBase64_2)) {
			super.setMessage("该请求参数aftBase64_2为空！");
			return false;
		}
		if (this.isEmpty(this.identNo)) {
			super.setMessage("该请求参数identNo为空！");
			return false;
		}
		if (this.isEmpty(this.customname)) {
			super.setMessage("该请求参数customname为空！");
			return false;
		}
		if (this.isEmpty(this.gender)) {
			super.setMessage("该请求参数gender为空！");
			return false;
		}
		if (this.isEmpty(this.nationality)) {
			super.setMessage("该请求参数nationality为空！");
			return false;
		}
		if (this.isEmpty(this.birthday)) {
			super.setMessage("该请求参数birthday为空！");
			return false;
		}
		if (this.isEmpty(this.adr)) {
			super.setMessage("该请求参数adr为空！");
			return false;
		}
		if (this.isEmpty(this.identOrg)) {
			super.setMessage("该请求参数identOrg为空！");
			return false;
		}
		if (this.isEmpty(this.identEffectiveDate)) {
			super.setMessage("该请求参数identEffectiveDate为空！");
			return false;
		}
		if (this.isEmpty(this.identExpiredDate)) {
			super.setMessage("该请求参数identExpiredDate为空！");
			return false;
		}
		if (this.isEmpty(this.idcardImgBase641)) {
			super.setMessage("该请求参数idcardImgBase641为空！");
			return false;
		}
		if (this.isEmpty(this.idcardImgBase642)) {
			super.setMessage("该请求参数idcardImgBase642为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.mchntNo) && this.mchntNo.length() > 15) {
			super.setMessage("该请求参数mchntNo:[" + this.mchntNo + "]超过规定最大长度（15位）！");
			return false;
		}
		if (this.isNotEmpty(this.custTokenId) && this.custTokenId.length() > 32) {
			super.setMessage("该请求参数custTokenId:[" + this.custTokenId + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.befBase64_1) && this.befBase64_1.length() > 5000) {
			super.setMessage("该请求参数befBase64_1:[" + this.befBase64_1 + "]超过规定最大长度（5000位）！");
			return false;
		}
		if (this.isNotEmpty(this.befBase64_2) && this.befBase64_2.length() > 1000000) {
			super.setMessage("该请求参数befBase64_2:[" + this.befBase64_2 + "]超过规定最大长度（1000000位）！");
			return false;
		}
		if (this.isNotEmpty(this.aftBase64_1) && this.aftBase64_1.length() > 5000) {
			super.setMessage("该请求参数aftBase64_1:[" + this.aftBase64_1 + "]超过规定最大长度（5000位）！");
			return false;
		}
		if (this.isNotEmpty(this.aftBase64_2) && this.aftBase64_2.length() > 1000000) {
			super.setMessage("该请求参数aftBase64_2:[" + this.aftBase64_2 + "]超过规定最大长度（1000000位）！");
			return false;
		}
		if (this.isNotEmpty(this.identNo) && this.identNo.length() > 30) {
			super.setMessage("该请求参数identNo:[" + this.identNo + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.customname) && this.customname.length() > 30) {
			super.setMessage("该请求参数customname:[" + this.customname + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.gender) && this.gender.length() > 5) {
			super.setMessage("该请求参数gender:[" + this.gender + "]超过规定最大长度（5位）！");
			return false;
		}
		if (this.isNotEmpty(this.nationality) && this.nationality.length() > 30) {
			super.setMessage("该请求参数nationality:[" + this.nationality + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.birthday) && this.birthday.length() > 11) {
			super.setMessage("该请求参数birthday:[" + this.birthday + "]超过规定最大长度（11位）！");
			return false;
		}
		if (this.isNotEmpty(this.adr) && this.adr.length() > 200) {
			super.setMessage("该请求参数adr:[" + this.adr + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.identOrg) && this.identOrg.length() > 200) {
			super.setMessage("该请求参数identOrg:[" + this.identOrg + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.identEffectiveDate) && this.identEffectiveDate.length() > 8) {
			super.setMessage("该请求参数identEffectiveDate:[" + this.identEffectiveDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.identExpiredDate) && this.identExpiredDate.length() > 8) {
			super.setMessage("该请求参数identExpiredDate:[" + this.identExpiredDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.idcardImgBase641) && this.idcardImgBase641.length() > 5000) {
			super.setMessage("该请求参数idcardImgBase641:[" + this.idcardImgBase641 + "]超过规定最大长度（5000位）！");
			return false;
		}
		if (this.isNotEmpty(this.idcardImgBase642) && this.idcardImgBase642.length() > 500000) {
			super.setMessage("该请求参数idcardImgBase642:[" + this.idcardImgBase642 + "]超过规定最大长度（500000位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 50) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.tellerNo) && this.tellerNo.length() > 10) {
			super.setMessage("该请求参数tellerNo:[" + this.tellerNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.tradeCode) && this.tradeCode.length() > 10) {
			super.setMessage("该请求参数tradeCode:[" + this.tradeCode + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.devIp) && this.devIp.length() > 30) {
			super.setMessage("该请求参数devIp:[" + this.devIp + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.devFingerprint) && this.devFingerprint.length() > 200) {
			super.setMessage("该请求参数devFingerprint:[" + this.devFingerprint + "]超过规定最大长度（200位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(adr)) {
			sb.append("&adr=" + adr);
		}
		if(super.isNotEmpty(aftBase64_1)) {
			sb.append("&aftBase64_1=" + aftBase64_1);
		}
		if(super.isNotEmpty(aftBase64_2)) {
			sb.append("&aftBase64_2=" + aftBase64_2);
		}
		if(super.isNotEmpty(befBase64_1)) {
			sb.append("&befBase64_1=" + befBase64_1);
		}
		if(super.isNotEmpty(befBase64_2)) {
			sb.append("&befBase64_2=" + befBase64_2);
		}
		if(super.isNotEmpty(birthday)) {
			sb.append("&birthday=" + birthday);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(customname)) {
			sb.append("&customname=" + customname);
		}
		if(super.isNotEmpty(devFingerprint)) {
			sb.append("&devFingerprint=" + devFingerprint);
		}
		if(super.isNotEmpty(devIp)) {
			sb.append("&devIp=" + devIp);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
		}
		if(super.isNotEmpty(gender)) {
			sb.append("&gender=" + gender);
		}
		if(super.isNotEmpty(idcardImgBase641)) {
			sb.append("&idcardImgBase641=" + idcardImgBase641);
		}
		if(super.isNotEmpty(idcardImgBase642)) {
			sb.append("&idcardImgBase642=" + idcardImgBase642);
		}
		if(super.isNotEmpty(identEffectiveDate)) {
			sb.append("&identEffectiveDate=" + identEffectiveDate);
		}
		if(super.isNotEmpty(identExpiredDate)) {
			sb.append("&identExpiredDate=" + identExpiredDate);
		}
		if(super.isNotEmpty(identNo)) {
			sb.append("&identNo=" + identNo);
		}
		if(super.isNotEmpty(identOrg)) {
			sb.append("&identOrg=" + identOrg);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nationality)) {
			sb.append("&nationality=" + nationality);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(tellerNo)) {
			sb.append("&tellerNo=" + tellerNo);
		}
		if(super.isNotEmpty(tradeCode)) {
			sb.append("&tradeCode=" + tradeCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
