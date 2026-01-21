package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.union.connect.UnionComm;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.custom.UnionCertInfo;
import com.union.utils.Base64;
import com.union.utils.Hex;
import com.union.utils.SM3;
import com.union.utils.UnionAPI;
import com.union.utils.UnionStr;

public class UnionUAS {
	
	private static Logger logger = LoggerFactory.getLogger(UnionComm.class);
	
	/**
	 * UA00查询数字证书算法和公钥值
	 * 
	 * @param serialNum
	 *            证书序列号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码 <br>
	 *         {@link Recv#getResponseRemark()}} ：响应描述 <br>
	 *         {@link Recv#getAlgFlag()}} ：算法标识 <br>
	 *         {@link Recv#getPkValue()}} ：公钥值 </blockquote>
	 */
	public Recv servUA00(String serialNum) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA00", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);
			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setAlgFlag(api.getString("algFlag"));
			recv.setPkValue(api.getString("pkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* UA01	数字签名加签
	* @param serialNum	证书序列号
	* @param data	待签名数据
	* @param dataType	data数据类型
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}	:	签名结果<br>
	* </blockquote>
	*/
	public Recv servUA01(String serialNum, byte[] data, int dataType) {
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
			if((ret=api.start("UA01", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setByte("data", data, data.length)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getByte("sign"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA02数字签名核签
	 * 
	 * @param serialNum
	 *            证书序列号
	 * @param data
	 *            待签名数据
	 * @param dataType
	 *            data数据类型
	 * @param sign
	 *            签名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码<br>
	 *         {@link Recv#getResponseRemark()}} ：响应描述 </blockquote>
	 */
	public Recv servUA02(String serialNum, byte[] data, int dataType, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA02", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setByte("data", data, data.length)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA03公钥加密对称密钥
	 * 
	 * @param mode
	 *            密钥模式
	 * @param keyValue
	 *            密钥值
	 * @param keyType
	 *            密钥算法类型
	 * @param serialNum
	 *            证书序列号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码
	 *         {@link Recv#getResponseRemark()}} ：响应描述 {@link Recv#getKeyByPK()} }
	 *         ：公钥加密的密钥密文<br>
	 *         {@link Recv#getKeyValue()}} ：密钥值 </blockquote>
	 */
	public Recv servUA03(int mode, String keyValue, String keyType, String serialNum) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA03", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyValue", keyValue)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setKeyByPK(api.getString("keyByPK"));
			recv.setKeyValue(api.getString("keyValue"));
			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA04公钥加密的对称密钥转lmk加密
	 * 
	 * @param serialNum
	 *            证书序列号
	 * @param keyByPK
	 *            公钥加密的密文
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码
	 *         {@link Recv#getResponseRemark()}} ：响应描述 {@link Recv#getKeyValue()}}
	 *         ：密钥密文<br>
	 *         {@link Recv#getKeyType()}} ：密钥类型 </blockquote>
	 */
	public Recv servUA04(String serialNum, String keyByPK) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA04", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyByPK", keyByPK)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setKeyValue(api.getString("keyValue"));
			recv.setKeyType(api.getString("keyType"));
			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA05 数据加密
	 * 
	 * @param keyValue
	 *            密钥值
	 * @param keyType
	 *            密钥类型
	 * @param paddingFlag
	 *            填充标识
	 * @param data
	 *            待加密的数据
	 * @param dataType
	 *            data数据类型
	 * @param algorithmID
	 *            算法标识
	 * @param iv
	 *            iv向量
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码<br>
	 *         {@link Recv#getResponseRemark()}} ：响应描述<br>
	 *         {@link Recv#getData()}} ：数据密文 </blockquote>
	 */
	public Recv servUA05(String keyValue, String keyType, int paddingFlag, byte[] data, int dataType, int algorithmID,
			String iv) {

		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA05", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyValue", keyValue)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("paddingFlag", paddingFlag)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setByte("data", data, data.length)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("algorithmID", algorithmID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("iv", iv)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setData(api.getByte("data"));
			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA06 数据解密
	 * 
	 * @param keyValue
	 *            密钥值
	 * @param keyType
	 *            密钥类型
	 * @param paddingFlag
	 *            填充标识
	 * @param data
	 *            密文数据
	 * @param exportFlag
	 *            输出明文数据标识
	 * @param algorithmID
	 *            算法标识
	 * @param iv
	 *            iv向量
	 * @return 返回 {@link Recv} 对象 获取响应信息：<br>
	 *         <blockquote> {@link Recv#getResponseCode()}} ：响应码<br>
	 *         {@link Recv#getResponseRemark()}} ：响应描述<br>
	 *         {@link Recv#getData()}} ：明文数据 </blockquote>
	 */
	public Recv servUA06(String keyValue, String keyType, int paddingFlag, String data, int exportFlag, int algorithmID,
			String iv) {

		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA06", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyValue", keyValue)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("paddingFlag", paddingFlag)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("exportFlag", exportFlag)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("algorithmID", algorithmID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("iv", iv)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setData(api.getByte("data"));
			api.end(); // 结束释放UnionAPI类中静态成员变量
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	
	/**
	* UA10	生成本行绑定报文(二代支付)
	* @param pix	应用ID
	* @param bankID	非对称密钥名称
	* @param certVersion	版本号
	* @param data	签名数据
	* @param algFlag	签名算法
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}	:	数字签名<br>
	* </blockquote>
	*/
	public Recv servUA10(String pix, String bankID, String certVersion, byte[] data, String algFlag) {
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
			if((ret=api.start("UA10", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			String tmpData = UnionStr.bcdhex_to_aschex(data);
			if((ret =api.setString("data", tmpData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("algFlag", algFlag)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA11	生成本行绑定报文(二代支付)
	* @param mode	模式
	* @param pix	应用ID
	* @param bankID	参与行机构号
	* @param certVersion	版本号
	* @param data	签名数据
	* @param sign	数字签名
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servUA11(String mode, String pix, String bankID, String certVersion, byte[] data, String sign) {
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
			if((ret=api.start("UA11", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			String tmpData = UnionStr.bcdhex_to_aschex(data);
			if((ret =api.setString("data", tmpData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertBuf(api.getString("certBuf"));
			recv.setCertDN(api.getString("certDN"));
			recv.setCertSN(api.getString("certSN"));
			recv.setCertEffdate(api.getString("certEffdate"));
			recv.setCertInvdate(api.getString("certInvdate"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA12	数字签名加签(二代支付)
	* @param pix	应用ID
	* @param bankID	参与行机构号
	* @param certVersion	版本号
	* @param data	签名数据
	* @param algFlag	签名算法
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}	:	签名结果,base64编码<br>
	* </blockquote>
	*/
	public Recv servUA12(String pix, String bankID, String certVersion, byte[] data, String algFlag) {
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
			String tmpData = "";
			String hashID = "";
			String pkValue = "";
			Recv recvTp = servUA17(pix,bankID,certVersion,algFlag,"");
			if (recvTp == null || recvTp.getResponseCode() != 0)
				return recvTp;
			hashID = recvTp.getHashID();
			if ("2".equals(hashID))
				pkValue = recvTp.getPkValue();
			if (hashID.equals("1")) {
				final MessageDigest digest = MessageDigest.getInstance("SHA-1");
				final byte[] hash = digest.digest(data);
				tmpData = Hex.encode(hash);
			}
			else {
				final byte[] pk = Hex.decode(pkValue);
				final SM3 sm3 = new SM3();
				final byte[] userId = "1234567812345678".getBytes();
				final byte[] digest = sm3.DigestForSM2SignWithPK(data, userId, pk);
				tmpData = Hex.encode(digest);
			}
			
			if((ret=api.start("UA12", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			// 处理data
			if((ret =api.setString("data", tmpData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("algFlag", algFlag)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA13	数字签名核签(二代支付)
	* @param pix	应用ID
	* @param bankID	参与行机构号
	* @param certVersion	版本号
	* @param data	签名数据
	* @param sign	签名结果
	* @param flag	证书输出标识
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getCertBuf()}	:	公钥证书内容<br>
	* </blockquote>
	*/
	public Recv servUA13(String pix, String bankID, String certVersion, byte[] data, String sign, String flag) {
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
			String tmpData = "";
			String hashID = "";
			String pkValue = "";
			Recv recvTp = servUA17(pix,bankID,certVersion,"2",sign);
			if (recvTp == null || recvTp.getResponseCode() != 0)
				return recvTp;
			hashID = recvTp.getHashID();
			if ("2".equals(hashID))
				pkValue = recvTp.getPkValue();
			if (hashID.equals("1")) {
				final MessageDigest digest = MessageDigest.getInstance("SHA-1");
				final byte[] hash = digest.digest(data);
				tmpData = Hex.encode(hash);
			}
			else {
				final byte[] pk = Hex.decode(pkValue);
				final SM3 sm3 = new SM3();
				final byte[] userId = "1234567812345678".getBytes();
				final byte[] digest = sm3.DigestForSM2SignWithPK(data, userId, pk);
				tmpData = Hex.encode(digest);
			}
			if((ret=api.start("UA13", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("data", tmpData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("flag", flag)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if ("1".equals(flag))
				recv.setCertBuf(api.getString("certBuf"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA15	更新证书(二代支付)
	* @param pix	应用ID
	* @param bankID	参与行机构号
	* @param certVersion	版本号
	* @param certContent	证书内容,base64编码
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servUA15(String pix, String bankID, String certVersion, String certContent) {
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
			if((ret=api.start("UA15", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certContent", certContent)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA16	撤销证书(二代支付)
	* @param pix	应用ID
	* @param bankID	参与行机构号
	* @param certVersion	版本号
	* @param algFlag	证书算法,0:RSA,1:SM2
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servUA16(String pix, String bankID, String certVersion, String algFlag) {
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
			if((ret=api.start("UA16", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("algFlag", algFlag)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA17	获取公钥(二代支付)
	* @param pix	应用ID
	* @param bankID	参与行机构号
	* @param certVersion	版本号
	* @param algFlag	证书算法,0:RSA,1:SM2
	* @param sign	签名结果，base64编码
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getHashID()}	:	摘要算法标识<br>
	* 			{@link Recv#getPkValue()}	:	公钥值<br>
	* </blockquote>
	*/
	public Recv servUA17(String pix, String bankID, String certVersion, String algFlag, String sign) {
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
			if((ret=api.start("UA17", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("algFlag", algFlag)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setHashID(api.getString("hashID", ""));
			recv.setPkValue(api.getString("pkValue", ""));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

//	/**
//	* UA18	获取证书内容
//	* @param certBuf	证书内容
//	* @param algFlag	算法标识
//	* @param pix 应用ID
//	* @param bankID 参与行机构号
//	* @param certVersion 证书版本号
//	* @return
//	* 			返回 {@link Recv} 对象
//	* 			获取响应信息：
//	* <blockquote>
//	* 			{@link Recv#getResponseCode()}	:	响应码<br>
//	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
//	* 			{@link Recv#getCertBuf()}	:	证书内容<br>
//	* 			{@link Recv#getResult()}	:	返回结果<br>
//	* 			{@link Recv#getIssuserDN()}	:	证书颁发者信息<br>
//	* 			{@link Recv#getCertDN()}	:	证书拥有者信息<br>
//	* 			{@link Recv#getCertSN()}	:	证书序列号<br>
//	* 			{@link Recv#getCertEffdate()}	:	证书起始时间<br>
//	* 			{@link Recv#getCertInvdate()}	:	证书结束时间<br>
//	* 			{@link Recv#getAlgFlag()}	:	算法标识<br>
//	* 
//	* </blockquote>
//	*/
//	public Recv servUA18(String certBuf,String algFlag, String pix,String bankID,String certVersion) {
//		try {
//			int ret = 0;
//			Recv recv = new Recv();
//			UnionAPI api = new UnionAPI();
//			/*
//			* userInfo、sysID、appID可供用户自定
//			* userInfo: 不指定则由API自动生成；
//			* sysID、appID: 不指定则采用配置文件中的设定
//			*/
//			String userInfo = "";
//			String sysID = "";
//			String appID = "";
//			if((ret=api.start("UA18", userInfo, sysID, appID)) != 0)
//				recv.setResponseCode(ret);
//			if (certBuf != null && certBuf.length() > 0){
//				if((ret =api.setString("certBuf", certBuf)) != 0)
//					recv.setResponseCode(ret);
//			}
//			else{
//				if((ret =api.setString("algFlag", algFlag)) != 0)
//					recv.setResponseCode(ret);
//				
//				if((ret =api.setString("pix", pix)) != 0)
//					recv.setResponseCode(ret);
//				if((ret =api.setString("bankID", bankID)) != 0)
//					recv.setResponseCode(ret);
//				if((ret =api.setString("certVersion", certVersion)) != 0)
//					recv.setResponseCode(ret);
//			}
//			
//			ret = api.send();
//			recv.setResponseCode(ret);
//			if(ret!=0) {
//				recv.setResponseRemark(api.getResponseRemark());
//				return recv;
//			}
//			if (certBuf != null && certBuf.length() > 0)
//			{
//				recv.setIssuserDN(api.getString("issuserDN", ""));
//				recv.setCertDN(api.getString("certDN", ""));
//				recv.setCertSN(api.getString("certSN", ""));
//				recv.setCertEffdate(api.getString("certEffdate", ""));
//				recv.setCertInvdate(api.getString("certInvdate", ""));
//				recv.setAlgFlag(api.getString("algFlag", ""));
//			}
//			else{
//				recv.setResult(api.getString("result", ""));
//				recv.setCertBuf(api.getString("certBuf",""));
//			}
//			
//			api.end();
//			return recv;
//		} catch (Exception e) {
//			return Recv.failed(e);
//		}
//	}
//	
//	public int UnionAppIsCertExist(String appName){
//		int result = 0;
//		String pix ="";
//		String bankID = "";
//		String certVersion = "";
//		String[] tmpData = appName.split("\\.");
//		if (tmpData.length != 3)
// 		   return(-5001);
// 	   pix = tmpData[0];
// 	   bankID = tmpData[1];
// 	   certVersion = tmpData[2];
//		Recv recv = this.servUA18(null,"2",pix,bankID,certVersion);
//		if (recv != null) {
//			if (recv.getResponseCode() == 0) {
//				result=Integer.parseInt(recv.getResult());
//			} else {
//				result=recv.getResponseCode();
//			}
//		} else {
//			return -5001;
//		}
//		return result;
//	}
//	
//	public String UnionAppDownloadCert(String appName) {
//		
//		String certBuf = "";
//		String pix ="";
//		String bankID = "";
//		String certVersion = "";
//		String[] tmpData = appName.split("\\.");
//		if (tmpData.length != 3)
// 		   return(null);
// 	   pix = tmpData[0];
// 	   bankID = tmpData[1];
// 	   certVersion = tmpData[2];
//		Recv recv = this.servUA18(null,"2",pix,bankID,certVersion);
//		if (recv != null) {
//			if (recv.getResponseCode() == 0) {
//				certBuf=recv.getCertBuf();
//			} else {
//				return null;
//			}
//		} else {
//			return null;
//		}
//		return certBuf;
//	}
//	
//	public UnionCertInfo UnionAppDecodeCert(String cert) {
//		UnionCertInfo certInfo = null;
//		Recv recv = this.servUA18(cert,"","","","");
//		if (recv != null) {
//			if (recv.getResponseCode() == 0) {
//				certInfo = new UnionCertInfo();
//				certInfo.setAlg_id(recv.getAlgFlag());
//				certInfo.setIssuer_subject(recv.getIssuserDN());
//				certInfo.setSubject(recv.getCertDN());
//				certInfo.setSer_number(recv.getCertSN());
//				certInfo.setStart_time(recv.getCertEffdate());
//				certInfo.setEnd_time(recv.getCertInvdate());
//				return certInfo;
//			} else {
//				return certInfo;
//			}
//		} else {
//			return certInfo;
//		}
//	}
	
	/**
	 * UA20 生成本行报文
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @param algFlag
	 *            签名算法
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 数字签名<br>
	 *         </blockquote>
	 */
	public Recv servUA20(String pix, String bankID, String certVersion, String data, String algFlag) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA20", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algFlag", algFlag)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getByte("sign"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA21 解析他行绑定报文
	 * 
	 * @param pix
	 *            应用ID
	 * @param mode
	 *            模式
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @param sign
	 *            数字签名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCertDN()} : 证书拥有者信息<br>
	 *         {@link Recv#getCertSN()} : 证书序列号<br>
	 *         {@link Recv#getCertEffdate()} : 证书起始时间<br>
	 *         {@link Recv#getCertInvdate()} : 证书结束时间<br>
	 *         {@link Recv#getCertBuf()} : 公钥证书<br>
	 *         </blockquote>
	 */
	public Recv servUA21(String pix, String mode, String bankID, String certVersion, String data, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA21", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertDN(api.getString("certDN"));
			recv.setCertSN(api.getString("certSN"));
			recv.setCertEffdate(api.getString("certEffdate"));
			recv.setCertInvdate(api.getString("certInvdate"));
			recv.setCertBuf(api.getString("certBuf"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA22 数字签名加签
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @param algFlag
	 *            签名算法
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 数字签名<br>
	 *         </blockquote>
	 */
	public Recv servUA22(String pix, String bankID, String certVersion, String data, String algFlag) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA22", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algFlag", algFlag)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getByte("sign"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA23 数字签名核签
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @param sign
	 *            数字签名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         </blockquote>
	 */
	public Recv servUA23(String pix, String bankID, String certVersion, String data, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA23", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	
	/**
	* EA30	数字签名(银联无卡支付)
	* @param certName	证书名称
	* @param userID	用户标识，当密钥为SM2时，可用可选,不送userlID为 默认1234567812345678
	* @param data	签名数据
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}	:	签名结果<br>
	* </blockquote>
	*/
	public Recv servEA30(String keyName, String userID, String data) {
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
			if((ret=api.start("EA30", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("userID", userID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* EA31	数字签名(银联无卡支付)
	* @param certName	证书名称
	* @param userID	用户标识，当密钥为SM2时，可用可选,不送userlID为 默认1234567812345678
	* @param data	签名数据
	* @param sign   签名结果
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	
	public Recv servEA31(String keyName, String userID, String data, String sign) {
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
			if((ret=api.start("EA31", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("userID", userID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			//recv.setSign(api.getString("sign"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* EA32	敏感数据加密(银联无卡支付)
	* @param certName	证书名称
	* @param sensInfo	敏感信息
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	*           {@link Recv#getEncKey()}	:	公钥加密的保护密钥<br>
	*           {@link Recv#getEncInfo()}	:	保护密钥加密的敏感信息<br>
	* </blockquote>
	*/
	public Recv servEA32(String keyName, String sensInfo) {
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
			if((ret=api.start("EA32", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sensInfo", sensInfo)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setEncKey(api.getString("encKey"));
			recv.setEncInfo(api.getString("encInfo"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* EA33	敏感数据解密(银联无卡支付)
	* @param certName	证书名称
	* @param encKey	       公钥加密的保护密钥
	* @param encInfo    保护密钥加密的敏感信息
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	*           {@link Recv#getSensInfo()}	:	敏感信息明文<br>
	* </blockquote>
	*/
	public Recv servEA33(String keyName, String encKey, String encInfo) {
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
			if((ret=api.start("EA33", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("encKey", encKey)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("encInfo", encInfo)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSensInfo(api.getString("sensInfo"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA40	签名(国库支付)
	* @param certName	证书名称
	* @param data	签名数据
	*				长度大于4096时，对原文数据做摘要：
	*				RSA：SHA-1
	*				SM2：SM3
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}	:	签名结果<br>
	* </blockquote>
	*/
	public Recv servUA40(String certName, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String hashID = null;
			String pkValue= null;
			/*
			* userInfo、sysID、appID可供用户自定
			* userInfo: 不指定则由API自动生成；
			* sysID、appID: 不指定则采用配置文件中的设定
			*/
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if (data.length() > 4096)
			{
				Recv recvTp = servU01C(certName, null, null, "NTPS");
				if (recvTp == null || recvTp.getResponseCode() != 0)
					return recvTp;
				hashID = recvTp.getHashID();
				if (hashID.equals("SM2"))
					pkValue = recvTp.getPkValue();
			}
			if((ret=api.start("UA40", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if (data.length() > 4096)
			{
				if (hashID.equals("RSA"))
				{
					final MessageDigest digest = MessageDigest.getInstance("SHA-1");
					final byte[] hash = digest.digest(data.getBytes());	
					if((ret =api.setString("data", Hex.encode(hash))) != 0)
						recv.setResponseCode(ret);
					
				}
				else
				{
					final SM3 sm3 = new SM3();
					final byte[] userId = "1234567812345678".getBytes();
					final byte[] digest = sm3.DigestForSM2SignWithPK(data.getBytes(), userId, Hex.decode(pkValue));
					if((ret =api.setString("data", Hex.encode(digest))) != 0)
						recv.setResponseCode(ret);
				}
			}else {
				if ((ret = api.setString("data", data)) != 0)
					recv.setResponseCode(ret);
			}	
			
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA41	验签(国库支付)
	* @param certName	证书名称
	* @param data	签名数据
	*				长度大于4096时，对原文数据做摘要：
	*				RSA：SHA-1
	*				SM2：SM3
	* @param sign	PKCS7数字签名
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servUA41(String certName, String data,String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String hashID = null;
			String pkValue= null;
			/*
			* userInfo、sysID、appID可供用户自定
			* userInfo: 不指定则由API自动生成；
			* sysID、appID: 不指定则采用配置文件中的设定
			*/
			String userInfo = "";
			String sysID = "";
			String appID = "";
			
			if (data.length() > 4096)
			{
				Recv recvTp = servU01C(certName, null, null, "NTPS");
				if (recvTp == null || recvTp.getResponseCode() != 0)
					return recvTp;
				hashID = recvTp.getHashID();
				if (hashID.equals("SM2"))
					pkValue = recvTp.getPkValue();
			}
			
			if((ret=api.start("UA41", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if (data.length() > 4096)
			{
				if (hashID.equals("RSA"))
				{
					final MessageDigest digest = MessageDigest.getInstance("SHA-1");
					final byte[] hash = digest.digest(data.getBytes());	
					if((ret =api.setString("data", Hex.encode(hash))) != 0)
						recv.setResponseCode(ret);
					
				}
				else
				{
					final SM3 sm3 = new SM3();
					final byte[] userId = "1234567812345678".getBytes();
					final byte[] digest = sm3.DigestForSM2SignWithPK(data.getBytes(), userId, Hex.decode(pkValue));
					if((ret =api.setString("data", Hex.encode(digest))) != 0)
						recv.setResponseCode(ret);
				}
			}else {
				if ((ret = api.setString("data", data)) != 0)
					recv.setResponseCode(ret);
			}
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	
	/**
	* UA42	制作数字信封(国库支付)
	* @param certName	证书名称
	* @param data	签名数据
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getPkcs7Env()}	:	签名结果<br>
	* </blockquote>
	*/
	public Recv servUA42(String certName, String data) {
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
			if((ret=api.start("UA42", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setPkcs7Env(api.getString("pkcs7Env").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA43	解包数字信封(国库支付)
	* @param certName	证书名称
	* @param data	签名数据
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servUA43(String certName, String pkcs7Env) {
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
			if((ret=api.start("UA43", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pkcs7Env", pkcs7Env)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setData(api.getString("data").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA50	数字签名(银联无卡支付)
	* @param certName	证书名称
	* @param userID	用户标识，当密钥为SM2时，可用可选,不送userlID为 默认1234567812345678
	* @param data	签名数据
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}	:	签名结果<br>
	* </blockquote>
	*/
	public Recv servUA50(String certName, String userID, String data) {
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
			if((ret=api.start("UA50", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("userID", userID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA51	数字签名(银联无卡支付)
	* @param certName	证书名称
	* @param userID	用户标识，当密钥为SM2时，可用可选,不送userlID为 默认1234567812345678
	* @param data	签名数据
	* @param sign   签名结果
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	
	public Recv servUA51(String certName, String userID, String data, String sign) {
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
			if((ret=api.start("UA51", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("userID", userID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			//recv.setSign(api.getString("sign"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA52	敏感数据加密(银联无卡支付)
	* @param certName	证书名称
	* @param sensInfo	敏感信息
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	*           {@link Recv#getEncKey()}	:	公钥加密的保护密钥<br>
	*           {@link Recv#getEncInfo()}	:	保护密钥加密的敏感信息<br>
	* </blockquote>
	*/
	public Recv servUA52(String certName, String sensInfo) {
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
			if((ret=api.start("UA52", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sensInfo", sensInfo)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setEncKey(api.getString("encKey"));
			recv.setEncInfo(api.getString("encInfo"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* UA53	敏感数据解密(银联无卡支付)
	* @param certName	证书名称
	* @param encKey	       公钥加密的保护密钥
	* @param encInfo    保护密钥加密的敏感信息
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	*           {@link Recv#getSensInfo()}	:	敏感信息明文<br>
	* </blockquote>
	*/
	public Recv servUA53(String certName, String encKey, String encInfo) {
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
			if((ret=api.start("UA53", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("encKey", encKey)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("encInfo", encInfo)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSensInfo(api.getString("sensInfo"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UA60 产生密钥
	 * 
	 * @param algorithm(ASCII)
	 *            密钥的算法类型：SM4，SM2，RSA DES64， DES128，DES192,AES128，AES192，AES256;
	 * @param keySize(NUM)
	 *            密钥长度
	 * @param exponent(HEX)
	 *            RSA的公钥指数，一般为 3 或 65537
	 * @return 返回 {@link Recv} :对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getKeyValue()} : 算法为对称算法时存在,指定长度的 LMK 保护的对称密钥 ZEK<br>
	 *         {@link Recv#getPublicKey()} : 算法为非对称算法时存在,公钥明文，SM2 格式为 X+Y ，RSA 格式为
	 *         DER<br>
	 *         {@link Recv#getPrivateKey()} : 可选，算法为非对称算法时存在,LMK 加密的私钥密文<br>
	 *         {@link Recv#getCheckValue()} : 密钥校验值<br>
	 *         </blockquote>
	 */
	public Recv servUA60(String algorithm, Integer keySize, String exponent) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			String tmpAlgorithm = algorithm.trim().toUpperCase();

			if ((ret = api.start("UA60", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algorithm", tmpAlgorithm)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("keySize", keySize)) != 0)
				recv.setResponseCode(ret);
			if ("RSA".equals(tmpAlgorithm) == true || "SM2".equals(tmpAlgorithm) == true) {
				if ((ret = api.setString("exponent", exponent)) != 0)
					recv.setResponseCode(ret);
			}
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setKeyValue(api.getString("keyValue"));
			recv.setPrivateKey(api.getString("privateKey"));
			recv.setPublicKey(api.getString("publicKey"));
			recv.setCheckValue(api.getString("checkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA61 加解密
	 * 
	 * @param algorithm(ASCII)
	 *            密钥的算法类型：SM4，SM2，RSA DES64， DES128，DES192,AES128，AES192，AES256;
	 * @param operationMode(NUM)
	 *            操作模式：1 – 加密 ,2 – 解密
	 * @param keyValue(HEX)
	 *            LMK 保护的密钥。非对称算法加密时，该密钥为公钥明文。
	 * @param inputData(BYTE)
	 *            待操作的数据
	 * @param mode(ASCII)
	 *            对称密钥使用的运算模式：ECB/CBC/GCM/CTR
	 * @param iv(HEX)
	 *            对称密钥的初始向量
	 * @return 返回 {@link Recv} :对象 获取响应信息：
	 * 
	 *         <blockquote> {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getOutputData()} : 加密或解密后的数据<br>
	 *         {@link Recv#getIv()} : 可选，对称算法运算后的 IV向量值<br>
	 *         </blockquote>
	 */
	public Recv servUA61(String algorithm, Integer operationMode, String certName, String groupID, String certApp,
			String keyValue, byte[] inputData, String mode, String iv) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			String tmpMode = null;
			String tmpAlgorithm = algorithm;

			if (algorithm == null) {
				logger.error("不存在算法标示[tmpAlgorithm]");
			} else {
				tmpAlgorithm = algorithm.trim().toUpperCase();
			}
			if (tmpAlgorithm.indexOf("DES") == 0 || tmpAlgorithm.indexOf("AES") == 0
					|| tmpAlgorithm.indexOf("SM4") == 0) {
				if (mode == null) {
					tmpMode = "ECB";
				} else {
					tmpMode = mode.trim().toUpperCase();
				}
			}

			if ((ret = api.start("UA61", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algorithm", tmpAlgorithm)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("operationMode", operationMode)) != 0)
				recv.setResponseCode(ret);
			if ("RSA".equals(algorithm) || operationMode == 2) {

				if (certName.length() > 0) {
					if ((ret = api.setString("certName", certName)) != 0)
						recv.setResponseCode(ret);
					if ((ret = api.setString("groupID", groupID)) != 0)
						recv.setResponseCode(ret);
					if ((ret = api.setString("certApp", certApp)) != 0)
						recv.setResponseCode(ret);
				} else {
					if ((ret = api.setString("keyValue", keyValue)) != 0)
						recv.setResponseCode(ret);
				}
			} else {
				if ((ret = api.setString("keyValue", keyValue)) != 0)
					recv.setResponseCode(ret);
			}

			if ((ret = api.setByte("inputData", inputData, inputData.length)) != 0)
				recv.setResponseCode(ret);
			if (tmpAlgorithm.indexOf("DES") == 0 || tmpAlgorithm.indexOf("AES") == 0
					|| tmpAlgorithm.indexOf("SM4") == 0) {
				if ((ret = api.setString("mode", tmpMode)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("iv", iv)) != 0)
					recv.setResponseCode(ret);
			}
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setOutputData(api.getByte("outputData"));
			if (tmpAlgorithm.indexOf("DES") == 0 || tmpAlgorithm.indexOf("AES") == 0
					|| tmpAlgorithm.indexOf("SM4") == 0) {
				recv.setIv(api.getString("iv"));
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA62 签名验签
	 * 
	 * @param algorithm(ASCII)
	 *            算法标识：SM2 / RSA
	 * @param operationMode(NUM)
	 *            操作模式：1 – 签名,2 – 验签
	 * @param userID(HEX)
	 *            用户ID,该值只能为有效值或者为空值
	 * @param keyValue(HEX)
	 *            LMK 保护的密钥。验签时，该密钥为公钥明文。
	 * @param data(BYTE)
	 *            待签名验签的数据
	 * @param sign(HEX)
	 *            验签用的签名值
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 签名时返回的签名值<br>
	 *         </blockquote>
	 */
	public Recv servUA62(String algorithm, Integer operationMode, String certName, String groupID, String certApp,
			String userID, String keyValue, byte[] data, String sign) {
		try {
			int ret = 0;
			String tmpAlgorithm = algorithm.trim().toUpperCase();
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA62", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algorithm", tmpAlgorithm)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("operationMode", operationMode)) != 0)
				recv.setResponseCode(ret);
			if ("RSA".equals(algorithm) || operationMode == 2) {

				if (certName.length() > 0) {
					if ((ret = api.setString("certName", certName)) != 0)
						recv.setResponseCode(ret);
					if ((ret = api.setString("certApp", certApp)) != 0)
						recv.setResponseCode(ret);
				} else {
					if ((ret = api.setString("keyValue", keyValue)) != 0)
						recv.setResponseCode(ret);
				}
			} else {
				if ((ret = api.setString("keyValue", keyValue)) != 0)
					recv.setResponseCode(ret);
			}
			
			if ((ret = api.setString("userID", userID)) != 0)
				recv.setResponseCode(ret);
			
			if ((ret = api.setByte("data", data, data.length)) != 0)
				recv.setResponseCode(ret);
			if (operationMode == 2) {
				if ((ret = api.setString("sign", sign)) != 0)
					recv.setResponseCode(ret);
			}
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (operationMode == 1) {
				recv.setSign(api.getByte("sign"));
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA63 数据摘要（HASH）
	 * 
	 * @param hashID(ASCII)
	 *            数据摘要算法： SM3 / MD5 / SHA1 / SHA224 / SHA256 / SHA384 / SHA512
	 * @param data(BYTE)
	 *            待计算的数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getHash()} : 数据的 HASH 值<br>
	 *         </blockquote>
	 */
	public Recv servUA63(String hashID, byte[] data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA63", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("hashID", hashID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setByte("data", data, data.length)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setHash(api.getString("hash"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA64 消息认证码（MAC & HMAC）
	 * 
	 * @param hashID(ASCII)
	 *            数据摘要算法：SM3 / MD5 / SHA1 / SHA224 / SHA256 / SHA384 / SHA512
	 * @param operationMode(NUM)
	 *            操作类型：1 – 生成 MAC,2 – 验证 MAC
	 * @param data(BYTE)
	 *            待计算的数据
	 * @param algorithm(ASCII)
	 *            密钥的算法类型： SM4， SM2 DES64，DES128，DES192 AES128，AES192，AES256
	 * @param keyValue(HEX)
	 *            LMK 加密的密钥值，SM2 时为公钥明文
	 * @param userID(HEX)
	 *            可选，SM3WithSM2 时的用户标识值
	 * @param mac(HEX)
	 *            可选,当operationMode为2时存在.
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()}: 响应描述<br>
	 *         {@link Recv#getMac()} : MAC值<br>
	 * 
	 *         </blockquote>
	 */
	public Recv servUA64(String hashID, Integer operationMode, byte[] data, String algorithm, String keyValue,
			String userID, String mac) {
		try {
			int ret = 0;
			String tmpAlgorithm = algorithm.trim().toUpperCase();
			String tmpHashID = hashID.trim().toUpperCase();
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA64", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("hashID", tmpHashID)) != 0)
				recv.setResponseCode(ret);
			if ((api.setInteger("operationMode", operationMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setByte("data", data, data.length)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algorithm", tmpAlgorithm)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyValue", keyValue)) != 0)
				recv.setResponseCode(ret);
			if (operationMode == 2) {
				if ((ret = api.setString("mac", mac)) != 0)
					recv.setResponseCode(ret);
			}
			if ("SM2".equals(tmpAlgorithm) == true && "SM3".equals(tmpHashID) == true) {
				if ((ret = api.setString("userID", userID)) != 0)
					recv.setResponseCode(ret);
			}
			if (operationMode == 2) {
				if ((api.setString("mac", mac)) != 0)
					recv.setResponseCode(ret);
			}
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (operationMode == 1) {
				recv.setMac(api.getString("mac"));
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA65 下发证书
	 * 
	 * @param name
	 *            证书名称
	 * @param certApp
	 *            证书格式
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCertificate()} : 证书值<br>
	 *         </blockquote>
	 */
	public Recv servUA65(String certName, String certApp) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA65", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertData(api.getString("certData"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UA70 生成本行报文
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 数字签名<br>
	 *         </blockquote>
	 */
	public Recv servUA70(String pix, String bankID, String certVersion, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA70", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA71 解析他行绑定报文
	 * 
	 * @param pix
	 *            应用ID
	 * @param mode
	 *            模式
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @param sign
	 *            数字签名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCertDN()} : 证书拥有者信息<br>
	 *         {@link Recv#getCertSN()} : 证书序列号<br>
	 *         {@link Recv#getCertEffdate()} : 证书起始时间<br>
	 *         {@link Recv#getCertInvdate()} : 证书结束时间<br>
	 *         {@link Recv#getCertBuf()} : 公钥证书<br>
	 *         </blockquote>
	 */
	public Recv servUA71(String pix, int mode, String bankID, String certVersion, String data, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA71", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertDN(api.getString("certDN"));
			recv.setCertSN(api.getString("certSN"));
			recv.setCertEffdate(api.getString("certEffdate"));
			recv.setCertInvdate(api.getString("certInvdate"));
			recv.setCertBuf(api.getString("certBuf"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA72 数字签名加签
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 数字签名<br>
	 *         </blockquote>
	 */
	public Recv servUA72(String pix, String bankID, String certVersion, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String hash;
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			recv = this.servUA75(pix, bankID, certVersion);
			if (recv.getResponseCode() != 0)
				return recv;
			else
			{
				String hashID;
				hashID = recv.getHashID();
				
				switch(Integer.valueOf(hashID)){
					case	2:{
						SM3 sm3 = new SM3();
						final byte[] publicKey = UnionStr.aschex_to_bcdhex((String)recv.getPkValue());
						hash = UnionStr.bcdhex_to_aschex(sm3.DigestForSM2SignWithPK(
								data.getBytes(), "1234567812345678".getBytes(), publicKey));
						break;
					}
					default:
					{
						recv.setResponseCode(-1);
						recv.setResponseRemark("hashID错误");
						return recv;
					}
				}
			}
	
			if ((ret = api.start("UA72", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", hash)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA73 数字签名核签
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @param data
	 *            签名数据
	 * @param sign
	 *            数字签名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         </blockquote>
	 */
	public Recv servUA73(String pix, String bankID, String certVersion, String data, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String hash;
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			recv = this.servUA75(pix, bankID, certVersion);
			if (recv.getResponseCode() != 0)
				return recv;
			else
			{
				String hashID;
				hashID = recv.getHashID();
				
				switch(Integer.valueOf(hashID)){
					case	2:{
						SM3 sm3 = new SM3();
						final byte[] publicKey = UnionStr.aschex_to_bcdhex((String)recv.getPkValue());
						hash = UnionStr.bcdhex_to_aschex(sm3.DigestForSM2SignWithPK(
								data.getBytes(), "1234567812345678".getBytes(), publicKey));
						break;
					}
					default:
					{
						recv.setResponseCode(-1);
						recv.setResponseRemark("hashID错误");
						return recv;
					}
				}
			}
			
			if ((ret = api.start("UA73", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", hash)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA74 解析他行绑定报文(不验证签名数据)
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param mode
	 * 			模式  0:新增  1:变更 2:撤销
	 * @param certVersion
	 *            证书版本号
	 * @param sign
	 *            数字签名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         </blockquote>
	 */
	public Recv servUA74(String pix, String bankID, int mode,String certVersion, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA74", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA75 获取证书算法类型及公钥
	 * 
	 * @param pix
	 *            应用ID
	 * @param bankID
	 *            参与行机构号
	 * @param certVersion
	 *            证书版本号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         </blockquote>
	 */
	public Recv servUA75(String pix, String bankID, String certVersion) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA75", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pix", pix)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setHashID(api.getString("HashID"));
			recv.setPkValue(api.getString("pkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UA81 数字签名
	 * 
	 * @param keyName
	 *            密钥名称
	 * @param data
	 *            签名数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 签名结果<br>
	 *         </blockquote>
	 */
	public Recv servUA81(String certName, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA81", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA82 数字验签
	 * 
	 * @param keyName
	 *            密钥名称
	 * @param data
	 *            签名数据
	 * @param sign
	 *            签名结果
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         </blockquote>
	 */
	public Recv servUA82(String certName, String data, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA82", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA83 敏感信息加密
	 * 
	 * @param keyName
	 *            密钥名称
	 * @param plainData
	 *            敏感信息
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCipherData()} : 敏感信息密文<br>
	 *         </blockquote>
	 */
	public Recv servUA83(String certName, String plainData) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA83", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("plainData", plainData)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCipherData(api.getByte("cipherData"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * EA64 敏感信息解密
	 * 
	 * @param keyName
	 *            密钥名称
	 * @param cipherData
	 *            敏感信息密文
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getPlainData()} : 敏感信息明文<br>
	 *         </blockquote>
	 */
	public Recv servUA84(String certName, String cipherData) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA84", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("cipherData", cipherData)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setPlainData(api.getByte("plainData"));			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* U010	签发证书（UAS生成公私钥）
	* @param rootCertName	128A	颁发证书名称
	* @param certAlg	3A	证书算法	RSA
	* @param pkModuleLen	公钥模长	certAlg =RSA 时存在，1024/2048/4096
	* @param pkExponent	5N	公钥指数	certAlg =RSA 时存在
	* @param pfxPwd	6A	证书口令	certAlg =RSA时存在
	* @param hashAlg	1N	摘要算法	0=SHA_1,1=SHA_256,
	* @param validDays	6N	有效天数
	* @param userDN	256A	证书DN	优先此域
	* @param countryName	40A	国家	userDN为空时采用
	* @param stateOrProvinceName	40A	省份	userDN为空时采用
	* @param localityName	40A	城市	userDN为空时采用
	* @param organizationName	40A	单位	userDN为空时采用
	* @param organizationalUnitName	40A	部门	userDN为空时采用
	* @param commonName	80A	用户名	UserDN为空时采用
	* @param email	80A	邮件	userDN为空时采用
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getCertInfo()}	:	证书内容，base64格式<br>
	* </blockquote>
	*/
	public Recv servU010(String rootCertName,String certAlg
			,String pkModuleLen,String pkExponent,String pfxPwd
			,Integer hashAlg,String validDays,String userDN
			,String countryName,String stateOrProvinceName
			,String localityName,String organizationName
			,String organizationalUnitName,String commonName,String email) {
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
			if((ret=api.start("U010", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("rootCertName", rootCertName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certAlg", certAlg)) != 0)
				recv.setResponseCode(ret);
			if("RSA".equals(certAlg) == true) {
				if((ret =api.setString("pkModuleLen", pkModuleLen)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("pkExponent", pkExponent)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("pfxPwd", pfxPwd)) != 0)
					recv.setResponseCode(ret);
			}
			if((ret =api.setInteger("hashAlg", hashAlg)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("validDays", validDays)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("userDN", userDN)) != 0)
				recv.setResponseCode(ret);
			if("".equals(userDN) == true || userDN == null) {
				if((ret =api.setString("countryName", countryName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("stateOrProvinceName", stateOrProvinceName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("localityName", localityName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("organizationName", organizationName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("organizationalUnitName", organizationalUnitName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("commonName", commonName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("email", email)) != 0)
					recv.setResponseCode(ret);
			}
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertInfo(api.getString("certInfo"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	/**
	* U011	签发证书（证书请求文件）
	* @param rootCertName	128A	颁发证书名称
	* @param reqInfo	4096A	证书请求文件
	* @param validDays	6N	有效天数
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getCertInfo()}	:	证书内容，base64格式<br>
	* </blockquote>
	*/
	public Recv servU011(String rootCertName,byte[] reqInfo,String validDays) {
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
			if((ret=api.start("U011", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("rootCertName", rootCertName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setByte("reqInfo", reqInfo, reqInfo.length)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("validDays", validDays)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertInfo(api.getString("certInfo"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U014	数字信封打包
	* @param certName	128A	签发证书	根证书，验证公钥证书合法性 
	* @param pkCert	4096A	公钥证书
	* @param data	4096H	加密数据
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getPkcs7Env()}	:	PKCS7加密数据信封	base64格式<br>
	* </blockquote>
	*/
	public Recv servU014(String certName,byte[] pkCert,byte[] data) {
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
			if((ret=api.start("U014", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setByte("pkCert", pkCert,pkCert.length)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setByte("data", data, data.length)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setPkcs7Env(api.getByte("pkcs7Env"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U015	数字信封解包
	* @param certName	128A	证书名称	解密公钥加密的密钥 
	* @param pkcs7Env	8192A	PKCS7加密数据信封
	* @param data	4096H	加密数据
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getData()}	:	明文数据<br>
	* </blockquote>
	*/
	public Recv servU015(String certName,byte[] pkcs7Env) {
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
			if((ret=api.start("U015", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setByte("pkcs7Env", pkcs7Env, pkcs7Env.length)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setData(api.getByte("data"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U016	数字信封解包
	* @param certName	128A	证书名称	
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getCertData()}	:	证书内容<br>
	* 			{@link Recv#getAlgFlag()}	:	算法标识<br>
	* </blockquote>
	*/
	public Recv servU016(String certName) {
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
			if((ret=api.start("U016", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertData(api.getString("certData"));
			recv.setAlgFlag(api.getString("algFlag"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U017	数字证书签名
	* @param certName	数字证书名称
	* @param certApp	数字证书应用
	* @param hashID	摘要算法标识
	* @param userID	用户ID,SM3摘要时存在
	* @param dataType	数据类型
	* @param data	签名数据原文
	* @param hashFlag	摘要标识
	* @param exportFlag	摘要结果输出标识
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}	:	签名结果<br>
	* </blockquote>
	*/
	public Recv servU017(String certName, String certApp, String hashID, String userID, String dataType, 
			String data, String hashFlag, String exportFlag) {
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
			if((ret=api.start("U017", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("hashID", hashID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("userID", userID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			api.setString("hashFlag", hashFlag);
			api.setString("exportFlag", exportFlag);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign", "").getBytes());
			recv.sethashData(api.getString("hashData", ""));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	/**
	* U018	数字证书核签
	* @param mode	模式
	* @param certName	数字证书名称
	* @param certApp	数字证书应用
	* @param certData	公钥证书内容
	* @param hashID	摘要算法标识
	* @param userID	用户ID,SM3摘要时存在
	* @param dataType	数据类型
	* @param data	签名数据原文
	* @param sign	待验证的签名结果
	* @param hashFlag 摘要标识
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servU018(String mode, String certName, String certApp, String certData, String hashID,
			String userID, String dataType, String data, String sign, String hashFlag) {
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
			if((ret=api.start("U018", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certData", certData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("hashID", hashID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("userID", userID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			api.setString("hashFlag", hashFlag);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U019	获取公钥证书内容
	* @param certName	数字证书名称
	* @param certApp	数字证书应用
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getCertData()}	:	公钥证书内容<br>
	* </blockquote>
	*/
	public Recv servU019(String certName, String certApp) {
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
			if((ret=api.start("U019", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertData(api.getString("certData", ""));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U020	更新SSL证书
	* @param oldCertContent	4095A	旧证书内容	待更新的证书内容，base64编码
	* @param reqCertContent	4095A	请求文件内容	新证书的请求文件内容，base64编码
	* @param data	1024H	原文	签名数据的原文扩展后的HEX码
	* @param sign	1024H	签名结果	私钥签名后的结果扩展后的HEX码（旧证书私钥签名）
	* @param startTime	16N	证书起始时间	UTC时间戳，如1525918396
	* @param endTime	16N	证书失效时间	UTC时间戳，如1635218396
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getCertData()}	:	证书内容<br>
	* 			{@link Recv#getNewCertContent()}	:	新签发后的证书内容    旧证书验证成功且签名验证成功后签发得到的新证书，base64编码<br>
	* </blockquote>
	*/
	public Recv servU020(String oldCertContent,String reqCertContent,byte[] data,byte[] sign,String startTime,String endTime) {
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
			if((ret=api.start("U020", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("oldCertContent", oldCertContent)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("reqCertContent", reqCertContent)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setByte("data", data,data.length)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setByte("sign", sign,sign.length)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("startTime", startTime)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("endTime", endTime)) != 0)
				recv.setResponseCode(ret);
			
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setNewCertContent(api.getString("newCertContent"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U01A	解析公钥证书内容
	* @param certData	公钥证书内容
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getUserDN()}	:	公钥证书的用户DN<br>
	* 			{@link Recv#getSerialNum()}	:	证书序列号<br>
	* 			{@link Recv#getIssuserDN()}	:	证书颁发者DN<br>
	* 			{@link Recv#getStartTime()}	:	证书生效时间<br>
	* 			{@link Recv#getEndTime()}	:	证书失效日期<br>
	* 			{@link Recv#getAlgorithmID()}	:	算法标识<br>
	* 			{@link Recv#getPkValue()}	:	证书公钥信息<br>
	* </blockquote>
	*/
	public Recv servU01A(String certData) {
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
			if((ret=api.start("U01A", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certData", certData)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setUserDN(api.getString("userDN", ""));
			recv.setSerialNum(api.getString("serialNum", ""));
			recv.setIssuserDN(api.getString("issuserDN", ""));
			recv.setStartTime(api.getString("startTime", ""));
			recv.setEndTime(api.getString("endTime", ""));
			recv.setAlgorithmID(api.getString("algorithmID", ""));
			recv.setPkValue(api.getString("pkValue", ""));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UA90 公钥加密的密钥转lmk加密
	 * 
	 * @param asyKeyName
	 *            非对称密钥名称
	 * @param application
	 *            节点ID
	 * @param keyByPk
	 *            公钥加密的密文
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getkeyValue()} : keyValue<br>
	 *         {@link Recv#getcheckValue()}: checkValue<br>
	 *         {@link Recv#getkeyType()} : keyType<br>
	 *         {@link Recv#getkeyName()} : keyName<br>
	 *         </blockquote>
	 **/

	public Recv servUA90(String asyKeyName, String application, String nodeID, String keyByPk) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA90", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("asyKeyName", asyKeyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("application", application)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("nodeID", nodeID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyByPk", keyByPk)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setKeyValue(api.getString("keyValue"));
			recv.setCheckValue(api.getString("checkValue"));
			recv.setKeyType(api.getString("keyType"));
			recv.setKeyName(api.getString("keyName"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA91 导入证书
	 * 
	 * @param fileName
	 *            证书文件名
	 * @param cert
	 *            证书内容
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         </blockquote>
	 **/

	public Recv servUA91(String fileName, String cert, String version) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA91", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("fileName", fileName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("cert", cert)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("version", version)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA92 导出证书
	 * 
	 * @param fileName
	 *            证书文件名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getcert()} : cert<br>
	 *         {@link Recv#getversion()} : version<br>
	 *         </blockquote>
	 **/

	public Recv servUA92(String fileName) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA92", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("fileName", fileName)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCert(api.getString("cert"));
			recv.setVersion(api.getString("version"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA93 公钥加密对称密钥
	 * 
	 * @param asyKeyName
	 *            非对称密钥名称
	 * @param keyName
	 *            对称密钥名称
	 * @param keyType
	 *            密钥类型
	 * @param keyLen
	 *            密钥长度
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getkeyValue()} : keyValue<br>
	 *         {@link Recv#getcheckValue()} : checkValue<br>
	 *         {@link Recv#getkeyByPk()} : keyByPk<br>
	 *         </blockquote>
	 **/

	public Recv servUA93(String asyKeyName, String keyName, String keyType, String keyLen) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA93", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("asyKeyName", asyKeyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyLen", keyLen)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setKeyValue(api.getString("keyValue"));
			recv.setCheckValue(api.getString("checkValue"));
			recv.setKeyByPk(api.getString("keyByPk"));
			// recv.setmac(api.getString("checkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA94 签名
	 * 
	 * @param asyKeyName
	 *            非对称密钥名称
	 * @param data
	 *            签名数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getsign()} : sign<br>
	 *         {@link Recv#getversion()} : version<br>
	 *         </blockquote>
	 **/

	public Recv servUA94(String keyName, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA94", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			recv.setVersion(api.getString("version"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA95 验签
	 * 
	 * @param keyName
	 *            非对称密钥名称
	 * @param data
	 *            签名数据
	 * @param sign
	 *            签名结果
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         </blockquote>
	 **/

	public Recv servUA95(String keyName, String data, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA95", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	/**
	 * UA96 公钥加密数据
	 * 
	 * @param keyName
	 *            非对称密钥名称
	 * @param dataFillMode
	 *            数据补位方式
	 * @param plainData
	 *            明文数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCipherData()} : 响应描述<br>
	 *         </blockquote>
	 **/

	public Recv servUA96(String keyName, int dataFillMode, String plainData) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UA96", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("dataFillMode", dataFillMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("plainData", plainData)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCipherData(api.getString("cipherData").getBytes());
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	/**
	 * UAC0 获取本行证书信息
	 * 
	 * @param bankID
	 *            证书名称
	 * @param certVersion
	 *            证书格式
	 * @param alg
	 *  		  算法标识 可选，默认为0  0：国际 1：国密
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCertificate()} : 证书值<br>
	 *         {@link Recv#getIssuserDN()} : 发行者DN<br>
	 *         {@link Recv#getUserDN()} : 拥有者DN<br>
	 *         {@link Recv#getSN()} : 证书SN<br>
	 *         {@link Recv#getEffectiveDate()} : 证书生效日期<br>
	 *         {@link Recv#getExpirationDate()} : 证书失效日期<br>
	 *         {@link Recv#getAlg()} : 证书算法<br>
	 *         {@link Recv#getPkValue()} : 证书公钥值<br>
	 *         </blockquote>
	 */
	public Recv servUAC0(String bankID, String certVersion, int alg) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAC0", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			api.setInteger("alg", alg);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setIssuserDN(api.getString("issuserDN"));
			recv.setUserDN(api.getString("userDN"));
			recv.setSN(api.getString("SN"));
			recv.setEffectiveDate(api.getString("effectiveDate"));
			recv.setExpirationDate(api.getString("expirationDate"));
			recv.setAlg(api.getString("alg"));
			recv.setPkValue(api.getString("pkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	/**
	 * UAC1 数字签名（detach pkcs7）
	 * 
	 * @param bankID
	 *            证书名称
	 * @param certVersion
	 *            证书格式
	 * @param data
	 * 			签名数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 数字签名<br>
	 *         {@link Recv#getLenOfsign()} : 数字签名长度<br>
	 *         {@link Recv#getUserDN()} : 拥有者DN<br>
	 *         {@link Recv#getSN()} : 证书SN<br>
	 *         </blockquote>
	 */
	public Recv servUAC1(String bankID, String certVersion, int alg, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAC1", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			api.setString("alg", alg+"");
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			recv.setLenOfsign(api.getString("lenOfsign"));
			recv.setUserDN(api.getString("userDN"));
			recv.setSN(api.getString("SN"));
			recv.setEffectiveDate(api.getString("effectiveDate"));
			recv.setExpirationDate(api.getString("expirationDate"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UAC2 数字验签（detach pkcs7）
	 * 
	 * @param isVerify
	 *            校验标识  	可选，默认为 1 0：不校验他行证书合法性  1：用根证书校验他行证书合法性
	 * @param len
	 * 			原始数据长度
	 * @param data
	 * 			签名数据
	 * @param sign
	 * 			数字签名  Base64格式的pkcs7签名
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCertBuf()} : 他行证书内容<br>
	 *         {@link Recv#getAlg()} : 他行证书算法<br>
	 *         {@link Recv#getUserDN()} : 拥有者DN<br>
	 *         {@link Recv#getSN()} : 证书SN<br>
	 *         {@link Recv#getResult()} : 验签结果<br>
	 *         </blockquote>
	 */
	public Recv servUAC2(int isVerify,String data,String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAC2", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			api.setString("isVerify", isVerify+"");
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCertBuf(api.getString("certBuf"));
			recv.setAlg(api.getString("alg"));
			recv.setUserDN(api.getString("userDN"));
			recv.setSN(api.getString("SN"));
			recv.setResult(api.getString("result"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UAC3 校验证书是否在CRL中
	 * 
	 * @param certInfo
	 *            他行证书内容  Base64格式
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getResult()} : 验签结果<br>
	 *         </blockquote>
	 */
	public Recv servUAC3(String certInfo) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAC3", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certInfo", certInfo)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setResult(api.getString("result"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}	
	
	/**
	 * UAD0 获取证书算法及公钥
	 * 
	 * @param bankID
	 *            机构号
	 * @param certVersion
	 *            版本号
	 *    
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getAlgFlag()} : 算法标识<br>
	 *         {@link Recv#getPkValue()} : 公钥值<br>
	 *         </blockquote>
	 */
	public Recv servUAD0(String bankID, String certVersion) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAD0", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setAlgFlag(api.getString("algFlag"));
			recv.setPkValue(api.getString("pkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UAD1 证书签名（SM2算法 PKCS7 Dettacched）
	 * 
	 * @param bankID
	 *            机构号
	 * @param certVersion
	 *            版本号
	 * @param dataType
	 * 			      数据类型
	 * @param data
	 *            待签名数据
	 * @param signType
	 *            签名数据结果
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getSign()} : 算法标识<br>       
	 *         </blockquote>
	 */
	
	public Recv servUAD1(String bankID, String certVersion, Integer dataType, byte[] data, Integer signType) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
		
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			
			String strData = "";
			Integer mdataType;
			
			if (!dataType.equals("10") && data.length > 4096) // 数据超长在接口内计算摘要
			{
				recv = this.servUAD0(bankID, certVersion);
				if (recv.getResponseCode() != 0)
					return recv;
				
				int alg =  Integer.parseInt(recv.getAlgFlag());
				String pkValue = "";
				byte[] pk = null;
				byte[] tmpData = null;
						
				if (alg == 1)
				{
					pkValue = recv.getPkValue();
					pk = UnionStr.aschex_to_bcdhex(pkValue);
				}
				
				if (dataType.equals("1"))
					tmpData = UnionStr.aschex_to_bcdhex(new String(data));
				else if (dataType.equals("3"))
					tmpData = Base64.getDecoder().decode(data.toString());
				else
					tmpData = data;
				
				MessageDigest md = null;
				byte[] digest = null;
				
				switch(alg)
				{
					case 0:
							try {
								md = MessageDigest.getInstance("SHA1");
								digest = md.digest(tmpData);
							} catch (NoSuchAlgorithmException nsae) {
								nsae.printStackTrace();
							}
							break;
					default:
							SM3 sm3 = new SM3();
							digest = sm3.DigestForSM2SignWithPK(tmpData, "1234567812345678".getBytes(), pk);
				}
				strData  = UnionStr.bcdhex_to_aschex(digest);
				mdataType = 10;
			}
			else if (dataType.equals("0"))
			{
				strData = UnionStr.bcdhex_to_aschex(data);
				mdataType = 1;
			}
			else 
			{
				strData = new String(data);
				mdataType = dataType;
			}
			
			if ((ret = api.start("UAD1", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("dataType", mdataType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", strData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("signType", signType)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getString("sign").getBytes());
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UAD2 证书核签
	 * 
	 * @param dataType
	 * 			      数据类型
	 * @param data
	 *            待签名数据
	 * @param signType
	 *            签名数据结果
	 * @param sign
	 *            p7签名数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>      
	 *         </blockquote>
	 */
	
	public Recv servUAD2(Integer dataType, String data, Integer signType, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAD2", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("signType", signType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			//recv.setSign(api.getString("sign"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U012	数字签名加签
	* @param certName	证书名称
	* @param certApp	证书应用 可选，默认为DC
	* @param dataType	签名数据类型  可选，默认为1	 0：asc字符串  1：扩展的HEX字符串 3：base64编码数据
	* @param data		签名数据
	* @param hashID		摘要标识
	* @param flag		PKCS7签名标识
	* @param algorithmID	摘要算法标识
	*					1：sha1算法
	*					2：SM3WithSM2
	*					3：SM3算法（不需要userID以及公钥）
	*					4：SHA256WithRSA
	*					11：SHA1WithRSA
	*					256：sha256算法
	*					512：sha512算法
	* @param userID 	用户ID 当hashID=0,,algorithm=2时，存在, 默认为“1234567812345678”
	* @param exportF	输出标识	可选，默认为3  1：十六进制数		3：base64编码
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}		:		签名结果<br>
	* </blockquote>
	*/
	public Recv servU012(String certName, String certApp, byte[] data, String dataType, 
			Integer hashID,String flag,String algorithmID, String userID, String exportFlag) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			final byte[] hash;
			String alg = null;
			byte[] tmpData = null;
			/*
			* userInfo、sysID、appID可供用户自定
			* userInfo: 不指定则由API自动生成；
			* sysID、appID: 不指定则采用配置文件中的设定
			*/
			String userInfo = "";
			String sysID = "";
			String appID = "";
			
			if (dataType==null || dataType.equals(""))
				dataType = "1";
			if ((data.length > 4096) && (dataType.equals("0")))
			{
				tmpData = UnionStr.bcdhex_to_aschex(data).getBytes();
				dataType = "1";
			}
			else if ((data.length > 4096) && (dataType.equals("3")))
			{
				byte[] temp = Base64.getDecoder().decode(data);
				tmpData = UnionStr.bcdhex_to_aschex(temp).getBytes();
				dataType = "1";
			}
			else 
				tmpData = data;
			
			if (tmpData.length > 8192)
			{
				hashID = 1;
				recv = this.servU01C(certName,null,null,certApp);
				if(recv!=null) {
					if(recv.getResponseCode() != 0) 
						return recv;
				} else {
					return recv;
				}
				alg = recv.getHashID();
			}
			
			if((ret=api.start("U012", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			api.setString("certApp", certApp);
			
			//原文长度大于8192时，在API内做摘要
			if((tmpData.length > 8192))
			{
				if (alg.equals("RSA"))
				{
					MessageDigest digest;
					try {
						if (algorithmID == null || algorithmID.equals(""))
							algorithmID = "1";
						switch(algorithmID) {
						case "1":
						case "11":digest = MessageDigest.getInstance("SHA1");break;
						case "4":
						case "256":digest = MessageDigest.getInstance("SHA-256");break;
						case "512":digest = MessageDigest.getInstance("SHA-512");break;
						default:recv.setResponseCode(-1);
							recv.setResponseRemark("algorithmID is error.");
							return recv;
						}
						hash = digest.digest(UnionStr.aschex_to_bcdhex(new String(tmpData)));
						if((ret =api.setString("data", UnionStr.bcdhex_to_aschex(hash))) != 0)
							recv.setResponseCode(ret);
					} catch (NoSuchAlgorithmException e) {
						e.printStackTrace();
					}
				}
				else
				{
					SM3 sm3 = new SM3();
					if (algorithmID == null || algorithmID.equals(""))
						algorithmID = "2";
					switch(algorithmID) {
						case "2":
							final byte[] publicKey = UnionStr.aschex_to_bcdhex(recv.getPkValue());
							if(userID == null || userID.length() == 0)	//可选，默认为“1234567812345678”
								userID = "1234567812345678";
							hash = sm3.DigestForSM2SignWithPK(UnionStr.aschex_to_bcdhex(new String(tmpData)), userID.getBytes(), publicKey);break;
						case "3":
							hash = sm3.Digest(UnionStr.aschex_to_bcdhex(new String(tmpData)));break;
						default:recv.setResponseCode(-1);
						recv.setResponseRemark("algorithmID is error.");
						return recv;
					}
					if((ret =api.setString("data", UnionStr.bcdhex_to_aschex(hash))) != 0)
						recv.setResponseCode(ret);
				}
			}
			else {
				if((ret =api.setString("data", new String(tmpData))) != 0)
					recv.setResponseCode(ret);
			}
			
			api.setInteger("hashID", hashID);
			api.setString("flag", flag);
			api.setString("dataType", dataType);
			api.setString("algorithmID", algorithmID);
			api.setString("userID", userID);
			api.setString("exportFlag", exportFlag);
			
			if(exportFlag != null) {
				if((ret =api.setString("userID", userID)) != 0)
					recv.setResponseCode(ret);
			}

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}		
			
			recv.setSign(api.getByte("sign"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	/**
	* U013	数字签名核签
	* @param certName	128A	签发者证书名称	根证书，用于验证公钥证书的合法性 
	* @param certApp	16A		证书应用		可选，默认为DC
	* @param pkCert	4096A	公钥证书（签名者）	可选，pem格式,当sign中包含公钥证书时，不能传送
	* @param hashID	1N		摘要标识		可选，默认为0	0：内部做摘要	1：外部做摘要
	* @param algorithmID	3N	摘要算法标识	
	*					1：sha1算法
	*					2：SM3WithSM2
	*					3：SM3算法（不需要userID以及公钥）
	*					4：SHA256WithRSA
	*					11：SHA1WithRSA
	*					256：sha256算法
	*					512：sha512算法
	* @param data	8192H	签名数据
	* @param dataType	1N	待签名的数据类型	
	* 						可选，默认为1
	* 						0：ascii字符
	*						1：扩展HEX字符串
	*						3：base64编码数据
	* @param sign	4096H	数字签名
	* @param signType	1N	待验证的签名类型	
	* 						可选，默认为3
	* 						1：十六进制数
	* 						3：base64编码
	* @param userID 	用户ID 当hashID=0,,algorithm=2时，存在, 默认为“1234567812345678” 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servU013(String certName,String certApp, byte[] pkCert, Integer hashID, String algorithmID, 
			String userID, byte[] data, String dataType, byte[] sign, String signType) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			final byte[] hash;
			String alg = null;
			byte[] tmpData = null;
			
			/*
			* userInfo、sysID、appID可供用户自定
			* userInfo: 不指定则由API自动生成；
			* sysID、appID: 不指定则采用配置文件中的设定
			*/
			String userInfo = "";
			String sysID = "";
			String appID = "";
			
			if (dataType==null || dataType.equals(""))
				dataType = "1";
			if ((data.length > 4096) && (dataType.equals("0")))
			{
				tmpData = UnionStr.bcdhex_to_aschex(data).getBytes();
				dataType = "1";
			}
			else if ((data.length > 4096) && (dataType.equals("3")))
			{
				byte[] temp = Base64.getDecoder().decode(data);
				tmpData = UnionStr.bcdhex_to_aschex(temp).getBytes();
				dataType = "1";
			}
			else 
				tmpData = data;
			
			if (tmpData.length > 8192)
			{
				hashID = 1;
				if (pkCert != null && pkCert.length != 0)
					recv = this.servU01C(null,null,pkCert,null);
				else
				{
					if (signType.equals("1"))
					{
						byte[] signStr = UnionStr.aschex_to_bcdhex(new String(sign));
						String signtmp = Base64.getEncoder().encodeToString(signStr);
						recv = this.servU01C(null,signtmp.getBytes(),null,null);
					}
					else
						recv = this.servU01C(null,sign,null,null);
				}
				if(recv!=null) {
					if(recv.getResponseCode() != 0) 
						return recv;
				} else 
					return recv;
				alg = recv.getHashID();
			}
			
			if((ret=api.start("U013", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			api.setString("certApp", certApp);
			if (pkCert!=null && pkCert.length != 0)
				api.setByte("pkCert", pkCert,pkCert.length);

			if (tmpData.length > 8192)
			{
				if (alg.equals("RSA"))
				{
					MessageDigest digest;
					try {
						if (algorithmID == null || algorithmID.equals(""))
							algorithmID = "1";
						switch(algorithmID) {
						case "1":
						case "11":digest = MessageDigest.getInstance("SHA1");break;
						case "4":
						case "256":digest = MessageDigest.getInstance("SHA-256");break;
						case "512":digest = MessageDigest.getInstance("SHA-512");break;
						default:recv.setResponseCode(-1);
							recv.setResponseRemark("algorithmID is error.");
							return recv;
						}
						hash = digest.digest(UnionStr.aschex_to_bcdhex(new String(tmpData)));
						if((ret =api.setString("data", UnionStr.bcdhex_to_aschex(hash))) != 0)
							recv.setResponseCode(ret);
					} catch (NoSuchAlgorithmException e) {
						e.printStackTrace();
					}
				}
				else
				{
					SM3 sm3 = new SM3();
					if (algorithmID == null || algorithmID.equals(""))
						algorithmID = "2";
					switch(algorithmID) {
						case "2":
							final byte[] publicKey = UnionStr.aschex_to_bcdhex(recv.getPkValue());
							if(userID == null || userID.length() == 0)	//可选，默认为“1234567812345678”
								userID = "1234567812345678";
							hash = sm3.DigestForSM2SignWithPK(UnionStr.aschex_to_bcdhex(new String(tmpData)), userID.getBytes(), publicKey);break;
						case "3":
							hash = sm3.Digest(UnionStr.aschex_to_bcdhex(new String(tmpData)));break;
						default:recv.setResponseCode(-1);
						recv.setResponseRemark("algorithmID is error.");
						return recv;
					}
					if((ret =api.setString("data", UnionStr.bcdhex_to_aschex(hash))) != 0)
						recv.setResponseCode(ret);
				}
			}
			else
			{
				if((ret =api.setByte("data", tmpData, tmpData.length)) != 0)
					recv.setResponseCode(ret);
			}
			api.setString("dataType", dataType);
			if((ret =api.setByte("sign", sign, sign.length)) != 0)
				recv.setResponseCode(ret);

			api.setString("signType", signType);
			api.setString("userID", userID);
			api.setInteger("hashID", hashID);
			api.setString("algorithmID", algorithmID);
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U01C	获取p7签名中的算法及公钥
	* @param certName	128A	证书名称	
	* @param sign		4096H	p7签名
	* @param pkCert		4096H	公钥证书
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getHashID()}	:	算法标识<br>
	* 			{@link Recv#getPkValue()}	:	公钥<br>
	* </blockquote>
	*/
	public Recv servU01C(String certName,byte[] sign,byte[] pkCert, String certApp) {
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
			if((ret=api.start("U01C", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if(certName != null && certName.length() != 0)
			{
				if((ret =api.setString("certName", certName)) != 0)
					recv.setResponseCode(ret);
				api.setString("certApp", certApp);	
			}
			else if (sign != null && sign.length != 0)
			{
				if((ret =api.setByte("sign", sign,sign.length)) != 0)
					recv.setResponseCode(ret);
			}
			else
			{
				if((ret =api.setByte("pkCert", pkCert,pkCert.length)) != 0)
					recv.setResponseCode(ret);
			}
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setHashID(api.getString("hashID"));
			recv.setPkValue(api.getString("pkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	
	public Recv servUAH0(String bankID, String certVersion) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAH0", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setAlgFlag(api.getString("algFlag"));
			recv.setPkValue(api.getString("pkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	public Recv servUAH1(String bankID, String certVersion, String data, String dataType) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAH1", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			recv.setsign(api.getString("sign"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	public Recv servUAH2(String bankID, String certVersion, String data, String dataType, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAH2", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	public Recv servUAH3(String bankID, String certVersion, String data, String dataType) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAH3", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			recv.setsign(api.getString("sign"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	public Recv servUAH4(String bankID, String certVersion, String mode, String dataType,String data, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAH4", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("bankID", bankID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("certVersion", certVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			recv.setUserDN(api.getString("userDN")); 
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UAF0 公钥解密私钥加密的数据文件(遂宁社保接入)
	 * 
	 * @param pk
	 * 			      公钥
	 * @param format
	 *            公钥格式	可选，默认为0
	 *					0：X509格式的BASE64编码
	 *					1：DER编码
	 * @param fileName	
	 *            私钥加密的文件名 asc字符内容

	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br> 
	 *         {@link Recv#getPlainData()} : 数据明文<br>
	 *         </blockquote>
	 */
	
	public Recv servUAF0(String pk, Integer format, String fileName) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAF0", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("format", format)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pk", pk)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("fileName", fileName)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setPlainData(api.getByte("plainData"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UA06 数据文件解密 算法ECB,填充方式PKCS5(四川社保接入)
	 * 
	 * @param plainFile		明文文件名
	 * @param cipherFile	密文文件名
	 * @param keyValue		密钥值	lmk加密的密钥zek
	 * @param keyType		密钥类型	R:AES256-zek S:SM4-zek
	 * @return 返回 {@link Recv} 对象 获取响应信息：<br>
	 *         <blockquote> {@link Recv#getResponseCode()}} ：响应码<br>
	 *         {@link Recv#getResponseRemark()}} ：响应描述<br>
	 *         {@link Recv#getData()}} ：明文数据 </blockquote>
	 */

	public Recv servUA06WithFile(String plainFile, String cipherFile,String keyValue, String keyType) {
	    try {
	    	Recv recv = new Recv();
			// 读取文件到buffer中
		    FileInputStream in = null;
		    FileOutputStream out = null;
		    
    		in = new FileInputStream(cipherFile);
    		out = new FileOutputStream(plainFile);

	    	int peerLen = 512;
	    	byte[] inBuffer = new byte[peerLen];
	    	int totalLen = 0;
	    	totalLen = in.available();
	    	int num = 0;
	    	int curlen = 2048;
	    	int	paddingFlag = 0;
	    	if (totalLen % peerLen != 0)
	    		num = totalLen/peerLen+1;
	    	else
	    		num = totalLen/peerLen;
	    	for (int i = 0; i < num; i++)
	    	{
	    		if (i == num-1)
	    		{
	    			paddingFlag = 1;
	    			if (totalLen % peerLen != 0)
	    				curlen = totalLen % peerLen;
	    		}
	    		final byte[] buffer = curlen < peerLen ? new byte[curlen]:inBuffer;
	    		in.read(buffer);
	    		String data = UnionStr.bcdhex_to_aschex(buffer);
//	    		String data = new String(buffer);
	    		recv = servUA06(keyValue, keyType, paddingFlag, data, 1, 0, null);
	    		
	    		if (recv.getResponseCode() != 0)
	    			return recv;
	    		String odata = new String(recv.getData());
	    		
	    		final byte[] outBuffer = UnionStr.aschex_to_bcdhex(odata);
	    		out.write(outBuffer);
	    		
	    	}
	    	return recv;
	    } catch (Exception e) {
			return Recv.failed(e);
		}
		
	}
	
	


	/**
	 * UAF1 P7签名(四川社保接入)
	 * 
	 * @param serialNum
	 *				证书序列号
	 * @param data
	 * 				待签名数据
	 * @param dataType	
	 * 				data数据类型	可选，默认为0
							0：ASC 字符（默认）
							1：十六进制数
							3：base64编码
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br> 
	 *         {@link Recv#getSign()} : PKCS7签名<br>
	 *         </blockquote>
	 */
	
	public Recv servUAF1(String serialNum, byte[] data, Integer dataType) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAF1", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);
			if (dataType != 0) {
				if ((ret = api.setString("data", new String(data))) != 0)
					recv.setResponseCode(ret);
			} else {
				String tmpData = UnionStr.bcdhex_to_aschex(data);
				if ((ret = api.setString("data", new String(tmpData))) != 0)
					recv.setResponseCode(ret);
				dataType = 1;
			}
			if ((ret = api.setInteger("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setSign(api.getByte("sign"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UAF2 P7验签(四川社保接入)
	 * 
	 * @param data
	 *				待签名数据
	 * @param dataType
	 * 				data数据类型	可选，默认为0
							0：ASC 字符（默认）
							1：十六进制数
							3：base64编码
	 * @param sign	
	 * 				PKCS7签名	 Base64编码
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br> 
	 *         </blockquote>
	 */
	
	public Recv servUAF2(byte[] data, Integer dataType, String sign) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();

			String userInfo = "";
			String sysID = "";
			String appID = "";
			
			String strData = "";
			Integer mdataType = null;
			byte[] tmpData = null;
			
			String pkValue = "";
			byte[] pk = null;
			if (dataType != 11 && data.length > 4096)
			{
				recv = this.servU01C(sign,null);
				if (recv.getResponseCode() != 0)
					return recv;
				
				String alg = recv.getHashID();
						
				if (dataType == 1)
					tmpData = UnionStr.aschex_to_bcdhex(new String(data));
				else if (dataType == 3)
					tmpData = Base64.getDecoder().decode(data.toString());
				else
					tmpData = data;
					
				MessageDigest md = null;
				byte[] digest = null;
				
				if (alg.equals("RSA"))
				{	
					try {
						md = MessageDigest.getInstance("SHA-256");
						digest = md.digest(tmpData);
					} catch (NoSuchAlgorithmException nsae) {
						nsae.printStackTrace();
					}
				}
				else
				{
					pkValue = recv.getPkValue();
					pk = UnionStr.aschex_to_bcdhex(pkValue);
					
					SM3 sm3 = new SM3();
					digest = sm3.DigestForSM2SignWithPK(tmpData, "1234567812345678".getBytes(), pk);
				}
				strData  = UnionStr.bcdhex_to_aschex(digest);
				mdataType = 11;
			}
			else if (dataType == 0)
			{
				strData = UnionStr.bcdhex_to_aschex(data);
				mdataType = 1;
			}
			else 
			{
				strData = new String(data);
				mdataType = dataType;
			}
			
			
			if ((ret = api.start("UAF2", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);

			if ((ret = api.setString("data", strData)) != 0)
					recv.setResponseCode(ret);
			if ((ret = api.setInteger("dataType", mdataType)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UAF2 P7签名文件验签(四川社保接入)
	 * 
	 * @param dataFile
	 *				待签名数据文件名
	 * @param sign	
	 * 				PKCS7签名	 Base64编码
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br> 
	 *         </blockquote>
	 */
	
	public Recv servUAF2WithFile(String dataFile,Integer dataType, String sign) {
		try {
			
			Recv recv = new Recv();
			
			FileInputStream indata = null;
	
			indata = new FileInputStream(dataFile);
	
			int totalLen = indata.available();
			final byte[] data = new byte[totalLen];
			indata.read(data);
		
			recv = servUAF2(data, dataType, sign);
			
			if (indata != null) {
				indata.close();
			}
			
			return recv;
			
		} catch (Exception e) {
			return Recv.failed(e);
		}
		
	}	
	
	
	/**
	 * UAF3 公钥加密对称密钥(随机生成)(四川社保接入)
	 * 
	 * @param keyType
	 *            密钥算法类型
	 * @param serialNum
	 *            证书序列号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码
	 *         {@link Recv#getResponseRemark()}} ：响应描述 {@link Recv#getKeyByPK()} }
	 *         ：公钥加密的密钥密文<br>
	 *         {@link Recv#getKeyValue()}} ：密钥值 </blockquote>
	 */
	public Recv servUAF3(String keyType, String serialNum) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAF3", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setKeyByPK(api.getString("keyByPK"));
			recv.setKeyValue(api.getString("keyValue"));
			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * UA04 公钥加密的对称密钥转lmk加密(四川社保接入)
	 * 
	 * @param serialNum
	 *            证书序列号
	 * @param keyByPK
	 *            公钥加密的密文
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码
	 *         {@link Recv#getResponseRemark()}} ：响应描述 {@link Recv#getKeyValue()}}
	 *         ：密钥密文<br>
	 *         {@link Recv#getKeyType()}} ：密钥类型 </blockquote>
	 */
	public Recv servUAF4(String serialNum, String keyByPK) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAF4", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyByPK", keyByPK)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setKeyValue(api.getString("keyValue"));
			recv.setKeyType(api.getString("keyType"));
			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * UAF5 查询证书算法和公钥值(四川社保接入)
	 * 
	 * @param serialNum
	 *            证书序列号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()}} ：响应码 <br>
	 *         {@link Recv#getResponseRemark()}} ：响应描述 <br>
	 *         {@link Recv#getAlgFlag()}} ：算法标识 <br>
	 *         {@link Recv#getPkValue()}} ：公钥值 </blockquote>
	 */
	public Recv servUAF5(String serialNum) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/*
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("UAF5", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("serialNum", serialNum)) != 0)
				recv.setResponseCode(ret);
			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setAlgFlag(api.getString("algFlag"));
			recv.setPkValue(api.getString("pkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* U01C	获取签名和算法
	* @param sign	Pkcs7签名  可选，当certName不存在时存在
	* @param pkCert 证书内容 当certName和sign都不存在时存在
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getHashID()}	:	算法标识<br>
	* 			{@link Recv#getPkValue()}	:	公钥<br>
	* </blockquote>
	*/
	public Recv servU01C(String sign, String pkCert) {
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
			if((ret=api.start("U01C", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			

			if(sign != null)
			{
				if((ret =api.setString("sign", sign)) != 0)
					recv.setResponseCode(ret);
			}
			else
			{
				if((ret =api.setString("pkCert", pkCert)) != 0)
					recv.setResponseCode(ret);
			}

			
			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setHashID(api.getString("hashID", ""));
			recv.setPkValue(api.getString("pkValue", ""));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U023	上传pfx证书
	* @param rootCertName	根证书名称	可选，为空时，表示不验证证书链，不为空时，根证书用于验证证书链
	* @param appName		证书名称
	* @param customNumber	客户标识
	* @param certApp		证书应用	可选，默认DC：数字证书，PDF签名
	* @param certLevel		证书级别	可选，默认为1；	0：根证书	1：应用证书	2：用户证书
	* @param pfxPwd			证书口令	base64编码
	* @param zekValue		口令保护密钥密文
	* @param cryptpassward	证书密码密文
	* @param cryptKeyIndex	加密密钥索引值
	* @param certFileContext	证书文件内容
	* @param certFileName		证书文件名
	* @param importFlag		输入证书格式	可选，默认为3；	1：十六进制数	3：base64编码
	* @param overWrite	覆盖原证书标识
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servU023(String rootCertName, String appName, String customNumber, String certApp, String certLevel,
			String pfxPwd,String zekValue, String cryptpassward,String cryptKeyIndex,String certFileName,
			String certFileContext,String importFlag,Integer overWrite) {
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
			if((ret=api.start("U023", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			api.setString("rootCertName", rootCertName);
			api.setString("appName", appName);
			api.setString("customNumber", customNumber);
			api.setString("certApp", certApp);
			api.setString("certLevel", certLevel);
			if(pfxPwd != null)
			{
				if((ret =api.setString("pfxPwd", pfxPwd)) != 0)
					recv.setResponseCode(ret);
				api.setString("zekValue", zekValue);
			}
			else
			{
				if((ret =api.setString("cryptpassward", cryptpassward)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("cryptKeyIndex", cryptKeyIndex)) != 0)
					recv.setResponseCode(ret);
			}
			api.setString("certFileName", certFileName);
			if((ret =api.setString("certFileContext", certFileContext)) != 0)
				recv.setResponseCode(ret);
			api.setString("importFlag", importFlag);
			if((ret =api.setInteger("overWrite", overWrite)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U024	生成证书请求文件
	* @param reqCertName	请求证书名称
	* @param certDN	证书DN
	* @param algorithmID	算法标识
	* @param pkExponent		公钥指数（RSA算法时存在）
	* @param pkModuleLen	公钥模长（RSA算法时存在）
	* @param isDoubleReq	双证书标识（SM2算法时存在）
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getReqCert()}}	:	请求证书内容<br>
	* 			{@link Recv#getCertLen()}	:	证书内容长度<br>
	* </blockquote>
	*/
	public Recv servU024(String reqCertName,String certDN,String algorithmID,String pkExponent,String pkModuleLen,String isDoubleReq) {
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
			if((ret=api.start("U024", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("reqCertName", reqCertName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certDN", certDN)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("algorithmID", algorithmID)) != 0)
				recv.setResponseCode(ret);
			if("0".equals(algorithmID)) {
				if(pkExponent != null) {
					if((ret =api.setString("pkExponent", pkExponent)) != 0)
						recv.setResponseCode(ret);
				}
				
				if((ret =api.setString("pkModuleLen", pkModuleLen)) != 0)
					recv.setResponseCode(ret);
			}else if("1".equals(algorithmID)) {
				if((ret =api.setString("isDoubleReq", isDoubleReq)) != 0)
					recv.setResponseCode(ret);
			}

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setReqCert(api.getString("reqCert"));
			recv.setCertLen(api.getString("certLen"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U025	上传外部证书
	* @param rootCertName	根证书名称
	* @param appName	证书名称
	* @param certApp	证书应用
	* @param importFlag	输入证书格式
	* @param certLevel	证书级别
	* @param cert	公钥证书内容
	* @param customNumber 客户标识
	* @param overWrite  覆盖原证书标识
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			
	* </blockquote>
	*/
	public Recv servU025(String rootCertName, String appName, String customNumber, String certApp, String  importFlag,
			String certLevel, String cert, String overWrite) {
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
			if((ret=api.start("U025", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			api.setString("rootCertName", rootCertName);
			api.setString("appName", appName);
			api.setString("customNumber", customNumber);
			api.setString("certApp", certApp);
			api.setString("importFlag", importFlag);
			api.setString("certLevel", certLevel);
			api.setString("overWrite", overWrite);
			if((ret =api.setString("cert", cert)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U026	删除指定证书
	* @param appName	证书名称
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			
	* </blockquote>
	*/
	public Recv servU026(String appName,String isInner) {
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
			if((ret=api.start("U026", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("appName", appName)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("isInner", isInner)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U01H	证书加密数据
	* @param certName	证书名称
	* @param certApp	证书应用
	* @param dataType	密文数据类型
	* @param data		待加密的数据明文
	* @param exportFlag 输出密文数据类型
	* @param fillMode	填充模式
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getData()}	: 加密后的数据密文<br>
	* </blockquote>
	*/
	public Recv servU01H(String certName,String certApp,String dataType,String data,String exportFlag,String fillMode) {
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
			if((ret=api.start("U01H", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			if(dataType != null) {
				if((ret =api.setString("dataType", dataType)) != 0)
					recv.setResponseCode(ret);
			}
			if((ret =api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("exportFlag", exportFlag)) != 0)
				recv.setResponseCode(ret);
			if(fillMode != null) {
				if((ret =api.setString("fillMode", fillMode)) != 0)
					recv.setResponseCode(ret);
			}

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			recv.setData(api.getByte("data"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U01E	证书解密数据
	* @param certName	证书名称
	* @param certApp	证书应用
	* @param dataType	密文数据类型
	* @param data		待解密的数据密文
	* @param exportFlag 数据明文数据类型
	* @param fillMode	填充模式
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getData()}	: 加密后的数据密文<br>
	* </blockquote>
	*/
	public Recv servU01E(String certName,String certApp,String dataType,String data,String exportFlag,String fillMode) {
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
			if((ret=api.start("U01E", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			if(dataType != null) {
				if((ret =api.setString("dataType", dataType)) != 0)
					recv.setResponseCode(ret);
			}
			if((ret =api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("exportFlag", exportFlag)) != 0)
				recv.setResponseCode(ret);
			if(fillMode != null) {
				if((ret =api.setString("fillMode", fillMode)) != 0)
					recv.setResponseCode(ret);
			}

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			recv.setData(api.getByte("data"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U027	检查证书
	* @param appName	证书名称
	* @param mode	验证类型
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getResult()}	: 	CRL标识<br>
	* </blockquote>
	*/
	public Recv servU027(String appName,String mode) {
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
			if((ret=api.start("U027", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("appName", appName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("mode", mode)) != 0)
				recv.setResponseCode(ret);
			

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			recv.setResult(api.getString("result"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U028	解析CRL文件内容
	* @param fileName	文件名称
	* @param crlFileContext	文件内容
	* @param certApp	证书应用
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servU028(String fileName,String crlFileContext,String certApp) {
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
			if((ret=api.start("U028", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("fileName", fileName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("crlFileContext", crlFileContext)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U029	根据证书应用删除CRL列表所有数据
	* @param certApp	证书应用
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servU029(String certApp) {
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
			if((ret=api.start("U029", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("certApp", certApp)) != 0)
				recv.setResponseCode(ret);
			

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U012	数字签名加签
	* @param certName	证书名称
	* @param data		签名数据
	* @param hashID		摘要标识
	* @param flag		PKCS7签名标识
	* @param algorithmID	摘要算法标识
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getSign()}		:		签名结果<br>
	* </blockquote>
	*/
	public Recv servU012(String certName,byte[] data,Integer hashID,String flag,String algorithmID) {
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
			
			if (data.length > 8192)
			{
				hashID = 1;
				recv = this.servU01C(certName,null,null,null);
				if(recv!=null) {
					if(recv.getResponseCode() != 0) 
						return recv;
				} else {
					return recv;
				}
			}
			
			if((ret=api.start("U012", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			
			String alg = recv.getHashID();
			if (hashID == 1)
			{
				if (alg.equals("RSA"))
				{
					MessageDigest digest;
					try {
						switch(algorithmID) {
						case "1":digest = MessageDigest.getInstance("SHA1");break;
						case "256":digest = MessageDigest.getInstance("SHA256");break;
						case "512":digest = MessageDigest.getInstance("SHA512");break;
						default:recv.setResponseCode(-1);
							recv.setResponseRemark("algorithmID is error.");
							return recv;
						}
						final byte[] hash = digest.digest(UnionStr.aschex_to_bcdhex(new String(data)));
						if((ret =api.setString("data", UnionStr.bcdhex_to_aschex(hash))) != 0)
							recv.setResponseCode(ret);
					} catch (NoSuchAlgorithmException e) {
						e.printStackTrace();
					}
				}
				else
				{
					SM3 sm3 = new SM3();
					final byte[] publicKey = UnionStr.aschex_to_bcdhex(recv.getPkValue());
					final byte[] hash = sm3.DigestForSM2SignWithPK(
									data, "1234567812345678".getBytes(), publicKey);
					if((ret =api.setString("data", UnionStr.bcdhex_to_aschex(hash))) != 0)
						recv.setResponseCode(ret);
				}
			}
			else
				if((ret =api.setByte("data", data, data.length)) != 0)
					recv.setResponseCode(ret);
			
			
			if(hashID != null) {
				if((ret =api.setInteger("hashID", hashID)) != 0)
					recv.setResponseCode(ret);
			}
			
			if(flag != null) {
				if((ret =api.setString("flag", flag)) != 0)
					recv.setResponseCode(ret);
			}
			
			if(algorithmID != null) {
				if((ret =api.setString("algorithmID", algorithmID)) != 0)
					recv.setResponseCode(ret);
			}

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}		
			
			recv.setSign(api.getByte("sign"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U02A	数字签名验签
	* @param data		签名数据，当flag为0时必须传
	* @param sign		数字签名
	* @param flag		PKCS7签名标识，
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	*			{@link Recv#getUserDN()}	:	公钥证书的用户DN<br>
	* 			{@link Recv#getSerialNum()}	:	证书序列号<br>
	* 			{@link Recv#getIssuserDN()}	:	证书颁发者DN<br>
	* 			{@link Recv#getStartTime()}	:	证书生效时间<br>
	* 			{@link Recv#getEndTime()}	:	证书失效日期<br>
	* 			{@link Recv#getAlgorithmID()}	:	算法标识<br>
	* 			{@link Recv#getPkValue()}	:	证书公钥信息<br>
	* </blockquote>
	*/
	public Recv servU02A(String data,String sign,String flag) {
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
			if((ret=api.start("U02A", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("sign", sign)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("flag", flag)) != 0)
				recv.setResponseCode(ret);
			
			if(data != null) {
				if((ret =api.setString("data", data)) != 0)
					recv.setResponseCode(ret);
			}
			

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}		
			
			recv.setUserDN(api.getString("userDN", ""));
			recv.setSerialNum(api.getString("serialNum", ""));
			recv.setIssuserDN(api.getString("issuserDN", ""));
			recv.setStartTime(api.getString("startTime", ""));
			recv.setEndTime(api.getString("endTime", ""));
			recv.setAlgorithmID(api.getString("algorithmID", ""));
			recv.setPkValue(api.getString("pkValue", ""));
			recv.setCert(api.getString("cert"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	* U02B	导入加密证书和签名证书
	* @param flag		证书标识
	* @param reqCertName	请求文件名
	* @param certName		导入的证书名
	* @param certFileName	证书文件名
	* @param certFileContent	证书文件内容
	* @param vkFileContent		私钥文件内容
	* 
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	*			
	* </blockquote>
	*/
	public Recv servU02B(String flag,String reqCertName,String certName,String certFileName,String certFileContent,String vkFileContent,String caMode,String envelopedKeyblob) {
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
			if((ret=api.start("U02B", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("flag", flag)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("reqCertName", reqCertName)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("certName", certName)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("certFileName", certFileName)) != 0)
				recv.setResponseCode(ret);
			
			if((ret =api.setString("certFileContent", certFileContent)) != 0)
				recv.setResponseCode(ret);
			
			if(caMode != null && !"".equals(caMode)) {
				if((ret =api.setString("caMode", caMode)) != 0)
					recv.setResponseCode(ret);
			}
			
			if("1".equals(flag) && (caMode == null || "".equals(caMode) ||"1".equals(caMode))) {
				if((ret =api.setString("vkFileContent", vkFileContent)) != 0)
					recv.setResponseCode(ret);
			}
			
			if("1".equals(flag) && "2".equals(caMode)) {
				if((ret =api.setString("envelopedKeyblob", envelopedKeyblob)) != 0)
					recv.setResponseCode(ret);
			}

			ret = api.send();
			recv.setResponseCode(ret);
			if(ret!=0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}		
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	public int UnionAppUpLoadPFXCert(String certPath,String appName,int CryptKeyIndex, byte[] Cryptpassward,int overWrite) {
		 if(certPath == null || "".equals(certPath)) {
			 return -1;
		 }
		 
		 FileInputStream	cert = null;
		 try {
			 cert = new FileInputStream(certPath);
			 Integer dataLen = cert.available();
			 byte[] data = new byte[dataLen];
			 Integer total = 0;
			 
			 while(total < dataLen) {
				 total += cert.read(data);
			 }
			 cert.close();
			 
			 String certData = new String(Base64.getEncoder().encode(data));
			 String cryptpassward = UnionStr.bcdhex_to_aschex(Cryptpassward);
			 int index = certPath.lastIndexOf('\\');
			 String certFileName = certPath.substring(index+1);
			 Recv recv = servU023("",appName,"","","","","",cryptpassward,CryptKeyIndex+"",certFileName,certData,"",overWrite);
			 switch(recv.getResponseCode()) {
			 case 0:
				 	return 0;
			 case 10039: 
				 	return 1;
			 case 10032: 
				 	return 2;
			 default:
				 	return recv.getResponseCode();
				 	
		 }
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}finally {
			if(cert != null) {
				try {
					cert.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				
			}
		}
		return -1;
	 }
	 
	 public String UnionGenerateP10(String reqCertName,String pkExponent, String pkModuleLen,int algID, String CertDN){
		 Recv recv = servU024(reqCertName, CertDN, algID+"", pkExponent, pkModuleLen, "0");
		 if(recv.getResponseCode() == 0) {
			 return recv.getReqCert();
		 }else {
			 return null;
		 }
	}
	 
	 public int UnionAppUpLoadCert(String appName,String cert) {
		 cert = cert.replace("\r", "");
		 Recv recv = servU025("", appName, "", "", "", "", cert, "0");
		 if(recv.getResponseCode() == 0) {
			 return 0;
		 }else if(recv.getResponseCode() == 10039) {
			 return 1;
		 }else {
			 return recv.getResponseCode();
		 }
	 }
	 
	 public String UnionAppDownloadCert(String appName) {
		 Recv recv = servU016(appName);
		 if(recv.getResponseCode() == 0) {
			 String certData = recv.getCertData();
			 certData = certData.replace("\n", "").replace("\r", "").replace("-----BEGIN CERTIFICATE-----", "").replace("-----END CERTIFICATE-----", "");
			 return certData;
		 }else {
			 return null;
		 }
	 }
	 
	 public int UnionAppDeleteCert(String appName) {
		 Recv recv = servU026(appName,"0");
		 return recv.getResponseCode();
	 }
	 
	 public int UnionAppDeleteInnerCert(String appName) {
		 Recv recv = servU026(appName,"1");
		 return recv.getResponseCode();
	 }
	 
	 public int UnionAppIsCertExist(String appName) {
		 Recv recv = servU019(appName,"DC");
		 if(recv.getResponseCode() == 0) {
			 return 1;
		 }else if(recv.getResponseCode() == 10040) {
			 return 0;
		 }else {
			 return recv.getResponseCode();
		 }
	 }
	 
	 public byte[] UnionAppPKEncrypt(byte[] data,String appName,int fillMode) {
		 String fill;
		 if(fillMode == 0 || fillMode == 1) {
			 fill = fillMode +"";
		 }else if(fillMode == 9) {
			 fill = "";
		 }else {
			 return null;
		 }
		 Recv recv = servU01H(appName,"DC","0",new String(data),"1",fill);
		 if(recv.getResponseCode() == 0) {
			 return recv.getData();
		 }else {
			 return null;
		 }
		 
	 }
	 public byte[] UnionAppVKDecrypt(byte[] data,String appName,int fillMode) {
		 String fill;
		 if(fillMode == 0 || fillMode == 1) {
			 fill = fillMode +"";
		 }else if(fillMode == 9) {
			 fill = "";
		 }else {
			 return null;
		 }
//		 byte[] encryptData;
//		 if(fillMode == 0) {
////			 encryptData = new byte[data.length-4];
////			 System.arraycopy(data, 4, encryptData, 0, data.length-4);
//			 encryptData = new byte[data.length];
//			 System.arraycopy(data, 0, encryptData, 0, data.length);
//		 }else {
//			 encryptData = new byte[data.length];
//			 System.arraycopy(data, 0, encryptData, 0, data.length);
//		 }
		 String Data = UnionStr.bcdhex_to_aschex(data);
		 
		 
		 Recv recv = servU01E(appName,"DC","1",Data,"0",fill);
		 
		 if(recv.getResponseCode() == 0) {
			 return recv.getData();
		 }else {
			 return null;
		 }
	 }
	 
	 public UnionCertInfo UnionAppDecodeCert(String cert) {
		 Recv recv = servU01A(cert);		 
		 if(recv.getResponseCode() == 0) {
			 UnionCertInfo certInfo = new UnionCertInfo();
			 certInfo.setSubject(recv.getUserDN());
			 certInfo.setSer_number(recv.getSerialNum());
			 certInfo.setIssuer_subject(recv.getIssuserDN());
			 certInfo.setStart_time(recv.getStartTime());
			 certInfo.setEnd_time(recv.getEndTime());
			 certInfo.setAlg_id(recv.getAlgorithmID());
			 certInfo.setPk(recv.getPkValue());
			 certInfo.setBase64Cert(cert);
			 return certInfo;
		 }else {
			 return null;
		 }		 
	 }
	 
	 public int UnionAppCheckCertChain(String appName) {
		 Recv recv = servU027(appName,"1");
		 return recv.getResponseCode();
	 }
	 
	 public int UnionAppCheckCertCRL (String appName) {
		 Recv recv = servU027(appName,"2");
		 if(recv.getResponseCode() == 0) {
			 if("1".equals(recv.getResult())) {
				 return 1;
			 }else {
				 return 0;
			 }
		 }else {
			 return recv.getResponseCode();
		 }
	 }
	 
	 public int UnionAppVerifyCert(String appName) {
		 Recv recv = servU027(appName,"3");
		 if(recv.getResponseCode() == 0) {
			 switch(recv.getResult()) {
			 	case "1":
				 	return 3;
			 	case "2":
			 		return 1;
			 	case "3":
			 		return 2;
			 	case "0":
			 		return 0;
			 	default:
			 		return -1;
			 }
		 }else if(recv.getResponseCode() == 10040){
			 return 4;
		 }else {
			 return recv.getResponseCode();
		 }
	 }
	 
	 public int UnionUploadCrlFile(String crlFileName) {
		 if(crlFileName == null || "".equals(crlFileName)) {
			 return -1;
		 }
		 FileInputStream	crl = null;
		 try {
			 crl = new FileInputStream(crlFileName);
			 Integer dataLen = crl.available();
			 byte[] data = new byte[dataLen];
			 Integer total = 0;
			 
			 while(total < dataLen) {
				 total += crl.read(data);
			 }
			 crl.close();
			 
			 String crlData = new String(Base64.getEncoder().encode(data));
			 int index = crlFileName.lastIndexOf('\\');
			 crlFileName = crlFileName.substring(index+1);			 
			 Recv recv = servU028(crlFileName,crlData,"DC");
			 return recv.getResponseCode();
		 
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}finally {
			if(crl != null) {
				try {
					crl.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				
			}
		}
		 return -1;
	 }
	 
	 public int UnionDeleteCRL() {
		 Recv recv = servU029("DC");
		 return recv.getResponseCode();
	 }
	 
	 public String UnionAppDetachedSign(byte[] msg,String appName,int iAlgorithm) {
		 Integer hashID = 0;
		 String data = UnionStr.bcdhex_to_aschex(msg);
		 Recv recv = servU012(appName, data.getBytes(), hashID, "0", iAlgorithm+"");
		 if(recv.getResponseCode() != 0) {
			 return null;
		 }else {
			 return new String(recv.getSign());
		 }
	 }
	 
	 public String UnionAppAttachedSign(byte[] msg,String appName,int iAlgorithm) {
		 Integer hashID = 0;
		 String data = UnionStr.bcdhex_to_aschex(msg);
		 Recv recv = servU012(appName, data.getBytes(), hashID, "1", iAlgorithm+"");
		 if(recv.getResponseCode() != 0) {
			 return null;
		 }else {
			 return new String(recv.getSign());
		 }
	 }
	 
	 public UnionCertInfo UnionAppDetachedVerify(byte[] msg,String signedMsg) {
		 String data = UnionStr.bcdhex_to_aschex(msg);
		 Recv recv = servU02A(data, signedMsg, "0");
		 
		 if(recv.getResponseCode() != 0) {
			 return null;
		 }else {
			 UnionCertInfo certInfo = new UnionCertInfo();
			 certInfo.setSubject(recv.getUserDN());
			 certInfo.setSer_number(recv.getSerialNum());
			 certInfo.setIssuer_subject(recv.getIssuserDN());
			 certInfo.setStart_time(recv.getStartTime());
			 certInfo.setEnd_time(recv.getEndTime());
			 certInfo.setAlg_id(recv.getAlgorithmID());
			 certInfo.setPk(recv.getPkValue());
			 certInfo.setBase64Cert(recv.getCert());
			 return certInfo;
		 }
	 }
	 
	 public UnionCertInfo UnionAppAttachedVerify(String signedMsg) {
		 Recv recv = servU02A(null, signedMsg, "1");
		 
		 if(recv.getResponseCode() != 0) {
			 return null;
		 }else {
			 UnionCertInfo certInfo = new UnionCertInfo();
			 certInfo.setSubject(recv.getUserDN());
			 certInfo.setSer_number(recv.getSerialNum());
			 certInfo.setIssuer_subject(recv.getIssuserDN());
			 certInfo.setStart_time(recv.getStartTime());
			 certInfo.setEnd_time(recv.getEndTime());
			 certInfo.setAlg_id(recv.getAlgorithmID());
			 certInfo.setPk(recv.getPkValue());
			 certInfo.setBase64Cert(recv.getCert());
			 return certInfo;
		 }
	 }
	 
	 public String UnionAppGenerateDoubleReq(String reqCertName, String CertDN) {
		 Recv recv = servU024(reqCertName, CertDN, "1", null,null,"1");
		 if(recv.getResponseCode() == 0) {
			 return recv.getReqCert();
		 }else {
			 return null;
		 }
	 }
	 
		public int UnionAppUploadDoubleCert(String flag,String reqCertName,String certName,String certFilePath,String vkFilePath,String caMode,String envelopedKeyblob) {
			 FileInputStream	cert = null;
			 FileInputStream	vkFile = null;
			 try {
				 cert = new FileInputStream(certFilePath);
				 Integer dataLen = cert.available();
				 byte[] data = new byte[dataLen];
				 Integer total = 0;
				 
				 while(total < dataLen) {
					 total += cert.read(data);
				 }
				 cert.close();
				 
				 String certData = new String(Base64.getEncoder().encode(data));
				 int index = certFilePath.lastIndexOf('\\');
				 certFilePath = certFilePath.substring(index+1);	
				 
				 String vkData = "";
				 if("1".equals(flag) && (caMode == null || "".equals(caMode) || "1".equals(caMode))) {
					 vkFile = new FileInputStream(vkFilePath);
					 dataLen = vkFile.available();
					 byte[] vkFileContent = new byte[dataLen];
					 total = 0;
					 while(total < dataLen) {
						 total += vkFile.read(vkFileContent);
					 }
					 vkFile.close();
					 vkData = new String(Base64.getEncoder().encode(vkFileContent));
				 }
				 Recv recv = servU02B(flag, reqCertName, certName, certFilePath, certData, vkData,caMode,envelopedKeyblob);
				 return recv.getResponseCode();
			 
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}finally {
				if(cert != null) {
					try {
						cert.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
					
				}
				if(vkFile != null) {
					try {
						vkFile.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
					
				}
			}
			return 0;
		 }
	 
	/********************************add end by wujl 20190520************************************/


	 /**
		* U021	制作带签名的P7数字信封
		* @param signCertName	签名证书名称，用于生成p7 attached签名
		* @param encCertName	加密证书名称，用于生成p7 enveloped data，签名和加密证书需要相同算法
		* @param data			原文的base64编码数据，如原文：`12345678`，则其base64编码数据为：`MTIzNDU2Nzg=`
		* @param hashAlg		摘要算法，可选，允许输入的值为`SHA1/SHA256/SM3`，当RSA时默认为SHA1，SM2算法则固定为SM3，因此SM2算法忽略此参数
		* @param encAlg			对称加密算法，可选，支持输入`DES/3DES/RC2/RC4/AES/SM4`，当RSA时默认为3DES，SM2算法则固定为SM4，因此SM2算法会忽略此参数
		* @param encMode		对称加密模式，可选，允许输入`ECB/CBC`，当encAlg为RC4时该参数不生效，当为DES时，仅支持ECB，当为3DES或RC2时，仅支持CBC，为AES/SM4时，2种模式都支持。
		* @return
		* 			返回 {@link Recv} 对象
		* 			获取响应信息：
		* <blockquote>
		* 			{@link Recv#getResponseCode()}	:	响应码<br>
		* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
		* 			{@link Recv#getData()}	:	base64编码的数字信封<br>
		* </blockquote>
		*/
		public Recv servU021(String signCertName, String encCertName, String data, String hashAlg, String encAlg, String encMode) {
			try {
				int ret = 0;
				int peerLen = 1024*1024;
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
				if((ret=api.start("U021", userInfo, sysID, appID)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("signCertName", signCertName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("encCertName", encCertName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setInteger("peerLen", peerLen)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setInteger("dataLen", data.length())) != 0)
					recv.setResponseCode(ret);
				int num = 0;
				num = data.length() / peerLen;
				if (data.length() % peerLen > 0)
					num++;
				for (int i = 0; i < num; ++i)
				{
					String tag = "data" + (i+1);
					String tmpData = null;
					if (i == num - 1)
						tmpData = data.substring(i*peerLen, data.length());
					else
						tmpData = data.substring(i*peerLen, (i+1)*peerLen);
					if((ret =api.setString(tag, tmpData)) != 0)
						recv.setResponseCode(ret);
				}
				//if((ret =api.setString("data", data)) != 0)
				//	recv.setResponseCode(ret);
				if((ret =api.setString("hashAlg", hashAlg)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("encAlg", encAlg)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("encMode", encMode)) != 0)
					recv.setResponseCode(ret);
				ret = api.send();
				recv.setResponseCode(ret);
				if(ret!=0) {
					recv.setResponseRemark(api.getResponseRemark());
					return recv;
				}
				String lenBuf = api.getString("dataLen");
				int length = Integer.parseInt(lenBuf);
				num = length / peerLen;
				if (length % peerLen > 0)
					num++;
				String rdata = "";
				for (int i = 0; i < num; ++i)
				{
					String tag = "data" + (i+1);
					String tmpData = api.getString(tag);
					rdata += tmpData;
				}
				recv.setData(rdata.getBytes());
				api.end();
				return recv;
			} catch (Exception e) {
				return Recv.failed(e);
			}
		}
		
		/**
		* U022	解析带签名的P7数字信封
		* @param signCertName	签名证书名称，用于生成p7 attached签名
		* @param data			base64编码的数字信封
		* @return
		* 			返回 {@link Recv} 对象
		* 			获取响应信息：
		* <blockquote>
		* 			{@link Recv#getResponseCode()}	:	响应码<br>
		* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
		* 			{@link Recv#getData()}	:	原文的base64编码数据，如原文：`12345678`，则其base64编码数据为：`MTIzNDU2Nzg=`<br>
		* </blockquote>
		*/
		public Recv servU022(String encCertName, String data) {
			try {
				int ret = 0;
				int peerLen = 1024*1024;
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
				if((ret=api.start("U022", userInfo, sysID, appID)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setString("encCertName", encCertName)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setInteger("peerLen", peerLen)) != 0)
					recv.setResponseCode(ret);
				if((ret =api.setInteger("dataLen", data.length())) != 0)
					recv.setResponseCode(ret);
				int num = 0;
				num = data.length() / peerLen;
				if (data.length() % peerLen > 0)
					num++;
				for (int i = 0; i < num; ++i)
				{
					String tag = "data" + (i+1);
					String tmpData = null;
					if (i == num - 1)
						tmpData = data.substring(i*peerLen, data.length());
					else
						tmpData = data.substring(i*peerLen, (i+1)*peerLen);
					if((ret =api.setString(tag, tmpData)) != 0)
						recv.setResponseCode(ret);
				}
				//if((ret =api.setString("data", data)) != 0)
				//	recv.setResponseCode(ret);
				ret = api.send();
				recv.setResponseCode(ret);
				if(ret!=0) {
					recv.setResponseRemark(api.getResponseRemark());
					return recv;
				}
				String lenBuf = api.getString("dataLen");
				int length = Integer.parseInt(lenBuf);
				num = length / peerLen;
				if (length % peerLen > 0)
					num++;
				String rdata = "";
				for (int i = 0; i < num; ++i)
				{
					String tag = "data" + (i+1);
					String tmpData = api.getString(tag);
					rdata += tmpData;
				}
				recv.setData(rdata.getBytes());
				//recv.setData(api.getString("data").getBytes());
				api.end();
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
		
		
		public String gethashData() {
			return strings.get("hashData");
		}
		
		public void sethashData(String hashData) {
			strings.put("hashData", hashData);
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
		
		public String getCertData() {
			return strings.get("certData");
		}

		public void setCertData(String certData) {
			strings.put("certData", certData);
		}

		public void setResponseRemark(String responseRemark) {
			strings.put("responseRemark", responseRemark);
		}
		
		public byte[] getSign() {
			return bytes.get("sign");
		}

		public void setSign(byte[] sign) {
			bytes.put("sign", sign);
		}
		
		
		public String getAlgFlag() {
			return strings.get("algFlag");
		}
		
		public void setAlgFlag(String algFlag) {
			strings.put("algFlag", algFlag);
		}

		public String getKeyValue() {
			return strings.get("keyValue");
		}
		public void setKeyValue(String keyValue) {
			strings.put("keyValue", keyValue);
		}
		public void setPublicKey(String publicKey) {
			strings.put("publicKey", publicKey);
		}
		public String getPublicKey() {
			return strings.get("publicKey");
		}
		public void setPrivateKey(String privateKey) {
			strings.put("privateKey", privateKey);
		}
		public String getPrivateKey() {
			return strings.get("privateKey");
		}
		public void setCheckValue(String checkValue) {
			strings.put("checkValue", checkValue);
		}
		public String getCheckValue() {
			return strings.get("checkValue");
		}
		
		public void setOutputData(byte[] outputData) {
			bytes.put("outputData", outputData);
		}
		public byte[] getOutputData() {
			return bytes.get("outputData");
		}
		public void setIv(String iv) {
			strings.put("iv", iv);
		}
		public String getIv() {
			return strings.get("iv");
		}
		public void setHash(String hash) {
			strings.put("hash", hash);
		}
		public String getHash() {
			return strings.get("hash");
		}
		public void setMac(String mac) {
			strings.put("mac", mac);
		}
		public String getMac() {
			return strings.get("mac");
		}

		public String getCertBuf() {
			return strings.get("certBuf");
		}

		public void setCertBuf(String certBuf) {
			strings.put("certBuf", certBuf);
		}
		public String getHashID() {
			return strings.get("hashID");
		}

		public void setHashID(String hashID) {
			strings.put("hashID", hashID);
		}
		
		public byte[] getCipherData() {
			return bytes.get("cipherData");
		}

		public void setCipherData(byte[] cipherData) {
			bytes.put("cipherData", cipherData);
		}
		
		public String getPkValue() {
			return strings.get("pkValue");
		}

		public void setPkValue(String pkValue) {
			strings.put("pkValue", pkValue);
		}
		
		public String getCertDN() {
			return strings.get("certDN");
		}

		public void setCertDN(String certDN) {
			strings.put("certDN", certDN);
		}
		public String getCertSN() {
			return strings.get("certSN");
		}

		public void setCertSN(String certSN) {
			strings.put("certSN", certSN);
		}
		public String getCertEffdate() {
			return strings.get("certEffdate");
		}
		
		public void setKeyByPK(String keyByPK) {
			strings.put("keyByPK", keyByPK);
		}
		public String getKeyByPK() {
			return strings.get("keyByPK");
		}
		
		public void setKeyType(String keyType) {
			strings.put("keyType", keyType);
		}
		public String getKeyType() {
			return strings.get("keyType");
		}
		
		public void setCertEffdate(String certEffdate) {
			strings.put("certEffdate", certEffdate);
		}
		public String getCertInvdate() {
			return strings.get("certInvdate");
		}
		
		public void setCertInvdate(String certInvdate) {
			strings.put("certInvdate", certInvdate);
		}
		
		public String getSerialNum() {
			return strings.get("serialNum");
		}
		public void setSerialNum(String serialNum) {
			strings.put("serialNum", serialNum);
		}
		public String getEndTime() {
			return strings.get("endTime");
		}
		public void setEndTime(String endTime) {
			strings.put("endTime", endTime);
		}
		public String getStartTime() {
			return strings.get("startTime");
		}
		public void setStartTime(String startTime) {
			strings.put("startTime", startTime);
		}
		
		public void setNewCertContent(String newCertContent) {
			strings.put("newCertContent", newCertContent);
		}
		public String getNewCertContent() {
			return strings.get("newCertContent");
		}
		
		public String getUserDN() {
			return strings.get("userDN");
		}
		public void setUserDN(String userDN) {
			strings.put("userDN", userDN);
		}

		public String getSN() {
			return strings.get("SN");
		}
		
		public void setSN(String SN) {
			strings.put("SN", SN);
		}
		
		public String getEffectiveDate() {
			return strings.get("effectiveDate");
		}
		
		public void setEffectiveDate(String effectiveDate) {
			strings.put("effectiveDate", effectiveDate);
		}
		
		public String getExpirationDate() {
			return strings.get("expirationDate");
		}
		
		public void setExpirationDate(String expirationDate) {
			strings.put("expirationDate", expirationDate);
		}
		
		public String getkeyType() {
			return strings.get("keyType");
		}

		public void setkeyType(String keyType) {
			strings.put("keyType", keyType);
		}
		
		public String getAlg() {
			return strings.get("alg");
		}
		
		public void setAlg(String alg) {
			strings.put("alg", alg);
		}
		
		public String getEncKey() {
			return strings.get("encKey");
		}
		
		public void setEncKey(String encKey) {
			strings.put("encKey", encKey);
		}
		
		public String getEncInfo() {
			return strings.get("encInfo");
		}
		
		public void setEncInfo(String encInfo) {
			strings.put("encInfo", encInfo);
		}
		
		public String getSensInfo() {
			return strings.get("sensInfo");
		}
		
		public void setSensInfo(String sensInfo) {
			strings.put("sensInfo", sensInfo);
		}
		
		public byte[] getData() {
			return bytes.get("data");
		}

		public void setData(byte[] data) {
			bytes.put("data", data);
		}
		
		public void setCertInfo(String certInfo) {
			strings.put("certInfo",certInfo);
		}
		public String getCertInfo() {
			return strings.get("certInfo");
		}
		
		
		public String getLenOfsign() {
			return strings.get("lenOfsign");
		}
		
		public void setLenOfsign(String lenOfsign) {
			strings.put("lenOfsign", lenOfsign);
		}
		
		public void setPkcs7Env(byte[] pkcs7Env) {
			bytes.put("pkcs7Env", pkcs7Env);
		}
		public byte[] getPkcs7Env() {
			return bytes.get("pkcs7Env");
		}
		
		public String getResult() {
			return strings.get("result");
		}
		
		public void setResult(String result) {
			strings.put("result", result);
		}		
		
		public byte[] getPlainData() {
			return bytes.get("plainData");
		}

		public void setPlainData(byte[] plainData) {
			bytes.put("plainData", plainData);
		}

		public String getIssuserDN() {
			return strings.get("issuserDN");
		}
		
		public void setIssuserDN(String issuserDN) {
			strings.put("issuserDN", issuserDN);
		}
		public String getAlgorithmID() {
			return strings.get("algorithmID");
		}
		public void setAlgorithmID(String algorithmID) {
			strings.put("algorithmID", algorithmID);
		}
		
		public String getsign() {
			return strings.get("sign");
		}

		public void setsign(String sign) {
			strings.put("sign", sign);
		}
				
		public String getKeyName() {
			return strings.get("keyName");
		}
		public void setKeyName(String keyName) {
			strings.put("keyName", keyName);
		}
		
		public String getCert() {
			return strings.get("cert");
		}
		public void setCert(String cert) {
			strings.put("cert", cert);
		}
		
		public String getVersion() {
			return strings.get("version");
		}
		public void setVersion(String version) {
			strings.put("version", version);
		}
		
		
		public String getKeyByPk() {
			return strings.get("keyByPk");
		}
		public void setKeyByPk(String keyByPk) {
			strings.put("keyByPk", keyByPk);
		}
		public void setCipherData(String cipherData) {
			strings.put("cipherData", cipherData);
		}
		
		public static Recv failed(Exception e) {
			final Recv recv = new Recv();
			recv.setResponseCode(-1);
			recv.setResponseRemark(e.getMessage());
			return recv;
		}
		
		//add by wujl 20190520 for RuiShu
		public String getReqCert() {
					return strings.get("reqCert");
		}
		public void setReqCert(String reqCert) {
					strings.put("reqCert", reqCert);
		}
				
		public String getCertLen() {
					return strings.get("certLen");
		}
		public void setCertLen(String certLen) {
					strings.put("certLen", certLen);
		}
				
				//add end by wujl
	}
}
