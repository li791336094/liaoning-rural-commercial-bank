package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用客户信息管理--客户自定义标签修改--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C012000426-客户自定义标签修改V1.0.xlsx
 */
public class MshopApiEsbMSHOPC012000426RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPC012000426RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC012000426RespEntity(Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC012000426RespEntityMap(mshopApiEsbMSHOPC012000426RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC012000426RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPC012000426RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC012000426RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC012000426RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC012000426RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPC012000426RespEntityMapAppHead);
        }
        mshopApiEsbMSHOPC012000426RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC012000426RespEntityMap.put("Body", mshopApiEsbMSHOPC012000426RespEntityMapBody);
		return mshopApiEsbMSHOPC012000426RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC012000426RespEntityMap(Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC012000426RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC012000426RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPC012000426RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPC012000426RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC012000426RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC012000426RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPC012000426RespEntityMapBody == null
        		|| mshopApiEsbMSHOPC012000426RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC012000426RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC012000426RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC012000426RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC012000426RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC012000426RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPC012000426RespEntityMapAppHead);
        }
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC012000426RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC012000426RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC012000426RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC012000426RespEntityMapBody.get(super.getRespMsg()));
	}

}
