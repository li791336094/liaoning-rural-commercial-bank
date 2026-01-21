package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统系统报文头--通用--应答--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbECIFCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构编号 */
    private String Brc = null;

    /** 柜员编号 */
    private String Teller = null;

    /** 终端编号 */
    private String TermId = null;

    /** 当前页码数 */
    private String CurPag = null;

    /** 每页记录数 */
    private String PagNo = null;

    /** 记录总条数 */
    private String AllCnt = null;

	/**
	 * @return 机构编号
	 */
	public String getBrc() {
		return this.Brc;
	}

	/**
	 * @param 机构编号
	 */
	public void setBrc(String Brc) {
		this.Brc = Brc;
	}

	/**
	 * @return 柜员编号
	 */
	public String getTeller() {
		return this.Teller;
	}

	/**
	 * @param 柜员编号
	 */
	public void setTeller(String Teller) {
		this.Teller = Teller;
	}

	/**
	 * @return 终端编号
	 */
	public String getTermId() {
		return this.TermId;
	}

	/**
	 * @param 终端编号
	 */
	public void setTermId(String TermId) {
		this.TermId = TermId;
	}

	/**
	 * @return 当前页码数
	 */
	public String getCurPag() {
		return this.CurPag;
	}

	/**
	 * @param 当前页码数
	 */
	public void setCurPag(String CurPag) {
		this.CurPag = CurPag;
	}

	/**
	 * @return 每页记录数
	 */
	public String getPagNo() {
		return this.PagNo;
	}

	/**
	 * @param 每页记录数
	 */
	public void setPagNo(String PagNo) {
		this.PagNo = PagNo;
	}

	/**
	 * @return 记录总条数
	 */
	public String getAllCnt() {
		return this.AllCnt;
	}

	/**
	 * @param 记录总条数
	 */
	public void setAllCnt(String AllCnt) {
		this.AllCnt = AllCnt;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbECIFCommonRespEntityMap = new HashMap<String, Object>();
        // 机构编号
        mshopDockEsbECIFCommonRespEntityMap.put("Brc", this.Brc);
        // 柜员编号
        mshopDockEsbECIFCommonRespEntityMap.put("Teller", this.Teller);
        // 终端编号
        if (super.isNotEmpty(this.TermId)) {
            mshopDockEsbECIFCommonRespEntityMap.put("TermId", this.TermId);
        }
        // 当前页码数
        if (super.isNotEmpty(this.CurPag)) {
            mshopDockEsbECIFCommonRespEntityMap.put("CurPag", this.CurPag);
        }
        // 每页记录数
        if (super.isNotEmpty(this.PagNo)) {
            mshopDockEsbECIFCommonRespEntityMap.put("PagNo", this.PagNo);
        }
        // 记录总条数
        if (super.isNotEmpty(this.AllCnt)) {
            mshopDockEsbECIFCommonRespEntityMap.put("AllCnt", this.AllCnt);
        }
		return mshopDockEsbECIFCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFCommonRespEntityMap(Map<String, Object> mshopDockEsbECIFCommonRespEntityMap) {

        // 机构编号
        this.Brc = (String) mshopDockEsbECIFCommonRespEntityMap.get("Brc");
        // 柜员编号
        this.Teller = (String) mshopDockEsbECIFCommonRespEntityMap.get("Teller");
        // 终端编号
        if (super.isNotEmpty(mshopDockEsbECIFCommonRespEntityMap.get("TermId"))) {
            this.TermId = (String) mshopDockEsbECIFCommonRespEntityMap.get("TermId");
        }

        // 当前页码数
        if (super.isNotEmpty(mshopDockEsbECIFCommonRespEntityMap.get("CurPag"))) {
            this.CurPag = (String) mshopDockEsbECIFCommonRespEntityMap.get("CurPag");
        }

        // 每页记录数
        if (super.isNotEmpty(mshopDockEsbECIFCommonRespEntityMap.get("PagNo"))) {
            this.PagNo = (String) mshopDockEsbECIFCommonRespEntityMap.get("PagNo");
        }

        // 记录总条数
        if (super.isNotEmpty(mshopDockEsbECIFCommonRespEntityMap.get("AllCnt"))) {
            this.AllCnt = (String) mshopDockEsbECIFCommonRespEntityMap.get("AllCnt");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFCommonRespEntity(MshopDockEsbECIFCommonRespEntity mshopDockEsbECIFCommonRespEntity) {

        // 机构编号
        this.Brc = mshopDockEsbECIFCommonRespEntity.getBrc();

        // 柜员编号
        this.Teller = mshopDockEsbECIFCommonRespEntity.getTeller();

        // 终端编号
        this.TermId = mshopDockEsbECIFCommonRespEntity.getTermId();

        // 当前页码数
        this.CurPag = mshopDockEsbECIFCommonRespEntity.getCurPag();

        // 每页记录数
        this.PagNo = mshopDockEsbECIFCommonRespEntity.getPagNo();

        // 记录总条数
        this.AllCnt = mshopDockEsbECIFCommonRespEntity.getAllCnt();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Brc)) {
            super.setMessage("该请求参数Brc为空！");
            return false;
        }
        if (super.isEmpty(this.Teller)) {
            super.setMessage("该请求参数Teller为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Brc) && this.Brc.length() > 32) {
            super.setMessage("该请求参数Brc:[" + this.Brc + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Teller) && this.Teller.length() > 32) {
            super.setMessage("该请求参数Teller:[" + this.Teller + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.TermId) && this.TermId.length() > 32) {
            super.setMessage("该请求参数TermId:[" + this.TermId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.CurPag) && this.CurPag.length() > 10) {
            super.setMessage("该请求参数CurPag:[" + this.CurPag + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.PagNo) && this.PagNo.length() > 10) {
            super.setMessage("该请求参数PagNo:[" + this.PagNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.AllCnt) && this.AllCnt.length() > 10) {
            super.setMessage("该请求参数AllCnt:[" + this.AllCnt + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
