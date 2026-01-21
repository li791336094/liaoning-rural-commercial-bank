package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--Pad端数据上传--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001523-Pad端数据上传V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001523RespEntity extends MshopDockEsbCFTSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 返回码 */
    private String ReturnCode = null;

    /** 返回信息 */
    private String ReturnMsg = null;

	/**
	 * @return 返回码
	 */
	public String getReturnCode() {
		return this.ReturnCode;
	}

	/**
	 * @param 返回码
	 */
	public void setReturnCode(String ReturnCode) {
		this.ReturnCode = ReturnCode;
	}

	/**
	 * @return 返回信息
	 */
	public String getReturnMsg() {
		return this.ReturnMsg;
	}

	/**
	 * @param 返回信息
	 */
	public void setReturnMsg(String ReturnMsg) {
		this.ReturnMsg = ReturnMsg;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001523RespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001523RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001523RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001523RespEntityMapAppHead = super.getMshopDockEsbCFTSCommonRespEntityMap();
        if (mshopDockEsbCFTSG012001523RespEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001523RespEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001523RespEntityMapAppHead);
        }
        // 返回码
        mshopDockEsbCFTSG012001523RespEntityMapBody.put("ReturnCode", this.ReturnCode);
        // 返回信息
        if (super.isNotEmpty(this.ReturnMsg)) {
            mshopDockEsbCFTSG012001523RespEntityMapBody.put("ReturnMsg", this.ReturnMsg);
        }
        mshopDockEsbCFTSG012001523RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001523RespEntityMap.put("Body", mshopDockEsbCFTSG012001523RespEntityMapBody);
		return mshopDockEsbCFTSG012001523RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001523RespEntityMap(Map<String, Object> mshopDockEsbCFTSG012001523RespEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001523RespEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001523RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001523RespEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001523RespEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001523RespEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001523RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001523RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001523RespEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001523RespEntityMapBody == null
        		|| mshopDockEsbCFTSG012001523RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001523RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001523RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001523RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001523RespEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonRespEntityMap(mshopDockEsbCFTSG012001523RespEntityMapAppHead);
        }
        // 返回码
        this.ReturnCode = (String) mshopDockEsbCFTSG012001523RespEntityMapBody.get("ReturnCode");
        // 返回信息
        if (super.isNotEmpty(mshopDockEsbCFTSG012001523RespEntityMapBody.get("ReturnMsg"))) {
            this.ReturnMsg = (String) mshopDockEsbCFTSG012001523RespEntityMapBody.get("ReturnMsg");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.ReturnCode)) {
            super.setMessage("该请求参数ReturnCode为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.ReturnCode) && this.ReturnCode.length() > 6) {
            super.setMessage("该请求参数ReturnCode:[" + this.ReturnCode + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReturnMsg) && this.ReturnMsg.length() > 200) {
            super.setMessage("该请求参数ReturnMsg:[" + this.ReturnMsg + "]超过规定最大长度（200位）！");
            return false;
        }
		return true;
	}

}
