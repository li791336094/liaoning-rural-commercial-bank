package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--机构信息组--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-S013000608-机构经纬度信息查询V1.3.xlsx
 */
public class MshopDockEsbBSSS013000608ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String BRANCHNUM = null;

    /** 机构名称 */
    private String BRANCHNAME = null;

    /** 机构经度 */
    private String GPSCOOR_LONG = null;

    /** 机构纬度 */
    private String GPSCOOR_LATI = null;

    /** 距离 */
    private String DISTANCE = null;

    /** 机构地址 */
    private String BRANCHADDR = null;

	/**
	 * @return 机构号
	 */
	public String getBRANCHNUM() {
		return this.BRANCHNUM;
	}

	/**
	 * @param 机构号
	 */
	public void setBRANCHNUM(String BRANCHNUM) {
		this.BRANCHNUM = BRANCHNUM;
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
	 * @return 机构经度
	 */
	public String getGPSCOOR_LONG() {
		return this.GPSCOOR_LONG;
	}

	/**
	 * @param 机构经度
	 */
	public void setGPSCOOR_LONG(String GPSCOOR_LONG) {
		this.GPSCOOR_LONG = GPSCOOR_LONG;
	}

	/**
	 * @return 机构纬度
	 */
	public String getGPSCOOR_LATI() {
		return this.GPSCOOR_LATI;
	}

	/**
	 * @param 机构纬度
	 */
	public void setGPSCOOR_LATI(String GPSCOOR_LATI) {
		this.GPSCOOR_LATI = GPSCOOR_LATI;
	}

	/**
	 * @return 距离
	 */
	public String getDISTANCE() {
		return this.DISTANCE;
	}

	/**
	 * @param 距离
	 */
	public void setDISTANCE(String DISTANCE) {
		this.DISTANCE = DISTANCE;
	}

	/**
	 * @return 机构地址
	 */
	public String getBRANCHADDR() {
		return this.BRANCHADDR;
	}

	/**
	 * @param 机构地址
	 */
	public void setBRANCHADDR(String BRANCHADDR) {
		this.BRANCHADDR = BRANCHADDR;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSS013000608ListRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSS013000608ListRespEntityMap = new HashMap<String, Object>();
        // 机构号
        if (super.isNotEmpty(this.BRANCHNUM)) {
            mshopDockEsbBSSS013000608ListRespEntityMap.put("BRANCHNUM", this.BRANCHNUM);
        }
        // 机构名称
        if (super.isNotEmpty(this.BRANCHNAME)) {
            mshopDockEsbBSSS013000608ListRespEntityMap.put("BRANCHNAME", this.BRANCHNAME);
        }
        // 机构经度
        if (super.isNotEmpty(this.GPSCOOR_LONG)) {
            mshopDockEsbBSSS013000608ListRespEntityMap.put("GPSCOOR_LONG", this.GPSCOOR_LONG);
        }
        // 机构纬度
        if (super.isNotEmpty(this.GPSCOOR_LATI)) {
            mshopDockEsbBSSS013000608ListRespEntityMap.put("GPSCOOR_LATI", this.GPSCOOR_LATI);
        }
        // 距离
        if (super.isNotEmpty(this.DISTANCE)) {
            mshopDockEsbBSSS013000608ListRespEntityMap.put("DISTANCE", this.DISTANCE);
        }
        // 机构地址
        if (super.isNotEmpty(this.BRANCHADDR)) {
            mshopDockEsbBSSS013000608ListRespEntityMap.put("BRANCHADDR", this.BRANCHADDR);
        }
		return mshopDockEsbBSSS013000608ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSS013000608ListRespEntityMap(Map<String, Object> mshopDockEsbBSSS013000608ListRespEntityMap) {

        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSS013000608ListRespEntityMap.get("BRANCHNUM"))) {
            this.BRANCHNUM = (String) mshopDockEsbBSSS013000608ListRespEntityMap.get("BRANCHNUM");
        }

        // 机构名称
        if (super.isNotEmpty(mshopDockEsbBSSS013000608ListRespEntityMap.get("BRANCHNAME"))) {
            this.BRANCHNAME = (String) mshopDockEsbBSSS013000608ListRespEntityMap.get("BRANCHNAME");
        }

        // 机构经度
        if (super.isNotEmpty(mshopDockEsbBSSS013000608ListRespEntityMap.get("GPSCOOR_LONG"))) {
            this.GPSCOOR_LONG = (String) mshopDockEsbBSSS013000608ListRespEntityMap.get("GPSCOOR_LONG");
        }

        // 机构纬度
        if (super.isNotEmpty(mshopDockEsbBSSS013000608ListRespEntityMap.get("GPSCOOR_LATI"))) {
            this.GPSCOOR_LATI = (String) mshopDockEsbBSSS013000608ListRespEntityMap.get("GPSCOOR_LATI");
        }

        // 距离
        if (super.isNotEmpty(mshopDockEsbBSSS013000608ListRespEntityMap.get("DISTANCE"))) {
            this.DISTANCE = (String) mshopDockEsbBSSS013000608ListRespEntityMap.get("DISTANCE");
        }

        // 机构地址
        if (super.isNotEmpty(mshopDockEsbBSSS013000608ListRespEntityMap.get("BRANCHADDR"))) {
            this.BRANCHADDR = (String) mshopDockEsbBSSS013000608ListRespEntityMap.get("BRANCHADDR");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSS013000608ListRespEntity(MshopDockEsbBSSS013000608ListRespEntity mshopDockEsbBSSS013000608ListRespEntity) {

        // 机构号
        this.BRANCHNUM = mshopDockEsbBSSS013000608ListRespEntity.getBRANCHNUM();

        // 机构名称
        this.BRANCHNAME = mshopDockEsbBSSS013000608ListRespEntity.getBRANCHNAME();

        // 机构经度
        this.GPSCOOR_LONG = mshopDockEsbBSSS013000608ListRespEntity.getGPSCOOR_LONG();

        // 机构纬度
        this.GPSCOOR_LATI = mshopDockEsbBSSS013000608ListRespEntity.getGPSCOOR_LATI();

        // 距离
        this.DISTANCE = mshopDockEsbBSSS013000608ListRespEntity.getDISTANCE();

        // 机构地址
        this.BRANCHADDR = mshopDockEsbBSSS013000608ListRespEntity.getBRANCHADDR();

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
        if (super.isNotEmpty(this.BRANCHNUM) && this.BRANCHNUM.length() > 10) {
            super.setMessage("该请求参数BRANCHNUM:[" + this.BRANCHNUM + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.BRANCHNAME) && this.BRANCHNAME.length() > 256) {
            super.setMessage("该请求参数BRANCHNAME:[" + this.BRANCHNAME + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.GPSCOOR_LONG) && this.GPSCOOR_LONG.length() > 30) {
            super.setMessage("该请求参数GPSCOOR_LONG:[" + this.GPSCOOR_LONG + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.GPSCOOR_LATI) && this.GPSCOOR_LATI.length() > 30) {
            super.setMessage("该请求参数GPSCOOR_LATI:[" + this.GPSCOOR_LATI + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.DISTANCE) && this.DISTANCE.length() > 30) {
            super.setMessage("该请求参数DISTANCE:[" + this.DISTANCE + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.BRANCHADDR) && this.BRANCHADDR.length() > 256) {
            super.setMessage("该请求参数BRANCHADDR:[" + this.BRANCHADDR + "]超过规定最大长度（256位）！");
            return false;
        }
		return true;
	}

}
