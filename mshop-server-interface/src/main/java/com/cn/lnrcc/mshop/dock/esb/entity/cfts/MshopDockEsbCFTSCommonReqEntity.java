package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅系统报文头--通用--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCFTSCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 会话ID */
    private String MMID = null;

    /** 会话日期 */
    private String MMDATE = null;

    /** 用户IP */
    private String USERIP = null;

    /** 用户MAC */
    private String USERMAC = null;

    /** 柜员号 */
    private String USERNUM = null;

    /** 机构号 */
    private String BRANHNO = null;

	/**
	 * @return 会话ID
	 */
	public String getMMID() {
		return this.MMID;
	}

	/**
	 * @param 会话ID
	 */
	public void setMMID(String MMID) {
		this.MMID = MMID;
	}

	/**
	 * @return 会话日期
	 */
	public String getMMDATE() {
		return this.MMDATE;
	}

	/**
	 * @param 会话日期
	 */
	public void setMMDATE(String MMDATE) {
		this.MMDATE = MMDATE;
	}

	/**
	 * @return 用户IP
	 */
	public String getUSERIP() {
		return this.USERIP;
	}

	/**
	 * @param 用户IP
	 */
	public void setUSERIP(String USERIP) {
		this.USERIP = USERIP;
	}

	/**
	 * @return 用户MAC
	 */
	public String getUSERMAC() {
		return this.USERMAC;
	}

	/**
	 * @param 用户MAC
	 */
	public void setUSERMAC(String USERMAC) {
		this.USERMAC = USERMAC;
	}

	/**
	 * @return 柜员号
	 */
	public String getUSERNUM() {
		return this.USERNUM;
	}

	/**
	 * @param 柜员号
	 */
	public void setUSERNUM(String USERNUM) {
		this.USERNUM = USERNUM;
	}

	/**
	 * @return 机构号
	 */
	public String getBRANHNO() {
		return this.BRANHNO;
	}

	/**
	 * @param 机构号
	 */
	public void setBRANHNO(String BRANHNO) {
		this.BRANHNO = BRANHNO;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSCommonReqEntityMap = new HashMap<String, Object>();
        // 会话ID
        if (super.isNotEmpty(this.MMID)) {
            mshopDockEsbCFTSCommonReqEntityMap.put("MMID", this.MMID);
        }
        // 会话日期
        if (super.isNotEmpty(this.MMDATE)) {
            mshopDockEsbCFTSCommonReqEntityMap.put("MMDATE", this.MMDATE);
        }
        // 用户IP
        if (super.isNotEmpty(this.USERIP)) {
            mshopDockEsbCFTSCommonReqEntityMap.put("USERIP", this.USERIP);
        }
        // 用户MAC
        if (super.isNotEmpty(this.USERMAC)) {
            mshopDockEsbCFTSCommonReqEntityMap.put("USERMAC", this.USERMAC);
        }
        // 柜员号
        if (super.isNotEmpty(this.USERNUM)) {
            mshopDockEsbCFTSCommonReqEntityMap.put("USERNUM", this.USERNUM);
        }
        // 机构号
        if (super.isNotEmpty(this.BRANHNO)) {
            mshopDockEsbCFTSCommonReqEntityMap.put("BRANHNO", this.BRANHNO);
        }
		return mshopDockEsbCFTSCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSCommonReqEntityMap(Map<String, Object> mshopDockEsbCFTSCommonReqEntityMap) {

        // 会话ID
        if (super.isNotEmpty(mshopDockEsbCFTSCommonReqEntityMap.get("MMID"))) {
            this.MMID = (String) mshopDockEsbCFTSCommonReqEntityMap.get("MMID");
        }

        // 会话日期
        if (super.isNotEmpty(mshopDockEsbCFTSCommonReqEntityMap.get("MMDATE"))) {
            this.MMDATE = (String) mshopDockEsbCFTSCommonReqEntityMap.get("MMDATE");
        }

        // 用户IP
        if (super.isNotEmpty(mshopDockEsbCFTSCommonReqEntityMap.get("USERIP"))) {
            this.USERIP = (String) mshopDockEsbCFTSCommonReqEntityMap.get("USERIP");
        }

        // 用户MAC
        if (super.isNotEmpty(mshopDockEsbCFTSCommonReqEntityMap.get("USERMAC"))) {
            this.USERMAC = (String) mshopDockEsbCFTSCommonReqEntityMap.get("USERMAC");
        }

        // 柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSCommonReqEntityMap.get("USERNUM"))) {
            this.USERNUM = (String) mshopDockEsbCFTSCommonReqEntityMap.get("USERNUM");
        }

        // 机构号
        if (super.isNotEmpty(mshopDockEsbCFTSCommonReqEntityMap.get("BRANHNO"))) {
            this.BRANHNO = (String) mshopDockEsbCFTSCommonReqEntityMap.get("BRANHNO");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSCommonReqEntity(MshopDockEsbCFTSCommonReqEntity mshopDockEsbCFTSCommonReqEntity) {

        // 会话ID
        this.MMID = mshopDockEsbCFTSCommonReqEntity.getMMID();

        // 会话日期
        this.MMDATE = mshopDockEsbCFTSCommonReqEntity.getMMDATE();

        // 用户IP
        this.USERIP = mshopDockEsbCFTSCommonReqEntity.getUSERIP();

        // 用户MAC
        this.USERMAC = mshopDockEsbCFTSCommonReqEntity.getUSERMAC();

        // 柜员号
        this.USERNUM = mshopDockEsbCFTSCommonReqEntity.getUSERNUM();

        // 机构号
        this.BRANHNO = mshopDockEsbCFTSCommonReqEntity.getBRANHNO();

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
        if (super.isNotEmpty(this.MMID) && this.MMID.length() > 40) {
            super.setMessage("该请求参数MMID:[" + this.MMID + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.MMDATE) && this.MMDATE.length() > 15) {
            super.setMessage("该请求参数MMDATE:[" + this.MMDATE + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.USERIP) && this.USERIP.length() > 20) {
            super.setMessage("该请求参数USERIP:[" + this.USERIP + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.USERMAC) && this.USERMAC.length() > 20) {
            super.setMessage("该请求参数USERMAC:[" + this.USERMAC + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.USERNUM) && this.USERNUM.length() > 10) {
            super.setMessage("该请求参数USERNUM:[" + this.USERNUM + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.BRANHNO) && this.BRANHNO.length() > 15) {
            super.setMessage("该请求参数BRANHNO:[" + this.BRANHNO + "]超过规定最大长度（15位）！");
            return false;
        }
		return true;
	}

}
