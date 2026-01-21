package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002BookRespEntity;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--信息结构列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-M012001002-通用OCR识别V1.2.xlsx
 */
public class MshopDockEsbOSTPM012001002FlagsRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--key-value结构列表--应答--实体 */
    private MshopDockEsbOSTPM012001002BookRespEntity mshopDockEsbOSTPM012001002BookRespEntity = new MshopDockEsbOSTPM012001002BookRespEntity();

	/**
	 * @return 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--key-value结构列表--应答--实体
	 */
	public MshopDockEsbOSTPM012001002BookRespEntity getMshopDockEsbOSTPM012001002BookRespEntity() {
		return this.mshopDockEsbOSTPM012001002BookRespEntity;
	}

	/**
	 * @param 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--key-value结构列表--应答--实体
	 */
	public void setMshopDockEsbOSTPM012001002BookRespEntity(MshopDockEsbOSTPM012001002BookRespEntity mshopDockEsbOSTPM012001002BookRespEntity) {
		this.mshopDockEsbOSTPM012001002BookRespEntity = mshopDockEsbOSTPM012001002BookRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPM012001002FlagsRespEntityMap() {

		Map<String, Object> mshopDockEsbOSTPM012001002FlagsRespEntityMap = new HashMap<String, Object>();
        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--key-value结构列表--应答--实体
        mshopDockEsbOSTPM012001002FlagsRespEntityMap.put("book", this.mshopDockEsbOSTPM012001002BookRespEntity.getMshopDockEsbOSTPM012001002BookRespEntityMap());
		return mshopDockEsbOSTPM012001002FlagsRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002FlagsRespEntityMap(Map<String, Object> mshopDockEsbOSTPM012001002FlagsRespEntityMap) {

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--key-value结构列表--应答--实体
        MshopDockEsbOSTPM012001002BookRespEntity mshopDockEsbOSTPM012001002BookRespEntity = new MshopDockEsbOSTPM012001002BookRespEntity();
        mshopDockEsbOSTPM012001002BookRespEntity.setMshopDockEsbOSTPM012001002BookRespEntityMap((Map<String, Object>) mshopDockEsbOSTPM012001002FlagsRespEntityMap.get("book"));
        this.mshopDockEsbOSTPM012001002BookRespEntity = mshopDockEsbOSTPM012001002BookRespEntity;
	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002FlagsRespEntity(MshopDockEsbOSTPM012001002FlagsRespEntity mshopDockEsbOSTPM012001002FlagsRespEntity) {

        // 金信微金融--对接层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--key-value结构列表--应答--实体
        this.mshopDockEsbOSTPM012001002BookRespEntity = mshopDockEsbOSTPM012001002FlagsRespEntity.getMshopDockEsbOSTPM012001002BookRespEntity();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.mshopDockEsbOSTPM012001002BookRespEntity)) {
            super.setMessage("该请求参数mshopDockEsbOSTPM012001002BookRespEntity为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		return true;
	}

}
