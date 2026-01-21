package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706ListRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001706-客户持仓查询(列表)V1.2.xlsx
 */
public class MshopDockEsbPMSC023001706RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 持有总金额 */
    private String total_amt = null;

    /** 总笔数 */
    private String total_count = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--循环体--应答--实体 */
    private List<MshopDockEsbPMSC023001706ListRespEntity> lstMshopDockEsbPMSC023001706ListRespEntity = new ArrayList<MshopDockEsbPMSC023001706ListRespEntity>();

	/**
	 * @return 持有总金额
	 */
	public String getTotal_amt() {
		return this.total_amt;
	}

	/**
	 * @param 持有总金额
	 */
	public void setTotal_amt(String total_amt) {
		this.total_amt = total_amt;
	}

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
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--循环体--应答--实体
	 */
	public List<MshopDockEsbPMSC023001706ListRespEntity> getLstMshopDockEsbPMSC023001706ListRespEntity() {
		return this.lstMshopDockEsbPMSC023001706ListRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--循环体--应答--实体
	 */
	public void setLstMshopDockEsbPMSC023001706ListRespEntity(List<MshopDockEsbPMSC023001706ListRespEntity> lstMshopDockEsbPMSC023001706ListRespEntity) {
		this.lstMshopDockEsbPMSC023001706ListRespEntity = lstMshopDockEsbPMSC023001706ListRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001706RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001706RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001706RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001706RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSC023001706RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001706RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001706RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001706RespEntityMapBody.put("AppHead", mshopDockEsbPMSC023001706RespEntityMapAppHead);
        }
        // 持有总金额
        if (super.isNotEmpty(this.total_amt)) {
            mshopDockEsbPMSC023001706RespEntityMapBody.put("total_amt", this.total_amt);
        }
        // 总笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSC023001706RespEntityMapBody.put("total_count", this.total_count);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSC023001706ListRespEntity) && this.lstMshopDockEsbPMSC023001706ListRespEntity.size() > 0) {
            List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSC023001706ListRespEntity mshopDockEsbPMSC023001706ListRespEntity : this.lstMshopDockEsbPMSC023001706ListRespEntity) {
                list.add(mshopDockEsbPMSC023001706ListRespEntity.getMshopDockEsbPMSC023001706ListRespEntityMap());
            }
             mshopDockEsbPMSC023001706RespEntityMapBody.put("list", list);
        }
        mshopDockEsbPMSC023001706RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001706RespEntityMap.put("Body", mshopDockEsbPMSC023001706RespEntityMapBody);
		return mshopDockEsbPMSC023001706RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001706RespEntityMap(Map<String, Object> mshopDockEsbPMSC023001706RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001706RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001706RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001706RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001706RespEntityMap.get("Body");
        if (mshopDockEsbPMSC023001706RespEntityMapHead != null
        		&& !mshopDockEsbPMSC023001706RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001706RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001706RespEntityMapHead);
        }
        if (mshopDockEsbPMSC023001706RespEntityMapBody == null
        		|| mshopDockEsbPMSC023001706RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001706RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001706RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001706RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001706RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001706RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001706RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSC023001706RespEntityMapAppHead);
        }
        // 持有总金额
        if (super.isNotEmpty(mshopDockEsbPMSC023001706RespEntityMapBody.get("total_amt"))) {
            this.total_amt = (String) mshopDockEsbPMSC023001706RespEntityMapBody.get("total_amt");
        }

        // 总笔数
        if (super.isNotEmpty(mshopDockEsbPMSC023001706RespEntityMapBody.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSC023001706RespEntityMapBody.get("total_count");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSC023001706RespEntityMapBody.get("list"))) {
            List<Map<String, Object>> list = (List<Map<String, Object>>) mshopDockEsbPMSC023001706RespEntityMapBody.get("list");
            List<MshopDockEsbPMSC023001706ListRespEntity> lstMshopDockEsbPMSC023001706ListRespEntity = new ArrayList<MshopDockEsbPMSC023001706ListRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSC023001706ListRespEntityMap: list) {
                MshopDockEsbPMSC023001706ListRespEntity mshopDockEsbPMSC023001706ListRespEntity = new MshopDockEsbPMSC023001706ListRespEntity();
                mshopDockEsbPMSC023001706ListRespEntity.setMshopDockEsbPMSC023001706ListRespEntityMap(lstMshopDockEsbPMSC023001706ListRespEntityMap);
                lstMshopDockEsbPMSC023001706ListRespEntity.add(mshopDockEsbPMSC023001706ListRespEntity);
            }
            this.lstMshopDockEsbPMSC023001706ListRespEntity = lstMshopDockEsbPMSC023001706ListRespEntity;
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
        if (super.isNotEmpty(this.total_amt) && this.total_amt.length() > 18) {
            super.setMessage("该请求参数total_amt:[" + this.total_amt + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.total_count) && this.total_count.length() > 4) {
            super.setMessage("该请求参数total_count:[" + this.total_count + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
