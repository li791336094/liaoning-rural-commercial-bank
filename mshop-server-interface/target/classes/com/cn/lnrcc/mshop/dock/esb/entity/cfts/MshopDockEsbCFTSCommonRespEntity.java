package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅系统报文头--通用--应答--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbCFTSCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbCFTSCommonRespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbCFTSCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSCommonRespEntityMap(Map<String, Object> mshopDockEsbCFTSCommonRespEntityMap) {

	}

}
