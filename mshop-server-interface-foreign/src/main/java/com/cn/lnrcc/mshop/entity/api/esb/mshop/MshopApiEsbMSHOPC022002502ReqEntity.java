package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--网点服务--获取实时取号二维码信息--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002502-获取实时取号二维码信息V1.1.xlsx
 */
public class MshopApiEsbMSHOPC022002502ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 机构号 */
    private String orgNo = null;

    /** 强制获取标识 */
    private String forceGetIdent = null;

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
	 * @return 机构号
	 */
	public String getOrgNo() {
		return this.orgNo;
	}

	/**
	 * @param 机构号
	 */
	public void setOrgNo(String orgNo) {
		this.orgNo = orgNo;
	}

	/**
	 * @return 强制获取标识
	 */
	public String getForceGetIdent() {
		return this.forceGetIdent;
	}

	/**
	 * @param 强制获取标识
	 */
	public void setForceGetIdent(String forceGetIdent) {
		this.forceGetIdent = forceGetIdent;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPC022002502ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC022002502ReqEntity(Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC022002502ReqEntityMap(mshopApiEsbMSHOPC022002502ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC022002502ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPC022002502ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002502ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002502ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC022002502ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPC022002502ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPC022002502ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 机构号
        mshopApiEsbMSHOPC022002502ReqEntityMapBody.put("orgNo", this.orgNo);
        // 强制获取标识
        if (super.isNotEmpty(this.forceGetIdent)) {
            mshopApiEsbMSHOPC022002502ReqEntityMapBody.put("forceGetIdent", this.forceGetIdent);
        }
        mshopApiEsbMSHOPC022002502ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC022002502ReqEntityMap.put("Body", mshopApiEsbMSHOPC022002502ReqEntityMapBody);
		return mshopApiEsbMSHOPC022002502ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC022002502ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPC022002502ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002502ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC022002502ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC022002502ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPC022002502ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPC022002502ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002502ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC022002502ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPC022002502ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPC022002502ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC022002502ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC022002502ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002502ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002502ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPC022002502ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("nonceStr");
        // 机构号
        this.orgNo = (String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("orgNo");
        // 强制获取标识
        if (super.isNotEmpty(mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("forceGetIdent"))) {
            this.forceGetIdent = (String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("forceGetIdent");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002502ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC022002502ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("nonceStr");
        // 机构号
        this.orgNo = (String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("orgNo");
        // 强制获取标识
        if (super.isNotEmpty(mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("forceGetIdent"))) {
            this.forceGetIdent = (String) mshopApiEsbMSHOPC022002502ReqEntityMapBody.get("forceGetIdent");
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
        if (super.isEmpty(this.orgNo)) {
            super.setMessage("该请求参数orgNo为空！");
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
        if (super.isNotEmpty(this.orgNo) && this.orgNo.length() > 10) {
            super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.forceGetIdent) && this.forceGetIdent.length() > 1) {
            super.setMessage("该请求参数forceGetIdent:[" + this.forceGetIdent + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
