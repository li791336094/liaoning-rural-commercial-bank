package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002203-对公客户辅助信息预约预填V1.8.xlsx
 */
public class MshopDockEsbBSSC022002203MainPersonListReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主要组成人员 */
    private String mainPersonId = null;

    /** 主要组成人员职位 */
    private String mainPersonPost = null;

    /** 主要组成人员姓名 */
    private String mainPersonName = null;

    /** 主要组成人员证件类型 */
    private String mainPersonIdType = null;

    /** 主要组成人员证件号码 */
    private String mainPersonIdno = null;

    /** 主要组成人员联系电话 */
    private String mainPersonPhone = null;

    /** 主要组成人员联系地址 */
    private String mainPersonAddr = null;

	/**
	 * @return 主要组成人员
	 */
	public String getMainPersonId() {
		return this.mainPersonId;
	}

	/**
	 * @param 主要组成人员
	 */
	public void setMainPersonId(String mainPersonId) {
		this.mainPersonId = mainPersonId;
	}

	/**
	 * @return 主要组成人员职位
	 */
	public String getMainPersonPost() {
		return this.mainPersonPost;
	}

	/**
	 * @param 主要组成人员职位
	 */
	public void setMainPersonPost(String mainPersonPost) {
		this.mainPersonPost = mainPersonPost;
	}

	/**
	 * @return 主要组成人员姓名
	 */
	public String getMainPersonName() {
		return this.mainPersonName;
	}

	/**
	 * @param 主要组成人员姓名
	 */
	public void setMainPersonName(String mainPersonName) {
		this.mainPersonName = mainPersonName;
	}

	/**
	 * @return 主要组成人员证件类型
	 */
	public String getMainPersonIdType() {
		return this.mainPersonIdType;
	}

	/**
	 * @param 主要组成人员证件类型
	 */
	public void setMainPersonIdType(String mainPersonIdType) {
		this.mainPersonIdType = mainPersonIdType;
	}

	/**
	 * @return 主要组成人员证件号码
	 */
	public String getMainPersonIdno() {
		return this.mainPersonIdno;
	}

	/**
	 * @param 主要组成人员证件号码
	 */
	public void setMainPersonIdno(String mainPersonIdno) {
		this.mainPersonIdno = mainPersonIdno;
	}

	/**
	 * @return 主要组成人员联系电话
	 */
	public String getMainPersonPhone() {
		return this.mainPersonPhone;
	}

	/**
	 * @param 主要组成人员联系电话
	 */
	public void setMainPersonPhone(String mainPersonPhone) {
		this.mainPersonPhone = mainPersonPhone;
	}

	/**
	 * @return 主要组成人员联系地址
	 */
	public String getMainPersonAddr() {
		return this.mainPersonAddr;
	}

	/**
	 * @param 主要组成人员联系地址
	 */
	public void setMainPersonAddr(String mainPersonAddr) {
		this.mainPersonAddr = mainPersonAddr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002203MainPersonListReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203MainPersonListReqEntityMap = new HashMap<String, Object>();
        // 主要组成人员
        if (super.isNotEmpty(this.mainPersonId)) {
            mshopDockEsbBSSC022002203MainPersonListReqEntityMap.put("mainPersonId", this.mainPersonId);
        }
        // 主要组成人员职位
        if (super.isNotEmpty(this.mainPersonPost)) {
            mshopDockEsbBSSC022002203MainPersonListReqEntityMap.put("mainPersonPost", this.mainPersonPost);
        }
        // 主要组成人员姓名
        if (super.isNotEmpty(this.mainPersonName)) {
            mshopDockEsbBSSC022002203MainPersonListReqEntityMap.put("mainPersonName", this.mainPersonName);
        }
        // 主要组成人员证件类型
        if (super.isNotEmpty(this.mainPersonIdType)) {
            mshopDockEsbBSSC022002203MainPersonListReqEntityMap.put("mainPersonIdType", this.mainPersonIdType);
        }
        // 主要组成人员证件号码
        if (super.isNotEmpty(this.mainPersonIdno)) {
            mshopDockEsbBSSC022002203MainPersonListReqEntityMap.put("mainPersonIdno", this.mainPersonIdno);
        }
        // 主要组成人员联系电话
        if (super.isNotEmpty(this.mainPersonPhone)) {
            mshopDockEsbBSSC022002203MainPersonListReqEntityMap.put("mainPersonPhone", this.mainPersonPhone);
        }
        // 主要组成人员联系地址
        if (super.isNotEmpty(this.mainPersonAddr)) {
            mshopDockEsbBSSC022002203MainPersonListReqEntityMap.put("mainPersonAddr", this.mainPersonAddr);
        }
		return mshopDockEsbBSSC022002203MainPersonListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203MainPersonListReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002203MainPersonListReqEntityMap) {

        // 主要组成人员
        if (super.isNotEmpty(mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonId"))) {
            this.mainPersonId = (String) mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonId");
        }

        // 主要组成人员职位
        if (super.isNotEmpty(mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonPost"))) {
            this.mainPersonPost = (String) mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonPost");
        }

        // 主要组成人员姓名
        if (super.isNotEmpty(mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonName"))) {
            this.mainPersonName = (String) mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonName");
        }

        // 主要组成人员证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonIdType"))) {
            this.mainPersonIdType = (String) mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonIdType");
        }

        // 主要组成人员证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonIdno"))) {
            this.mainPersonIdno = (String) mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonIdno");
        }

        // 主要组成人员联系电话
        if (super.isNotEmpty(mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonPhone"))) {
            this.mainPersonPhone = (String) mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonPhone");
        }

        // 主要组成人员联系地址
        if (super.isNotEmpty(mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonAddr"))) {
            this.mainPersonAddr = (String) mshopDockEsbBSSC022002203MainPersonListReqEntityMap.get("mainPersonAddr");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203MainPersonListReqEntity(MshopDockEsbBSSC022002203MainPersonListReqEntity mshopDockEsbBSSC022002203MainPersonListReqEntity) {

        // 主要组成人员
        this.mainPersonId = mshopDockEsbBSSC022002203MainPersonListReqEntity.getMainPersonId();

        // 主要组成人员职位
        this.mainPersonPost = mshopDockEsbBSSC022002203MainPersonListReqEntity.getMainPersonPost();

        // 主要组成人员姓名
        this.mainPersonName = mshopDockEsbBSSC022002203MainPersonListReqEntity.getMainPersonName();

        // 主要组成人员证件类型
        this.mainPersonIdType = mshopDockEsbBSSC022002203MainPersonListReqEntity.getMainPersonIdType();

        // 主要组成人员证件号码
        this.mainPersonIdno = mshopDockEsbBSSC022002203MainPersonListReqEntity.getMainPersonIdno();

        // 主要组成人员联系电话
        this.mainPersonPhone = mshopDockEsbBSSC022002203MainPersonListReqEntity.getMainPersonPhone();

        // 主要组成人员联系地址
        this.mainPersonAddr = mshopDockEsbBSSC022002203MainPersonListReqEntity.getMainPersonAddr();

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
        if (super.isNotEmpty(this.mainPersonId) && this.mainPersonId.length() > 32) {
            super.setMessage("该请求参数mainPersonId:[" + this.mainPersonId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.mainPersonPost) && this.mainPersonPost.length() > 10) {
            super.setMessage("该请求参数mainPersonPost:[" + this.mainPersonPost + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.mainPersonName) && this.mainPersonName.length() > 500) {
            super.setMessage("该请求参数mainPersonName:[" + this.mainPersonName + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.mainPersonIdType) && this.mainPersonIdType.length() > 10) {
            super.setMessage("该请求参数mainPersonIdType:[" + this.mainPersonIdType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.mainPersonIdno) && this.mainPersonIdno.length() > 80) {
            super.setMessage("该请求参数mainPersonIdno:[" + this.mainPersonIdno + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.mainPersonPhone) && this.mainPersonPhone.length() > 80) {
            super.setMessage("该请求参数mainPersonPhone:[" + this.mainPersonPhone + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.mainPersonAddr) && this.mainPersonAddr.length() > 500) {
            super.setMessage("该请求参数mainPersonAddr:[" + this.mainPersonAddr + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
