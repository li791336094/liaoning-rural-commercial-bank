package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索办理--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001306-营销线索办理V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001306RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001306RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001306RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001306RespEntityMap(mshopApiEsbMSHOPG012001306RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001306RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001306RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001306RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001306RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001306RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001306RespEntityMapAppHead);
        }
        mshopApiEsbMSHOPG012001306RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001306RespEntityMap.put("Body", mshopApiEsbMSHOPG012001306RespEntityMapBody);
		return mshopApiEsbMSHOPG012001306RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001306RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001306RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001306RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001306RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001306RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001306RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001306RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001306RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001306RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001306RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001306RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001306RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001306RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001306RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001306RespEntityMapAppHead);
        }
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001306RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001306RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001306RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001306RespEntityMapBody.get(super.getRespMsg()));
	}

}
