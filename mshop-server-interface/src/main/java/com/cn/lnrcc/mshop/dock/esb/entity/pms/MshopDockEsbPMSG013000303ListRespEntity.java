package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000303-营销活动明细团购信息查询V1.3.xlsx
 */
public class MshopDockEsbPMSG013000303ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 条件起始 */
    private String config_dimoneb = null;

    /** 条件终止 */
    private String config_dimonee = null;

    /** 面额 */
    private String config_denomi = null;

	/**
	 * @return 条件起始
	 */
	public String getConfig_dimoneb() {
		return this.config_dimoneb;
	}

	/**
	 * @param 条件起始
	 */
	public void setConfig_dimoneb(String config_dimoneb) {
		this.config_dimoneb = config_dimoneb;
	}

	/**
	 * @return 条件终止
	 */
	public String getConfig_dimonee() {
		return this.config_dimonee;
	}

	/**
	 * @param 条件终止
	 */
	public void setConfig_dimonee(String config_dimonee) {
		this.config_dimonee = config_dimonee;
	}

	/**
	 * @return 面额
	 */
	public String getConfig_denomi() {
		return this.config_denomi;
	}

	/**
	 * @param 面额
	 */
	public void setConfig_denomi(String config_denomi) {
		this.config_denomi = config_denomi;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG013000303ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000303ListRespEntityMap = new HashMap<String, Object>();
        // 条件起始
        if (super.isNotEmpty(this.config_dimoneb)) {
            mshopDockEsbPMSG013000303ListRespEntityMap.put("config_dimoneb", this.config_dimoneb);
        }
        // 条件终止
        if (super.isNotEmpty(this.config_dimonee)) {
            mshopDockEsbPMSG013000303ListRespEntityMap.put("config_dimonee", this.config_dimonee);
        }
        // 面额
        if (super.isNotEmpty(this.config_denomi)) {
            mshopDockEsbPMSG013000303ListRespEntityMap.put("config_denomi", this.config_denomi);
        }
		return mshopDockEsbPMSG013000303ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000303ListRespEntityMap(Map<String, Object> mshopDockEsbPMSG013000303ListRespEntityMap) {

        // 条件起始
        if (super.isNotEmpty(mshopDockEsbPMSG013000303ListRespEntityMap.get("config_dimoneb"))) {
            this.config_dimoneb = (String) mshopDockEsbPMSG013000303ListRespEntityMap.get("config_dimoneb");
        }

        // 条件终止
        if (super.isNotEmpty(mshopDockEsbPMSG013000303ListRespEntityMap.get("config_dimonee"))) {
            this.config_dimonee = (String) mshopDockEsbPMSG013000303ListRespEntityMap.get("config_dimonee");
        }

        // 面额
        if (super.isNotEmpty(mshopDockEsbPMSG013000303ListRespEntityMap.get("config_denomi"))) {
            this.config_denomi = (String) mshopDockEsbPMSG013000303ListRespEntityMap.get("config_denomi");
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
        if (super.isNotEmpty(this.config_dimoneb) && this.config_dimoneb.length() > 16) {
            super.setMessage("该请求参数config_dimoneb:[" + this.config_dimoneb + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_dimonee) && this.config_dimonee.length() > 16) {
            super.setMessage("该请求参数config_dimonee:[" + this.config_dimonee + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_denomi) && this.config_denomi.length() > 18) {
            super.setMessage("该请求参数config_denomi:[" + this.config_denomi + "]超过规定最大长度（18位）！");
            return false;
        }
		return true;
	}

}
