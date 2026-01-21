package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.service;

public class KMSException extends Exception{
	public KMSException() {
		super();
	}
	
	public KMSException(String message) {
		super(message);
	}
	
	public KMSException(int errorCode, String message) {
		super("errorCode: " + errorCode + "; errorMark: " + message);
	}
}
