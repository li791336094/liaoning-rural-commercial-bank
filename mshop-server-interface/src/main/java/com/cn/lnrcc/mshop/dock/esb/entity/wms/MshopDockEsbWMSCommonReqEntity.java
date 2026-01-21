package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统系统报文头--通用--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbWMSCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 数组条数 */
    private String iterate_no = null;

    /** 请求方系统代码 */
    private String requester_id = null;

    /** 渠道代码 */
    private String channel_id = null;

    /** 源请求方系统代码 */
    private String ori_req_id = null;

    /** 源请求方渠道代码 */
    private String ori_cha_id = null;

    /** 系统交易识别码 */
    private String req_servcode = null;

    /** 渠道交易识别码 */
    private String channel_servcode = null;

    /** 源系统交易识别码 */
    private String ori_req_servcode = null;

    /** 源渠道交易识别码 */
    private String ori_cha_servcode = null;

    /** 终端号 */
    private String terminal_id = null;

    /** 请求方机构代码 */
    private String branch_id = null;

    /** 请求方操作员代码 */
    private String operator_id = null;

    /** 网点授权柜员 */
    private String sub_auth_teller = null;

    /** 授权密码1 */
    private String auth_psw01 = null;

    /** 成员行社授权柜员 */
    private String bran_auth_teller = null;

    /** 授权密码2 */
    private String auth_psw02 = null;

    /** 中心授权柜员1 */
    private String cen_auth_teller01 = null;

    /** 授权密码3 */
    private String auth_psw03 = null;

    /** 中心授权柜员2 */
    private String cen_auth_teller02 = null;

    /** 业务发起端日期 */
    private String ori_req_date = null;

    /** 业务发起端流水 */
    private String ori_req_sn = null;

    /** 业务发起时间戳 */
    private String ori_req_timestamp = null;

    /** 前置日期 */
    private String requester_date = null;

    /** 前置流水 */
    private String requester_sn = null;

    /** Mac值 */
    private String mac_value = null;

	/**
	 * @return 数组条数
	 */
	public String getIterate_no() {
		return this.iterate_no;
	}

	/**
	 * @param 数组条数
	 */
	public void setIterate_no(String iterate_no) {
		this.iterate_no = iterate_no;
	}

	/**
	 * @return 请求方系统代码
	 */
	public String getRequester_id() {
		return this.requester_id;
	}

	/**
	 * @param 请求方系统代码
	 */
	public void setRequester_id(String requester_id) {
		this.requester_id = requester_id;
	}

	/**
	 * @return 渠道代码
	 */
	public String getChannel_id() {
		return this.channel_id;
	}

	/**
	 * @param 渠道代码
	 */
	public void setChannel_id(String channel_id) {
		this.channel_id = channel_id;
	}

	/**
	 * @return 源请求方系统代码
	 */
	public String getOri_req_id() {
		return this.ori_req_id;
	}

	/**
	 * @param 源请求方系统代码
	 */
	public void setOri_req_id(String ori_req_id) {
		this.ori_req_id = ori_req_id;
	}

	/**
	 * @return 源请求方渠道代码
	 */
	public String getOri_cha_id() {
		return this.ori_cha_id;
	}

	/**
	 * @param 源请求方渠道代码
	 */
	public void setOri_cha_id(String ori_cha_id) {
		this.ori_cha_id = ori_cha_id;
	}

	/**
	 * @return 系统交易识别码
	 */
	public String getReq_servcode() {
		return this.req_servcode;
	}

	/**
	 * @param 系统交易识别码
	 */
	public void setReq_servcode(String req_servcode) {
		this.req_servcode = req_servcode;
	}

	/**
	 * @return 渠道交易识别码
	 */
	public String getChannel_servcode() {
		return this.channel_servcode;
	}

	/**
	 * @param 渠道交易识别码
	 */
	public void setChannel_servcode(String channel_servcode) {
		this.channel_servcode = channel_servcode;
	}

	/**
	 * @return 源系统交易识别码
	 */
	public String getOri_req_servcode() {
		return this.ori_req_servcode;
	}

	/**
	 * @param 源系统交易识别码
	 */
	public void setOri_req_servcode(String ori_req_servcode) {
		this.ori_req_servcode = ori_req_servcode;
	}

	/**
	 * @return 源渠道交易识别码
	 */
	public String getOri_cha_servcode() {
		return this.ori_cha_servcode;
	}

	/**
	 * @param 源渠道交易识别码
	 */
	public void setOri_cha_servcode(String ori_cha_servcode) {
		this.ori_cha_servcode = ori_cha_servcode;
	}

	/**
	 * @return 终端号
	 */
	public String getTerminal_id() {
		return this.terminal_id;
	}

	/**
	 * @param 终端号
	 */
	public void setTerminal_id(String terminal_id) {
		this.terminal_id = terminal_id;
	}

	/**
	 * @return 请求方机构代码
	 */
	public String getBranch_id() {
		return this.branch_id;
	}

	/**
	 * @param 请求方机构代码
	 */
	public void setBranch_id(String branch_id) {
		this.branch_id = branch_id;
	}

	/**
	 * @return 请求方操作员代码
	 */
	public String getOperator_id() {
		return this.operator_id;
	}

	/**
	 * @param 请求方操作员代码
	 */
	public void setOperator_id(String operator_id) {
		this.operator_id = operator_id;
	}

	/**
	 * @return 网点授权柜员
	 */
	public String getSub_auth_teller() {
		return this.sub_auth_teller;
	}

	/**
	 * @param 网点授权柜员
	 */
	public void setSub_auth_teller(String sub_auth_teller) {
		this.sub_auth_teller = sub_auth_teller;
	}

	/**
	 * @return 授权密码1
	 */
	public String getAuth_psw01() {
		return this.auth_psw01;
	}

	/**
	 * @param 授权密码1
	 */
	public void setAuth_psw01(String auth_psw01) {
		this.auth_psw01 = auth_psw01;
	}

	/**
	 * @return 成员行社授权柜员
	 */
	public String getBran_auth_teller() {
		return this.bran_auth_teller;
	}

	/**
	 * @param 成员行社授权柜员
	 */
	public void setBran_auth_teller(String bran_auth_teller) {
		this.bran_auth_teller = bran_auth_teller;
	}

	/**
	 * @return 授权密码2
	 */
	public String getAuth_psw02() {
		return this.auth_psw02;
	}

	/**
	 * @param 授权密码2
	 */
	public void setAuth_psw02(String auth_psw02) {
		this.auth_psw02 = auth_psw02;
	}

	/**
	 * @return 中心授权柜员1
	 */
	public String getCen_auth_teller01() {
		return this.cen_auth_teller01;
	}

	/**
	 * @param 中心授权柜员1
	 */
	public void setCen_auth_teller01(String cen_auth_teller01) {
		this.cen_auth_teller01 = cen_auth_teller01;
	}

	/**
	 * @return 授权密码3
	 */
	public String getAuth_psw03() {
		return this.auth_psw03;
	}

	/**
	 * @param 授权密码3
	 */
	public void setAuth_psw03(String auth_psw03) {
		this.auth_psw03 = auth_psw03;
	}

	/**
	 * @return 中心授权柜员2
	 */
	public String getCen_auth_teller02() {
		return this.cen_auth_teller02;
	}

	/**
	 * @param 中心授权柜员2
	 */
	public void setCen_auth_teller02(String cen_auth_teller02) {
		this.cen_auth_teller02 = cen_auth_teller02;
	}

	/**
	 * @return 业务发起端日期
	 */
	public String getOri_req_date() {
		return this.ori_req_date;
	}

	/**
	 * @param 业务发起端日期
	 */
	public void setOri_req_date(String ori_req_date) {
		this.ori_req_date = ori_req_date;
	}

	/**
	 * @return 业务发起端流水
	 */
	public String getOri_req_sn() {
		return this.ori_req_sn;
	}

	/**
	 * @param 业务发起端流水
	 */
	public void setOri_req_sn(String ori_req_sn) {
		this.ori_req_sn = ori_req_sn;
	}

	/**
	 * @return 业务发起时间戳
	 */
	public String getOri_req_timestamp() {
		return this.ori_req_timestamp;
	}

	/**
	 * @param 业务发起时间戳
	 */
	public void setOri_req_timestamp(String ori_req_timestamp) {
		this.ori_req_timestamp = ori_req_timestamp;
	}

	/**
	 * @return 前置日期
	 */
	public String getRequester_date() {
		return this.requester_date;
	}

	/**
	 * @param 前置日期
	 */
	public void setRequester_date(String requester_date) {
		this.requester_date = requester_date;
	}

	/**
	 * @return 前置流水
	 */
	public String getRequester_sn() {
		return this.requester_sn;
	}

	/**
	 * @param 前置流水
	 */
	public void setRequester_sn(String requester_sn) {
		this.requester_sn = requester_sn;
	}

	/**
	 * @return Mac值
	 */
	public String getMac_value() {
		return this.mac_value;
	}

	/**
	 * @param Mac值
	 */
	public void setMac_value(String mac_value) {
		this.mac_value = mac_value;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbWMSCommonReqEntityMap = new HashMap<String, Object>();
        // 数组条数
        mshopDockEsbWMSCommonReqEntityMap.put("iterate_no", this.iterate_no);
        // 请求方系统代码
        mshopDockEsbWMSCommonReqEntityMap.put("requester_id", this.requester_id);
        // 渠道代码
        mshopDockEsbWMSCommonReqEntityMap.put("channel_id", this.channel_id);
        // 源请求方系统代码
        mshopDockEsbWMSCommonReqEntityMap.put("ori_req_id", this.ori_req_id);
        // 源请求方渠道代码
        mshopDockEsbWMSCommonReqEntityMap.put("ori_cha_id", this.ori_cha_id);
        // 系统交易识别码
        if (super.isNotEmpty(this.req_servcode)) {
            mshopDockEsbWMSCommonReqEntityMap.put("req_servcode", this.req_servcode);
        }
        // 渠道交易识别码
        if (super.isNotEmpty(this.channel_servcode)) {
            mshopDockEsbWMSCommonReqEntityMap.put("channel_servcode", this.channel_servcode);
        }
        // 源系统交易识别码
        if (super.isNotEmpty(this.ori_req_servcode)) {
            mshopDockEsbWMSCommonReqEntityMap.put("ori_req_servcode", this.ori_req_servcode);
        }
        // 源渠道交易识别码
        if (super.isNotEmpty(this.ori_cha_servcode)) {
            mshopDockEsbWMSCommonReqEntityMap.put("ori_cha_servcode", this.ori_cha_servcode);
        }
        // 终端号
        mshopDockEsbWMSCommonReqEntityMap.put("terminal_id", this.terminal_id);
        // 请求方机构代码
        mshopDockEsbWMSCommonReqEntityMap.put("branch_id", this.branch_id);
        // 请求方操作员代码
        mshopDockEsbWMSCommonReqEntityMap.put("operator_id", this.operator_id);
        // 网点授权柜员
        if (super.isNotEmpty(this.sub_auth_teller)) {
            mshopDockEsbWMSCommonReqEntityMap.put("sub_auth_teller", this.sub_auth_teller);
        }
        // 授权密码1
        if (super.isNotEmpty(this.auth_psw01)) {
            mshopDockEsbWMSCommonReqEntityMap.put("auth_psw01", this.auth_psw01);
        }
        // 成员行社授权柜员
        if (super.isNotEmpty(this.bran_auth_teller)) {
            mshopDockEsbWMSCommonReqEntityMap.put("bran_auth_teller", this.bran_auth_teller);
        }
        // 授权密码2
        if (super.isNotEmpty(this.auth_psw02)) {
            mshopDockEsbWMSCommonReqEntityMap.put("auth_psw02", this.auth_psw02);
        }
        // 中心授权柜员1
        if (super.isNotEmpty(this.cen_auth_teller01)) {
            mshopDockEsbWMSCommonReqEntityMap.put("cen_auth_teller01", this.cen_auth_teller01);
        }
        // 授权密码3
        if (super.isNotEmpty(this.auth_psw03)) {
            mshopDockEsbWMSCommonReqEntityMap.put("auth_psw03", this.auth_psw03);
        }
        // 中心授权柜员2
        if (super.isNotEmpty(this.cen_auth_teller02)) {
            mshopDockEsbWMSCommonReqEntityMap.put("cen_auth_teller02", this.cen_auth_teller02);
        }
        // 业务发起端日期
        mshopDockEsbWMSCommonReqEntityMap.put("ori_req_date", this.ori_req_date);
        // 业务发起端流水
        if (super.isNotEmpty(this.ori_req_sn)) {
            mshopDockEsbWMSCommonReqEntityMap.put("ori_req_sn", this.ori_req_sn);
        }
        // 业务发起时间戳
        if (super.isNotEmpty(this.ori_req_timestamp)) {
            mshopDockEsbWMSCommonReqEntityMap.put("ori_req_timestamp", this.ori_req_timestamp);
        }
        // 前置日期
        if (super.isNotEmpty(this.requester_date)) {
            mshopDockEsbWMSCommonReqEntityMap.put("requester_date", this.requester_date);
        }
        // 前置流水
        mshopDockEsbWMSCommonReqEntityMap.put("requester_sn", this.requester_sn);
        // Mac值
        if (super.isNotEmpty(this.mac_value)) {
            mshopDockEsbWMSCommonReqEntityMap.put("mac_value", this.mac_value);
        }
		return mshopDockEsbWMSCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSCommonReqEntityMap(Map<String, Object> mshopDockEsbWMSCommonReqEntityMap) {

        // 数组条数
        this.iterate_no = (String) mshopDockEsbWMSCommonReqEntityMap.get("iterate_no");
        // 请求方系统代码
        this.requester_id = (String) mshopDockEsbWMSCommonReqEntityMap.get("requester_id");
        // 渠道代码
        this.channel_id = (String) mshopDockEsbWMSCommonReqEntityMap.get("channel_id");
        // 源请求方系统代码
        this.ori_req_id = (String) mshopDockEsbWMSCommonReqEntityMap.get("ori_req_id");
        // 源请求方渠道代码
        this.ori_cha_id = (String) mshopDockEsbWMSCommonReqEntityMap.get("ori_cha_id");
        // 系统交易识别码
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("req_servcode"))) {
            this.req_servcode = (String) mshopDockEsbWMSCommonReqEntityMap.get("req_servcode");
        }

        // 渠道交易识别码
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("channel_servcode"))) {
            this.channel_servcode = (String) mshopDockEsbWMSCommonReqEntityMap.get("channel_servcode");
        }

        // 源系统交易识别码
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("ori_req_servcode"))) {
            this.ori_req_servcode = (String) mshopDockEsbWMSCommonReqEntityMap.get("ori_req_servcode");
        }

        // 源渠道交易识别码
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("ori_cha_servcode"))) {
            this.ori_cha_servcode = (String) mshopDockEsbWMSCommonReqEntityMap.get("ori_cha_servcode");
        }

        // 终端号
        this.terminal_id = (String) mshopDockEsbWMSCommonReqEntityMap.get("terminal_id");
        // 请求方机构代码
        this.branch_id = (String) mshopDockEsbWMSCommonReqEntityMap.get("branch_id");
        // 请求方操作员代码
        this.operator_id = (String) mshopDockEsbWMSCommonReqEntityMap.get("operator_id");
        // 网点授权柜员
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("sub_auth_teller"))) {
            this.sub_auth_teller = (String) mshopDockEsbWMSCommonReqEntityMap.get("sub_auth_teller");
        }

        // 授权密码1
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("auth_psw01"))) {
            this.auth_psw01 = (String) mshopDockEsbWMSCommonReqEntityMap.get("auth_psw01");
        }

        // 成员行社授权柜员
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("bran_auth_teller"))) {
            this.bran_auth_teller = (String) mshopDockEsbWMSCommonReqEntityMap.get("bran_auth_teller");
        }

        // 授权密码2
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("auth_psw02"))) {
            this.auth_psw02 = (String) mshopDockEsbWMSCommonReqEntityMap.get("auth_psw02");
        }

        // 中心授权柜员1
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("cen_auth_teller01"))) {
            this.cen_auth_teller01 = (String) mshopDockEsbWMSCommonReqEntityMap.get("cen_auth_teller01");
        }

        // 授权密码3
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("auth_psw03"))) {
            this.auth_psw03 = (String) mshopDockEsbWMSCommonReqEntityMap.get("auth_psw03");
        }

        // 中心授权柜员2
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("cen_auth_teller02"))) {
            this.cen_auth_teller02 = (String) mshopDockEsbWMSCommonReqEntityMap.get("cen_auth_teller02");
        }

        // 业务发起端日期
        this.ori_req_date = (String) mshopDockEsbWMSCommonReqEntityMap.get("ori_req_date");
        // 业务发起端流水
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("ori_req_sn"))) {
            this.ori_req_sn = (String) mshopDockEsbWMSCommonReqEntityMap.get("ori_req_sn");
        }

        // 业务发起时间戳
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("ori_req_timestamp"))) {
            this.ori_req_timestamp = (String) mshopDockEsbWMSCommonReqEntityMap.get("ori_req_timestamp");
        }

        // 前置日期
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("requester_date"))) {
            this.requester_date = (String) mshopDockEsbWMSCommonReqEntityMap.get("requester_date");
        }

        // 前置流水
        this.requester_sn = (String) mshopDockEsbWMSCommonReqEntityMap.get("requester_sn");
        // Mac值
        if (super.isNotEmpty(mshopDockEsbWMSCommonReqEntityMap.get("mac_value"))) {
            this.mac_value = (String) mshopDockEsbWMSCommonReqEntityMap.get("mac_value");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.iterate_no)) {
            super.setMessage("该请求参数iterate_no为空！");
            return false;
        }
        if (super.isEmpty(this.requester_id)) {
            super.setMessage("该请求参数requester_id为空！");
            return false;
        }
        if (super.isEmpty(this.channel_id)) {
            super.setMessage("该请求参数channel_id为空！");
            return false;
        }
        if (super.isEmpty(this.ori_req_id)) {
            super.setMessage("该请求参数ori_req_id为空！");
            return false;
        }
        if (super.isEmpty(this.ori_cha_id)) {
            super.setMessage("该请求参数ori_cha_id为空！");
            return false;
        }
        if (super.isEmpty(this.terminal_id)) {
            super.setMessage("该请求参数terminal_id为空！");
            return false;
        }
        if (super.isEmpty(this.branch_id)) {
            super.setMessage("该请求参数branch_id为空！");
            return false;
        }
        if (super.isEmpty(this.operator_id)) {
            super.setMessage("该请求参数operator_id为空！");
            return false;
        }
        if (super.isEmpty(this.ori_req_date)) {
            super.setMessage("该请求参数ori_req_date为空！");
            return false;
        }
        if (super.isEmpty(this.requester_sn)) {
            super.setMessage("该请求参数requester_sn为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.iterate_no) && this.iterate_no.length() > 2) {
            super.setMessage("该请求参数iterate_no:[" + this.iterate_no + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.requester_id) && this.requester_id.length() > 5) {
            super.setMessage("该请求参数requester_id:[" + this.requester_id + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.channel_id) && this.channel_id.length() > 5) {
            super.setMessage("该请求参数channel_id:[" + this.channel_id + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori_req_id) && this.ori_req_id.length() > 5) {
            super.setMessage("该请求参数ori_req_id:[" + this.ori_req_id + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori_cha_id) && this.ori_cha_id.length() > 5) {
            super.setMessage("该请求参数ori_cha_id:[" + this.ori_cha_id + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.req_servcode) && this.req_servcode.length() > 20) {
            super.setMessage("该请求参数req_servcode:[" + this.req_servcode + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.channel_servcode) && this.channel_servcode.length() > 20) {
            super.setMessage("该请求参数channel_servcode:[" + this.channel_servcode + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori_req_servcode) && this.ori_req_servcode.length() > 20) {
            super.setMessage("该请求参数ori_req_servcode:[" + this.ori_req_servcode + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori_cha_servcode) && this.ori_cha_servcode.length() > 20) {
            super.setMessage("该请求参数ori_cha_servcode:[" + this.ori_cha_servcode + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.terminal_id) && this.terminal_id.length() > 20) {
            super.setMessage("该请求参数terminal_id:[" + this.terminal_id + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.branch_id) && this.branch_id.length() > 8) {
            super.setMessage("该请求参数branch_id:[" + this.branch_id + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.operator_id) && this.operator_id.length() > 10) {
            super.setMessage("该请求参数operator_id:[" + this.operator_id + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.sub_auth_teller) && this.sub_auth_teller.length() > 20) {
            super.setMessage("该请求参数sub_auth_teller:[" + this.sub_auth_teller + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.auth_psw01) && this.auth_psw01.length() > 20) {
            super.setMessage("该请求参数auth_psw01:[" + this.auth_psw01 + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.bran_auth_teller) && this.bran_auth_teller.length() > 20) {
            super.setMessage("该请求参数bran_auth_teller:[" + this.bran_auth_teller + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.auth_psw02) && this.auth_psw02.length() > 20) {
            super.setMessage("该请求参数auth_psw02:[" + this.auth_psw02 + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.cen_auth_teller01) && this.cen_auth_teller01.length() > 20) {
            super.setMessage("该请求参数cen_auth_teller01:[" + this.cen_auth_teller01 + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.auth_psw03) && this.auth_psw03.length() > 20) {
            super.setMessage("该请求参数auth_psw03:[" + this.auth_psw03 + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.cen_auth_teller02) && this.cen_auth_teller02.length() > 20) {
            super.setMessage("该请求参数cen_auth_teller02:[" + this.cen_auth_teller02 + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori_req_date) && this.ori_req_date.length() > 20) {
            super.setMessage("该请求参数ori_req_date:[" + this.ori_req_date + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori_req_sn) && this.ori_req_sn.length() > 20) {
            super.setMessage("该请求参数ori_req_sn:[" + this.ori_req_sn + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ori_req_timestamp) && this.ori_req_timestamp.length() > 20) {
            super.setMessage("该请求参数ori_req_timestamp:[" + this.ori_req_timestamp + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.requester_date) && this.requester_date.length() > 20) {
            super.setMessage("该请求参数requester_date:[" + this.requester_date + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.requester_sn) && this.requester_sn.length() > 20) {
            super.setMessage("该请求参数requester_sn:[" + this.requester_sn + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.mac_value) && this.mac_value.length() > 20) {
            super.setMessage("该请求参数mac_value:[" + this.mac_value + "]超过规定最大长度（20位）！");
            return false;
        }
		return true;
	}

}
