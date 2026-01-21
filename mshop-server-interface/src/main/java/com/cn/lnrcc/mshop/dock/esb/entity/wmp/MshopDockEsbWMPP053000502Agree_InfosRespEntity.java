package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--协议信息循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000502-贵金属产品列表查询V2.1.xlsx
 */
public class MshopDockEsbWMPP053000502Agree_InfosRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 协议类型 */
    private String Agree_Type = null;

    /** 相对路径 */
    private String Relative_Path = null;

    /** 协议名称 */
    private String Agree_Name = null;

    /** 备注 */
    private String Remark = null;

	/**
	 * @return 协议类型
	 */
	public String getAgree_Type() {
		return this.Agree_Type;
	}

	/**
	 * @param 协议类型
	 */
	public void setAgree_Type(String Agree_Type) {
		this.Agree_Type = Agree_Type;
	}

	/**
	 * @return 相对路径
	 */
	public String getRelative_Path() {
		return this.Relative_Path;
	}

	/**
	 * @param 相对路径
	 */
	public void setRelative_Path(String Relative_Path) {
		this.Relative_Path = Relative_Path;
	}

	/**
	 * @return 协议名称
	 */
	public String getAgree_Name() {
		return this.Agree_Name;
	}

	/**
	 * @param 协议名称
	 */
	public void setAgree_Name(String Agree_Name) {
		this.Agree_Name = Agree_Name;
	}

	/**
	 * @return 备注
	 */
	public String getRemark() {
		return this.Remark;
	}

	/**
	 * @param 备注
	 */
	public void setRemark(String Remark) {
		this.Remark = Remark;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP053000502Agree_InfosRespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP053000502Agree_InfosRespEntityMap = new HashMap<String, Object>();
        // 协议类型
        if (super.isNotEmpty(this.Agree_Type)) {
            mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.put("Agree_Type", this.Agree_Type);
        }
        // 相对路径
        if (super.isNotEmpty(this.Relative_Path)) {
            mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.put("Relative_Path", this.Relative_Path);
        }
        // 协议名称
        if (super.isNotEmpty(this.Agree_Name)) {
            mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.put("Agree_Name", this.Agree_Name);
        }
        // 备注
        if (super.isNotEmpty(this.Remark)) {
            mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.put("Remark", this.Remark);
        }
		return mshopDockEsbWMPP053000502Agree_InfosRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP053000502Agree_InfosRespEntityMap(Map<String, Object> mshopDockEsbWMPP053000502Agree_InfosRespEntityMap) {

        // 协议类型
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Agree_Type"))) {
            this.Agree_Type = (String) mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Agree_Type");
        }

        // 相对路径
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Relative_Path"))) {
            this.Relative_Path = (String) mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Relative_Path");
        }

        // 协议名称
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Agree_Name"))) {
            this.Agree_Name = (String) mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Agree_Name");
        }

        // 备注
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Remark"))) {
            this.Remark = (String) mshopDockEsbWMPP053000502Agree_InfosRespEntityMap.get("Remark");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP053000502Agree_InfosRespEntity(MshopDockEsbWMPP053000502Agree_InfosRespEntity mshopDockEsbWMPP053000502Agree_InfosRespEntity) {

        // 协议类型
        this.Agree_Type = mshopDockEsbWMPP053000502Agree_InfosRespEntity.getAgree_Type();

        // 相对路径
        this.Relative_Path = mshopDockEsbWMPP053000502Agree_InfosRespEntity.getRelative_Path();

        // 协议名称
        this.Agree_Name = mshopDockEsbWMPP053000502Agree_InfosRespEntity.getAgree_Name();

        // 备注
        this.Remark = mshopDockEsbWMPP053000502Agree_InfosRespEntity.getRemark();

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
        if (super.isNotEmpty(this.Agree_Type) && this.Agree_Type.length() > 1) {
            super.setMessage("该请求参数Agree_Type:[" + this.Agree_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Relative_Path) && this.Relative_Path.length() > 200) {
            super.setMessage("该请求参数Relative_Path:[" + this.Relative_Path + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.Agree_Name) && this.Agree_Name.length() > 60) {
            super.setMessage("该请求参数Agree_Name:[" + this.Agree_Name + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.Remark) && this.Remark.length() > 60) {
            super.setMessage("该请求参数Remark:[" + this.Remark + "]超过规定最大长度（60位）！");
            return false;
        }
		return true;
	}

}
