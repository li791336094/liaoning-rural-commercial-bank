package com.cn.lnrcc.mshop.dock.esb.entity.ccsp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002306-实时取号消息推送V1.0.xlsx
 */
public class MshopDockEsbCCSPC022002306ReqEntity extends MshopDockEsbCCSPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 随机字符串 */
    private String nonceStr = null;

    /** 机构号 */
    private String orgNo = null;

    /** 手机号 */
    private String phone = null;

    /** 排队号 */
    private String liveUpNo = null;

    /** 队列号校验码 */
    private String queuenmCheckc = null;

    /** 等待人数 */
    private String waitNemop = null;

    /** 取号时间 */
    private String takenmTime = null;

    /** 当前办理窗口 */
    private String curHandleWindow = null;

	/**
	 * @return 随机字符串
	 */
	public String getNonceStr() {
		return this.nonceStr;
	}

	/**
	 * @param 随机字符串
	 */
	public void setNonceStr(String nonceStr) {
		this.nonceStr = nonceStr;
	}

	/**
	 * @return 机构号
	 */
	public String getOrgNo() {
		return this.orgNo;
	}

	/**
	 * @param 机构号
	 */
	public void setOrgNo(String orgNo) {
		this.orgNo = orgNo;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * @return 排队号
	 */
	public String getLiveUpNo() {
		return this.liveUpNo;
	}

	/**
	 * @param 排队号
	 */
	public void setLiveUpNo(String liveUpNo) {
		this.liveUpNo = liveUpNo;
	}

	/**
	 * @return 队列号校验码
	 */
	public String getQueuenmCheckc() {
		return this.queuenmCheckc;
	}

	/**
	 * @param 队列号校验码
	 */
	public void setQueuenmCheckc(String queuenmCheckc) {
		this.queuenmCheckc = queuenmCheckc;
	}

	/**
	 * @return 等待人数
	 */
	public String getWaitNemop() {
		return this.waitNemop;
	}

	/**
	 * @param 等待人数
	 */
	public void setWaitNemop(String waitNemop) {
		this.waitNemop = waitNemop;
	}

	/**
	 * @return 取号时间
	 */
	public String getTakenmTime() {
		return this.takenmTime;
	}

	/**
	 * @param 取号时间
	 */
	public void setTakenmTime(String takenmTime) {
		this.takenmTime = takenmTime;
	}

	/**
	 * @return 当前办理窗口
	 */
	public String getCurHandleWindow() {
		return this.curHandleWindow;
	}

	/**
	 * @param 当前办理窗口
	 */
	public void setCurHandleWindow(String curHandleWindow) {
		this.curHandleWindow = curHandleWindow;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCCSPC022002306ReqEntityMap() {

		Map<String, Object> mshopDockEsbCCSPC022002306ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCCSPC022002306ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCCSPC022002306ReqEntityMapAppHead = super.getMshopDockEsbCCSPCommonReqEntityMap();
        if (mshopDockEsbCCSPC022002306ReqEntityMapAppHead != null) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("AppHead", mshopDockEsbCCSPC022002306ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopDockEsbCCSPC022002306ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 机构号
        if (super.isNotEmpty(this.orgNo)) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("orgNo", this.orgNo);
        }
        // 手机号
        if (super.isNotEmpty(this.phone)) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("phone", this.phone);
        }
        // 排队号
        if (super.isNotEmpty(this.liveUpNo)) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("liveUpNo", this.liveUpNo);
        }
        // 队列号校验码
        if (super.isNotEmpty(this.queuenmCheckc)) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("queuenmCheckc", this.queuenmCheckc);
        }
        // 等待人数
        if (super.isNotEmpty(this.waitNemop)) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("waitNemop", this.waitNemop);
        }
        // 取号时间
        if (super.isNotEmpty(this.takenmTime)) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("takenmTime", this.takenmTime);
        }
        // 当前办理窗口
        if (super.isNotEmpty(this.curHandleWindow)) {
            mshopDockEsbCCSPC022002306ReqEntityMapBody.put("curHandleWindow", this.curHandleWindow);
        }
        mshopDockEsbCCSPC022002306ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCCSPC022002306ReqEntityMap.put("Body", mshopDockEsbCCSPC022002306ReqEntityMapBody);
		return mshopDockEsbCCSPC022002306ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCCSPC022002306ReqEntityMap(Map<String, Object> mshopDockEsbCCSPC022002306ReqEntityMap) {

        Map<String, Object> mshopDockEsbCCSPC022002306ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCCSPC022002306ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCCSPC022002306ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCCSPC022002306ReqEntityMap.get("Body");
        if (mshopDockEsbCCSPC022002306ReqEntityMapHead != null
        		&& !mshopDockEsbCCSPC022002306ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCCSPC022002306ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCCSPC022002306ReqEntityMapHead);
        }
        if (mshopDockEsbCCSPC022002306ReqEntityMapBody == null
        		|| mshopDockEsbCCSPC022002306ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCCSPC022002306ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCCSPC022002306ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCCSPC022002306ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCCSPCommonReqEntityMap(mshopDockEsbCCSPC022002306ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("nonceStr");
        // 机构号
        if (super.isNotEmpty(mshopDockEsbCCSPC022002306ReqEntityMapBody.get("orgNo"))) {
            this.orgNo = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("orgNo");
        }

        // 手机号
        if (super.isNotEmpty(mshopDockEsbCCSPC022002306ReqEntityMapBody.get("phone"))) {
            this.phone = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("phone");
        }

        // 排队号
        if (super.isNotEmpty(mshopDockEsbCCSPC022002306ReqEntityMapBody.get("liveUpNo"))) {
            this.liveUpNo = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("liveUpNo");
        }

        // 队列号校验码
        if (super.isNotEmpty(mshopDockEsbCCSPC022002306ReqEntityMapBody.get("queuenmCheckc"))) {
            this.queuenmCheckc = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("queuenmCheckc");
        }

        // 等待人数
        if (super.isNotEmpty(mshopDockEsbCCSPC022002306ReqEntityMapBody.get("waitNemop"))) {
            this.waitNemop = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("waitNemop");
        }

        // 取号时间
        if (super.isNotEmpty(mshopDockEsbCCSPC022002306ReqEntityMapBody.get("takenmTime"))) {
            this.takenmTime = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("takenmTime");
        }

        // 当前办理窗口
        if (super.isNotEmpty(mshopDockEsbCCSPC022002306ReqEntityMapBody.get("curHandleWindow"))) {
            this.curHandleWindow = (String) mshopDockEsbCCSPC022002306ReqEntityMapBody.get("curHandleWindow");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.nonceStr)) {
            super.setMessage("该请求参数nonceStr为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 100) {
            super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.orgNo) && this.orgNo.length() > 100) {
            super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.phone) && this.phone.length() > 100) {
            super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.liveUpNo) && this.liveUpNo.length() > 100) {
            super.setMessage("该请求参数liveUpNo:[" + this.liveUpNo + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.queuenmCheckc) && this.queuenmCheckc.length() > 100) {
            super.setMessage("该请求参数queuenmCheckc:[" + this.queuenmCheckc + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.waitNemop) && this.waitNemop.length() > 100) {
            super.setMessage("该请求参数waitNemop:[" + this.waitNemop + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.takenmTime) && this.takenmTime.length() > 100) {
            super.setMessage("该请求参数takenmTime:[" + this.takenmTime + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.curHandleWindow) && this.curHandleWindow.length() > 100) {
            super.setMessage("该请求参数curHandleWindow:[" + this.curHandleWindow + "]超过规定最大长度（100位）！");
            return false;
        }
		return true;
	}

}
