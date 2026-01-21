package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-XXXXXXXX01-营销平台产品交易统计V1.0.xlsx
 */
public class MshopDockEsbPMSXXXXXXXX01RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--循环体--应答--实体 */
    private List<MshopDockEsbPMSXXXXXXXX01ListRespEntity> lstMshopDockEsbPMSXXXXXXXX01ListRespEntity = new ArrayList<MshopDockEsbPMSXXXXXXXX01ListRespEntity>();

	/**
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSXXXXXXXX01ListRespEntity> getLstMshopDockEsbPMSXXXXXXXX01ListRespEntity() {
		return this.lstMshopDockEsbPMSXXXXXXXX01ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSXXXXXXXX01ListRespEntity(List<MshopDockEsbPMSXXXXXXXX01ListRespEntity> lstMshopDockEsbPMSXXXXXXXX01ListRespEntity) {
		this.lstMshopDockEsbPMSXXXXXXXX01ListRespEntity = lstMshopDockEsbPMSXXXXXXXX01ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSXXXXXXXX01RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSXXXXXXXX01RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSXXXXXXXX01RespEntityMapBody.put("AppHead", mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSXXXXXXXX01ListRespEntity) && this.lstMshopDockEsbPMSXXXXXXXX01ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSXXXXXXXX01ListRespEntity mshopDockEsbPMSXXXXXXXX01ListRespEntity : this.lstMshopDockEsbPMSXXXXXXXX01ListRespEntity) {
                list.add(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getMshopDockEsbPMSXXXXXXXX01ListRespEntityMap());
            }
             mshopDockEsbPMSXXXXXXXX01RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSXXXXXXXX01RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSXXXXXXXX01RespEntityMap.put("Body", mshopDockEsbPMSXXXXXXXX01RespEntityMapBody);
		return mshopDockEsbPMSXXXXXXXX01RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSXXXXXXXX01RespEntityMap(Map<String, Object> mshopDockEsbPMSXXXXXXXX01RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSXXXXXXXX01RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSXXXXXXXX01RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSXXXXXXXX01RespEntityMap.get("Body");
        if (mshopDockEsbPMSXXXXXXXX01RespEntityMapHead != null
        		&& !mshopDockEsbPMSXXXXXXXX01RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSXXXXXXXX01RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSXXXXXXXX01RespEntityMapHead);
        }
        if (mshopDockEsbPMSXXXXXXXX01RespEntityMapBody == null
        		|| mshopDockEsbPMSXXXXXXXX01RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSXXXXXXXX01RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSXXXXXXXX01RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSXXXXXXXX01RespEntityMapAppHead);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSXXXXXXXX01RespEntityMapBody.get("list");
            List<MshopDockEsbPMSXXXXXXXX01ListRespEntity> lstMshopDockEsbPMSXXXXXXXX01ListRespEntity = new ArrayList<MshopDockEsbPMSXXXXXXXX01ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSXXXXXXXX01ListRespEntityMap: list) {
                MshopDockEsbPMSXXXXXXXX01ListRespEntity mshopDockEsbPMSXXXXXXXX01ListRespEntity = new MshopDockEsbPMSXXXXXXXX01ListRespEntity();
                mshopDockEsbPMSXXXXXXXX01ListRespEntity.setMshopDockEsbPMSXXXXXXXX01ListRespEntityMap(lstMshopDockEsbPMSXXXXXXXX01ListRespEntityMap);
                lstMshopDockEsbPMSXXXXXXXX01ListRespEntity.add(mshopDockEsbPMSXXXXXXXX01ListRespEntity);
            }
            this.lstMshopDockEsbPMSXXXXXXXX01ListRespEntity = lstMshopDockEsbPMSXXXXXXXX01ListRespEntity;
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
