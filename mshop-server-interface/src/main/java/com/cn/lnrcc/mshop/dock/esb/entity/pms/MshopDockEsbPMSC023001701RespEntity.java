package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001701ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001701-客户活动收益历史查询V1.2.xlsx
 */
public class MshopDockEsbPMSC023001701RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 总笔数 */
    private String total_count = null;

    /** 总金额 */
    private String total_amt = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--循环体--应答--实体 */
    private List<MshopDockEsbPMSC023001701ListRespEntity> lstMshopDockEsbPMSC023001701ListRespEntity = new ArrayList<MshopDockEsbPMSC023001701ListRespEntity>();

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
	 * @return 总金额
	 */
	public String getTotal_amt() {
		return this.total_amt;
	}

	/**
	 * @param 总金额
	 */
	public void setTotal_amt(String total_amt) {
		this.total_amt = total_amt;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSC023001701ListRespEntity> getLstMshopDockEsbPMSC023001701ListRespEntity() {
		return this.lstMshopDockEsbPMSC023001701ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSC023001701ListRespEntity(List<MshopDockEsbPMSC023001701ListRespEntity> lstMshopDockEsbPMSC023001701ListRespEntity) {
		this.lstMshopDockEsbPMSC023001701ListRespEntity = lstMshopDockEsbPMSC023001701ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001701RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001701RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001701RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001701RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSC023001701RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001701RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001701RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001701RespEntityMapBody.put("AppHead", mshopDockEsbPMSC023001701RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSC023001701RespEntityMapBody.put("total_count", this.total_count);
        }
        // 总金额
        if (super.isNotEmpty(this.total_amt)) {
            mshopDockEsbPMSC023001701RespEntityMapBody.put("total_amt", this.total_amt);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSC023001701ListRespEntity) && this.lstMshopDockEsbPMSC023001701ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSC023001701ListRespEntity mshopDockEsbPMSC023001701ListRespEntity : this.lstMshopDockEsbPMSC023001701ListRespEntity) {
                list.add(mshopDockEsbPMSC023001701ListRespEntity.getMshopDockEsbPMSC023001701ListRespEntityMap());
            }
             mshopDockEsbPMSC023001701RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSC023001701RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001701RespEntityMap.put("Body", mshopDockEsbPMSC023001701RespEntityMapBody);
		return mshopDockEsbPMSC023001701RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001701RespEntityMap(Map<String, Object> mshopDockEsbPMSC023001701RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001701RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001701RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001701RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001701RespEntityMap.get("Body");
        if (mshopDockEsbPMSC023001701RespEntityMapHead != null
        		&& !mshopDockEsbPMSC023001701RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001701RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001701RespEntityMapHead);
        }
        if (mshopDockEsbPMSC023001701RespEntityMapBody == null
        		|| mshopDockEsbPMSC023001701RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001701RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001701RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001701RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001701RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001701RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001701RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSC023001701RespEntityMapAppHead);
        }
        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSC023001701RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSC023001701RespEntityMapBody.get("total_count");
        }

        // 总金额
        if (super.isNotEmpty(mshopDockEsbPMSC023001701RespEntityMapBody.get("total_amt"))) {
            this.total_amt = (String) mshopDockEsbPMSC023001701RespEntityMapBody.get("total_amt");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSC023001701RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSC023001701RespEntityMapBody.get("list");
            List<MshopDockEsbPMSC023001701ListRespEntity> lstMshopDockEsbPMSC023001701ListRespEntity = new ArrayList<MshopDockEsbPMSC023001701ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSC023001701ListRespEntityMap: list) {
                MshopDockEsbPMSC023001701ListRespEntity mshopDockEsbPMSC023001701ListRespEntity = new MshopDockEsbPMSC023001701ListRespEntity();
                mshopDockEsbPMSC023001701ListRespEntity.setMshopDockEsbPMSC023001701ListRespEntityMap(lstMshopDockEsbPMSC023001701ListRespEntityMap);
                lstMshopDockEsbPMSC023001701ListRespEntity.add(mshopDockEsbPMSC023001701ListRespEntity);
            }
            this.lstMshopDockEsbPMSC023001701ListRespEntity = lstMshopDockEsbPMSC023001701ListRespEntity;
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
        if (super.isNotEmpty(this.total_amt) && this.total_amt.length() > 18) {
            super.setMessage("该请求参数total_amt:[" + this.total_amt + "]超过规定最大长度（18位）！");
            return false;
        }
		return true;
	}

}
