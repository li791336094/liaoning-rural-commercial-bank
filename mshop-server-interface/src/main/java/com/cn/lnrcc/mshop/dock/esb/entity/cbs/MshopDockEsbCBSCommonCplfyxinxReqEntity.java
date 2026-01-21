package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--费用信息--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonCplfyxinxReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 现转标志 */
    private String xianzhbz = null;

    /** 收费币种 */
    private String shoufbzh = null;

    /** 客户账号 */
    private String kehuzhao = null;

    /** 钞汇标志 */
    private String chaohubz = null;

    /** 顺序号 */
    private String shuxuhao = null;

    /** 现金项目代码 */
    private String xjinxmdm = null;

    /** 指定收费金额 */
    private String zhidsfje = null;

	/**
	 * @return 现转标志
	 */
	public String getXianzhbz() {
		return this.xianzhbz;
	}

	/**
	 * @param 现转标志
	 */
	public void setXianzhbz(String xianzhbz) {
		this.xianzhbz = xianzhbz;
	}

	/**
	 * @return 收费币种
	 */
	public String getShoufbzh() {
		return this.shoufbzh;
	}

	/**
	 * @param 收费币种
	 */
	public void setShoufbzh(String shoufbzh) {
		this.shoufbzh = shoufbzh;
	}

	/**
	 * @return 客户账号
	 */
	public String getKehuzhao() {
		return this.kehuzhao;
	}

	/**
	 * @param 客户账号
	 */
	public void setKehuzhao(String kehuzhao) {
		this.kehuzhao = kehuzhao;
	}

	/**
	 * @return 钞汇标志
	 */
	public String getChaohubz() {
		return this.chaohubz;
	}

	/**
	 * @param 钞汇标志
	 */
	public void setChaohubz(String chaohubz) {
		this.chaohubz = chaohubz;
	}

	/**
	 * @return 顺序号
	 */
	public String getShuxuhao() {
		return this.shuxuhao;
	}

	/**
	 * @param 顺序号
	 */
	public void setShuxuhao(String shuxuhao) {
		this.shuxuhao = shuxuhao;
	}

	/**
	 * @return 现金项目代码
	 */
	public String getXjinxmdm() {
		return this.xjinxmdm;
	}

	/**
	 * @param 现金项目代码
	 */
	public void setXjinxmdm(String xjinxmdm) {
		this.xjinxmdm = xjinxmdm;
	}

	/**
	 * @return 指定收费金额
	 */
	public String getZhidsfje() {
		return this.zhidsfje;
	}

	/**
	 * @param 指定收费金额
	 */
	public void setZhidsfje(String zhidsfje) {
		this.zhidsfje = zhidsfje;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSCommonCplfyxinxReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonCplfyxinxReqEntityMap = new HashMap<String, Object>();
        // 现转标志
        if (super.isNotEmpty(this.xianzhbz)) {
            mshopDockEsbCBSCommonCplfyxinxReqEntityMap.put("xianzhbz", this.xianzhbz);
        }
        // 收费币种
        if (super.isNotEmpty(this.shoufbzh)) {
            mshopDockEsbCBSCommonCplfyxinxReqEntityMap.put("shoufbzh", this.shoufbzh);
        }
        // 客户账号
        if (super.isNotEmpty(this.kehuzhao)) {
            mshopDockEsbCBSCommonCplfyxinxReqEntityMap.put("kehuzhao", this.kehuzhao);
        }
        // 钞汇标志
        if (super.isNotEmpty(this.chaohubz)) {
            mshopDockEsbCBSCommonCplfyxinxReqEntityMap.put("chaohubz", this.chaohubz);
        }
        // 顺序号
        if (super.isNotEmpty(this.shuxuhao)) {
            mshopDockEsbCBSCommonCplfyxinxReqEntityMap.put("shuxuhao", this.shuxuhao);
        }
        // 现金项目代码
        if (super.isNotEmpty(this.xjinxmdm)) {
            mshopDockEsbCBSCommonCplfyxinxReqEntityMap.put("xjinxmdm", this.xjinxmdm);
        }
        // 指定收费金额
        if (super.isNotEmpty(this.zhidsfje)) {
            mshopDockEsbCBSCommonCplfyxinxReqEntityMap.put("zhidsfje", this.zhidsfje);
        }
		return mshopDockEsbCBSCommonCplfyxinxReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonCplfyxinxReqEntityMap(Map<String, Object> mshopDockEsbCBSCommonCplfyxinxReqEntityMap) {

        // 现转标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("xianzhbz"))) {
            this.xianzhbz = (String) mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("xianzhbz");
        }

        // 收费币种
        if (super.isNotEmpty(mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("shoufbzh"))) {
            this.shoufbzh = (String) mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("shoufbzh");
        }

        // 客户账号
        if (super.isNotEmpty(mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("kehuzhao"))) {
            this.kehuzhao = (String) mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("kehuzhao");
        }

        // 钞汇标志
        if (super.isNotEmpty(mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("chaohubz"))) {
            this.chaohubz = (String) mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("chaohubz");
        }

        // 顺序号
        if (super.isNotEmpty(mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("shuxuhao"))) {
            this.shuxuhao = (String) mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("shuxuhao");
        }

        // 现金项目代码
        if (super.isNotEmpty(mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("xjinxmdm"))) {
            this.xjinxmdm = (String) mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("xjinxmdm");
        }

        // 指定收费金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("zhidsfje"))) {
            this.zhidsfje = (String) mshopDockEsbCBSCommonCplfyxinxReqEntityMap.get("zhidsfje");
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
        if (super.isNotEmpty(this.xianzhbz) && this.xianzhbz.length() > 1) {
            super.setMessage("该请求参数xianzhbz:[" + this.xianzhbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoufbzh) && this.shoufbzh.length() > 3) {
            super.setMessage("该请求参数shoufbzh:[" + this.shoufbzh + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhao) && this.kehuzhao.length() > 35) {
            super.setMessage("该请求参数kehuzhao:[" + this.kehuzhao + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaohubz) && this.chaohubz.length() > 1) {
            super.setMessage("该请求参数chaohubz:[" + this.chaohubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.shuxuhao) && this.shuxuhao.length() > 8) {
            super.setMessage("该请求参数shuxuhao:[" + this.shuxuhao + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.xjinxmdm) && this.xjinxmdm.length() > 12) {
            super.setMessage("该请求参数xjinxmdm:[" + this.xjinxmdm + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhidsfje) && this.zhidsfje.length() > 21) {
            super.setMessage("该请求参数zhidsfje:[" + this.zhidsfje + "]超过规定最大长度（21位）！");
            return false;
        }
		return true;
	}

}
