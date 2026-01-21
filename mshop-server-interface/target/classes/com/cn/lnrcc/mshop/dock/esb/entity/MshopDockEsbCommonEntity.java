package com.cn.lnrcc.mshop.dock.esb.entity;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.framework.entity.BaseEntity;

public class MshopDockEsbCommonEntity extends BaseEntity implements Serializable {

	private static final long serialVersionUID = 1L;

    /** 服务码	String	8	Y	服务消费的服务码 */
	private String SvcNo = null;
	
    /** 场景码	String	2	Y	服务消费的场景码 */
	private String ScnNo = null;
	
    /** 服务版本号	String	2	Y	服务版本号，默认10，10对应V1.0 */
	private String SvcVerNo = null;
	
    /** 场景版本号	String	2	Y	场景版本号，10对应V1.0 */
	private String ScnVerNo = null;
	
    /** 请求日期	String	8	Y	请求方发起交易时系统日期：YYYYMMDD */
	private String ReqDt = null;
	
    /** 请求时间	String	6	Y	请求方发起交易时系统时间：HHMMSS */
	private String ReqTm = null;
	
    /** 请求系统标识	String	5	Y	请求方的系统标识 */
	private String ReqSysId = null;
	
    /** 请求渠道编号	String	6	Y	请求方所属渠道的渠道编号。详见数标“CD00642” */
	private String ReqCalCd = null;
	
    /** 全局流水号	String	25	Y	第一发起方按编码规则生成全局流水号，其它流程系统保持不变。全局流水号规则详见1.6.1 全局流水号。 */
	private String GloSeqNo = null;

    /** 全局截止时间	String	14	N	各系统收到报文的时间大于全局截止时间，则拒绝交易。规则为YYYYMMDD HHMMSS。 */
	private String GloEndTm = null;
	
    /** 请求流水号	String	30	Y	请求方系统产生的业务流水号。请求流水号规则详见1.6.2请求流水号 */
	private String ReqSeqNo = null;
	
    /** 请求文件名	String	200	N	上传的请求文件相对路径，请求方系统填写 */
	private String ReqFl = null;
	
    /** 应答文件名	String	200	N	返回的应答文件相对路径，服务方系统填写 */
	private String RspFl = null;
	
    /** 应答流水号	String	30	N	服务方系统产生的业务流水号，应答报文必填。应答流水号规则详见1.6.3 */
	private String RspSeqNo = null;
	
    /** 应答日期	String	8	N	服务方系统返回交易时系统日期：YYYYMMDD。应答报文必填 */
	private String RspDt = null;
	
    /** 应答时间	String	6	N	服务方系统返回交易时系统时间：HHMMSS。应答报文必填 */
	private String RspTm = null;
	
    /** 响应状态	String	1	N	服务方响应状态：S-成功；F-失败。应答报文必填 */
	private String RspSt = null;
	
    /** 响应码	String	16	N	服务方系统返回代码。应答报文必填 */
	private String RspCd = null;
	
    /** 响应信息	String	128	N	服务方系统返回信息。应答报文必填 */
	private String RspMsg = null;

	public String getSvcNo() {
		return SvcNo;
	}

	public void setSvcNo(String svcNo) {
		SvcNo = svcNo;
	}

	public String getScnNo() {
		return ScnNo;
	}

	public void setScnNo(String scnNo) {
		ScnNo = scnNo;
	}

	public String getSvcVerNo() {
		return SvcVerNo;
	}

	public void setSvcVerNo(String svcVerNo) {
		SvcVerNo = svcVerNo;
	}

	public String getScnVerNo() {
		return ScnVerNo;
	}

	public void setScnVerNo(String scnVerNo) {
		ScnVerNo = scnVerNo;
	}

	public String getReqDt() {
		return ReqDt;
	}

	public void setReqDt(String reqDt) {
		ReqDt = reqDt;
	}

	public String getReqTm() {
		return ReqTm;
	}

	public void setReqTm(String reqTm) {
		ReqTm = reqTm;
	}

	public String getReqSysId() {
		return ReqSysId;
	}

	public void setReqSysId(String reqSysId) {
		ReqSysId = reqSysId;
	}

	public String getReqCalCd() {
		return ReqCalCd;
	}

	public void setReqCalCd(String reqCalCd) {
		ReqCalCd = reqCalCd;
	}

	public String getGloSeqNo() {
		return GloSeqNo;
	}

	public void setGloSeqNo(String gloSeqNo) {
		GloSeqNo = gloSeqNo;
	}

	public String getGloEndTm() {
		return GloEndTm;
	}

	public void setGloEndTm(String gloEndTm) {
		GloEndTm = gloEndTm;
	}

	public String getReqSeqNo() {
		return ReqSeqNo;
	}

	public void setReqSeqNo(String reqSeqNo) {
		ReqSeqNo = reqSeqNo;
	}

	public String getReqFl() {
		return ReqFl;
	}

	public void setReqFl(String reqFl) {
		ReqFl = reqFl;
	}

	public String getRspFl() {
		return RspFl;
	}

	public void setRspFl(String rspFl) {
		RspFl = rspFl;
	}

	public String getRspSeqNo() {
		return RspSeqNo;
	}

	public void setRspSeqNo(String rspSeqNo) {
		RspSeqNo = rspSeqNo;
	}

	public String getRspDt() {
		return RspDt;
	}

	public void setRspDt(String rspDt) {
		RspDt = rspDt;
	}

	public String getRspTm() {
		return RspTm;
	}

	public void setRspTm(String rspTm) {
		RspTm = rspTm;
	}

	public String getRspSt() {
		return RspSt;
	}

	public void setRspSt(String rspSt) {
		RspSt = rspSt;
	}

	public String getRspCd() {
		return RspCd;
	}

	public void setRspCd(String rspCd) {
		RspCd = rspCd;
	}

	public String getRspMsg() {
		return RspMsg;
	}

	public void setRspMsg(String rspMsg) {
		RspMsg = rspMsg;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCommonEntityMap() {

		Map<String, Object> mshopDockEsbCommonEntityMap = new HashMap<String, Object>();
        // 服务码	String	8	Y	服务消费的服务码
        mshopDockEsbCommonEntityMap.put("SvcNo", this.SvcNo);
        // 场景码	String	2	Y	服务消费的场景码
        mshopDockEsbCommonEntityMap.put("ScnNo", this.ScnNo);
        // 服务版本号	String	2	Y	服务版本号，默认10，10对应V1.0
        mshopDockEsbCommonEntityMap.put("SvcVerNo", this.SvcVerNo);
        // 场景版本号	String	2	Y	场景版本号，10对应V1.0
        mshopDockEsbCommonEntityMap.put("ScnVerNo", this.ScnVerNo);
        // 请求日期	String	8	Y	请求方发起交易时系统日期：YYYYMMDD
        mshopDockEsbCommonEntityMap.put("ReqDt", this.ReqDt);
        // 请求时间	String	6	Y	请求方发起交易时系统时间：HHMMSS
        mshopDockEsbCommonEntityMap.put("ReqTm", this.ReqTm);
        // 请求系统标识	String	5	Y	请求方的系统标识
        mshopDockEsbCommonEntityMap.put("ReqSysId", this.ReqSysId);
        // 请求渠道编号 String	6	Y	请求方所属渠道的渠道编号。详见数标“CD00642”
        mshopDockEsbCommonEntityMap.put("ReqCalCd", this.ReqCalCd);
        // 全局流水号	String	25	Y	第一发起方按编码规则生成全局流水号，其它流程系统保持不变。全局流水号规则详见1.6.1 全局流水号
        mshopDockEsbCommonEntityMap.put("GloSeqNo", this.GloSeqNo);
        // 全局截止时间	String	14	N	各系统收到报文的时间大于全局截止时间，则拒绝交易。规则为YYYYMMDD HHMMSS
        if (this.isNotEmpty(this.GloEndTm)) {
            mshopDockEsbCommonEntityMap.put("GloEndTm", this.GloEndTm);
        }
        // 求流水号	String	30	Y	请求方系统产生的业务流水号。请求流水号规则详见1.6.2请求流水号
        mshopDockEsbCommonEntityMap.put("ReqSeqNo", this.ReqSeqNo);

        // 请求文件名	String	200	N	上传的请求文件相对路径，请求方系统填写
        if (this.isNotEmpty(this.ReqFl)) {
            mshopDockEsbCommonEntityMap.put("ReqFl", this.ReqFl);
        }
        // 应答文件名	String	200	N	返回的应答文件相对路径，服务方系统填写
        if (this.isNotEmpty(this.RspFl)) {
            mshopDockEsbCommonEntityMap.put("RspFl", this.RspFl);
        }
        // 应答流水号	String	30	N	服务方系统产生的业务流水号，应答报文必填。应答流水号规则详见1.6.3
        if (this.isNotEmpty(this.RspSeqNo)) {
            mshopDockEsbCommonEntityMap.put("RspSeqNo", this.RspSeqNo);
        }
        // 应答日期	String	8	N	服务方系统返回交易时系统日期：YYYYMMDD。应答报文必填
        if (this.isNotEmpty(this.RspDt)) {
            mshopDockEsbCommonEntityMap.put("RspDt", this.RspDt);
        }
        // 应答时间	String	6	N	服务方系统返回交易时系统时间：HHMMSS。应答报文必填
        if (this.isNotEmpty(this.RspTm)) {
            mshopDockEsbCommonEntityMap.put("RspTm", this.RspTm);
        }
        // 响应状态	String	1	N	服务方响应状态：S-成功；F-失败。应答报文必填
        if (this.isNotEmpty(this.RspSt)) {
            mshopDockEsbCommonEntityMap.put("RspSt", this.RspSt);
        }
        // 响应码	String	16	N	服务方系统返回代码。应答报文必填
        if (this.isNotEmpty(this.RspCd)) {
            mshopDockEsbCommonEntityMap.put("RspCd", this.RspCd);
        }
        // 响应信息	String	128	N	服务方系统返回信息。应答报文必填
        if (this.isNotEmpty(this.RspMsg)) {
            mshopDockEsbCommonEntityMap.put("RspMsg", this.RspMsg);
        }
    	
		return mshopDockEsbCommonEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCommonEntityMap(Map<String, Object> mpParam) {

        // 服务码	String	8	Y	服务消费的服务码
        this.SvcNo = (String) mpParam.get("SvcNo");
        // 场景码	String	2	Y	服务消费的场景码
        this.ScnNo = (String) mpParam.get("ScnNo");
        // 服务版本号	String	2	Y	服务版本号，默认10，10对应V1.0
        this.SvcVerNo = (String) mpParam.get("SvcVerNo");
        // 场景版本号	String	2	Y	场景版本号，10对应V1.0
        this.ScnVerNo = (String) mpParam.get("ScnVerNo");
        // 请求日期	String	8	Y	请求方发起交易时系统日期：YYYYMMDD
        this.ReqDt = (String) mpParam.get("ReqDt");
        // 请求时间	String	6	Y	请求方发起交易时系统时间：HHMMSS
        this.ReqTm = (String) mpParam.get("ReqTm");
        // 请求系统标识	String	5	Y	请求方的系统标识
        this.ReqSysId = (String) mpParam.get("ReqSysId");
        // 请求渠道编号 String	6	Y	请求方所属渠道的渠道编号。详见数标“CD00642”
        this.ReqCalCd = (String) mpParam.get("ReqCalCd");
        // 全局流水号	String	25	Y	第一发起方按编码规则生成全局流水号，其它流程系统保持不变。全局流水号规则详见1.6.1 全局流水号
        this.GloSeqNo = (String) mpParam.get("GloSeqNo");
        // 全局截止时间	String	14	N	各系统收到报文的时间大于全局截止时间，则拒绝交易。规则为YYYYMMDD HHMMSS
        if (this.isNotEmpty(mpParam.get("GloEndTm"))) {
            this.GloEndTm = (String) mpParam.get("GloEndTm");
        }
        // 求流水号	String	30	Y	请求方系统产生的业务流水号。请求流水号规则详见1.6.2请求流水号
        this.ReqSeqNo = (String) mpParam.get("ReqSeqNo");

        // 请求文件名	String	200	N	上传的请求文件相对路径，请求方系统填写
        if (this.isNotEmpty(mpParam.get("ReqFl"))) {
            this.ReqFl = (String) mpParam.get("ReqFl");
        }
        // 应答文件名	String	200	N	返回的应答文件相对路径，服务方系统填写
        if (this.isNotEmpty(mpParam.get("RspFl"))) {
            this.RspFl = (String) mpParam.get("RspFl");
        }
        // 应答流水号	String	30	N	服务方系统产生的业务流水号，应答报文必填。应答流水号规则详见1.6.3
        if (this.isNotEmpty(mpParam.get("RspSeqNo"))) {
            this.RspSeqNo = (String) mpParam.get("RspSeqNo");
        }
        // 应答日期	String	8	N	服务方系统返回交易时系统日期：YYYYMMDD。应答报文必填
        if (this.isNotEmpty(mpParam.get("RspDt"))) {
            this.RspDt = (String) mpParam.get("RspDt");
        }
        // 应答时间	String	6	N	服务方系统返回交易时系统时间：HHMMSS。应答报文必填
        if (this.isNotEmpty(mpParam.get("RspTm"))) {
            this.RspTm = (String) mpParam.get("RspTm");
        }
        // 响应状态	String	1	N	服务方响应状态：S-成功；F-失败。应答报文必填
        if (this.isNotEmpty(mpParam.get("RspSt"))) {
            this.RspSt = (String) mpParam.get("RspSt");
        }
        // 响应码	String	16	N	服务方系统返回代码。应答报文必填
        if (this.isNotEmpty(mpParam.get("RspCd"))) {
            this.RspCd = (String) mpParam.get("RspCd");
        }
        // 响应信息	String	128	N	服务方系统返回信息。应答报文必填
        if (this.isNotEmpty(mpParam.get("RspMsg"))) {
            this.RspMsg = (String) mpParam.get("RspMsg");
        }

	}
	
	public void setMshopDockEsbCommonEntityReturn(String RspSt, String RspCd, String RspMsg) {
		this.RspSt = RspSt;
		this.RspCd = RspCd;
		this.RspMsg = RspMsg;
	}
}
