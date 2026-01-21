package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002003-渠道客户实时排队查询V1.2.xlsx
 */
public class MshopDockEsbBSSC023002003ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String Brno = null;

    /** 排队号 */
    private String QueueNo = null;

    /** 队列号校验码 */
    private String QueueTpChkCode = null;

	/**
	 * @return 机构号
	 */
	public String getBrno() {
		return this.Brno;
	}

	/**
	 * @param 机构号
	 */
	public void setBrno(String Brno) {
		this.Brno = Brno;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023002003ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023002003ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002003ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002003ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC023002003ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC023002003ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC023002003ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC023002003ReqEntityMapBody.put("Brno", this.Brno);
        // 排队号
        mshopDockEsbBSSC023002003ReqEntityMapBody.put("QueueNo", this.QueueNo);
        // 队列号校验码
        mshopDockEsbBSSC023002003ReqEntityMapBody.put("QueueTpChkCode", this.QueueTpChkCode);
        mshopDockEsbBSSC023002003ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023002003ReqEntityMap.put("Body", mshopDockEsbBSSC023002003ReqEntityMapBody);
		return mshopDockEsbBSSC023002003ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023002003ReqEntityMap(Map<String, Object> mshopDockEsbBSSC023002003ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023002003ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023002003ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023002003ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023002003ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC023002003ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC023002003ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023002003ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023002003ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC023002003ReqEntityMapBody == null
        		|| mshopDockEsbBSSC023002003ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023002003ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023002003ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023002003ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023002003ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC023002003ReqEntityMapAppHead);
        }
        // 机构号
        this.Brno = (String) mshopDockEsbBSSC023002003ReqEntityMapBody.get("Brno");
        // 排队号
        this.QueueNo = (String) mshopDockEsbBSSC023002003ReqEntityMapBody.get("QueueNo");
        // 队列号校验码
        this.QueueTpChkCode = (String) mshopDockEsbBSSC023002003ReqEntityMapBody.get("QueueTpChkCode");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Brno)) {
            super.setMessage("该请求参数Brno为空！");
            return false;
        }
        if (super.isEmpty(this.QueueNo)) {
            super.setMessage("该请求参数QueueNo为空！");
            return false;
        }
        if (super.isEmpty(this.QueueTpChkCode)) {
            super.setMessage("该请求参数QueueTpChkCode为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Brno) && this.Brno.length() > 10) {
            super.setMessage("该请求参数Brno:[" + this.Brno + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueNo) && this.QueueNo.length() > 36) {
            super.setMessage("该请求参数QueueNo:[" + this.QueueNo + "]超过规定最大长度（36位）！");
            return false;
        }
        if (super.isNotEmpty(this.QueueTpChkCode) && this.QueueTpChkCode.length() > 10) {
            super.setMessage("该请求参数QueueTpChkCode:[" + this.QueueTpChkCode + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
