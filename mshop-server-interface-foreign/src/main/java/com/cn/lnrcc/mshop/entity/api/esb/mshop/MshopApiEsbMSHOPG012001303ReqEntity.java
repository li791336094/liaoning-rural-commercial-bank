package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001303-营销二维码类别列表获取V1.1.xlsx
 */
public class MshopApiEsbMSHOPG012001303ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 类别ID */
    private String typeId = null;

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
	 * @return 类别ID
	 */
	public String getTypeId() {
		return this.typeId;
	}

	/**
	 * @param 类别ID
	 */
	public void setTypeId(String typeId) {
		this.typeId = typeId;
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
	 * @param mshopApiEsbMSHOPG012001303ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001303ReqEntity(Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001303ReqEntityMap(mshopApiEsbMSHOPG012001303ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001303ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPG012001303ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001303ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001303ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001303ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001303ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPG012001303ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 类别ID
        if (super.isNotEmpty(this.typeId)) {
            mshopApiEsbMSHOPG012001303ReqEntityMapBody.put("typeId", this.typeId);
        }
        // 来源渠道
        if (super.isNotEmpty(this.ori)) {
            mshopApiEsbMSHOPG012001303ReqEntityMapBody.put("ori", this.ori);
        }
        mshopApiEsbMSHOPG012001303ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001303ReqEntityMap.put("Body", mshopApiEsbMSHOPG012001303ReqEntityMapBody);
		return mshopApiEsbMSHOPG012001303ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001303ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001303ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001303ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001303ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001303ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001303ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001303ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001303ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001303ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001303ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001303ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001303ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001303ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001303ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001303ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPG012001303ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("nonceStr");
        // 类别ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("typeId"))) {
            this.typeId = (String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("typeId");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("ori");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001303ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001303ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("nonceStr");
        // 类别ID
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("typeId"))) {
            this.typeId = (String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("typeId");
        }

        // 来源渠道
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("ori"))) {
            this.ori = (String) mshopApiEsbMSHOPG012001303ReqEntityMapBody.get("ori");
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
        if (super.isNotEmpty(this.typeId) && this.typeId.length() > 1) {
            super.setMessage("该请求参数typeId:[" + this.typeId + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori) && this.ori.length() > 10) {
            super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
