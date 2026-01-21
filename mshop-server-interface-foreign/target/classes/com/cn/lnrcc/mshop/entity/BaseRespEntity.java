package com.cn.lnrcc.mshop.entity;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseRespEntity {
	
	private static Logger logger = LoggerFactory.getLogger(BaseRespEntity.class);
	private String returnTranTime;
	private String reqSerialNO;

	private String message;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getReturnTranTime() {
		return returnTranTime;
	}

	public void setReturnTranTime(String returnTranTime) {
		this.returnTranTime = returnTranTime;
	}

	public String getReqSerialNO() {
		return reqSerialNO;
	}

	public void setReqSerialNO(String reqSerialNO) {
		this.reqSerialNO = reqSerialNO;
	}
	
	protected void setRespEntityMap(Map<String, Object> mpParam) {
		if (mpParam == null) {
			return;
		}
		if (this.isNotEmpty(mpParam.get("returnTranTime"))) {
			this.returnTranTime = objToString(mpParam.get("returnTranTime"));
		}
		if (this.isNotEmpty(mpParam.get("reqSerialNO"))) {
			this.reqSerialNO = objToString(mpParam.get("reqSerialNO"));
		}
	}
	
	protected Map<String, Object> getRespEntityMap() {
		Map<String, Object> reqEntityMap = new HashMap<String, Object>();
		if (this.isNotEmpty(this.returnTranTime)) {
			reqEntityMap.put("returnTranTime", this.returnTranTime);
		}
		if (this.isNotEmpty(this.reqSerialNO)) {
			reqEntityMap.put("reqSerialNO", this.reqSerialNO);
		}
		return reqEntityMap;
	}

	protected boolean isNotEmpty(String val) {
		if (val == null || "".equals(val)) {
			return false;
		} else {
			return true;
		}
	}
	
	protected boolean isNotEmpty(Object val) {
		if (val == null) {
			return false;
		} else {
			return true;
		}
	}
	
	protected boolean isEmpty(String val) {
		if (val == null || "".equals(val)) {
			return true;
		} else {
			return false;
		}
	}
	
	protected boolean isEmpty(Object val) {
		if (val == null) {
			return true;
		} else {
			return false;
		}
	}

	protected static String objToString(Object obj) {
		if (obj instanceof String) {
			if (obj != null) {
				return String.valueOf(obj);
			}
		} else if (obj instanceof BigDecimal) {
			if (obj != null) {
				return obj.toString();
			}
		} else if (obj instanceof Integer) {
			if (obj != null) {
				return obj.toString();
			}
		} else {
			if (obj != null) {
				return obj.toString();
			}
		}
		return "";
	}
}
