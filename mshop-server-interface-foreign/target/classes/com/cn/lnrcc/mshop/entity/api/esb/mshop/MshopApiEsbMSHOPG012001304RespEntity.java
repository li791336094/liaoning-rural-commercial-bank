package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001304ProductListRespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001304-指定类别产品列表获取V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001304RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--产品列表--应答--实体 */
    private List<MshopApiEsbMSHOPG012001304ProductListRespEntity> lstMshopApiEsbMSHOPG012001304ProductListRespEntity = new ArrayList<MshopApiEsbMSHOPG012001304ProductListRespEntity>();

	/**
	 * @return 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--产品列表--应答--实体
	 */
	public List<MshopApiEsbMSHOPG012001304ProductListRespEntity> getLstMshopApiEsbMSHOPG012001304ProductListRespEntity() {
		return this.lstMshopApiEsbMSHOPG012001304ProductListRespEntity;
	}

	/**
	 * @param 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--产品列表--应答--实体
	 */
	public void setLstMshopApiEsbMSHOPG012001304ProductListRespEntity(List<MshopApiEsbMSHOPG012001304ProductListRespEntity> lstMshopApiEsbMSHOPG012001304ProductListRespEntity) {
		this.lstMshopApiEsbMSHOPG012001304ProductListRespEntity = lstMshopApiEsbMSHOPG012001304ProductListRespEntity;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001304RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001304RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001304RespEntityMap(mshopApiEsbMSHOPG012001304RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001304RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001304RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001304RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001304RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001304RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001304RespEntityMapAppHead);
        }
        // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--产品列表--应答--实体
        if (super.isNotEmpty(this.lstMshopApiEsbMSHOPG012001304ProductListRespEntity) && this.lstMshopApiEsbMSHOPG012001304ProductListRespEntity.size() > 0) {
            List<Map<String, Object>> productList = new ArrayList<Map<String, Object>>();
            for (MshopApiEsbMSHOPG012001304ProductListRespEntity mshopApiEsbMSHOPG012001304ProductListRespEntity : this.lstMshopApiEsbMSHOPG012001304ProductListRespEntity) {
                productList.add(mshopApiEsbMSHOPG012001304ProductListRespEntity.getMshopApiEsbMSHOPG012001304ProductListRespEntityMap());
            }
             mshopApiEsbMSHOPG012001304RespEntityMapBody.put("productList", productList);
        }
        mshopApiEsbMSHOPG012001304RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001304RespEntityMap.put("Body", mshopApiEsbMSHOPG012001304RespEntityMapBody);
		return mshopApiEsbMSHOPG012001304RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001304RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001304RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001304RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001304RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001304RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001304RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001304RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001304RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001304RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001304RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001304RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001304RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001304RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001304RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001304RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001304RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001304RespEntityMapAppHead);
        }
        // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--产品列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304RespEntityMapBody.get("productList"))) {
            List<Map<String, Object>> productList = (List<Map<String, Object>>) mshopApiEsbMSHOPG012001304RespEntityMapBody.get("productList");
            List<MshopApiEsbMSHOPG012001304ProductListRespEntity> lstMshopApiEsbMSHOPG012001304ProductListRespEntity = new ArrayList<MshopApiEsbMSHOPG012001304ProductListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPG012001304ProductListRespEntityMap: productList) {
                MshopApiEsbMSHOPG012001304ProductListRespEntity mshopApiEsbMSHOPG012001304ProductListRespEntity = new MshopApiEsbMSHOPG012001304ProductListRespEntity();
                mshopApiEsbMSHOPG012001304ProductListRespEntity.setMshopApiEsbMSHOPG012001304ProductListRespEntityMap(lstMshopApiEsbMSHOPG012001304ProductListRespEntityMap);
                lstMshopApiEsbMSHOPG012001304ProductListRespEntity.add(mshopApiEsbMSHOPG012001304ProductListRespEntity);
            }
            this.lstMshopApiEsbMSHOPG012001304ProductListRespEntity = lstMshopApiEsbMSHOPG012001304ProductListRespEntity;
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001304RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001304RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001304RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001304RespEntityMapBody.get(super.getRespMsg()));
        // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--产品列表--应答--实体
        if (super.isNotEmpty(mshopApiEsbMSHOPG012001304RespEntityMapBody.get("productList"))) {
            List<Map<String, Object>> productList = (List<Map<String, Object>>) mshopApiEsbMSHOPG012001304RespEntityMapBody.get("productList");
            List<MshopApiEsbMSHOPG012001304ProductListRespEntity> lstMshopApiEsbMSHOPG012001304ProductListRespEntity = new ArrayList<MshopApiEsbMSHOPG012001304ProductListRespEntity>();
            for (Map<String, Object> lstMshopApiEsbMSHOPG012001304ProductListRespEntityMap: productList) {
                MshopApiEsbMSHOPG012001304ProductListRespEntity mshopApiEsbMSHOPG012001304ProductListRespEntity = new MshopApiEsbMSHOPG012001304ProductListRespEntity();
                mshopApiEsbMSHOPG012001304ProductListRespEntity.setMshopApiEsbMSHOPG012001304ProductListRespEntityMap(lstMshopApiEsbMSHOPG012001304ProductListRespEntityMap);
                lstMshopApiEsbMSHOPG012001304ProductListRespEntity.add(mshopApiEsbMSHOPG012001304ProductListRespEntity);
            }
            this.lstMshopApiEsbMSHOPG012001304ProductListRespEntity = lstMshopApiEsbMSHOPG012001304ProductListRespEntity;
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
