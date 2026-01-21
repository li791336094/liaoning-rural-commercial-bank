package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000120-客户余额查询V1.0.xlsx
 */
public class MshopDockEsbCBSC013000120RespEntity extends MshopDockEsbCBSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 剩余额度 */
    private String shengyed = null;

	/**
	 * @return 剩余额度
	 */
	public String getShengyed() {
		return this.shengyed;
	}

	/**
	 * @param 剩余额度
	 */
	public void setShengyed(String shengyed) {
		this.shengyed = shengyed;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSC013000120RespEntityMap() {

		Map<String, Object> mshopDockEsbCBSC013000120RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC013000120RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC013000120RespEntityMapAppHead = super.getMshopDockEsbCBSCommonRespEntityMap();
        if (mshopDockEsbCBSC013000120RespEntityMapAppHead != null
        		&& !mshopDockEsbCBSC013000120RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC013000120RespEntityMapAppHead.size() > 0) {
            mshopDockEsbCBSC013000120RespEntityMapBody.put("AppHead", mshopDockEsbCBSC013000120RespEntityMapAppHead);
        }
        // 剩余额度
        if (super.isNotEmpty(this.shengyed)) {
            mshopDockEsbCBSC013000120RespEntityMapBody.put("shengyed", this.shengyed);
        }
        mshopDockEsbCBSC013000120RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCBSC013000120RespEntityMap.put("Body", mshopDockEsbCBSC013000120RespEntityMapBody);
		return mshopDockEsbCBSC013000120RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSC013000120RespEntityMap(Map<String, Object> mshopDockEsbCBSC013000120RespEntityMap) {

        Map<String, Object> mshopDockEsbCBSC013000120RespEntityMapHead = (Map<String, Object>) mshopDockEsbCBSC013000120RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCBSC013000120RespEntityMapBody = (Map<String, Object>) mshopDockEsbCBSC013000120RespEntityMap.get("Body");
        if (mshopDockEsbCBSC013000120RespEntityMapHead != null
        		&& !mshopDockEsbCBSC013000120RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCBSC013000120RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCBSC013000120RespEntityMapHead);
        }
        if (mshopDockEsbCBSC013000120RespEntityMapBody == null
        		|| mshopDockEsbCBSC013000120RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCBSC013000120RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCBSC013000120RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCBSC013000120RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCBSC013000120RespEntityMapAppHead != null
        		&& !mshopDockEsbCBSC013000120RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC013000120RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbCBSCommonRespEntityMap(mshopDockEsbCBSC013000120RespEntityMapAppHead);
        }
        // 剩余额度
        if (super.isNotEmpty(mshopDockEsbCBSC013000120RespEntityMapBody.get("shengyed"))) {
            this.shengyed = (String) mshopDockEsbCBSC013000120RespEntityMapBody.get("shengyed");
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
        if (super.isNotEmpty(this.shengyed) && this.shengyed.length() > 18) {
            super.setMessage("该请求参数shengyed:[" + this.shengyed + "]超过规定最大长度（18位）！");
            return false;
        }
		return true;
	}

}
