package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000116-通过联系方式查询客户V1.2.xlsx
 */
public class MshopDockEsbECIFC013000116ContmentListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户编号 */
    private String CustId = null;

    /** 中文名称 */
    private String Customname = null;

    /** 客户状态 */
    private String Custstatus = null;

    /** 开户机构编号 */
    private String Brc = null;

    /** 核查手机号 */
    private String Phne = null;

    /** 固定电话 */
    private String ContmethInfo = null;

    /** 证件类型 */
    private String IdentType = null;

    /** 证件号码 */
    private String IdentNo = null;

	/**
	 * @return 客户编号
	 */
	public String getCustId() {
		return this.CustId;
	}

	/**
	 * @param 客户编号
	 */
	public void setCustId(String CustId) {
		this.CustId = CustId;
	}

	/**
	 * @return 中文名称
	 */
	public String getCustomname() {
		return this.Customname;
	}

	/**
	 * @param 中文名称
	 */
	public void setCustomname(String Customname) {
		this.Customname = Customname;
	}

	/**
	 * @return 客户状态
	 */
	public String getCuststatus() {
		return this.Custstatus;
	}

	/**
	 * @param 客户状态
	 */
	public void setCuststatus(String Custstatus) {
		this.Custstatus = Custstatus;
	}

	/**
	 * @return 开户机构编号
	 */
	public String getBrc() {
		return this.Brc;
	}

	/**
	 * @param 开户机构编号
	 */
	public void setBrc(String Brc) {
		this.Brc = Brc;
	}

	/**
	 * @return 核查手机号
	 */
	public String getPhne() {
		return this.Phne;
	}

	/**
	 * @param 核查手机号
	 */
	public void setPhne(String Phne) {
		this.Phne = Phne;
	}

	/**
	 * @return 固定电话
	 */
	public String getContmethInfo() {
		return this.ContmethInfo;
	}

	/**
	 * @param 固定电话
	 */
	public void setContmethInfo(String ContmethInfo) {
		this.ContmethInfo = ContmethInfo;
	}

	/**
	 * @return 证件类型
	 */
	public String getIdentType() {
		return this.IdentType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIdentType(String IdentType) {
		this.IdentType = IdentType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIdentNo() {
		return this.IdentNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setIdentNo(String IdentNo) {
		this.IdentNo = IdentNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000116ContmentListRespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000116ContmentListRespEntityMap = new HashMap<String, Object>();
        // 客户编号
        if (super.isNotEmpty(this.CustId)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("CustId", this.CustId);
        }
        // 中文名称
        if (super.isNotEmpty(this.Customname)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("Customname", this.Customname);
        }
        // 客户状态
        if (super.isNotEmpty(this.Custstatus)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("Custstatus", this.Custstatus);
        }
        // 开户机构编号
        if (super.isNotEmpty(this.Brc)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("Brc", this.Brc);
        }
        // 核查手机号
        if (super.isNotEmpty(this.Phne)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("Phne", this.Phne);
        }
        // 固定电话
        if (super.isNotEmpty(this.ContmethInfo)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("ContmethInfo", this.ContmethInfo);
        }
        // 证件类型
        if (super.isNotEmpty(this.IdentType)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("IdentType", this.IdentType);
        }
        // 证件号码
        if (super.isNotEmpty(this.IdentNo)) {
            mshopDockEsbECIFC013000116ContmentListRespEntityMap.put("IdentNo", this.IdentNo);
        }
		return mshopDockEsbECIFC013000116ContmentListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000116ContmentListRespEntityMap(Map<String, Object> mshopDockEsbECIFC013000116ContmentListRespEntityMap) {

        // 客户编号
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("CustId"))) {
            this.CustId = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("CustId");
        }

        // 中文名称
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Customname"))) {
            this.Customname = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Customname");
        }

        // 客户状态
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Custstatus"))) {
            this.Custstatus = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Custstatus");
        }

        // 开户机构编号
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Brc"))) {
            this.Brc = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Brc");
        }

        // 核查手机号
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Phne"))) {
            this.Phne = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("Phne");
        }

        // 固定电话
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("ContmethInfo"))) {
            this.ContmethInfo = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("ContmethInfo");
        }

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("IdentType"))) {
            this.IdentType = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("IdentType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("IdentNo"))) {
            this.IdentNo = (String) mshopDockEsbECIFC013000116ContmentListRespEntityMap.get("IdentNo");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000116ContmentListRespEntity(MshopDockEsbECIFC013000116ContmentListRespEntity mshopDockEsbECIFC013000116ContmentListRespEntity) {

        // 客户编号
        this.CustId = mshopDockEsbECIFC013000116ContmentListRespEntity.getCustId();

        // 中文名称
        this.Customname = mshopDockEsbECIFC013000116ContmentListRespEntity.getCustomname();

        // 客户状态
        this.Custstatus = mshopDockEsbECIFC013000116ContmentListRespEntity.getCuststatus();

        // 开户机构编号
        this.Brc = mshopDockEsbECIFC013000116ContmentListRespEntity.getBrc();

        // 核查手机号
        this.Phne = mshopDockEsbECIFC013000116ContmentListRespEntity.getPhne();

        // 固定电话
        this.ContmethInfo = mshopDockEsbECIFC013000116ContmentListRespEntity.getContmethInfo();

        // 证件类型
        this.IdentType = mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentType();

        // 证件号码
        this.IdentNo = mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentNo();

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
        if (super.isNotEmpty(this.CustId) && this.CustId.length() > 60) {
            super.setMessage("该请求参数CustId:[" + this.CustId + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.Customname) && this.Customname.length() > 500) {
            super.setMessage("该请求参数Customname:[" + this.Customname + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Custstatus) && this.Custstatus.length() > 2) {
            super.setMessage("该请求参数Custstatus:[" + this.Custstatus + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.Brc) && this.Brc.length() > 30) {
            super.setMessage("该请求参数Brc:[" + this.Brc + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.Phne) && this.Phne.length() > 40) {
            super.setMessage("该请求参数Phne:[" + this.Phne + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.ContmethInfo) && this.ContmethInfo.length() > 60) {
            super.setMessage("该请求参数ContmethInfo:[" + this.ContmethInfo + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentType) && this.IdentType.length() > 6) {
            super.setMessage("该请求参数IdentType:[" + this.IdentType + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentNo) && this.IdentNo.length() > 80) {
            super.setMessage("该请求参数IdentNo:[" + this.IdentNo + "]超过规定最大长度（80位）！");
            return false;
        }
		return true;
	}

}
