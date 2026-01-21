package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001702ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001702-客户参与活动查询V1.2.xlsx
 */
public class MshopDockEsbPMSC023001702RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String total_count = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--循环体--应答--实体 */
    private List<MshopDockEsbPMSC023001702ListRespEntity> lstMshopDockEsbPMSC023001702ListRespEntity = new ArrayList<MshopDockEsbPMSC023001702ListRespEntity>();

	/**
	 * @return 总笔数
	 */
	public String getTotal_count() {
		return this.total_count;
	}

	/**
	 * @param 总笔数
	 */
	public void setTotal_count(String total_count) {
		this.total_count = total_count;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSC023001702ListRespEntity> getLstMshopDockEsbPMSC023001702ListRespEntity() {
		return this.lstMshopDockEsbPMSC023001702ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSC023001702ListRespEntity(List<MshopDockEsbPMSC023001702ListRespEntity> lstMshopDockEsbPMSC023001702ListRespEntity) {
		this.lstMshopDockEsbPMSC023001702ListRespEntity = lstMshopDockEsbPMSC023001702ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001702RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001702RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001702RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001702RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSC023001702RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001702RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001702RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001702RespEntityMapBody.put("AppHead", mshopDockEsbPMSC023001702RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSC023001702RespEntityMapBody.put("total_count", this.total_count);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSC023001702ListRespEntity) && this.lstMshopDockEsbPMSC023001702ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSC023001702ListRespEntity mshopDockEsbPMSC023001702ListRespEntity : this.lstMshopDockEsbPMSC023001702ListRespEntity) {
                list.add(mshopDockEsbPMSC023001702ListRespEntity.getMshopDockEsbPMSC023001702ListRespEntityMap());
            }
             mshopDockEsbPMSC023001702RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSC023001702RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001702RespEntityMap.put("Body", mshopDockEsbPMSC023001702RespEntityMapBody);
		return mshopDockEsbPMSC023001702RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001702RespEntityMap(Map<String, Object> mshopDockEsbPMSC023001702RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001702RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001702RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001702RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001702RespEntityMap.get("Body");
        if (mshopDockEsbPMSC023001702RespEntityMapHead != null
        		&& !mshopDockEsbPMSC023001702RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001702RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001702RespEntityMapHead);
        }
        if (mshopDockEsbPMSC023001702RespEntityMapBody == null
        		|| mshopDockEsbPMSC023001702RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001702RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001702RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001702RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001702RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001702RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001702RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSC023001702RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSC023001702RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSC023001702RespEntityMapBody.get("total_count");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSC023001702RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSC023001702RespEntityMapBody.get("list");
            List<MshopDockEsbPMSC023001702ListRespEntity> lstMshopDockEsbPMSC023001702ListRespEntity = new ArrayList<MshopDockEsbPMSC023001702ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSC023001702ListRespEntityMap: list) {
                MshopDockEsbPMSC023001702ListRespEntity mshopDockEsbPMSC023001702ListRespEntity = new MshopDockEsbPMSC023001702ListRespEntity();
                mshopDockEsbPMSC023001702ListRespEntity.setMshopDockEsbPMSC023001702ListRespEntityMap(lstMshopDockEsbPMSC023001702ListRespEntityMap);
                lstMshopDockEsbPMSC023001702ListRespEntity.add(mshopDockEsbPMSC023001702ListRespEntity);
            }
            this.lstMshopDockEsbPMSC023001702ListRespEntity = lstMshopDockEsbPMSC023001702ListRespEntity;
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
        if (super.isNotEmpty(this.total_count) && this.total_count.length() > 4) {
            super.setMessage("该请求参数total_count:[" + this.total_count + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
