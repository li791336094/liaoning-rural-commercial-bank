package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--分段计息规则--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P103000107-营销平台产品信息查询V2.0.xlsx
 */
public class MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 分段计息维度 */
    private String segm_interest_dim = null;

    /** 利率档次 */
    private String threshold = null;

    /** 当前利率 */
    private String rate = null;

	/**
	 * @return 分段计息维度
	 */
	public String getSegm_interest_dim() {
		return this.segm_interest_dim;
	}

	/**
	 * @param 分段计息维度
	 */
	public void setSegm_interest_dim(String segm_interest_dim) {
		this.segm_interest_dim = segm_interest_dim;
	}

	/**
	 * @return 利率档次
	 */
	public String getThreshold() {
		return this.threshold;
	}

	/**
	 * @param 利率档次
	 */
	public void setThreshold(String threshold) {
		this.threshold = threshold;
	}

	/**
	 * @return 当前利率
	 */
	public String getRate() {
		return this.rate;
	}

	/**
	 * @param 当前利率
	 */
	public void setRate(String rate) {
		this.rate = rate;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap = new HashMap<String, Object>();
        // 分段计息维度
        if (super.isNotEmpty(this.segm_interest_dim)) {
            mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.put("segm_interest_dim", this.segm_interest_dim);
        }
        // 利率档次
        if (super.isNotEmpty(this.threshold)) {
            mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.put("threshold", this.threshold);
        }
        // 当前利率
        if (super.isNotEmpty(this.rate)) {
            mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.put("rate", this.rate);
        }
		return mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap(Map<String, Object> mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap) {

        // 分段计息维度
        if (super.isNotEmpty(mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.get("segm_interest_dim"))) {
            this.segm_interest_dim = (String) mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.get("segm_interest_dim");
        }

        // 利率档次
        if (super.isNotEmpty(mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.get("threshold"))) {
            this.threshold = (String) mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.get("threshold");
        }

        // 当前利率
        if (super.isNotEmpty(mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.get("rate"))) {
            this.rate = (String) mshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap.get("rate");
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
        if (super.isNotEmpty(this.segm_interest_dim) && this.segm_interest_dim.length() > 1) {
            super.setMessage("该请求参数segm_interest_dim:[" + this.segm_interest_dim + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.threshold) && this.threshold.length() > 20) {
            super.setMessage("该请求参数threshold:[" + this.threshold + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.rate) && this.rate.length() > 18) {
            super.setMessage("该请求参数rate:[" + this.rate + "]超过规定最大长度（18位）！");
            return false;
        }
		return true;
	}

}
