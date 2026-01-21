package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--授权信息--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonShoqxinxReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 警告信息 */
    private String jgaoxinx = null;

    /** 授权信息 */
    private String shoqxinx = null;

    /** 提示信息 */
    private String tishxinx = null;

	/**
	 * @return 警告信息
	 */
	public String getJgaoxinx() {
		return this.jgaoxinx;
	}

	/**
	 * @param 警告信息
	 */
	public void setJgaoxinx(String jgaoxinx) {
		this.jgaoxinx = jgaoxinx;
	}

	/**
	 * @return 授权信息
	 */
	public String getShoqxinx() {
		return this.shoqxinx;
	}

	/**
	 * @param 授权信息
	 */
	public void setShoqxinx(String shoqxinx) {
		this.shoqxinx = shoqxinx;
	}

	/**
	 * @return 提示信息
	 */
	public String getTishxinx() {
		return this.tishxinx;
	}

	/**
	 * @param 提示信息
	 */
	public void setTishxinx(String tishxinx) {
		this.tishxinx = tishxinx;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSCommonShoqxinxReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonShoqxinxReqEntityMap = new HashMap<String, Object>();
        // 警告信息
        if (super.isNotEmpty(this.jgaoxinx)) {
            mshopDockEsbCBSCommonShoqxinxReqEntityMap.put("jgaoxinx", this.jgaoxinx);
        }
        // 授权信息
        if (super.isNotEmpty(this.shoqxinx)) {
            mshopDockEsbCBSCommonShoqxinxReqEntityMap.put("shoqxinx", this.shoqxinx);
        }
        // 提示信息
        if (super.isNotEmpty(this.tishxinx)) {
            mshopDockEsbCBSCommonShoqxinxReqEntityMap.put("tishxinx", this.tishxinx);
        }
		return mshopDockEsbCBSCommonShoqxinxReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonShoqxinxReqEntityMap(Map<String, Object> mshopDockEsbCBSCommonShoqxinxReqEntityMap) {

        // 警告信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonShoqxinxReqEntityMap.get("jgaoxinx"))) {
            this.jgaoxinx = (String) mshopDockEsbCBSCommonShoqxinxReqEntityMap.get("jgaoxinx");
        }

        // 授权信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonShoqxinxReqEntityMap.get("shoqxinx"))) {
            this.shoqxinx = (String) mshopDockEsbCBSCommonShoqxinxReqEntityMap.get("shoqxinx");
        }

        // 提示信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonShoqxinxReqEntityMap.get("tishxinx"))) {
            this.tishxinx = (String) mshopDockEsbCBSCommonShoqxinxReqEntityMap.get("tishxinx");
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
        if (super.isNotEmpty(this.jgaoxinx) && this.jgaoxinx.length() > 1000) {
            super.setMessage("该请求参数jgaoxinx:[" + this.jgaoxinx + "]超过规定最大长度（1000位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoqxinx) && this.shoqxinx.length() > 1000) {
            super.setMessage("该请求参数shoqxinx:[" + this.shoqxinx + "]超过规定最大长度（1000位）！");
            return false;
        }
        if (super.isNotEmpty(this.tishxinx) && this.tishxinx.length() > 1000) {
            super.setMessage("该请求参数tishxinx:[" + this.tishxinx + "]超过规定最大长度（1000位）！");
            return false;
        }
		return true;
	}

}
