package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-M012001002-通用OCR识别V1.2.xlsx
 */
public class MshopDockEsbOSTPM012001002ReqEntity extends MshopDockEsbOSTPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 渠道号 */
    private String channel = null;

    /** ocr识别类型 */
    private String ocrType = null;

    /** 图片base64 */
    private String image = null;

    /** 流水号 */
    private String tradingFlowNo = null;

	/**
	 * @return 渠道号
	 */
	public String getChannel() {
		return this.channel;
	}

	/**
	 * @param 渠道号
	 */
	public void setChannel(String channel) {
		this.channel = channel;
	}

	/**
	 * @return ocr识别类型
	 */
	public String getOcrType() {
		return this.ocrType;
	}

	/**
	 * @param ocr识别类型
	 */
	public void setOcrType(String ocrType) {
		this.ocrType = ocrType;
	}

	/**
	 * @return 图片base64
	 */
	public String getImage() {
		return this.image;
	}

	/**
	 * @param 图片base64
	 */
	public void setImage(String image) {
		this.image = image;
	}

	/**
	 * @return 流水号
	 */
	public String getTradingFlowNo() {
		return this.tradingFlowNo;
	}

	/**
	 * @param 流水号
	 */
	public void setTradingFlowNo(String tradingFlowNo) {
		this.tradingFlowNo = tradingFlowNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPM012001002ReqEntityMap() {

		Map<String, Object> mshopDockEsbOSTPM012001002ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbOSTPM012001002ReqEntityMapBody = new HashMap<String, Object>();
//        Map<String, Object> mshopDockEsbOSTPM012001002ReqEntityMapAppHead = super.getMshopDockEsbOSTPCommonReqEntityMap();
//        if (mshopDockEsbOSTPM012001002ReqEntityMapAppHead != null) {
//            mshopDockEsbOSTPM012001002ReqEntityMapBody.put("AppHead", mshopDockEsbOSTPM012001002ReqEntityMapAppHead);
//        }
        // 渠道号
        mshopDockEsbOSTPM012001002ReqEntityMapBody.put("channel", this.channel);
        // ocr识别类型
        mshopDockEsbOSTPM012001002ReqEntityMapBody.put("ocrType", this.ocrType);
        // 图片base64
        mshopDockEsbOSTPM012001002ReqEntityMapBody.put("image", this.image);
        // 流水号
        if (super.isNotEmpty(this.tradingFlowNo)) {
            mshopDockEsbOSTPM012001002ReqEntityMapBody.put("tradingFlowNo", this.tradingFlowNo);
        }
		Map<String, Object> map = super.getMshopDockEsbCommonEntityMap();
		map.put("ReqFl", "");

        mshopDockEsbOSTPM012001002ReqEntityMap.put("Head", map);
        mshopDockEsbOSTPM012001002ReqEntityMap.put("Body", mshopDockEsbOSTPM012001002ReqEntityMapBody);
		return mshopDockEsbOSTPM012001002ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002ReqEntityMap(Map<String, Object> mshopDockEsbOSTPM012001002ReqEntityMap) {

        Map<String, Object> mshopDockEsbOSTPM012001002ReqEntityMapHead = (Map<String, Object>) mshopDockEsbOSTPM012001002ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbOSTPM012001002ReqEntityMapBody = (Map<String, Object>) mshopDockEsbOSTPM012001002ReqEntityMap.get("Body");
        if (mshopDockEsbOSTPM012001002ReqEntityMapHead != null
        		&& !mshopDockEsbOSTPM012001002ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbOSTPM012001002ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbOSTPM012001002ReqEntityMapHead);
        }
        if (mshopDockEsbOSTPM012001002ReqEntityMapBody == null
        		|| mshopDockEsbOSTPM012001002ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbOSTPM012001002ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbOSTPM012001002ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbOSTPM012001002ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbOSTPM012001002ReqEntityMapAppHead != null) {
            super.setMshopDockEsbOSTPCommonReqEntityMap(mshopDockEsbOSTPM012001002ReqEntityMapAppHead);
        }
        // 渠道号
        this.channel = (String) mshopDockEsbOSTPM012001002ReqEntityMapBody.get("channel");
        // ocr识别类型
        this.ocrType = (String) mshopDockEsbOSTPM012001002ReqEntityMapBody.get("ocrType");
        // 图片base64
        this.image = (String) mshopDockEsbOSTPM012001002ReqEntityMapBody.get("image");
        // 流水号
        if (super.isNotEmpty(mshopDockEsbOSTPM012001002ReqEntityMapBody.get("tradingFlowNo"))) {
            this.tradingFlowNo = (String) mshopDockEsbOSTPM012001002ReqEntityMapBody.get("tradingFlowNo");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.channel)) {
            super.setMessage("该请求参数channel为空！");
            return false;
        }
        if (super.isEmpty(this.ocrType)) {
            super.setMessage("该请求参数ocrType为空！");
            return false;
        }
        if (super.isEmpty(this.image)) {
            super.setMessage("该请求参数image为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.channel) && this.channel.length() > 32) {
            super.setMessage("该请求参数channel:[" + this.channel + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ocrType) && this.ocrType.length() > 32) {
            super.setMessage("该请求参数ocrType:[" + this.ocrType + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.image) && this.image.length() > 2000000) {
            super.setMessage("该请求参数image:[" + this.image + "]超过规定最大长度（2000000位）！");
            return false;
        }
        if (super.isNotEmpty(this.tradingFlowNo) && this.tradingFlowNo.length() > 64) {
            super.setMessage("该请求参数tradingFlowNo:[" + this.tradingFlowNo + "]超过规定最大长度（64位）！");
            return false;
        }
		return true;
	}

}
