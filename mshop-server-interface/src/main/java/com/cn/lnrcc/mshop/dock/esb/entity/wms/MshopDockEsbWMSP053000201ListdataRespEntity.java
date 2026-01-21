package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000201-理财产品列表查询V1.8.xlsx
 */
public class MshopDockEsbWMSP053000201ListdataRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品风险等级 */
    private String RISKLEVEL = null;

    /** 期限(天) */
    private String TERM = null;

    /** 净值 */
    private String NETVALUE = null;

    /** 预期收益率 */
    private String INVESTRATE = null;

    /** 到期日 */
    private String MDATE = null;

    /** 产品代码 */
    private String PRODID = null;

    /** 剩余额度 */
    private String SURPRINAMT = null;

    /** 产品类型 */
    private String RATETYPE = null;

    /** 个人递增金额 */
    private String SSUPSTARTAMT = null;

    /** 收益类型 */
    private String PROFITFLAG = null;

    /** 产品名称 */
    private String PRODNAME = null;

    /** 机构递增金额 */
    private String ISUPSTARTAMT = null;

    /** 成立标识 */
    private String ISSUEFLAG = null;

    /** 币种 */
    private String CCY = null;

    /** 个人申购起点金额 */
    private String SSUBSTARTAMTSG = null;

    /** 机构认购起点金额 */
    private String ISUBSTARTAMT = null;

    /** 起息日 */
    private String VDATE = null;

    /** 是否允许购买 */
    private String BUYFLAG = null;

    /** 分红方式 */
    private String SHARETYPE = null;

    /** 募集开始日 */
    private String RAISESTARTDATE = null;

    /** 机构申购起点金额 */
    private String ISUBSTARTAMTSG = null;

    /** 募集结束日 */
    private String RAISEENDDATE = null;

    /** 个人认购起点 */
    private String SSUBSTARTAMT = null;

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

    /** 产品信息文件路径 */
    private String FILEPATH = null;

    /** 业绩比较基准说明 */
    private String DESCRIPTION = null;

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
	 * @return 期限(天)
	 */
	public String getTERM() {
		return this.TERM;
	}

	/**
	 * @param 期限(天)
	 */
	public void setTERM(String TERM) {
		this.TERM = TERM;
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
	 * @return 个人递增金额
	 */
	public String getSSUPSTARTAMT() {
		return this.SSUPSTARTAMT;
	}

	/**
	 * @param 个人递增金额
	 */
	public void setSSUPSTARTAMT(String SSUPSTARTAMT) {
		this.SSUPSTARTAMT = SSUPSTARTAMT;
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
	 * @return 个人认购起点
	 */
	public String getSSUBSTARTAMT() {
		return this.SSUBSTARTAMT;
	}

	/**
	 * @param 个人认购起点
	 */
	public void setSSUBSTARTAMT(String SSUBSTARTAMT) {
		this.SSUBSTARTAMT = SSUBSTARTAMT;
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
	 * @return 产品信息文件路径
	 */
	public String getFILEPATH() {
		return this.FILEPATH;
	}

	/**
	 * @param 产品信息文件路径
	 */
	public void setFILEPATH(String FILEPATH) {
		this.FILEPATH = FILEPATH;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000201ListdataRespEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000201ListdataRespEntityMap = new HashMap<String, Object>();
        // 产品风险等级
        if (super.isNotEmpty(this.RISKLEVEL)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("RISKLEVEL", this.RISKLEVEL);
        }
        // 期限(天)
        if (super.isNotEmpty(this.TERM)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("TERM", this.TERM);
        }
        // 净值
        if (super.isNotEmpty(this.NETVALUE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("NETVALUE", this.NETVALUE);
        }
        // 预期收益率
        if (super.isNotEmpty(this.INVESTRATE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("INVESTRATE", this.INVESTRATE);
        }
        // 到期日
        if (super.isNotEmpty(this.MDATE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("MDATE", this.MDATE);
        }
        // 产品代码
        if (super.isNotEmpty(this.PRODID)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("PRODID", this.PRODID);
        }
        // 剩余额度
        if (super.isNotEmpty(this.SURPRINAMT)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("SURPRINAMT", this.SURPRINAMT);
        }
        // 产品类型
        if (super.isNotEmpty(this.RATETYPE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("RATETYPE", this.RATETYPE);
        }
        // 个人递增金额
        if (super.isNotEmpty(this.SSUPSTARTAMT)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("SSUPSTARTAMT", this.SSUPSTARTAMT);
        }
        // 收益类型
        if (super.isNotEmpty(this.PROFITFLAG)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("PROFITFLAG", this.PROFITFLAG);
        }
        // 产品名称
        if (super.isNotEmpty(this.PRODNAME)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("PRODNAME", this.PRODNAME);
        }
        // 机构递增金额
        if (super.isNotEmpty(this.ISUPSTARTAMT)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("ISUPSTARTAMT", this.ISUPSTARTAMT);
        }
        // 成立标识
        if (super.isNotEmpty(this.ISSUEFLAG)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("ISSUEFLAG", this.ISSUEFLAG);
        }
        // 币种
        if (super.isNotEmpty(this.CCY)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("CCY", this.CCY);
        }
        // 个人申购起点金额
        if (super.isNotEmpty(this.SSUBSTARTAMTSG)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("SSUBSTARTAMTSG", this.SSUBSTARTAMTSG);
        }
        // 机构认购起点金额
        if (super.isNotEmpty(this.ISUBSTARTAMT)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("ISUBSTARTAMT", this.ISUBSTARTAMT);
        }
        // 起息日
        if (super.isNotEmpty(this.VDATE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("VDATE", this.VDATE);
        }
        // 是否允许购买
        if (super.isNotEmpty(this.BUYFLAG)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("BUYFLAG", this.BUYFLAG);
        }
        // 分红方式
        if (super.isNotEmpty(this.SHARETYPE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("SHARETYPE", this.SHARETYPE);
        }
        // 募集开始日
        if (super.isNotEmpty(this.RAISESTARTDATE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("RAISESTARTDATE", this.RAISESTARTDATE);
        }
        // 机构申购起点金额
        if (super.isNotEmpty(this.ISUBSTARTAMTSG)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("ISUBSTARTAMTSG", this.ISUBSTARTAMTSG);
        }
        // 募集结束日
        if (super.isNotEmpty(this.RAISEENDDATE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("RAISEENDDATE", this.RAISEENDDATE);
        }
        // 个人认购起点
        if (super.isNotEmpty(this.SSUBSTARTAMT)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("SSUBSTARTAMT", this.SSUBSTARTAMT);
        }
        // 机构赎回起点
        if (super.isNotEmpty(this.IREDSTARTAMT)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("IREDSTARTAMT", this.IREDSTARTAMT);
        }
        // 个人赎回起点
        if (super.isNotEmpty(this.SREDSTARTAMT)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("SREDSTARTAMT", this.SREDSTARTAMT);
        }
        // 产品赎回比例上限（%）
        if (super.isNotEmpty(this.REDSCALE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("REDSCALE", this.REDSCALE);
        }
        // 最低持有份额
        if (super.isNotEmpty(this.MINHOLDSHARE)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("MINHOLDSHARE", this.MINHOLDSHARE);
        }
        // 业绩比较基准上限
        if (super.isNotEmpty(this.PROPRATEMAX)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("PROPRATEMAX", this.PROPRATEMAX);
        }
        // 业绩比较基准下限
        if (super.isNotEmpty(this.PROPRATEMIN)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("PROPRATEMIN", this.PROPRATEMIN);
        }
        // 产品信息文件路径
        if (super.isNotEmpty(this.FILEPATH)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("FILEPATH", this.FILEPATH);
        }
        // 业绩比较基准说明
        if (super.isNotEmpty(this.DESCRIPTION)) {
            mshopDockEsbWMSP053000201ListdataRespEntityMap.put("DESCRIPTION", this.DESCRIPTION);
        }
		return mshopDockEsbWMSP053000201ListdataRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000201ListdataRespEntityMap(Map<String, Object> mshopDockEsbWMSP053000201ListdataRespEntityMap) {

        // 产品风险等级
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RISKLEVEL"))) {
            this.RISKLEVEL = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RISKLEVEL");
        }

        // 期限(天)
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("TERM"))) {
            this.TERM = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("TERM");
        }

        // 净值
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("NETVALUE"))) {
            this.NETVALUE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("NETVALUE");
        }

        // 预期收益率
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("INVESTRATE"))) {
            this.INVESTRATE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("INVESTRATE");
        }

        // 到期日
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("MDATE"))) {
            this.MDATE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("MDATE");
        }

        // 产品代码
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PRODID"))) {
            this.PRODID = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PRODID");
        }

        // 剩余额度
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SURPRINAMT"))) {
            this.SURPRINAMT = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SURPRINAMT");
        }

        // 产品类型
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RATETYPE"))) {
            this.RATETYPE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RATETYPE");
        }

        // 个人递增金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SSUPSTARTAMT"))) {
            this.SSUPSTARTAMT = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SSUPSTARTAMT");
        }

        // 收益类型
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PROFITFLAG"))) {
            this.PROFITFLAG = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PROFITFLAG");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PRODNAME"))) {
            this.PRODNAME = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PRODNAME");
        }

        // 机构递增金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISUPSTARTAMT"))) {
            this.ISUPSTARTAMT = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISUPSTARTAMT");
        }

        // 成立标识
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISSUEFLAG"))) {
            this.ISSUEFLAG = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISSUEFLAG");
        }

        // 币种
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("CCY"))) {
            this.CCY = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("CCY");
        }

        // 个人申购起点金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SSUBSTARTAMTSG"))) {
            this.SSUBSTARTAMTSG = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SSUBSTARTAMTSG");
        }

        // 机构认购起点金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISUBSTARTAMT"))) {
            this.ISUBSTARTAMT = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISUBSTARTAMT");
        }

        // 起息日
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("VDATE"))) {
            this.VDATE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("VDATE");
        }

        // 是否允许购买
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("BUYFLAG"))) {
            this.BUYFLAG = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("BUYFLAG");
        }

        // 分红方式
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SHARETYPE"))) {
            this.SHARETYPE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SHARETYPE");
        }

        // 募集开始日
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RAISESTARTDATE"))) {
            this.RAISESTARTDATE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RAISESTARTDATE");
        }

        // 机构申购起点金额
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISUBSTARTAMTSG"))) {
            this.ISUBSTARTAMTSG = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("ISUBSTARTAMTSG");
        }

        // 募集结束日
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RAISEENDDATE"))) {
            this.RAISEENDDATE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("RAISEENDDATE");
        }

        // 个人认购起点
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SSUBSTARTAMT"))) {
            this.SSUBSTARTAMT = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SSUBSTARTAMT");
        }

        // 机构赎回起点
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("IREDSTARTAMT"))) {
            this.IREDSTARTAMT = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("IREDSTARTAMT");
        }

        // 个人赎回起点
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SREDSTARTAMT"))) {
            this.SREDSTARTAMT = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("SREDSTARTAMT");
        }

        // 产品赎回比例上限（%）
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("REDSCALE"))) {
            this.REDSCALE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("REDSCALE");
        }

        // 最低持有份额
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("MINHOLDSHARE"))) {
            this.MINHOLDSHARE = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("MINHOLDSHARE");
        }

        // 业绩比较基准上限
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PROPRATEMAX"))) {
            this.PROPRATEMAX = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PROPRATEMAX");
        }

        // 业绩比较基准下限
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PROPRATEMIN"))) {
            this.PROPRATEMIN = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("PROPRATEMIN");
        }

        // 产品信息文件路径
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("FILEPATH"))) {
            this.FILEPATH = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("FILEPATH");
        }

        // 业绩比较基准说明
        if (super.isNotEmpty(mshopDockEsbWMSP053000201ListdataRespEntityMap.get("DESCRIPTION"))) {
            this.DESCRIPTION = (String) mshopDockEsbWMSP053000201ListdataRespEntityMap.get("DESCRIPTION");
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
        if (super.isNotEmpty(this.RISKLEVEL) && this.RISKLEVEL.length() > 21) {
            super.setMessage("该请求参数RISKLEVEL:[" + this.RISKLEVEL + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.TERM) && this.TERM.length() > 22) {
            super.setMessage("该请求参数TERM:[" + this.TERM + "]超过规定最大长度（22位）！");
            return false;
        }
        if (super.isNotEmpty(this.NETVALUE) && this.NETVALUE.length() > 23) {
            super.setMessage("该请求参数NETVALUE:[" + this.NETVALUE + "]超过规定最大长度（23位）！");
            return false;
        }
        if (super.isNotEmpty(this.INVESTRATE) && this.INVESTRATE.length() > 24) {
            super.setMessage("该请求参数INVESTRATE:[" + this.INVESTRATE + "]超过规定最大长度（24位）！");
            return false;
        }
        if (super.isNotEmpty(this.MDATE) && this.MDATE.length() > 25) {
            super.setMessage("该请求参数MDATE:[" + this.MDATE + "]超过规定最大长度（25位）！");
            return false;
        }
        if (super.isNotEmpty(this.PRODID) && this.PRODID.length() > 26) {
            super.setMessage("该请求参数PRODID:[" + this.PRODID + "]超过规定最大长度（26位）！");
            return false;
        }
        if (super.isNotEmpty(this.SURPRINAMT) && this.SURPRINAMT.length() > 27) {
            super.setMessage("该请求参数SURPRINAMT:[" + this.SURPRINAMT + "]超过规定最大长度（27位）！");
            return false;
        }
        if (super.isNotEmpty(this.RATETYPE) && this.RATETYPE.length() > 28) {
            super.setMessage("该请求参数RATETYPE:[" + this.RATETYPE + "]超过规定最大长度（28位）！");
            return false;
        }
        if (super.isNotEmpty(this.SSUPSTARTAMT) && this.SSUPSTARTAMT.length() > 29) {
            super.setMessage("该请求参数SSUPSTARTAMT:[" + this.SSUPSTARTAMT + "]超过规定最大长度（29位）！");
            return false;
        }
        if (super.isNotEmpty(this.PROFITFLAG) && this.PROFITFLAG.length() > 30) {
            super.setMessage("该请求参数PROFITFLAG:[" + this.PROFITFLAG + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.PRODNAME) && this.PRODNAME.length() > 32) {
            super.setMessage("该请求参数PRODNAME:[" + this.PRODNAME + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISUPSTARTAMT) && this.ISUPSTARTAMT.length() > 32) {
            super.setMessage("该请求参数ISUPSTARTAMT:[" + this.ISUPSTARTAMT + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISSUEFLAG) && this.ISSUEFLAG.length() > 33) {
            super.setMessage("该请求参数ISSUEFLAG:[" + this.ISSUEFLAG + "]超过规定最大长度（33位）！");
            return false;
        }
        if (super.isNotEmpty(this.CCY) && this.CCY.length() > 34) {
            super.setMessage("该请求参数CCY:[" + this.CCY + "]超过规定最大长度（34位）！");
            return false;
        }
        if (super.isNotEmpty(this.SSUBSTARTAMTSG) && this.SSUBSTARTAMTSG.length() > 35) {
            super.setMessage("该请求参数SSUBSTARTAMTSG:[" + this.SSUBSTARTAMTSG + "]超过规定最大长度（35位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISUBSTARTAMT) && this.ISUBSTARTAMT.length() > 36) {
            super.setMessage("该请求参数ISUBSTARTAMT:[" + this.ISUBSTARTAMT + "]超过规定最大长度（36位）！");
            return false;
        }
        if (super.isNotEmpty(this.VDATE) && this.VDATE.length() > 37) {
            super.setMessage("该请求参数VDATE:[" + this.VDATE + "]超过规定最大长度（37位）！");
            return false;
        }
        if (super.isNotEmpty(this.BUYFLAG) && this.BUYFLAG.length() > 38) {
            super.setMessage("该请求参数BUYFLAG:[" + this.BUYFLAG + "]超过规定最大长度（38位）！");
            return false;
        }
        if (super.isNotEmpty(this.SHARETYPE) && this.SHARETYPE.length() > 39) {
            super.setMessage("该请求参数SHARETYPE:[" + this.SHARETYPE + "]超过规定最大长度（39位）！");
            return false;
        }
        if (super.isNotEmpty(this.RAISESTARTDATE) && this.RAISESTARTDATE.length() > 40) {
            super.setMessage("该请求参数RAISESTARTDATE:[" + this.RAISESTARTDATE + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.ISUBSTARTAMTSG) && this.ISUBSTARTAMTSG.length() > 41) {
            super.setMessage("该请求参数ISUBSTARTAMTSG:[" + this.ISUBSTARTAMTSG + "]超过规定最大长度（41位）！");
            return false;
        }
        if (super.isNotEmpty(this.RAISEENDDATE) && this.RAISEENDDATE.length() > 42) {
            super.setMessage("该请求参数RAISEENDDATE:[" + this.RAISEENDDATE + "]超过规定最大长度（42位）！");
            return false;
        }
        if (super.isNotEmpty(this.SSUBSTARTAMT) && this.SSUBSTARTAMT.length() > 43) {
            super.setMessage("该请求参数SSUBSTARTAMT:[" + this.SSUBSTARTAMT + "]超过规定最大长度（43位）！");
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
        if (super.isNotEmpty(this.FILEPATH) && this.FILEPATH.length() > 200) {
            super.setMessage("该请求参数FILEPATH:[" + this.FILEPATH + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.DESCRIPTION) && this.DESCRIPTION.length() > 300) {
            super.setMessage("该请求参数DESCRIPTION:[" + this.DESCRIPTION + "]超过规定最大长度（300位）！");
            return false;
        }
		return true;
	}

}
