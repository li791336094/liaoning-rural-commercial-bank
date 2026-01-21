package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--用户申请--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001524-用户申请V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001524ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户名称 */
    private String ANOTHERNAME = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备编号 */
    private String DeviceNum = null;

    /** 用户唯一标识 */
    private String USERFLAG = null;

    /** 客户身份标识 */
    private String CONFERUNIID = null;

    /** 应用ID */
    private String APPID = null;

    /** 应用渠道 */
    private String APPLYCHANNELCODE = null;

	/**
	 * @return 客户名称
	 */
	public String getANOTHERNAME() {
		return this.ANOTHERNAME;
	}

	/**
	 * @param 客户名称
	 */
	public void setANOTHERNAME(String ANOTHERNAME) {
		this.ANOTHERNAME = ANOTHERNAME;
	}

	/**
	 * @return 设备类型
	 */
	public String getDeviceType() {
		return this.DeviceType;
	}

	/**
	 * @param 设备类型
	 */
	public void setDeviceType(String DeviceType) {
		this.DeviceType = DeviceType;
	}

	/**
	 * @return 设备编号
	 */
	public String getDeviceNum() {
		return this.DeviceNum;
	}

	/**
	 * @param 设备编号
	 */
	public void setDeviceNum(String DeviceNum) {
		this.DeviceNum = DeviceNum;
	}

	/**
	 * @return 用户唯一标识
	 */
	public String getUSERFLAG() {
		return this.USERFLAG;
	}

	/**
	 * @param 用户唯一标识
	 */
	public void setUSERFLAG(String USERFLAG) {
		this.USERFLAG = USERFLAG;
	}

	/**
	 * @return 客户身份标识
	 */
	public String getCONFERUNIID() {
		return this.CONFERUNIID;
	}

	/**
	 * @param 客户身份标识
	 */
	public void setCONFERUNIID(String CONFERUNIID) {
		this.CONFERUNIID = CONFERUNIID;
	}

	/**
	 * @return 应用ID
	 */
	public String getAPPID() {
		return this.APPID;
	}

	/**
	 * @param 应用ID
	 */
	public void setAPPID(String APPID) {
		this.APPID = APPID;
	}

	/**
	 * @return 应用渠道
	 */
	public String getAPPLYCHANNELCODE() {
		return this.APPLYCHANNELCODE;
	}

	/**
	 * @param 应用渠道
	 */
	public void setAPPLYCHANNELCODE(String APPLYCHANNELCODE) {
		this.APPLYCHANNELCODE = APPLYCHANNELCODE;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001524ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001524ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001524ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001524ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001524ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001524ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001524ReqEntityMapAppHead);
        }
        // 客户名称
        if (super.isNotEmpty(this.ANOTHERNAME)) {
            mshopDockEsbCFTSG012001524ReqEntityMapBody.put("ANOTHERNAME", this.ANOTHERNAME);
        }
        // 设备类型
        if (super.isNotEmpty(this.DeviceType)) {
            mshopDockEsbCFTSG012001524ReqEntityMapBody.put("DeviceType", this.DeviceType);
        }
        // 设备编号
        if (super.isNotEmpty(this.DeviceNum)) {
            mshopDockEsbCFTSG012001524ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        }
        // 用户唯一标识
        mshopDockEsbCFTSG012001524ReqEntityMapBody.put("USERFLAG", this.USERFLAG);
        // 客户身份标识
        if (super.isNotEmpty(this.CONFERUNIID)) {
            mshopDockEsbCFTSG012001524ReqEntityMapBody.put("CONFERUNIID", this.CONFERUNIID);
        }
        // 应用ID
        mshopDockEsbCFTSG012001524ReqEntityMapBody.put("APPID", this.APPID);
        // 应用渠道
        if (super.isNotEmpty(this.APPLYCHANNELCODE)) {
            mshopDockEsbCFTSG012001524ReqEntityMapBody.put("APPLYCHANNELCODE", this.APPLYCHANNELCODE);
        }
        mshopDockEsbCFTSG012001524ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001524ReqEntityMap.put("Body", mshopDockEsbCFTSG012001524ReqEntityMapBody);
		return mshopDockEsbCFTSG012001524ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001524ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001524ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001524ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001524ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001524ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001524ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001524ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001524ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001524ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001524ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001524ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001524ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001524ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001524ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001524ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001524ReqEntityMapAppHead);
        }
        // 客户名称
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524ReqEntityMapBody.get("ANOTHERNAME"))) {
            this.ANOTHERNAME = (String) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("ANOTHERNAME");
        }

        // 设备类型
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524ReqEntityMapBody.get("DeviceType"))) {
            this.DeviceType = (String) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("DeviceType");
        }

        // 设备编号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524ReqEntityMapBody.get("DeviceNum"))) {
            this.DeviceNum = (String) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("DeviceNum");
        }

        // 用户唯一标识
        this.USERFLAG = (String) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("USERFLAG");
        // 客户身份标识
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524ReqEntityMapBody.get("CONFERUNIID"))) {
            this.CONFERUNIID = (String) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("CONFERUNIID");
        }

        // 应用ID
        this.APPID = (String) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("APPID");
        // 应用渠道
        if (super.isNotEmpty(mshopDockEsbCFTSG012001524ReqEntityMapBody.get("APPLYCHANNELCODE"))) {
            this.APPLYCHANNELCODE = (String) mshopDockEsbCFTSG012001524ReqEntityMapBody.get("APPLYCHANNELCODE");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.USERFLAG)) {
            super.setMessage("该请求参数USERFLAG为空！");
            return false;
        }
        if (super.isEmpty(this.APPID)) {
            super.setMessage("该请求参数APPID为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.ANOTHERNAME) && this.ANOTHERNAME.length() > 20) {
            super.setMessage("该请求参数ANOTHERNAME:[" + this.ANOTHERNAME + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceType) && this.DeviceType.length() > 10) {
            super.setMessage("该请求参数DeviceType:[" + this.DeviceType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceNum) && this.DeviceNum.length() > 50) {
            super.setMessage("该请求参数DeviceNum:[" + this.DeviceNum + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.USERFLAG) && this.USERFLAG.length() > 20) {
            super.setMessage("该请求参数USERFLAG:[" + this.USERFLAG + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.CONFERUNIID) && this.CONFERUNIID.length() > 20) {
            super.setMessage("该请求参数CONFERUNIID:[" + this.CONFERUNIID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.APPID) && this.APPID.length() > 20) {
            super.setMessage("该请求参数APPID:[" + this.APPID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.APPLYCHANNELCODE) && this.APPLYCHANNELCODE.length() > 20) {
            super.setMessage("该请求参数APPLYCHANNELCODE:[" + this.APPLYCHANNELCODE + "]超过规定最大长度（20位）！");
            return false;
        }
		return true;
	}

}
