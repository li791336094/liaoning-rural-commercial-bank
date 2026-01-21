package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001803-机构预约限额查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001803ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String Brno = null;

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001803ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001803ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001803ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001803ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC023001803ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC023001803ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC023001803ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC023001803ReqEntityMapBody.put("Brno", this.Brno);
        mshopDockEsbBSSC023001803ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001803ReqEntityMap.put("Body", mshopDockEsbBSSC023001803ReqEntityMapBody);
		return mshopDockEsbBSSC023001803ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001803ReqEntityMap(Map<String, Object> mshopDockEsbBSSC023001803ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001803ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001803ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001803ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001803ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC023001803ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC023001803ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001803ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001803ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC023001803ReqEntityMapBody == null
        		|| mshopDockEsbBSSC023001803ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001803ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001803ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001803ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001803ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC023001803ReqEntityMapAppHead);
        }
        // 机构号
        this.Brno = (String) mshopDockEsbBSSC023001803ReqEntityMapBody.get("Brno");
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
		return true;
	}

}
