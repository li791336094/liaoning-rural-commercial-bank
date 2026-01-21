package com.cn.lnrcc.mshop.dock.esb.entity.nacs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统系统报文头--通用--应答--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbNACSCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 当前记录号 */
    private String CURRENT_NUM = null;

    /** 总笔数 */
    private String TOTAL_ROWS = null;

    /** 文件路径 */
    private String FILE_PATH = null;

	/**
	 * @return 当前记录号
	 */
	public String getCURRENT_NUM() {
		return this.CURRENT_NUM;
	}

	/**
	 * @param 当前记录号
	 */
	public void setCURRENT_NUM(String CURRENT_NUM) {
		this.CURRENT_NUM = CURRENT_NUM;
	}

	/**
	 * @return 总笔数
	 */
	public String getTOTAL_ROWS() {
		return this.TOTAL_ROWS;
	}

	/**
	 * @param 总笔数
	 */
	public void setTOTAL_ROWS(String TOTAL_ROWS) {
		this.TOTAL_ROWS = TOTAL_ROWS;
	}

	/**
	 * @return 文件路径
	 */
	public String getFILE_PATH() {
		return this.FILE_PATH;
	}

	/**
	 * @param 文件路径
	 */
	public void setFILE_PATH(String FILE_PATH) {
		this.FILE_PATH = FILE_PATH;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbNACSCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbNACSCommonRespEntityMap = new HashMap<String, Object>();
        // 当前记录号
        if (super.isNotEmpty(this.CURRENT_NUM)) {
            mshopDockEsbNACSCommonRespEntityMap.put("CURRENT_NUM", this.CURRENT_NUM);
        }
        // 总笔数
        if (super.isNotEmpty(this.TOTAL_ROWS)) {
            mshopDockEsbNACSCommonRespEntityMap.put("TOTAL_ROWS", this.TOTAL_ROWS);
        }
        // 文件路径
        if (super.isNotEmpty(this.FILE_PATH)) {
            mshopDockEsbNACSCommonRespEntityMap.put("FILE_PATH", this.FILE_PATH);
        }
		return mshopDockEsbNACSCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbNACSCommonRespEntityMap(Map<String, Object> mshopDockEsbNACSCommonRespEntityMap) {

        // 当前记录号
        if (super.isNotEmpty(mshopDockEsbNACSCommonRespEntityMap.get("CURRENT_NUM"))) {
            this.CURRENT_NUM = (String) mshopDockEsbNACSCommonRespEntityMap.get("CURRENT_NUM");
        }

        // 总笔数
        if (super.isNotEmpty(mshopDockEsbNACSCommonRespEntityMap.get("TOTAL_ROWS"))) {
            this.TOTAL_ROWS = (String) mshopDockEsbNACSCommonRespEntityMap.get("TOTAL_ROWS");
        }

        // 文件路径
        if (super.isNotEmpty(mshopDockEsbNACSCommonRespEntityMap.get("FILE_PATH"))) {
            this.FILE_PATH = (String) mshopDockEsbNACSCommonRespEntityMap.get("FILE_PATH");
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
        if (super.isNotEmpty(this.CURRENT_NUM) && this.CURRENT_NUM.length() > 12) {
            super.setMessage("该请求参数CURRENT_NUM:[" + this.CURRENT_NUM + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.TOTAL_ROWS) && this.TOTAL_ROWS.length() > 12) {
            super.setMessage("该请求参数TOTAL_ROWS:[" + this.TOTAL_ROWS + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.FILE_PATH) && this.FILE_PATH.length() > 512) {
            super.setMessage("该请求参数FILE_PATH:[" + this.FILE_PATH + "]超过规定最大长度（512位）！");
            return false;
        }
		return true;
	}

}
