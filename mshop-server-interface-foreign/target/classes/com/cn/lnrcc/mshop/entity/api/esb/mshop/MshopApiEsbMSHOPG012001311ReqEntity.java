package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据token信息获取客户要素信息--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001311-根据token信息获取客户要素信息V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001311ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 商户号 */
    private String mchntNo = null;

    /** 客户唯一标识 */
    private String custTokenId = null;

    /** token信息 */
    private String tokenId = null;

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
	 * @return token信息
	 */
	public String getTokenId() {
		return this.tokenId;
	}

	/**
	 * @param token信息
	 */
	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001311ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001311ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001311ReqEntityMap(mshopApiEsbMSHOPG012001311ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001311ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001311ReqEntityMapAppHead != null) {
            mshopApiEsbMSHOPG012001311ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001311ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001311ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 商户号
        mshopApiEsbMSHOPG012001311ReqEntityMapBody.put("mchntNo", this.mchntNo);
        // 客户唯一标识
        mshopApiEsbMSHOPG012001311ReqEntityMapBody.put("custTokenId", this.custTokenId);
        // token信息
        mshopApiEsbMSHOPG012001311ReqEntityMapBody.put("tokenId", this.tokenId);
        mshopApiEsbMSHOPG012001311ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001311ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001311ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001311ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001311ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001311ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001311ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001311ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001311ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001311ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001311ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001311ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001311ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001311ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001311ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001311ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001311ReqEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001311ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("nonceStr");
        // 商户号
        this.mchntNo = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("mchntNo");
        // 客户唯一标识
        this.custTokenId = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("custTokenId");
        // token信息
        this.tokenId = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("tokenId");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001311ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001311ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("nonceStr");
        // 商户号
        this.mchntNo = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("mchntNo");
        // 客户唯一标识
        this.custTokenId = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("custTokenId");
        // token信息
        this.tokenId = (String) mshopApiEsbMSHOPG012001311ReqEntityMapBody.get("tokenId");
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
        if (super.isEmpty(this.mchntNo)) {
            super.setMessage("该请求参数mchntNo为空！");
            return false;
        }
        if (super.isEmpty(this.custTokenId)) {
            super.setMessage("该请求参数custTokenId为空！");
            return false;
        }
        if (super.isEmpty(this.tokenId)) {
            super.setMessage("该请求参数tokenId为空！");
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
        if (super.isNotEmpty(this.mchntNo) && this.mchntNo.length() > 15) {
            super.setMessage("该请求参数mchntNo:[" + this.mchntNo + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.custTokenId) && this.custTokenId.length() > 32) {
            super.setMessage("该请求参数custTokenId:[" + this.custTokenId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.tokenId) && this.tokenId.length() > 64) {
            super.setMessage("该请求参数tokenId:[" + this.tokenId + "]超过规定最大长度（64位）！");
            return false;
        }
		return true;
	}

}
