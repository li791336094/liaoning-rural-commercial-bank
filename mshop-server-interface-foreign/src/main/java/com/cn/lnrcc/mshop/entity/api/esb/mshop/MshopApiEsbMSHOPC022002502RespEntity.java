package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--网点服务--获取实时取号二维码信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002502-获取实时取号二维码信息V1.1.xlsx
 */
public class MshopApiEsbMSHOPC022002502RespEntity extends MshopApiEsbMSHOPCommonRespEntity implements Serializable {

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
	 * @param mshopApiEsbMSHOPC022002502RespEntityMap
	 * @param respCode 应答码
	 * @param respMsg 应答内容
	 */
	public MshopApiEsbMSHOPC022002502RespEntity(Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMap, String respCode, String respMsg) {
		super.setRespCode(respCode);
		super.setRespMsg(respMsg);
		this.setMshopApiEsbMSHOPC022002502RespEntityMap(mshopApiEsbMSHOPC022002502RespEntityMap);
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC022002502RespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMapAppHead = super.getMshopApiEsbMSHOPCommonRespEntityMap();
        if (mshopApiEsbMSHOPC022002502RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002502RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002502RespEntityMapAppHead.size() > 0) {
            mshopApiEsbMSHOPC022002502RespEntityMapBody.put("AppHead", mshopApiEsbMSHOPC022002502RespEntityMapAppHead);
        }
        // 图片名称
        mshopApiEsbMSHOPC022002502RespEntityMapBody.put("imgName", this.imgName);
        // 图片格式
        mshopApiEsbMSHOPC022002502RespEntityMapBody.put("imgFormat", this.imgFormat);
        // 图片数据
        mshopApiEsbMSHOPC022002502RespEntityMapBody.put("imgData", this.imgData);
        // 图片信息
        mshopApiEsbMSHOPC022002502RespEntityMapBody.put("imgInfo", this.imgInfo);
        mshopApiEsbMSHOPC022002502RespEntityMap.put("Head", super.getMshopApiEsbCommonEntityMap());
        mshopApiEsbMSHOPC022002502RespEntityMap.put("Body", mshopApiEsbMSHOPC022002502RespEntityMapBody);
		return mshopApiEsbMSHOPC022002502RespEntityMap;

	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPC022002502RespEntityMapBody() {

		Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMapBody = new HashMap<String, Object>();
		return mshopApiEsbMSHOPC022002502RespEntityMapBody;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002502RespEntityMap(Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMap) {

        Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMapHead = (Map<String, Object>) mshopApiEsbMSHOPC022002502RespEntityMap.get("Head");
        Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMapBody = (Map<String, Object>) mshopApiEsbMSHOPC022002502RespEntityMap.get("Body");
        if (mshopApiEsbMSHOPC022002502RespEntityMapHead != null
        		&& !mshopApiEsbMSHOPC022002502RespEntityMapHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002502RespEntityMapHead.size() > 0) {
            super.setMshopApiEsbCommonEntityMap(mshopApiEsbMSHOPC022002502RespEntityMapHead);
        }
        if (mshopApiEsbMSHOPC022002502RespEntityMapBody == null
        		|| mshopApiEsbMSHOPC022002502RespEntityMapBody.isEmpty()
        		|| mshopApiEsbMSHOPC022002502RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMapAppHead = (Map<String, Object>) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("AppHead");
        if (mshopApiEsbMSHOPC022002502RespEntityMapAppHead != null
        		&& !mshopApiEsbMSHOPC022002502RespEntityMapAppHead.isEmpty()
        		&& mshopApiEsbMSHOPC022002502RespEntityMapAppHead.size() > 0) {
            super.setMshopApiEsbMSHOPCommonRespEntityMap(mshopApiEsbMSHOPC022002502RespEntityMapAppHead);
        }
        // 图片名称
        this.imgName = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgName");
        // 图片格式
        this.imgFormat = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgFormat");
        // 图片数据
        this.imgData = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgData");
        // 图片信息
        this.imgInfo = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgInfo");
	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPC022002502RespEntityMapBody(Map<String, Object> mshopApiEsbMSHOPC022002502RespEntityMapBody) {

        super.setRspCd((String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get(super.getRespCode()));
        super.setRspMsg((String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get(super.getRespMsg()));
        // 图片名称
        this.imgName = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgName");
        // 图片格式
        this.imgFormat = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgFormat");
        // 图片数据
        this.imgData = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgData");
        // 图片信息
        this.imgInfo = (String) mshopApiEsbMSHOPC022002502RespEntityMapBody.get("imgInfo");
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
