package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--小程序埋点数据上传--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001309-小程序埋点数据上传V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001309ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 埋点类型 */
    private String buryptType = null;

    /** 商户号 */
    private String mchntNo = null;

    /** 客户唯一标识 */
    private String custTokenId = null;

    /** 游客随机ID */
    private String visitorRandomId = null;

    /** 业务类型 */
    private String serviceType = null;

    /** 签约标识 */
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
	 * @return 埋点类型
	 */
	public String getBuryptType() {
		return this.buryptType;
	}

	/**
	 * @param 埋点类型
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
	 * @return 签约标识
	 */
	public String getSignIdent() {
		return this.signIdent;
	}

	/**
	 * @param 签约标识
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
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001309ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001309ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001309ReqEntityMap(mshopApiEsbMSHOPG012001309ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001309ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001309ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001309ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001309ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001309ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 埋点类型
        mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("buryptType", this.buryptType);
        // 商户号
        if (super.isNotEmpty(this.mchntNo)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("mchntNo", this.mchntNo);
        }
        // 客户唯一标识
        if (super.isNotEmpty(this.custTokenId)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("custTokenId", this.custTokenId);
        }
        // 游客随机ID
        if (super.isNotEmpty(this.visitorRandomId)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("visitorRandomId", this.visitorRandomId);
        }
        // 业务类型
        mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("serviceType", this.serviceType);
        // 签约标识
        if (super.isNotEmpty(this.signIdent)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("signIdent", this.signIdent);
        }
        // 网点机构
        if (super.isNotEmpty(this.outletsOrg)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("outletsOrg", this.outletsOrg);
        }
        // 法人机构
        if (super.isNotEmpty(this.artifOrg)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("artifOrg", this.artifOrg);
        }
        // 客户经理ID
        if (super.isNotEmpty(this.custMngId)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("custMngId", this.custMngId);
        }
        // 客户端IP
        if (super.isNotEmpty(this.clientIp)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("clientIp", this.clientIp);
        }
        // 经度
        if (super.isNotEmpty(this.longitude)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("longitude", this.longitude);
        }
        // 纬度
        if (super.isNotEmpty(this.latitude)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("latitude", this.latitude);
        }
        // 开始时间
        if (super.isNotEmpty(this.startTime)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("startTime", this.startTime);
        }
        // 结束时间
        if (super.isNotEmpty(this.endTime)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("endTime", this.endTime);
        }
        // 昵称
        if (super.isNotEmpty(this.nicknm)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("nicknm", this.nicknm);
        }
        // 所在位置
        if (super.isNotEmpty(this.placePosition)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("placePosition", this.placePosition);
        }
        // 头像
        if (super.isNotEmpty(this.headscp)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("headscp", this.headscp);
        }
        // 产品ID
        if (super.isNotEmpty(this.productId)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("productId", this.productId);
        }
        // 产品类型
        if (super.isNotEmpty(this.productType)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("productType", this.productType);
        }
        // 产品名称
        if (super.isNotEmpty(this.productName)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("productName", this.productName);
        }
        // 产品组
        if (super.isNotEmpty(this.productGroup)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("productGroup", this.productGroup);
        }
        // 来源渠道
        if (super.isNotEmpty(this.ori)) {
            mshopApiEsbMSHOPG012001309ReqEntityMapBody.put("ori", this.ori);
        }
        mshopApiEsbMSHOPG012001309ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001309ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001309ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001309ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001309ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001309ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001309ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001309ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001309ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001309ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001309ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001309ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001309ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001309ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001309ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001309ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001309ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001309ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001309ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001309ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("nonceStr");
        // 埋点类型
        this.buryptType = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("buryptType");
        // 商户号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("mchntNo"))) {
            this.mchntNo = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("mchntNo");
        }

        // 客户唯一标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custTokenId"))) {
            this.custTokenId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custTokenId");
        }

        // 游客随机ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("visitorRandomId"))) {
            this.visitorRandomId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("visitorRandomId");
        }

        // 业务类型
        this.serviceType = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("serviceType");
        // 签约标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("signIdent"))) {
            this.signIdent = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("signIdent");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("outletsOrg");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("artifOrg");
        }

        // 客户经理ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custMngId"))) {
            this.custMngId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custMngId");
        }

        // 客户端IP
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("clientIp"))) {
            this.clientIp = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("clientIp");
        }

        // 经度
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("longitude"))) {
            this.longitude = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("longitude");
        }

        // 纬度
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("latitude"))) {
            this.latitude = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("latitude");
        }

        // 开始时间
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("startTime"))) {
            this.startTime = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("startTime");
        }

        // 结束时间
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("endTime"))) {
            this.endTime = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("endTime");
        }

        // 昵称
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("nicknm"))) {
            this.nicknm = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("nicknm");
        }

        // 所在位置
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("placePosition"))) {
            this.placePosition = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("placePosition");
        }

        // 头像
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("headscp"))) {
            this.headscp = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("headscp");
        }

        // 产品ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productId"))) {
            this.productId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productId");
        }

        // 产品类型
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productType"))) {
            this.productType = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productType");
        }

        // 产品名称
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productName"))) {
            this.productName = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productName");
        }

        // 产品组
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productGroup"))) {
            this.productGroup = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productGroup");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("ori");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001309ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001309ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("nonceStr");
        // 埋点类型
        this.buryptType = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("buryptType");
        // 商户号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("mchntNo"))) {
            this.mchntNo = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("mchntNo");
        }

        // 客户唯一标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custTokenId"))) {
            this.custTokenId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custTokenId");
        }

        // 游客随机ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("visitorRandomId"))) {
            this.visitorRandomId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("visitorRandomId");
        }

        // 业务类型
        this.serviceType = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("serviceType");
        // 签约标识
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("signIdent"))) {
            this.signIdent = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("signIdent");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("outletsOrg");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("artifOrg");
        }

        // 客户经理ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custMngId"))) {
            this.custMngId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("custMngId");
        }

        // 客户端IP
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("clientIp"))) {
            this.clientIp = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("clientIp");
        }

        // 经度
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("longitude"))) {
            this.longitude = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("longitude");
        }

        // 纬度
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("latitude"))) {
            this.latitude = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("latitude");
        }

        // 开始时间
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("startTime"))) {
            this.startTime = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("startTime");
        }

        // 结束时间
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("endTime"))) {
            this.endTime = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("endTime");
        }

        // 昵称
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("nicknm"))) {
            this.nicknm = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("nicknm");
        }

        // 所在位置
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("placePosition"))) {
            this.placePosition = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("placePosition");
        }

        // 头像
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("headscp"))) {
            this.headscp = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("headscp");
        }

        // 产品ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productId"))) {
            this.productId = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productId");
        }

        // 产品类型
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productType"))) {
            this.productType = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productType");
        }

        // 产品名称
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productName"))) {
            this.productName = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productName");
        }

        // 产品组
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productGroup"))) {
            this.productGroup = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("productGroup");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001309ReqEntityMapBody.get("ori");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.nonceStr)) {
            super.setMessage("该请求参数nonceStr为空！");
            return false;
        }
        if (super.isEmpty(this.buryptType)) {
            super.setMessage("该请求参数buryptType为空！");
            return false;
        }
        if (super.isEmpty(this.serviceType)) {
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
        if (super.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
            super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.buryptType) && this.buryptType.length() > 1) {
            super.setMessage("该请求参数buryptType:[" + this.buryptType + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.mchntNo) && this.mchntNo.length() > 15) {
            super.setMessage("该请求参数mchntNo:[" + this.mchntNo + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.custTokenId) && this.custTokenId.length() > 32) {
            super.setMessage("该请求参数custTokenId:[" + this.custTokenId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.visitorRandomId) && this.visitorRandomId.length() > 32) {
            super.setMessage("该请求参数visitorRandomId:[" + this.visitorRandomId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.serviceType) && this.serviceType.length() > 10) {
            super.setMessage("该请求参数serviceType:[" + this.serviceType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.signIdent) && this.signIdent.length() > 1) {
            super.setMessage("该请求参数signIdent:[" + this.signIdent + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 10) {
            super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.artifOrg) && this.artifOrg.length() > 10) {
            super.setMessage("该请求参数artifOrg:[" + this.artifOrg + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.custMngId) && this.custMngId.length() > 50) {
            super.setMessage("该请求参数custMngId:[" + this.custMngId + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.clientIp) && this.clientIp.length() > 50) {
            super.setMessage("该请求参数clientIp:[" + this.clientIp + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.longitude) && this.longitude.length() > 20) {
            super.setMessage("该请求参数longitude:[" + this.longitude + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.latitude) && this.latitude.length() > 20) {
            super.setMessage("该请求参数latitude:[" + this.latitude + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.startTime) && this.startTime.length() > 14) {
            super.setMessage("该请求参数startTime:[" + this.startTime + "]超过规定最大长度（14位）！");
            return false;
        }
        if (super.isNotEmpty(this.endTime) && this.endTime.length() > 14) {
            super.setMessage("该请求参数endTime:[" + this.endTime + "]超过规定最大长度（14位）！");
            return false;
        }
        if (super.isNotEmpty(this.nicknm) && this.nicknm.length() > 255) {
            super.setMessage("该请求参数nicknm:[" + this.nicknm + "]超过规定最大长度（255位）！");
            return false;
        }
        if (super.isNotEmpty(this.placePosition) && this.placePosition.length() > 255) {
            super.setMessage("该请求参数placePosition:[" + this.placePosition + "]超过规定最大长度（255位）！");
            return false;
        }
        if (super.isNotEmpty(this.headscp) && this.headscp.length() > 500) {
            super.setMessage("该请求参数headscp:[" + this.headscp + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.productId) && this.productId.length() > 50) {
            super.setMessage("该请求参数productId:[" + this.productId + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.productType) && this.productType.length() > 20) {
            super.setMessage("该请求参数productType:[" + this.productType + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.productName) && this.productName.length() > 200) {
            super.setMessage("该请求参数productName:[" + this.productName + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.productGroup) && this.productGroup.length() > 50) {
            super.setMessage("该请求参数productGroup:[" + this.productGroup + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori) && this.ori.length() > 10) {
            super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
