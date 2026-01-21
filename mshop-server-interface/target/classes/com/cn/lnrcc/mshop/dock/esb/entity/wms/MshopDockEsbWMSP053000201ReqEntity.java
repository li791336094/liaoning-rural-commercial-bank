package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000201-理财产品列表查询V1.8.xlsx
 */
public class MshopDockEsbWMSP053000201ReqEntity extends MshopDockEsbWMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String PRODID = null;

    /** 产品名称 */
    private String PRODNAME = null;

    /** 成立标识 */
    private String ISSUEFLAG = null;

    /** 产品类型 */
    private String RATETYPE = null;

    /** 收益类型 */
    private String PROFITFLAG = null;

    /** 销售机构代码 */
    private String SALEORGCODE = null;

    /** 产品风险等级 */
    private String RISKLEVEI = null;

    /** 起售金额区间(小) */
    private String SELLAMOUNTMIN = null;

    /** 起售金额区间(大) */
    private String SELLAMOUNTMAX = null;

    /** 投资期限区间 */
    private String TERMINTER = null;

    /** 认购起始日 */
    private String BUYSTARTDATE = null;

    /** 认购结束日 */
    private String BUYENDDATE = null;

    /** 起息日（小） */
    private String VDATEMIN = null;

    /** 起息日（大） */
    private String MDATEMAX = null;

    /** 币种 */
    private String CCY = null;

    /** 是否是购买查询 */
    private String ISBUY = null;

    /** 根据字段排序 */
    private String SORTFIELD = null;

    /** 排序方式 */
    private String SORTTYPE = null;

    /** 是否是预约购买查询 */
    private String ISMAKEBUY = null;

    /** 客户号 */
    private String CUSNUM = null;

	/**
	 * @return 产品代码
	 */
	public String getPRODID() {
		return this.PRODID;
	}

	/**
	 * @param 产品代码
	 */
	public void setPRODID(String PRODID) {
		this.PRODID = PRODID;
	}

	/**
	 * @return 产品名称
	 */
	public String getPRODNAME() {
		return this.PRODNAME;
	}

	/**
	 * @param 产品名称
	 */
	public void setPRODNAME(String PRODNAME) {
		this.PRODNAME = PRODNAME;
	}

	/**
	 * @return 成立标识
	 */
	public String getISSUEFLAG() {
		return this.ISSUEFLAG;
	}

	/**
	 * @param 成立标识
	 */
	public void setISSUEFLAG(String ISSUEFLAG) {
		this.ISSUEFLAG = ISSUEFLAG;
	}

	/**
	 * @return 产品类型
	 */
	public String getRATETYPE() {
		return this.RATETYPE;
	}

	/**
	 * @param 产品类型
	 */
	public void setRATETYPE(String RATETYPE) {
		this.RATETYPE = RATETYPE;
	}

	/**
	 * @return 收益类型
	 */
	public String getPROFITFLAG() {
		return this.PROFITFLAG;
	}

	/**
	 * @param 收益类型
	 */
	public void setPROFITFLAG(String PROFITFLAG) {
		this.PROFITFLAG = PROFITFLAG;
	}

	/**
	 * @return 销售机构代码
	 */
	public String getSALEORGCODE() {
		return this.SALEORGCODE;
	}

	/**
	 * @param 销售机构代码
	 */
	public void setSALEORGCODE(String SALEORGCODE) {
		this.SALEORGCODE = SALEORGCODE;
	}

	/**
	 * @return 产品风险等级
	 */
	public String getRISKLEVEI() {
		return this.RISKLEVEI;
	}

	/**
	 * @param 产品风险等级
	 */
	public void setRISKLEVEI(String RISKLEVEI) {
		this.RISKLEVEI = RISKLEVEI;
	}

	/**
	 * @return 起售金额区间(小)
	 */
	public String getSELLAMOUNTMIN() {
		return this.SELLAMOUNTMIN;
	}

	/**
	 * @param 起售金额区间(小)
	 */
	public void setSELLAMOUNTMIN(String SELLAMOUNTMIN) {
		this.SELLAMOUNTMIN = SELLAMOUNTMIN;
	}

	/**
	 * @return 起售金额区间(大)
	 */
	public String getSELLAMOUNTMAX() {
		return this.SELLAMOUNTMAX;
	}

	/**
	 * @param 起售金额区间(大)
	 */
	public void setSELLAMOUNTMAX(String SELLAMOUNTMAX) {
		this.SELLAMOUNTMAX = SELLAMOUNTMAX;
	}

	/**
	 * @return 投资期限区间
	 */
	public String getTERMINTER() {
		return this.TERMINTER;
	}

	/**
	 * @param 投资期限区间
	 */
	public void setTERMINTER(String TERMINTER) {
		this.TERMINTER = TERMINTER;
	}

	/**
	 * @return 认购起始日
	 */
	public String getBUYSTARTDATE() {
		return this.BUYSTARTDATE;
	}

	/**
	 * @param 认购起始日
	 */
	public void setBUYSTARTDATE(String BUYSTARTDATE) {
		this.BUYSTARTDATE = BUYSTARTDATE;
	}

	/**
	 * @return 认购结束日
	 */
	public String getBUYENDDATE() {
		return this.BUYENDDATE;
	}

	/**
	 * @param 认购结束日
	 */
	public void setBUYENDDATE(String BUYENDDATE) {
		this.BUYENDDATE = BUYENDDATE;
	}

	/**
	 * @return 起息日（小）
	 */
	public String getVDATEMIN() {
		return this.VDATEMIN;
	}

	/**
	 * @param 起息日（小）
	 */
	public void setVDATEMIN(String VDATEMIN) {
		this.VDATEMIN = VDATEMIN;
	}

	/**
	 * @return 起息日（大）
	 */
	public String getMDATEMAX() {
		return this.MDATEMAX;
	}

	/**
	 * @param 起息日（大）
	 */
	public void setMDATEMAX(String MDATEMAX) {
		this.MDATEMAX = MDATEMAX;
	}

	/**
	 * @return 币种
	 */
	public String getCCY() {
		return this.CCY;
	}

	/**
	 * @param 币种
	 */
	public void setCCY(String CCY) {
		this.CCY = CCY;
	}

	/**
	 * @return 是否是购买查询
	 */
	public String getISBUY() {
		return this.ISBUY;
	}

	/**
	 * @param 是否是购买查询
	 */
	public void setISBUY(String ISBUY) {
		this.ISBUY = ISBUY;
	}

	/**
	 * @return 根据字段排序
	 */
	public String getSORTFIELD() {
		return this.SORTFIELD;
	}

	/**
	 * @param 根据字段排序
	 */
	public void setSORTFIELD(String SORTFIELD) {
		this.SORTFIELD = SORTFIELD;
	}

	/**
	 * @return 排序方式
	 */
	public String getSORTTYPE() {
		return this.SORTTYPE;
	}

	/**
	 * @param 排序方式
	 */
	public void setSORTTYPE(String SORTTYPE) {
		this.SORTTYPE = SORTTYPE;
	}

	/**
	 * @return 是否是预约购买查询
	 */
	public String getISMAKEBUY() {
		return this.ISMAKEBUY;
	}

	/**
	 * @param 是否是预约购买查询
	 */
	public void setISMAKEBUY(String ISMAKEBUY) {
		this.ISMAKEBUY = ISMAKEBUY;
	}

	/**
	 * @return 客户号
	 */
	public String getCUSNUM() {
		return this.CUSNUM;
	}

	/**
	 * @param 客户号
	 */
	public void setCUSNUM(String CUSNUM) {
		this.CUSNUM = CUSNUM;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000201ReqEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000201ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000201ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000201ReqEntityMapAppHead = super.getMshopDockEsbWMSCommonReqEntityMap();
        if (mshopDockEsbWMSP053000201ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000201ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000201ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("AppHead", mshopDockEsbWMSP053000201ReqEntityMapAppHead);
        }
        // 产品代码
        if (super.isNotEmpty(this.PRODID)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("PRODID", this.PRODID);
        }
        // 产品名称
        if (super.isNotEmpty(this.PRODNAME)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("PRODNAME", this.PRODNAME);
        }
        // 成立标识
        if (super.isNotEmpty(this.ISSUEFLAG)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("ISSUEFLAG", this.ISSUEFLAG);
        }
        // 产品类型
        if (super.isNotEmpty(this.RATETYPE)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("RATETYPE", this.RATETYPE);
        }
        // 收益类型
        if (super.isNotEmpty(this.PROFITFLAG)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("PROFITFLAG", this.PROFITFLAG);
        }
        // 销售机构代码
        if (super.isNotEmpty(this.SALEORGCODE)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("SALEORGCODE", this.SALEORGCODE);
        }
        // 产品风险等级
        if (super.isNotEmpty(this.RISKLEVEI)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("RISKLEVEI", this.RISKLEVEI);
        }
        // 起售金额区间(小)
        if (super.isNotEmpty(this.SELLAMOUNTMIN)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("SELLAMOUNTMIN", this.SELLAMOUNTMIN);
        }
        // 起售金额区间(大)
        if (super.isNotEmpty(this.SELLAMOUNTMAX)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("SELLAMOUNTMAX", this.SELLAMOUNTMAX);
        }
        // 投资期限区间
        if (super.isNotEmpty(this.TERMINTER)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("TERMINTER", this.TERMINTER);
        }
        // 认购起始日
        if (super.isNotEmpty(this.BUYSTARTDATE)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("BUYSTARTDATE", this.BUYSTARTDATE);
        }
        // 认购结束日
        if (super.isNotEmpty(this.BUYENDDATE)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("BUYENDDATE", this.BUYENDDATE);
        }
        // 起息日（小）
        if (super.isNotEmpty(this.VDATEMIN)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("VDATEMIN", this.VDATEMIN);
        }
        // 起息日（大）
        if (super.isNotEmpty(this.MDATEMAX)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("MDATEMAX", this.MDATEMAX);
        }
        // 币种
        if (super.isNotEmpty(this.CCY)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("CCY", this.CCY);
        }
        // 是否是购买查询
        if (super.isNotEmpty(this.ISBUY)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("ISBUY", this.ISBUY);
        }
        // 根据字段排序
        if (super.isNotEmpty(this.SORTFIELD)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("SORTFIELD", this.SORTFIELD);
        }
        // 排序方式
        if (super.isNotEmpty(this.SORTTYPE)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("SORTTYPE", this.SORTTYPE);
        }
        // 是否是预约购买查询
        if (super.isNotEmpty(this.ISMAKEBUY)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("ISMAKEBUY", this.ISMAKEBUY);
        }
        // 客户号
        if (super.isNotEmpty(this.CUSNUM)) {
            mshopDockEsbWMSP053000201ReqEntityMapBody.put("CUSNUM", this.CUSNUM);
        }
        mshopDockEsbWMSP053000201ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMSP053000201ReqEntityMap.put("Body", mshopDockEsbWMSP053000201ReqEntityMapBody);
		return mshopDockEsbWMSP053000201ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000201ReqEntityMap(Map<String, Object> mshopDockEsbWMSP053000201ReqEntityMap) {

        Map<String, Object> mshopDockEsbWMSP053000201ReqEntityMapHead = (Map<String, Object>) mshopDockEsbWMSP053000201ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMSP053000201ReqEntityMapBody = (Map<String, Object>) mshopDockEsbWMSP053000201ReqEntityMap.get("Body");
        if (mshopDockEsbWMSP053000201ReqEntityMapHead != null
        		&& !mshopDockEsbWMSP053000201ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbWMSP053000201ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMSP053000201ReqEntityMapHead);
        }
        if (mshopDockEsbWMSP053000201ReqEntityMapBody == null
        		|| mshopDockEsbWMSP053000201ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbWMSP053000201ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMSP053000201ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMSP053000201ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbWMSP053000201ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000201ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000201ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMSCommonReqEntityMap(mshopDockEsbWMSP053000201ReqEntityMapAppHead);
        }
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("PRODID"))) {
            this.PRODID = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("PRODID");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("PRODNAME"))) {
            this.PRODNAME = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("PRODNAME");
        }

        // 成立标识
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("ISSUEFLAG"))) {
            this.ISSUEFLAG = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("ISSUEFLAG");
        }

        // 产品类型
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("RATETYPE"))) {
            this.RATETYPE = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("RATETYPE");
        }

        // 收益类型
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("PROFITFLAG"))) {
            this.PROFITFLAG = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("PROFITFLAG");
        }

        // 销售机构代码
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("SALEORGCODE"))) {
            this.SALEORGCODE = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("SALEORGCODE");
        }

        // 产品风险等级
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("RISKLEVEI"))) {
            this.RISKLEVEI = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("RISKLEVEI");
        }

        // 起售金额区间(小)
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("SELLAMOUNTMIN"))) {
            this.SELLAMOUNTMIN = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("SELLAMOUNTMIN");
        }

        // 起售金额区间(大)
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("SELLAMOUNTMAX"))) {
            this.SELLAMOUNTMAX = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("SELLAMOUNTMAX");
        }

        // 投资期限区间
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("TERMINTER"))) {
            this.TERMINTER = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("TERMINTER");
        }

        // 认购起始日
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("BUYSTARTDATE"))) {
            this.BUYSTARTDATE = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("BUYSTARTDATE");
        }

        // 认购结束日
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("BUYENDDATE"))) {
            this.BUYENDDATE = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("BUYENDDATE");
        }

        // 起息日（小）
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("VDATEMIN"))) {
            this.VDATEMIN = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("VDATEMIN");
        }

        // 起息日（大）
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("MDATEMAX"))) {
            this.MDATEMAX = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("MDATEMAX");
        }

        // 币种
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("CCY"))) {
            this.CCY = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("CCY");
        }

        // 是否是购买查询
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("ISBUY"))) {
            this.ISBUY = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("ISBUY");
        }

        // 根据字段排序
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("SORTFIELD"))) {
            this.SORTFIELD = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("SORTFIELD");
        }

        // 排序方式
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("SORTTYPE"))) {
            this.SORTTYPE = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("SORTTYPE");
        }

        // 是否是预约购买查询
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("ISMAKEBUY"))) {
            this.ISMAKEBUY = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("ISMAKEBUY");
        }

        // 客户号
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ReqEntityMapBody.get("CUSNUM"))) {
            this.CUSNUM = (String) mshopDockEsbWMSP053000201ReqEntityMapBody.get("CUSNUM");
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
        if (super.isNotEmpty(this.PRODID) && this.PRODID.length() > 20) {
            super.setMessage("该请求参数PRODID:[" + this.PRODID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.PRODNAME) && this.PRODNAME.length() > 100) {
            super.setMessage("该请求参数PRODNAME:[" + this.PRODNAME + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISSUEFLAG) && this.ISSUEFLAG.length() > 10) {
            super.setMessage("该请求参数ISSUEFLAG:[" + this.ISSUEFLAG + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.RATETYPE) && this.RATETYPE.length() > 2) {
            super.setMessage("该请求参数RATETYPE:[" + this.RATETYPE + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.PROFITFLAG) && this.PROFITFLAG.length() > 20) {
            super.setMessage("该请求参数PROFITFLAG:[" + this.PROFITFLAG + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.SALEORGCODE) && this.SALEORGCODE.length() > 10) {
            super.setMessage("该请求参数SALEORGCODE:[" + this.SALEORGCODE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.RISKLEVEI) && this.RISKLEVEI.length() > 10) {
            super.setMessage("该请求参数RISKLEVEI:[" + this.RISKLEVEI + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.SELLAMOUNTMIN) && this.SELLAMOUNTMIN.length() > 26) {
            super.setMessage("该请求参数SELLAMOUNTMIN:[" + this.SELLAMOUNTMIN + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.SELLAMOUNTMAX) && this.SELLAMOUNTMAX.length() > 26) {
            super.setMessage("该请求参数SELLAMOUNTMAX:[" + this.SELLAMOUNTMAX + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.TERMINTER) && this.TERMINTER.length() > 10) {
            super.setMessage("该请求参数TERMINTER:[" + this.TERMINTER + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.BUYSTARTDATE) && this.BUYSTARTDATE.length() > 10) {
            super.setMessage("该请求参数BUYSTARTDATE:[" + this.BUYSTARTDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.BUYENDDATE) && this.BUYENDDATE.length() > 10) {
            super.setMessage("该请求参数BUYENDDATE:[" + this.BUYENDDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.VDATEMIN) && this.VDATEMIN.length() > 10) {
            super.setMessage("该请求参数VDATEMIN:[" + this.VDATEMIN + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.MDATEMAX) && this.MDATEMAX.length() > 10) {
            super.setMessage("该请求参数MDATEMAX:[" + this.MDATEMAX + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.CCY) && this.CCY.length() > 3) {
            super.setMessage("该请求参数CCY:[" + this.CCY + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISBUY) && this.ISBUY.length() > 1) {
            super.setMessage("该请求参数ISBUY:[" + this.ISBUY + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.SORTFIELD) && this.SORTFIELD.length() > 50) {
            super.setMessage("该请求参数SORTFIELD:[" + this.SORTFIELD + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.SORTTYPE) && this.SORTTYPE.length() > 1) {
            super.setMessage("该请求参数SORTTYPE:[" + this.SORTTYPE + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISMAKEBUY) && this.ISMAKEBUY.length() > 8) {
            super.setMessage("该请求参数ISMAKEBUY:[" + this.ISMAKEBUY + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.CUSNUM) && this.CUSNUM.length() > 16) {
            super.setMessage("该请求参数CUSNUM:[" + this.CUSNUM + "]超过规定最大长度（16位）！");
            return false;
        }
		return true;
	}

}
