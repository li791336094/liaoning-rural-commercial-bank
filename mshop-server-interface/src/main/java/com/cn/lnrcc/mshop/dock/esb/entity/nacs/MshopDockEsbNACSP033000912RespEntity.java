package com.cn.lnrcc.mshop.dock.esb.entity.nacs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912RESULT_INFORespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P033000912-客户可签约账号列表查询V1.1.xlsx
 */
public class MshopDockEsbNACSP033000912RespEntity extends MshopDockEsbNACSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--结果信息--应答--实体 */
    private List<MshopDockEsbNACSP033000912RESULT_INFORespEntity> lstMshopDockEsbNACSP033000912RESULT_INFORespEntity = new ArrayList<MshopDockEsbNACSP033000912RESULT_INFORespEntity>();

	/**
	 * @return 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--结果信息--应答--实体
	 */
	public List<MshopDockEsbNACSP033000912RESULT_INFORespEntity> getLstMshopDockEsbNACSP033000912RESULT_INFORespEntity() {
		return this.lstMshopDockEsbNACSP033000912RESULT_INFORespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--结果信息--应答--实体
	 */
	public void setLstMshopDockEsbNACSP033000912RESULT_INFORespEntity(List<MshopDockEsbNACSP033000912RESULT_INFORespEntity> lstMshopDockEsbNACSP033000912RESULT_INFORespEntity) {
		this.lstMshopDockEsbNACSP033000912RESULT_INFORespEntity = lstMshopDockEsbNACSP033000912RESULT_INFORespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbNACSP033000912RespEntityMap() {

		Map<String, Object> mshopDockEsbNACSP033000912RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSP033000912RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSP033000912RespEntityMapAppHead = super.getMshopDockEsbNACSCommonRespEntityMap();
        if (mshopDockEsbNACSP033000912RespEntityMapAppHead != null
        		&& !mshopDockEsbNACSP033000912RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSP033000912RespEntityMapAppHead.size() > 0) {
            mshopDockEsbNACSP033000912RespEntityMapBody.put("AppHead", mshopDockEsbNACSP033000912RespEntityMapAppHead);
        }
        // 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--结果信息--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbNACSP033000912RESULT_INFORespEntity) && this.lstMshopDockEsbNACSP033000912RESULT_INFORespEntity.size() > 0) {
            List<Map<String, Object>> RESULT_INFO = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbNACSP033000912RESULT_INFORespEntity mshopDockEsbNACSP033000912RESULT_INFORespEntity : this.lstMshopDockEsbNACSP033000912RESULT_INFORespEntity) {
                RESULT_INFO.add(mshopDockEsbNACSP033000912RESULT_INFORespEntity.getMshopDockEsbNACSP033000912RESULT_INFORespEntityMap());
            }
             mshopDockEsbNACSP033000912RespEntityMapBody.put("RESULT_INFO", RESULT_INFO);
        }
        mshopDockEsbNACSP033000912RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbNACSP033000912RespEntityMap.put("Body", mshopDockEsbNACSP033000912RespEntityMapBody);
		return mshopDockEsbNACSP033000912RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbNACSP033000912RespEntityMap(Map<String, Object> mshopDockEsbNACSP033000912RespEntityMap) {

        Map<String, Object> mshopDockEsbNACSP033000912RespEntityMapHead = (Map<String, Object>) mshopDockEsbNACSP033000912RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbNACSP033000912RespEntityMapBody = (Map<String, Object>) mshopDockEsbNACSP033000912RespEntityMap.get("Body");
        if (mshopDockEsbNACSP033000912RespEntityMapHead != null
        		&& !mshopDockEsbNACSP033000912RespEntityMapHead.isEmpty()
        		&& mshopDockEsbNACSP033000912RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbNACSP033000912RespEntityMapHead);
        }
        if (mshopDockEsbNACSP033000912RespEntityMapBody == null
        		|| mshopDockEsbNACSP033000912RespEntityMapBody.isEmpty()
        		|| mshopDockEsbNACSP033000912RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbNACSP033000912RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbNACSP033000912RespEntityMapBody.get("AppHead");
        if (mshopDockEsbNACSP033000912RespEntityMapAppHead != null
        		&& !mshopDockEsbNACSP033000912RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSP033000912RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbNACSCommonRespEntityMap(mshopDockEsbNACSP033000912RespEntityMapAppHead);
        }
        // 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--结果信息--应答--实体
        if (super.isNotEmpty(mshopDockEsbNACSP033000912RespEntityMapBody.get("RESULT_INFO"))) {
            List<Map<String, Object>> RESULT_INFO = (List<Map<String, Object>>) mshopDockEsbNACSP033000912RespEntityMapBody.get("RESULT_INFO");
            List<MshopDockEsbNACSP033000912RESULT_INFORespEntity> lstMshopDockEsbNACSP033000912RESULT_INFORespEntity = new ArrayList<MshopDockEsbNACSP033000912RESULT_INFORespEntity>();
            for (Map<String, Object> lstMshopDockEsbNACSP033000912RESULT_INFORespEntityMap: RESULT_INFO) {
                MshopDockEsbNACSP033000912RESULT_INFORespEntity mshopDockEsbNACSP033000912RESULT_INFORespEntity = new MshopDockEsbNACSP033000912RESULT_INFORespEntity();
                mshopDockEsbNACSP033000912RESULT_INFORespEntity.setMshopDockEsbNACSP033000912RESULT_INFORespEntityMap(lstMshopDockEsbNACSP033000912RESULT_INFORespEntityMap);
                lstMshopDockEsbNACSP033000912RESULT_INFORespEntity.add(mshopDockEsbNACSP033000912RESULT_INFORespEntity);
            }
            this.lstMshopDockEsbNACSP033000912RESULT_INFORespEntity = lstMshopDockEsbNACSP033000912RESULT_INFORespEntity;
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
