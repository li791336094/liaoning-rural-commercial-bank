package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000203-理财产品净值查询V1.0.xlsx
 */
public class MshopDockEsbWMSP053000203ListdataRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String PRODID = null;

    /** 单位净值 */
    private String NAVNUM = null;

    /** 净值日期 */
    private String NAVDATE = null;

    /** 累计净值 */
    private String NAVSUM = null;

    /** 有效标识 */
    private String EFFECTFLAG = null;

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
	 * @return 单位净值
	 */
	public String getNAVNUM() {
		return this.NAVNUM;
	}

	/**
	 * @param 单位净值
	 */
	public void setNAVNUM(String NAVNUM) {
		this.NAVNUM = NAVNUM;
	}

	/**
	 * @return 净值日期
	 */
	public String getNAVDATE() {
		return this.NAVDATE;
	}

	/**
	 * @param 净值日期
	 */
	public void setNAVDATE(String NAVDATE) {
		this.NAVDATE = NAVDATE;
	}

	/**
	 * @return 累计净值
	 */
	public String getNAVSUM() {
		return this.NAVSUM;
	}

	/**
	 * @param 累计净值
	 */
	public void setNAVSUM(String NAVSUM) {
		this.NAVSUM = NAVSUM;
	}

	/**
	 * @return 有效标识
	 */
	public String getEFFECTFLAG() {
		return this.EFFECTFLAG;
	}

	/**
	 * @param 有效标识
	 */
	public void setEFFECTFLAG(String EFFECTFLAG) {
		this.EFFECTFLAG = EFFECTFLAG;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000203ListdataRespEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000203ListdataRespEntityMap = new HashMap<String, Object>();
        // 产品代码
        mshopDockEsbWMSP053000203ListdataRespEntityMap.put("PRODID", this.PRODID);
        // 单位净值
        mshopDockEsbWMSP053000203ListdataRespEntityMap.put("NAVNUM", this.NAVNUM);
        // 净值日期
        mshopDockEsbWMSP053000203ListdataRespEntityMap.put("NAVDATE", this.NAVDATE);
        // 累计净值
        if (super.isNotEmpty(this.NAVSUM)) {
            mshopDockEsbWMSP053000203ListdataRespEntityMap.put("NAVSUM", this.NAVSUM);
        }
        // 有效标识
        if (super.isNotEmpty(this.EFFECTFLAG)) {
            mshopDockEsbWMSP053000203ListdataRespEntityMap.put("EFFECTFLAG", this.EFFECTFLAG);
        }
		return mshopDockEsbWMSP053000203ListdataRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000203ListdataRespEntityMap(Map<String, Object> mshopDockEsbWMSP053000203ListdataRespEntityMap) {

        // 产品代码
        this.PRODID = (String) mshopDockEsbWMSP053000203ListdataRespEntityMap.get("PRODID");
        // 单位净值
        this.NAVNUM = (String) mshopDockEsbWMSP053000203ListdataRespEntityMap.get("NAVNUM");
        // 净值日期
        this.NAVDATE = (String) mshopDockEsbWMSP053000203ListdataRespEntityMap.get("NAVDATE");
        // 累计净值
        if (super.isNotEmpty(mshopDockEsbWMSP053000203ListdataRespEntityMap.get("NAVSUM"))) {
            this.NAVSUM = (String) mshopDockEsbWMSP053000203ListdataRespEntityMap.get("NAVSUM");
        }

        // 有效标识
        if (super.isNotEmpty(mshopDockEsbWMSP053000203ListdataRespEntityMap.get("EFFECTFLAG"))) {
            this.EFFECTFLAG = (String) mshopDockEsbWMSP053000203ListdataRespEntityMap.get("EFFECTFLAG");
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
        if (super.isEmpty(this.NAVNUM)) {
            super.setMessage("该请求参数NAVNUM为空！");
            return false;
        }
        if (super.isEmpty(this.NAVDATE)) {
            super.setMessage("该请求参数NAVDATE为空！");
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
        if (super.isNotEmpty(this.NAVNUM) && this.NAVNUM.length() > 26) {
            super.setMessage("该请求参数NAVNUM:[" + this.NAVNUM + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.NAVDATE) && this.NAVDATE.length() > 10) {
            super.setMessage("该请求参数NAVDATE:[" + this.NAVDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.NAVSUM) && this.NAVSUM.length() > 26) {
            super.setMessage("该请求参数NAVSUM:[" + this.NAVSUM + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.EFFECTFLAG) && this.EFFECTFLAG.length() > 2) {
            super.setMessage("该请求参数EFFECTFLAG:[" + this.EFFECTFLAG + "]超过规定最大长度（2位）！");
            return false;
        }
		return true;
	}

}
