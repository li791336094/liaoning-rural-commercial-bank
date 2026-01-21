package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001515BusiListReqEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001515-业务信息选择确认V1.3.xlsx
 */
public class MshopDockEsbCFTSG012001515ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 信息是否有误 */
    private String IsSuccess = null;

    /** 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表业务字段容器--请求--实体 */
    private List<MshopDockEsbCFTSG012001515BusiListReqEntity> BusiList = new ArrayList<MshopDockEsbCFTSG012001515BusiListReqEntity>();

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 信息是否有误
	 */
	public String getIsSuccess() {
		return this.IsSuccess;
	}

	/**
	 * @param 信息是否有误
	 */
	public void setIsSuccess(String IsSuccess) {
		this.IsSuccess = IsSuccess;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表业务字段容器--请求--实体
	 */
	public List<MshopDockEsbCFTSG012001515BusiListReqEntity> getBusiList() {
		return this.BusiList;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表业务字段容器--请求--实体
	 */
	public void setBusiList(List<MshopDockEsbCFTSG012001515BusiListReqEntity> busiList) {
		this.BusiList = busiList;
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
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.DeviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String DeviceNum) {
		this.DeviceNum = DeviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.TellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String TellerNo) {
		this.TellerNo = TellerNo;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.TradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String TradeCode) {
		this.TradeCode = TradeCode;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001515ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001515ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001515ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001515ReqEntityMapAppHead);
        }
        // 信息是否有误
        mshopDockEsbCFTSG012001515ReqEntityMapBody.put("IsSuccess", this.IsSuccess);
        // 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表业务字段容器--请求--实体
        mshopDockEsbCFTSG012001515ReqEntityMapBody.put("BusiList", this.BusiList);
        // 设备类型
        mshopDockEsbCFTSG012001515ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001515ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001515ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001515ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001515ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001515ReqEntityMap.put("Body", mshopDockEsbCFTSG012001515ReqEntityMapBody);
		return mshopDockEsbCFTSG012001515ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001515ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001515ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001515ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001515ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001515ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001515ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001515ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001515ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001515ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001515ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001515ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001515ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001515ReqEntityMapAppHead);
        }
        // 信息是否有误
        this.IsSuccess = (String) mshopDockEsbCFTSG012001515ReqEntityMapBody.get("IsSuccess");
        // 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--列表业务字段容器--请求--实体
        List<Map<String, Object>> BusiList = (List<Map<String, Object>>) mshopDockEsbCFTSG012001515ReqEntityMapBody.get("BusiList");
        List<MshopDockEsbCFTSG012001515BusiListReqEntity> lstMshopDockEsbCFTSG012001515BusiListReqEntity = new ArrayList<MshopDockEsbCFTSG012001515BusiListReqEntity>();
        for (Map<String, Object> lstMshopDockEsbCFTSG012001515BusiListReqEntityMap: BusiList) {
            MshopDockEsbCFTSG012001515BusiListReqEntity mshopDockEsbCFTSG012001515BusiListReqEntity = new MshopDockEsbCFTSG012001515BusiListReqEntity();
            mshopDockEsbCFTSG012001515BusiListReqEntity.setMshopDockEsbCFTSG012001515BusiListReqEntityMap(lstMshopDockEsbCFTSG012001515BusiListReqEntityMap);
            lstMshopDockEsbCFTSG012001515BusiListReqEntity.add(mshopDockEsbCFTSG012001515BusiListReqEntity);
        }
        this.BusiList = lstMshopDockEsbCFTSG012001515BusiListReqEntity;
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001515ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001515ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001515ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001515ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001515ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001515ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.IsSuccess)) {
            super.setMessage("该请求参数IsSuccess为空！");
            return false;
        }
        if (super.isEmpty(this.BusiList)) {
            super.setMessage("该请求参数BusiList为空！");
            return false;
        }
        if (super.isEmpty(this.DeviceType)) {
            super.setMessage("该请求参数DeviceType为空！");
            return false;
        }
        if (super.isEmpty(this.DeviceNum)) {
            super.setMessage("该请求参数DeviceNum为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.IsSuccess) && this.IsSuccess.length() > 8) {
            super.setMessage("该请求参数IsSuccess:[" + this.IsSuccess + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceType) && this.DeviceType.length() > 20) {
            super.setMessage("该请求参数DeviceType:[" + this.DeviceType + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceNum) && this.DeviceNum.length() > 50) {
            super.setMessage("该请求参数DeviceNum:[" + this.DeviceNum + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.TellerNo) && this.TellerNo.length() > 10) {
            super.setMessage("该请求参数TellerNo:[" + this.TellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.TradeCode) && this.TradeCode.length() > 10) {
            super.setMessage("该请求参数TradeCode:[" + this.TradeCode + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
