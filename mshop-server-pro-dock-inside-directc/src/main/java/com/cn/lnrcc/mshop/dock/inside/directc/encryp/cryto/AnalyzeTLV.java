package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.body;

public class AnalyzeTLV {

	public static <T> String setBeanToTLVStr(head h , body b) throws Exception {
		List<String> headList= getBeanValue(h);
		List<String> bodyList= getBeanValue(b);
		String message = "V0012"+UnionUtil.numToString(headList.size(), 2)
				+"04head"+UnionUtil.numToString(bodyList.size(), 2)+"04body";
		for(int i=0;i<headList.size();i++){
			message+=headList.get(i);
		}
		for(int i=0;i<bodyList.size();i++){
			message+=bodyList.get(i);
		}
		return message;
	}
	/**
	 * 锟斤拷bean锟叫碉拷value锟斤拷值锟斤拷tlv锟斤拷式锟斤拷去
	 * @param o
	 * @return
	 * @throws ClassNotFoundException
	 * @throws SecurityException
	 * @throws NoSuchMethodException
	 * @throws IllegalArgumentException
	 * @throws IllegalAccessException
	 * @throws InvocationTargetException
	 * @throws UnsupportedEncodingException
	 */
	private static List<String> getBeanValue(Object o) throws ClassNotFoundException, SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException, UnsupportedEncodingException{
		List<String> tlv= new ArrayList<String>();
		Class<?> cls=Class.forName(o.getClass().getName());//通锟斤拷锟斤拷锟斤拷锟狡凤拷锟斤拷锟斤拷            
		Field[] fields=cls.getDeclaredFields();//锟斤拷锟斤拷锟接︼拷锟斤拷锟斤拷锟斤拷锟�          
		for(Field f:fields){
			 String name = f.getName(); // 锟斤拷取锟斤拷锟皆碉拷锟斤拷锟斤拷
             String nameOfCase = name.substring(0, 1).toUpperCase() + name.substring(1); // 锟斤拷锟斤拷锟皆碉拷锟斤拷锟街凤拷锟叫达拷锟斤拷锟斤拷愎癸拷锟絞et锟斤拷set锟斤拷锟斤拷
             String type = f.getGenericType().toString(); // 锟斤拷取锟斤拷锟皆碉拷锟斤拷锟斤拷
             if (type.equals("class java.lang.String")) { // 锟斤拷锟絫ype锟斤拷锟斤拷锟斤拷锟酵ｏ拷锟斤拷前锟斤拷锟�"class "锟斤拷锟斤拷锟斤拷锟斤拷锟斤拷锟�
                 Method m = cls.getMethod("get" + nameOfCase);
                 String value = (String) m.invoke(o); // 锟斤拷锟斤拷getter锟斤拷锟斤拷锟斤拷取锟斤拷锟斤拷值
                 if (value != null) {
                	 tlv.add(UnionUtil.numToString(name.length(), 2)+name+UnionUtil.numToString(value.getBytes("GBK").length, 4)+value);
                 }
             }
		}
		return tlv;
	}
	public static union getBeanToTLVStr(byte[] msg) throws Exception{
		String tlvHeadMessage=new String(msg,"GBK").substring(4,21);
		Map<String,String> headMap= new HashMap<String,String>();
		Map<String,String> bodyMap= new HashMap<String,String>();
		int num=Integer.parseInt(tlvHeadMessage.substring(0,1));//head锟斤拷body锟侥革拷锟斤拷
		int headNum=Integer.parseInt(tlvHeadMessage.substring(1,3));//head锟斤拷母锟斤拷锟�
		//int bodyNum=Integer.parseInt(tlvHeadMessage.substring(8,10));
		int position =0;
		if(num==1){
			position=13;
		}else{
			position=21;
		}
		int headFlag=0;
		while(position!=msg.length){
			int keyLength=getKeyLength(msg, position);
			String key=getKey(msg, position, keyLength);
			position+=(keyLength+2);
			int valueLength=getValueLength(msg, position);
			String value=getValue(msg, position, valueLength);
			position+=(valueLength+4);
			if(headFlag<headNum){
				headMap.put(key, value);
				headFlag++;
			}else{
				bodyMap.put(key, value);
			}
		}
		union u = new union();
		head h=(head)setBeanValue(new head(), headMap);
		body b=(body)setBeanValue(new body(), bodyMap);
		u.setBody(b);
		u.setHead(h);
		return u;
	}
	/**
	 * 锟斤拷map锟叫碉拷锟斤拷莞锟街碉拷锟绞碉拷锟斤拷锟�
	 * @param o
	 * @param map
	 * @return
	 * @throws Exception
	 */
	private static Object setBeanValue(Object o,Map<String,String> map) throws Exception{
		Class<?> cls=Class.forName(o.getClass().getName());//通锟斤拷锟斤拷锟斤拷锟狡凤拷锟斤拷锟斤拷
        for(String str:map.keySet()){
        	 String nameOfCase = str.substring(0, 1).toUpperCase() + str.substring(1); // 锟斤拷锟斤拷锟皆碉拷锟斤拷锟街凤拷锟叫达拷锟斤拷锟斤拷愎癸拷锟絞et锟斤拷set锟斤拷锟斤拷
        	 Method m = cls.getMethod("set" + nameOfCase,String.class);
        	 m.invoke(o,map.get(str)); // 锟斤拷锟斤拷getter锟斤拷锟斤拷锟斤拷取锟斤拷锟斤拷值
		}
		return o;
	}
	/**
	 * 锟矫碉拷TLV锟斤拷key锟侥筹拷锟斤拷
	 * @param msg
	 * @param position
	 * @return
	 * @throws UnsupportedEncodingException
	 */
    private static int getKeyLength(byte[] msg,int position) throws UnsupportedEncodingException{
    	byte[] b=UnionUtil.subBytes(msg, position, position+2);
    	String s= new String(b,"GBK");
    	int length=Integer.parseInt(s);
    	return length;
    }
    /**
     * 锟矫碉拷TLV锟斤拷key
     * @param msg
     * @param position
     * @param length
     * @return
     * @throws UnsupportedEncodingException
     */
    private static String getKey(byte[] msg,int position,int length) throws UnsupportedEncodingException{
    	byte[] b=UnionUtil.subBytes(msg, position+2, position+2+length);
    	String s= new String(b,"GBK");
    	return s;
    }
    /**
     * 锟矫碉拷TLV锟斤拷value锟侥筹拷锟斤拷
     * @param msg
     * @param position
     * @return
     * @throws UnsupportedEncodingException
     */
    private static int getValueLength(byte[] msg,int position) throws UnsupportedEncodingException{
    	byte[] b=UnionUtil.subBytes(msg, position, position+4);
    	String s= new String(b,"GBK");
    	int length=Integer.parseInt(s);
    	return length;
    }
    /**
     * 锟矫碉拷TLV锟斤拷value
     * @param msg
     * @param position
     * @param length
     * @return
     * @throws UnsupportedEncodingException
     */
    private static String getValue(byte[] msg,int position,int length) throws UnsupportedEncodingException{
    	byte[] b=UnionUtil.subBytes(msg, position+4, position+4+length);
    	String s= new String(b,"GBK");
    	return s;
    }
    
}
