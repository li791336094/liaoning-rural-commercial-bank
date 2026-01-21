package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api;

import java.util.HashMap;
import java.util.Map;
import com.union.utils.UnionAPI;

public class UnionIKMS {
	//I00C服务
		public Recv ServI00C(String keyIndex) {
			try {
				int ret = 0;
				Recv recv = new Recv();
				UnionAPI api = new UnionAPI();

				/**
				 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
				 * 不指定则采用配置文件中的设定
				 */
				String userInfo = "";
				String sysID = "";
				String appID = "";
				if ((ret = api.start("I00C", userInfo, sysID, appID)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("keyIndex",keyIndex)) != 0)
					recv.setResponseCode(ret);
				ret = api.send();
				recv.setResponseCode(ret);
				if (ret != 0) {
					recv.setResponseRemark(api.getResponseRemark());
					return recv;
				}
				if (api.getString("algorithmID") != null)
					recv.setAlgorithmID(api.getString("algorithmID"));
				api.end();
				return recv;
			} catch (Exception e) {
				return Recv.failed(e);
			}
		}
		
		/**
		 * 功能:I001 生成MAC/TAC （U3、UB和WD、CF）
		 * 
		 * @param keyIndex      密钥索引/外带密钥
		 * @param keyType       密钥类型
		 * @param mode          模式
		 * @param discreteNum   离散次数
		 * @param algorithmMode 方案ID
		 * @param discreteData  离散数据
		 * @param sessionData   过程数据
		 * @param format        数据格式
		 * @param data          数据
		 * @param iv            初始向量
		 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
		 *         {@link Recv#getResponseCode()} : 响应码<br>
		 *         {@link Recv#getResponseRemark()} : 响应描述<br>
		 *         {@link Recv#getMac()} : mac值<br>
		 *         </blockquote>
		 */
		public Recv ServI001(String keyIndex, String keyType, String mode, String discreteNum, String discreteData, String algorithmMode, String sessionData, String format, String data, String iv) {
			try {
				int ret = 0;
				Recv recv = new Recv();
				UnionAPI api = new UnionAPI();
				/**
				 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
				 * 不指定则采用配置文件中的设定
				 */
				String userInfo = "";
				String sysID = "";
				String appID = "";
				if ((ret = api.start("I001", userInfo, sysID, appID)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("keyIndex", keyIndex)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("keyType", keyType)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("mode", mode)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("discreteNum", discreteNum)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("discreteData", discreteData)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("algorithmMode", algorithmMode)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("sessionData", sessionData)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("format", format)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("data", data)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("iv", iv)) != 0)
					recv.setResponseCode(ret);

				ret = api.send();
				recv.setResponseCode(ret);
				if (ret != 0) {
					recv.setResponseRemark(api.getResponseRemark());
					return recv;
				}
				if (api.getString("mac") != null)
					recv.setMac(api.getString("mac"));

				api.end();
				return recv;
			} catch (Exception e) {
				return Recv.failed(e);
			}
		}
	
		/**
		 * 功能:I002 生成安全密钥数据 （U2和WH）
		 * 
		 * @param keyIndex            密钥索引
		 * @param keyType             密钥类型
		 * @param discreteNum         离散次数
		 * @param discreteData        离散数据
		 * @param encryptMode         加密模式
		 * @param protectKeyType      保护密钥类型
		 * @param protectKeyIndex     保护密钥索引/外带密钥密文
		 * @param protectDiscreteNum  保护密钥离散次数
		 * @param protectDiscreteData 保护密钥离散数据
		 * @param sessionData         过程数据
		 * @param keyPrefix           密钥前缀
		 * @param keySuffix           密钥后缀
		 * @param mode                模式标识
		 * @param apduCmdHead         APUD指令头
		 * @param iv                  初始向量
		 * @param ivCbc               ivCbc初始向量
		 * @param macFlag             Mac输出标志
		 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
		 *         {@link Recv#getResponseCode()} : 响应码<br>
		 *         {@link Recv#getResponseRemark()} : 响应描述<br>
		 *         {@link Recv#getEncData()} : 密文数据<br>
		 *         {@link Recv#getMac()} : mac值<br>
		 *         getCheckValue() {@link Recv#getCheckValue()} :校验值<br>
		 *         </blockquote>
		 */
		public Recv ServI002(String keyIndex, String keyType, String discreteNum, String discreteData, String encryptMode, String protectKeyType, String protectKeyIndex, String protectDiscreteNum, String protectDiscreteData, String sessionData, String keyPrefix, String keySuffix, String mode, String apduCmdHead, String iv, String ivCbc, String macFlag) {
			try {
				int ret = 0;
				Recv recv = new Recv();
				UnionAPI api = new UnionAPI();
				/**
				 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
				 * 不指定则采用配置文件中的设定
				 */
				String userInfo = "";
				String sysID = "";
				String appID = "";
				if ((ret = api.start("I002", userInfo, sysID, appID)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("keyIndex", keyIndex)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("keyType", keyType)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("discreteNum", discreteNum)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("discreteData", discreteData)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("encryptMode", encryptMode)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("protectKeyType", protectKeyType)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("protectKeyIndex", protectKeyIndex)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("protectDiscreteNum", protectDiscreteNum)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("protectDiscreteData", protectDiscreteData)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("sessionData", sessionData)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("keyPrefix", keyPrefix)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("keySuffix", keySuffix)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("mode", mode)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("apduCmdHead", apduCmdHead)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("iv", iv)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("ivCbc", ivCbc)) != 0)
					recv.setResponseCode(ret);
				if ((ret = api.setString("macFlag", macFlag)) != 0)
					recv.setResponseCode(ret);

				ret = api.send();
				recv.setResponseCode(ret);
				if (ret != 0) {
					recv.setResponseRemark(api.getResponseRemark());
					return recv;
				}
				
				if (api.getString("mac") != null)
					recv.setMac(api.getString("mac"));
				if (api.getString("encData") != null)
					recv.setEncData(api.getString("encData"));
				if (api.getString("checkValue") != null)
					recv.setCheckValue(api.getString("checkValue"));

				api.end();
				return recv;
			} catch (Exception e) {
				return Recv.failed(e);
			}
			
		}
	
	/**
	 * 功能:I003 数据加密
	 * 
	 * @param keyIndex     密钥索引/外带密钥
	 * @param keyType      密钥类型
	 * @param discreteNum  离散次数
	 * @param discreteData 离散数据
	 * @param encryptMode  加密模式
	 * @param sessionData  过程数据
	 * @param format       数据格式
	 * @param ivCbc        ivCbc初始向量
	 * @param data         待加密的数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getEncData()} : 加密后的数据<br>
	 *         </blockquote>
	 */
	public Recv ServI003(String keyIndex, String keyType, String discreteNum, String discreteData, String encryptMode, String sessionData, String format, String ivCbc, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();

			/**
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("I003", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("discreteNum", discreteNum)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("encryptMode", encryptMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sessionData", sessionData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("format", format)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("ivCbc", ivCbc)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (api.getString("encData") != null)
				recv.setEncData(api.getString("encData"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * 功能:I004 数据解密
	 * 
	 * @param keyIndex     密钥索引/外带密钥
	 * @param keyType      密钥类型
	 * @param discreteNum  离散次数
	 * @param discreteData 离散数据
	 * @param encryptMode  加密模式
	 * @param sessionData  过程数据
	 * @param format       数据格式
	 * @param ivCbc        ivCbc初始向量
	 * @param data         待解密的数据
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getDecData()} : 解密后的数据<br>
	 *         </blockquote>
	 */
	public Recv ServI004(String keyIndex, String keyType, String discreteNum, String discreteData, String encryptMode, String sessionData, String format, String ivCbc, String data) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/**
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("I004", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("discreteNum", discreteNum)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("encryptMode", encryptMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("sessionData", sessionData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("format", format)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("ivCbc", ivCbc)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("data", data)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (api.getString("decData") != null)
				recv.setDecData(api.getString("decData"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * I005 使用指定的密钥加密数据（DES用TG，SM4用WA）
	 * @param plainData  明文数据
	 * @param keyIndex	密钥索引/外带密钥
	 * @param keyType	密钥类型
	 * @param algorithmMode  算法标志
	 * @param IV	初始向量                           
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCiperData()} : 密钥密文值<br>
	 *         </blockquote>
	 */
	public Recv servI005(String plainData,String keyIndex,String keyType,
			String algorithmMode,String IV) {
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
			if ((ret = api.start("I005", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("plainData", plainData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algorithmMode", algorithmMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("IV", IV)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (api.getString("ciperData") != null)
				recv.setCiperData(api.getString("ciperData"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * I006 使用指定的密钥解密数据
	 * @param ciperData  加密数据
	 * @param keyIndex	密钥索引/外带密钥
	 * @param keyType	密钥类型
	 * @param algorithmMode  算法标志
	 * @param IV	初始向量                           
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getCiperData()} : 密钥密文值<br>
	 *         </blockquote>
	 */
	public Recv servI006(String ciperData,String keyIndex,String keyType,
			String algorithmMode,String IV) {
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
			if ((ret = api.start("I006", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("ciperData", ciperData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyType", keyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algorithmMode", algorithmMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("IV", IV)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (api.getString("plainData") != null)
				recv.setCiperData(api.getString("plainData"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * I007 转加密数据 （DES用Y1，SM4用WF）
	 * @param srcKeyIndex  源密钥
	 * @param srcKeyType	源密钥类型
	 * @param srcMode	源加密算法
	 * @param dstKeyIndex  目的密钥
	 * @param dstKeyType	目的密钥类型
	 * @param dstMode	目的加密算法
	 * @param srcCiphertext	密文数据
	 * @param IV	初始向量                           
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getDstCiphertext()} : 密文数据<br>
	 *         </blockquote>
	 */
	public Recv servI007(String srcKeyIndex,String srckeyType,String srcMode,
			String dstkeyIndex,String dstkeyType,String dstMode,
			String srcCiphertext,String IV) {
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
			if ((ret = api.start("I007", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("srcKeyIndex", srcKeyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("srckeyType", srckeyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("srcMode", srcMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dstKeyIndex", dstkeyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dstkeyType", dstkeyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dstMode", dstMode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("srcCiphertext", srcCiphertext)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("IV", IV)) != 0)
				recv.setResponseCode(ret);

			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (api.getString("dstCiphertext") != null)
				recv.setCiperData(api.getString("dstCiphertext"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * 功能:I008 离散生成密钥
	 * 
	 * @param keyIndex     密钥索引/密钥密文
	 * @param Mode         离散方式
	 * @param srcKeyType   源密钥类型
	 * @param dstKeyType   目的密钥类型
	 * @param discreteData 离散数据
	 * @param IV           初始向量
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getKeyValue()} : 密钥密文<br>
	 *         {@link Recv#getCheckValue()} : 校验值<br>
	 *         </blockquote>
	 */
	public Recv ServI008(String keyIndex, String Mode, String srcKeyType, String dstKeyType, String discreteData, String IV) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();

			/**
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("I008", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("Mode", Mode)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("srcKeyType", srcKeyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("dstKeyType", dstKeyType)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("IV", IV)) != 0)
				recv.setResponseCode(ret);
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			if (api.getString("keyValue") != null)
				recv.setKeyValue(api.getString("keyValue"));
			if (api.getString("checkValue") != null)
				recv.setCheckValue(api.getString("checkValue"));
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * 功能:I00D 生成公私钥对 （SM4:K1）
	 * 
	 * @param algorithm           算法标识
	 * @param keyIndex            密钥名称
	 * @param pkLength            公钥模长
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getPK()} : 公钥值<br>
	 *         {@link Recv#getKeyIndex()} : 密钥名称<br>
	 *         </blockquote>
	 */
	public Recv ServI00D(String keyIndex, String algorithm,String pkLength) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/**
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("I00D", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("algorithm", algorithm)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("pkLength", pkLength)) != 0)
				recv.setResponseCode(ret);
			
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			if (api.getString("pk") != null)
				recv.setPK(api.getString("pk"));
			if (api.getString("keyIndex") != null)
				recv.setKeyIndex(api.getString("keyIndex"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * 功能:I00E  离散密钥，用公钥保护加密输出 （SM4:WE）
	 * 
	 * @param discreteData        离散数据
	 * @param keyIndex            密钥索引
	 * @param PkprotectKey        公钥保护密钥
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getKeyValue()} : 密钥密文值<br>
	 *         {@link Recv#getCheckValue()} : 密钥校验值<br>
	 *         </blockquote>
	 */
	public Recv ServI00E(String keyIndex, String discreteData,String PkprotectKey) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/**
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("I00E", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("discreteData", discreteData)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("PkprotectKey", PkprotectKey)) != 0)
				recv.setResponseCode(ret);
			
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			if (api.getString("encKey") != null)
				recv.setKeyValue(api.getString("encKey"));
			if (api.getString("checkValue") != null)
				recv.setCheckValue(api.getString("checkValue"));
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	/**
	 * 功能:I00F  私钥解密
	 * 
	 * @param encData             密文数据
	 * @param keyIndex            密钥名称
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getDecData()} : 解密数据<br>
	 *         </blockquote>
	 */
	public Recv ServI00F(String keyIndex, String encData) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/**
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("I00F", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("encData", encData)) != 0)
				recv.setResponseCode(ret);
		
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			if (api.getString("decData") != null)
				recv.setDecData(api.getString("decData"));
		
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	/**
	 * 功能:I00G 公钥加密
	 * 
	 * @param decData             待加密数据
	 * @param keyIndex            密钥名称
	 * @return 返回 {@link Recv} 对象 获取响应信息： <blockquote>
	 *         {@link Recv#getResponseCode()} : 响应码<br>
	 *         {@link Recv#getResponseRemark()} : 响应描述<br>
	 *         {@link Recv#getEncData()} : 密文数据<br>
	 *         </blockquote>
	 */
	public Recv ServI00G(String keyIndex, String decData) {
		try {
			int ret = 0;
			Recv recv = new Recv();
			UnionAPI api = new UnionAPI();
			/**
			 * userInfo、sysID、appID可供用户自定 userInfo: 不指定则由API自动生成； sysID、appID:
			 * 不指定则采用配置文件中的设定
			 */
			String userInfo = "";
			String sysID = "";
			String appID = "";
			if ((ret = api.start("I00G", userInfo, sysID, appID)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("keyIndex", keyIndex)) != 0)
				recv.setResponseCode(ret);
			if ((ret = api.setString("decData", decData)) != 0)
				recv.setResponseCode(ret);
		
			
			ret = api.send();
			recv.setResponseCode(ret);
			if (ret != 0) {
				recv.setResponseRemark(api.getResponseRemark());
				return recv;
			}
			
			if (api.getString("encData") != null)
				recv.setEncData(api.getString("encData"));
		
			
			api.end();
			return recv;
		} catch (Exception e) {
			return Recv.failed(e);
		}
	}
	
	
	// 该类用于接收报文响应域，由客户跟进接口说明文档自行定义
		public static class Recv {
			private final Map<String, String> strings = new HashMap<String, String>();
			@SuppressWarnings("unused")
			private final Map<String, byte[]> bytes = new HashMap<String, byte[]>();
			private final Map<String, Integer> integers = new HashMap<String, Integer>();

			public String getMac() {
				return strings.get("mac");
			}
			public void setMac(String mac) {
				strings.put("mac", mac);
			}
			
			
			public String getEncData() {
				return strings.get("encData");
			}
			public void setEncData(String encData) {
				strings.put("encData", encData);
			}

			public String getCheckValue() {
				return strings.get("checkValue");
			}
			public void setCheckValue(String checkValue) {
				strings.put("checkValue", checkValue);
			}

			
			public String getDecData() {
				return strings.get("decData");
			}
			public void setDecData(String decData) {
				strings.put("decData", decData);
			}

			public String getCiperData() {
				return strings.get("ciperData");
			}
			public void setCiperData(String ciperData) {
				strings.put("ciperData", ciperData);
			}
			
			public String getDstCiphertext() {
				return strings.get("dstCiphertext");
			}
			public void setDstCiphertext(String dstCiphertext) {
				strings.put("dstCiphertext", dstCiphertext);
			}
			
			public String getKeyValue() {
				return strings.get("keyValue");
			}
			public void setKeyValue(String keyValue) {
				strings.put("keyValue", keyValue);
			}
			
			public String getPlainData() {
				return strings.get("plainData");
			}
			public void setPlainData(String plainData) {
				strings.put("plainData", plainData);
			}
			
			public String getPK() {
				return strings.get("pk");
			}
			public void setPK(String pk) {
				strings.put("pk", pk);
			}
			
			public String getKeyIndex() {
				return strings.get("keyIndex");
			}
			public void setKeyIndex(String keyIndex) {
				strings.put("keyIndex", keyIndex);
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
			
			public String getAlgorithmID() {
				return strings.get("algorithmID");
			}

			public void setAlgorithmID(String algorithmID) {
				strings.put("algorithmID", algorithmID);
			}
			
			public static Recv failed(Exception e) {
				final Recv recv = new Recv();
				recv.setResponseCode(-1);
				recv.setResponseRemark(e.getMessage());
				return recv;
			}
		}
}
