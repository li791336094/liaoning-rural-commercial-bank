package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--应答--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonDalrinfoRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 代理人标志 */
    private String dlrbiaoz = null;

    /** 代理人证件种类 */
    private String dlzjzlei = null;

    /** 代理人证件号码 */
    private String dailrzjh = null;

    /** 代理人名称 */
    private String dailremc = null;

    /** 代理人联系电话 */
    private String dlrdhhma = null;

    /** 代理人备注信息 */
    private String dlrbzxxi = null;

    /** 代理人证件有效期 */
    private String dlrzjyxq = null;

    /** 代理人国籍 */
    private String dlrguobd = null;

    /** 代理人关系 */
    private String dailirgx = null;

    /** 代理事由 */
    private String dailishy = null;

    /** 代理人类别 */
    private String dailirlb = null;

    /** 代理人性别 */
    private String dailirxb = null;

    /** 代理人地址 */
    private String dailirdz = null;

    /** 代理人职业 */
    private String dailirzy = null;

	/**
	 * @return 代理人标志
	 */
	public String getDlrbiaoz() {
		return this.dlrbiaoz;
	}

	/**
	 * @param 代理人标志
	 */
	public void setDlrbiaoz(String dlrbiaoz) {
		this.dlrbiaoz = dlrbiaoz;
	}

	/**
	 * @return 代理人证件种类
	 */
	public String getDlzjzlei() {
		return this.dlzjzlei;
	}

	/**
	 * @param 代理人证件种类
	 */
	public void setDlzjzlei(String dlzjzlei) {
		this.dlzjzlei = dlzjzlei;
	}

	/**
	 * @return 代理人证件号码
	 */
	public String getDailrzjh() {
		return this.dailrzjh;
	}

	/**
	 * @param 代理人证件号码
	 */
	public void setDailrzjh(String dailrzjh) {
		this.dailrzjh = dailrzjh;
	}

	/**
	 * @return 代理人名称
	 */
	public String getDailremc() {
		return this.dailremc;
	}

	/**
	 * @param 代理人名称
	 */
	public void setDailremc(String dailremc) {
		this.dailremc = dailremc;
	}

	/**
	 * @return 代理人联系电话
	 */
	public String getDlrdhhma() {
		return this.dlrdhhma;
	}

	/**
	 * @param 代理人联系电话
	 */
	public void setDlrdhhma(String dlrdhhma) {
		this.dlrdhhma = dlrdhhma;
	}

	/**
	 * @return 代理人备注信息
	 */
	public String getDlrbzxxi() {
		return this.dlrbzxxi;
	}

	/**
	 * @param 代理人备注信息
	 */
	public void setDlrbzxxi(String dlrbzxxi) {
		this.dlrbzxxi = dlrbzxxi;
	}

	/**
	 * @return 代理人证件有效期
	 */
	public String getDlrzjyxq() {
		return this.dlrzjyxq;
	}

	/**
	 * @param 代理人证件有效期
	 */
	public void setDlrzjyxq(String dlrzjyxq) {
		this.dlrzjyxq = dlrzjyxq;
	}

	/**
	 * @return 代理人国籍
	 */
	public String getDlrguobd() {
		return this.dlrguobd;
	}

	/**
	 * @param 代理人国籍
	 */
	public void setDlrguobd(String dlrguobd) {
		this.dlrguobd = dlrguobd;
	}

	/**
	 * @return 代理人关系
	 */
	public String getDailirgx() {
		return this.dailirgx;
	}

	/**
	 * @param 代理人关系
	 */
	public void setDailirgx(String dailirgx) {
		this.dailirgx = dailirgx;
	}

	/**
	 * @return 代理事由
	 */
	public String getDailishy() {
		return this.dailishy;
	}

	/**
	 * @param 代理事由
	 */
	public void setDailishy(String dailishy) {
		this.dailishy = dailishy;
	}

	/**
	 * @return 代理人类别
	 */
	public String getDailirlb() {
		return this.dailirlb;
	}

	/**
	 * @param 代理人类别
	 */
	public void setDailirlb(String dailirlb) {
		this.dailirlb = dailirlb;
	}

	/**
	 * @return 代理人性别
	 */
	public String getDailirxb() {
		return this.dailirxb;
	}

	/**
	 * @param 代理人性别
	 */
	public void setDailirxb(String dailirxb) {
		this.dailirxb = dailirxb;
	}

	/**
	 * @return 代理人地址
	 */
	public String getDailirdz() {
		return this.dailirdz;
	}

	/**
	 * @param 代理人地址
	 */
	public void setDailirdz(String dailirdz) {
		this.dailirdz = dailirdz;
	}

	/**
	 * @return 代理人职业
	 */
	public String getDailirzy() {
		return this.dailirzy;
	}

	/**
	 * @param 代理人职业
	 */
	public void setDailirzy(String dailirzy) {
		this.dailirzy = dailirzy;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSCommonDalrinfoRespEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonDalrinfoRespEntityMap = new HashMap<String, Object>();
        // 代理人标志
        if (super.isNotEmpty(this.dlrbiaoz)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dlrbiaoz", this.dlrbiaoz);
        }
        // 代理人证件种类
        if (super.isNotEmpty(this.dlzjzlei)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dlzjzlei", this.dlzjzlei);
        }
        // 代理人证件号码
        if (super.isNotEmpty(this.dailrzjh)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailrzjh", this.dailrzjh);
        }
        // 代理人名称
        if (super.isNotEmpty(this.dailremc)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailremc", this.dailremc);
        }
        // 代理人联系电话
        if (super.isNotEmpty(this.dlrdhhma)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dlrdhhma", this.dlrdhhma);
        }
        // 代理人备注信息
        if (super.isNotEmpty(this.dlrbzxxi)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dlrbzxxi", this.dlrbzxxi);
        }
        // 代理人证件有效期
        if (super.isNotEmpty(this.dlrzjyxq)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dlrzjyxq", this.dlrzjyxq);
        }
        // 代理人国籍
        if (super.isNotEmpty(this.dlrguobd)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dlrguobd", this.dlrguobd);
        }
        // 代理人关系
        if (super.isNotEmpty(this.dailirgx)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailirgx", this.dailirgx);
        }
        // 代理事由
        if (super.isNotEmpty(this.dailishy)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailishy", this.dailishy);
        }
        // 代理人类别
        if (super.isNotEmpty(this.dailirlb)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailirlb", this.dailirlb);
        }
        // 代理人性别
        if (super.isNotEmpty(this.dailirxb)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailirxb", this.dailirxb);
        }
        // 代理人地址
        if (super.isNotEmpty(this.dailirdz)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailirdz", this.dailirdz);
        }
        // 代理人职业
        if (super.isNotEmpty(this.dailirzy)) {
            mshopDockEsbCBSCommonDalrinfoRespEntityMap.put("dailirzy", this.dailirzy);
        }
		return mshopDockEsbCBSCommonDalrinfoRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonDalrinfoRespEntityMap(Map<String, Object> mshopDockEsbCBSCommonDalrinfoRespEntityMap) {

        // 代理人标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrbiaoz"))) {
            this.dlrbiaoz = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrbiaoz");
        }

        // 代理人证件种类
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlzjzlei"))) {
            this.dlzjzlei = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlzjzlei");
        }

        // 代理人证件号码
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailrzjh"))) {
            this.dailrzjh = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailrzjh");
        }

        // 代理人名称
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailremc"))) {
            this.dailremc = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailremc");
        }

        // 代理人联系电话
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrdhhma"))) {
            this.dlrdhhma = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrdhhma");
        }

        // 代理人备注信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrbzxxi"))) {
            this.dlrbzxxi = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrbzxxi");
        }

        // 代理人证件有效期
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrzjyxq"))) {
            this.dlrzjyxq = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrzjyxq");
        }

        // 代理人国籍
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrguobd"))) {
            this.dlrguobd = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dlrguobd");
        }

        // 代理人关系
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirgx"))) {
            this.dailirgx = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirgx");
        }

        // 代理事由
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailishy"))) {
            this.dailishy = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailishy");
        }

        // 代理人类别
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirlb"))) {
            this.dailirlb = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirlb");
        }

        // 代理人性别
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirxb"))) {
            this.dailirxb = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirxb");
        }

        // 代理人地址
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirdz"))) {
            this.dailirdz = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirdz");
        }

        // 代理人职业
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirzy"))) {
            this.dailirzy = (String) mshopDockEsbCBSCommonDalrinfoRespEntityMap.get("dailirzy");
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
        if (super.isNotEmpty(this.dlrbiaoz) && this.dlrbiaoz.length() > 1) {
            super.setMessage("该请求参数dlrbiaoz:[" + this.dlrbiaoz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dlzjzlei) && this.dlzjzlei.length() > 6) {
            super.setMessage("该请求参数dlzjzlei:[" + this.dlzjzlei + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailrzjh) && this.dailrzjh.length() > 80) {
            super.setMessage("该请求参数dailrzjh:[" + this.dailrzjh + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailremc) && this.dailremc.length() > 500) {
            super.setMessage("该请求参数dailremc:[" + this.dailremc + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.dlrdhhma) && this.dlrdhhma.length() > 40) {
            super.setMessage("该请求参数dlrdhhma:[" + this.dlrdhhma + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.dlrbzxxi) && this.dlrbzxxi.length() > 1000) {
            super.setMessage("该请求参数dlrbzxxi:[" + this.dlrbzxxi + "]超过规定最大长度（1000位）！");
            return false;
        }
        if (super.isNotEmpty(this.dlrzjyxq) && this.dlrzjyxq.length() > 8) {
            super.setMessage("该请求参数dlrzjyxq:[" + this.dlrzjyxq + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.dlrguobd) && this.dlrguobd.length() > 3) {
            super.setMessage("该请求参数dlrguobd:[" + this.dlrguobd + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailirgx) && this.dailirgx.length() > 1) {
            super.setMessage("该请求参数dailirgx:[" + this.dailirgx + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailishy) && this.dailishy.length() > 1) {
            super.setMessage("该请求参数dailishy:[" + this.dailishy + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailirlb) && this.dailirlb.length() > 2) {
            super.setMessage("该请求参数dailirlb:[" + this.dailirlb + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailirxb) && this.dailirxb.length() > 2) {
            super.setMessage("该请求参数dailirxb:[" + this.dailirxb + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailirdz) && this.dailirdz.length() > 500) {
            super.setMessage("该请求参数dailirdz:[" + this.dailirdz + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.dailirzy) && this.dailirzy.length() > 10) {
            super.setMessage("该请求参数dailirzy:[" + this.dailirzy + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
