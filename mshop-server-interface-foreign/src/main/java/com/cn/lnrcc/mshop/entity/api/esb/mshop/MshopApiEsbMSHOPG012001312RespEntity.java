package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据客户要素信息获取token--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001312-根据客户要素信息获取tokenV1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001312RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 原始id信息 */
    private String oriId = null;

	/** 跳转地址 */
    private String url = null;



	public String getUrl() {
		return url;
	}

	public String getOriId() {
		return oriId;
	}

	public void setOriId(String oriId) {
		this.oriId = oriId;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001312RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001312RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001312RespEntityMap(mshopApiEsbMSHOPG012001312RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001312RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMapBody = new HashMap<String, Object>();
//        Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
//        if (mshopApiEsbMSHOPG012001312RespEntityMapAppHead != null) {
//            mshopApiEsbMSHOPG012001312RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001312RespEntityMapAppHead);
//        }
        // token信息
        mshopApiEsbMSHOPG012001312RespEntityMapBody.put("oriId", this.oriId);
        mshopApiEsbMSHOPG012001312RespEntityMapBody.put("url", this.url);
        mshopApiEsbMSHOPG012001312RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001312RespEntityMap.put("Body", mshopApiEsbMSHOPG012001312RespEntityMapBody);
		return mshopApiEsbMSHOPG012001312RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001312RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001312RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001312RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001312RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001312RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001312RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001312RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001312RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001312RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001312RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001312RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001312RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001312RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001312RespEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001312RespEntityMapAppHead);
        }
        this.oriId = (String) mshopApiEsbMSHOPG012001312RespEntityMapBody.get("oriId");
        this.url = (String) mshopApiEsbMSHOPG012001312RespEntityMapBody.get("url");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001312RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001312RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001312RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001312RespEntityMapBody.get(super.getRespMsg()));
        // token信息
		this.oriId = (String) mshopApiEsbMSHOPG012001312RespEntityMapBody.get("oriId");
		this.url = (String) mshopApiEsbMSHOPG012001312RespEntityMapBody.get("url");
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
            super.setMessage("该请求参数oriId:[" + this.oriId + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
