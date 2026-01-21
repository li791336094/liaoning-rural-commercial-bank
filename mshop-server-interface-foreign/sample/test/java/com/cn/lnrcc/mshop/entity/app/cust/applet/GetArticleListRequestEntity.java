package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取文章列表请求报文 */
public class GetArticleListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 业务场景 */
	private String serviceScene = null;

	/** 机构号 */
	private String branchId = null;

	/** 客户经理编号 */
	private String managerId = null;

	/** 资源类型 10-文章 11-贵金属 */
	private String recomResType = null;

	/** 页号 */
	private String pageNo = null;

	/** 页件数 */
	private String pageSize = null;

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
	 * @return 业务场景
	 */
	public String getServiceScene() {
		return this.serviceScene;
	}

	/**
	 * @param 业务场景
	 */
	public void setServiceScene(String serviceScene) {
		this.serviceScene = serviceScene;
	}

	/**
	 * @return 机构号
	 */
	public String getBranchId() {
		return this.branchId;
	}

	/**
	 * @param 机构号
	 */
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	/**
	 * @return 客户经理编号
	 */
	public String getManagerId() {
		return this.managerId;
	}

	/**
	 * @param 客户经理编号
	 */
	public void setManagerId(String managerId) {
		this.managerId = managerId;
	}

	/**
	 * @return 资源类型 10-文章 11-贵金属
	 */
	public String getRecomResType() {
		return this.recomResType;
	}

	/**
	 * @param 资源类型 10-文章 11-贵金属
	 */
	public void setRecomResType(String recomResType) {
		this.recomResType = recomResType;
	}

	/**
	 * @return 页号
	 */
	public String getPageNo() {
		return this.pageNo;
	}

	/**
	 * @param 页号
	 */
	public void setPageNo(String pageNo) {
		this.pageNo = pageNo;
	}

	/**
	 * @return 页件数
	 */
	public String getPageSize() {
		return this.pageSize;
	}

	/**
	 * @param 页件数
	 */
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetArticleListRequestEntity getGetArticleListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetArticleListRequestEntity getArticleListRequestEntity = new GetArticleListRequestEntity();
		getArticleListRequestEntity.setAppKey(appKey);
		getArticleListRequestEntity.setGetArticleListRequestEntityMap(mpParam);
		return getArticleListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetArticleListRequestEntityMap() {

		Map<String, Object> getArticleListRequestEntityMap = new HashMap<String, Object>();
		getArticleListRequestEntityMap.put("header", this.getGetArticleListRequestEntityHeaderMap());
		getArticleListRequestEntityMap.put("body", this.getGetArticleListRequestEntityBodyMap());
		return getArticleListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetArticleListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetArticleListRequestEntityBodyMap() {

		Map<String, Object> getArticleListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getArticleListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getArticleListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getArticleListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.serviceScene)) {
			// 业务场景
			getArticleListRequestEntityBodyMap.put("serviceScene", this.serviceScene);
		}
		if (super.isNotEmpty(this.branchId)) {
			// 机构号
			getArticleListRequestEntityBodyMap.put("branchId", this.branchId);
		}
		if (super.isNotEmpty(this.managerId)) {
			// 客户经理编号
			getArticleListRequestEntityBodyMap.put("managerId", this.managerId);
		}
		if (super.isNotEmpty(this.recomResType)) {
			// 资源类型 10文章 11贵金属
			getArticleListRequestEntityBodyMap.put("recomResType", this.recomResType);
		}
		if (super.isNotEmpty(this.pageNo)) {
			// 页号
			getArticleListRequestEntityBodyMap.put("pageNo", this.pageNo);
		}
		if (super.isNotEmpty(this.pageSize)) {
			// 页件数
			getArticleListRequestEntityBodyMap.put("pageSize", this.pageSize);
		}
		return getArticleListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetArticleListRequestEntityMap(Map<String, Object> getArticleListRequestEntityMap) {

        this.setGetArticleListRequestEntityHeaderMap((Map<String, Object>) getArticleListRequestEntityMap.get("header"));
        this.setGetArticleListRequestEntityBodyMap((Map<String, Object>) getArticleListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetArticleListRequestEntityHeaderMap(Map<String, Object> getArticleListRequestEntityHeaderMap) {

        super.setReqEntityMap(getArticleListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetArticleListRequestEntityBodyMap(Map<String, Object> getArticleListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getArticleListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getArticleListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getArticleListRequestEntityBodyMap.get("custTokenId"));
		}

		// 业务场景
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("serviceScene"))) {
			this.serviceScene = objToString(getArticleListRequestEntityBodyMap.get("serviceScene"));
		}

		// 机构号
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("branchId"))) {
			this.branchId = objToString(getArticleListRequestEntityBodyMap.get("branchId"));
		}

		// 客户经理编号
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("managerId"))) {
			this.managerId = objToString(getArticleListRequestEntityBodyMap.get("managerId"));
		}

		// 资源类型 10文章 11贵金属
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("recomResType"))) {
			this.recomResType = objToString(getArticleListRequestEntityBodyMap.get("recomResType"));
		}

		// 页号
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("pageNo"))) {
			this.pageNo = objToString(getArticleListRequestEntityBodyMap.get("pageNo"));
		}

		// 页件数
		if (super.isNotEmpty(getArticleListRequestEntityBodyMap.get("pageSize"))) {
			this.pageSize = objToString(getArticleListRequestEntityBodyMap.get("pageSize"));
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
		if (this.isEmpty(this.serviceScene)) {
			super.setMessage("该请求参数serviceScene为空！");
			return false;
		}
		if (this.isEmpty(this.recomResType)) {
			super.setMessage("该请求参数recomResType为空！");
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
		if (this.isNotEmpty(this.serviceScene) && this.serviceScene.length() > 1) {
			super.setMessage("该请求参数serviceScene:[" + this.serviceScene + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.branchId) && this.branchId.length() > 10) {
			super.setMessage("该请求参数branchId:[" + this.branchId + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.managerId) && this.managerId.length() > 40) {
			super.setMessage("该请求参数managerId:[" + this.managerId + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.recomResType) && this.recomResType.length() > 2) {
			super.setMessage("该请求参数recomResType:[" + this.recomResType + "]超过规定最大长度（2位）！");
			return false;
		}
		if (this.isNotEmpty(this.pageNo) && this.pageNo.length() > 5) {
			super.setMessage("该请求参数pageNo:[" + this.pageNo + "]超过规定最大长度（5位）！");
			return false;
		}
		if (this.isNotEmpty(this.pageSize) && this.pageSize.length() > 5) {
			super.setMessage("该请求参数pageSize:[" + this.pageSize + "]超过规定最大长度（5位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(branchId)) {
			sb.append("&branchId=" + branchId);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(managerId)) {
			sb.append("&managerId=" + managerId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(pageNo)) {
			sb.append("&pageNo=" + pageNo);
		}
		if(super.isNotEmpty(pageSize)) {
			sb.append("&pageSize=" + pageSize);
		}
		if(super.isNotEmpty(recomResType)) {
			sb.append("&recomResType=" + recomResType);
		}
		if(super.isNotEmpty(serviceScene)) {
			sb.append("&serviceScene=" + serviceScene);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
