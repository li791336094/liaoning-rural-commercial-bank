package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000203-理财产品净值查询V1.0.xlsx
 */
public class MshopDockEsbWMSP053000203ReqEntity extends MshopDockEsbWMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String PRODID = null;

    /** 查询开始日期 */
    private String STARTDATE = null;

    /** 查询结束日期 */
    private String ENDDATE = null;

	/**
	 * @return 产品代码
	 */
	public String getPRODID() {
		return this.PRODID;
	}

	/**
	 * @param 产品代码
	 */
	public void setPRODID(String PRODID) {
		this.PRODID = PRODID;
	}

	/**
	 * @return 查询开始日期
	 */
	public String getSTARTDATE() {
		return this.STARTDATE;
	}

	/**
	 * @param 查询开始日期
	 */
	public void setSTARTDATE(String STARTDATE) {
		this.STARTDATE = STARTDATE;
	}

	/**
	 * @return 查询结束日期
	 */
	public String getENDDATE() {
		return this.ENDDATE;
	}

	/**
	 * @param 查询结束日期
	 */
	public void setENDDATE(String ENDDATE) {
		this.ENDDATE = ENDDATE;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000203ReqEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000203ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000203ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000203ReqEntityMapAppHead = super.getMshopDockEsbWMSCommonReqEntityMap();
        if (mshopDockEsbWMSP053000203ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000203ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000203ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbWMSP053000203ReqEntityMapBody.put("AppHead", mshopDockEsbWMSP053000203ReqEntityMapAppHead);
        }
        // 产品代码
        mshopDockEsbWMSP053000203ReqEntityMapBody.put("PRODID", this.PRODID);
        // 查询开始日期
        if (super.isNotEmpty(this.STARTDATE)) {
            mshopDockEsbWMSP053000203ReqEntityMapBody.put("STARTDATE", this.STARTDATE);
        }
        // 查询结束日期
        if (super.isNotEmpty(this.ENDDATE)) {
            mshopDockEsbWMSP053000203ReqEntityMapBody.put("ENDDATE", this.ENDDATE);
        }
        mshopDockEsbWMSP053000203ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMSP053000203ReqEntityMap.put("Body", mshopDockEsbWMSP053000203ReqEntityMapBody);
		return mshopDockEsbWMSP053000203ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000203ReqEntityMap(Map<String, Object> mshopDockEsbWMSP053000203ReqEntityMap) {

        Map<String, Object> mshopDockEsbWMSP053000203ReqEntityMapHead = (Map<String, Object>) mshopDockEsbWMSP053000203ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMSP053000203ReqEntityMapBody = (Map<String, Object>) mshopDockEsbWMSP053000203ReqEntityMap.get("Body");
        if (mshopDockEsbWMSP053000203ReqEntityMapHead != null
        		&& !mshopDockEsbWMSP053000203ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbWMSP053000203ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMSP053000203ReqEntityMapHead);
        }
        if (mshopDockEsbWMSP053000203ReqEntityMapBody == null
        		|| mshopDockEsbWMSP053000203ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbWMSP053000203ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMSP053000203ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMSP053000203ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbWMSP053000203ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000203ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000203ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMSCommonReqEntityMap(mshopDockEsbWMSP053000203ReqEntityMapAppHead);
        }
        // 产品代码
        this.PRODID = (String) mshopDockEsbWMSP053000203ReqEntityMapBody.get("PRODID");
        // 查询开始日期
        if (super.isNotEmpty(mshopDockEsbWMSP053000203ReqEntityMapBody.get("STARTDATE"))) {
            this.STARTDATE = (String) mshopDockEsbWMSP053000203ReqEntityMapBody.get("STARTDATE");
        }

        // 查询结束日期
        if (super.isNotEmpty(mshopDockEsbWMSP053000203ReqEntityMapBody.get("ENDDATE"))) {
            this.ENDDATE = (String) mshopDockEsbWMSP053000203ReqEntityMapBody.get("ENDDATE");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.PRODID)) {
            super.setMessage("该请求参数PRODID为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.PRODID) && this.PRODID.length() > 20) {
            super.setMessage("该请求参数PRODID:[" + this.PRODID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.STARTDATE) && this.STARTDATE.length() > 10) {
            super.setMessage("该请求参数STARTDATE:[" + this.STARTDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ENDDATE) && this.ENDDATE.length() > 10) {
            super.setMessage("该请求参数ENDDATE:[" + this.ENDDATE + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
