package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.pdfsign;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.custom.UnionCertInfo;

public class PDFVerifyResult {
	private String fieldName;
	private long returnCode;
	private String errorMessage = "";
	private UnionCertInfo certInfo;
	 
	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public long getReturnCode() {
		return returnCode;
	}

	public void setReturnCode(long returnCode) {
		this.returnCode = returnCode;
	}
	
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	
	public String getErrorMessage() {
		return errorMessage;
	}

	public UnionCertInfo getCertInfo() {
		return certInfo;
	}

	public void setCertInfo(UnionCertInfo certInfo) {
		this.certInfo = certInfo;
	}
 
	
}
