package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001801-机构信息查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001801ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String branchnum = null;

    /** 机构名称 */
    private String branchname = null;

    /** 机构简称 */
    private String branchabbr = null;

    /** 机构地址 */
    private String branchaddr = null;

    /** 机构电话 */
    private String branchcontactphone = null;

    /** 机构级别 */
    private String branchlevel = null;

    /** 机构经度 */
    private String branchlong = null;

    /** 机构维度 */
    private String branchlati = null;

    /** 机构标志 */
    private String brancflag = null;

	/**
	 * @return 机构号
	 */
	public String getBranchnum() {
		return this.branchnum;
	}

	/**
	 * @param 机构号
	 */
	public void setBranchnum(String branchnum) {
		this.branchnum = branchnum;
	}

	/**
	 * @return 机构名称
	 */
	public String getBranchname() {
		return this.branchname;
	}

	/**
	 * @param 机构名称
	 */
	public void setBranchname(String branchname) {
		this.branchname = branchname;
	}

	/**
	 * @return 机构简称
	 */
	public String getBranchabbr() {
		return this.branchabbr;
	}

	/**
	 * @param 机构简称
	 */
	public void setBranchabbr(String branchabbr) {
		this.branchabbr = branchabbr;
	}

	/**
	 * @return 机构地址
	 */
	public String getBranchaddr() {
		return this.branchaddr;
	}

	/**
	 * @param 机构地址
	 */
	public void setBranchaddr(String branchaddr) {
		this.branchaddr = branchaddr;
	}

	/**
	 * @return 机构电话
	 */
	public String getBranchcontactphone() {
		return this.branchcontactphone;
	}

	/**
	 * @param 机构电话
	 */
	public void setBranchcontactphone(String branchcontactphone) {
		this.branchcontactphone = branchcontactphone;
	}

	/**
	 * @return 机构级别
	 */
	public String getBranchlevel() {
		return this.branchlevel;
	}

	/**
	 * @param 机构级别
	 */
	public void setBranchlevel(String branchlevel) {
		this.branchlevel = branchlevel;
	}

	/**
	 * @return 机构经度
	 */
	public String getBranchlong() {
		return this.branchlong;
	}

	/**
	 * @param 机构经度
	 */
	public void setBranchlong(String branchlong) {
		this.branchlong = branchlong;
	}

	/**
	 * @return 机构维度
	 */
	public String getBranchlati() {
		return this.branchlati;
	}

	/**
	 * @param 机构维度
	 */
	public void setBranchlati(String branchlati) {
		this.branchlati = branchlati;
	}

	/**
	 * @return 机构标志
	 */
	public String getBrancflag() {
		return this.brancflag;
	}

	/**
	 * @param 机构标志
	 */
	public void setBrancflag(String brancflag) {
		this.brancflag = brancflag;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001801ListRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001801ListRespEntityMap = new HashMap<String, Object>();
        // 机构号
        if (super.isNotEmpty(this.branchnum)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchnum", this.branchnum);
        }
        // 机构名称
        if (super.isNotEmpty(this.branchname)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchname", this.branchname);
        }
        // 机构简称
        if (super.isNotEmpty(this.branchabbr)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchabbr", this.branchabbr);
        }
        // 机构地址
        if (super.isNotEmpty(this.branchaddr)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchaddr", this.branchaddr);
        }
        // 机构电话
        if (super.isNotEmpty(this.branchcontactphone)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchcontactphone", this.branchcontactphone);
        }
        // 机构级别
        if (super.isNotEmpty(this.branchlevel)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchlevel", this.branchlevel);
        }
        // 机构经度
        if (super.isNotEmpty(this.branchlong)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchlong", this.branchlong);
        }
        // 机构维度
        if (super.isNotEmpty(this.branchlati)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("branchlati", this.branchlati);
        }
        // 机构标志
        if (super.isNotEmpty(this.brancflag)) {
            mshopDockEsbBSSC023001801ListRespEntityMap.put("brancflag", this.brancflag);
        }
		return mshopDockEsbBSSC023001801ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001801ListRespEntityMap(Map<String, Object> mshopDockEsbBSSC023001801ListRespEntityMap) {

        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchnum"))) {
            this.branchnum = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchnum");
        }

        // 机构名称
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchname"))) {
            this.branchname = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchname");
        }

        // 机构简称
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchabbr"))) {
            this.branchabbr = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchabbr");
        }

        // 机构地址
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchaddr"))) {
            this.branchaddr = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchaddr");
        }

        // 机构电话
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchcontactphone"))) {
            this.branchcontactphone = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchcontactphone");
        }

        // 机构级别
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchlevel"))) {
            this.branchlevel = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchlevel");
        }

        // 机构经度
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchlong"))) {
            this.branchlong = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchlong");
        }

        // 机构维度
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("branchlati"))) {
            this.branchlati = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("branchlati");
        }

        // 机构标志
        if (super.isNotEmpty(mshopDockEsbBSSC023001801ListRespEntityMap.get("brancflag"))) {
            this.brancflag = (String) mshopDockEsbBSSC023001801ListRespEntityMap.get("brancflag");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001801ListRespEntity(MshopDockEsbBSSC023001801ListRespEntity mshopDockEsbBSSC023001801ListRespEntity) {

        // 机构号
        this.branchnum = mshopDockEsbBSSC023001801ListRespEntity.getBranchnum();

        // 机构名称
        this.branchname = mshopDockEsbBSSC023001801ListRespEntity.getBranchname();

        // 机构简称
        this.branchabbr = mshopDockEsbBSSC023001801ListRespEntity.getBranchabbr();

        // 机构地址
        this.branchaddr = mshopDockEsbBSSC023001801ListRespEntity.getBranchaddr();

        // 机构电话
        this.branchcontactphone = mshopDockEsbBSSC023001801ListRespEntity.getBranchcontactphone();

        // 机构级别
        this.branchlevel = mshopDockEsbBSSC023001801ListRespEntity.getBranchlevel();

        // 机构经度
        this.branchlong = mshopDockEsbBSSC023001801ListRespEntity.getBranchlong();

        // 机构维度
        this.branchlati = mshopDockEsbBSSC023001801ListRespEntity.getBranchlati();

        // 机构标志
        this.brancflag = mshopDockEsbBSSC023001801ListRespEntity.getBrancflag();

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
        if (super.isNotEmpty(this.branchnum) && this.branchnum.length() > 10) {
            super.setMessage("该请求参数branchnum:[" + this.branchnum + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.branchname) && this.branchname.length() > 256) {
            super.setMessage("该请求参数branchname:[" + this.branchname + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.branchabbr) && this.branchabbr.length() > 60) {
            super.setMessage("该请求参数branchabbr:[" + this.branchabbr + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.branchaddr) && this.branchaddr.length() > 200) {
            super.setMessage("该请求参数branchaddr:[" + this.branchaddr + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.branchcontactphone) && this.branchcontactphone.length() > 22) {
            super.setMessage("该请求参数branchcontactphone:[" + this.branchcontactphone + "]超过规定最大长度（22位）！");
            return false;
        }
        if (super.isNotEmpty(this.branchlevel) && this.branchlevel.length() > 8) {
            super.setMessage("该请求参数branchlevel:[" + this.branchlevel + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.branchlong) && this.branchlong.length() > 32) {
            super.setMessage("该请求参数branchlong:[" + this.branchlong + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.branchlati) && this.branchlati.length() > 32) {
            super.setMessage("该请求参数branchlati:[" + this.branchlati + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.brancflag) && this.brancflag.length() > 8) {
            super.setMessage("该请求参数brancflag:[" + this.brancflag + "]超过规定最大长度（8位）！");
            return false;
        }
		return true;
	}

}
