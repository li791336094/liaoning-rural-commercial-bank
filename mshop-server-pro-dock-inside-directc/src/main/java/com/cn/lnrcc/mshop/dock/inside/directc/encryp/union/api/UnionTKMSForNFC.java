package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.union.utils.Hex;
import com.union.utils.UnionAPI;

public class UnionTKMSForNFC {

    private static Logger logger = LoggerFactory.getLogger(UnionTKMSForNFC.class);


    /**
     * T002	初始化终端主密钥
     *
     * @param termType             T002	初始化终端主密钥
     * @param termID              终端号
     * @param protectKey          保护密钥
     * @param isDeleteESSCKeyFlag 重置平台密钥标识
     * @return 返回 {@link Recv} 对象
     * 获取响应信息：
     * <blockquote>
     * {@link Recv#getResponseCode()}	:	响应码<br>
     * {@link Recv#getResponseRemark()}	:	响应描述<br>
     * {@link Recv#getKeyName()}	:	密钥名称<br>
     * {@link Recv#getKeyValue()}	:	密钥密文<br>
     * {@link Recv#getCheckValue()}	:	校验值<br>
     * </blockquote>
     */
    public Recv servT002(String termType, String termID, String protectKey, String isDeleteESSCKeyFlag) {
        logger.info(" T002\t初始化终端主密钥:"+termType+"\t终端号"+termID+"\t保护密钥"+protectKey+"\t重置平台密钥标识"+isDeleteESSCKeyFlag);
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("T002", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("termType", termType)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("termID", termID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("protectKey", protectKey)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("isDeleteESSCKeyFlag", isDeleteESSCKeyFlag)) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                logger.info("响应码"+ret+"\tResponseRemark"+api.getResponseRemark());
                return recv;
            }
            recv.setKeyName(api.getByte("keyName"));
            recv.setKeyValue(api.getByte("keyValue"));
            recv.setCheckValue(api.getByte("checkValue"));
            api.end();
            logger.info("响应码"+ret+"\t密钥名称:"+Hex.encode(api.getByte("keyName"))+"\t密钥密文"+Hex.encode(api.getByte("keyValue"))+"\t校验值"+Hex.encode(api.getByte("checkValue")));
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    /**
     * T007	注册终端
     *
     * @param termID        终端编号
     * @param organizationt 机构编号
     * @param templateType  终端模板标识
     * @return 返回 {@link Recv} 对象
     * 获取响应信息：
     * <blockquote>
     * {@link Recv#getResponseCode()}	:	响应码<br>
     * {@link Recv#getResponseRemark()}	:	响应描述<br>
     * </blockquote>
     */
    public Recv servT007(String termID, String organization, String templateType) {
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("T007", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("termID", termID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("organization", organization)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("templateType", templateType)) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                logger.info("T007注册终端传入参数:"+"\ttermID："+termID+"\torganization："+organization+"\ttemplateType："+templateType);
                logger.info("输出参数：\t"+"响应码："+ret+"\t响应描述："+api.getResponseRemark());
                return recv;
            }
            recv.setTermType(api.getString("termType"));
            recv.setTermID(api.getString("termID"));
            api.end();
            logger.info("T007注册终端传入参数:"+"\ttermID："+termID+"\torganization："+organization+"\ttemplateType："+templateType);
            logger.info("输出参数：\t"+"响应码："+ret+"\ttermType："+api.getString("termType")+"\ttermID："+api.getString("termID"));
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    public Recv servTA01(int keyType, String termID, String termType) {
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("TA01", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("termID", termID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setInteger("keyType", keyType)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("termType", termType)) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                logger.info("TA01更新主密钥密钥传入参数：\t"+"keyType:"+keyType+"\ttermID:"+termID+"\ttermType："+termType);
                logger.info("输出参数：\t"+"响应码："+ret+"\t响应描述："+api.getResponseRemark());
                return recv;
            }
            recv.setKeyIndex(api.getString("keyIndex"));
            recv.setKeyValue(api.getString("keyValue"));
            recv.setCheckValue(api.getString("checkValue"));
            api.end();
            logger.info("TA01更新主密钥密钥传入参数：\t"+"keyType:"+keyType+"\ttermID:"+termID+"\ttermType："+termType);
            logger.info("输出参数:\t"+"响应码："+ret+"\tkeyIndex："+api.getString("keyIndex")+"\tkeyValue："+api.getString("keyValue")+"\tcheckValue："+api.getString("checkValue"));
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    public Recv servTA02(String keyIndex, int cipherMode, String algMode, String iv, byte[] data) {
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("TA02", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("keyIndex", keyIndex)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setInteger("cipherMode", cipherMode)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("algMode", algMode)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("IV", iv)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("data", Hex.encode(data))) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                logger.info("TA02数据加解密传入参数:\t"+"keyIndex："+keyIndex+"\tcipherMode："+cipherMode+"\talgMode："+algMode+"\tiv："+iv+"\tdata："+Arrays.toString(data));
                logger.info("输出参数:\t"+"响应码："+ret+"\t响应描述："+api.getResponseRemark());
                return recv;
            }
            recv.setEncryptData(Hex.decode(api.getString("encryptData")));
            logger.info("TA02数据加解密传入参数:\t"+"keyIndex："+keyIndex+"\tcipherMode："+cipherMode+"\talgMode："+algMode+"\tiv："+iv+"\tdata："+Arrays.toString(data));
            logger.info("输出参数:\t"+"响应码："+ret+"\tEncryptData："+Arrays.toString(recv.getEncryptData()));
            api.end();
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    public Recv servTA03(int keyNumber, int keyType, String encryptMode, String encKeyID, String iv) {
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("TA03", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setInteger("keyNumber", keyNumber)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setInteger("keyType", keyType)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("encryptMode", encryptMode)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("encKeyID", encKeyID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("IV", iv)) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                logger.info("TA03申请密钥传入参数:\t"+"keyNumber："+keyNumber+"\tkeyType："+keyType+"\tencryptMode："+encryptMode+"\tencKeyID："+encKeyID+"\tiv："+iv);
                logger.info("输出参数:\t"+"响应码："+ret+"\t响应描述:"+api.getResponseRemark());
                return recv;
            }
            recv.setKeyID(api.getString("keyID")); //xxx|xxx格式
            recv.setKeyValue(api.getString("keyValue"));  //xxx|xxx格式
            recv.setCheckValue(api.getString("checkValue")); //xxx|xxx格式
            api.end();
            logger.info("TA03申请密钥传入参数:\t"+"keyNumber："+keyNumber+"\tkeyType："+keyType+"\tencryptMode："+encryptMode+"\tencKeyID："+encKeyID+"\tiv："+iv);
            logger.info("输出参数:\t"+"响应码："+ret+"\tkeyID："+api.getString("keyID")+"\tkeyValue："+api.getString("keyValue")+"\tcheckValue："+api.getString("checkValue"));
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    public Recv servTA04(String keyIndex, int cipherMode, String algMode, String IV, String data) {
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("TA04", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("keyIndex", keyIndex)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setInteger("cipherMode", cipherMode)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("algMode", algMode)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("IV", IV)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("data", data)) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                //logger.info("TA04加密数据传入参数:\t"+"keyIndex："+keyIndex+"\tcipherMode："+cipherMode+"\talgMode："+algMode+"\tiv："+IV+"\tdata："+data);
                logger.info("TA04加密数据传入参数:\t"+"keyIndex："+keyIndex+"\tcipherMode："+cipherMode+"\talgMode："+algMode+"\tiv："+IV+"\tdata："+Arrays.toString(Hex.decode(data)));
                logger.info("输出参数:\t"+"响应码："+ret+"\t响应描述："+api.getResponseRemark());
                return recv;
            }
            recv.setEncryptID(api.getString("encryptID")); //xxx|xxx格式
            logger.info("TA04加密数据传入参数:\t"+"keyIndex："+keyIndex+"\tcipherMode："+cipherMode+"\talgMode："+algMode+"\tiv："+IV+"\tdata："+ Arrays.toString(Hex.decode(data)));
            logger.info("输出参数:\t"+"响应码："+ret+"\tEncryptID："+recv.getEncryptID());
            api.end();
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    public Recv servTA05(String keyIndex, String encryptID, int cipherMode, String algMode, byte[] IV) {
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("TA05", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("keyIndex", keyIndex)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("encryptID", encryptID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setInteger("cipherMode", cipherMode)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("algMode", algMode)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("IV", Hex.encode(IV))) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                logger.info("TA05加解密数据传入参数:\t"+"keyIndex："+keyIndex+"\tencryptID："+encryptID+"\tcipherMode："+cipherMode+"\talgMode："+algMode+"\tIV："+Hex.encode(IV));
                logger.info("输出参数:\t"+"响应码："+ret+"\t响应描述："+api.getResponseRemark());
                return recv;
            }
            recv.setEncryptData(Hex.decode(api.getString("encryptData")));
            logger.info("TA05加解密数据传入参数:\t"+"keyIndex："+keyIndex+"\tencryptID："+encryptID+"\tcipherMode："+cipherMode+"\talgMode："+algMode+"\tIV："+Hex.encode(IV));
            //打印十六进制
            //logger.info("输出参数:\t"+"响应码："+ret+"\tencryptData："+api.getString("encryptData"));
            //打印数组
            logger.info("输出参数:\t"+"响应码："+ret+"\tencryptData："+Arrays.toString(Hex.decode(api.getString("encryptData"))));
            
            api.end();
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    public Recv servTA06(String encryptID) {
        try {
            int ret = 0;
            Recv recv = new Recv();
            UnionAPI api = new UnionAPI();
            /*
             * userInfo、sysID、appID可供用户自定
             * userInfo: 不指定则由API自动生成；
             * sysID、appID: 不指定则采用配置文件中的设定
             */
            String userInfo = "";
            String sysID = "";
            String appID = "";
            if ((ret = api.start("TA06", userInfo, sysID, appID)) != 0)
                recv.setResponseCode(ret);
            if ((ret = api.setString("encryptID", encryptID)) != 0)
                recv.setResponseCode(ret);
            ret = api.send();
            recv.setResponseCode(ret);
            if (ret != 0) {
                recv.setResponseRemark(api.getResponseRemark());
                logger.info("TA06删除分散因子传入参数:\t"+"encryptID："+encryptID);
                logger.info("输出参数:\t"+"响应码"+ret+"\t响应描述："+api.getResponseRemark());
                return recv;
            }
            api.end();
            logger.info("TA06删除分散因子传入参数:\t"+"encryptID："+encryptID);
            logger.info("输出参数:\t"+"响应码："+ret);
            return recv;
        } catch (Exception e) {
            return Recv.failed(e);
        }
    }

    //该类用于接收报文响应域，由客户跟进接口说明文档自行定义
    public static class Recv {
        private final Map<String, String> strings = new HashMap<String, String>();
        private final Map<String, byte[]> bytes = new HashMap<String, byte[]>();
        private final Map<String, Integer> integers = new HashMap<String, Integer>();


        public byte[] getAuthCode() {
            return bytes.get("authCode");
        }

        public void setAuthCode(byte[] authCode) {
            bytes.put("authCode", authCode);
        }


        public String getPk() {
            return strings.get("pk");
        }

        public void setPk(String pk) {
            strings.put("pk", pk);
        }

        public Integer getResponseCode() {
            return integers.get("responseCode");
        }

        public void setResponseCode(Integer responseCode) {
            integers.put("responseCode", responseCode);
        }

        public String getResponseRemark() {
            return strings.get("responseRemark");
        }

        public void setResponseRemark(String responseRemark) {
            strings.put("responseRemark", responseRemark);
        }

        public String getZMKName() {
            return strings.get("ZMKName");
        }

        public void setZMKName(String ZMKName) {
            strings.put("ZMKName", ZMKName);
        }

        public String getKeyName() {
            return strings.get("keyName");
        }

        public void setKeyName(String keyName) {
            strings.put("keyName", keyName);
        }

        public String getKeyValue() {
            return strings.get("keyValue");
        }

        public void setKeyValue(String keyValue) {
            strings.put("keyValue", keyValue);
        }

        public String getKeyValue2() {
            return strings.get("keyValue2");
        }

        public void setKeyValue2(String keyValue2) {
            strings.put("keyValue2", keyValue2);
        }

        public String getCheckValue() {
            return strings.get("checkValue");
        }

        public void setCheckValue(String checkValue) {
            strings.put("checkValue", checkValue);
        }

        public byte[] getKeyNameOne() {
            return bytes.get("keyName");
        }

        public void setKeyName(byte[] keyName) {
            bytes.put("keyName", keyName);
        }

        public byte[] getKeyValueOne() {
            return bytes.get("keyValue");
        }

        public void setKeyValue(byte[] keyValue) {
            bytes.put("keyValue", keyValue);
        }

        public byte[] getCheckValueOne() {
            return bytes.get("checkValue");
        }

        public void setCheckValue(byte[] checkValue) {
            bytes.put("checkValue", checkValue);
        }

        public void setIV(byte[] iv) {
            bytes.put("IV", iv);
        }

        public byte[] getIV() {
            return bytes.get("IV");
        }

        public void setEncryptData(byte[] encryptData) {
            bytes.put("encryptData", encryptData);
        }

        public byte[] getEncryptData() {
            return bytes.get("encryptData");
        }

        public void setTermType(String termType) {
            strings.put("termType", termType);
        }

        public String getTermType() {
            return strings.get("termType");
        }

        public void setTermID(String termID) {
            strings.put("termID", termID);
        }

        public String getTermID() {
            return strings.get("termID");
        }

        public void setKeyIndex(String keyIndex) {
            strings.put("keyIndex", keyIndex);
        }

        public String getKeyIndex() {
            return strings.get("keyIndex");
        }

        public void setKeyID(String keyID) {
            strings.put("keyID", keyID);
        }

        public String getKeyID() {
            return strings.get("keyID");
        }

        public String getEncryptID() {
            return strings.get("encryptID");
        }

        public void setEncryptID(String encryptID) {
            strings.put("encryptID", encryptID);
        }

        public static Recv failed(Exception e) {
            final Recv recv = new Recv();
            recv.setResponseCode(-1);
            recv.setResponseRemark(e.getMessage());
            return recv;
        }
    }
}

