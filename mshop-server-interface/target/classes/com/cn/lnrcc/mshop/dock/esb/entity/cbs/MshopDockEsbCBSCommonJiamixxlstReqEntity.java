package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--加密信息列表--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonJiamixxlstReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 加密字段名 */
    private String jiamizdm = null;

    /** 加密字段值 */
    private String jiamizdz = null;

    /** 密码字段名 */
    private String mimazidm = null;

    /** 密码字段值 */
    private String mimazidz = null;

	/**
	 * @return 加密字段名
	 */
	public String getJiamizdm() {
		return this.jiamizdm;
	}

	/**
	 * @param 加密字段名
	 */
	public void setJiamizdm(String jiamizdm) {
		this.jiamizdm = jiamizdm;
	}

	/**
	 * @return 加密字段值
	 */
	public String getJiamizdz() {
		return this.jiamizdz;
	}

	/**
	 * @param 加密字段值
	 */
	public void setJiamizdz(String jiamizdz) {
		this.jiamizdz = jiamizdz;
	}

	/**
	 * @return 密码字段名
	 */
	public String getMimazidm() {
		return this.mimazidm;
	}

	/**
	 * @param 密码字段名
	 */
	public void setMimazidm(String mimazidm) {
		this.mimazidm = mimazidm;
	}

	/**
	 * @return 密码字段值
	 */
	public String getMimazidz() {
		return this.mimazidz;
	}

	/**
	 * @param 密码字段值
	 */
	public void setMimazidz(String mimazidz) {
		this.mimazidz = mimazidz;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSCommonJiamixxlstReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonJiamixxlstReqEntityMap = new HashMap<String, Object>();
        // 加密字段名
        if (super.isNotEmpty(this.jiamizdm)) {
            mshopDockEsbCBSCommonJiamixxlstReqEntityMap.put("jiamizdm", this.jiamizdm);
        }
        // 加密字段值
        if (super.isNotEmpty(this.jiamizdz)) {
            mshopDockEsbCBSCommonJiamixxlstReqEntityMap.put("jiamizdz", this.jiamizdz);
        }
        // 密码字段名
        if (super.isNotEmpty(this.mimazidm)) {
            mshopDockEsbCBSCommonJiamixxlstReqEntityMap.put("mimazidm", this.mimazidm);
        }
        // 密码字段值
        if (super.isNotEmpty(this.mimazidz)) {
            mshopDockEsbCBSCommonJiamixxlstReqEntityMap.put("mimazidz", this.mimazidz);
        }
		return mshopDockEsbCBSCommonJiamixxlstReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonJiamixxlstReqEntityMap(Map<String, Object> mshopDockEsbCBSCommonJiamixxlstReqEntityMap) {

        // 加密字段名
        if (super.isNotEmpty(mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("jiamizdm"))) {
            this.jiamizdm = (String) mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("jiamizdm");
        }

        // 加密字段值
        if (super.isNotEmpty(mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("jiamizdz"))) {
            this.jiamizdz = (String) mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("jiamizdz");
        }

        // 密码字段名
        if (super.isNotEmpty(mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("mimazidm"))) {
            this.mimazidm = (String) mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("mimazidm");
        }

        // 密码字段值
        if (super.isNotEmpty(mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("mimazidz"))) {
            this.mimazidz = (String) mshopDockEsbCBSCommonJiamixxlstReqEntityMap.get("mimazidz");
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
        if (super.isNotEmpty(this.jiamizdm) && this.jiamizdm.length() > 32) {
            super.setMessage("该请求参数jiamizdm:[" + this.jiamizdm + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.jiamizdz) && this.jiamizdz.length() > 80) {
            super.setMessage("该请求参数jiamizdz:[" + this.jiamizdz + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.mimazidm) && this.mimazidm.length() > 32) {
            super.setMessage("该请求参数mimazidm:[" + this.mimazidm + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.mimazidz) && this.mimazidz.length() > 80) {
            super.setMessage("该请求参数mimazidz:[" + this.mimazidz + "]超过规定最大长度（80位）！");
            return false;
        }
		return true;
	}

}
