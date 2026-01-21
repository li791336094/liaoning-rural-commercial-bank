package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据客户要素信息获取url地址--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001313-根据客户要素信息获取url地址V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001313RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 原始Id */
    private String oriId = null;

    /** url跳转地址 */
    private String url = null;

	/**
	 * @return 原始Id
	 */
	public String getOriId() {
		return this.oriId;
	}

	/**
	 * @param 原始Id
	 */
	public void setOriId(String oriId) {
		this.oriId = oriId;
	}

	/**
	 * @return url跳转地址
	 */
	public String getUrl() {
		return this.url;
	}

	/**
	 * @param url跳转地址
	 */
	public void setUrl(String url) {
		this.url = url;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001313RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001313RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001313RespEntityMap(mshopApiEsbMSHOPG012001313RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001313RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001313RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001313RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001313RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001313RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001313RespEntityMapAppHead);
        }
        // 原始Id
        mshopApiEsbMSHOPG012001313RespEntityMapBody.put("oriId", this.oriId);
        // url跳转地址
        mshopApiEsbMSHOPG012001313RespEntityMapBody.put("url", this.url);
        mshopApiEsbMSHOPG012001313RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001313RespEntityMap.put("Body", mshopApiEsbMSHOPG012001313RespEntityMapBody);
		return mshopApiEsbMSHOPG012001313RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001313RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001313RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001313RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001313RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001313RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001313RespEntityMapAppHead);
        }
        // 原始Id
        mshopApiEsbMSHOPG012001313RespEntityMapBody.put("oriId", this.oriId);
        // url跳转地址
        mshopApiEsbMSHOPG012001313RespEntityMapBody.put("url", this.url);
		return mshopApiEsbMSHOPG012001313RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001313RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001313RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001313RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001313RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001313RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001313RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001313RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001313RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001313RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001313RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001313RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001313RespEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001313RespEntityMapAppHead);
        }
        // 原始Id
        this.oriId = (String) mshopApiEsbMSHOPG012001313RespEntityMapBody.get("oriId");
        // url跳转地址
        this.url = (String) mshopApiEsbMSHOPG012001313RespEntityMapBody.get("url");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001313RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001313RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001313RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001313RespEntityMapBody.get(super.getRespMsg()));
        // 原始Id
        this.oriId = (String) mshopApiEsbMSHOPG012001313RespEntityMapBody.get("oriId");
        // url跳转地址
        this.url = (String) mshopApiEsbMSHOPG012001313RespEntityMapBody.get("url");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.oriId)) {
            super.setMessage("该请求参数oriId为空！");
            return false;
        }
        if (super.isEmpty(this.url)) {
            super.setMessage("该请求参数url为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.oriId) && this.oriId.length() > 64) {
            super.setMessage("该请求参数oriId:[" + this.oriId + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.url) && this.url.length() > 128) {
            super.setMessage("该请求参数url:[" + this.url + "]超过规定最大长度（128位）！");
            return false;
        }
		return true;
	}

}
