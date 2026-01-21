package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--获取营销线索数--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001308-获取营销线索数V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001308RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总条数 */
    private String totalCount = null;

	/**
	 * @return 总条数
	 */
	public String getTotalCount() {
		return this.totalCount;
	}

	/**
	 * @param 总条数
	 */
	public void setTotalCount(String totalCount) {
		this.totalCount = totalCount;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001308RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001308RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001308RespEntityMap(mshopApiEsbMSHOPG012001308RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001308RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001308RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001308RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001308RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001308RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001308RespEntityMapAppHead);
        }
        // 总条数
        if (super.isNotEmpty(this.totalCount)) {
            mshopApiEsbMSHOPG012001308RespEntityMapBody.put("totalCount", this.totalCount);
        }
        mshopApiEsbMSHOPG012001308RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001308RespEntityMap.put("Body", mshopApiEsbMSHOPG012001308RespEntityMapBody);
		return mshopApiEsbMSHOPG012001308RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001308RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001308RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001308RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001308RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001308RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001308RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001308RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001308RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001308RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001308RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001308RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001308RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001308RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001308RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001308RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001308RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001308RespEntityMapAppHead);
        }
        // 总条数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308RespEntityMapBody.get("totalCount"))) {
            this.totalCount = (String) mshopApiEsbMSHOPG012001308RespEntityMapBody.get("totalCount");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001308RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001308RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001308RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001308RespEntityMapBody.get(super.getRespMsg()));
        // 总条数
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001308RespEntityMapBody.get("totalCount"))) {
            this.totalCount = (String) mshopApiEsbMSHOPG012001308RespEntityMapBody.get("totalCount");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.totalCount) && this.totalCount.length() > 10) {
            super.setMessage("该请求参数totalCount:[" + this.totalCount + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
