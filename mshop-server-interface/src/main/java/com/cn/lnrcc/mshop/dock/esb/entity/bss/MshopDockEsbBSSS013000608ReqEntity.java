package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-S013000608-机构经纬度信息查询V1.3.xlsx
 */
public class MshopDockEsbBSSS013000608ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 经度坐标 */
    private String GPSCOORLONG = null;

    /** 纬度坐标 */
    private String GPSCOORLATI = null;

    /** 机构名称 */
    private String BRANCHNAME = null;

	/**
	 * @return 经度坐标
	 */
	public String getGPSCOORLONG() {
		return this.GPSCOORLONG;
	}

	/**
	 * @param 经度坐标
	 */
	public void setGPSCOORLONG(String GPSCOORLONG) {
		this.GPSCOORLONG = GPSCOORLONG;
	}

	/**
	 * @return 纬度坐标
	 */
	public String getGPSCOORLATI() {
		return this.GPSCOORLATI;
	}

	/**
	 * @param 纬度坐标
	 */
	public void setGPSCOORLATI(String GPSCOORLATI) {
		this.GPSCOORLATI = GPSCOORLATI;
	}

	/**
	 * @return 机构名称
	 */
	public String getBRANCHNAME() {
		return this.BRANCHNAME;
	}

	/**
	 * @param 机构名称
	 */
	public void setBRANCHNAME(String BRANCHNAME) {
		this.BRANCHNAME = BRANCHNAME;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSS013000608ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSS013000608ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSS013000608ReqEntityMapBody = new HashMap<String, Object>();
//		Map<String, Object> mshopDockEsbBSSS013000608ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
//        if (mshopDockEsbBSSS013000608ReqEntityMapAppHead != null) {
//            mshopDockEsbBSSS013000608ReqEntityMapBody.put("AppHead", mshopDockEsbBSSS013000608ReqEntityMapAppHead);
//        }
        // 经度坐标
        mshopDockEsbBSSS013000608ReqEntityMapBody.put("GPSCOORLONG", this.GPSCOORLONG);
        // 纬度坐标
        mshopDockEsbBSSS013000608ReqEntityMapBody.put("GPSCOORLATI", this.GPSCOORLATI);
        // 机构名称
        if (super.isNotEmpty(this.BRANCHNAME)) {
            mshopDockEsbBSSS013000608ReqEntityMapBody.put("BRANCHNAME", this.BRANCHNAME);
        }
        mshopDockEsbBSSS013000608ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSS013000608ReqEntityMap.put("Body", mshopDockEsbBSSS013000608ReqEntityMapBody);
		return mshopDockEsbBSSS013000608ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSS013000608ReqEntityMap(Map<String, Object> mshopDockEsbBSSS013000608ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSS013000608ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSS013000608ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSS013000608ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSS013000608ReqEntityMap.get("Body");
        if (mshopDockEsbBSSS013000608ReqEntityMapHead != null
        		&& !mshopDockEsbBSSS013000608ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSS013000608ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSS013000608ReqEntityMapHead);
        }
        if (mshopDockEsbBSSS013000608ReqEntityMapBody == null
        		|| mshopDockEsbBSSS013000608ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSS013000608ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSS013000608ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSS013000608ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSS013000608ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSS013000608ReqEntityMapAppHead);
        }
        // 经度坐标
        this.GPSCOORLONG = (String) mshopDockEsbBSSS013000608ReqEntityMapBody.get("GPSCOORLONG");
        // 纬度坐标
        this.GPSCOORLATI = (String) mshopDockEsbBSSS013000608ReqEntityMapBody.get("GPSCOORLATI");
        // 机构名称
        if (super.isNotEmpty(mshopDockEsbBSSS013000608ReqEntityMapBody.get("BRANCHNAME"))) {
            this.BRANCHNAME = (String) mshopDockEsbBSSS013000608ReqEntityMapBody.get("BRANCHNAME");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.GPSCOORLONG)) {
            super.setMessage("该请求参数GPSCOORLONG为空！");
            return false;
        }
        if (super.isEmpty(this.GPSCOORLATI)) {
            super.setMessage("该请求参数GPSCOORLATI为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.GPSCOORLONG) && this.GPSCOORLONG.length() > 20) {
            super.setMessage("该请求参数GPSCOORLONG:[" + this.GPSCOORLONG + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.GPSCOORLATI) && this.GPSCOORLATI.length() > 20) {
            super.setMessage("该请求参数GPSCOORLATI:[" + this.GPSCOORLATI + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.BRANCHNAME) && this.BRANCHNAME.length() > 200) {
            super.setMessage("该请求参数BRANCHNAME:[" + this.BRANCHNAME + "]超过规定最大长度（200位）！");
            return false;
        }
		return true;
	}

}
