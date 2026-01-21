package com.cn.lnrcc.mshop.dock.esb.entity.cbs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000120-客户余额查询V1.0.xlsx
 */
public class MshopDockEsbCBSC013000120ReqEntity extends MshopDockEsbCBSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 证件号码 */
    private String zhjhaoma = null;

    /** 客户名称 */
    private String kehumich = null;

    /** 证件种类 */
    private String zhjnzlei = null;

	/**
	 * @return 证件号码
	 */
	public String getZhjhaoma() {
		return this.zhjhaoma;
	}

	/**
	 * @param 证件号码
	 */
	public void setZhjhaoma(String zhjhaoma) {
		this.zhjhaoma = zhjhaoma;
	}

	/**
	 * @return 客户名称
	 */
	public String getKehumich() {
		return this.kehumich;
	}

	/**
	 * @param 客户名称
	 */
	public void setKehumich(String kehumich) {
		this.kehumich = kehumich;
	}

	/**
	 * @return 证件种类
	 */
	public String getZhjnzlei() {
		return this.zhjnzlei;
	}

	/**
	 * @param 证件种类
	 */
	public void setZhjnzlei(String zhjnzlei) {
		this.zhjnzlei = zhjnzlei;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCBSC013000120ReqEntityMap() {

		Map<String, Object> mshopDockEsbCBSC013000120ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC013000120ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCBSC013000120ReqEntityMapAppHead = super.getMshopDockEsbCBSCommonReqEntityMap();
        if (mshopDockEsbCBSC013000120ReqEntityMapAppHead != null
        		&& !mshopDockEsbCBSC013000120ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC013000120ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbCBSC013000120ReqEntityMapBody.put("AppHead", mshopDockEsbCBSC013000120ReqEntityMapAppHead);
        }
        // 证件号码
        if (super.isNotEmpty(this.zhjhaoma)) {
            mshopDockEsbCBSC013000120ReqEntityMapBody.put("zhjhaoma", this.zhjhaoma);
        }
        // 客户名称
        if (super.isNotEmpty(this.kehumich)) {
            mshopDockEsbCBSC013000120ReqEntityMapBody.put("kehumich", this.kehumich);
        }
        // 证件种类
        if (super.isNotEmpty(this.zhjnzlei)) {
            mshopDockEsbCBSC013000120ReqEntityMapBody.put("zhjnzlei", this.zhjnzlei);
        }
        mshopDockEsbCBSC013000120ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCBSC013000120ReqEntityMap.put("Body", mshopDockEsbCBSC013000120ReqEntityMapBody);
		return mshopDockEsbCBSC013000120ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCBSC013000120ReqEntityMap(Map<String, Object> mshopDockEsbCBSC013000120ReqEntityMap) {

        Map<String, Object> mshopDockEsbCBSC013000120ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCBSC013000120ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCBSC013000120ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCBSC013000120ReqEntityMap.get("Body");
        if (mshopDockEsbCBSC013000120ReqEntityMapHead != null
        		&& !mshopDockEsbCBSC013000120ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCBSC013000120ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCBSC013000120ReqEntityMapHead);
        }
        if (mshopDockEsbCBSC013000120ReqEntityMapBody == null
        		|| mshopDockEsbCBSC013000120ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCBSC013000120ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCBSC013000120ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCBSC013000120ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCBSC013000120ReqEntityMapAppHead != null
        		&& !mshopDockEsbCBSC013000120ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbCBSC013000120ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbCBSCommonReqEntityMap(mshopDockEsbCBSC013000120ReqEntityMapAppHead);
        }
        // 证件号码
        if (super.isNotEmpty(mshopDockEsbCBSC013000120ReqEntityMapBody.get("zhjhaoma"))) {
            this.zhjhaoma = (String) mshopDockEsbCBSC013000120ReqEntityMapBody.get("zhjhaoma");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbCBSC013000120ReqEntityMapBody.get("kehumich"))) {
            this.kehumich = (String) mshopDockEsbCBSC013000120ReqEntityMapBody.get("kehumich");
        }

        // 证件种类
        if (super.isNotEmpty(mshopDockEsbCBSC013000120ReqEntityMapBody.get("zhjnzlei"))) {
            this.zhjnzlei = (String) mshopDockEsbCBSC013000120ReqEntityMapBody.get("zhjnzlei");
        }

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
        if (super.isNotEmpty(this.zhjhaoma) && this.zhjhaoma.length() > 80) {
            super.setMessage("该请求参数zhjhaoma:[" + this.zhjhaoma + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.kehumich) && this.kehumich.length() > 500) {
            super.setMessage("该请求参数kehumich:[" + this.kehumich + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.zhjnzlei) && this.zhjnzlei.length() > 6) {
            super.setMessage("该请求参数zhjnzlei:[" + this.zhjnzlei + "]超过规定最大长度（6位）！");
            return false;
        }
		return true;
	}

}
