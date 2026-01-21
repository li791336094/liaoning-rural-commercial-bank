package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000423PhoneListRespEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000423-预留手机号使用个数查询V1.0.xlsx
 */
public class MshopDockEsbECIFC013000423RespEntity extends MshopDockEsbECIFCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--循环体--应答--实体 */
    private List<MshopDockEsbECIFC013000423PhoneListRespEntity> lstMshopDockEsbECIFC013000423PhoneListRespEntity = new ArrayList<MshopDockEsbECIFC013000423PhoneListRespEntity>();

	/**
	 * @return 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--循环体--应答--实体
	 */
	public List<MshopDockEsbECIFC013000423PhoneListRespEntity> getLstMshopDockEsbECIFC013000423PhoneListRespEntity() {
		return this.lstMshopDockEsbECIFC013000423PhoneListRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbECIFC013000423PhoneListRespEntity(List<MshopDockEsbECIFC013000423PhoneListRespEntity> lstMshopDockEsbECIFC013000423PhoneListRespEntity) {
		this.lstMshopDockEsbECIFC013000423PhoneListRespEntity = lstMshopDockEsbECIFC013000423PhoneListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000423RespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000423RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000423RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC013000423RespEntityMapAppHead = super.getMshopDockEsbECIFCommonRespEntityMap();
        if (mshopDockEsbECIFC013000423RespEntityMapAppHead != null) {
            mshopDockEsbECIFC013000423RespEntityMapBody.put("AppHead", mshopDockEsbECIFC013000423RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbECIFC013000423PhoneListRespEntity) && this.lstMshopDockEsbECIFC013000423PhoneListRespEntity.size() > 0) {
            List<Map<String, Object>> PhoneList = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbECIFC013000423PhoneListRespEntity mshopDockEsbECIFC013000423PhoneListRespEntity : this.lstMshopDockEsbECIFC013000423PhoneListRespEntity) {
                PhoneList.add(mshopDockEsbECIFC013000423PhoneListRespEntity.getMshopDockEsbECIFC013000423PhoneListRespEntityMap());
            }
             mshopDockEsbECIFC013000423RespEntityMapBody.put("PhoneList", PhoneList);
        }
        mshopDockEsbECIFC013000423RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC013000423RespEntityMap.put("Body", mshopDockEsbECIFC013000423RespEntityMapBody);
		return mshopDockEsbECIFC013000423RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000423RespEntityMap(Map<String, Object> mshopDockEsbECIFC013000423RespEntityMap) {

        Map<String, Object> mshopDockEsbECIFC013000423RespEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC013000423RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC013000423RespEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC013000423RespEntityMap.get("Body");
        if (mshopDockEsbECIFC013000423RespEntityMapHead != null
        		&& !mshopDockEsbECIFC013000423RespEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC013000423RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC013000423RespEntityMapHead);
        }
        if (mshopDockEsbECIFC013000423RespEntityMapBody == null
        		|| mshopDockEsbECIFC013000423RespEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC013000423RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC013000423RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC013000423RespEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC013000423RespEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonRespEntityMap(mshopDockEsbECIFC013000423RespEntityMapAppHead);
        }
        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbECIFC013000423RespEntityMapBody.get("PhoneList"))) {
            List<Map<String, Object>> PhoneList = (List<Map<String, Object>>) mshopDockEsbECIFC013000423RespEntityMapBody.get("PhoneList");
            List<MshopDockEsbECIFC013000423PhoneListRespEntity> lstMshopDockEsbECIFC013000423PhoneListRespEntity = new ArrayList<MshopDockEsbECIFC013000423PhoneListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbECIFC013000423PhoneListRespEntityMap: PhoneList) {
                MshopDockEsbECIFC013000423PhoneListRespEntity mshopDockEsbECIFC013000423PhoneListRespEntity = new MshopDockEsbECIFC013000423PhoneListRespEntity();
                mshopDockEsbECIFC013000423PhoneListRespEntity.setMshopDockEsbECIFC013000423PhoneListRespEntityMap(lstMshopDockEsbECIFC013000423PhoneListRespEntityMap);
                lstMshopDockEsbECIFC013000423PhoneListRespEntity.add(mshopDockEsbECIFC013000423PhoneListRespEntity);
            }
            this.lstMshopDockEsbECIFC013000423PhoneListRespEntity = lstMshopDockEsbECIFC013000423PhoneListRespEntity;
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
