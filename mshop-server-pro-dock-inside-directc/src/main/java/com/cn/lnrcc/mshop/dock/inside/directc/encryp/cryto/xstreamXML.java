/**
 * add by linxj 20141019
 */
package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.io.InputStream;
import java.util.HashMap;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.entity.body;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;

public class xstreamXML {

	private static HashMap<String, XStream> map = new HashMap<String, XStream>();
	private static int initXmlFlag = 0;

	public String UnionCreateXML(union u) {
		String xml = "<?xml version=\"1.0\" encoding=\"GBK\"?>" + "\n";
		XStream xstream = new XStream(new DomDriver());
		xstream.alias("union", union.class);
		xstream.alias("body", body.class);
		xstream.alias("head", head.class);

		xml += xstream.toXML(u);

		return xml;
	}

	public union UnionReadXML(String xml) {
		if (xml == null) {
			return null;
		}

		XStream xstream = new XStream(new DomDriver());
		xstream.alias("union", union.class);
		xstream.alias("body", body.class);
		xstream.alias("head", head.class);

		String headBuf = "<?xml version=\"1.0\" encoding=\"GBK\"?>";
		if (xml.length() < headBuf.length())
			return null;
		String subXml = xml.substring(headBuf.length());
		union u = (union) xstream.fromXML(subXml);

		return u;
	}

	/**
	 * 每锟斤拷锟斤拷锟斤拷只锟斤拷锟�?锟斤拷一锟斤拷
	 * 
	 * @param C
	 */
	public static void registXstream(Class<?>... C) {
		if (initXmlFlag != 1) {
			XStream x = new XStream(new DomDriver());
			x.autodetectAnnotations(true);
			int i = 0;
			String key = null;
			for (Class<?> E : C) {
				String name = E.getSimpleName().toLowerCase();
				if (i == 0) {
					key = E.getName();
				}
				i++;
				x.alias(name, E);
			}
			map.put(key, x);
			initXmlFlag = 1;
		}
	}

	public static <T> T getPOJOFromStr(Class<T> t, Object msg) {
		XStream x = map.get(t.getName());
		x.autodetectAnnotations(true);
		Object o = null;
		if (msg instanceof InputStream) {
			o = x.fromXML((InputStream) msg);
		} else if (msg instanceof String) {
			try{
				o = x.fromXML(String.valueOf(msg));
			}catch(Exception e){
				return null;
			}
		} else {
			return null;
		}

		return (T) o;
	}

	public static <T> String setPOJOToStr(Class<T> t, Object body) {
		String name = t.getName();
		XStream x = map.get(name);
		x.autodetectAnnotations(true);
		String xml = "<?xml version=\"1.0\" encoding=\"GBK\"?>" + "\n";
		xml += x.toXML(body);
		return xml.replace("__", "_");
	}
}
