package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-S013000602-机构信息模糊查询V1.1.xlsx
 */
public class MshopDockEsbCBSS013000602ReqEntity extends MshopDockEsbCBSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构中文名称 */
    private String jigouzwm = null;

    /** 机构号 */
    private String jigouhao = null;

    /** 机构开机标志 */
    private String jigkjbzh = null;

    /** 机构日结标记 */
    private String jgrjiebz = null;

    /** 起始笔数 */
    private String qishibis = null;

    /** 查询笔数 */
    private String chxunbis = null;

    /** 查询范围标志 */
    private String chaxfanw = null;

    /** 自贸区标志 */
    private String zmaoqubz = null;

    /** 村镇银行村志 */
    private String cunzyhbz = null;

    /** 机构启用状态 */
    private String jgouztai = null;

    /** 法人代码 */
    private String farendma = null;

	/**
	 * @return 机构中文名称
	 */
	public String getJigouzwm() {
		return this.jigouzwm;
	}

	/**
	 * @param 机构中文名称
	 */
	public void setJigouzwm(String jigouzwm) {
		this.jigouzwm = jigouzwm;
	}

	/**
	 * @return 机构号
	 */
	public String getJigouhao() {
		return this.jigouhao;
	}

	/**
	 * @param 机构号
	 */
	public void setJigouhao(String jigouhao) {
		this.jigouhao = jigouhao;
	}

	/**
	 * @return 机构开机标志
	 */
	public String getJigkjbzh() {
		return this.jigkjbzh;
	}

	/**
	 * @param 机构开机标志
	 */
	public void setJigkjbzh(String jigkjbzh) {
		this.jigkjbzh = jigkjbzh;
	}

	/**
	 * @return 机构日结标记
	 */
	public String getJgrjiebz() {
		return this.jgrjiebz;
	}

	/**
	 * @param 机构日结标记
	 */
	public void setJgrjiebz(String jgrjiebz) {
		this.jgrjiebz = jgrjiebz;
	}

	/**
	 * @return 起始笔数
	 */
	public String getQishibis() {
		return this.qishibis;
	}

	/**
	 * @param 起始笔数
	 */
	public void setQishibis(String qishibis) {
		this.qishibis = qishibis;
	}

	/**
	 * @return 查询笔数
	 */
	public String getChxunbis() {
		return this.chxunbis;
	}

	/**
	 * @param 查询笔数
	 */
	public void setChxunbis(String chxunbis) {
		this.chxunbis = chxunbis;
	}

	/**
	 * @return 查询范围标志
	 */
	public String getChaxfanw() {
		return this.chaxfanw;
	}

	/**
	 * @param 查询范围标志
	 */
	public void setChaxfanw(String chaxfanw) {
		this.chaxfanw = chaxfanw;
	}

	/**
	 * @return 自贸区标志
	 */
	public String getZmaoqubz() {
		return this.zmaoqubz;
	}

	/**
	 * @param 自贸区标志
	 */
	public void setZmaoqubz(String zmaoqubz) {
		this.zmaoqubz = zmaoqubz;
	}

	/**
	 * @return 村镇银行村志
	 */
	public String getCunzyhbz() {
		return this.cunzyhbz;
	}

	/**
	 * @param 村镇银行村志
	 */
	public void setCunzyhbz(String cunzyhbz) {
		this.cunzyhbz = cunzyhbz;
	}

	/**
	 * @return 机构启用状态
	 */
	public String getJgouztai() {
		return this.jgouztai;
	}

	/**
	 * @param 机构启用状态
	 */
	public void setJgouztai(String jgouztai) {
		this.jgouztai = jgouztai;
	}

	/**
	 * @return 法人代码
	 */
	public String getFarendma() {
		return this.farendma;
	}

	/**
	 * @param 法人代码
	 */
	public void setFarendma(String farendma) {
		this.farendma = farendma;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSS013000602ReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSS013000602ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSS013000602ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSS013000602ReqEntityMapAppHead = super.getMshopDockEsbCBSCommonReqEntityMap();
        if (mshopDockEsbCBSS013000602ReqEntityMapAppHead != null
        		&& !mshopDockEsbCBSS013000602ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSS013000602ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("AppHead", mshopDockEsbCBSS013000602ReqEntityMapAppHead);
        }
        // 机构中文名称
        if (super.isNotEmpty(this.jigouzwm)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("jigouzwm", this.jigouzwm);
        }
        // 机构号
        if (super.isNotEmpty(this.jigouhao)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("jigouhao", this.jigouhao);
        }
        // 机构开机标志
        if (super.isNotEmpty(this.jigkjbzh)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("jigkjbzh", this.jigkjbzh);
        }
        // 机构日结标记
        if (super.isNotEmpty(this.jgrjiebz)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("jgrjiebz", this.jgrjiebz);
        }
        // 起始笔数
        mshopDockEsbCBSS013000602ReqEntityMapBody.put("qishibis", this.qishibis);
        // 查询笔数
        mshopDockEsbCBSS013000602ReqEntityMapBody.put("chxunbis", this.chxunbis);
        // 查询范围标志
        if (super.isNotEmpty(this.chaxfanw)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("chaxfanw", this.chaxfanw);
        }
        // 自贸区标志
        if (super.isNotEmpty(this.zmaoqubz)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("zmaoqubz", this.zmaoqubz);
        }
        // 村镇银行村志
        if (super.isNotEmpty(this.cunzyhbz)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("cunzyhbz", this.cunzyhbz);
        }
        // 机构启用状态
        if (super.isNotEmpty(this.jgouztai)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("jgouztai", this.jgouztai);
        }
        // 法人代码
        if (super.isNotEmpty(this.farendma)) {
            mshopDockEsbCBSS013000602ReqEntityMapBody.put("farendma", this.farendma);
        }
        mshopDockEsbCBSS013000602ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCBSS013000602ReqEntityMap.put("Body", mshopDockEsbCBSS013000602ReqEntityMapBody);
		return mshopDockEsbCBSS013000602ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSS013000602ReqEntityMap(Map<String, Object> mshopDockEsbCBSS013000602ReqEntityMap) {

        Map<String, Object> mshopDockEsbCBSS013000602ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCBSS013000602ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCBSS013000602ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCBSS013000602ReqEntityMap.get("Body");
        if (mshopDockEsbCBSS013000602ReqEntityMapHead != null
        		&& !mshopDockEsbCBSS013000602ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCBSS013000602ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCBSS013000602ReqEntityMapHead);
        }
        if (mshopDockEsbCBSS013000602ReqEntityMapBody == null
        		|| mshopDockEsbCBSS013000602ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCBSS013000602ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCBSS013000602ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCBSS013000602ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCBSS013000602ReqEntityMapAppHead != null
        		&& !mshopDockEsbCBSS013000602ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSS013000602ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbCBSCommonReqEntityMap(mshopDockEsbCBSS013000602ReqEntityMapAppHead);
        }
        // 机构中文名称
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("jigouzwm"))) {
            this.jigouzwm = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("jigouzwm");
        }

        // 机构号
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("jigouhao"))) {
            this.jigouhao = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("jigouhao");
        }

        // 机构开机标志
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("jigkjbzh"))) {
            this.jigkjbzh = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("jigkjbzh");
        }

        // 机构日结标记
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("jgrjiebz"))) {
            this.jgrjiebz = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("jgrjiebz");
        }

        // 起始笔数
        this.qishibis = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("qishibis");
        // 查询笔数
        this.chxunbis = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("chxunbis");
        // 查询范围标志
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("chaxfanw"))) {
            this.chaxfanw = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("chaxfanw");
        }

        // 自贸区标志
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("zmaoqubz"))) {
            this.zmaoqubz = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("zmaoqubz");
        }

        // 村镇银行村志
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("cunzyhbz"))) {
            this.cunzyhbz = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("cunzyhbz");
        }

        // 机构启用状态
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("jgouztai"))) {
            this.jgouztai = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("jgouztai");
        }

        // 法人代码
        if (super.isNotEmpty(mshopDockEsbCBSS013000602ReqEntityMapBody.get("farendma"))) {
            this.farendma = (String) mshopDockEsbCBSS013000602ReqEntityMapBody.get("farendma");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.qishibis)) {
            super.setMessage("该请求参数qishibis为空！");
            return false;
        }
        if (super.isEmpty(this.chxunbis)) {
            super.setMessage("该请求参数chxunbis为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.jigouzwm) && this.jigouzwm.length() > 500) {
            super.setMessage("该请求参数jigouzwm:[" + this.jigouzwm + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigouhao) && this.jigouhao.length() > 12) {
            super.setMessage("该请求参数jigouhao:[" + this.jigouhao + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.jigkjbzh) && this.jigkjbzh.length() > 1) {
            super.setMessage("该请求参数jigkjbzh:[" + this.jigkjbzh + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jgrjiebz) && this.jgrjiebz.length() > 1) {
            super.setMessage("该请求参数jgrjiebz:[" + this.jgrjiebz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.qishibis) && this.qishibis.length() > 19) {
            super.setMessage("该请求参数qishibis:[" + this.qishibis + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.chxunbis) && this.chxunbis.length() > 19) {
            super.setMessage("该请求参数chxunbis:[" + this.chxunbis + "]超过规定最大长度（19位）！");
            return false;
        }
        if (super.isNotEmpty(this.chaxfanw) && this.chaxfanw.length() > 1) {
            super.setMessage("该请求参数chaxfanw:[" + this.chaxfanw + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.zmaoqubz) && this.zmaoqubz.length() > 1) {
            super.setMessage("该请求参数zmaoqubz:[" + this.zmaoqubz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.cunzyhbz) && this.cunzyhbz.length() > 1) {
            super.setMessage("该请求参数cunzyhbz:[" + this.cunzyhbz + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.jgouztai) && this.jgouztai.length() > 1) {
            super.setMessage("该请求参数jgouztai:[" + this.jgouztai + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.farendma) && this.farendma.length() > 4) {
            super.setMessage("该请求参数farendma:[" + this.farendma + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
