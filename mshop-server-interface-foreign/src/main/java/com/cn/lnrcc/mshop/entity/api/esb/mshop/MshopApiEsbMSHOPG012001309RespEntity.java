package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--小程序埋点数据上传--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001309-小程序埋点数据上传V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001309RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001309RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001309RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001309RespEntityMap(mshopApiEsbMSHOPG012001309RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001309RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001309RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001309RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001309RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001309RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001309RespEntityMapAppHead);
        }
        mshopApiEsbMSHOPG012001309RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001309RespEntityMap.put("Body", mshopApiEsbMSHOPG012001309RespEntityMapBody);
		return mshopApiEsbMSHOPG012001309RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001309RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001309RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001309RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001309RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001309RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001309RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001309RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001309RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001309RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001309RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001309RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001309RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001309RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001309RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001309RespEntityMapAppHead);
        }
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001309RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001309RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001309RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001309RespEntityMapBody.get(super.getRespMsg()));
	}

}
