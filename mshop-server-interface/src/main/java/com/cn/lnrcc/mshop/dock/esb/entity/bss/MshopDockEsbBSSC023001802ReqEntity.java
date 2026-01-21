package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001802-机构可预约时段查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001802ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbBSSC023001802ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001802ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001802ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001802ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC023001802ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC023001802ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC023001802ReqEntityMapAppHead);
        }
        // 账号
        mshopDockEsbBSSC023001802ReqEntityMapBody.put("Brno", this.Brno);
        mshopDockEsbBSSC023001802ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001802ReqEntityMap.put("Body", mshopDockEsbBSSC023001802ReqEntityMapBody);
		return mshopDockEsbBSSC023001802ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001802ReqEntityMap(Map<String, Object> mshopDockEsbBSSC023001802ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001802ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001802ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001802ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001802ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC023001802ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC023001802ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001802ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001802ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC023001802ReqEntityMapBody == null
        		|| mshopDockEsbBSSC023001802ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001802ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001802ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001802ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001802ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC023001802ReqEntityMapAppHead);
        }
        // 账号
        this.Brno = (String) mshopDockEsbBSSC023001802ReqEntityMapBody.get("Brno");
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
