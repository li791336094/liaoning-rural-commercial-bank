package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.utils.entity.BaseEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--营销线索列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013001101-营销线索列表查询V1.1.xlsx
 */
public class MshopApiEsbMSHOPG013001101MarketClueListRespEntity extends BaseEntity implements Serializable {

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap = new HashMap<String, Object>();
        // 线索ID
        mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("clueId", this.clueId);
        // 线索来源渠道
        mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("clueOriginChannel", this.clueOriginChannel);
        // 线索类型
        mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("clueType", this.clueType);
        // 客户姓名
        if (super.isNotEmpty(this.custSname)) {
            mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("custSname", this.custSname);
        }
        // 手机号
        if (super.isNotEmpty(this.phone)) {
            mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("phone", this.phone);
        }
        // 线索状态
        mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("clueStatus", this.clueStatus);
        // 线索日期
        mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("clueDate", this.clueDate);
        // 领用日期
        if (super.isNotEmpty(this.collectDate)) {
            mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("collectDate", this.collectDate);
        }
        // 已办理日期
        if (super.isNotEmpty(this.finishHandleDate)) {
            mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("finishHandleDate", this.finishHandleDate);
        }
        // 处理期限
        if (super.isNotEmpty(this.handlePeriodLimit)) {
            mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.put("handlePeriodLimit", this.handlePeriodLimit);
        }
		return mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001101MarketClueListRespEntityMap(Map<String, Object> mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap) {

        // 线索ID
        this.clueId = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("clueId");
        // 线索来源渠道
        this.clueOriginChannel = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("clueOriginChannel");
        // 线索类型
        this.clueType = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("clueType");
        // 客户姓名
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("custSname"))) {
            this.custSname = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("custSname");
        }

        // 手机号
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("phone"))) {
            this.phone = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("phone");
        }

        // 线索状态
        this.clueStatus = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("clueStatus");
        // 线索日期
        this.clueDate = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("clueDate");
        // 领用日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("collectDate"))) {
            this.collectDate = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("collectDate");
        }

        // 已办理日期
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("finishHandleDate"))) {
            this.finishHandleDate = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("finishHandleDate");
        }

        // 处理期限
        if (super.isNotEmpty(mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("handlePeriodLimit"))) {
            this.handlePeriodLimit = (String) mshopApiEsbMSHOPG013001101MarketClueListRespEntityMap.get("handlePeriodLimit");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG013001101MarketClueListRespEntity(MshopApiEsbMSHOPG013001101MarketClueListRespEntity mshopApiEsbMSHOPG013001101MarketClueListRespEntity) {

        // 线索ID
        this.clueId = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getClueId();

        // 线索来源渠道
        this.clueOriginChannel = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getClueOriginChannel();

        // 线索类型
        this.clueType = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getClueType();

        // 客户姓名
        this.custSname = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getCustSname();

        // 手机号
        this.phone = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getPhone();

        // 线索状态
        this.clueStatus = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getClueStatus();

        // 线索日期
        this.clueDate = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getClueDate();

        // 领用日期
        this.collectDate = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getCollectDate();

        // 已办理日期
        this.finishHandleDate = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getFinishHandleDate();

        // 处理期限
        this.handlePeriodLimit = mshopApiEsbMSHOPG013001101MarketClueListRespEntity.getHandlePeriodLimit();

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
		return true;
	}

}
