package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000201ListdataRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000201-理财产品列表查询V1.8.xlsx
 */
public class MshopDockEsbWMSP053000201RespEntity extends MshopDockEsbWMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 列表个数 */
    private String COUNTNUM = null;

    /** 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--循环体--应答--实体 */
    private List<MshopDockEsbWMSP053000201ListdataRespEntity> lstMshopDockEsbWMSP053000201ListdataRespEntity = new ArrayList<MshopDockEsbWMSP053000201ListdataRespEntity>();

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
	 * @return 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--循环体--应答--实体
	 */
	public List<MshopDockEsbWMSP053000201ListdataRespEntity> getLstMshopDockEsbWMSP053000201ListdataRespEntity() {
		return this.lstMshopDockEsbWMSP053000201ListdataRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbWMSP053000201ListdataRespEntity(List<MshopDockEsbWMSP053000201ListdataRespEntity> lstMshopDockEsbWMSP053000201ListdataRespEntity) {
		this.lstMshopDockEsbWMSP053000201ListdataRespEntity = lstMshopDockEsbWMSP053000201ListdataRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSP053000201RespEntityMap() {

		Map<String, Object> mshopDockEsbWMSP053000201RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000201RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMSP053000201RespEntityMapAppHead = super.getMshopDockEsbWMSCommonRespEntityMap();
        if (mshopDockEsbWMSP053000201RespEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000201RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000201RespEntityMapAppHead.size() > 0) {
            mshopDockEsbWMSP053000201RespEntityMapBody.put("AppHead", mshopDockEsbWMSP053000201RespEntityMapAppHead);
        }
        // 列表个数
        mshopDockEsbWMSP053000201RespEntityMapBody.put("COUNTNUM", this.COUNTNUM);
        // 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbWMSP053000201ListdataRespEntity) && this.lstMshopDockEsbWMSP053000201ListdataRespEntity.size() > 0) {
            List<Map<String, Object>> listdata = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbWMSP053000201ListdataRespEntity mshopDockEsbWMSP053000201ListdataRespEntity : this.lstMshopDockEsbWMSP053000201ListdataRespEntity) {
                listdata.add(mshopDockEsbWMSP053000201ListdataRespEntity.getMshopDockEsbWMSP053000201ListdataRespEntityMap());
            }
             mshopDockEsbWMSP053000201RespEntityMapBody.put("listdata", listdata);
        }
        mshopDockEsbWMSP053000201RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMSP053000201RespEntityMap.put("Body", mshopDockEsbWMSP053000201RespEntityMapBody);
		return mshopDockEsbWMSP053000201RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSP053000201RespEntityMap(Map<String, Object> mshopDockEsbWMSP053000201RespEntityMap) {

        Map<String, Object> mshopDockEsbWMSP053000201RespEntityMapHead = (Map<String, Object>) mshopDockEsbWMSP053000201RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMSP053000201RespEntityMapBody = (Map<String, Object>) mshopDockEsbWMSP053000201RespEntityMap.get("Body");
        if (mshopDockEsbWMSP053000201RespEntityMapHead != null
        		&& !mshopDockEsbWMSP053000201RespEntityMapHead.isEmpty()
        		&& mshopDockEsbWMSP053000201RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMSP053000201RespEntityMapHead);
        }
        if (mshopDockEsbWMSP053000201RespEntityMapBody == null
        		|| mshopDockEsbWMSP053000201RespEntityMapBody.isEmpty()
        		|| mshopDockEsbWMSP053000201RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMSP053000201RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMSP053000201RespEntityMapBody.get("AppHead");
        if (mshopDockEsbWMSP053000201RespEntityMapAppHead != null
        		&& !mshopDockEsbWMSP053000201RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMSP053000201RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMSCommonRespEntityMap(mshopDockEsbWMSP053000201RespEntityMapAppHead);
        }
        // 列表个数
        this.COUNTNUM = (String) mshopDockEsbWMSP053000201RespEntityMapBody.get("COUNTNUM");
        // 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbWMSP053000201RespEntityMapBody.get("listdata"))) {
            List<Map<String, Object>> listdata = (List<Map<String, Object>>) mshopDockEsbWMSP053000201RespEntityMapBody.get("listdata");
            List<MshopDockEsbWMSP053000201ListdataRespEntity> lstMshopDockEsbWMSP053000201ListdataRespEntity = new ArrayList<MshopDockEsbWMSP053000201ListdataRespEntity>();
            for (Map<String, Object> lstMshopDockEsbWMSP053000201ListdataRespEntityMap: listdata) {
                MshopDockEsbWMSP053000201ListdataRespEntity mshopDockEsbWMSP053000201ListdataRespEntity = new MshopDockEsbWMSP053000201ListdataRespEntity();
                mshopDockEsbWMSP053000201ListdataRespEntity.setMshopDockEsbWMSP053000201ListdataRespEntityMap(lstMshopDockEsbWMSP053000201ListdataRespEntityMap);
                lstMshopDockEsbWMSP053000201ListdataRespEntity.add(mshopDockEsbWMSP053000201ListdataRespEntity);
            }
            this.lstMshopDockEsbWMSP053000201ListdataRespEntity = lstMshopDockEsbWMSP053000201ListdataRespEntity;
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
