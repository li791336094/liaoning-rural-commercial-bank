package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001801-机构信息查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001801ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 账号 */
    private String Brno = null;

	/**
	 * @return 账号
	 */
	public String getBrno() {
		return this.Brno;
	}

	/**
	 * @param 账号
	 */
	public void setBrno(String Brno) {
		this.Brno = Brno;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001801ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001801ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001801ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001801ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC023001801ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC023001801ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC023001801ReqEntityMapAppHead);
        }
        // 账号
        mshopDockEsbBSSC023001801ReqEntityMapBody.put("Brno", this.Brno);
        mshopDockEsbBSSC023001801ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001801ReqEntityMap.put("Body", mshopDockEsbBSSC023001801ReqEntityMapBody);
		return mshopDockEsbBSSC023001801ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001801ReqEntityMap(Map<String, Object> mshopDockEsbBSSC023001801ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001801ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001801ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001801ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001801ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC023001801ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC023001801ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001801ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001801ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC023001801ReqEntityMapBody == null
        		|| mshopDockEsbBSSC023001801ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001801ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001801ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001801ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001801ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC023001801ReqEntityMapAppHead);
        }
        // 账号
        this.Brno = (String) mshopDockEsbBSSC023001801ReqEntityMapBody.get("Brno");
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
