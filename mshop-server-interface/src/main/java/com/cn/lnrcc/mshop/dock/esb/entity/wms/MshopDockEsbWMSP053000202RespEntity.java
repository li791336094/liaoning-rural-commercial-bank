package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000202-理财产品详细信息查询V2.1.xlsx
 */
public class MshopDockEsbWMSP053000202RespEntity extends MshopDockEsbWMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String PRODID = null;

    /** 产品名称 */
    private String PRODNAME = null;

    /** 预期收益率 */
    private String INVESTRATE = null;

    /** 剩余额度 */
    private String SURPRINAMT = null;

    /** 认购费率 */
    private String FEERATE = null;

    /** 认购起点 */
    private String SSUBSTARTAMT = null;

    /** 申购费率 */
    private String FEERATE2 = null;

    /** 产品类型 */
    private String RATETYPE = null;

    /** 收益类型 */
    private String PROFITFLAG = null;

    /** 币种 */
    private String CCY = null;

    /** 递增金额 */
    private String SSUPSTARTAMT = null;

    /** 赎回费率 */
    private String REDRATE = null;

    /** 募集开始日 */
    private String RAISESTARTDATE = null;

    /** 募集结束日 */
    private String RAISEENDDATE = null;

    /** 净值 */
    private String NETVALUE = null;

    /** 净值日期 */
    private String NATVALUEDATE = null;

    /** 起息日 */
    private String VDATE = null;

    /** 到期日 */
    private String MDATE = null;

    /** 期限（天） */
    private String TERM = null;

    /** 产品风险等级 */
    private String RISKLEVEL = null;

    /** 机构递增金额 */
    private String ISUPSTARTAMT = null;

    /** 机构认购起点金额 */
    private String ISUBSTARTAMT = null;

    /** 个人申购起点金额 */
    private String SSUBSTARTAMTSG = null;

    /** 机构申购起点金额 */
    private String ISUBSTARTAMTSG = null;

    /** 成立标识 */
    private String ISSUEFLAG = null;

    /** 分红方式 */
    private String SHARETYPE = null;

    /** 是否允许购买 */
    private String BUYFLAG = null;

    /** 不能购买原因 */
    private String UNBUYINFO = null;

    /** 机构赎回起点 */
    private String IREDSTARTAMT = null;

    /** 个人赎回起点 */
    private String SREDSTARTAMT = null;

    /** 产品赎回比例上限（%） */
    private String REDSCALE = null;

    /** 最低持有份额 */
    private String MINHOLDSHARE = null;

    /** 业绩比较基准上限 */
    private String PROPRATEMAX = null;

    /** 业绩比较基准下限 */
    private String PROPRATEMIN = null;

    /** 发行机构名称 */
    private String AGCBANKNAME = null;

    /** 开放开始日 */
    private String OPENSTART = null;

    /** 开放结束日 */
    private String OPENEND = null;

    /** 业绩比较基准说明 */
    private String DESCRIPTION = null;

    /** 历史年化收益 */
    private String HISTORYINCOME = null;

    /** 赎回确认日 */
    private String REDEMDEADLINE = null;

    /** 开放期最后一天结束时间 */
    private String RAISEENDTIME = null;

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
	 * @return 预期收益率
	 */
	public String getINVESTRATE() {
		return this.INVESTRATE;
	}

	/**
	 * @param 预期收益率
	 */
	public void setINVESTRATE(String INVESTRATE) {
		this.INVESTRATE = INVESTRATE;
	}

	/**
	 * @return 剩余额度
	 */
	public String getSURPRINAMT() {
		return this.SURPRINAMT;
	}

	/**
	 * @param 剩余额度
	 */
	public void setSURPRINAMT(String SURPRINAMT) {
		this.SURPRINAMT = SURPRINAMT;
	}

	/**
	 * @return 认购费率
	 */
	public String getFEERATE() {
		return this.FEERATE;
	}

	/**
	 * @param 认购费率
	 */
	public void setFEERATE(String FEERATE) {
		this.FEERATE = FEERATE;
	}

	/**
	 * @return 认购起点
	 */
	public String getSSUBSTARTAMT() {
		return this.SSUBSTARTAMT;
	}

	/**
	 * @param 认购起点
	 */
	public void setSSUBSTARTAMT(String SSUBSTARTAMT) {
		this.SSUBSTARTAMT = SSUBSTARTAMT;
	}

	/**
	 * @return 申购费率
	 */
	public String getFEERATE2() {
		return this.FEERATE2;
	}

	/**
	 * @param 申购费率
	 */
	public void setFEERATE2(String FEERATE2) {
		this.FEERATE2 = FEERATE2;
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
	 * @return 递增金额
	 */
	public String getSSUPSTARTAMT() {
		return this.SSUPSTARTAMT;
	}

	/**
	 * @param 递增金额
	 */
	public void setSSUPSTARTAMT(String SSUPSTARTAMT) {
		this.SSUPSTARTAMT = SSUPSTARTAMT;
	}

	/**
	 * @return 赎回费率
	 */
	public String getREDRATE() {
		return this.REDRATE;
	}

	/**
	 * @param 赎回费率
	 */
	public void setREDRATE(String REDRATE) {
		this.REDRATE = REDRATE;
	}

	/**
	 * @return 募集开始日
	 */
	public String getRAISESTARTDATE() {
		return this.RAISESTARTDATE;
	}

	/**
	 * @param 募集开始日
	 */
	public void setRAISESTARTDATE(String RAISESTARTDATE) {
		this.RAISESTARTDATE = RAISESTARTDATE;
	}

	/**
	 * @return 募集结束日
	 */
	public String getRAISEENDDATE() {
		return this.RAISEENDDATE;
	}

	/**
	 * @param 募集结束日
	 */
	public void setRAISEENDDATE(String RAISEENDDATE) {
		this.RAISEENDDATE = RAISEENDDATE;
	}

	/**
	 * @return 净值
	 */
	public String getNETVALUE() {
		return this.NETVALUE;
	}

	/**
	 * @param 净值
	 */
	public void setNETVALUE(String NETVALUE) {
		this.NETVALUE = NETVALUE;
	}

	/**
	 * @return 净值日期
	 */
	public String getNATVALUEDATE() {
		return this.NATVALUEDATE;
	}

	/**
	 * @param 净值日期
	 */
	public void setNATVALUEDATE(String NATVALUEDATE) {
		this.NATVALUEDATE = NATVALUEDATE;
	}

	/**
	 * @return 起息日
	 */
	public String getVDATE() {
		return this.VDATE;
	}

	/**
	 * @param 起息日
	 */
	public void setVDATE(String VDATE) {
		this.VDATE = VDATE;
	}

	/**
	 * @return 到期日
	 */
	public String getMDATE() {
		return this.MDATE;
	}

	/**
	 * @param 到期日
	 */
	public void setMDATE(String MDATE) {
		this.MDATE = MDATE;
	}

	/**
	 * @return 期限（天）
	 */
	public String getTERM() {
		return this.TERM;
	}

	/**
	 * @param 期限（天）
	 */
	public void setTERM(String TERM) {
		this.TERM = TERM;
	}

	/**
	 * @return 产品风险等级
	 */
	public String getRISKLEVEL() {
		return this.RISKLEVEL;
	}

	/**
	 * @param 产品风险等级
	 */
	public void setRISKLEVEL(String RISKLEVEL) {
		this.RISKLEVEL = RISKLEVEL;
	}

	/**
	 * @return 机构递增金额
	 */
	public String getISUPSTARTAMT() {
		return this.ISUPSTARTAMT;
	}

	/**
	 * @param 机构递增金额
	 */
	public void setISUPSTARTAMT(String ISUPSTARTAMT) {
		this.ISUPSTARTAMT = ISUPSTARTAMT;
	}

	/**
	 * @return 机构认购起点金额
	 */
	public String getISUBSTARTAMT() {
		return this.ISUBSTARTAMT;
	}

	/**
	 * @param 机构认购起点金额
	 */
	public void setISUBSTARTAMT(String ISUBSTARTAMT) {
		this.ISUBSTARTAMT = ISUBSTARTAMT;
	}

	/**
	 * @return 个人申购起点金额
	 */
	public String getSSUBSTARTAMTSG() {
		return this.SSUBSTARTAMTSG;
	}

	/**
	 * @param 个人申购起点金额
	 */
	public void setSSUBSTARTAMTSG(String SSUBSTARTAMTSG) {
		this.SSUBSTARTAMTSG = SSUBSTARTAMTSG;
	}

	/**
	 * @return 机构申购起点金额
	 */
	public String getISUBSTARTAMTSG() {
		return this.ISUBSTARTAMTSG;
	}

	/**
	 * @param 机构申购起点金额
	 */
	public void setISUBSTARTAMTSG(String ISUBSTARTAMTSG) {
		this.ISUBSTARTAMTSG = ISUBSTARTAMTSG;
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
	 * @return 分红方式
	 */
	public String getSHARETYPE() {
		return this.SHARETYPE;
	}

	/**
	 * @param 分红方式
	 */
	public void setSHARETYPE(String SHARETYPE) {
		this.SHARETYPE = SHARETYPE;
	}

	/**
	 * @return 是否允许购买
	 */
	public String getBUYFLAG() {
		return this.BUYFLAG;
	}

	/**
	 * @param 是否允许购买
	 */
	public void setBUYFLAG(String BUYFLAG) {
		this.BUYFLAG = BUYFLAG;
	}

	/**
	 * @return 不能购买原因
	 */
	public String getUNBUYINFO() {
		return this.UNBUYINFO;
	}

	/**
	 * @param 不能购买原因
	 */
	public void setUNBUYINFO(String UNBUYINFO) {
		this.UNBUYINFO = UNBUYINFO;
	}

	/**
	 * @return 机构赎回起点
	 */
	public String getIREDSTARTAMT() {
		return this.IREDSTARTAMT;
	}

	/**
	 * @param 机构赎回起点
	 */
	public void setIREDSTARTAMT(String IREDSTARTAMT) {
		this.IREDSTARTAMT = IREDSTARTAMT;
	}

	/**
	 * @return 个人赎回起点
	 */
	public String getSREDSTARTAMT() {
		return this.SREDSTARTAMT;
	}

	/**
	 * @param 个人赎回起点
	 */
	public void setSREDSTARTAMT(String SREDSTARTAMT) {
		this.SREDSTARTAMT = SREDSTARTAMT;
	}

	/**
	 * @return 产品赎回比例上限（%）
	 */
	public String getREDSCALE() {
		return this.REDSCALE;
	}

	/**
	 * @param 产品赎回比例上限（%）
	 */
	public void setREDSCALE(String REDSCALE) {
		this.REDSCALE = REDSCALE;
	}

	/**
	 * @return 最低持有份额
	 */
	public String getMINHOLDSHARE() {
		return this.MINHOLDSHARE;
	}

	/**
	 * @param 最低持有份额
	 */
	public void setMINHOLDSHARE(String MINHOLDSHARE) {
		this.MINHOLDSHARE = MINHOLDSHARE;
	}

	/**
	 * @return 业绩比较基准上限
	 */
	public String getPROPRATEMAX() {
		return this.PROPRATEMAX;
	}

	/**
	 * @param 业绩比较基准上限
	 */
	public void setPROPRATEMAX(String PROPRATEMAX) {
		this.PROPRATEMAX = PROPRATEMAX;
	}

	/**
	 * @return 业绩比较基准下限
	 */
	public String getPROPRATEMIN() {
		return this.PROPRATEMIN;
	}

	/**
	 * @param 业绩比较基准下限
	 */
	public void setPROPRATEMIN(String PROPRATEMIN) {
		this.PROPRATEMIN = PROPRATEMIN;
	}

	/**
	 * @return 发行机构名称
	 */
	public String getAGCBANKNAME() {
		return this.AGCBANKNAME;
	}

	/**
	 * @param 发行机构名称
	 */
	public void setAGCBANKNAME(String AGCBANKNAME) {
		this.AGCBANKNAME = AGCBANKNAME;
	}

	/**
	 * @return 开放开始日
	 */
	public String getOPENSTART() {
		return this.OPENSTART;
	}

	/**
	 * @param 开放开始日
	 */
	public void setOPENSTART(String OPENSTART) {
		this.OPENSTART = OPENSTART;
	}

	/**
	 * @return 开放结束日
	 */
	public String getOPENEND() {
		return this.OPENEND;
	}

	/**
	 * @param 开放结束日
	 */
	public void setOPENEND(String OPENEND) {
		this.OPENEND = OPENEND;
	}

	/**
	 * @return 业绩比较基准说明
	 */
	public String getDESCRIPTION() {
		return this.DESCRIPTION;
	}

	/**
	 * @param 业绩比较基准说明
	 */
	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	/**
	 * @return 历史年化收益
	 */
	public String getHISTORYINCOME() {
		return this.HISTORYINCOME;
	}

	/**
	 * @param 历史年化收益
	 */
	public void setHISTORYINCOME(String HISTORYINCOME) {
		this.HISTORYINCOME = HISTORYINCOME;
	}

	/**
	 * @return 赎回确认日
	 */
	public String getREDEMDEADLINE() {
		return this.REDEMDEADLINE;
	}

	/**
	 * @param 赎回确认日
	 */
	public void setREDEMDEADLINE(String REDEMDEADLINE) {
		this.REDEMDEADLINE = REDEMDEADLINE;
	}

	/**
	 * @return 开放期最后一天结束时间
	 */
	public String getRAISEENDTIME() {
		return this.RAISEENDTIME;
	}

	/**
	 * @param 开放期最后一天结束时间
	 */
	public void setRAISEENDTIME(String RAISEENDTIME) {
		this.RAISEENDTIME = RAISEENDTIME;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000202RespEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000202RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000202RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000202RespEntityMapAppHead = super.getMshopDockEsbWMSCommonRespEntityMap();
        if (mshopDockEsbWMSP053000202RespEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000202RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000202RespEntityMapAppHead.size() > 0) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("AppHead", mshopDockEsbWMSP053000202RespEntityMapAppHead);
        }
        // 产品代码
        if (super.isNotEmpty(this.PRODID)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("PRODID", this.PRODID);
        }
        // 产品名称
        if (super.isNotEmpty(this.PRODNAME)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("PRODNAME", this.PRODNAME);
        }
        // 预期收益率
        if (super.isNotEmpty(this.INVESTRATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("INVESTRATE", this.INVESTRATE);
        }
        // 剩余额度
        if (super.isNotEmpty(this.SURPRINAMT)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("SURPRINAMT", this.SURPRINAMT);
        }
        // 认购费率
        if (super.isNotEmpty(this.FEERATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("FEERATE", this.FEERATE);
        }
        // 认购起点
        if (super.isNotEmpty(this.SSUBSTARTAMT)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("SSUBSTARTAMT", this.SSUBSTARTAMT);
        }
        // 申购费率
        if (super.isNotEmpty(this.FEERATE2)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("FEERATE2", this.FEERATE2);
        }
        // 产品类型
        if (super.isNotEmpty(this.RATETYPE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("RATETYPE", this.RATETYPE);
        }
        // 收益类型
        if (super.isNotEmpty(this.PROFITFLAG)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("PROFITFLAG", this.PROFITFLAG);
        }
        // 币种
        if (super.isNotEmpty(this.CCY)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("CCY", this.CCY);
        }
        // 递增金额
        if (super.isNotEmpty(this.SSUPSTARTAMT)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("SSUPSTARTAMT", this.SSUPSTARTAMT);
        }
        // 赎回费率
        if (super.isNotEmpty(this.REDRATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("REDRATE", this.REDRATE);
        }
        // 募集开始日
        if (super.isNotEmpty(this.RAISESTARTDATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("RAISESTARTDATE", this.RAISESTARTDATE);
        }
        // 募集结束日
        if (super.isNotEmpty(this.RAISEENDDATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("RAISEENDDATE", this.RAISEENDDATE);
        }
        // 净值
        if (super.isNotEmpty(this.NETVALUE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("NETVALUE", this.NETVALUE);
        }
        // 净值日期
        if (super.isNotEmpty(this.NATVALUEDATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("NATVALUEDATE", this.NATVALUEDATE);
        }
        // 起息日
        if (super.isNotEmpty(this.VDATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("VDATE", this.VDATE);
        }
        // 到期日
        if (super.isNotEmpty(this.MDATE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("MDATE", this.MDATE);
        }
        // 期限（天）
        if (super.isNotEmpty(this.TERM)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("TERM", this.TERM);
        }
        // 产品风险等级
        if (super.isNotEmpty(this.RISKLEVEL)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("RISKLEVEL", this.RISKLEVEL);
        }
        // 机构递增金额
        if (super.isNotEmpty(this.ISUPSTARTAMT)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("ISUPSTARTAMT", this.ISUPSTARTAMT);
        }
        // 机构认购起点金额
        if (super.isNotEmpty(this.ISUBSTARTAMT)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("ISUBSTARTAMT", this.ISUBSTARTAMT);
        }
        // 个人申购起点金额
        if (super.isNotEmpty(this.SSUBSTARTAMTSG)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("SSUBSTARTAMTSG", this.SSUBSTARTAMTSG);
        }
        // 机构申购起点金额
        if (super.isNotEmpty(this.ISUBSTARTAMTSG)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("ISUBSTARTAMTSG", this.ISUBSTARTAMTSG);
        }
        // 成立标识
        if (super.isNotEmpty(this.ISSUEFLAG)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("ISSUEFLAG", this.ISSUEFLAG);
        }
        // 分红方式
        if (super.isNotEmpty(this.SHARETYPE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("SHARETYPE", this.SHARETYPE);
        }
        // 是否允许购买
        if (super.isNotEmpty(this.BUYFLAG)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("BUYFLAG", this.BUYFLAG);
        }
        // 不能购买原因
        if (super.isNotEmpty(this.UNBUYINFO)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("UNBUYINFO", this.UNBUYINFO);
        }
        // 机构赎回起点
        if (super.isNotEmpty(this.IREDSTARTAMT)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("IREDSTARTAMT", this.IREDSTARTAMT);
        }
        // 个人赎回起点
        if (super.isNotEmpty(this.SREDSTARTAMT)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("SREDSTARTAMT", this.SREDSTARTAMT);
        }
        // 产品赎回比例上限（%）
        if (super.isNotEmpty(this.REDSCALE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("REDSCALE", this.REDSCALE);
        }
        // 最低持有份额
        if (super.isNotEmpty(this.MINHOLDSHARE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("MINHOLDSHARE", this.MINHOLDSHARE);
        }
        // 业绩比较基准上限
        if (super.isNotEmpty(this.PROPRATEMAX)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("PROPRATEMAX", this.PROPRATEMAX);
        }
        // 业绩比较基准下限
        if (super.isNotEmpty(this.PROPRATEMIN)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("PROPRATEMIN", this.PROPRATEMIN);
        }
        // 发行机构名称
        if (super.isNotEmpty(this.AGCBANKNAME)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("AGCBANKNAME", this.AGCBANKNAME);
        }
        // 开放开始日
        if (super.isNotEmpty(this.OPENSTART)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("OPENSTART", this.OPENSTART);
        }
        // 开放结束日
        if (super.isNotEmpty(this.OPENEND)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("OPENEND", this.OPENEND);
        }
        // 业绩比较基准说明
        if (super.isNotEmpty(this.DESCRIPTION)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("DESCRIPTION", this.DESCRIPTION);
        }
        // 历史年化收益
        if (super.isNotEmpty(this.HISTORYINCOME)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("HISTORYINCOME", this.HISTORYINCOME);
        }
        // 赎回确认日
        if (super.isNotEmpty(this.REDEMDEADLINE)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("REDEMDEADLINE", this.REDEMDEADLINE);
        }
        // 开放期最后一天结束时间
        if (super.isNotEmpty(this.RAISEENDTIME)) {
            mshopDockEsbWMSP053000202RespEntityMapBody.put("RAISEENDTIME", this.RAISEENDTIME);
        }
        mshopDockEsbWMSP053000202RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMSP053000202RespEntityMap.put("Body", mshopDockEsbWMSP053000202RespEntityMapBody);
		return mshopDockEsbWMSP053000202RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000202RespEntityMap(Map<String, Object> mshopDockEsbWMSP053000202RespEntityMap) {

        Map<String, Object> mshopDockEsbWMSP053000202RespEntityMapHead = (Map<String, Object>) mshopDockEsbWMSP053000202RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMSP053000202RespEntityMapBody = (Map<String, Object>) mshopDockEsbWMSP053000202RespEntityMap.get("Body");
        if (mshopDockEsbWMSP053000202RespEntityMapHead != null
        		&& !mshopDockEsbWMSP053000202RespEntityMapHead.isEmpty()
        		&& mshopDockEsbWMSP053000202RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMSP053000202RespEntityMapHead);
        }
        if (mshopDockEsbWMSP053000202RespEntityMapBody == null
        		|| mshopDockEsbWMSP053000202RespEntityMapBody.isEmpty()
        		|| mshopDockEsbWMSP053000202RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMSP053000202RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMSP053000202RespEntityMapBody.get("AppHead");
        if (mshopDockEsbWMSP053000202RespEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000202RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000202RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMSCommonRespEntityMap(mshopDockEsbWMSP053000202RespEntityMapAppHead);
        }
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("PRODID"))) {
            this.PRODID = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("PRODID");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("PRODNAME"))) {
            this.PRODNAME = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("PRODNAME");
        }

        // 预期收益率
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("INVESTRATE"))) {
            this.INVESTRATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("INVESTRATE");
        }

        // 剩余额度
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("SURPRINAMT"))) {
            this.SURPRINAMT = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("SURPRINAMT");
        }

        // 认购费率
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("FEERATE"))) {
            this.FEERATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("FEERATE");
        }

        // 认购起点
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("SSUBSTARTAMT"))) {
            this.SSUBSTARTAMT = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("SSUBSTARTAMT");
        }

        // 申购费率
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("FEERATE2"))) {
            this.FEERATE2 = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("FEERATE2");
        }

        // 产品类型
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("RATETYPE"))) {
            this.RATETYPE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("RATETYPE");
        }

        // 收益类型
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("PROFITFLAG"))) {
            this.PROFITFLAG = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("PROFITFLAG");
        }

        // 币种
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("CCY"))) {
            this.CCY = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("CCY");
        }

        // 递增金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("SSUPSTARTAMT"))) {
            this.SSUPSTARTAMT = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("SSUPSTARTAMT");
        }

        // 赎回费率
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("REDRATE"))) {
            this.REDRATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("REDRATE");
        }

        // 募集开始日
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("RAISESTARTDATE"))) {
            this.RAISESTARTDATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("RAISESTARTDATE");
        }

        // 募集结束日
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("RAISEENDDATE"))) {
            this.RAISEENDDATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("RAISEENDDATE");
        }

        // 净值
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("NETVALUE"))) {
            this.NETVALUE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("NETVALUE");
        }

        // 净值日期
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("NATVALUEDATE"))) {
            this.NATVALUEDATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("NATVALUEDATE");
        }

        // 起息日
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("VDATE"))) {
            this.VDATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("VDATE");
        }

        // 到期日
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("MDATE"))) {
            this.MDATE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("MDATE");
        }

        // 期限（天）
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("TERM"))) {
            this.TERM = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("TERM");
        }

        // 产品风险等级
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("RISKLEVEL"))) {
            this.RISKLEVEL = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("RISKLEVEL");
        }

        // 机构递增金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("ISUPSTARTAMT"))) {
            this.ISUPSTARTAMT = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("ISUPSTARTAMT");
        }

        // 机构认购起点金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("ISUBSTARTAMT"))) {
            this.ISUBSTARTAMT = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("ISUBSTARTAMT");
        }

        // 个人申购起点金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("SSUBSTARTAMTSG"))) {
            this.SSUBSTARTAMTSG = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("SSUBSTARTAMTSG");
        }

        // 机构申购起点金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("ISUBSTARTAMTSG"))) {
            this.ISUBSTARTAMTSG = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("ISUBSTARTAMTSG");
        }

        // 成立标识
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("ISSUEFLAG"))) {
            this.ISSUEFLAG = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("ISSUEFLAG");
        }

        // 分红方式
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("SHARETYPE"))) {
            this.SHARETYPE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("SHARETYPE");
        }

        // 是否允许购买
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("BUYFLAG"))) {
            this.BUYFLAG = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("BUYFLAG");
        }

        // 不能购买原因
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("UNBUYINFO"))) {
            this.UNBUYINFO = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("UNBUYINFO");
        }

        // 机构赎回起点
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("IREDSTARTAMT"))) {
            this.IREDSTARTAMT = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("IREDSTARTAMT");
        }

        // 个人赎回起点
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("SREDSTARTAMT"))) {
            this.SREDSTARTAMT = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("SREDSTARTAMT");
        }

        // 产品赎回比例上限（%）
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("REDSCALE"))) {
            this.REDSCALE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("REDSCALE");
        }

        // 最低持有份额
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("MINHOLDSHARE"))) {
            this.MINHOLDSHARE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("MINHOLDSHARE");
        }

        // 业绩比较基准上限
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("PROPRATEMAX"))) {
            this.PROPRATEMAX = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("PROPRATEMAX");
        }

        // 业绩比较基准下限
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("PROPRATEMIN"))) {
            this.PROPRATEMIN = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("PROPRATEMIN");
        }

        // 发行机构名称
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("AGCBANKNAME"))) {
            this.AGCBANKNAME = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("AGCBANKNAME");
        }

        // 开放开始日
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("OPENSTART"))) {
            this.OPENSTART = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("OPENSTART");
        }

        // 开放结束日
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("OPENEND"))) {
            this.OPENEND = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("OPENEND");
        }

        // 业绩比较基准说明
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("DESCRIPTION"))) {
            this.DESCRIPTION = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("DESCRIPTION");
        }

        // 历史年化收益
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("HISTORYINCOME"))) {
            this.HISTORYINCOME = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("HISTORYINCOME");
        }

        // 赎回确认日
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("REDEMDEADLINE"))) {
            this.REDEMDEADLINE = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("REDEMDEADLINE");
        }

        // 开放期最后一天结束时间
        if (super.isNotEmpty(mshopDockEsbWMSP053000202RespEntityMapBody.get("RAISEENDTIME"))) {
            this.RAISEENDTIME = (String) mshopDockEsbWMSP053000202RespEntityMapBody.get("RAISEENDTIME");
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
        if (super.isNotEmpty(this.INVESTRATE) && this.INVESTRATE.length() > 26) {
            super.setMessage("该请求参数INVESTRATE:[" + this.INVESTRATE + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.SURPRINAMT) && this.SURPRINAMT.length() > 26) {
            super.setMessage("该请求参数SURPRINAMT:[" + this.SURPRINAMT + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.FEERATE) && this.FEERATE.length() > 26) {
            super.setMessage("该请求参数FEERATE:[" + this.FEERATE + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.SSUBSTARTAMT) && this.SSUBSTARTAMT.length() > 26) {
            super.setMessage("该请求参数SSUBSTARTAMT:[" + this.SSUBSTARTAMT + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.FEERATE2) && this.FEERATE2.length() > 26) {
            super.setMessage("该请求参数FEERATE2:[" + this.FEERATE2 + "]超过规定最大长度（26位）！");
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
        if (super.isNotEmpty(this.CCY) && this.CCY.length() > 3) {
            super.setMessage("该请求参数CCY:[" + this.CCY + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.SSUPSTARTAMT) && this.SSUPSTARTAMT.length() > 26) {
            super.setMessage("该请求参数SSUPSTARTAMT:[" + this.SSUPSTARTAMT + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.REDRATE) && this.REDRATE.length() > 26) {
            super.setMessage("该请求参数REDRATE:[" + this.REDRATE + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.RAISESTARTDATE) && this.RAISESTARTDATE.length() > 10) {
            super.setMessage("该请求参数RAISESTARTDATE:[" + this.RAISESTARTDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.RAISEENDDATE) && this.RAISEENDDATE.length() > 10) {
            super.setMessage("该请求参数RAISEENDDATE:[" + this.RAISEENDDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.NETVALUE) && this.NETVALUE.length() > 26) {
            super.setMessage("该请求参数NETVALUE:[" + this.NETVALUE + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.NATVALUEDATE) && this.NATVALUEDATE.length() > 10) {
            super.setMessage("该请求参数NATVALUEDATE:[" + this.NATVALUEDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.VDATE) && this.VDATE.length() > 10) {
            super.setMessage("该请求参数VDATE:[" + this.VDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.MDATE) && this.MDATE.length() > 10) {
            super.setMessage("该请求参数MDATE:[" + this.MDATE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.TERM) && this.TERM.length() > 10) {
            super.setMessage("该请求参数TERM:[" + this.TERM + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.RISKLEVEL) && this.RISKLEVEL.length() > 2) {
            super.setMessage("该请求参数RISKLEVEL:[" + this.RISKLEVEL + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISUPSTARTAMT) && this.ISUPSTARTAMT.length() > 26) {
            super.setMessage("该请求参数ISUPSTARTAMT:[" + this.ISUPSTARTAMT + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISUBSTARTAMT) && this.ISUBSTARTAMT.length() > 26) {
            super.setMessage("该请求参数ISUBSTARTAMT:[" + this.ISUBSTARTAMT + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.SSUBSTARTAMTSG) && this.SSUBSTARTAMTSG.length() > 26) {
            super.setMessage("该请求参数SSUBSTARTAMTSG:[" + this.SSUBSTARTAMTSG + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISUBSTARTAMTSG) && this.ISUBSTARTAMTSG.length() > 26) {
            super.setMessage("该请求参数ISUBSTARTAMTSG:[" + this.ISUBSTARTAMTSG + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISSUEFLAG) && this.ISSUEFLAG.length() > 10) {
            super.setMessage("该请求参数ISSUEFLAG:[" + this.ISSUEFLAG + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.SHARETYPE) && this.SHARETYPE.length() > 10) {
            super.setMessage("该请求参数SHARETYPE:[" + this.SHARETYPE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.BUYFLAG) && this.BUYFLAG.length() > 1) {
            super.setMessage("该请求参数BUYFLAG:[" + this.BUYFLAG + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.UNBUYINFO) && this.UNBUYINFO.length() > 100) {
            super.setMessage("该请求参数UNBUYINFO:[" + this.UNBUYINFO + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.IREDSTARTAMT) && this.IREDSTARTAMT.length() > 26) {
            super.setMessage("该请求参数IREDSTARTAMT:[" + this.IREDSTARTAMT + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.SREDSTARTAMT) && this.SREDSTARTAMT.length() > 26) {
            super.setMessage("该请求参数SREDSTARTAMT:[" + this.SREDSTARTAMT + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.REDSCALE) && this.REDSCALE.length() > 26) {
            super.setMessage("该请求参数REDSCALE:[" + this.REDSCALE + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.MINHOLDSHARE) && this.MINHOLDSHARE.length() > 26) {
            super.setMessage("该请求参数MINHOLDSHARE:[" + this.MINHOLDSHARE + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.PROPRATEMAX) && this.PROPRATEMAX.length() > 26) {
            super.setMessage("该请求参数PROPRATEMAX:[" + this.PROPRATEMAX + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.PROPRATEMIN) && this.PROPRATEMIN.length() > 26) {
            super.setMessage("该请求参数PROPRATEMIN:[" + this.PROPRATEMIN + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.AGCBANKNAME) && this.AGCBANKNAME.length() > 50) {
            super.setMessage("该请求参数AGCBANKNAME:[" + this.AGCBANKNAME + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.OPENSTART) && this.OPENSTART.length() > 10) {
            super.setMessage("该请求参数OPENSTART:[" + this.OPENSTART + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.OPENEND) && this.OPENEND.length() > 10) {
            super.setMessage("该请求参数OPENEND:[" + this.OPENEND + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.DESCRIPTION) && this.DESCRIPTION.length() > 250) {
            super.setMessage("该请求参数DESCRIPTION:[" + this.DESCRIPTION + "]超过规定最大长度（250位）！");
            return false;
        }
        if (super.isNotEmpty(this.HISTORYINCOME) && this.HISTORYINCOME.length() > 20) {
            super.setMessage("该请求参数HISTORYINCOME:[" + this.HISTORYINCOME + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.REDEMDEADLINE) && this.REDEMDEADLINE.length() > 10) {
            super.setMessage("该请求参数REDEMDEADLINE:[" + this.REDEMDEADLINE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.RAISEENDTIME) && this.RAISEENDTIME.length() > 10) {
            super.setMessage("该请求参数RAISEENDTIME:[" + this.RAISEENDTIME + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
