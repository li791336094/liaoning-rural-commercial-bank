package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--代理人信息--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonDalrinfoReqEntity extends BaseEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbCBSCommonDalrinfoReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonDalrinfoReqEntityMap = new HashMap<String, Object>();
        // 代理人标志
        if (super.isNotEmpty(this.dlrbiaoz)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dlrbiaoz", this.dlrbiaoz);
        }
        // 代理人证件种类
        if (super.isNotEmpty(this.dlzjzlei)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dlzjzlei", this.dlzjzlei);
        }
        // 代理人证件号码
        if (super.isNotEmpty(this.dailrzjh)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailrzjh", this.dailrzjh);
        }
        // 代理人名称
        if (super.isNotEmpty(this.dailremc)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailremc", this.dailremc);
        }
        // 代理人联系电话
        if (super.isNotEmpty(this.dlrdhhma)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dlrdhhma", this.dlrdhhma);
        }
        // 代理人备注信息
        if (super.isNotEmpty(this.dlrbzxxi)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dlrbzxxi", this.dlrbzxxi);
        }
        // 代理人证件有效期
        if (super.isNotEmpty(this.dlrzjyxq)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dlrzjyxq", this.dlrzjyxq);
        }
        // 代理人国籍
        if (super.isNotEmpty(this.dlrguobd)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dlrguobd", this.dlrguobd);
        }
        // 代理人关系
        if (super.isNotEmpty(this.dailirgx)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailirgx", this.dailirgx);
        }
        // 代理事由
        if (super.isNotEmpty(this.dailishy)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailishy", this.dailishy);
        }
        // 代理人类别
        if (super.isNotEmpty(this.dailirlb)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailirlb", this.dailirlb);
        }
        // 代理人性别
        if (super.isNotEmpty(this.dailirxb)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailirxb", this.dailirxb);
        }
        // 代理人地址
        if (super.isNotEmpty(this.dailirdz)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailirdz", this.dailirdz);
        }
        // 代理人职业
        if (super.isNotEmpty(this.dailirzy)) {
            mshopDockEsbCBSCommonDalrinfoReqEntityMap.put("dailirzy", this.dailirzy);
        }
		return mshopDockEsbCBSCommonDalrinfoReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonDalrinfoReqEntityMap(Map<String, Object> mshopDockEsbCBSCommonDalrinfoReqEntityMap) {

        // 代理人标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrbiaoz"))) {
            this.dlrbiaoz = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrbiaoz");
        }

        // 代理人证件种类
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlzjzlei"))) {
            this.dlzjzlei = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlzjzlei");
        }

        // 代理人证件号码
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailrzjh"))) {
            this.dailrzjh = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailrzjh");
        }

        // 代理人名称
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailremc"))) {
            this.dailremc = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailremc");
        }

        // 代理人联系电话
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrdhhma"))) {
            this.dlrdhhma = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrdhhma");
        }

        // 代理人备注信息
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrbzxxi"))) {
            this.dlrbzxxi = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrbzxxi");
        }

        // 代理人证件有效期
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrzjyxq"))) {
            this.dlrzjyxq = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrzjyxq");
        }

        // 代理人国籍
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrguobd"))) {
            this.dlrguobd = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dlrguobd");
        }

        // 代理人关系
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirgx"))) {
            this.dailirgx = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirgx");
        }

        // 代理事由
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailishy"))) {
            this.dailishy = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailishy");
        }

        // 代理人类别
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirlb"))) {
            this.dailirlb = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirlb");
        }

        // 代理人性别
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirxb"))) {
            this.dailirxb = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirxb");
        }

        // 代理人地址
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirdz"))) {
            this.dailirdz = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirdz");
        }

        // 代理人职业
        if (super.isNotEmpty(mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirzy"))) {
            this.dailirzy = (String) mshopDockEsbCBSCommonDalrinfoReqEntityMap.get("dailirzy");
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
