package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001703ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001703-客户持有权益查询V1.3.xlsx
 */
public class MshopDockEsbPMSC023001703RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String total_count = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--循环体--应答--实体 */
    private List<MshopDockEsbPMSC023001703ListRespEntity> lstMshopDockEsbPMSC023001703ListRespEntity = new ArrayList<MshopDockEsbPMSC023001703ListRespEntity>();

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
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSC023001703ListRespEntity> getLstMshopDockEsbPMSC023001703ListRespEntity() {
		return this.lstMshopDockEsbPMSC023001703ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSC023001703ListRespEntity(List<MshopDockEsbPMSC023001703ListRespEntity> lstMshopDockEsbPMSC023001703ListRespEntity) {
		this.lstMshopDockEsbPMSC023001703ListRespEntity = lstMshopDockEsbPMSC023001703ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001703RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001703RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001703RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001703RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSC023001703RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001703RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001703RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001703RespEntityMapBody.put("AppHead", mshopDockEsbPMSC023001703RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSC023001703RespEntityMapBody.put("total_count", this.total_count);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSC023001703ListRespEntity) && this.lstMshopDockEsbPMSC023001703ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSC023001703ListRespEntity mshopDockEsbPMSC023001703ListRespEntity : this.lstMshopDockEsbPMSC023001703ListRespEntity) {
                list.add(mshopDockEsbPMSC023001703ListRespEntity.getMshopDockEsbPMSC023001703ListRespEntityMap());
            }
             mshopDockEsbPMSC023001703RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSC023001703RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001703RespEntityMap.put("Body", mshopDockEsbPMSC023001703RespEntityMapBody);
		return mshopDockEsbPMSC023001703RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001703RespEntityMap(Map<String, Object> mshopDockEsbPMSC023001703RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001703RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001703RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001703RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001703RespEntityMap.get("Body");
        if (mshopDockEsbPMSC023001703RespEntityMapHead != null
        		&& !mshopDockEsbPMSC023001703RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001703RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001703RespEntityMapHead);
        }
        if (mshopDockEsbPMSC023001703RespEntityMapBody == null
        		|| mshopDockEsbPMSC023001703RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001703RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001703RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001703RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001703RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001703RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001703RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSC023001703RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSC023001703RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSC023001703RespEntityMapBody.get("total_count");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSC023001703RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSC023001703RespEntityMapBody.get("list");
            List<MshopDockEsbPMSC023001703ListRespEntity> lstMshopDockEsbPMSC023001703ListRespEntity = new ArrayList<MshopDockEsbPMSC023001703ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSC023001703ListRespEntityMap: list) {
                MshopDockEsbPMSC023001703ListRespEntity mshopDockEsbPMSC023001703ListRespEntity = new MshopDockEsbPMSC023001703ListRespEntity();
                mshopDockEsbPMSC023001703ListRespEntity.setMshopDockEsbPMSC023001703ListRespEntityMap(lstMshopDockEsbPMSC023001703ListRespEntityMap);
                lstMshopDockEsbPMSC023001703ListRespEntity.add(mshopDockEsbPMSC023001703ListRespEntity);
            }
            this.lstMshopDockEsbPMSC023001703ListRespEntity = lstMshopDockEsbPMSC023001703ListRespEntity;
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
