package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C012000803-特殊名单信息查询是否存在V1.0.xlsx
 */
public class MshopDockEsbECIFC012000803RespEntity extends MshopDockEsbECIFCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 是否存在 */
    private String IsExit = null;

	/**
	 * @return 是否存在
	 */
	public String getIsExit() {
		return this.IsExit;
	}

	/**
	 * @param 是否存在
	 */
	public void setIsExit(String IsExit) {
		this.IsExit = IsExit;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC012000803RespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC012000803RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC012000803RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbECIFC012000803RespEntityMapAppHead = super.getMshopDockEsbECIFCommonRespEntityMap();
        if (mshopDockEsbECIFC012000803RespEntityMapAppHead != null) {
            mshopDockEsbECIFC012000803RespEntityMapBody.put("AppHead", mshopDockEsbECIFC012000803RespEntityMapAppHead);
        }
        // 是否存在
        if (super.isNotEmpty(this.IsExit)) {
            mshopDockEsbECIFC012000803RespEntityMapBody.put("IsExit", this.IsExit);
        }
        mshopDockEsbECIFC012000803RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbECIFC012000803RespEntityMap.put("Body", mshopDockEsbECIFC012000803RespEntityMapBody);
		return mshopDockEsbECIFC012000803RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC012000803RespEntityMap(Map<String, Object> mshopDockEsbECIFC012000803RespEntityMap) {

        Map<String, Object> mshopDockEsbECIFC012000803RespEntityMapHead = (Map<String, Object>) mshopDockEsbECIFC012000803RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbECIFC012000803RespEntityMapBody = (Map<String, Object>) mshopDockEsbECIFC012000803RespEntityMap.get("Body");
        if (mshopDockEsbECIFC012000803RespEntityMapHead != null
        		&& !mshopDockEsbECIFC012000803RespEntityMapHead.isEmpty()
        		&& mshopDockEsbECIFC012000803RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbECIFC012000803RespEntityMapHead);
        }
        if (mshopDockEsbECIFC012000803RespEntityMapBody == null
        		|| mshopDockEsbECIFC012000803RespEntityMapBody.isEmpty()
        		|| mshopDockEsbECIFC012000803RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbECIFC012000803RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbECIFC012000803RespEntityMapBody.get("AppHead");
        if (mshopDockEsbECIFC012000803RespEntityMapAppHead != null) {
            super.setMshopDockEsbECIFCommonRespEntityMap(mshopDockEsbECIFC012000803RespEntityMapAppHead);
        }
        // 是否存在
        if (super.isNotEmpty(mshopDockEsbECIFC012000803RespEntityMapBody.get("IsExit"))) {
            this.IsExit = (String) mshopDockEsbECIFC012000803RespEntityMapBody.get("IsExit");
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
        if (super.isNotEmpty(this.IsExit) && this.IsExit.length() > 10) {
            super.setMessage("该请求参数IsExit:[" + this.IsExit + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
