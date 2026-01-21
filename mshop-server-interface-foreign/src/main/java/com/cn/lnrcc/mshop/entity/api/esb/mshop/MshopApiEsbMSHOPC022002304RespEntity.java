package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--客户自助排队管理--通知排队信息实时状态--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002304-通知排队信息实时状态V1.3.xlsx
 */
public class MshopApiEsbMSHOPC022002304RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPC022002304RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC022002304RespEntity(Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC022002304RespEntityMap(mshopApiEsbMSHOPC022002304RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC022002304RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPC022002304RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002304RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002304RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC022002304RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPC022002304RespEntityMapAppHead);
        }
        mshopApiEsbMSHOPC022002304RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC022002304RespEntityMap.put("Body", mshopApiEsbMSHOPC022002304RespEntityMapBody);
		return mshopApiEsbMSHOPC022002304RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002304RespEntityMap(Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC022002304RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC022002304RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPC022002304RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPC022002304RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002304RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC022002304RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPC022002304RespEntityMapBody == null
        		|| mshopApiEsbMSHOPC022002304RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC022002304RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC022002304RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC022002304RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002304RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002304RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPC022002304RespEntityMapAppHead);
        }
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002304RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC022002304RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC022002304RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC022002304RespEntityMapBody.get(super.getRespMsg()));
	}

}
