package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002202-对公填单预约登记V1.0.xlsx
 */
public class MshopDockEsbBSSC022002202ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String ReserveBrno = null;

    /** 预约ID */
    private String ReserveBsID = null;

    /** 预约日期 */
    private String ReserveDate = null;

    /** 预约开始时间 */
    private String ReserveStartTime = null;

    /** 预约结束时间 */
    private String ReserveEndTime = null;

    /** 企业名称 */
    private String CompanyName = null;

    /** 证件类型 */
    private String IdType = null;

    /** 证件号码 */
    private String IdNo = null;

    /** 证件有效起始日期 */
    private String VisaDate = null;

    /** 证件有效终止日期 */
    private String LostDate = null;

    /** 账户性质 */
    private String AcctPry = null;

    /** 客户类别 */
    private String GlCustomClass1 = null;

    /** 国家代码 */
    private String NationCode = null;

    /** 税收居民标识 */
    private String AccOwner = null;

    /** 发证机关所在省 */
    private String Province = null;

    /** 发证机关所在市 */
    private String City = null;

    /** 发证机关所在县(区) */
    private String IssAreaCode = null;

    /** 发证机关名称 */
    private String IssOrgName = null;

    /** 法定代表人证件类型 */
    private String JurPerType = null;

    /** 法定代表人证件号码 */
    private String JurPerCode = null;

    /** 法定代表人姓名 */
    private String JurPerName = null;

    /** 法定代表人证件到期日 */
    private String JurPerLostDate = null;

    /** 组织机构代码 */
    private String CorpCode = null;

    /** 联系人 */
    private String LinkMan = null;

    /** 联系电话 */
    private String LinkTel = null;

    /** 客户特征 */
    private String OwnerType = null;

    /** 行业分类 */
    private String Trade = null;

    /** 注册资金币种 */
    private String Ccy4 = null;

    /** 注册资本 */
    private String RegMoney = null;

    /** 经营范围 */
    private String BusiRange = null;

    /** 住址 */
    private String Address1 = null;

    /** 单位地址 */
    private String Address2 = null;

    /** 通讯地址 */
    private String Address3 = null;

    /** 控股股东或者实际控制人姓名 */
    private String Name = null;

    /** 控股股东或者实际控制人证件类型 */
    private String IdType1 = null;

    /** 控股股东或者实际控制人证件号码 */
    private String IdNo1 = null;

    /** 控股股东或者实际控制人证件到期日 */
    private String CallDate = null;

    /** 成立年份 */
    private String IssYear = null;

    /** 手机号 */
    private String PhoneNo = null;

    /** 是否短信通知客户标志 */
    private String IsSmsNotifyFlag = new String("0");

	/**
	 * @return 机构号
	 */
	public String getReserveBrno() {
		return this.ReserveBrno;
	}

	/**
	 * @param 机构号
	 */
	public void setReserveBrno(String ReserveBrno) {
		this.ReserveBrno = ReserveBrno;
	}

	/**
	 * @return 预约ID
	 */
	public String getReserveBsID() {
		return this.ReserveBsID;
	}

	/**
	 * @param 预约ID
	 */
	public void setReserveBsID(String ReserveBsID) {
		this.ReserveBsID = ReserveBsID;
	}

	/**
	 * @return 预约日期
	 */
	public String getReserveDate() {
		return this.ReserveDate;
	}

	/**
	 * @param 预约日期
	 */
	public void setReserveDate(String ReserveDate) {
		this.ReserveDate = ReserveDate;
	}

	/**
	 * @return 预约开始时间
	 */
	public String getReserveStartTime() {
		return this.ReserveStartTime;
	}

	/**
	 * @param 预约开始时间
	 */
	public void setReserveStartTime(String ReserveStartTime) {
		this.ReserveStartTime = ReserveStartTime;
	}

	/**
	 * @return 预约结束时间
	 */
	public String getReserveEndTime() {
		return this.ReserveEndTime;
	}

	/**
	 * @param 预约结束时间
	 */
	public void setReserveEndTime(String ReserveEndTime) {
		this.ReserveEndTime = ReserveEndTime;
	}

	/**
	 * @return 企业名称
	 */
	public String getCompanyName() {
		return this.CompanyName;
	}

	/**
	 * @param 企业名称
	 */
	public void setCompanyName(String CompanyName) {
		this.CompanyName = CompanyName;
	}

	/**
	 * @return 证件类型
	 */
	public String getIdType() {
		return this.IdType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIdType(String IdType) {
		this.IdType = IdType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIdNo() {
		return this.IdNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setIdNo(String IdNo) {
		this.IdNo = IdNo;
	}

	/**
	 * @return 证件有效起始日期
	 */
	public String getVisaDate() {
		return this.VisaDate;
	}

	/**
	 * @param 证件有效起始日期
	 */
	public void setVisaDate(String VisaDate) {
		this.VisaDate = VisaDate;
	}

	/**
	 * @return 证件有效终止日期
	 */
	public String getLostDate() {
		return this.LostDate;
	}

	/**
	 * @param 证件有效终止日期
	 */
	public void setLostDate(String LostDate) {
		this.LostDate = LostDate;
	}

	/**
	 * @return 账户性质
	 */
	public String getAcctPry() {
		return this.AcctPry;
	}

	/**
	 * @param 账户性质
	 */
	public void setAcctPry(String AcctPry) {
		this.AcctPry = AcctPry;
	}

	/**
	 * @return 客户类别
	 */
	public String getGlCustomClass1() {
		return this.GlCustomClass1;
	}

	/**
	 * @param 客户类别
	 */
	public void setGlCustomClass1(String GlCustomClass1) {
		this.GlCustomClass1 = GlCustomClass1;
	}

	/**
	 * @return 国家代码
	 */
	public String getNationCode() {
		return this.NationCode;
	}

	/**
	 * @param 国家代码
	 */
	public void setNationCode(String NationCode) {
		this.NationCode = NationCode;
	}

	/**
	 * @return 税收居民标识
	 */
	public String getAccOwner() {
		return this.AccOwner;
	}

	/**
	 * @param 税收居民标识
	 */
	public void setAccOwner(String AccOwner) {
		this.AccOwner = AccOwner;
	}

	/**
	 * @return 发证机关所在省
	 */
	public String getProvince() {
		return this.Province;
	}

	/**
	 * @param 发证机关所在省
	 */
	public void setProvince(String Province) {
		this.Province = Province;
	}

	/**
	 * @return 发证机关所在市
	 */
	public String getCity() {
		return this.City;
	}

	/**
	 * @param 发证机关所在市
	 */
	public void setCity(String City) {
		this.City = City;
	}

	/**
	 * @return 发证机关所在县(区)
	 */
	public String getIssAreaCode() {
		return this.IssAreaCode;
	}

	/**
	 * @param 发证机关所在县(区)
	 */
	public void setIssAreaCode(String IssAreaCode) {
		this.IssAreaCode = IssAreaCode;
	}

	/**
	 * @return 发证机关名称
	 */
	public String getIssOrgName() {
		return this.IssOrgName;
	}

	/**
	 * @param 发证机关名称
	 */
	public void setIssOrgName(String IssOrgName) {
		this.IssOrgName = IssOrgName;
	}

	/**
	 * @return 法定代表人证件类型
	 */
	public String getJurPerType() {
		return this.JurPerType;
	}

	/**
	 * @param 法定代表人证件类型
	 */
	public void setJurPerType(String JurPerType) {
		this.JurPerType = JurPerType;
	}

	/**
	 * @return 法定代表人证件号码
	 */
	public String getJurPerCode() {
		return this.JurPerCode;
	}

	/**
	 * @param 法定代表人证件号码
	 */
	public void setJurPerCode(String JurPerCode) {
		this.JurPerCode = JurPerCode;
	}

	/**
	 * @return 法定代表人姓名
	 */
	public String getJurPerName() {
		return this.JurPerName;
	}

	/**
	 * @param 法定代表人姓名
	 */
	public void setJurPerName(String JurPerName) {
		this.JurPerName = JurPerName;
	}

	/**
	 * @return 法定代表人证件到期日
	 */
	public String getJurPerLostDate() {
		return this.JurPerLostDate;
	}

	/**
	 * @param 法定代表人证件到期日
	 */
	public void setJurPerLostDate(String JurPerLostDate) {
		this.JurPerLostDate = JurPerLostDate;
	}

	/**
	 * @return 组织机构代码
	 */
	public String getCorpCode() {
		return this.CorpCode;
	}

	/**
	 * @param 组织机构代码
	 */
	public void setCorpCode(String CorpCode) {
		this.CorpCode = CorpCode;
	}

	/**
	 * @return 联系人
	 */
	public String getLinkMan() {
		return this.LinkMan;
	}

	/**
	 * @param 联系人
	 */
	public void setLinkMan(String LinkMan) {
		this.LinkMan = LinkMan;
	}

	/**
	 * @return 联系电话
	 */
	public String getLinkTel() {
		return this.LinkTel;
	}

	/**
	 * @param 联系电话
	 */
	public void setLinkTel(String LinkTel) {
		this.LinkTel = LinkTel;
	}

	/**
	 * @return 客户特征
	 */
	public String getOwnerType() {
		return this.OwnerType;
	}

	/**
	 * @param 客户特征
	 */
	public void setOwnerType(String OwnerType) {
		this.OwnerType = OwnerType;
	}

	/**
	 * @return 行业分类
	 */
	public String getTrade() {
		return this.Trade;
	}

	/**
	 * @param 行业分类
	 */
	public void setTrade(String Trade) {
		this.Trade = Trade;
	}

	/**
	 * @return 注册资金币种
	 */
	public String getCcy4() {
		return this.Ccy4;
	}

	/**
	 * @param 注册资金币种
	 */
	public void setCcy4(String Ccy4) {
		this.Ccy4 = Ccy4;
	}

	/**
	 * @return 注册资本
	 */
	public String getRegMoney() {
		return this.RegMoney;
	}

	/**
	 * @param 注册资本
	 */
	public void setRegMoney(String RegMoney) {
		this.RegMoney = RegMoney;
	}

	/**
	 * @return 经营范围
	 */
	public String getBusiRange() {
		return this.BusiRange;
	}

	/**
	 * @param 经营范围
	 */
	public void setBusiRange(String BusiRange) {
		this.BusiRange = BusiRange;
	}

	/**
	 * @return 住址
	 */
	public String getAddress1() {
		return this.Address1;
	}

	/**
	 * @param 住址
	 */
	public void setAddress1(String Address1) {
		this.Address1 = Address1;
	}

	/**
	 * @return 单位地址
	 */
	public String getAddress2() {
		return this.Address2;
	}

	/**
	 * @param 单位地址
	 */
	public void setAddress2(String Address2) {
		this.Address2 = Address2;
	}

	/**
	 * @return 通讯地址
	 */
	public String getAddress3() {
		return this.Address3;
	}

	/**
	 * @param 通讯地址
	 */
	public void setAddress3(String Address3) {
		this.Address3 = Address3;
	}

	/**
	 * @return 控股股东或者实际控制人姓名
	 */
	public String getName() {
		return this.Name;
	}

	/**
	 * @param 控股股东或者实际控制人姓名
	 */
	public void setName(String Name) {
		this.Name = Name;
	}

	/**
	 * @return 控股股东或者实际控制人证件类型
	 */
	public String getIdType1() {
		return this.IdType1;
	}

	/**
	 * @param 控股股东或者实际控制人证件类型
	 */
	public void setIdType1(String IdType1) {
		this.IdType1 = IdType1;
	}

	/**
	 * @return 控股股东或者实际控制人证件号码
	 */
	public String getIdNo1() {
		return this.IdNo1;
	}

	/**
	 * @param 控股股东或者实际控制人证件号码
	 */
	public void setIdNo1(String IdNo1) {
		this.IdNo1 = IdNo1;
	}

	/**
	 * @return 控股股东或者实际控制人证件到期日
	 */
	public String getCallDate() {
		return this.CallDate;
	}

	/**
	 * @param 控股股东或者实际控制人证件到期日
	 */
	public void setCallDate(String CallDate) {
		this.CallDate = CallDate;
	}

	/**
	 * @return 成立年份
	 */
	public String getIssYear() {
		return this.IssYear;
	}

	/**
	 * @param 成立年份
	 */
	public void setIssYear(String IssYear) {
		this.IssYear = IssYear;
	}

	/**
	 * @return 手机号
	 */
	public String getPhoneNo() {
		return this.PhoneNo;
	}

	/**
	 * @param 手机号
	 */
	public void setPhoneNo(String PhoneNo) {
		this.PhoneNo = PhoneNo;
	}

	/**
	 * @return 是否短信通知客户标志
	 */
	public String getIsSmsNotifyFlag() {
		return this.IsSmsNotifyFlag;
	}

	/**
	 * @param 是否短信通知客户标志
	 */
	public void setIsSmsNotifyFlag(String IsSmsNotifyFlag) {
		this.IsSmsNotifyFlag = IsSmsNotifyFlag;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002202ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002202ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002202ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002202ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC022002202ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC022002202ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC022002202ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        // 预约ID
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("ReserveBsID", this.ReserveBsID);
        // 预约日期
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("ReserveDate", this.ReserveDate);
        // 预约开始时间
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("ReserveStartTime", this.ReserveStartTime);
        // 预约结束时间
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("ReserveEndTime", this.ReserveEndTime);
        // 企业名称
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("CompanyName", this.CompanyName);
        // 证件类型
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("IdType", this.IdType);
        // 证件号码
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("IdNo", this.IdNo);
        // 证件有效起始日期
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("VisaDate", this.VisaDate);
        // 证件有效终止日期
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("LostDate", this.LostDate);
        // 账户性质
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("AcctPry", this.AcctPry);
        // 客户类别
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("GlCustomClass1", this.GlCustomClass1);
        // 国家代码
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("NationCode", this.NationCode);
        // 税收居民标识
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("AccOwner", this.AccOwner);
        // 发证机关所在省
        if (super.isNotEmpty(this.Province)) {
            mshopDockEsbBSSC022002202ReqEntityMapBody.put("Province", this.Province);
        }
        // 发证机关所在市
        if (super.isNotEmpty(this.City)) {
            mshopDockEsbBSSC022002202ReqEntityMapBody.put("City", this.City);
        }
        // 发证机关所在县(区)
        if (super.isNotEmpty(this.IssAreaCode)) {
            mshopDockEsbBSSC022002202ReqEntityMapBody.put("IssAreaCode", this.IssAreaCode);
        }
        // 发证机关名称
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("IssOrgName", this.IssOrgName);
        // 法定代表人证件类型
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("JurPerType", this.JurPerType);
        // 法定代表人证件号码
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("JurPerCode", this.JurPerCode);
        // 法定代表人姓名
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("JurPerName", this.JurPerName);
        // 法定代表人证件到期日
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("JurPerLostDate", this.JurPerLostDate);
        // 组织机构代码
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("CorpCode", this.CorpCode);
        // 联系人
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("LinkMan", this.LinkMan);
        // 联系电话
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("LinkTel", this.LinkTel);
        // 客户特征
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("OwnerType", this.OwnerType);
        // 行业分类
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("Trade", this.Trade);
        // 注册资金币种
        if (super.isNotEmpty(this.Ccy4)) {
            mshopDockEsbBSSC022002202ReqEntityMapBody.put("Ccy4", this.Ccy4);
        }
        // 注册资本
        if (super.isNotEmpty(this.RegMoney)) {
            mshopDockEsbBSSC022002202ReqEntityMapBody.put("RegMoney", this.RegMoney);
        }
        // 经营范围
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("BusiRange", this.BusiRange);
        // 住址
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("Address1", this.Address1);
        // 单位地址
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("Address2", this.Address2);
        // 通讯地址
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("Address3", this.Address3);
        // 控股股东或者实际控制人姓名
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("Name", this.Name);
        // 控股股东或者实际控制人证件类型
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("IdType1", this.IdType1);
        // 控股股东或者实际控制人证件号码
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("IdNo1", this.IdNo1);
        // 控股股东或者实际控制人证件到期日
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("CallDate", this.CallDate);
        // 成立年份
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("IssYear", this.IssYear);
        // 手机号
        mshopDockEsbBSSC022002202ReqEntityMapBody.put("PhoneNo", this.PhoneNo);
        // 是否短信通知客户标志
        if (super.isNotEmpty(this.IsSmsNotifyFlag)) {
            mshopDockEsbBSSC022002202ReqEntityMapBody.put("IsSmsNotifyFlag", this.IsSmsNotifyFlag);
        }
        mshopDockEsbBSSC022002202ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002202ReqEntityMap.put("Body", mshopDockEsbBSSC022002202ReqEntityMapBody);
		return mshopDockEsbBSSC022002202ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002202ReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002202ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002202ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002202ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002202ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002202ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC022002202ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC022002202ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002202ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002202ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC022002202ReqEntityMapBody == null
        		|| mshopDockEsbBSSC022002202ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002202ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002202ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002202ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002202ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC022002202ReqEntityMapAppHead);
        }
        // 机构号
        this.ReserveBrno = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("ReserveBrno");
        // 预约ID
        this.ReserveBsID = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("ReserveBsID");
        // 预约日期
        this.ReserveDate = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("ReserveDate");
        // 预约开始时间
        this.ReserveStartTime = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("ReserveStartTime");
        // 预约结束时间
        this.ReserveEndTime = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("ReserveEndTime");
        // 企业名称
        this.CompanyName = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("CompanyName");
        // 证件类型
        this.IdType = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IdType");
        // 证件号码
        this.IdNo = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IdNo");
        // 证件有效起始日期
        this.VisaDate = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("VisaDate");
        // 证件有效终止日期
        this.LostDate = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("LostDate");
        // 账户性质
        this.AcctPry = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("AcctPry");
        // 客户类别
        this.GlCustomClass1 = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("GlCustomClass1");
        // 国家代码
        this.NationCode = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("NationCode");
        // 税收居民标识
        this.AccOwner = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("AccOwner");
        // 发证机关所在省
        if (super.isNotEmpty(mshopDockEsbBSSC022002202ReqEntityMapBody.get("Province"))) {
            this.Province = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("Province");
        }

        // 发证机关所在市
        if (super.isNotEmpty(mshopDockEsbBSSC022002202ReqEntityMapBody.get("City"))) {
            this.City = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("City");
        }

        // 发证机关所在县(区)
        if (super.isNotEmpty(mshopDockEsbBSSC022002202ReqEntityMapBody.get("IssAreaCode"))) {
            this.IssAreaCode = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IssAreaCode");
        }

        // 发证机关名称
        this.IssOrgName = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IssOrgName");
        // 法定代表人证件类型
        this.JurPerType = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("JurPerType");
        // 法定代表人证件号码
        this.JurPerCode = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("JurPerCode");
        // 法定代表人姓名
        this.JurPerName = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("JurPerName");
        // 法定代表人证件到期日
        this.JurPerLostDate = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("JurPerLostDate");
        // 组织机构代码
        this.CorpCode = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("CorpCode");
        // 联系人
        this.LinkMan = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("LinkMan");
        // 联系电话
        this.LinkTel = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("LinkTel");
        // 客户特征
        this.OwnerType = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("OwnerType");
        // 行业分类
        this.Trade = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("Trade");
        // 注册资金币种
        if (super.isNotEmpty(mshopDockEsbBSSC022002202ReqEntityMapBody.get("Ccy4"))) {
            this.Ccy4 = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("Ccy4");
        }

        // 注册资本
        if (super.isNotEmpty(mshopDockEsbBSSC022002202ReqEntityMapBody.get("RegMoney"))) {
            this.RegMoney = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("RegMoney");
        }

        // 经营范围
        this.BusiRange = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("BusiRange");
        // 住址
        this.Address1 = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("Address1");
        // 单位地址
        this.Address2 = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("Address2");
        // 通讯地址
        this.Address3 = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("Address3");
        // 控股股东或者实际控制人姓名
        this.Name = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("Name");
        // 控股股东或者实际控制人证件类型
        this.IdType1 = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IdType1");
        // 控股股东或者实际控制人证件号码
        this.IdNo1 = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IdNo1");
        // 控股股东或者实际控制人证件到期日
        this.CallDate = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("CallDate");
        // 成立年份
        this.IssYear = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IssYear");
        // 手机号
        this.PhoneNo = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("PhoneNo");
        // 是否短信通知客户标志
        if (super.isNotEmpty(mshopDockEsbBSSC022002202ReqEntityMapBody.get("IsSmsNotifyFlag"))) {
            this.IsSmsNotifyFlag = (String) mshopDockEsbBSSC022002202ReqEntityMapBody.get("IsSmsNotifyFlag");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.ReserveBrno)) {
            super.setMessage("该请求参数ReserveBrno为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveBsID)) {
            super.setMessage("该请求参数ReserveBsID为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveDate)) {
            super.setMessage("该请求参数ReserveDate为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveStartTime)) {
            super.setMessage("该请求参数ReserveStartTime为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveEndTime)) {
            super.setMessage("该请求参数ReserveEndTime为空！");
            return false;
        }
        if (super.isEmpty(this.CompanyName)) {
            super.setMessage("该请求参数CompanyName为空！");
            return false;
        }
        if (super.isEmpty(this.IdType)) {
            super.setMessage("该请求参数IdType为空！");
            return false;
        }
        if (super.isEmpty(this.IdNo)) {
            super.setMessage("该请求参数IdNo为空！");
            return false;
        }
        if (super.isEmpty(this.VisaDate)) {
            super.setMessage("该请求参数VisaDate为空！");
            return false;
        }
        if (super.isEmpty(this.LostDate)) {
            super.setMessage("该请求参数LostDate为空！");
            return false;
        }
        if (super.isEmpty(this.AcctPry)) {
            super.setMessage("该请求参数AcctPry为空！");
            return false;
        }
        if (super.isEmpty(this.GlCustomClass1)) {
            super.setMessage("该请求参数GlCustomClass1为空！");
            return false;
        }
        if (super.isEmpty(this.NationCode)) {
            super.setMessage("该请求参数NationCode为空！");
            return false;
        }
        if (super.isEmpty(this.AccOwner)) {
            super.setMessage("该请求参数AccOwner为空！");
            return false;
        }
        if (super.isEmpty(this.IssOrgName)) {
            super.setMessage("该请求参数IssOrgName为空！");
            return false;
        }
        if (super.isEmpty(this.JurPerType)) {
            super.setMessage("该请求参数JurPerType为空！");
            return false;
        }
        if (super.isEmpty(this.JurPerCode)) {
            super.setMessage("该请求参数JurPerCode为空！");
            return false;
        }
        if (super.isEmpty(this.JurPerName)) {
            super.setMessage("该请求参数JurPerName为空！");
            return false;
        }
        if (super.isEmpty(this.JurPerLostDate)) {
            super.setMessage("该请求参数JurPerLostDate为空！");
            return false;
        }
        if (super.isEmpty(this.CorpCode)) {
            super.setMessage("该请求参数CorpCode为空！");
            return false;
        }
        if (super.isEmpty(this.LinkMan)) {
            super.setMessage("该请求参数LinkMan为空！");
            return false;
        }
        if (super.isEmpty(this.LinkTel)) {
            super.setMessage("该请求参数LinkTel为空！");
            return false;
        }
        if (super.isEmpty(this.OwnerType)) {
            super.setMessage("该请求参数OwnerType为空！");
            return false;
        }
        if (super.isEmpty(this.Trade)) {
            super.setMessage("该请求参数Trade为空！");
            return false;
        }
        if (super.isEmpty(this.BusiRange)) {
            super.setMessage("该请求参数BusiRange为空！");
            return false;
        }
        if (super.isEmpty(this.Address1)) {
            super.setMessage("该请求参数Address1为空！");
            return false;
        }
        if (super.isEmpty(this.Address2)) {
            super.setMessage("该请求参数Address2为空！");
            return false;
        }
        if (super.isEmpty(this.Address3)) {
            super.setMessage("该请求参数Address3为空！");
            return false;
        }
        if (super.isEmpty(this.Name)) {
            super.setMessage("该请求参数Name为空！");
            return false;
        }
        if (super.isEmpty(this.IdType1)) {
            super.setMessage("该请求参数IdType1为空！");
            return false;
        }
        if (super.isEmpty(this.IdNo1)) {
            super.setMessage("该请求参数IdNo1为空！");
            return false;
        }
        if (super.isEmpty(this.CallDate)) {
            super.setMessage("该请求参数CallDate为空！");
            return false;
        }
        if (super.isEmpty(this.IssYear)) {
            super.setMessage("该请求参数IssYear为空！");
            return false;
        }
        if (super.isEmpty(this.PhoneNo)) {
            super.setMessage("该请求参数PhoneNo为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.ReserveBrno) && this.ReserveBrno.length() > 10) {
            super.setMessage("该请求参数ReserveBrno:[" + this.ReserveBrno + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveBsID) && this.ReserveBsID.length() > 16) {
            super.setMessage("该请求参数ReserveBsID:[" + this.ReserveBsID + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 16) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveStartTime) && this.ReserveStartTime.length() > 32) {
            super.setMessage("该请求参数ReserveStartTime:[" + this.ReserveStartTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveEndTime) && this.ReserveEndTime.length() > 32) {
            super.setMessage("该请求参数ReserveEndTime:[" + this.ReserveEndTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.CompanyName) && this.CompanyName.length() > 256) {
            super.setMessage("该请求参数CompanyName:[" + this.CompanyName + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdType) && this.IdType.length() > 32) {
            super.setMessage("该请求参数IdType:[" + this.IdType + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdNo) && this.IdNo.length() > 32) {
            super.setMessage("该请求参数IdNo:[" + this.IdNo + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.VisaDate) && this.VisaDate.length() > 32) {
            super.setMessage("该请求参数VisaDate:[" + this.VisaDate + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.LostDate) && this.LostDate.length() > 32) {
            super.setMessage("该请求参数LostDate:[" + this.LostDate + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.AcctPry) && this.AcctPry.length() > 32) {
            super.setMessage("该请求参数AcctPry:[" + this.AcctPry + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.GlCustomClass1) && this.GlCustomClass1.length() > 32) {
            super.setMessage("该请求参数GlCustomClass1:[" + this.GlCustomClass1 + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.NationCode) && this.NationCode.length() > 32) {
            super.setMessage("该请求参数NationCode:[" + this.NationCode + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.AccOwner) && this.AccOwner.length() > 32) {
            super.setMessage("该请求参数AccOwner:[" + this.AccOwner + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Province) && this.Province.length() > 32) {
            super.setMessage("该请求参数Province:[" + this.Province + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.City) && this.City.length() > 32) {
            super.setMessage("该请求参数City:[" + this.City + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IssAreaCode) && this.IssAreaCode.length() > 32) {
            super.setMessage("该请求参数IssAreaCode:[" + this.IssAreaCode + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IssOrgName) && this.IssOrgName.length() > 256) {
            super.setMessage("该请求参数IssOrgName:[" + this.IssOrgName + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.JurPerType) && this.JurPerType.length() > 32) {
            super.setMessage("该请求参数JurPerType:[" + this.JurPerType + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.JurPerCode) && this.JurPerCode.length() > 32) {
            super.setMessage("该请求参数JurPerCode:[" + this.JurPerCode + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.JurPerName) && this.JurPerName.length() > 32) {
            super.setMessage("该请求参数JurPerName:[" + this.JurPerName + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.JurPerLostDate) && this.JurPerLostDate.length() > 32) {
            super.setMessage("该请求参数JurPerLostDate:[" + this.JurPerLostDate + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.CorpCode) && this.CorpCode.length() > 32) {
            super.setMessage("该请求参数CorpCode:[" + this.CorpCode + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.LinkMan) && this.LinkMan.length() > 32) {
            super.setMessage("该请求参数LinkMan:[" + this.LinkMan + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.LinkTel) && this.LinkTel.length() > 32) {
            super.setMessage("该请求参数LinkTel:[" + this.LinkTel + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.OwnerType) && this.OwnerType.length() > 32) {
            super.setMessage("该请求参数OwnerType:[" + this.OwnerType + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Trade) && this.Trade.length() > 32) {
            super.setMessage("该请求参数Trade:[" + this.Trade + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Ccy4) && this.Ccy4.length() > 32) {
            super.setMessage("该请求参数Ccy4:[" + this.Ccy4 + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.RegMoney) && this.RegMoney.length() > 32) {
            super.setMessage("该请求参数RegMoney:[" + this.RegMoney + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.BusiRange) && this.BusiRange.length() > 32) {
            super.setMessage("该请求参数BusiRange:[" + this.BusiRange + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Address1) && this.Address1.length() > 256) {
            super.setMessage("该请求参数Address1:[" + this.Address1 + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.Address2) && this.Address2.length() > 256) {
            super.setMessage("该请求参数Address2:[" + this.Address2 + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.Address3) && this.Address3.length() > 256) {
            super.setMessage("该请求参数Address3:[" + this.Address3 + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.Name) && this.Name.length() > 32) {
            super.setMessage("该请求参数Name:[" + this.Name + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdType1) && this.IdType1.length() > 32) {
            super.setMessage("该请求参数IdType1:[" + this.IdType1 + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdNo1) && this.IdNo1.length() > 32) {
            super.setMessage("该请求参数IdNo1:[" + this.IdNo1 + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.CallDate) && this.CallDate.length() > 32) {
            super.setMessage("该请求参数CallDate:[" + this.CallDate + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IssYear) && this.IssYear.length() > 32) {
            super.setMessage("该请求参数IssYear:[" + this.IssYear + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.PhoneNo) && this.PhoneNo.length() > 32) {
            super.setMessage("该请求参数PhoneNo:[" + this.PhoneNo + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IsSmsNotifyFlag) && this.IsSmsNotifyFlag.length() > 32) {
            super.setMessage("该请求参数IsSmsNotifyFlag:[" + this.IsSmsNotifyFlag + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
