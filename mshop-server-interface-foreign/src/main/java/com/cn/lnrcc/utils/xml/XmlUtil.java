package com.cn.lnrcc.utils.xml;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class XmlUtil {
   
   /**
    * @XML格式字符串转换为Map
    * @param strXML XML字符串
    * @return XML数据转换后的Map
    * @throws Exception
    */
   public static Map<String, String> xmlToMap(String strXML) throws Exception {
       try {
           Map<String, String> data = new HashMap<String, String>();
           DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
           DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
           InputStream stream = new ByteArrayInputStream(strXML.getBytes("UTF-8"));
           org.w3c.dom.Document doc = documentBuilder.parse(stream);
           doc.getDocumentElement().normalize();
           NodeList nodeList = doc.getDocumentElement().getChildNodes();
           for (int idx = 0; idx < nodeList.getLength(); ++idx) {
               Node node = nodeList.item(idx);
               if (node.getNodeType() == Node.ELEMENT_NODE) {
                   org.w3c.dom.Element element = (org.w3c.dom.Element) node;
                   data.put(element.getNodeName(), element.getTextContent());
               }
           }
           try {
               stream.close();
           } catch (Exception ex) {
               // do nothing
           }
           return data;
       } catch (Exception ex) {
           throw ex;
       }
   }
   
   /**
    * @XML格式字符串转换为Map
    * @param strXML XML字符串
    * @return XML数据转换后的Map
    * @throws Exception
    */
   public static Map<String, String> xmlToMap(String strXML, String encode) throws Exception {
       try {
           Map<String, String> data = new HashMap<String, String>();
           DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
           DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
           InputStream stream = new ByteArrayInputStream(strXML.getBytes(encode));
           org.w3c.dom.Document doc = documentBuilder.parse(stream);
           doc.getDocumentElement().normalize();
           NodeList nodeList = doc.getDocumentElement().getChildNodes();
           for (int idx = 0; idx < nodeList.getLength(); ++idx) {
               Node node = nodeList.item(idx);
               if (node.getNodeType() == Node.ELEMENT_NODE) {
                   org.w3c.dom.Element element = (org.w3c.dom.Element) node;
                   data.put(element.getNodeName(), element.getTextContent());
               }
           }
           try {
               stream.close();
           } catch (Exception ex) {
               // do nothing
           }
           return data;
       } catch (Exception ex) {
           throw ex;
       }
   }

    public static void main(String[] args) throws Exception {
       String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?><Message><Head><TranCode>3001</TranCode><ChannelId>16</ChannelId><ServerType>YLSJ</ServerType></Head><Body><TRXTYPE>3001</TRXTYPE><RETCODE></RETCODE><BNKNBR>1454</BNKNBR><SOURCE>AG</SOURCE><BRN-NO>000001</BRN-NO><OPE-NO>ZZ0008</OPE-NO><SEQNO>611715</SEQNO><CARDNO>6284471700000034</CARDNO><PIN-FLAG>0</PIN-FLAG><PIN></PIN><FINAVAI-YN></FINAVAI-YN><FAVLOVP-Y></FAVLOVP-Y></Body></Message>";
       String xml0 = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?><Message><Head><TranCode>3001</TranCode><ChannelId>16</ChannelId><ServerType>YLSJ</ServerType></Head><Body><TRXTYPE>3001</TRXTYPE><RETCODE></RETCODE><BNKNBR>1454</BNKNBR><SOURCE>AG</SOURCE><BRN-NO>000001</BRN-NO><OPE-NO>ZZ0008</OPE-NO><SEQNO>611715</SEQNO><CARDNO>6284471700000034</CARDNO><PIN-FLAG>0</PIN-FLAG><PIN></PIN><FINAVAI-YN></FINAVAI-YN><FAVLOVP-Y></FAVLOVP-Y></Body></Message>";

       String xml1 = xml.substring(xml0.indexOf("<Body>"),xml0.indexOf("</Body>"));
       Map<String, String> stringStringMap = xmlToMap(xml1);
        System.out.println(stringStringMap);
    }
   /**
    * @将Map转换为XML格式的字符串
    *
    * @param data Map类型数据
    * @return XML格式的字符串
    * @throws Exception
    */
   public static String mapToXml(Map<String, String> data) throws Exception {
       DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
       DocumentBuilder documentBuilder= documentBuilderFactory.newDocumentBuilder();
       org.w3c.dom.Document document = documentBuilder.newDocument();
       org.w3c.dom.Element root = document.createElement("xml");
       document.appendChild(root);
       for (String key: data.keySet()) {
           String value = data.get(key);
           if (value == null) {
               value = "";
           }
           value = value.trim();
           org.w3c.dom.Element filed = document.createElement(key);
           filed.appendChild(document.createTextNode(value));
           root.appendChild(filed);
       }
       TransformerFactory tf = TransformerFactory.newInstance();
       Transformer transformer = tf.newTransformer();
       DOMSource source = new DOMSource(document);
       transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
       transformer.setOutputProperty(OutputKeys.INDENT, "yes");
       StringWriter writer = new StringWriter();
       StreamResult result = new StreamResult(writer);
       transformer.transform(source, result);
       String output = writer.getBuffer().toString(); //.replaceAll("\n|\r", "");
       try {
           writer.close();
       }
       catch (Exception ex) {
       }
       return output;
   }

   /**
    * @将Map转换为XML格式的字符串
    *
    * @param data Map类型数据
    * @return XML格式的字符串
    * @throws Exception
    */
   public static String mapToXml(Map<String, Object> data, String encode) throws Exception {
       DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
       DocumentBuilder documentBuilder= documentBuilderFactory.newDocumentBuilder();
       org.w3c.dom.Document document = documentBuilder.newDocument();
       org.w3c.dom.Element root = document.createElement("xml");
       document.appendChild(root);
       for (String key: data.keySet()) {
    	   Object value0 = data.get(key);
    	   String value = "";
           if (value0 != null) {
               value = String.valueOf(value0);
           }
           value = value.trim();
           org.w3c.dom.Element filed = document.createElement(key);
           filed.appendChild(document.createTextNode(value));
           root.appendChild(filed);
       }
       TransformerFactory tf = TransformerFactory.newInstance();
       Transformer transformer = tf.newTransformer();
       DOMSource source = new DOMSource(document);
       transformer.setOutputProperty(OutputKeys.ENCODING, encode);
       transformer.setOutputProperty(OutputKeys.INDENT, "yes");
       StringWriter writer = new StringWriter();
       StreamResult result = new StreamResult(writer);
       transformer.transform(source, result);
       String output = writer.getBuffer().toString(); //.replaceAll("\n|\r", "");
       try {
           writer.close();
       }
       catch (Exception ex) {
       }
       return output;
   }
}
