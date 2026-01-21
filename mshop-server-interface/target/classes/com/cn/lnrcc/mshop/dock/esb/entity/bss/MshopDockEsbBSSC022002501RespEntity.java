package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002501-渠道实时排队机取号V1.5.xlsx
 */
public class MshopDockEsbBSSC022002501RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务ID */
    private String BsID = null;

    /** 业务名称 */
    private String BsName = null;

    /** 排队号 */
    private String QueueNo = null;

    /** 可办理窗口 */
    private String TradeWin = null;

    /** 等待人数 */
    private String WaitNum = null;

    /** 网点总等待人数 */
    private String TotalNum = null;

    /** 队列号校验码 */
    private String QueueTpChkCode = null;

    /** 取号时间 */
    private String QueueGetTime = null;

	/**
	 * @return 业务ID
	 */
	public String getBsID() {
		return this.BsID;
	}

	/**
	 * @param 业务ID
	 */
	public void setBsID(String BsID) {
		this.BsID = BsID;
	}

	/**
	 * @return 业务名称
	 */
	public String getBsName() {
		return this.BsName;
	}

	/**
	 * @param 业务名称
	 */
	public void setBsName(String BsName) {
		this.BsName = BsName;
	}

	/**
	 * @return 排队号
	 */
	public String getQueueNo() {
		return this.QueueNo;
	}

	/**
	 * @param 排队号
	 */
	public void setQueueNo(String QueueNo) {
		this.QueueNo = QueueNo;
	}

	/**
	 * @return 可办理窗口
	 */
	public String getTradeWin() {
		return this.TradeWin;
	}

	/**
	 * @param 可办理窗口
	 */
	public void setTradeWin(String TradeWin) {
		this.TradeWin = TradeWin;
	}

	/**
	 * @return 等待人数
	 */
	public String getWaitNum() {
		return this.WaitNum;
	}

	/**
	 * @param 等待人数
	 */
	public void setWaitNum(String WaitNum) {
		this.WaitNum = WaitNum;
	}

	/**
	 * @return 网点总等待人数
	 */
	public String getTotalNum() {
		return this.TotalNum;
	}

	/**
	 * @param 网点总等待人数
	 */
	public void setTotalNum(String TotalNum) {
		this.TotalNum = TotalNum;
	}

	/**
	 * @return 队列号校验码
	 */
	public String getQueueTpChkCode() {
		return this.QueueTpChkCode;
	}

	/**
	 * @param 队列号校验码
	 */
	public void setQueueTpChkCode(String QueueTpChkCode) {
		this.QueueTpChkCode = QueueTpChkCode;
	}

	/**
	 * @return 取号时间
	 */
	public String getQueueGetTime() {
		return this.QueueGetTime;
	}

	/**
	 * @param 取号时间
	 */
	public void setQueueGetTime(String QueueGetTime) {
		this.QueueGetTime = QueueGetTime;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002501RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002501RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002501RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002501RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC022002501RespEntityMapAppHead != null) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("AppHead", mshopDockEsbBSSC022002501RespEntityMapAppHead);
        }
        // 业务ID
        if (super.isNotEmpty(this.BsID)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("BsID", this.BsID);
        }
        // 业务名称
        if (super.isNotEmpty(this.BsName)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("BsName", this.BsName);
        }
        // 排队号
        if (super.isNotEmpty(this.QueueNo)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("QueueNo", this.QueueNo);
        }
        // 可办理窗口
        if (super.isNotEmpty(this.TradeWin)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("TradeWin", this.TradeWin);
        }
        // 等待人数
        if (super.isNotEmpty(this.WaitNum)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("WaitNum", this.WaitNum);
        }
        // 网点总等待人数
        if (super.isNotEmpty(this.TotalNum)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("TotalNum", this.TotalNum);
        }
        // 队列号校验码
        if (super.isNotEmpty(this.QueueTpChkCode)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("QueueTpChkCode", this.QueueTpChkCode);
        }
        // 取号时间
        if (super.isNotEmpty(this.QueueGetTime)) {
            mshopDockEsbBSSC022002501RespEntityMapBody.put("QueueGetTime", this.QueueGetTime);
        }
        mshopDockEsbBSSC022002501RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002501RespEntityMap.put("Body", mshopDockEsbBSSC022002501RespEntityMapBody);
		return mshopDockEsbBSSC022002501RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002501RespEntityMap(Map<String, Object> mshopDockEsbBSSC022002501RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002501RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002501RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002501RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002501RespEntityMap.get("Body");
        if (mshopDockEsbBSSC022002501RespEntityMapHead != null
        		&& !mshopDockEsbBSSC022002501RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002501RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002501RespEntityMapHead);
        }
        if (mshopDockEsbBSSC022002501RespEntityMapBody == null
        		|| mshopDockEsbBSSC022002501RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002501RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002501RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002501RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002501RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC022002501RespEntityMapAppHead);
        }
        // 业务ID
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("BsID"))) {
            this.BsID = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("BsID");
        }

        // 业务名称
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("BsName"))) {
            this.BsName = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("BsName");
        }

        // 排队号
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("QueueNo"))) {
            this.QueueNo = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("QueueNo");
        }

        // 可办理窗口
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("TradeWin"))) {
            this.TradeWin = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("TradeWin");
        }

        // 等待人数
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("WaitNum"))) {
            this.WaitNum = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("WaitNum");
        }

        // 网点总等待人数
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("TotalNum"))) {
            this.TotalNum = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("TotalNum");
        }

        // 队列号校验码
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("QueueTpChkCode"))) {
            this.QueueTpChkCode = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("QueueTpChkCode");
        }

        // 取号时间
        if (super.isNotEmpty(mshopDockEsbBSSC022002501RespEntityMapBody.get("QueueGetTime"))) {
            this.QueueGetTime = (String) mshopDockEsbBSSC022002501RespEntityMapBody.get("QueueGetTime");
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
        if (super.isNotEmpty(this.BsID) && this.BsID.length() > 20) {
            super.setMessage("该请求参数BsID:[" + this.BsID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.BsName) && this.BsName.length() > 50) {
            super.setMessage("该请求参数BsName:[" + this.BsName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueNo) && this.QueueNo.length() > 36) {
            super.setMessage("该请求参数QueueNo:[" + this.QueueNo + "]超过规定最大长度（36位）！");
            return false;
        }
        if (super.isNotEmpty(this.TradeWin) && this.TradeWin.length() > 40) {
            super.setMessage("该请求参数TradeWin:[" + this.TradeWin + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.WaitNum) && this.WaitNum.length() > 5) {
            super.setMessage("该请求参数WaitNum:[" + this.WaitNum + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.TotalNum) && this.TotalNum.length() > 5) {
            super.setMessage("该请求参数TotalNum:[" + this.TotalNum + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueTpChkCode) && this.QueueTpChkCode.length() > 10) {
            super.setMessage("该请求参数QueueTpChkCode:[" + this.QueueTpChkCode + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueGetTime) && this.QueueGetTime.length() > 6) {
            super.setMessage("该请求参数QueueGetTime:[" + this.QueueGetTime + "]超过规定最大长度（6位）！");
            return false;
        }
		return true;
	}

}
