package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索领用--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001305-营销线索领用V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001305RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001305RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001305RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001305RespEntityMap(mshopApiEsbMSHOPG012001305RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001305RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001305RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001305RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001305RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001305RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001305RespEntityMapAppHead);
        }
        mshopApiEsbMSHOPG012001305RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001305RespEntityMap.put("Body", mshopApiEsbMSHOPG012001305RespEntityMapBody);
		return mshopApiEsbMSHOPG012001305RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001305RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001305RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001305RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001305RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001305RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001305RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001305RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001305RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001305RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001305RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001305RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001305RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001305RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001305RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001305RespEntityMapAppHead);
        }
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001305RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001305RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001305RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001305RespEntityMapBody.get(super.getRespMsg()));
	}

}
