package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api;

import java.util.HashMap;
import java.util.Map;

import com.union.utils.UnionAPI;

public class UnionKMS {

	/*
	 * K999 申请一张IC卡的安全数据
	 */
	public Recv servK999(
			String icStandard, String protectKeyName,String protectKeyVersion,String cardBin,int lengthOfRSA, String EF04,
			String EF06, String EF08, String EF10, String recordNo, String iccPAN, int iccAppNum,String signData01,
			String ICCExpires01, String dataVerificationCode01, String signData02,String ICCExpires02, String dataVerificationCode02,
			String signData03,String ICCExpires03,String dataVerificationCode03,String appExtension,int keyMode,String vkMode
		){

		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K999", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("protectKeyName", protectKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("protectKeyVersion", protectKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("cardBin", cardBin)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("lengthOfRSA", lengthOfRSA)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("EF04", EF04)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("EF06", EF06)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("EF08", EF08)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("EF10", EF10)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("recordNo", recordNo)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("iccPAN", iccPAN)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("iccAppNum", iccAppNum)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("signData01", signData01)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("ICCExpires01", ICCExpires01)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dataVerificationCode01", dataVerificationCode01)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("signData02", signData02)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("ICCExpires02", ICCExpires02)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dataVerificationCode02", dataVerificationCode02)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("signData03", signData03)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("ICCExpires03", ICCExpires03)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dataVerificationCode03", dataVerificationCode03)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("appExtension", appExtension)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("keyMode", keyMode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("vkMode", vkMode)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setSecurityFileData(api.getString("securityFileData"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K001 读取跟CA公钥证书
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param recordNo
	 *            记录号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCertName()} : 文件名<br>
	 *         {@link Recv#getCertValue()} : 文件值<br>
	 *         </blockquote>
	 */
	public Recv servK001(String icStandard, String recordNo) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if ((ret = api.start("K001", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("recordNo", recordNo)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setCertName(api.getString("certName"));
			recv.setCertValue(api.getString("certValue"));

			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K002 读取发卡行证书
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param recordNo
	 *            记录号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCertName()} : 文件名<br>
	 *         {@link Recv#getCertValue()} : 文件值<br>
	 *         {@link Recv#getPkExponent()} : 发卡行公钥指数<br>
	 *         {@link Recv#getKeyLen()} : 发卡行公钥模长<br>
	 *         {@link Recv#getLastPKValue()} : 发卡行公钥余项<br>
	 *         {@link Recv#getExpirationDate()} : 发卡行失效日期<br>
	 *         {@link Recv#getSignCertData()} : 发卡行证书<br>
	 *         </blockquote>
	 */
	public Recv servK002(String icStandard, String recordNo) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if ((ret = api.start("K002", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("recordNo", recordNo)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setCertName(api.getString("certName"));
			recv.setCertValue(api.getString("certValue"));
			recv.setPkExponent(api.getString("pkExponent"));
			recv.setKeyLen(api.getString("keyLen"));
			recv.setLastPKValue(api.getString("lastPKValue"));
			recv.setExpirationDate(api.getString("expirationDate"));
			recv.setSignCertData(api.getString("signCertData"));

			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K003 申请IC卡公私钥对
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param length
	 *            私钥模长
	 * @param protectKeyName
	 *            保护密钥名称
	 * @param protectKeyVersion
	 *            保护密钥版本号
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         SM2: {@link Recv#getPk()} : SM2公钥<br>
	 *         {@link Recv#getVkBykek()} : SM2私钥<br>
	 *         RSA: {@link Recv#getDerPK()} : DER编码公钥<br>
	 *         {@link Recv#getCompM()} : M分量<br>
	 *         {@link Recv#getCompD()} : D分量<br>
	 *         {@link Recv#getCompP()} : P分量<br>
	 *         {@link Recv#getCompQ()} : Q分量<br>
	 *         {@link Recv#getCompDMP1()} : DMP1分量<br>
	 *         {@link Recv#getCompDMQ1()} : DMQ1分量<br>
	 *         {@link Recv#getCompCOEF()} : COEF分量<br>
	 *         </blockquote>
	 */
	public Recv servK003(String icStandard, String length, String protectKeyName, String protectKeyVersion) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			// 请求
			if ((ret = api.start("K003", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("length", length)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("protectKeyName", protectKeyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("protectKeyVersion", protectKeyVersion)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			// 响应
			if ("256".equals(length)) {
				recv.setPk(api.getString("pk"));
				recv.setVkBykek(api.getString("vkBykek"));
			} else {
				recv.setDerPK(api.getString("derPK"));
				recv.setCompM(api.getString("compM"));
				recv.setCompD(api.getString("compD"));
				recv.setCompP(api.getString("compP"));
				recv.setCompQ(api.getString("compQ"));
				recv.setCompDMP1(api.getString("compDMP1"));
				recv.setCompDMQ1(api.getString("compDMQ1"));
				recv.setCompCOEF(api.getString("compCOEF"));
			}

			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K004 签发 IC卡证书和静态签名数据
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param recordNo
	 *            记录号
	 * @param iccPAN
	 *            记录号
	 * @param signData
	 *            静态签名数据
	 * @param icExpires
	 *            失效日期
	 * @param dataVerificationCode
	 *            数据验证码
	 * @param icDerPK
	 *            IC卡公钥
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getLastICPK()} : IC卡公钥余项<br>
	 *         {@link Recv#getSignStaticData()} : 签名的静态数据<br>
	 *         {@link Recv#getSignCertData()} : 签名的证书数据<br>
	 *         </blockquote>
	 */
	public Recv servK004(String icStandard, String recordNo, String iccPAN, String signData, String icExpires,
			String dataVerificationCode, String icDerPK) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			// 请求
			if ((ret = api.start("K004", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("recordNo", recordNo)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("iccPAN", iccPAN)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("signData", signData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icExpires", icExpires)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dataVerificationCode", dataVerificationCode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icDerPK", icDerPK)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			// 响应
			recv.setLastICPK(api.getString("lastICPK"));
			recv.setSignStaticData(api.getString("signStaticData"));
			recv.setSignCertData(api.getString("signCertData"));

			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K005 申请IC卡子密钥
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param rootKeyName
	 *            种子密钥名称
	 * @param rootKeyVersion
	 *            种子密钥版本号
	 * @param protectKeyName
	 *            保护密钥名称
	 * @param protectKeyVersion
	 *            保护密钥版本号
	 * @param discreteNum
	 *            离散次数
	 * @param discreteData
	 *            离散数据
	 * @param keyFormat
	 *            密钥密文格式
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getKeyValue()} : 密钥密文值<br>
	 *         {@link Recv#getCheckValue()} : 密钥校验值<br>
	 *         </blockquote>
	 */
	public Recv servK005(String icStandard, String rootKeyName, String rootKeyVersion, String protectKeyName,
			String protectKeyVersion, int discreteNum, String discreteData, int keyFormat) {
		// 模版
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			// 请求
			if ((ret = api.start("K005", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("rootKeyName", rootKeyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("rootKeyVersion", rootKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("protectKeyName", protectKeyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("protectKeyVersion", protectKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("discreteNum", discreteNum)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("keyFormat", keyFormat)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			// 响应
			recv.setKeyValue(api.getString("keyValue"));
			recv.setCheckValue(api.getString("checkValue"));

			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K006 使用指定的密钥加密数据
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param plainData
	 *            明文数据
	 * @param serviceVersion
	 *            输入数据格式
	 * @param dataType
	 *            明文数据类型
	 * @param keyName
	 *            密钥名称
	 * @param version
	 *            密钥版本号
	 * @param keyValueByLMK
	 *            密钥密文值
	 * @param checkValue
	 *            密钥校验值
	 * @param keyType
	 *            密钥类型
	 * @param algorithmMode
	 *            算法标志
	 * @param IV
	 *            初始向量
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCiperData()} : 密钥密文值<br>
	 *         </blockquote>
	 */
	public Recv servK006(String icStandard, String plainData, int serviceVersion, String dataType, String keyName,
			String version, String keyValueByLMK, String checkValue, String keyType, int algorithmMode, String IV) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			// 请求
			if ((ret = api.start("K006", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("plainData", plainData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("version", version)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyValueByLMK", keyValueByLMK)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("checkValue", checkValue)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setInteger("algorithmMode", algorithmMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("IV", IV)) != 0)
				recv.setResponseCode(ret);

			ret = api.send(); // 返回响应码
			recv.setResponseCode(ret);
			if (ret != 0) { // 如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			// 响应
			recv.setCiperData(api.getString("ciperData"));

			api.end(); // 结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}


	/**
	 * K007 使用指定的密钥解密数据
	 *
	 * @param icStandard  IC卡规范
	 * @param serviceVersion 输入数据格式  1：ASCII，2：HEX。默认为1
	 * @param ciperData 加密数据
	 * @param dataType 密文数据类型
	 * @param keyName	密钥名称
	 * @param version	密钥版本号
	 * @param keyValueByLMK	密钥密文值
	 * @param checkValue	密钥校验值
	 * @param keyType	密钥类型
	 * @param algorithMode	算法标志 0：ECB，1：CBC
	 * @param IV	初始向量
	 * @return
	 * 			返回 {@link Recv} 对象
	 * 			获取响应信息：
	 * <blockquote>
	 * 			{@link Recv#getResponseCode()}	:	响应码<br>
	 * 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	 * 			{@link Recv#getPlanData()}	:	密钥明文<br>
	 * </blockquote>
	*/
	public Recv servK007(
			String icStandard,int serviceVersion,String ciperData,String dataType,String keyName,
			String version,String keyValueByLMK,String checkValue,String keyType,int algorithMode,String IV
			){
		try{
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if((ret=api.start("K007", userInfo, sysID, appID)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard",icStandard)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setInteger("serviceVersion",serviceVersion)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("ciperData",ciperData)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("dataType",dataType)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyName",keyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("version",version)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyValueByLMK",keyValueByLMK)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("checkValue",checkValue)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyType",keyType)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setInteger("algorithMode",algorithMode)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("IV",IV)) !=0)
				recv.setResponseCode(ret);

			ret=api.send();
			recv.setResponseCode(ret);
			if(ret!=0){
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setPlainData(api.getString("plainData"));
			api.end();
			return  recv;

		}catch(Exception e){
			return Recv.failed(e);
		}
	}

	/**
	 * K008 转加密数据
	 *
	 * @param icStandard IC卡规范
	 * @param srcKeyName  源密钥名称
	 * @param srcKeyVersion  源密钥版本号
	 * @param srcKeyValueByLMK  源密钥密文值
	 * @param srcKeyCheckValue  源密钥校验值
	 * @param srcMode  源密钥加密算法
	 * @param icStandardForDst  目的密钥加密IC规范
	 * @param dstKeyName  目的密钥名称
	 * @param dstKeyVersion  目的密钥版本号
	 * @param dstKeyValueByLMK  目的密钥密文值
	 * @param dstKeyCheckValue  目的密钥校验值
	 * @param dstMode  目的加密算法
	 * @param srcCiphertext  密文数据
	 * @param lv  初始向量
	 * @return
	 * 			返回 {@link Recv} 对象
	 * 			获取响应信息：
	 * <blockquote>
	 * 			{@link Recv#getResponseCode()}	:	响应码<br>
	 * 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	 * 			{@link Recv#getDstCiphertext()}	:	密文数据<br>
	 * </blockquote>
	 */
	public Recv servK008(
			String icStandard,String srcKeyName,String srcKeyVersion,String srcKeyValueByLMK,String srcKeyCheckValue,
			String srcMode,String icStandardForDst,String dstKeyName,String dstKeyVersion,String dstKeyValueByLMK,String dstKeyCheckValue,String dstMode,
			String srcCiphertext,String IV
			){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if((ret=api.start("K008", userInfo, sysID, appID)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard",icStandard)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("srcKeyName",srcKeyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("srcKeyVersion",srcKeyVersion)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("srcKeyValueByLMK",srcKeyValueByLMK)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("srcKeyCheckValue",srcKeyCheckValue)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("srcMode",srcMode)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandardForDst",icStandardForDst)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("dstKeyName",dstKeyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("dstKeyVersion",dstKeyVersion)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("dstKeyValueByLMK",dstKeyValueByLMK)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("dstKeyCheckValue",dstKeyCheckValue)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("dstMode",dstMode)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("srcCiphertext",srcCiphertext)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("IV",IV)) !=0)
				recv.setResponseCode(ret);

			ret=api.send();
			recv.setResponseCode(ret);
			if(ret!=0){
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setDstCiphertext(api.getString("dstCiphertext"));
			api.end();
			return  recv;
		} catch (Exception e) {
			return  Recv.failed(e);
		}
	}

	/**
	 * K009 校验ARQC
	 * @param icStandard IC卡规范
	 * @param keyName  密钥名称
	 * @param version  版本号
	 * @param pan  卡号
	 * @param atc  离散过程因子
	 * @param arqcData  计算ARQC使用的数据
	 * @param arqc  待验证的数据
	 * @param iccType  IC卡类型
	 * @return
	 */
	public Recv servK009(
			String icStandard,String keyName,String version,String pan,String atc,
			String arqcData,String arqc,int iccType
			){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if((ret=api.start("K009", userInfo, sysID, appID)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard",icStandard)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyName",keyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("version",version)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("pan",pan)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("atc",atc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("arqcData",arqcData)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("arqc",arqc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setInteger("iccType",iccType)) !=0)
				recv.setResponseCode(ret);

			ret=api.send();
			recv.setResponseCode(ret);
			if(ret!=0){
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
	 * k010 生成ARQC
	 * @param icStandard IC卡规范
	 * @param keyName  密钥名称
	 * @param version  版本号
	 * @param pan   卡号
	 * @param atc  离散过程因子
	 * @param verifyArqc  是否验证ARQC标识 1：校验ARQC 0：不检验ARQC
	 * @param arqcData 计算ARQC使用的数据
	 * @param arqc  待验证的ARQC
	 * @param iccType ic卡类型
	 * @param arc 授权响应码
	 * @return
	 * 			返回 {@link Recv} 对象
	 * 			获取响应信息：
	 * <blockquote>
	 * 			{@link Recv#getResponseCode()}	:	响应码<br>
	 * 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	 * 			{@link Recv#getArpc()}	:	生成的ARQC<br>
	 * </blockquote>
	 */
	public Recv servK010(
			String icStandard,String keyName,String version,String pan,String atc,
			int verifyArqc,String arqcData,String arqc,int iccType,String arc
			){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if((ret=api.start("K010", userInfo, sysID, appID)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard",icStandard)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyName",keyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("version",version)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("pan",pan)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("atc",atc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setInteger("verifyArqc",verifyArqc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("arqcData",arqcData)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("arqc",arqc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setInteger("iccType",iccType)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("arc",arc)) !=0)
				recv.setResponseCode(ret);
			ret=api.send();
			recv.setResponseCode(ret);
			if(ret!=0){
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setArpc(api.getString("arpc"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K011 加密脚本数据
	 * @param icStandard IC卡规范
	 * @param keyName  密钥名称
	 * @param version  版本号
	 * @param pan  卡号+卡序列号
	 * @param atc  离散过程因子
	 * @param mode 加密模式 0:CBC(MASTERCARD) 1:ECB(VISA/PBOC)
	 * @param lv  初始向量
	 * @param plainData  明文数据
	 * @return
	 * 			返回 {@link Recv} 对象
	 * 			获取响应信息：
	 * <blockquote>
	 * 			{@link Recv#getResponseCode()}	:	响应码<br>
	 * 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	 * 			{@link Recv#getCiperData()}	:	密文数据<br>
	 * </blockquote>
	 */
	public Recv servK011(
			String icStandard,String keyName,String version,String pan,String atc,
			int mode,String lv,String plainData
			){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if((ret=api.start("K011", userInfo, sysID, appID)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard",icStandard)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyName",keyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("version",version)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("pan",pan)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("atc",atc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setInteger("mode",mode)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("lv",lv)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("plainData",plainData)) !=0)
				recv.setResponseCode(ret);

			ret=api.send();
			recv.setResponseCode(ret);
			if(ret!=0){
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCiperData(api.getString("ciperData"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	/**
	 * K012  脚本数据计算MAC
	 * @param icStandard IC卡规范
	 * @param keyName  密钥名称
	 * @param version  版本号
	 * @param pan  卡号+卡序列号
	 * @param atc  离散过程因子
	 * @param ivMac  初始向量
	 * @param plainData  明文数据
	 * @return
	 * 			返回 {@link Recv} 对象
	 * 			获取响应信息：
	 * <blockquote>
	 * 			{@link Recv#getResponseCode()}	:	响应码<br>
	 * 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	 * 			{@link Recv#getCiperData()}	:	密文数据<br>
	 * </blockquote>
	 */
	public Recv servK012(
			String icStandard,String keyName,String version,String pan,String atc,
			String plainData,String ivMac
			){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if((ret=api.start("K012", userInfo, sysID, appID)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard",icStandard)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyName",keyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("version",version)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("pan",pan)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("atc",atc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("plainData",plainData)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("ivMac",ivMac)) !=0)
				recv.setResponseCode(ret);

			ret=api.send();
			recv.setResponseCode(ret);
			if(ret!=0){
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setMac(api.getString("mac"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K013  脱机PIN数据加密
	 * @param icStandard IC卡规范
	 * @param keyName  密钥名称
	 * @param version  版本号
	 * @param pan  卡号+卡序列号
	 * @param atc  离散过程因子
	 * @param encMode  PIN算法标识
	 * @param plainData  明文数据
	 * @return
	 * 			返回 {@link Recv} 对象
	 * 			获取响应信息：
	 * <blockquote>
	 * 			{@link Recv#getResponseCode()}	:	响应码<br>
	 * 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	 * 			{@link Recv#getCiperData()}	:	密文数据<br>
	 * </blockquote>
	 */
	public Recv servK013(
			String icStandard,String keyName,String version,String pan,String atc,
			String encMode,String plainData
			){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";

			if((ret=api.start("K013", userInfo, sysID, appID)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard",icStandard)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("keyName",keyName)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("version",version)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("pan",pan)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("atc",atc)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("encMode",encMode)) !=0)
				recv.setResponseCode(ret);
			if((ret=api.setString("plainData",plainData)) !=0)
				recv.setResponseCode(ret);


			ret=api.send();
			recv.setResponseCode(ret);
			if(ret!=0){
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setCiperData(api.getString("ciperData"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}










	/**
	 * K014 输出一个ZMK下加密的密钥
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param fullKeyName
	 *            密钥名称
	 * @param keyVersion
	 *            密钥的版本号
	 * @param zmkKeyName
	 *            密钥名称
	 * @param zmkKeyVersion
	 *            密钥的版本号
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getValue()} : 密文<br>
	 *		   {@link Recv#getCheckValue()} : 校验值<br>
	 *         </blockquote>
	 */
	public Recv servK014(String icStandard, String fullKeyName,String keyVersion,String zmkKeyName,String zmkKeyVersion) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K014", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("fullKeyName", fullKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyVersion", keyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("zmkKeyName", zmkKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("zmkKeyVersion", zmkKeyVersion)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setValue(api.getString("value"));
			recv.setCheckValue(api.getString("checkValue"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K015 生成密钥
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param keyName
	 *            密钥名称
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getKeyVersion()} : 密钥版本号<br>
	 *         </blockquote>
	 */
	public Recv servK015(String icStandard, String keyName) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K015", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setKeyVersion(api.getString("keyVersion"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K016  生成脚本MAC
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param keyName
	 *            密钥名称
	 * @param keyVersion
	 *            密钥的版本号
	 * @param macData
	 *            生成MAC的数据
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getMac()} : MAC数据<br>
	 *         </blockquote>
	 */
	public Recv servK016(String icStandard, String keyName,String keyVersion,String macData) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K016", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyVersion", keyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("macData", macData)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setMac(api.getString("mac"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K017  生成CVV
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param keyName
	 *            密钥名称
	 * @param keyVersion
	 *            密钥的版本号
	 * @param expirationDate
	 *            有效期
	 * @param serviceCode
	 *            服务码
	 * @param accNo
	 *            账号
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCVV()} : CVV数据<br>
	 *         </blockquote>
	 */
	public Recv servK017(String icStandard, String keyName,String keyVersion,String expirationDate,String serviceCode,
			String accNo) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K017", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyVersion", keyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("expirationDate", expirationDate)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("serviceCode", serviceCode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("accNo", accNo)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setCVV(api.getString("CVV"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K018  分散主控密钥，并有TK加密输出（暂不支持国密）
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param kmuName
	 *            主控密钥名称
	 * @param kmuKeyVersion
	 *            密钥的版本号
	 * @param tkName
	 *            TK密钥名称
	 * @param tkKeyVersion
	 *            密钥的版本号
	 * @param disperFactor
	 *            分散因子
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getValue()} : 密文<br>
	 *		   {@link Recv#getKeyCheckValue()} : 校验值<br>
	 *         </blockquote>
	 */
	public Recv servK018(String icStandard, String kmuName,String kmuKeyVersion,String tkName,
			String tkKeyVersion, String disperFactor) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K018", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("kmuName", kmuName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("kmuKeyVersion", kmuKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("tkName", tkName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("tkKeyVersion", tkKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("disperFactor", disperFactor)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setKeyValue(api.getString("KeyValue"));
			recv.setKeyCheckValue(api.getString("keyCheckValue"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K019   用zek加密报文
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param keyName
	 *            加密报文密钥名称
	 * @param keyVersion
	 *            密钥的版本号
	 * @param state
	 *            加解密标置位
	 * @param data
	 *            待加/解密数据
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getPCipherData()} : 输出的密文数据<br>
	 *         </blockquote>
	 */
	public Recv servK019(String icStandard, String keyName,String keyVersion,String state,String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K019", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyVersion", keyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("state", state)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("data", data)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setPCipherData(api.getString("pCipherData"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K020  写卡指令（暂不支持国密）
	 *
	 * @param icStandard
	 *            方案ID
	 * @param scheme
	 *            密钥名称
	 * @param rootKeyName
	 *            根密钥名称
	 * @param rootKeyVersion
	 *            根密钥的版本号
	 * @param protectKeyName
	 *            保护密钥名称
	 * @param protectKeyVersion
	 *            保护密钥的版本号
	 * @param discreteData
	 *            离散数据
	 * @param pkDvsData
	 *            保护密钥离散数据
	 * @param iv_cbc
	 *            IV-CBC
	 * @param encryptFillData
	 *            加密填充数据
	 * @param encryptFillOffset
	 *            加密填充数据偏移量
	 * @param ivMac
	 *            算MAC的初始向量
	 * @param macData
	 *            MAC填充数据
	 * @param macOffset
	 *            MAC填充数据偏移量
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getMac()} : MAC值<br>
	 *		   {@link Recv#getCriperData()} : 输出的密文数据<br>
	 *         </blockquote>
	 */
	public Recv servK020(String icStandard, String scheme,String rootKeyName,String rootKeyVersion,String protectKeyName,
			String protectKeyVersion,String discreteData, String pkDvsData, String iv_cbc, String encryptFillData,
			String encryptFillOffset, String ivMac,String macData, String macOffset) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K020", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("scheme", scheme)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("rootKeyName", rootKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("rootKeyVersion", rootKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("protectKeyName", protectKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("protectKeyVersion", protectKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pkDvsData", pkDvsData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("iv_cbc", iv_cbc)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("encryptFillData", encryptFillData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("encryptFillOffset", encryptFillOffset)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("ivMac", ivMac)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("macData", macData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("macOffset", macOffset)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setMac(api.getString("mac"));
			recv.setCriperData(api.getString("criperData"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K021  K021 加密数据（暂不支持国密）
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param rootKeyName
	 *            根密钥名称
	 * @param rootKeyVersion
	 *            根密钥的版本号
	 * @param discreteData
	 *            离散数据
	 * @param data
	 *            数据明文
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCriperData()} : 输出的密文数据<br>
	 *         </blockquote>
	 */
	public Recv servK021(String icStandard, String rootKeyName,String rootKeyVersion,String discreteData,String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K021", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("rootKeyName", rootKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("rootKeyVersion", rootKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("data", data)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setCriperData(api.getString("criperData"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* K022 生成MAC
	* @param icStandard	IC卡规范
	* @param mode 模式
	* @param keyName 密钥名称
	* @param version 密钥版本
	* @param keyValue 密钥密文
	* @param algorithmID 算法标识
	* @param fillMode 自动填充方式
	* @param dataType 数据类型
	* @param data 数据
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getmac()}	:	MAC数据<br>
	* </blockquote>
	*/
	public Recv servK022(
			String icStandard,int mode,String keyName,String version,String keyValue,
			int algorithmID,int fillMode,int dataType,String data){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret = api.start("K022", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setInteger("mode", mode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("version", version)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyValue", keyValue)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("algorithmID", algorithmID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("fillMode", fillMode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("dataType", dataType)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("data", data)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setMac(api.getString("mac"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* K024 ZMK加密转为LMK加密
	* @param icStandard	IC卡规范
	* @param zmkName 保护密钥名称
	* @param version 保护密钥的版本号
	* @param wkName 被保护密钥的名称
	* @param wkByZMK ZMK加密的密钥密文
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servK024(
			String icStandard,String zmkName,String version,String wkName,String wkByZMK){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret = api.start("K024", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("zmkName", zmkName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("version", version)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("wkName", wkName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("wkByZMK", wkByZMK)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();	//结束释放UnionAPI类中静态成员变量
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* K025 导入对称密钥
	* @param icStandard	IC卡规范
	* @param keyName 密钥名称
	* @param keyValue 校验值
	* @param checkValue 校验值
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* </blockquote>
	*/
	public Recv servK025(
			String icStandard,String keyName,String keyValue,String checkValue){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret = api.start("K025", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyValue", keyValue)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("checkValue", checkValue)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			api.end();	//结束释放UnionAPI类中静态成员变量
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* K027 过程密钥加密数据转加密(上海银行需求)(暂不支持国密)
	* @param icStandard	IC卡规范
	* @param masterKeyName 主密钥名称
	* @param masterKeyVersion 主密钥的版本号
	* @param discreteData1 离散主密钥数据
	* @param ChkeyType1 分散后主密钥类型
	* @param algorithmID1 离散主密钥算法标志
	* @param IV1 初始向量1
	* @param srcMode 源加密算法
	* @param dstKeyName 目的密钥名称
	* @param dstKeyVersion 目的密钥版本号
	* @param discreteData2 离散目的密钥数据
	* @param ChkeyType2 分散后目的密钥类型
	* @param algorithmID2 离散目的密钥算法标志
	* @param IV2 初始向量2
	* @param dstMode 目的加密算法
	* @param srcData 密文数据
	* @param iv_cbc 初始向量
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getDstData()}	:	目的密钥加密的密文数据<br>
	* </blockquote>
	*/
	public Recv servK027(
			String icStandard,String masterKeyName,String masterKeyVersion,String discreteData1,String ChkeyType1,
			String algorithmID1,String IV1,String srcMode,String dstKeyName,String dstKeyVersion,String discreteData2,
			String ChkeyType2,String algorithmID2,String IV2,String dstMode,String srcData,String iv_cbc){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret = api.start("K027", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("masterKeyName", masterKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("masterKeyVersion", masterKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("discreteData1", discreteData1)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("ChkeyType1", ChkeyType1)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("algorithmID1", algorithmID1)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("IV1", IV1)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("srcMode", srcMode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dstKeyName", dstKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dstKeyVersion", dstKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("discreteData2", discreteData2)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("ChkeyType2", ChkeyType2)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("algorithmID2", algorithmID2)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("IV2", IV2)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("dstMode", dstMode)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("srcData", srcData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("iv_cbc", iv_cbc)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setDstData(api.getString("dstData"));
			api.end();	//结束释放UnionAPI类中静态成员变量
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* K028 加密数据并算C-MAC（暂不支持国密）
	* @param icStandard	IC卡规范
	* @param masterKeyName 主密钥名称
	* @param masterKeyVersion 主密钥的版本号
	* @param discreteData1 第一次离散数据
	* @param discreteData2 第二次离散数据
	* @param plainData 用来加密的数据
	* @param algorithmID1 第一次离散算法标志
	* @param algorithmID2 第二次离散算法标志
	* @param algorithmID3 用来加密数据算法标志
	* @param IV1 第一次离散初始向量
	* @param IV2 第二次离散初始向量
	* @param IV3 用来加密数据初始向量
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getEncryptData()}	:	加密后数据<br>
	* 			{@link Recv#getCMAC()}	:	C-mac算法计算MAC<br>
	* 			{@link Recv#getICV()}	:	ICV<br>
	* </blockquote>
	*/
	public Recv servK028(
			String icStandard,String masterKeyName,String masterKeyVersion,String discreteData1,String discreteData2,
			String plainData,String algorithmID1,String algorithmID2,String algorithmID3,String IV1,String IV2,
			String IV3){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret = api.start("K028", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("masterKeyName", masterKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("masterKeyVersion", masterKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("discreteData1", discreteData1)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("discreteData2", discreteData2)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainData", plainData)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("algorithmID1", algorithmID1)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("algorithmID2", algorithmID2)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("algorithmID3", algorithmID3)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("IV1", IV1)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("IV2", IV2)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("IV3", IV3)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setEncryptData(api.getString("encryptData"));
			recv.setCMAC(api.getString("CMAC"));
			recv.setICV(api.getString("ICV"));
			api.end();	//结束释放UnionAPI类中静态成员变量
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	* K029 申请IC卡子密钥（青岛银行定制）
	* @param icStandard	IC卡规范
	* @param rootKeyName 种子密钥名称
	* @param rootKeyVersion 种子密钥版本号
	* @param protectKeyName 保护密钥名称
	* @param protectKeyVersion 保护密钥版本号
	* @param discreteNum 种子密钥离散次数
	* @param discreteData 种子密钥离散数据
	* @param pkDvsData 保护密钥离散数据
	* @param keyFormat 密钥密文格式
	* @return
	* 			返回 {@link Recv} 对象
	* 			获取响应信息：
	* <blockquote>
	* 			{@link Recv#getResponseCode()}	:	响应码<br>
	* 			{@link Recv#getResponseRemark()}	:	响应描述<br>
	* 			{@link Recv#getKeyValue()}	:	密钥密文值<br>
	* 			{@link Recv#getCheckValue()}	:	密钥校验值<br>
	* </blockquote>
	*/
	public Recv servK029(
			String icStandard,String rootKeyName,String rootKeyVersion,String protectKeyName,String protectKeyVersion,
			int discreteNum,String discreteData,String pkDvsData,int keyFormat){
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret = api.start("K029", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("rootKeyName", rootKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("rootKeyVersion", rootKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("protectKeyName", protectKeyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("protectKeyVersion", protectKeyVersion)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("discreteNum", discreteNum)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("pkDvsData", pkDvsData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setInteger("keyFormat", keyFormat)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			recv.setKeyValue(api.getString("keyValue"));
			recv.setCheckValue(api.getString("checkValue"));
			api.end();	//结束释放UnionAPI类中静态成员变量
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}




	/**
	 * K030 使用指定的密钥加密多数据块
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param plainData、 plainData1、 plainData2、 plainData3、 plainData4
	 *            明文数据
	 * @param plainDataType
	 *            明文数据类型
	 * @param ciperDataType
	 *            密文数据类型
	 * @param keyName
	 *            密钥用于加密数据
	 * @param version
	 *            密钥版本号
	 * @param algorithmMode
	 *            算法标志
	 * @param plainDataIV、plainData1IV、plainData2IV、plainData3IV、plainData4IV
	 *            数据块初始向量、数据块1初始向量、数据块2初始向量、数据块3初始向量、数据块4初始向量
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCipherData()} : 密钥密文值<br>
	 *		   {@link Recv#getCipherData1()} : 仅当明文数据块1有传值时才显示。<br>
	 *		   {@link Recv#getCipherData2()} : 仅当明文数据块2有传值时才显示。<br>
	 *		   {@link Recv#getCipherData3()} : 仅当明文数据块3有传值时才显示。<br>
	 *		   {@link Recv#getCipherData4()} : 仅当明文数据块4有传值时才显示。<br>
	 *         </blockquote>
	 */
	public Recv servK030(String icStandard, String plainData,String plainData1,String plainData2,String plainData3,
			String plainData4, String plainDataType,String ciperDataType,String keyName,String version,
			int algorithmMode, String plainDataIV,String plainData1IV,String plainData2IV,String plainData3IV,String plainData4IV) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K030", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainData", plainData)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainData1", plainData1)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainData2", plainData2)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainData3", plainData3)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainData4", plainData4)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainDataType", plainDataType)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("ciperDataType", ciperDataType)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("keyName", keyName)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("version", version)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setInteger("algorithmMode", algorithmMode)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("plainDataIV", plainDataIV)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("plainData1IV", plainData1IV)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("plainData2IV", plainData2IV)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("plainData3IV", plainData3IV)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("plainData4IV", plainData4IV)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setCiperData(api.getString("ciperData"));
			recv.setCiperData1(api.getString("ciperData1"));
			recv.setCiperData2(api.getString("ciperData2"));
			recv.setCiperData3(api.getString("ciperData3"));
			recv.setCiperData4(api.getString("ciperData4"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K031 产生分散/过程密钥
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param keyValueByLMK
	 *            主密钥密钥值
	 * @param checkValue
	 *            主密钥的校验值
	 * @param masterKeyType
	 *            主密钥密钥类型
	 * @param disperseKeyType
	 *            分散后密钥类型
	 * @param discreteData
	 *            离散主密钥数据
	 * @param algorithmID
	 *            离散主密钥算法标志
	 * @param IV
	 *            初始向量
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getDerivedKey()} : 分散密钥密文<br>
	 *         </blockquote>
	 */
	public Recv servK031(String icStandard, String keyValueByLMK,String checkValue,String masterKeyType,String disperseKeyType,
			String discreteData, String algorithmID, String IV) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K031", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("keyValueByLMK", keyValueByLMK)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("checkValue", checkValue)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("masterKeyType", masterKeyType)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("disperseKeyType", disperseKeyType)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("algorithmID", algorithmID)) != 0)
				recv.setResponseCode(ret);
			if((ret =api.setString("IV", IV)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setDerivedKey(api.getString("derivedKey"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}

	/**
	 * K032 产生随机数
	 *
	 * @param icStandard
	 *            IC卡规范
	 * @param lengthOfRandomData
	 *            产生随机数的字节数
	 *
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getRandomData()} : 产生的随机数<br>
	 *         </blockquote>
	 */
	public Recv servK032(String icStandard, String lengthOfRandomData) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if((ret=api.start("K032", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if((ret=api.setString("icStandard", icStandard)) != 0)
				recv.setResponseCode(ret);
			if((ret = api.setString("lengthOfRandomData", lengthOfRandomData)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();		//返回响应码
			recv.setResponseCode(ret);
			if(ret!=0) {		//如果发送失败，则可以调用#getResponseRemark()获取错误描述
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}

			recv.setRandomData(api.getString("randomData"));
			api.end();	//结束释放UnionAPI类中静态成员变量

			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}


	//该类用于接收报文响应域，由客户根据接口说明文档自行定义
	public static class Recv{
		private final Map<String, String> strings = new HashMap<String, String>();
		@SuppressWarnings("unused")
		private final Map<String, byte[]> bytes = new HashMap<String, byte[]>();
		private final Map<String, Integer> integers = new HashMap<String, Integer>();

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
		public String getSecurityFileData() {
			return strings.get("securityFileData");
		}

		public void setSecurityFileData(String securityFileData) {
			strings.put("securityFileData", securityFileData);
		}


		public void setCertName(String certName) {
			strings.put("certName", certName);
		}

		public String getCertName() {
			return strings.get("certName");
		}

		// certValue
		public void setCertValue(String certValue) {
			strings.put("certValue", certValue);
		}

		public String getCertValue() {
			return strings.get("certValue");
		}
		// pkExponent 发卡行公钥指数
		public void setPkExponent(String pkExponent) {
			strings.put("pkExponent", pkExponent);
		}

		public String getPkExponent() {
			return strings.get("pkExponent");
		}

		// keyLen 发卡行公钥模长
		public void setKeyLen(String keyLen) {
			strings.put("keyLen", keyLen);
		}

		public String getKeyLen() {
			return strings.get("keyLen");
		}

		// lastPKValue 发卡行公钥余项
		public void setLastPKValue(String lastPKValue) {
			strings.put("lastPKValue", lastPKValue);
		}

		public String getLastPKValue() {
			return strings.get("lastPKValue");
		}

		// expirationDate 发卡行失效日期
		public void setExpirationDate(String expirationDate) {
			strings.put("expirationDate", expirationDate);
		}

		public String getExpirationDate() {
			return strings.get("expirationDate");
		}

		// signCertData 发卡行证书
		public void setSignCertData(String signCertData) {
			strings.put("signCertData", signCertData);
		}

		public String getSignCertData() {
			return strings.get("signCertData");
		}

		// derPK DER编码公钥
		public void setDerPK(String derPK) {
			strings.put("derPK", derPK);
		}

		public String getDerPK() {
			return strings.get("derPK");
		}

		// compM M分量
		public void setCompM(String compM) {
			strings.put("compM", compM);
		}

		public String getCompM() {
			return strings.get("compM");
		}

		// compD D分量
		public void setCompD(String compD) {
			strings.put("compD", compD);
		}

		public String getCompD() {
			return strings.get("compD");
		}

		// compP P分量
		public void setCompP(String compP) {
			strings.put("compP", compP);
		}

		public String getCompP() {
			return strings.get("compP");
		}

		// compQ Q分量
		public void setCompQ(String compQ) {
			strings.put("compQ", compQ);
		}

		public String getCompQ() {
			return strings.get("compQ");
		}

		// compDMP1 DMP1分量
		public void setCompDMP1(String compDMP1) {
			strings.put("compDMP1", compDMP1);
		}

		public String getCompDMP1() {
			return strings.get("compDMP1");
		}

		// compDMQ1 DMQ1分量
		public void setCompDMQ1(String compDMQ1) {
			strings.put("compDMQ1", compDMQ1);
		}

		public String getCompDMQ1() {
			return strings.get("compDMQ1");
		}

		// compCOEF COEF分量
		public void setCompCOEF(String compCOEF) {
			strings.put("compCOEF", compCOEF);
		}

		public String getCompCOEF() {
			return strings.get("compCOEF");
		}

		// pk SM2公钥
		public void setPk(String pk) {
			strings.put("pk", pk);
		}

		public String getPk() {
			return strings.get("pk");
		}

		// vkBykek SM2私钥
		public void setVkBykek(String vkBykek) {
			strings.put("vkBykek", vkBykek);
		}

		public String getVkBykek() {
			return strings.get("vkBykek");
		}

		// lastICPK IC卡公钥余项
		public void setLastICPK(String lastICPK) {
			strings.put("lastICPK", lastICPK);
		}

		public String getLastICPK() {
			return strings.get("lastICPK");
		}

		// signStaticData 签名的静态数据
		public void setSignStaticData(String signStaticData) {
			strings.put("signStaticData", signStaticData);
		}

		public String getSignStaticData() {
			return strings.get("signStaticData");
		}

//		k007
		public String getPlainData(){
			return strings.get("plainData");
		}
		public void setPlainData(String plainData){
			strings.put("plainData",plainData);
		}
//		k008
		public String getDstCiphertext(){
			return strings.get("dstCiphertext");
		}
		public void setDstCiphertext(String dstCiphertext){
			strings.put("dstCiphertext",dstCiphertext);
		}
//		k010
		public String getArpc(){
			return strings.get("arpc");
		}
		public void setArpc(String arpc){
			strings.put("arpc",arpc);
		}



		public String getValue() {
			return strings.get("value");
		}

		public void setValue(String value) {
			strings.put("value", value);
		}

		public String getCheckValue() {
			return strings.get("checkValue");
		}

		public void setCheckValue(String checkValue) {
			strings.put("checkValue", checkValue);
		}

		public String getKeyVersion() {
			return strings.get("keyVersion");
		}

		public void setKeyVersion(String keyVersion) {
			strings.put("keyVersion", keyVersion);
		}

		public String getMac() {
			return strings.get("mac");
		}

		public void setMac(String mac) {
			strings.put("mac", mac);
		}

		public String getCVV() {
			return strings.get("CVV");
		}

		public void setCVV(String CVV) {
			strings.put("CVV", CVV);
		}

		public String getKeyValue() {
			return strings.get("keyValue");
		}

		public void setKeyValue(String keyValue) {
			strings.put("keyValue", keyValue);
		}

		public String getKeyCheckValue() {
			return strings.get("keyCheckValue");
		}

		public void setKeyCheckValue(String keyCheckValue) {
			strings.put("keyCheckValue", keyCheckValue);
		}

		public String getPCipherData() {
			return strings.get("pCipherData");
		}

		public void setPCipherData(String pCipherData) {
			strings.put("pCipherData", pCipherData);
		}

		public String getCriperData() {
			return strings.get("criperData");
		}

		public void setCriperData(String criperData) {
			strings.put("criperData", criperData);
		}


		public String getCiperData() {
			return strings.get("ciperData");
		}

		public void setCiperData(String ciperData) {
			strings.put("ciperData", ciperData);
		}

		public String getCiperData1() {
			return strings.get("ciperData1");
		}

		public void setCiperData1(String ciperData1) {
			strings.put("ciperData1", ciperData1);
		}
		public String getCiperData2() {
			return strings.get("ciperData2");
		}

		public void setCiperData2(String ciperData2) {
			strings.put("ciperData2", ciperData2);
		}
		public String getCiperData3() {
			return strings.get("ciperData3");
		}

		public void setCiperData3(String ciperData3) {
			strings.put("ciperData3", ciperData3);
		}
		public String getCiperData4() {
			return strings.get("ciperData4");
		}

		public void setCiperData4(String ciperData4) {
			strings.put("ciperData4", ciperData4);
		}

		public String getDerivedKey() {
			return strings.get("derivedKey");
		}

		public void setDerivedKey(String derivedKey) {
			strings.put("derivedKey", derivedKey);
		}

		public String getRandomData() {
			return strings.get("randomData");
		}

		public void setRandomData(String randomData) {
			strings.put("randomData", randomData);
		}

		public String getDstData() {
			return strings.get("dstData");
		}
		public void setDstData(String dstData) {
			strings.put("dstData", dstData);
		}

		public String getICV() {
			return strings.get("ICV");
		}
		public void setICV(String ICV) {
			strings.put("ICV", ICV);
		}
		public String getCMAC() {
			return strings.get("CMAC");
		}
		public void setCMAC(String CMAC) {
			strings.put("CMAC", CMAC);
		}
		public String getEncryptData() {
			return strings.get("encryptData");
		}
		public void setEncryptData(String encryptData) {
			strings.put("encryptData", encryptData);
		}


		public static Recv failed(Exception e) {
			final Recv recv = new Recv();
			recv.setResponseCode(-1);
			recv.setResponseRemark(e.getMessage());
			return recv;
		}
	}
}
