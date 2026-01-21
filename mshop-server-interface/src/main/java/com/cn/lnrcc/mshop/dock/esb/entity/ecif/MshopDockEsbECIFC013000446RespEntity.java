package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446CustListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000446-客户UNIONID查询客户信息V1.0.xlsx
 */
public class MshopDockEsbECIFC013000446RespEntity extends MshopDockEsbECIFCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--循环体--应答--实体 */
    private List<MshopDockEsbECIFC013000446CustListRespEntity> lstMshopDockEsbECIFC013000446CustListRespEntity = new ArrayList<MshopDockEsbECIFC013000446CustListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--循环体--应答--实体
	 */
	public List<MshopDockEsbECIFC013000446CustListRespEntity> getLstMshopDockEsbECIFC013000446CustListRespEntity() {
		return this.lstMshopDockEsbECIFC013000446CustListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--循环体--应答--实体
	 */
	public void setLstMshopDockEsbECIFC013000446CustListRespEntity(List<MshopDockEsbECIFC013000446CustListRespEntity> lstMshopDockEsbECIFC013000446CustListRespEntity) {
		this.lstMshopDockEsbECIFC013000446CustListRespEntity = lstMshopDockEsbECIFC013000446CustListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000446RespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000446RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000446RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000446RespEntityMapAppHead = super.getMshopDockEsbECIFCommonRespEntityMap();
        if (mshopDockEsbECIFC013000446RespEntityMapAppHead != null) {
            mshopDockEsbECIFC013000446RespEntityMapBody.put("AppHead", mshopDockEsbECIFC013000446RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbECIFC013000446CustListRespEntity) && this.lstMshopDockEsbECIFC013000446CustListRespEntity.size() > 0) {
            List<Map<String, Object>> CustList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbECIFC013000446CustListRespEntity mshopDockEsbECIFC013000446CustListRespEntity : this.lstMshopDockEsbECIFC013000446CustListRespEntity) {
                CustList.add(mshopDockEsbECIFC013000446CustListRespEntity.getMshopDockEsbECIFC013000446CustListRespEntityMap());
            }
             mshopDockEsbECIFC013000446RespEntityMapBody.put("CustList", CustList);
        }
        mshopDockEsbECIFC013000446RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC013000446RespEntityMap.put("Body", mshopDockEsbECIFC013000446RespEntityMapBody);
		return mshopDockEsbECIFC013000446RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000446RespEntityMap(Map<String, Object> mshopDockEsbECIFC013000446RespEntityMap) {

        Map<String, Object> mshopDockEsbECIFC013000446RespEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC013000446RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC013000446RespEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC013000446RespEntityMap.get("Body");
        if (mshopDockEsbECIFC013000446RespEntityMapHead != null
        		&& !mshopDockEsbECIFC013000446RespEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC013000446RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC013000446RespEntityMapHead);
        }
        if (mshopDockEsbECIFC013000446RespEntityMapBody == null
        		|| mshopDockEsbECIFC013000446RespEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC013000446RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC013000446RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC013000446RespEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC013000446RespEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonRespEntityMap(mshopDockEsbECIFC013000446RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbECIFC013000446RespEntityMapBody.get("CustList"))) {
            List<Map<String, Object>> CustList = (List<Map<String, Object>>) mshopDockEsbECIFC013000446RespEntityMapBody.get("CustList");
            List<MshopDockEsbECIFC013000446CustListRespEntity> lstMshopDockEsbECIFC013000446CustListRespEntity = new ArrayList<MshopDockEsbECIFC013000446CustListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbECIFC013000446CustListRespEntityMap: CustList) {
                MshopDockEsbECIFC013000446CustListRespEntity mshopDockEsbECIFC013000446CustListRespEntity = new MshopDockEsbECIFC013000446CustListRespEntity();
                mshopDockEsbECIFC013000446CustListRespEntity.setMshopDockEsbECIFC013000446CustListRespEntityMap(lstMshopDockEsbECIFC013000446CustListRespEntityMap);
                lstMshopDockEsbECIFC013000446CustListRespEntity.add(mshopDockEsbECIFC013000446CustListRespEntity);
            }
            this.lstMshopDockEsbECIFC013000446CustListRespEntity = lstMshopDockEsbECIFC013000446CustListRespEntity;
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
