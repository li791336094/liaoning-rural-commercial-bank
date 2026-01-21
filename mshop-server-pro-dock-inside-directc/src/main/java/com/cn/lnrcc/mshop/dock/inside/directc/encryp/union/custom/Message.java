package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.custom;

public class Message {
	
	private String msg;

	private String iv;
	
	private int digest_alg;

	private int padding_mode;
	
	public int getPadding_mode() {
		return padding_mode;
	}


	public void setPadding_mode(int padding_mode) {
		this.padding_mode = padding_mode;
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

	public int getDigest_alg() {
		return digest_alg;
	}

	public void setDigest_alg(int digest_alg) {
		this.digest_alg = digest_alg;
	}

}
