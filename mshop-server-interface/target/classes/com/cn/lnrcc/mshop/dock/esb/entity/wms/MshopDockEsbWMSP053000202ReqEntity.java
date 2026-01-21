package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000202-理财产品详细信息查询V2.1.xlsx
 */
public class MshopDockEsbWMSP053000202ReqEntity extends MshopDockEsbWMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String PRODID = null;

    /** 客户号 */
    private String CUSNUM = null;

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
	 * @return 客户号
	 */
	public String getCUSNUM() {
		return this.CUSNUM;
	}

	/**
	 * @param 客户号
	 */
	public void setCUSNUM(String CUSNUM) {
		this.CUSNUM = CUSNUM;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000202ReqEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000202ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000202ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000202ReqEntityMapAppHead = super.getMshopDockEsbWMSCommonReqEntityMap();
        if (mshopDockEsbWMSP053000202ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000202ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000202ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbWMSP053000202ReqEntityMapBody.put("AppHead", mshopDockEsbWMSP053000202ReqEntityMapAppHead);
        }
        // 产品代码
        mshopDockEsbWMSP053000202ReqEntityMapBody.put("PRODID", this.PRODID);
        // 客户号
        mshopDockEsbWMSP053000202ReqEntityMapBody.put("CUSNUM", this.CUSNUM);
        mshopDockEsbWMSP053000202ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMSP053000202ReqEntityMap.put("Body", mshopDockEsbWMSP053000202ReqEntityMapBody);
		return mshopDockEsbWMSP053000202ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000202ReqEntityMap(Map<String, Object> mshopDockEsbWMSP053000202ReqEntityMap) {

        Map<String, Object> mshopDockEsbWMSP053000202ReqEntityMapHead = (Map<String, Object>) mshopDockEsbWMSP053000202ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMSP053000202ReqEntityMapBody = (Map<String, Object>) mshopDockEsbWMSP053000202ReqEntityMap.get("Body");
        if (mshopDockEsbWMSP053000202ReqEntityMapHead != null
        		&& !mshopDockEsbWMSP053000202ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbWMSP053000202ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMSP053000202ReqEntityMapHead);
        }
        if (mshopDockEsbWMSP053000202ReqEntityMapBody == null
        		|| mshopDockEsbWMSP053000202ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbWMSP053000202ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMSP053000202ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMSP053000202ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbWMSP053000202ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000202ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000202ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMSCommonReqEntityMap(mshopDockEsbWMSP053000202ReqEntityMapAppHead);
        }
        // 产品代码
        this.PRODID = (String) mshopDockEsbWMSP053000202ReqEntityMapBody.get("PRODID");
        // 客户号
        this.CUSNUM = (String) mshopDockEsbWMSP053000202ReqEntityMapBody.get("CUSNUM");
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
        if (super.isEmpty(this.CUSNUM)) {
            super.setMessage("该请求参数CUSNUM为空！");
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
        if (super.isNotEmpty(this.CUSNUM) && this.CUSNUM.length() > 20) {
            super.setMessage("该请求参数CUSNUM:[" + this.CUSNUM + "]超过规定最大长度（20位）！");
            return false;
        }
		return true;
	}

}
