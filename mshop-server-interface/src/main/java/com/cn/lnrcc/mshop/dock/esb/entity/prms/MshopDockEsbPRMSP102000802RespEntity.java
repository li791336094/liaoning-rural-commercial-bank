package com.cn.lnrcc.mshop.dock.esb.entity.prms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P102000802-转介关系建立V1.0.xlsx
 */
public class MshopDockEsbPRMSP102000802RespEntity extends MshopDockEsbPRMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 成功状态 */
    private String success = null;

    /** 响应信息 */
    private String message = null;

	/**
	 * @return 成功状态
	 */
	public String getSuccess() {
		return this.success;
	}

	/**
	 * @param 成功状态
	 */
	public void setSuccess(String success) {
		this.success = success;
	}

	/**
	 * @return 响应信息
	 */
	public String getMessage() {
		return this.message;
	}

	/**
	 * @param 响应信息
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPRMSP102000802RespEntityMap() {

		Map<String, Object> mshopDockEsbPRMSP102000802RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPRMSP102000802RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPRMSP102000802RespEntityMapAppHead = super.getMshopDockEsbPRMSCommonRespEntityMap();
        if (mshopDockEsbPRMSP102000802RespEntityMapAppHead != null) {
            mshopDockEsbPRMSP102000802RespEntityMapBody.put("AppHead", mshopDockEsbPRMSP102000802RespEntityMapAppHead);
        }
        // 成功状态
        mshopDockEsbPRMSP102000802RespEntityMapBody.put("success", this.success);
        // 响应信息
        mshopDockEsbPRMSP102000802RespEntityMapBody.put("message", this.message);
        mshopDockEsbPRMSP102000802RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPRMSP102000802RespEntityMap.put("Body", mshopDockEsbPRMSP102000802RespEntityMapBody);
		return mshopDockEsbPRMSP102000802RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPRMSP102000802RespEntityMap(Map<String, Object> mshopDockEsbPRMSP102000802RespEntityMap) {

        Map<String, Object> mshopDockEsbPRMSP102000802RespEntityMapHead = (Map<String, Object>) mshopDockEsbPRMSP102000802RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPRMSP102000802RespEntityMapBody = (Map<String, Object>) mshopDockEsbPRMSP102000802RespEntityMap.get("Body");
        if (mshopDockEsbPRMSP102000802RespEntityMapHead != null
        		&& !mshopDockEsbPRMSP102000802RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPRMSP102000802RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPRMSP102000802RespEntityMapHead);
        }
        if (mshopDockEsbPRMSP102000802RespEntityMapBody == null
        		|| mshopDockEsbPRMSP102000802RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPRMSP102000802RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPRMSP102000802RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPRMSP102000802RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPRMSP102000802RespEntityMapAppHead != null) {
            super.setMshopDockEsbPRMSCommonRespEntityMap(mshopDockEsbPRMSP102000802RespEntityMapAppHead);
        }
        // 成功状态
        this.success = (String) mshopDockEsbPRMSP102000802RespEntityMapBody.get("success");
        // 响应信息
        this.message = (String) mshopDockEsbPRMSP102000802RespEntityMapBody.get("message");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.success)) {
            super.setMessage("该请求参数success为空！");
            return false;
        }
        if (super.isEmpty(this.message)) {
            super.setMessage("该请求参数message为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.success) && this.success.length() > 10) {
            super.setMessage("该请求参数success:[" + this.success + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.message) && this.message.length() > 100) {
            super.setMessage("该请求参数message:[" + this.message + "]超过规定最大长度（100位）！");
            return false;
        }
		return true;
	}

}
