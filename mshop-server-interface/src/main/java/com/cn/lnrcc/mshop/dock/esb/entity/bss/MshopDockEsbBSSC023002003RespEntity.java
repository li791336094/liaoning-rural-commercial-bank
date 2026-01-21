package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002003-渠道客户实时排队查询V1.2.xlsx
 */
public class MshopDockEsbBSSC023002003RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务名称 */
    private String BsName = null;

    /** 等待人数 */
    private String WaitNum = null;

    /** 取号时间 */
    private String QueueGetTime = null;

    /** 窗口号 */
    private String WinNo = null;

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
	 * @return 窗口号
	 */
	public String getWinNo() {
		return this.WinNo;
	}

	/**
	 * @param 窗口号
	 */
	public void setWinNo(String WinNo) {
		this.WinNo = WinNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023002003RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023002003RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002003RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002003RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023002003RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023002003RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023002003RespEntityMapAppHead);
        }
        // 业务名称
        if (super.isNotEmpty(this.BsName)) {
            mshopDockEsbBSSC023002003RespEntityMapBody.put("BsName", this.BsName);
        }
        // 等待人数
        if (super.isNotEmpty(this.WaitNum)) {
            mshopDockEsbBSSC023002003RespEntityMapBody.put("WaitNum", this.WaitNum);
        }
        // 取号时间
        if (super.isNotEmpty(this.QueueGetTime)) {
            mshopDockEsbBSSC023002003RespEntityMapBody.put("QueueGetTime", this.QueueGetTime);
        }
        // 窗口号
        if (super.isNotEmpty(this.WinNo)) {
            mshopDockEsbBSSC023002003RespEntityMapBody.put("WinNo", this.WinNo);
        }
        mshopDockEsbBSSC023002003RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023002003RespEntityMap.put("Body", mshopDockEsbBSSC023002003RespEntityMapBody);
		return mshopDockEsbBSSC023002003RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023002003RespEntityMap(Map<String, Object> mshopDockEsbBSSC023002003RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023002003RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023002003RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023002003RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023002003RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023002003RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023002003RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023002003RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023002003RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023002003RespEntityMapBody == null
        		|| mshopDockEsbBSSC023002003RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023002003RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023002003RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023002003RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023002003RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023002003RespEntityMapAppHead);
        }
        // 业务名称
        if (super.isNotEmpty(mshopDockEsbBSSC023002003RespEntityMapBody.get("BsName"))) {
            this.BsName = (String) mshopDockEsbBSSC023002003RespEntityMapBody.get("BsName");
        }

        // 等待人数
        if (super.isNotEmpty(mshopDockEsbBSSC023002003RespEntityMapBody.get("WaitNum"))) {
            this.WaitNum = (String) mshopDockEsbBSSC023002003RespEntityMapBody.get("WaitNum");
        }

        // 取号时间
        if (super.isNotEmpty(mshopDockEsbBSSC023002003RespEntityMapBody.get("QueueGetTime"))) {
            this.QueueGetTime = (String) mshopDockEsbBSSC023002003RespEntityMapBody.get("QueueGetTime");
        }

        // 窗口号
        if (super.isNotEmpty(mshopDockEsbBSSC023002003RespEntityMapBody.get("WinNo"))) {
            this.WinNo = (String) mshopDockEsbBSSC023002003RespEntityMapBody.get("WinNo");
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
        if (super.isNotEmpty(this.BsName) && this.BsName.length() > 50) {
            super.setMessage("该请求参数BsName:[" + this.BsName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.WaitNum) && this.WaitNum.length() > 5) {
            super.setMessage("该请求参数WaitNum:[" + this.WaitNum + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueGetTime) && this.QueueGetTime.length() > 6) {
            super.setMessage("该请求参数QueueGetTime:[" + this.QueueGetTime + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.WinNo) && this.WinNo.length() > 8) {
            super.setMessage("该请求参数WinNo:[" + this.WinNo + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
