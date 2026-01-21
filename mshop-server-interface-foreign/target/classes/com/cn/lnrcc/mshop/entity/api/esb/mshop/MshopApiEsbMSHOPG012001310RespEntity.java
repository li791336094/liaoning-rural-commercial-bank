package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--页面跳转地址获取--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001310-页面跳转地址获取V1.0.xlsx
 */
public class MshopApiEsbMSHOPG012001310RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 地址 */
    private String addr = null;

	/**
	 * @return 地址
	 */
	public String getAddr() {
		return this.addr;
	}

	/**
	 * @param 地址
	 */
	public void setAddr(String addr) {
		this.addr = addr;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001310RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001310RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001310RespEntityMap(mshopApiEsbMSHOPG012001310RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001310RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001310RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001310RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001310RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001310RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001310RespEntityMapAppHead);
        }
        // 地址
        mshopApiEsbMSHOPG012001310RespEntityMapBody.put("addr", this.addr);
        mshopApiEsbMSHOPG012001310RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001310RespEntityMap.put("Body", mshopApiEsbMSHOPG012001310RespEntityMapBody);
		return mshopApiEsbMSHOPG012001310RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001310RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPG012001310RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001310RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001310RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001310RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001310RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001310RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001310RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001310RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001310RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001310RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001310RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001310RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001310RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001310RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001310RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001310RespEntityMapAppHead);
        }
        // 地址
        this.addr = (String) mshopApiEsbMSHOPG012001310RespEntityMapBody.get("addr");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001310RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001310RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001310RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001310RespEntityMapBody.get(super.getRespMsg()));
        // 地址
        this.addr = (String) mshopApiEsbMSHOPG012001310RespEntityMapBody.get("addr");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.addr)) {
            super.setMessage("该请求参数addr为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.addr) && this.addr.length() > 500) {
            super.setMessage("该请求参数addr:[" + this.addr + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
