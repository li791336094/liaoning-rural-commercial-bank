package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000203ListdataRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000203-理财产品净值查询V1.0.xlsx
 */
public class MshopDockEsbWMSP053000203RespEntity extends MshopDockEsbWMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 列表个数 */
    private String COUNTNUM = null;

    /** 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--循环体--应答--实体 */
    private List<MshopDockEsbWMSP053000203ListdataRespEntity> lstMshopDockEsbWMSP053000203ListdataRespEntity = new ArrayList<MshopDockEsbWMSP053000203ListdataRespEntity>();

	/**
	 * @return 列表个数
	 */
	public String getCOUNTNUM() {
		return this.COUNTNUM;
	}

	/**
	 * @param 列表个数
	 */
	public void setCOUNTNUM(String COUNTNUM) {
		this.COUNTNUM = COUNTNUM;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--循环体--应答--实体
	 */
	public List<MshopDockEsbWMSP053000203ListdataRespEntity> getLstMshopDockEsbWMSP053000203ListdataRespEntity() {
		return this.lstMshopDockEsbWMSP053000203ListdataRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbWMSP053000203ListdataRespEntity(List<MshopDockEsbWMSP053000203ListdataRespEntity> lstMshopDockEsbWMSP053000203ListdataRespEntity) {
		this.lstMshopDockEsbWMSP053000203ListdataRespEntity = lstMshopDockEsbWMSP053000203ListdataRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000203RespEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000203RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000203RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000203RespEntityMapAppHead = super.getMshopDockEsbWMSCommonRespEntityMap();
        if (mshopDockEsbWMSP053000203RespEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000203RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000203RespEntityMapAppHead.size() > 0) {
            mshopDockEsbWMSP053000203RespEntityMapBody.put("AppHead", mshopDockEsbWMSP053000203RespEntityMapAppHead);
        }
        // 列表个数
        mshopDockEsbWMSP053000203RespEntityMapBody.put("COUNTNUM", this.COUNTNUM);
        // 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbWMSP053000203ListdataRespEntity) && this.lstMshopDockEsbWMSP053000203ListdataRespEntity.size() > 0) {
            List<Map<String, Object>> listdata = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbWMSP053000203ListdataRespEntity mshopDockEsbWMSP053000203ListdataRespEntity : this.lstMshopDockEsbWMSP053000203ListdataRespEntity) {
                listdata.add(mshopDockEsbWMSP053000203ListdataRespEntity.getMshopDockEsbWMSP053000203ListdataRespEntityMap());
            }
             mshopDockEsbWMSP053000203RespEntityMapBody.put("listdata", listdata);
        }
        mshopDockEsbWMSP053000203RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMSP053000203RespEntityMap.put("Body", mshopDockEsbWMSP053000203RespEntityMapBody);
		return mshopDockEsbWMSP053000203RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000203RespEntityMap(Map<String, Object> mshopDockEsbWMSP053000203RespEntityMap) {

        Map<String, Object> mshopDockEsbWMSP053000203RespEntityMapHead = (Map<String, Object>) mshopDockEsbWMSP053000203RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMSP053000203RespEntityMapBody = (Map<String, Object>) mshopDockEsbWMSP053000203RespEntityMap.get("Body");
        if (mshopDockEsbWMSP053000203RespEntityMapHead != null
        		&& !mshopDockEsbWMSP053000203RespEntityMapHead.isEmpty()
        		&& mshopDockEsbWMSP053000203RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMSP053000203RespEntityMapHead);
        }
        if (mshopDockEsbWMSP053000203RespEntityMapBody == null
        		|| mshopDockEsbWMSP053000203RespEntityMapBody.isEmpty()
        		|| mshopDockEsbWMSP053000203RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMSP053000203RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMSP053000203RespEntityMapBody.get("AppHead");
        if (mshopDockEsbWMSP053000203RespEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000203RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000203RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMSCommonRespEntityMap(mshopDockEsbWMSP053000203RespEntityMapAppHead);
        }
        // 列表个数
        this.COUNTNUM = (String) mshopDockEsbWMSP053000203RespEntityMapBody.get("COUNTNUM");
        // 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbWMSP053000203RespEntityMapBody.get("listdata"))) {
            List<Map<String, Object>> listdata = (List<Map<String, Object>>) mshopDockEsbWMSP053000203RespEntityMapBody.get("listdata");
            List<MshopDockEsbWMSP053000203ListdataRespEntity> lstMshopDockEsbWMSP053000203ListdataRespEntity = new ArrayList<MshopDockEsbWMSP053000203ListdataRespEntity>();
            for (Map<String, Object> lstMshopDockEsbWMSP053000203ListdataRespEntityMap: listdata) {
                MshopDockEsbWMSP053000203ListdataRespEntity mshopDockEsbWMSP053000203ListdataRespEntity = new MshopDockEsbWMSP053000203ListdataRespEntity();
                mshopDockEsbWMSP053000203ListdataRespEntity.setMshopDockEsbWMSP053000203ListdataRespEntityMap(lstMshopDockEsbWMSP053000203ListdataRespEntityMap);
                lstMshopDockEsbWMSP053000203ListdataRespEntity.add(mshopDockEsbWMSP053000203ListdataRespEntity);
            }
            this.lstMshopDockEsbWMSP053000203ListdataRespEntity = lstMshopDockEsbWMSP053000203ListdataRespEntity;
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.COUNTNUM)) {
            super.setMessage("该请求参数COUNTNUM为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.COUNTNUM) && this.COUNTNUM.length() > 6) {
            super.setMessage("该请求参数COUNTNUM:[" + this.COUNTNUM + "]超过规定最大长度（6位）！");
            return false;
        }
		return true;
	}

}
