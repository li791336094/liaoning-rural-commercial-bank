package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--客户评价--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001514-客户评价V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001514ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 评价等级 */
    private String CommentLevel = null;

    /** 评价内容 */
    private String CommentContent = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 评价等级
	 */
	public String getCommentLevel() {
		return this.CommentLevel;
	}

	/**
	 * @param 评价等级
	 */
	public void setCommentLevel(String CommentLevel) {
		this.CommentLevel = CommentLevel;
	}

	/**
	 * @return 评价内容
	 */
	public String getCommentContent() {
		return this.CommentContent;
	}

	/**
	 * @param 评价内容
	 */
	public void setCommentContent(String CommentContent) {
		this.CommentContent = CommentContent;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001514ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001514ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001514ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001514ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001514ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001514ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001514ReqEntityMapAppHead);
        }
        // 评价等级
        mshopDockEsbCFTSG012001514ReqEntityMapBody.put("CommentLevel", this.CommentLevel);
        // 评价内容
        mshopDockEsbCFTSG012001514ReqEntityMapBody.put("CommentContent", this.CommentContent == null ? "" : this.CommentContent);
        // 设备类型
        mshopDockEsbCFTSG012001514ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001514ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001514ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001514ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001514ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001514ReqEntityMap.put("Body", mshopDockEsbCFTSG012001514ReqEntityMapBody);
		return mshopDockEsbCFTSG012001514ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001514ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001514ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001514ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001514ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001514ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001514ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001514ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001514ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001514ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001514ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001514ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001514ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001514ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001514ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001514ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001514ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001514ReqEntityMapAppHead);
        }
        // 评价等级
        this.CommentLevel = (String) mshopDockEsbCFTSG012001514ReqEntityMapBody.get("CommentLevel");
        // 评价内容
        this.CommentContent = (String) mshopDockEsbCFTSG012001514ReqEntityMapBody.get("CommentContent");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001514ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001514ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001514ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001514ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001514ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001514ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
//        if (super.isEmpty(this.CommentLevel)) {
//            super.setMessage("该请求参数CommentLevel为空！");
//            return false;
//        }
//        if (super.isEmpty(this.CommentContent)) {
//            super.setMessage("该请求参数CommentContent为空！");
//            return false;
//        }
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
        if (super.isNotEmpty(this.CommentLevel) && this.CommentLevel.length() > 6) {
            super.setMessage("该请求参数CommentLevel:[" + this.CommentLevel + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.CommentContent) && this.CommentContent.length() > 200) {
            super.setMessage("该请求参数CommentContent:[" + this.CommentContent + "]超过规定最大长度（200位）！");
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
