package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001304-指定类别产品列表获取V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001304ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 业务跳转ID */
    private String serviceJumpId = null;

    /** 法人机构 */
    private String artifOrg = null;

    /** 网点机构 */
    private String outletsOrg = null;

    /** 客户经理柜员号 */
    private String custMngTellerNo = null;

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
	 * @return 业务跳转ID
	 */
	public String getServiceJumpId() {
		return this.serviceJumpId;
	}

	/**
	 * @param 业务跳转ID
	 */
	public void setServiceJumpId(String serviceJumpId) {
		this.serviceJumpId = serviceJumpId;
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
	 * @return 客户经理柜员号
	 */
	public String getCustMngTellerNo() {
		return this.custMngTellerNo;
	}

	/**
	 * @param 客户经理柜员号
	 */
	public void setCustMngTellerNo(String custMngTellerNo) {
		this.custMngTellerNo = custMngTellerNo;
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
	 * @param mshopApiEsbMSHOPG012001304ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001304ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001304ReqEntityMap(mshopApiEsbMSHOPG012001304ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001304ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001304ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001304ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001304ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001304ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001304ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001304ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 业务跳转ID
        if (super.isNotEmpty(this.serviceJumpId)) {
            mshopApiEsbMSHOPG012001304ReqEntityMapBody.put("serviceJumpId", this.serviceJumpId);
        }
        // 法人机构
        if (super.isNotEmpty(this.artifOrg)) {
            mshopApiEsbMSHOPG012001304ReqEntityMapBody.put("artifOrg", this.artifOrg);
        }
        // 网点机构
        if (super.isNotEmpty(this.outletsOrg)) {
            mshopApiEsbMSHOPG012001304ReqEntityMapBody.put("outletsOrg", this.outletsOrg);
        }
        // 客户经理柜员号
        if (super.isNotEmpty(this.custMngTellerNo)) {
            mshopApiEsbMSHOPG012001304ReqEntityMapBody.put("custMngTellerNo", this.custMngTellerNo);
        }
        // 来源渠道
        if (super.isNotEmpty(this.ori)) {
            mshopApiEsbMSHOPG012001304ReqEntityMapBody.put("ori", this.ori);
        }
        mshopApiEsbMSHOPG012001304ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001304ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001304ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001304ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001304ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001304ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001304ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001304ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001304ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001304ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001304ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001304ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001304ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001304ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001304ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001304ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001304ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001304ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001304ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001304ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("nonceStr");
        // 业务跳转ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("serviceJumpId"))) {
            this.serviceJumpId = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("serviceJumpId");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("artifOrg");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("outletsOrg");
        }

        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("custMngTellerNo");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("ori");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001304ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001304ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("nonceStr");
        // 业务跳转ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("serviceJumpId"))) {
            this.serviceJumpId = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("serviceJumpId");
        }

        // 法人机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("artifOrg"))) {
            this.artifOrg = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("artifOrg");
        }

        // 网点机构
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("outletsOrg"))) {
            this.outletsOrg = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("outletsOrg");
        }

        // 客户经理柜员号
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("custMngTellerNo"))) {
            this.custMngTellerNo = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("custMngTellerNo");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001304ReqEntityMapBody.get("ori");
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
        if (super.isNotEmpty(this.serviceJumpId) && this.serviceJumpId.length() > 4) {
            super.setMessage("该请求参数serviceJumpId:[" + this.serviceJumpId + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.artifOrg) && this.artifOrg.length() > 6) {
            super.setMessage("该请求参数artifOrg:[" + this.artifOrg + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 6) {
            super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.custMngTellerNo) && this.custMngTellerNo.length() > 10) {
            super.setMessage("该请求参数custMngTellerNo:[" + this.custMngTellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori) && this.ori.length() > 10) {
            super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
