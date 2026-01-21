package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 上送埋点数据请求报文 */
public class DeliverBuryptDataRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 埋点类型 1-访问量 2-业务量 3-时效统计 */
	private String buryptType = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 游客随机ID */
	private String visitorRandomId = null;

	/** 业务类型 */
	private String serviceType = null;

	/** 签约标识 0-已签约 1-未签约 */
	private String signIdent = null;

	/** 网点机构 */
	private String outletsOrg = null;

	/** 法人机构 */
	private String artifOrg = null;

	/** 客户经理ID */
	private String custMngId = null;

	/** 客户端IP */
	private String clientIp = null;

	/** 经度 */
	private String longitude = null;

	/** 纬度 */
	private String latitude = null;

	/** 开始时间 */
	private String startTime = null;

	/** 结束时间 */
	private String endTime = null;

	/** 昵称 */
	private String nicknm = null;

	/** 所在位置 */
	private String placePosition = null;

	/** 头像 */
	private String headscp = null;

	/** 产品ID */
	private String productId = null;

	/** 产品类型 */
	private String productType = null;

	/** 产品名称 */
	private String productName = null;

	/** 产品组 */
	private String productGroup = null;

	/** 来源渠道 */
	private String ori = null;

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
	 * @return 埋点类型 1-访问量 2-业务量 3-时效统计
	 */
	public String getBuryptType() {
		return this.buryptType;
	}

	/**
	 * @param 埋点类型 1-访问量 2-业务量 3-时效统计
	 */
	public void setBuryptType(String buryptType) {
		this.buryptType = buryptType;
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
	 * @return 游客随机ID
	 */
	public String getVisitorRandomId() {
		return this.visitorRandomId;
	}

	/**
	 * @param 游客随机ID
	 */
	public void setVisitorRandomId(String visitorRandomId) {
		this.visitorRandomId = visitorRandomId;
	}

	/**
	 * @return 业务类型
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 签约标识 0-已签约 1-未签约
	 */
	public String getSignIdent() {
		return this.signIdent;
	}

	/**
	 * @param 签约标识 0-已签约 1-未签约
	 */
	public void setSignIdent(String signIdent) {
		this.signIdent = signIdent;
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
	 * @return 客户经理ID
	 */
	public String getCustMngId() {
		return this.custMngId;
	}

	/**
	 * @param 客户经理ID
	 */
	public void setCustMngId(String custMngId) {
		this.custMngId = custMngId;
	}

	/**
	 * @return 客户端IP
	 */
	public String getClientIp() {
		return this.clientIp;
	}

	/**
	 * @param 客户端IP
	 */
	public void setClientIp(String clientIp) {
		this.clientIp = clientIp;
	}

	/**
	 * @return 经度
	 */
	public String getLongitude() {
		return this.longitude;
	}

	/**
	 * @param 经度
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return 纬度
	 */
	public String getLatitude() {
		return this.latitude;
	}

	/**
	 * @param 纬度
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return 开始时间
	 */
	public String getStartTime() {
		return this.startTime;
	}

	/**
	 * @param 开始时间
	 */
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	/**
	 * @return 结束时间
	 */
	public String getEndTime() {
		return this.endTime;
	}

	/**
	 * @param 结束时间
	 */
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	/**
	 * @return 昵称
	 */
	public String getNicknm() {
		return this.nicknm;
	}

	/**
	 * @param 昵称
	 */
	public void setNicknm(String nicknm) {
		this.nicknm = nicknm;
	}

	/**
	 * @return 所在位置
	 */
	public String getPlacePosition() {
		return this.placePosition;
	}

	/**
	 * @param 所在位置
	 */
	public void setPlacePosition(String placePosition) {
		this.placePosition = placePosition;
	}

	/**
	 * @return 头像
	 */
	public String getHeadscp() {
		return this.headscp;
	}

	/**
	 * @param 头像
	 */
	public void setHeadscp(String headscp) {
		this.headscp = headscp;
	}

	/**
	 * @return 产品ID
	 */
	public String getProductId() {
		return this.productId;
	}

	/**
	 * @param 产品ID
	 */
	public void setProductId(String productId) {
		this.productId = productId;
	}

	/**
	 * @return 产品类型
	 */
	public String getProductType() {
		return this.productType;
	}

	/**
	 * @param 产品类型
	 */
	public void setProductType(String productType) {
		this.productType = productType;
	}

	/**
	 * @return 产品名称
	 */
	public String getProductName() {
		return this.productName;
	}

	/**
	 * @param 产品名称
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * @return 产品组
	 */
	public String getProductGroup() {
		return this.productGroup;
	}

	/**
	 * @param 产品组
	 */
	public void setProductGroup(String productGroup) {
		this.productGroup = productGroup;
	}

	/**
	 * @return 来源渠道
	 */
	public String getOri() {
		return this.ori;
	}

	/**
	 * @param 来源渠道
	 */
	public void setOri(String ori) {
		this.ori = ori;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static DeliverBuryptDataRequestEntity getDeliverBuryptDataRequestEntity(String appKey, Map<String, Object> mpParam) {
		DeliverBuryptDataRequestEntity deliverBuryptDataRequestEntity = new DeliverBuryptDataRequestEntity();
		deliverBuryptDataRequestEntity.setAppKey(appKey);
		deliverBuryptDataRequestEntity.setDeliverBuryptDataRequestEntityMap(mpParam);
		return deliverBuryptDataRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getDeliverBuryptDataRequestEntityMap() {

		Map<String, Object> deliverBuryptDataRequestEntityMap = new HashMap<String, Object>();
		deliverBuryptDataRequestEntityMap.put("header", this.getDeliverBuryptDataRequestEntityHeaderMap());
		deliverBuryptDataRequestEntityMap.put("body", this.getDeliverBuryptDataRequestEntityBodyMap());
		return deliverBuryptDataRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getDeliverBuryptDataRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getDeliverBuryptDataRequestEntityBodyMap() {

		Map<String, Object> deliverBuryptDataRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			deliverBuryptDataRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.buryptType)) {
			// 埋点类型 1访问量 2业务量 3时效统计
			deliverBuryptDataRequestEntityBodyMap.put("buryptType", this.buryptType);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			deliverBuryptDataRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			deliverBuryptDataRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.visitorRandomId)) {
			// 游客随机ID
			deliverBuryptDataRequestEntityBodyMap.put("visitorRandomId", this.visitorRandomId);
		}
		if (super.isNotEmpty(this.serviceType)) {
			// 业务类型
			deliverBuryptDataRequestEntityBodyMap.put("serviceType", this.serviceType);
		}
		if (super.isNotEmpty(this.signIdent)) {
			// 签约标识 0已签约 1未签约
			deliverBuryptDataRequestEntityBodyMap.put("signIdent", this.signIdent);
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			deliverBuryptDataRequestEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		if (super.isNotEmpty(this.artifOrg)) {
			// 法人机构
			deliverBuryptDataRequestEntityBodyMap.put("artifOrg", this.artifOrg);
		}
		if (super.isNotEmpty(this.custMngId)) {
			// 客户经理ID
			deliverBuryptDataRequestEntityBodyMap.put("custMngId", this.custMngId);
		}
		if (super.isNotEmpty(this.clientIp)) {
			// 客户端IP
			deliverBuryptDataRequestEntityBodyMap.put("clientIp", this.clientIp);
		}
		if (super.isNotEmpty(this.longitude)) {
			// 经度
			deliverBuryptDataRequestEntityBodyMap.put("longitude", this.longitude);
		}
		if (super.isNotEmpty(this.latitude)) {
			// 纬度
			deliverBuryptDataRequestEntityBodyMap.put("latitude", this.latitude);
		}
		if (super.isNotEmpty(this.startTime)) {
			// 开始时间
			deliverBuryptDataRequestEntityBodyMap.put("startTime", this.startTime);
		}
		if (super.isNotEmpty(this.endTime)) {
			// 结束时间
			deliverBuryptDataRequestEntityBodyMap.put("endTime", this.endTime);
		}
		if (super.isNotEmpty(this.nicknm)) {
			// 昵称
			deliverBuryptDataRequestEntityBodyMap.put("nicknm", this.nicknm);
		}
		if (super.isNotEmpty(this.placePosition)) {
			// 所在位置
			deliverBuryptDataRequestEntityBodyMap.put("placePosition", this.placePosition);
		}
		if (super.isNotEmpty(this.headscp)) {
			// 头像
			deliverBuryptDataRequestEntityBodyMap.put("headscp", this.headscp);
		}
		if (super.isNotEmpty(this.productId)) {
			// 产品ID
			deliverBuryptDataRequestEntityBodyMap.put("productId", this.productId);
		}
		if (super.isNotEmpty(this.productType)) {
			// 产品类型
			deliverBuryptDataRequestEntityBodyMap.put("productType", this.productType);
		}
		if (super.isNotEmpty(this.productName)) {
			// 产品名称
			deliverBuryptDataRequestEntityBodyMap.put("productName", this.productName);
		}
		if (super.isNotEmpty(this.productGroup)) {
			// 产品组
			deliverBuryptDataRequestEntityBodyMap.put("productGroup", this.productGroup);
		}
		if (super.isNotEmpty(this.ori)) {
			// 来源渠道
			deliverBuryptDataRequestEntityBodyMap.put("ori", this.ori);
		}
		return deliverBuryptDataRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setDeliverBuryptDataRequestEntityMap(Map<String, Object> deliverBuryptDataRequestEntityMap) {

        this.setDeliverBuryptDataRequestEntityHeaderMap((Map<String, Object>) deliverBuryptDataRequestEntityMap.get("header"));
        this.setDeliverBuryptDataRequestEntityBodyMap((Map<String, Object>) deliverBuryptDataRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setDeliverBuryptDataRequestEntityHeaderMap(Map<String, Object> deliverBuryptDataRequestEntityHeaderMap) {

        super.setReqEntityMap(deliverBuryptDataRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setDeliverBuryptDataRequestEntityBodyMap(Map<String, Object> deliverBuryptDataRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(deliverBuryptDataRequestEntityBodyMap.get("nonceStr"));
		}

		// 埋点类型 1访问量 2业务量 3时效统计
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("buryptType"))) {
			this.buryptType = objToString(deliverBuryptDataRequestEntityBodyMap.get("buryptType"));
		}

		// 商户号
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(deliverBuryptDataRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(deliverBuryptDataRequestEntityBodyMap.get("custTokenId"));
		}

		// 游客随机ID
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("visitorRandomId"))) {
			this.visitorRandomId = objToString(deliverBuryptDataRequestEntityBodyMap.get("visitorRandomId"));
		}

		// 业务类型
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("serviceType"))) {
			this.serviceType = objToString(deliverBuryptDataRequestEntityBodyMap.get("serviceType"));
		}

		// 签约标识 0已签约 1未签约
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("signIdent"))) {
			this.signIdent = objToString(deliverBuryptDataRequestEntityBodyMap.get("signIdent"));
		}

		// 网点机构
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(deliverBuryptDataRequestEntityBodyMap.get("outletsOrg"));
		}

		// 法人机构
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("artifOrg"))) {
			this.artifOrg = objToString(deliverBuryptDataRequestEntityBodyMap.get("artifOrg"));
		}

		// 客户经理ID
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("custMngId"))) {
			this.custMngId = objToString(deliverBuryptDataRequestEntityBodyMap.get("custMngId"));
		}

		// 客户端IP
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("clientIp"))) {
			this.clientIp = objToString(deliverBuryptDataRequestEntityBodyMap.get("clientIp"));
		}

		// 经度
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("longitude"))) {
			this.longitude = objToString(deliverBuryptDataRequestEntityBodyMap.get("longitude"));
		}

		// 纬度
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("latitude"))) {
			this.latitude = objToString(deliverBuryptDataRequestEntityBodyMap.get("latitude"));
		}

		// 开始时间
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("startTime"))) {
			this.startTime = objToString(deliverBuryptDataRequestEntityBodyMap.get("startTime"));
		}

		// 结束时间
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("endTime"))) {
			this.endTime = objToString(deliverBuryptDataRequestEntityBodyMap.get("endTime"));
		}

		// 昵称
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("nicknm"))) {
			this.nicknm = objToString(deliverBuryptDataRequestEntityBodyMap.get("nicknm"));
		}

		// 所在位置
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("placePosition"))) {
			this.placePosition = objToString(deliverBuryptDataRequestEntityBodyMap.get("placePosition"));
		}

		// 头像
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("headscp"))) {
			this.headscp = objToString(deliverBuryptDataRequestEntityBodyMap.get("headscp"));
		}

		// 产品ID
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("productId"))) {
			this.productId = objToString(deliverBuryptDataRequestEntityBodyMap.get("productId"));
		}

		// 产品类型
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("productType"))) {
			this.productType = objToString(deliverBuryptDataRequestEntityBodyMap.get("productType"));
		}

		// 产品名称
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("productName"))) {
			this.productName = objToString(deliverBuryptDataRequestEntityBodyMap.get("productName"));
		}

		// 产品组
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("productGroup"))) {
			this.productGroup = objToString(deliverBuryptDataRequestEntityBodyMap.get("productGroup"));
		}

		// 来源渠道
		if (super.isNotEmpty(deliverBuryptDataRequestEntityBodyMap.get("ori"))) {
			this.ori = objToString(deliverBuryptDataRequestEntityBodyMap.get("ori"));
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
		if (this.isEmpty(this.buryptType)) {
			super.setMessage("该请求参数buryptType为空！");
			return false;
		}
		if (this.isEmpty(this.mchntNo)) {
			super.setMessage("该请求参数mchntNo为空！");
			return false;
		}
		if (this.isEmpty(this.serviceType)) {
			super.setMessage("该请求参数serviceType为空！");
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
		if (this.isNotEmpty(this.buryptType) && this.buryptType.length() > 1) {
			super.setMessage("该请求参数buryptType:[" + this.buryptType + "]超过规定最大长度（1位）！");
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
		if (this.isNotEmpty(this.visitorRandomId) && this.visitorRandomId.length() > 32) {
			super.setMessage("该请求参数visitorRandomId:[" + this.visitorRandomId + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceType) && this.serviceType.length() > 10) {
			super.setMessage("该请求参数serviceType:[" + this.serviceType + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.signIdent) && this.signIdent.length() > 1) {
			super.setMessage("该请求参数signIdent:[" + this.signIdent + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 10) {
			super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.artifOrg) && this.artifOrg.length() > 10) {
			super.setMessage("该请求参数artifOrg:[" + this.artifOrg + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.custMngId) && this.custMngId.length() > 50) {
			super.setMessage("该请求参数custMngId:[" + this.custMngId + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.clientIp) && this.clientIp.length() > 50) {
			super.setMessage("该请求参数clientIp:[" + this.clientIp + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.longitude) && this.longitude.length() > 20) {
			super.setMessage("该请求参数longitude:[" + this.longitude + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.latitude) && this.latitude.length() > 20) {
			super.setMessage("该请求参数latitude:[" + this.latitude + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.startTime) && this.startTime.length() > 14) {
			super.setMessage("该请求参数startTime:[" + this.startTime + "]超过规定最大长度（14位）！");
			return false;
		}
		if (this.isNotEmpty(this.endTime) && this.endTime.length() > 14) {
			super.setMessage("该请求参数endTime:[" + this.endTime + "]超过规定最大长度（14位）！");
			return false;
		}
		if (this.isNotEmpty(this.nicknm) && this.nicknm.length() > 255) {
			super.setMessage("该请求参数nicknm:[" + this.nicknm + "]超过规定最大长度（255位）！");
			return false;
		}
		if (this.isNotEmpty(this.placePosition) && this.placePosition.length() > 255) {
			super.setMessage("该请求参数placePosition:[" + this.placePosition + "]超过规定最大长度（255位）！");
			return false;
		}
		if (this.isNotEmpty(this.headscp) && this.headscp.length() > 500) {
			super.setMessage("该请求参数headscp:[" + this.headscp + "]超过规定最大长度（500位）！");
			return false;
		}
		if (this.isNotEmpty(this.productId) && this.productId.length() > 50) {
			super.setMessage("该请求参数productId:[" + this.productId + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.productType) && this.productType.length() > 20) {
			super.setMessage("该请求参数productType:[" + this.productType + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.productName) && this.productName.length() > 200) {
			super.setMessage("该请求参数productName:[" + this.productName + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.productGroup) && this.productGroup.length() > 50) {
			super.setMessage("该请求参数productGroup:[" + this.productGroup + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.ori) && this.ori.length() > 10) {
			super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(artifOrg)) {
			sb.append("&artifOrg=" + artifOrg);
		}
		if(super.isNotEmpty(buryptType)) {
			sb.append("&buryptType=" + buryptType);
		}
		if(super.isNotEmpty(clientIp)) {
			sb.append("&clientIp=" + clientIp);
		}
		if(super.isNotEmpty(custMngId)) {
			sb.append("&custMngId=" + custMngId);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(endTime)) {
			sb.append("&endTime=" + endTime);
		}
		if(super.isNotEmpty(headscp)) {
			sb.append("&headscp=" + headscp);
		}
		if(super.isNotEmpty(latitude)) {
			sb.append("&latitude=" + latitude);
		}
		if(super.isNotEmpty(longitude)) {
			sb.append("&longitude=" + longitude);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nicknm)) {
			sb.append("&nicknm=" + nicknm);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(ori)) {
			sb.append("&ori=" + ori);
		}
		if(super.isNotEmpty(outletsOrg)) {
			sb.append("&outletsOrg=" + outletsOrg);
		}
		if(super.isNotEmpty(placePosition)) {
			sb.append("&placePosition=" + placePosition);
		}
		if(super.isNotEmpty(productGroup)) {
			sb.append("&productGroup=" + productGroup);
		}
		if(super.isNotEmpty(productId)) {
			sb.append("&productId=" + productId);
		}
		if(super.isNotEmpty(productName)) {
			sb.append("&productName=" + productName);
		}
		if(super.isNotEmpty(productType)) {
			sb.append("&productType=" + productType);
		}
		if(super.isNotEmpty(serviceType)) {
			sb.append("&serviceType=" + serviceType);
		}
		if(super.isNotEmpty(signIdent)) {
			sb.append("&signIdent=" + signIdent);
		}
		if(super.isNotEmpty(startTime)) {
			sb.append("&startTime=" + startTime);
		}
		if(super.isNotEmpty(visitorRandomId)) {
			sb.append("&visitorRandomId=" + visitorRandomId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
