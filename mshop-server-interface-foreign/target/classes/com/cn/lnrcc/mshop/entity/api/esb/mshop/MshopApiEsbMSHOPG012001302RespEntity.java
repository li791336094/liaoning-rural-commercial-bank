package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码获取--应答--实体
 * @author 
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001302-营销二维码获取V1.2.xlsx
 */
public class MshopApiEsbMSHOPG012001302RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 图片名称 */
    private String imgName = null;

    /** 图片格式 */
    private String imgFormat = null;

    /** 图片数据 */
    private String imgData = null;

    /** 图片信息 */
    private String imgInfo = null;

	/**
	 * @return 图片名称
	 */
	public String getImgName() {
		return this.imgName;
	}

	/**
	 * @param 图片名称
	 */
	public void setImgName(String imgName) {
		this.imgName = imgName;
	}

	/**
	 * @return 图片格式
	 */
	public String getImgFormat() {
		return this.imgFormat;
	}

	/**
	 * @param 图片格式
	 */
	public void setImgFormat(String imgFormat) {
		this.imgFormat = imgFormat;
	}

	/**
	 * @return 图片数据
	 */
	public String getImgData() {
		return this.imgData;
	}

	/**
	 * @param 图片数据
	 */
	public void setImgData(String imgData) {
		this.imgData = imgData;
	}

	/**
	 * @return 图片信息
	 */
	public String getImgInfo() {
		return this.imgInfo;
	}

	/**
	 * @param 图片信息
	 */
	public void setImgInfo(String imgInfo) {
		this.imgInfo = imgInfo;
	}

	/**
	 * @实例化接口
	 * @param mshopApiEsbMSHOPG012001302RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPG012001302RespEntity(Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPG012001302RespEntityMap(mshopApiEsbMSHOPG012001302RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001302RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001302RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001302RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001302RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001302RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001302RespEntityMapAppHead);
        }
        // 图片名称
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgName", this.imgName);
        // 图片格式
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgFormat", this.imgFormat);
        // 图片数据
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgData", this.imgData);
        // 图片信息
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgInfo", this.imgInfo);
        mshopApiEsbMSHOPG012001302RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPG012001302RespEntityMap.put("Body", mshopApiEsbMSHOPG012001302RespEntityMapBody);
		return mshopApiEsbMSHOPG012001302RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPG012001302RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPG012001302RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPG012001302RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001302RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPG012001302RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPG012001302RespEntityMapAppHead);
        }
        // 图片名称
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgName", this.imgName);
        // 图片格式
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgFormat", this.imgFormat);
        // 图片数据
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgData", this.imgData);
        // 图片信息
        mshopApiEsbMSHOPG012001302RespEntityMapBody.put("imgInfo", this.imgInfo);
		return mshopApiEsbMSHOPG012001302RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001302RespEntityMap(Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPG012001302RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPG012001302RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPG012001302RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPG012001302RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPG012001302RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPG012001302RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPG012001302RespEntityMapBody == null
        		|| mshopApiEsbMSHOPG012001302RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPG012001302RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPG012001302RespEntityMapAppHead != null) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPG012001302RespEntityMapAppHead);
        }
        // 图片名称
        this.imgName = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgName");
        // 图片格式
        this.imgFormat = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgFormat");
        // 图片数据
        this.imgData = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgData");
        // 图片信息
        this.imgInfo = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgInfo");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPG012001302RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPG012001302RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get(super.getRespMsg()));
        // 图片名称
        this.imgName = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgName");
        // 图片格式
        this.imgFormat = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgFormat");
        // 图片数据
        this.imgData = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgData");
        // 图片信息
        this.imgInfo = (String) mshopApiEsbMSHOPG012001302RespEntityMapBody.get("imgInfo");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.imgName)) {
            super.setMessage("该请求参数imgName为空！");
            return false;
        }
        if (super.isEmpty(this.imgFormat)) {
            super.setMessage("该请求参数imgFormat为空！");
            return false;
        }
        if (super.isEmpty(this.imgData)) {
            super.setMessage("该请求参数imgData为空！");
            return false;
        }
        if (super.isEmpty(this.imgInfo)) {
            super.setMessage("该请求参数imgInfo为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.imgName) && this.imgName.length() > 50) {
            super.setMessage("该请求参数imgName:[" + this.imgName + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.imgFormat) && this.imgFormat.length() > 10) {
            super.setMessage("该请求参数imgFormat:[" + this.imgFormat + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.imgData) && this.imgData.length() > 102400) {
            super.setMessage("该请求参数imgData:[" + this.imgData + "]超过规定最大长度（102400位）！");
            return false;
        }
        if (super.isNotEmpty(this.imgInfo) && this.imgInfo.length() > 512) {
            super.setMessage("该请求参数imgInfo:[" + this.imgInfo + "]超过规定最大长度（512位）！");
            return false;
        }
		return true;
	}

}
