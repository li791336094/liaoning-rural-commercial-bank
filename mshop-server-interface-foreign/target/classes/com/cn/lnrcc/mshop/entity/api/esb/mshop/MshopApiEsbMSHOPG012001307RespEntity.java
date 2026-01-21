package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索放弃--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001307-营销线索放弃V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001307RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001307RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001307RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001307RespEntityMap(mshopApiEsbMSHOPG012001307RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001307RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001307RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001307RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001307RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001307RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001307RespEntityMapAppHead);
        }
        mshopApiEsbMSHOPG012001307RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001307RespEntityMap.put("Body", mshopApiEsbMSHOPG012001307RespEntityMapBody);
		return mshopApiEsbMSHOPG012001307RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001307RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001307RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001307RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001307RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001307RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001307RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001307RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001307RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001307RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001307RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001307RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001307RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001307RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001307RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001307RespEntityMapAppHead);
        }
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001307RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001307RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001307RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001307RespEntityMapBody.get(super.getRespMsg()));
	}

}
