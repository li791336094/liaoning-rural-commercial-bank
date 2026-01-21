package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.bean;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SymKeyJsonRes {

	@JsonProperty("Status")
	private String status;

	@JsonProperty("ErrorCode")
	private int errorCode;

	@JsonProperty("Msg")
	private String msg;

	@JsonProperty("IV")
	private String iv;

	@JsonProperty("EnvelopKey")
	private String envelopKey;

	@JsonProperty("SymKeyAndID")
	private List<SymKey> symKeySet;
	
	public SymKeyJsonRes() {
		symKeySet = new ArrayList<SymKey>();
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getIv() {
		return iv;
	}

	public void setIv(String iv) {
		this.iv = iv;
	}

	public String getEnvelopKey() {
		return envelopKey;
	}

	public void setEnvelopKey(String envelopKey) {
		this.envelopKey = envelopKey;
	}

	public List<SymKey> getSymKeySet() {
		return symKeySet;
	}

	public void setSymKeySet(List<SymKey> symKeySet) {
		this.symKeySet = symKeySet;
	}

}
