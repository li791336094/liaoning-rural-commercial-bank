package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--客户自助排队管理--通知排队信息实时状态--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002304-通知排队信息实时状态V1.3.xlsx
 */
public class MshopApiEsbMSHOPC022002304ReqEntity extends MshopApiEsbMSHOPCommonReqEntity implements Serializable {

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
	 * @实例化接口
	 * @param mshopApiEsbMSHOPC022002304ReqEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC022002304ReqEntity(Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC022002304ReqEntityMap(mshopApiEsbMSHOPC022002304ReqEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC022002304ReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMapAppHead = super.getMshopApiEsbMSHOPCommonReqEntityMap();
        if (mshopApiEsbMSHOPC022002304ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002304ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002304ReqEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("AppHead", mshopApiEsbMSHOPC022002304ReqEntityMapAppHead);
        }
        // 随机字符串
        mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("nonceStr", this.nonceStr);
        // 机构号
        mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("orgNo", this.orgNo);
        // 手机号
        if (super.isNotEmpty(this.phone)) {
            mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("phone", this.phone);
        }
        // 排队号
        mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("liveUpNo", this.liveUpNo);
        // 队列号校验码
        mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("queuenmCheckc", this.queuenmCheckc);
        // 等待人数
        mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("waitNemop", this.waitNemop);
        // 取号时间
        mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("takenmTime", this.takenmTime);
        // 当前办理窗口
        if (super.isNotEmpty(this.curHandleWindow)) {
            mshopApiEsbMSHOPC022002304ReqEntityMapBody.put("curHandleWindow", this.curHandleWindow);
        }
        mshopApiEsbMSHOPC022002304ReqEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC022002304ReqEntityMap.put("Body", mshopApiEsbMSHOPC022002304ReqEntityMapBody);
		return mshopApiEsbMSHOPC022002304ReqEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC022002304ReqEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPC022002304ReqEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002304ReqEntityMap(Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC022002304ReqEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC022002304ReqEntityMap.get("Body");
        if (mshopApiEsbMSHOPC022002304ReqEntityMapHead != null
        		&& !mshopApiEsbMSHOPC022002304ReqEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002304ReqEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC022002304ReqEntityMapHead);
        }
        if (mshopApiEsbMSHOPC022002304ReqEntityMapBody == null
        		|| mshopApiEsbMSHOPC022002304ReqEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC022002304ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC022002304ReqEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002304ReqEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002304ReqEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonReqEntityMap(mshopApiEsbMSHOPC022002304ReqEntityMapAppHead);
        }
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("nonceStr");
        // 机构号
        this.orgNo = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("orgNo");
        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("phone");
        }

        // 排队号
        this.liveUpNo = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("liveUpNo");
        // 队列号校验码
        this.queuenmCheckc = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("queuenmCheckc");
        // 等待人数
        this.waitNemop = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("waitNemop");
        // 取号时间
        this.takenmTime = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("takenmTime");
        // 当前办理窗口
        if (super.isNotEmpty(mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("curHandleWindow"))) {
            this.curHandleWindow = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("curHandleWindow");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002304ReqEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC022002304ReqEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get(super.getRespMsg()));
        // 随机字符串
        this.nonceStr = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("nonceStr");
        // 机构号
        this.orgNo = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("orgNo");
        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("phone");
        }

        // 排队号
        this.liveUpNo = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("liveUpNo");
        // 队列号校验码
        this.queuenmCheckc = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("queuenmCheckc");
        // 等待人数
        this.waitNemop = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("waitNemop");
        // 取号时间
        this.takenmTime = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("takenmTime");
        // 当前办理窗口
        if (super.isNotEmpty(mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("curHandleWindow"))) {
            this.curHandleWindow = (String) mshopApiEsbMSHOPC022002304ReqEntityMapBody.get("curHandleWindow");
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
        if (super.isEmpty(this.orgNo)) {
            super.setMessage("该请求参数orgNo为空！");
            return false;
        }
        if (super.isEmpty(this.liveUpNo)) {
            super.setMessage("该请求参数liveUpNo为空！");
            return false;
        }
        if (super.isEmpty(this.queuenmCheckc)) {
            super.setMessage("该请求参数queuenmCheckc为空！");
            return false;
        }
        if (super.isEmpty(this.waitNemop)) {
            super.setMessage("该请求参数waitNemop为空！");
            return false;
        }
        if (super.isEmpty(this.takenmTime)) {
            super.setMessage("该请求参数takenmTime为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
            super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.orgNo) && this.orgNo.length() > 10) {
            super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.phone) && this.phone.length() > 11) {
            super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
            return false;
        }
        if (super.isNotEmpty(this.liveUpNo) && this.liveUpNo.length() > 36) {
            super.setMessage("该请求参数liveUpNo:[" + this.liveUpNo + "]超过规定最大长度（36位）！");
            return false;
        }
        if (super.isNotEmpty(this.queuenmCheckc) && this.queuenmCheckc.length() > 10) {
            super.setMessage("该请求参数queuenmCheckc:[" + this.queuenmCheckc + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.waitNemop) && this.waitNemop.length() > 5) {
            super.setMessage("该请求参数waitNemop:[" + this.waitNemop + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.takenmTime) && this.takenmTime.length() > 6) {
            super.setMessage("该请求参数takenmTime:[" + this.takenmTime + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.curHandleWindow) && this.curHandleWindow.length() > 8) {
            super.setMessage("该请求参数curHandleWindow:[" + this.curHandleWindow + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
