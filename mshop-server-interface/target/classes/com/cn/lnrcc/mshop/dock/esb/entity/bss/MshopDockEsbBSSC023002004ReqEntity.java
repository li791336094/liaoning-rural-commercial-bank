package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023002004-渠道客户经理代叫号查询V1.1.xlsx
 */
public class MshopDockEsbBSSC023002004ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String Brno = null;

    /** 客户经理号 */
    private String TlrNo = null;

	/**
	 * @return 机构号
	 */
	public String getBrno() {
		return this.Brno;
	}

	/**
	 * @param 机构号
	 */
	public void setBrno(String Brno) {
		this.Brno = Brno;
	}

	/**
	 * @return 客户经理号
	 */
	public String getTlrNo() {
		return this.TlrNo;
	}

	/**
	 * @param 客户经理号
	 */
	public void setTlrNo(String TlrNo) {
		this.TlrNo = TlrNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023002004ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023002004ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002004ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023002004ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC023002004ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC023002004ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC023002004ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC023002004ReqEntityMapBody.put("Brno", this.Brno);
        // 客户经理号
        if (super.isNotEmpty(this.TlrNo)) {
            mshopDockEsbBSSC023002004ReqEntityMapBody.put("TlrNo", this.TlrNo);
        }
        mshopDockEsbBSSC023002004ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023002004ReqEntityMap.put("Body", mshopDockEsbBSSC023002004ReqEntityMapBody);
		return mshopDockEsbBSSC023002004ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023002004ReqEntityMap(Map<String, Object> mshopDockEsbBSSC023002004ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023002004ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023002004ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023002004ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023002004ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC023002004ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC023002004ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023002004ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023002004ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC023002004ReqEntityMapBody == null
        		|| mshopDockEsbBSSC023002004ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023002004ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023002004ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023002004ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023002004ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC023002004ReqEntityMapAppHead);
        }
        // 机构号
        this.Brno = (String) mshopDockEsbBSSC023002004ReqEntityMapBody.get("Brno");
        // 客户经理号
        if (super.isNotEmpty(mshopDockEsbBSSC023002004ReqEntityMapBody.get("TlrNo"))) {
            this.TlrNo = (String) mshopDockEsbBSSC023002004ReqEntityMapBody.get("TlrNo");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Brno)) {
            super.setMessage("该请求参数Brno为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Brno) && this.Brno.length() > 10) {
            super.setMessage("该请求参数Brno:[" + this.Brno + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.TlrNo) && this.TlrNo.length() > 20) {
            super.setMessage("该请求参数TlrNo:[" + this.TlrNo + "]超过规定最大长度（20位）！");
            return false;
        }
		return true;
	}

}
