package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索详情查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013001102-营销线索详情查询V1.1.xlsx
 */
public class MshopApiEsbMSHOPG013001102RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 线索ID */
    private String clueId = null;

    /** 线索来源渠道 */
    private String clueOriginChannel = null;

    /** 线索类型 */
    private String clueType = null;

    /** 客户姓名 */
    private String custSname = null;

    /** 手机号 */
    private String phone = null;

    /** 线索状态 */
    private String clueStatus = null;

    /** 线索日期 */
    private String clueDate = null;

    /** 领用日期 */
    private String collectDate = null;

    /** 已办理日期 */
    private String finishHandleDate = null;

    /** 处理期限 */
    private String handlePeriodLimit = null;

    /** 客户线索标签 */
    private String custClueTag = null;

	/**
	 * @return 线索ID
	 */
	public String getClueId() {
		return this.clueId;
	}

	/**
	 * @param 线索ID
	 */
	public void setClueId(String clueId) {
		this.clueId = clueId;
	}

	/**
	 * @return 线索来源渠道
	 */
	public String getClueOriginChannel() {
		return this.clueOriginChannel;
	}

	/**
	 * @param 线索来源渠道
	 */
	public void setClueOriginChannel(String clueOriginChannel) {
		this.clueOriginChannel = clueOriginChannel;
	}

	/**
	 * @return 线索类型
	 */
	public String getClueType() {
		return this.clueType;
	}

	/**
	 * @param 线索类型
	 */
	public void setClueType(String clueType) {
		this.clueType = clueType;
	}

	/**
	 * @return 客户姓名
	 */
	public String getCustSname() {
		return this.custSname;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustSname(String custSname) {
		this.custSname = custSname;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * @return 线索状态
	 */
	public String getClueStatus() {
		return this.clueStatus;
	}

	/**
	 * @param 线索状态
	 */
	public void setClueStatus(String clueStatus) {
		this.clueStatus = clueStatus;
	}

	/**
	 * @return 线索日期
	 */
	public String getClueDate() {
		return this.clueDate;
	}

	/**
	 * @param 线索日期
	 */
	public void setClueDate(String clueDate) {
		this.clueDate = clueDate;
	}

	/**
	 * @return 领用日期
	 */
	public String getCollectDate() {
		return this.collectDate;
	}

	/**
	 * @param 领用日期
	 */
	public void setCollectDate(String collectDate) {
		this.collectDate = collectDate;
	}

	/**
	 * @return 已办理日期
	 */
	public String getFinishHandleDate() {
		return this.finishHandleDate;
	}

	/**
	 * @param 已办理日期
	 */
	public void setFinishHandleDate(String finishHandleDate) {
		this.finishHandleDate = finishHandleDate;
	}

	/**
	 * @return 处理期限
	 */
	public String getHandlePeriodLimit() {
		return this.handlePeriodLimit;
	}

	/**
	 * @param 处理期限
	 */
	public void setHandlePeriodLimit(String handlePeriodLimit) {
		this.handlePeriodLimit = handlePeriodLimit;
	}

	/**
	 * @return 客户线索标签
	 */
	public String getCustClueTag() {
		return this.custClueTag;
	}

	/**
	 * @param 客户线索标签
	 */
	public void setCustClueTag(String custClueTag) {
		this.custClueTag = custClueTag;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG013001102RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG013001102RespEntity(Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG013001102RespEntityMap(mshopApiEsbMSHOPG013001102RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001102RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG013001102RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001102RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001102RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG013001102RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG013001102RespEntityMapAppHead);
        }
        // 线索ID
        mshopApiEsbMSHOPG013001102RespEntityMapBody.put("clueId", this.clueId);
        // 线索来源渠道
        mshopApiEsbMSHOPG013001102RespEntityMapBody.put("clueOriginChannel", this.clueOriginChannel);
        // 线索类型
        mshopApiEsbMSHOPG013001102RespEntityMapBody.put("clueType", this.clueType);
        // 客户姓名
        if (super.isNotEmpty(this.custSname)) {
            mshopApiEsbMSHOPG013001102RespEntityMapBody.put("custSname", this.custSname);
        }
        // 手机号
        if (super.isNotEmpty(this.phone)) {
            mshopApiEsbMSHOPG013001102RespEntityMapBody.put("phone", this.phone);
        }
        // 线索状态
        mshopApiEsbMSHOPG013001102RespEntityMapBody.put("clueStatus", this.clueStatus);
        // 线索日期
        mshopApiEsbMSHOPG013001102RespEntityMapBody.put("clueDate", this.clueDate);
        // 领用日期
        if (super.isNotEmpty(this.collectDate)) {
            mshopApiEsbMSHOPG013001102RespEntityMapBody.put("collectDate", this.collectDate);
        }
        // 已办理日期
        if (super.isNotEmpty(this.finishHandleDate)) {
            mshopApiEsbMSHOPG013001102RespEntityMapBody.put("finishHandleDate", this.finishHandleDate);
        }
        // 处理期限
        if (super.isNotEmpty(this.handlePeriodLimit)) {
            mshopApiEsbMSHOPG013001102RespEntityMapBody.put("handlePeriodLimit", this.handlePeriodLimit);
        }
        // 客户线索标签
        if (super.isNotEmpty(this.custClueTag)) {
            mshopApiEsbMSHOPG013001102RespEntityMapBody.put("custClueTag", this.custClueTag);
        }
        mshopApiEsbMSHOPG013001102RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG013001102RespEntityMap.put("Body", mshopApiEsbMSHOPG013001102RespEntityMapBody);
		return mshopApiEsbMSHOPG013001102RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001102RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG013001102RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001102RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG013001102RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG013001102RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG013001102RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG013001102RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001102RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG013001102RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG013001102RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG013001102RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG013001102RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG013001102RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG013001102RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG013001102RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG013001102RespEntityMapAppHead);
        }
        // 线索ID
        this.clueId = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueId");
        // 线索来源渠道
        this.clueOriginChannel = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueOriginChannel");
        // 线索类型
        this.clueType = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueType");
        // 客户姓名
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custSname"))) {
            this.custSname = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custSname");
        }

        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("phone");
        }

        // 线索状态
        this.clueStatus = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueStatus");
        // 线索日期
        this.clueDate = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueDate");
        // 领用日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("collectDate"))) {
            this.collectDate = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("collectDate");
        }

        // 已办理日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("finishHandleDate"))) {
            this.finishHandleDate = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("finishHandleDate");
        }

        // 处理期限
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("handlePeriodLimit"))) {
            this.handlePeriodLimit = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("handlePeriodLimit");
        }

        // 客户线索标签
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custClueTag"))) {
            this.custClueTag = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custClueTag");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001102RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG013001102RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get(super.getRespMsg()));
        // 线索ID
        this.clueId = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueId");
        // 线索来源渠道
        this.clueOriginChannel = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueOriginChannel");
        // 线索类型
        this.clueType = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueType");
        // 客户姓名
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custSname"))) {
            this.custSname = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custSname");
        }

        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("phone");
        }

        // 线索状态
        this.clueStatus = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueStatus");
        // 线索日期
        this.clueDate = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("clueDate");
        // 领用日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("collectDate"))) {
            this.collectDate = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("collectDate");
        }

        // 已办理日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("finishHandleDate"))) {
            this.finishHandleDate = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("finishHandleDate");
        }

        // 处理期限
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("handlePeriodLimit"))) {
            this.handlePeriodLimit = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("handlePeriodLimit");
        }

        // 客户线索标签
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custClueTag"))) {
            this.custClueTag = (String) mshopApiEsbMSHOPG013001102RespEntityMapBody.get("custClueTag");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.clueId)) {
            super.setMessage("该请求参数clueId为空！");
            return false;
        }
        if (super.isEmpty(this.clueOriginChannel)) {
            super.setMessage("该请求参数clueOriginChannel为空！");
            return false;
        }
        if (super.isEmpty(this.clueType)) {
            super.setMessage("该请求参数clueType为空！");
            return false;
        }
        if (super.isEmpty(this.clueStatus)) {
            super.setMessage("该请求参数clueStatus为空！");
            return false;
        }
        if (super.isEmpty(this.clueDate)) {
            super.setMessage("该请求参数clueDate为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.clueId) && this.clueId.length() > 40) {
            super.setMessage("该请求参数clueId:[" + this.clueId + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.clueOriginChannel) && this.clueOriginChannel.length() > 1) {
            super.setMessage("该请求参数clueOriginChannel:[" + this.clueOriginChannel + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.clueType) && this.clueType.length() > 50) {
            super.setMessage("该请求参数clueType:[" + this.clueType + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.custSname) && this.custSname.length() > 1) {
            super.setMessage("该请求参数custSname:[" + this.custSname + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.phone) && this.phone.length() > 4) {
            super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.clueStatus) && this.clueStatus.length() > 1) {
            super.setMessage("该请求参数clueStatus:[" + this.clueStatus + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.clueDate) && this.clueDate.length() > 1) {
            super.setMessage("该请求参数clueDate:[" + this.clueDate + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.collectDate) && this.collectDate.length() > 1) {
            super.setMessage("该请求参数collectDate:[" + this.collectDate + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.finishHandleDate) && this.finishHandleDate.length() > 1) {
            super.setMessage("该请求参数finishHandleDate:[" + this.finishHandleDate + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.handlePeriodLimit) && this.handlePeriodLimit.length() > 2) {
            super.setMessage("该请求参数handlePeriodLimit:[" + this.handlePeriodLimit + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.custClueTag) && this.custClueTag.length() > 1000) {
            super.setMessage("该请求参数custClueTag:[" + this.custClueTag + "]超过规定最大长度（1000位）！");
            return false;
        }
		return true;
	}

}
