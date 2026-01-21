package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002DataRespEntity;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-M012001002-通用OCR识别V1.2.xlsx
 */
public class MshopDockEsbOSTPM012001002RespEntity extends MshopDockEsbOSTPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 应答结果 */
    private String code = null;

    /** 处理编号 */
    private String message = null;

    /** 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--数据信息列表--应答--实体 */
    private MshopDockEsbOSTPM012001002DataRespEntity mshopDockEsbOSTPM012001002DataRespEntity = new MshopDockEsbOSTPM012001002DataRespEntity();

	/**
	 * @return 应答结果
	 */
	public String getCode() {
		return this.code;
	}

	/**
	 * @param 应答结果
	 */
	public void setCode(String code) {
		this.code = code;
	}

	/**
	 * @return 处理编号
	 */
	public String getMessage() {
		return this.message;
	}

	/**
	 * @param 处理编号
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--数据信息列表--应答--实体
	 */
	public MshopDockEsbOSTPM012001002DataRespEntity getMshopDockEsbOSTPM012001002DataRespEntity() {
		return this.mshopDockEsbOSTPM012001002DataRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--数据信息列表--应答--实体
	 */
	public void setMshopDockEsbOSTPM012001002DataRespEntity(MshopDockEsbOSTPM012001002DataRespEntity mshopDockEsbOSTPM012001002DataRespEntity) {
		this.mshopDockEsbOSTPM012001002DataRespEntity = mshopDockEsbOSTPM012001002DataRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPM012001002RespEntityMap() {

		Map<String, Object> mshopDockEsbOSTPM012001002RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbOSTPM012001002RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbOSTPM012001002RespEntityMapAppHead = super.getMshopDockEsbOSTPCommonRespEntityMap();
        if (mshopDockEsbOSTPM012001002RespEntityMapAppHead != null) {
            mshopDockEsbOSTPM012001002RespEntityMapBody.put("AppHead", mshopDockEsbOSTPM012001002RespEntityMapAppHead);
        }
        // 应答结果
        mshopDockEsbOSTPM012001002RespEntityMapBody.put("code", this.code);
        // 处理编号
        mshopDockEsbOSTPM012001002RespEntityMapBody.put("message", this.message);
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--数据信息列表--应答--实体
        mshopDockEsbOSTPM012001002RespEntityMapBody.put("data", this.mshopDockEsbOSTPM012001002DataRespEntity.getMshopDockEsbOSTPM012001002DataRespEntityMap());
        mshopDockEsbOSTPM012001002RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbOSTPM012001002RespEntityMap.put("Body", mshopDockEsbOSTPM012001002RespEntityMapBody);
		return mshopDockEsbOSTPM012001002RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002RespEntityMap(Map<String, Object> mshopDockEsbOSTPM012001002RespEntityMap) {

        Map<String, Object> mshopDockEsbOSTPM012001002RespEntityMapHead = (Map<String, Object>) mshopDockEsbOSTPM012001002RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbOSTPM012001002RespEntityMapBody = (Map<String, Object>) mshopDockEsbOSTPM012001002RespEntityMap.get("Body");
        if (mshopDockEsbOSTPM012001002RespEntityMapHead != null
        		&& !mshopDockEsbOSTPM012001002RespEntityMapHead.isEmpty()
        		&& mshopDockEsbOSTPM012001002RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbOSTPM012001002RespEntityMapHead);
        }
        if (mshopDockEsbOSTPM012001002RespEntityMapBody == null
        		|| mshopDockEsbOSTPM012001002RespEntityMapBody.isEmpty()
        		|| mshopDockEsbOSTPM012001002RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbOSTPM012001002RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbOSTPM012001002RespEntityMapBody.get("AppHead");
        if (mshopDockEsbOSTPM012001002RespEntityMapAppHead != null) {
            super.setMshopDockEsbOSTPCommonRespEntityMap(mshopDockEsbOSTPM012001002RespEntityMapAppHead);
        }
        // 应答结果
        this.code = (String) mshopDockEsbOSTPM012001002RespEntityMapBody.get("code");
        // 处理编号
        this.message = (String) mshopDockEsbOSTPM012001002RespEntityMapBody.get("message");
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--数据信息列表--应答--实体
        MshopDockEsbOSTPM012001002DataRespEntity mshopDockEsbOSTPM012001002DataRespEntity = new MshopDockEsbOSTPM012001002DataRespEntity();
        mshopDockEsbOSTPM012001002DataRespEntity.setMshopDockEsbOSTPM012001002DataRespEntityMap((Map<String, Object>) mshopDockEsbOSTPM012001002RespEntityMapBody.get("data"));
        this.mshopDockEsbOSTPM012001002DataRespEntity = mshopDockEsbOSTPM012001002DataRespEntity;
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.code)) {
            super.setMessage("该请求参数code为空！");
            return false;
        }
        if (super.isEmpty(this.message)) {
            super.setMessage("该请求参数message为空！");
            return false;
        }
        if (super.isEmpty(this.mshopDockEsbOSTPM012001002DataRespEntity)) {
            super.setMessage("该请求参数mshopDockEsbOSTPM012001002DataRespEntity为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.code) && this.code.length() > 16) {
            super.setMessage("该请求参数code:[" + this.code + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.message) && this.message.length() > 1024) {
            super.setMessage("该请求参数message:[" + this.message + "]超过规定最大长度（1024位）！");
            return false;
        }
		return true;
	}

}
