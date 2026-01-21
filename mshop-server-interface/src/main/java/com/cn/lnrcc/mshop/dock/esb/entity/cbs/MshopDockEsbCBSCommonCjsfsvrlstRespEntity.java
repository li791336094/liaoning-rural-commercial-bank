package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统系统报文头--通用--场景收费服务列表--应答--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCBSCommonCjsfsvrlstRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 场景代码 */
    private String changjdm = null;

    /** 场景描述 */
    private String changjms = null;

    /** 收费代码 */
    private String shoufdma = null;

    /** 收费名称 */
    private String shouflxm = null;

    /** 实收金额 */
    private String shisjine = null;

    /** 应收金额 */
    private String yingsfje = null;

    /** 优惠比例 */
    private String zuizyhbl = null;

    /** 费用应收金额 */
    private String feiyysje = null;

    /** 优惠金额 */
    private String youhjine = null;

    /** 客户账号 */
    private String kehuzhao = null;

    /** 顺序号 */
    private String shuxuhao = null;

    /** 数量 */
    private String shuliang = null;

    /** 指定收费金额 */
    private String zhidsfje = null;

    /** 账户余额 */
    private String zhanghye = null;

	/**
	 * @return 场景代码
	 */
	public String getChangjdm() {
		return this.changjdm;
	}

	/**
	 * @param 场景代码
	 */
	public void setChangjdm(String changjdm) {
		this.changjdm = changjdm;
	}

	/**
	 * @return 场景描述
	 */
	public String getChangjms() {
		return this.changjms;
	}

	/**
	 * @param 场景描述
	 */
	public void setChangjms(String changjms) {
		this.changjms = changjms;
	}

	/**
	 * @return 收费代码
	 */
	public String getShoufdma() {
		return this.shoufdma;
	}

	/**
	 * @param 收费代码
	 */
	public void setShoufdma(String shoufdma) {
		this.shoufdma = shoufdma;
	}

	/**
	 * @return 收费名称
	 */
	public String getShouflxm() {
		return this.shouflxm;
	}

	/**
	 * @param 收费名称
	 */
	public void setShouflxm(String shouflxm) {
		this.shouflxm = shouflxm;
	}

	/**
	 * @return 实收金额
	 */
	public String getShisjine() {
		return this.shisjine;
	}

	/**
	 * @param 实收金额
	 */
	public void setShisjine(String shisjine) {
		this.shisjine = shisjine;
	}

	/**
	 * @return 应收金额
	 */
	public String getYingsfje() {
		return this.yingsfje;
	}

	/**
	 * @param 应收金额
	 */
	public void setYingsfje(String yingsfje) {
		this.yingsfje = yingsfje;
	}

	/**
	 * @return 优惠比例
	 */
	public String getZuizyhbl() {
		return this.zuizyhbl;
	}

	/**
	 * @param 优惠比例
	 */
	public void setZuizyhbl(String zuizyhbl) {
		this.zuizyhbl = zuizyhbl;
	}

	/**
	 * @return 费用应收金额
	 */
	public String getFeiyysje() {
		return this.feiyysje;
	}

	/**
	 * @param 费用应收金额
	 */
	public void setFeiyysje(String feiyysje) {
		this.feiyysje = feiyysje;
	}

	/**
	 * @return 优惠金额
	 */
	public String getYouhjine() {
		return this.youhjine;
	}

	/**
	 * @param 优惠金额
	 */
	public void setYouhjine(String youhjine) {
		this.youhjine = youhjine;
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
	 * @return 数量
	 */
	public String getShuliang() {
		return this.shuliang;
	}

	/**
	 * @param 数量
	 */
	public void setShuliang(String shuliang) {
		this.shuliang = shuliang;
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
	 * @return 账户余额
	 */
	public String getZhanghye() {
		return this.zhanghye;
	}

	/**
	 * @param 账户余额
	 */
	public void setZhanghye(String zhanghye) {
		this.zhanghye = zhanghye;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSCommonCjsfsvrlstRespEntityMap() {

		Map<String, Object> mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap = new HashMap<String, Object>();
        // 场景代码
        if (super.isNotEmpty(this.changjdm)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("changjdm", this.changjdm);
        }
        // 场景描述
        if (super.isNotEmpty(this.changjms)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("changjms", this.changjms);
        }
        // 收费代码
        if (super.isNotEmpty(this.shoufdma)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("shoufdma", this.shoufdma);
        }
        // 收费名称
        if (super.isNotEmpty(this.shouflxm)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("shouflxm", this.shouflxm);
        }
        // 实收金额
        if (super.isNotEmpty(this.shisjine)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("shisjine", this.shisjine);
        }
        // 应收金额
        if (super.isNotEmpty(this.yingsfje)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("yingsfje", this.yingsfje);
        }
        // 优惠比例
        if (super.isNotEmpty(this.zuizyhbl)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("zuizyhbl", this.zuizyhbl);
        }
        // 费用应收金额
        if (super.isNotEmpty(this.feiyysje)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("feiyysje", this.feiyysje);
        }
        // 优惠金额
        if (super.isNotEmpty(this.youhjine)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("youhjine", this.youhjine);
        }
        // 客户账号
        if (super.isNotEmpty(this.kehuzhao)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("kehuzhao", this.kehuzhao);
        }
        // 顺序号
        if (super.isNotEmpty(this.shuxuhao)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("shuxuhao", this.shuxuhao);
        }
        // 数量
        if (super.isNotEmpty(this.shuliang)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("shuliang", this.shuliang);
        }
        // 指定收费金额
        if (super.isNotEmpty(this.zhidsfje)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("zhidsfje", this.zhidsfje);
        }
        // 账户余额
        if (super.isNotEmpty(this.zhanghye)) {
            mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.put("zhanghye", this.zhanghye);
        }
		return mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSCommonCjsfsvrlstRespEntityMap(Map<String, Object> mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap) {

        // 场景代码
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("changjdm"))) {
            this.changjdm = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("changjdm");
        }

        // 场景描述
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("changjms"))) {
            this.changjms = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("changjms");
        }

        // 收费代码
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shoufdma"))) {
            this.shoufdma = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shoufdma");
        }

        // 收费名称
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shouflxm"))) {
            this.shouflxm = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shouflxm");
        }

        // 实收金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shisjine"))) {
            this.shisjine = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shisjine");
        }

        // 应收金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("yingsfje"))) {
            this.yingsfje = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("yingsfje");
        }

        // 优惠比例
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("zuizyhbl"))) {
            this.zuizyhbl = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("zuizyhbl");
        }

        // 费用应收金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("feiyysje"))) {
            this.feiyysje = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("feiyysje");
        }

        // 优惠金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("youhjine"))) {
            this.youhjine = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("youhjine");
        }

        // 客户账号
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("kehuzhao"))) {
            this.kehuzhao = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("kehuzhao");
        }

        // 顺序号
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shuxuhao"))) {
            this.shuxuhao = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shuxuhao");
        }

        // 数量
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shuliang"))) {
            this.shuliang = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("shuliang");
        }

        // 指定收费金额
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("zhidsfje"))) {
            this.zhidsfje = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("zhidsfje");
        }

        // 账户余额
        if (super.isNotEmpty(mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("zhanghye"))) {
            this.zhanghye = (String) mshopDockEsbCBSCommonCjsfsvrlstRespEntityMap.get("zhanghye");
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
        if (super.isNotEmpty(this.changjdm) && this.changjdm.length() > 10) {
            super.setMessage("该请求参数changjdm:[" + this.changjdm + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.changjms) && this.changjms.length() > 1000) {
            super.setMessage("该请求参数changjms:[" + this.changjms + "]超过规定最大长度（1000位）！");
            return false;
        }
        if (super.isNotEmpty(this.shoufdma) && this.shoufdma.length() > 8) {
            super.setMessage("该请求参数shoufdma:[" + this.shoufdma + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.shouflxm) && this.shouflxm.length() > 500) {
            super.setMessage("该请求参数shouflxm:[" + this.shouflxm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.shisjine) && this.shisjine.length() > 17) {
            super.setMessage("该请求参数shisjine:[" + this.shisjine + "]超过规定最大长度（17位）！");
            return false;
        }
        if (super.isNotEmpty(this.yingsfje) && this.yingsfje.length() > 17) {
            super.setMessage("该请求参数yingsfje:[" + this.yingsfje + "]超过规定最大长度（17位）！");
            return false;
        }
        if (super.isNotEmpty(this.zuizyhbl) && this.zuizyhbl.length() > 12) {
            super.setMessage("该请求参数zuizyhbl:[" + this.zuizyhbl + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.feiyysje) && this.feiyysje.length() > 21) {
            super.setMessage("该请求参数feiyysje:[" + this.feiyysje + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.youhjine) && this.youhjine.length() > 17) {
            super.setMessage("该请求参数youhjine:[" + this.youhjine + "]超过规定最大长度（17位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehuzhao) && this.kehuzhao.length() > 35) {
            super.setMessage("该请求参数kehuzhao:[" + this.kehuzhao + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.shuxuhao) && this.shuxuhao.length() > 8) {
            super.setMessage("该请求参数shuxuhao:[" + this.shuxuhao + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.shuliang) && this.shuliang.length() > 8) {
            super.setMessage("该请求参数shuliang:[" + this.shuliang + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhidsfje) && this.zhidsfje.length() > 21) {
            super.setMessage("该请求参数zhidsfje:[" + this.zhidsfje + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhanghye) && this.zhanghye.length() > 21) {
            super.setMessage("该请求参数zhanghye:[" + this.zhanghye + "]超过规定最大长度（21位）！");
            return false;
        }
		return true;
	}

}
