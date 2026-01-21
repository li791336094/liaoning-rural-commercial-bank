package com.cn.lnrcc.mshop.dock.inside.directc.ylsj;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class YlsjXmlReqUtil {
    public static String mapToXml(Map<String, Object> map) throws Exception {
        //参数判空
        if (map == null || map.isEmpty()) {
            return "请求参数为空";
        }
        Map heads = (Map) map.get("Head");
        Map bodys = (Map) map.get("Body");
        String req = "";
        req = req + "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>" + "<Message>";
        req = req + getHeadXml(heads);
        req = req + getBodyXml(bodys) + "</Message>";

        String a = "00000000";
        String lengthStr = Integer.toString(req.length());
        int startLength = 8 - lengthStr.length();
        String substring = a.substring(0, startLength);
        req = substring + lengthStr + req;
        return req;
    }

    private static String getHeadXml(Map<String, Object> heads) {

        //参数判空
        if (heads == null || heads.isEmpty()) {
            return "请求头参数为空";
        }

        String req = "<Head>";
        for (Map.Entry<String, Object> entry : heads.entrySet()) {
            String key = entry.getKey();
            String value = (String) entry.getValue();
            req += "<" + key + ">" + value + "</" + key + ">";
        }
        req = req + "</Head>";
        return req;
    }

    private static String getBodyXml(Map<String, Object> bodys) {
        //参数判空
        if (bodys == null || bodys.isEmpty()) {
            return "请求题参数为空";
        }

        String req = "<Body>";
        for (Map.Entry<String, Object> entry : bodys.entrySet()) {
            String key = entry.getKey();
            String value = (String) entry.getValue();
            req += "<" + key + ">" + value + "</" + key + ">";
        }
        req = req + "</Body>";
        return req;
    }

    public static Map<String, Object> xmlToMap(String strXML, String encode) throws Exception {
        try {
            Map<String, Object> data = new HashMap();
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            InputStream stream = new ByteArrayInputStream(strXML.getBytes(encode));
            org.w3c.dom.Document doc = documentBuilder.parse(stream);
            doc.getDocumentElement().normalize();
            NodeList nodeList = doc.getDocumentElement().getChildNodes();
            System.out.println("节点字列表长度" + nodeList.getLength());
            for (int idx = 0; idx < nodeList.getLength(); ++idx) {
                Node node = nodeList.item(idx);
                if (node.getNodeType() == 1) {
                    data = nodeToMap((Map) data, node);
                }
            }

            try {
                stream.close();
                System.out.println("金信微金融流关闭");
            } catch (Exception var10) {
            }

            return (Map) data;
        } catch (Exception var11) {
            throw var11;
        }
    }

    private static Map<String, Object> nodeToMap(Map<String, Object> data, Node node) throws Exception {
        org.w3c.dom.Element element = (org.w3c.dom.Element) node;
        if (element.getChildNodes().getLength() > 1) {
            Map<String, Object> data0 = new HashMap();

            for (int i = 0; i < element.getChildNodes().getLength(); ++i) {
                Node node0 = element.getChildNodes().item(i);
                data0 = nodeToMap((Map) data0, node0);
            }

            if (data.containsKey(element.getNodeName())) {
                List<Map<String, Object>> lst = (List) data.get(element.getNodeName());
                lst.add(data0);
                data.put(element.getNodeName(), lst);
            } else {
                List<Map<String, Object>> lst = new ArrayList();
                lst.add(data0);
                data.put(element.getNodeName(), lst);
            }
        } else {
            data.put(element.getNodeName(), element.getTextContent());
        }

        return data;
    }
}
