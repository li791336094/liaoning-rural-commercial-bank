package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001705ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001705-客户可持有权益查询V1.3.xlsx
 */
public class MshopDockEsbPMSC023001705RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String total_count = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--循环体--应答--实体 */
    private List<MshopDockEsbPMSC023001705ListRespEntity> lstMshopDockEsbPMSC023001705ListRespEntity = new ArrayList<MshopDockEsbPMSC023001705ListRespEntity>();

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
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSC023001705ListRespEntity> getLstMshopDockEsbPMSC023001705ListRespEntity() {
		return this.lstMshopDockEsbPMSC023001705ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSC023001705ListRespEntity(List<MshopDockEsbPMSC023001705ListRespEntity> lstMshopDockEsbPMSC023001705ListRespEntity) {
		this.lstMshopDockEsbPMSC023001705ListRespEntity = lstMshopDockEsbPMSC023001705ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001705RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001705RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001705RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001705RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSC023001705RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001705RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001705RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001705RespEntityMapBody.put("AppHead", mshopDockEsbPMSC023001705RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSC023001705RespEntityMapBody.put("total_count", this.total_count);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSC023001705ListRespEntity) && this.lstMshopDockEsbPMSC023001705ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSC023001705ListRespEntity mshopDockEsbPMSC023001705ListRespEntity : this.lstMshopDockEsbPMSC023001705ListRespEntity) {
                list.add(mshopDockEsbPMSC023001705ListRespEntity.getMshopDockEsbPMSC023001705ListRespEntityMap());
            }
             mshopDockEsbPMSC023001705RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSC023001705RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001705RespEntityMap.put("Body", mshopDockEsbPMSC023001705RespEntityMapBody);
		return mshopDockEsbPMSC023001705RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001705RespEntityMap(Map<String, Object> mshopDockEsbPMSC023001705RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001705RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001705RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001705RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001705RespEntityMap.get("Body");
        if (mshopDockEsbPMSC023001705RespEntityMapHead != null
        		&& !mshopDockEsbPMSC023001705RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001705RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001705RespEntityMapHead);
        }
        if (mshopDockEsbPMSC023001705RespEntityMapBody == null
        		|| mshopDockEsbPMSC023001705RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001705RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001705RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001705RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001705RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001705RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001705RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSC023001705RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSC023001705RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSC023001705RespEntityMapBody.get("total_count");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSC023001705RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSC023001705RespEntityMapBody.get("list");
            List<MshopDockEsbPMSC023001705ListRespEntity> lstMshopDockEsbPMSC023001705ListRespEntity = new ArrayList<MshopDockEsbPMSC023001705ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSC023001705ListRespEntityMap: list) {
                MshopDockEsbPMSC023001705ListRespEntity mshopDockEsbPMSC023001705ListRespEntity = new MshopDockEsbPMSC023001705ListRespEntity();
                mshopDockEsbPMSC023001705ListRespEntity.setMshopDockEsbPMSC023001705ListRespEntityMap(lstMshopDockEsbPMSC023001705ListRespEntityMap);
                lstMshopDockEsbPMSC023001705ListRespEntity.add(mshopDockEsbPMSC023001705ListRespEntity);
            }
            this.lstMshopDockEsbPMSC023001705ListRespEntity = lstMshopDockEsbPMSC023001705ListRespEntity;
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
        if (super.isNotEmpty(this.total_count) && this.total_count.length() > 12) {
            super.setMessage("该请求参数total_count:[" + this.total_count + "]超过规定最大长度（12位）！");
            return false;
        }
		return true;
	}

}
