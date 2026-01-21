package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012000501-营销平台活动凭证领取V1.3.xlsx
 */
public class MshopDockEsbPMSG012000501RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 面额 */
    private String retu_demi = null;

    /** 物料编号 */
    private String material_seq = null;

	/**
	 * @return 面额
	 */
	public String getRetu_demi() {
		return this.retu_demi;
	}

	/**
	 * @param 面额
	 */
	public void setRetu_demi(String retu_demi) {
		this.retu_demi = retu_demi;
	}

	/**
	 * @return 物料编号
	 */
	public String getMaterial_seq() {
		return this.material_seq;
	}

	/**
	 * @param 物料编号
	 */
	public void setMaterial_seq(String material_seq) {
		this.material_seq = material_seq;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG012000501RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSG012000501RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG012000501RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG012000501RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSG012000501RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG012000501RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG012000501RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG012000501RespEntityMapBody.put("AppHead", mshopDockEsbPMSG012000501RespEntityMapAppHead);
        }
        // 面额
        if (super.isNotEmpty(this.retu_demi)) {
            mshopDockEsbPMSG012000501RespEntityMapBody.put("retu_demi", this.retu_demi);
        }
        // 物料编号
        if (super.isNotEmpty(this.material_seq)) {
            mshopDockEsbPMSG012000501RespEntityMapBody.put("material_seq", this.material_seq);
        }
        mshopDockEsbPMSG012000501RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG012000501RespEntityMap.put("Body", mshopDockEsbPMSG012000501RespEntityMapBody);
		return mshopDockEsbPMSG012000501RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG012000501RespEntityMap(Map<String, Object> mshopDockEsbPMSG012000501RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSG012000501RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG012000501RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG012000501RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG012000501RespEntityMap.get("Body");
        if (mshopDockEsbPMSG012000501RespEntityMapHead != null
        		&& !mshopDockEsbPMSG012000501RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG012000501RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG012000501RespEntityMapHead);
        }
        if (mshopDockEsbPMSG012000501RespEntityMapBody == null
        		|| mshopDockEsbPMSG012000501RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG012000501RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG012000501RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG012000501RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG012000501RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG012000501RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG012000501RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSG012000501RespEntityMapAppHead);
        }
        // 面额
        if (super.isNotEmpty(mshopDockEsbPMSG012000501RespEntityMapBody.get("retu_demi"))) {
            this.retu_demi = (String) mshopDockEsbPMSG012000501RespEntityMapBody.get("retu_demi");
        }

        // 物料编号
        if (super.isNotEmpty(mshopDockEsbPMSG012000501RespEntityMapBody.get("material_seq"))) {
            this.material_seq = (String) mshopDockEsbPMSG012000501RespEntityMapBody.get("material_seq");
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
        if (super.isNotEmpty(this.retu_demi) && this.retu_demi.length() > 18) {
            super.setMessage("该请求参数retu_demi:[" + this.retu_demi + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_seq) && this.material_seq.length() > 64) {
            super.setMessage("该请求参数material_seq:[" + this.material_seq + "]超过规定最大长度（64位）！");
            return false;
        }
		return true;
	}

}
