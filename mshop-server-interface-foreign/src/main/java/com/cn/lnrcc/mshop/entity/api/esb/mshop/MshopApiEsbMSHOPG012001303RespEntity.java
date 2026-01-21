package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001303-营销二维码类别列表获取V1.1.xlsx
 */
public class MshopApiEsbMSHOPG012001303RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--营销二维码类别列表--应答--实体 */
    private List<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity> lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = new ArrayList<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity>();

	/**
	 * @return 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--营销二维码类别列表--应答--实体
	 */
	public List<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity> getLstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity() {
		return this.lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity;
	}

	/**
	 * @param 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--营销二维码类别列表--应答--实体
	 */
	public void setLstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity(List<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity> lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity) {
		this.lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001303RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001303RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001303RespEntityMap(mshopApiEsbMSHOPG012001303RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001303RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001303RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001303RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001303RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001303RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001303RespEntityMapAppHead);
        }
        // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--营销二维码类别列表--应答--实体
        if (super.isNotEmpty(this.lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity) && this.lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.size() > 0) {
            List<Map<String, Object>> marketQRCodeTypeList = new ArrayList<Map<String, Object>>();
            for (MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity : this.lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity) {
                marketQRCodeTypeList.add(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.getMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap());
            }
             mshopApiEsbMSHOPG012001303RespEntityMapBody.put("marketQRCodeTypeList", marketQRCodeTypeList);
        }
        mshopApiEsbMSHOPG012001303RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001303RespEntityMap.put("Body", mshopApiEsbMSHOPG012001303RespEntityMapBody);
		return mshopApiEsbMSHOPG012001303RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001303RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001303RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001303RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001303RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001303RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001303RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001303RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001303RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001303RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001303RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001303RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001303RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001303RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001303RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001303RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001303RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001303RespEntityMapAppHead);
        }
        // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--营销二维码类别列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303RespEntityMapBody.get("marketQRCodeTypeList"))) {
            List<Map<String, Object>> marketQRCodeTypeList = (List<Map<String, Object>>) mshopApiEsbMSHOPG012001303RespEntityMapBody.get("marketQRCodeTypeList");
            List<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity> lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = new ArrayList<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap: marketQRCodeTypeList) {
                MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = new MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity();
                mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.setMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap(lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap);
                lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.add(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity);
            }
            this.lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity;
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001303RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001303RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001303RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001303RespEntityMapBody.get(super.getRespMsg()));
        // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--营销二维码类别列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001303RespEntityMapBody.get("marketQRCodeTypeList"))) {
            List<Map<String, Object>> marketQRCodeTypeList = (List<Map<String, Object>>) mshopApiEsbMSHOPG012001303RespEntityMapBody.get("marketQRCodeTypeList");
            List<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity> lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = new ArrayList<MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap: marketQRCodeTypeList) {
                MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = new MshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity();
                mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.setMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap(lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntityMap);
                lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity.add(mshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity);
            }
            this.lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity = lstMshopApiEsbMSHOPG012001303MarketQRCodeTypeListRespEntity;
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
		return true;
	}

}
