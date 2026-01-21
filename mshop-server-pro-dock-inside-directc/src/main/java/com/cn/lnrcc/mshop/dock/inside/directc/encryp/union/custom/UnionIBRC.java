package com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.custom;

import java.math.BigInteger;

import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionIKMS;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.union.api.UnionIKMS.Recv;
import com.union.utils.Checker;

public class UnionIBRC {

	private static UnionIKMS ikms = new UnionIKMS();

	private final static String XORSTRING = "FFFFFFFFFFFFFFFF";// 做异或运算的16进制字符串

	private final static String DES = "0";// 算法ID，0表示DES,1表示SM4,2表示SM1

	private final static String SM4 = "1";

	private final static String SM1 = "2";

	/**
	 * 初始化库,传入访问密钥
	 * @param url 服务器地址
	 * @param clientName 服务帐户名称 
	 * @param secretId 凭证ID(16进制字符串)
	 * @param secretKey 凭证密钥(16进制字符串)
	 * @return 0 成功,其他:失败
	 */
	public int IBRC_initialize_1(String url, String clientName, String secretId, String secretKey) {
		return 0;
	}
	
	/**
	 * 初始化库，不传入访问密钥，通过回调方式计算接口签名
	 * @param url 服务器地址
	 * @param clientName 服务帐户名称 
	 * @param secretId 凭证ID(16进制字符串)
	 * @param hmac 回调函数接口
	 * @return 0 成功,其他:失败
	 */
	public int IBRC_initialize_2(String url, String clientName, String secretId, Hmac hmac) {
		return 0;
	}
	
	/**
	 * 初始化库
	 * @param projName 项目名称
	 */
	public void IBRC_setProjectName(String projName) {
		
	}
	
	/**
	 * 获取密钥
	 * 
	 * @param kAlias     密钥别名
	 * @param deriveData 离散数据
	 * @param dstKeyType 密钥类型
	 * @return SymmKey 密钥对象
	 */
	public SymmKey IBRC_getKey(String kAlias, String deriveData, String dstKeyType) {
		// 调用I00C服务获取算法ID
		Recv recvI00C = returnI00C(kAlias);
		Message input = new Message();
		input.setPadding_mode(2);
		// mode值为02表示使用ECB方式产生分散子密钥
		String mode = String.format("%02d", input.getPadding_mode());
		String discreteNum = null;
		if (deriveData != null) {
			Checker.checkArgument(deriveData.length() % 8 == 0 && deriveData.length() % 16 == 0 || deriveData.length() % 32 == 0, "deriveData离散数据输入错误");
			if (recvI00C.getAlgorithmID().equals(DES)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
			}
			if (recvI00C.getAlgorithmID().equals(SM4)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
				String data[] = new String[Integer.parseInt(discreteNum)];
				StringBuffer xorData = new StringBuffer(Integer.parseInt(discreteNum));
				for (int i = 0; i < Integer.parseInt(discreteNum); i++) {
					data[i] = deriveData.substring(i, 16 * (1 + i));
					xorData.append(data[i] + HexXor(data[i], XORSTRING));
				}
				deriveData = xorData.toString();
			}
			if (recvI00C.getAlgorithmID().equals(SM1)) {
				discreteNum = String.valueOf(deriveData.length() / 8);
			}
		}
		String iv = null;
		if (mode.equals("01")) {
			if (recvI00C.getAlgorithmID().equals(DES)) {
				Checker.checkArgument(input.getIv() != null, "CBC模式，IV不能为null");
				if (input.getIv() != null) {
					iv = input.getIv();
				}
			}
		}
		// 调用I008服务获取密钥
		Recv recv = ikms.ServI008(kAlias, mode, null, dstKeyType, deriveData.toUpperCase(), iv);
		SymmKey key_out = new SymmKey();
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				key_out.setCkv(recv.getCheckValue());
				key_out.setK_value(recv.getKeyValue());
			} else {
				Checker.checkArgument(recv.getResponseCode() == 0, "响应码：" + recv.getResponseCode() + ",响应信息：" + recv.getResponseRemark());
			}
		}
		return key_out;
	}

	/**
	 * 数据加密
	 * 
	 * @param kAlias      密钥别名
	 * @param deriveData  密钥分散数据
	 * @param sessionData 过程数据
	 * @param mode        加解密模式 0- ECB 1-CBC
	 * @param input       输入数据
	 * @return output 返回密文
	 */
	public Message IBRC_encrypt(String kAlias, String deriveData, String sessionData, int mode, Message input) {
		Recv recvI00C = returnI00C(kAlias);
		String discreteNum = null;
		if (deriveData != null) {
			Checker.checkArgument(deriveData.length() % 16 == 0, "deriveData为16的倍数");
			if (recvI00C.getAlgorithmID().equals(DES) || recvI00C.getAlgorithmID().equals(SM4)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
			}
			if (recvI00C.getAlgorithmID().equals(SM1)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
				String data[] = new String[Integer.parseInt(discreteNum)];
				StringBuffer xorData = new StringBuffer(Integer.parseInt(discreteNum));
				for (int i = 0; i < Integer.parseInt(discreteNum); i++) {
					data[i] = deriveData.substring(i, 16 * (1 + i));
					xorData.append(data[i] + HexXor(data[i], XORSTRING));
				}
				deriveData = xorData.toString();
			}
		}
		Checker.checkArgument(mode == 0 || mode == 1, "mode只能为0或者为1");
		String iv = null;
		if (mode == 1) {

			if (input.getIv() != null) {
				if (recvI00C.getAlgorithmID().equals(SM4)) {
					Checker.checkArgument(input.getIv().length() == 32, "SM4算法时,iv向量长度为32H");
				}
				if (recvI00C.getAlgorithmID().equals(DES)) {
					Checker.checkArgument(input.getIv().length() == 16, "DES算法时,iv向量长度为16H");
				}
				iv = input.getIv();
			} else {
				Checker.checkArgument(input.getIv() != null, "CBC模式,iv向量不能为null");
			}
		}
		if (sessionData != null) {
			if (recvI00C.getAlgorithmID().equals(SM4)) {
				Checker.checkArgument(sessionData.length() == 4, "密钥算法为SM4时,过程数据为4H");
			}
			if (recvI00C.getAlgorithmID().equals(DES) || recvI00C.getAlgorithmID().equals(SM1)) {
				Checker.checkArgument(sessionData.length() == 16, "密钥算法为SM1或者DES时,过程数据为16H");
			}
		}
		if (input.getMsg() != null) {
			if (recvI00C.getAlgorithmID().equals(DES)) {
				Checker.checkArgument(input.getMsg().length() % 16 == 0, "密钥算法为DES时,待加密数据为N*16H");
			}
			if (recvI00C.getAlgorithmID().equals(SM1) || recvI00C.getAlgorithmID().equals(SM4)) {
				Checker.checkArgument(input.getMsg().length() % 32 == 0, "密钥算法为SM1或SM4时,待加密数据为N*32H");
			}
		}
		String Mode = String.format("%02d", mode + 1);
		Recv recv = ikms.ServI003(kAlias, null, discreteNum, deriveData, Mode, sessionData, "0", iv, input.getMsg());
		Message output = new Message();
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				output.setMsg(recv.getEncData());
			} else {
				Checker.checkArgument(recv.getResponseCode() == 0, "响应码：" + recv.getResponseCode() + ",响应信息：" + recv.getResponseRemark());
			}
		}
		return output;
	}

	/**
	 * 数据解密
	 * 
	 * @param kAlias      密钥别名
	 * @param deriveData  密钥分散数据
	 * @param sessionData 过程数据
	 * @param mode        加解密模式 0- ECB 1-CBC
	 * @param input       输入数据
	 * @return Message 明文
	 */
	public Message IBRC_decrypt(String kAlias, String deriveData, String sessionData, int mode, Message input) {
		Recv recvI00C = returnI00C(kAlias);
		String discreteNum = null;
		if (deriveData != null) {
			Checker.checkArgument(deriveData.length() % 16 == 0, "deriveData为16的倍数");

			if (recvI00C.getAlgorithmID().equals(DES) || recvI00C.getAlgorithmID().equals(SM4)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
			}
			if (recvI00C.getAlgorithmID().equals(SM1)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
				String data[] = new String[Integer.parseInt(discreteNum)];
				StringBuffer xorData = new StringBuffer(Integer.parseInt(discreteNum));
				for (int i = 0; i < Integer.parseInt(discreteNum); i++) {
					data[i] = deriveData.substring(i, 16 * (1 + i));
					xorData.append(data[i] + HexXor(data[i], XORSTRING));
				}
				deriveData = xorData.toString();
			}
		}
		Checker.checkArgument(mode == 0 || mode == 1, "mode只能为0或者为1");
		String iv = null;
		if (mode == 1) {
			if (input.getIv() != null) {
				if (recvI00C.getAlgorithmID().equals(SM4)) {
					Checker.checkArgument(input.getIv().length() == 32, "SM4算法时,iv向量长度为32H");
				}
				if (recvI00C.getAlgorithmID().equals(DES)) {
					Checker.checkArgument(input.getIv().length() == 16, "DES算法时,iv向量长度为16H");
				}
				iv = input.getIv();
			} else {
				Checker.checkArgument(input.getIv() != null, "CBC模式,iv向量不能为null");
			}
		}
		if (sessionData != null) {
			if (recvI00C.getAlgorithmID().equals(SM4)) {
				Checker.checkArgument(sessionData.length() == 4, "算法为SM4时，过程数据为4H");
			}
			if (recvI00C.getAlgorithmID().equals(DES)) {
				Checker.checkArgument(sessionData.length() == 16, "算法为DES时，过程数据为16H");
			}
		}
		String Mode = String.format("%02d", mode + 1);
		Recv recv = ikms.ServI004(kAlias, null, discreteNum, deriveData, Mode, sessionData, "0", iv, input.getMsg());
		Message output = new Message();
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				output.setMsg(recv.getDecData());
			} else {
				Checker.checkArgument(recv.getResponseCode() == 0, "响应码：" + recv.getResponseCode() + ",响应信息：" + recv.getResponseRemark());
			}
		}
		return output;
	}

	/**
	 * 计算mac
	 * 
	 * @param kAlias      密钥别名
	 * @param deriveData  密钥分散数据
	 * @param sessionData 过程数据
	 * @param mode        模式 0- ANSI_X9_19MAC
	 * @param input       输入数据
	 * @return mac值
	 */
	public String IBRC_mac(String kAlias, String deriveData, String sessionData, int mode, Message input) {
		Recv recvI00C = returnI00C(kAlias);
		String discreteNum = null;
		if (deriveData != null) {
			Checker.checkArgument(deriveData.length() % 16 == 0, "deriveData为16的倍数");
			if (recvI00C.getAlgorithmID().equals(DES) || recvI00C.getAlgorithmID().equals(SM4)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
			}
			if (recvI00C.getAlgorithmID().equals(SM1)) {
				discreteNum = String.valueOf(deriveData.length() / 16);
				String data[] = new String[Integer.parseInt(discreteNum)];
				StringBuffer xorData = new StringBuffer(Integer.parseInt(discreteNum));
				for (int i = 0; i < Integer.parseInt(discreteNum); i++) {
					data[i] = deriveData.substring(i, 16 * (1 + i));
					xorData.append(data[i] + HexXor(data[i], XORSTRING));
				}
				deriveData = xorData.toString();
			}
		}
		if (sessionData != null) {
			if (recvI00C.getAlgorithmID().equals(DES)) {
				Checker.checkArgument(sessionData.length() == 16, "算法为DES时，过程数据为16H");
			}
			if (recvI00C.getAlgorithmID().equals(SM4)) {
				Checker.checkArgument(sessionData.length() == 4, "算法为SM4时，过程数据为4H");
			}
			if (recvI00C.getAlgorithmID().equals(SM1)) {
				Checker.checkArgument(sessionData.length() == 32, "算法为SM1时，过程数据为32H");
			}
		}
		Checker.checkArgument(mode == 0, "mode只能为0");
		mode = mode + 1;
		if (recvI00C.getAlgorithmID().equals(DES)) {
			if (sessionData != null && mode == 5) {
				Checker.checkArgument(sessionData.length() == 16, "算法为DES时，过程数据为16H");
			}
			if (input.getIv() != null) {
				Checker.checkArgument(input.getIv().length() == 16, "算法为DES时，iv向量为16H");
			}
		}
		if (recvI00C.getAlgorithmID().equals(SM4)) {
			if (sessionData != null) {
				Checker.checkArgument(sessionData.length() == 4, "算法为SM4时，过程数据为4H");
			}
			if (input.getIv() != null) {
				Checker.checkArgument(input.getIv().length() == 32, "算法为SM4时，iv向量为32H");
			}
		}
		if (recvI00C.getAlgorithmID().equals(SM1)) {
			if (sessionData != null) {
				Checker.checkArgument(sessionData.length() == 32, "算法为SM1时，过程数据为32H");
			}
			if (input.getIv() != null) {
				Checker.checkArgument(input.getIv().length() == 32, "算法为SM1时，iv向量为32H");
			}
		}
		Recv recv = ikms.ServI001(kAlias, null, String.valueOf(mode), discreteNum, deriveData, null, sessionData, null, input.getMsg(), input.getIv());
		String mac = null;
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				mac = recv.getMac();
			} else {
				Checker.checkArgument(recv.getResponseCode() == 0, "响应码：" + recv.getResponseCode() + ",响应信息：" + recv.getResponseRemark());
			}
		}
		return mac;
	}

	/**
	 * 加密并导出密钥
	 * 
	 * @param kAlias            密钥别名
	 * @param deriveData        密钥分散数据
	 * @param wrapKeyAlias      保护密钥别名
	 * @param wrapKeyDeriveData 保护密钥分散数据
	 * @param sessionData       过程数据
	 * @param wrapMethod        保护密钥加密方式
	 * @param mode              保护密钥保护导出根密钥的加密模式
	 * @param iv                iv向量
	 * @param keyPrefix         密钥前缀
	 * @param keySuffix         密钥后缀
	 * @return wrappedKey WrappedKey对象
	 */
	public WrappedKey IBRC_exportKey(String kAlias, String discreteData, String wrapKeyAlias, String wrapKeyDeriveData, String sessionData, String wrapMethod, int mode, String iv, String keyPrefix, String keySuffix) {
		Recv recvI00C = returnI00C(kAlias);
		String discreteNum = null;
		if (discreteData != null) {
			Checker.checkArgument(discreteData.length() % 16 == 0, "deriveData为16的倍数");
			if (recvI00C.getAlgorithmID().equals(DES) || recvI00C.getAlgorithmID().equals(SM4)) {
				discreteNum = String.valueOf(discreteData.length() / 16);
			}
			if (recvI00C.getAlgorithmID().equals(SM1)) {
				discreteNum = String.valueOf(discreteData.length() / 16);
				String data[] = new String[Integer.parseInt(discreteNum)];
				StringBuffer xorData = new StringBuffer(Integer.parseInt(discreteNum));
				for (int i = 0; i < Integer.parseInt(discreteNum); i++) {
					data[i] = discreteData.substring(i, 16 * (1 + i));
					xorData.append(data[i] + HexXor(data[i], XORSTRING));
				}
				discreteData = xorData.toString();
			}
		}

		String protectDiscreteNum = null;
		if (wrapKeyDeriveData != null) {
			Checker.checkArgument(wrapKeyDeriveData.length() % 16 == 0, "wrapKeyDeriveData为16的倍数");
			if (recvI00C.getAlgorithmID().equals(DES) || recvI00C.getAlgorithmID().equals(SM4)) {
				protectDiscreteNum = String.valueOf(wrapKeyDeriveData.length() / 16);
			}
			if (recvI00C.getAlgorithmID().equals(SM1)) {
				protectDiscreteNum = String.valueOf(wrapKeyDeriveData.length() / 16);
				String data[] = new String[Integer.parseInt(protectDiscreteNum)];
				StringBuffer xorData = new StringBuffer(Integer.parseInt(protectDiscreteNum));
				for (int i = 0; i < Integer.parseInt(protectDiscreteNum); i++) {
					data[i] = wrapKeyDeriveData.substring(i, 16 * (1 + i));
					xorData.append(data[i] + HexXor(data[i], XORSTRING));
				}
				wrapKeyDeriveData = xorData.toString();
			}
		}
		if (sessionData != null) {
			if (!recvI00C.getAlgorithmID().equals(DES)) {
				Checker.checkArgument(sessionData.length() == 32, "过程数据为32H");
			}
		}

		if (mode == 1) {
			if (iv != null) {
				if (recvI00C.getAlgorithmID().equals(DES)) {
					Checker.checkArgument(iv.length() == 16, "算法为DES时，iv向量为16H");
				} 
				if(recvI00C.getAlgorithmID().equals(SM1) || recvI00C.getAlgorithmID().equals(SM4)) {
					Checker.checkArgument(iv.length() == 32, "算法为SM1或者SM4时，iv向量为32H");
				}
			}
		}
		mode = mode + 2;
		String Mode = String.valueOf(mode);
		Recv recv = ikms.ServI002(kAlias, null, discreteNum, discreteData, Mode, null, wrapKeyAlias, protectDiscreteNum, wrapKeyDeriveData, sessionData, keyPrefix, keySuffix, null, null, null, iv, null);
		WrappedKey wrappedKey = new WrappedKey();
		if (recv != null) {
			if (recv.getResponseCode() == 0) {
				wrappedKey.setKeyValue(recv.getEncData());
				wrappedKey.setCheckValue(recv.getCheckValue());
			} else {
				Checker.checkArgument(recv.getResponseCode() == 0, "响应码：" + recv.getResponseCode() + ",响应信息：" + recv.getResponseRemark());
			}
		}
		return wrappedKey;
	}

	/**
	 * 两个16进制字符串做异或运算
	 * 
	 * @param value1 16进制字符串参数
	 * @param value2 16进制字符串参数
	 * @return 字符串
	 */
	public String HexXor(String value1, String value2) {
		return new BigInteger(value1, 16).xor(new BigInteger(value2, 16)).toString(16);
	}

	// 调用I00C服务，返回一个Recv实例
	public Recv returnI00C(String keyIndex) {
		Recv recvI00C = ikms.ServI00C(keyIndex);
		if (recvI00C != null) {
			if (recvI00C.getResponseCode() != 0) {
				Checker.checkArgument(recvI00C.getResponseCode() == 0, "响应码：" + recvI00C.getResponseCode() + ",响应信息：" + recvI00C.getResponseRemark());
			}
		}
		return recvI00C;
	}
}
