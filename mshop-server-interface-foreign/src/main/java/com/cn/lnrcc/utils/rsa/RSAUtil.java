package com.cn.lnrcc.utils.rsa;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStore.PasswordProtection;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Enumeration;

import javax.crypto.Cipher;
import javax.security.cert.X509Certificate;

import com.cn.lnrcc.utils.base.Base64Util;

import android.content.Context;
import android.content.res.AssetManager;

public class RSAUtil {

	// android的rsa加密方式是RSA/ECB/NoPadding，而标准jdk是RSA/ECB/PKCS1Padding
	// 默认值："RSA"
	public static RSAPublicKey getRSAPublicKey(String exponent, String modulus) throws Exception {
        BigInteger m = new BigInteger(modulus, 16);
        BigInteger e = new BigInteger(exponent, 16);
        RSAPublicKeySpec spec = new RSAPublicKeySpec(m, e);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        RSAPublicKey pk = (RSAPublicKey)kf.generatePublic(spec);
        return pk;
    }
    public static PublicKey getPublicKey(String exponent, String modulus) throws Exception {
        BigInteger m = new BigInteger(modulus, 16);
        BigInteger e = new BigInteger(exponent, 16);
        RSAPublicKeySpec spec = new RSAPublicKeySpec(m, e);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        return kf.generatePublic(spec);
    }
	public static PublicKey getPublicKey(String publicKey) throws Exception {
		X509Certificate x509 = X509Certificate.getInstance(Base64Util.decodeByte(publicKey));
		return x509.getPublicKey();
	}
	public static PublicKey getPublicKeyFile(String resourceName) throws Exception {
        FileInputStream inputStream = new FileInputStream(resourceName);
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        try {
            Certificate certificate = cf.generateCertificate(inputStream);
            return (PublicKey) (certificate != null ? certificate.getPublicKey() : null);
        } finally {
            inputStream.close();
        }
    }
    public static String[] getPublicKey(PublicKey publicKey) throws Exception {
        RSAPublicKey rsaPublicKey = (RSAPublicKey) publicKey;
        System.out.println("publicKey Mod: " + rsaPublicKey.getModulus().toString(16));
        System.out.println("publicKey Exp: " + rsaPublicKey.getPublicExponent().toString(16));
        String[] publicKey16 = new String[2];
        publicKey16[0] = rsaPublicKey.getModulus().toString(16);
        publicKey16[1] = rsaPublicKey.getPublicExponent().toString(16);
        return publicKey16;
    }
    public static String getPublicKeyFile(Object object, String fileName) {
   		Context context = (Context) object;
        StringBuilder stringBuilder = new StringBuilder();
        try {
            AssetManager assetManager = context.getAssets();
            BufferedReader bf = new BufferedReader(new InputStreamReader(
                    assetManager.open(fileName)));
            String line;
            while ((line = bf.readLine()) != null) {
                if("".equals(line)
                		|| line.charAt(0)=='-'
//                		|| readLine.indexOf("-") > 0
                		){
                    continue;
                }else{
                	stringBuilder.append(line);
                	stringBuilder.append('\n');
                }
            	
//                stringBuilder.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println(stringBuilder.toString());
        return stringBuilder.toString();
    }
	public static RSAPrivateKey getRSAPrivateKey(String exponent, String modulus) throws Exception {
        BigInteger m = new BigInteger(modulus, 16);
        BigInteger e = new BigInteger(exponent, 16);
        RSAPrivateKeySpec spec = new RSAPrivateKeySpec(m, e);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        RSAPrivateKey pk = (RSAPrivateKey)kf.generatePrivate(spec);
        return pk;
    }
    public static String[] getPrivateKey(PrivateKey privateKey) throws Exception {
        RSAPrivateKey rsaPrivateKey = (RSAPrivateKey) privateKey;
        System.out.println("privateKey Mod: " + rsaPrivateKey.getModulus().toString(16));
        System.out.println("privateKey Exp: " + rsaPrivateKey.getPrivateExponent().toString(16));
        String[] publicKey16 = new String[2];
        publicKey16[0] = rsaPrivateKey.getModulus().toString(16);
        publicKey16[1] = rsaPrivateKey.getPrivateExponent().toString(16);
        return publicKey16;
    }
    
    public static PrivateKey getPrivateKeyPKCS12(String privateKey, String password) throws Exception {
        try {
        	KeyStore keystore = KeyStore.getInstance("PKCS12");
            keystore.load(stringToInputStream(privateKey), new PasswordProtection(password.toCharArray()).getPassword());
            Enumeration enumeration = keystore.aliases();
            String alias = null;
            for (int i = 0; enumeration.hasMoreElements(); i++)
            {
                alias = enumeration.nextElement().toString();
                if (i >= 1)
                {
                }
            }
            return (PrivateKey) keystore.getKey(alias, new PasswordProtection(password.toCharArray()).getPassword());
        } catch (Exception e) {
        	e.printStackTrace();
        }
        return null;
    }
    public static PrivateKey getPrivateKeyPKCS12File(String resourceName, String password) throws Exception {
        InputStream istream = new FileInputStream(resourceName);
        KeyStore keystore;
        String alias;
        try {
            keystore = KeyStore.getInstance("PKCS12");
            keystore.load(istream, new PasswordProtection(password.toCharArray()).getPassword());
            Enumeration enumeration = keystore.aliases();
            alias = null;
            for (int i = 0; enumeration.hasMoreElements(); i++) {
                alias = enumeration.nextElement().toString();
                if (i >= 1) {
                }
            }
            return (PrivateKey) keystore.getKey(alias, new PasswordProtection(password.toCharArray()).getPassword());
        } finally {
            if (istream != null) {
                istream.close();
            }
        }
    }
    public static PrivateKey getPrivateKeyPKCS12File(Object object, String resourceName, String password) throws Exception {
    	Context context = (Context) object;
        AssetManager assetManager = context.getAssets();
	    InputStream istream =  assetManager.open(resourceName);
	    KeyStore keystore;
	    String alias;
	    try {
	        keystore = KeyStore.getInstance("PKCS12");
	        keystore.load(istream, new PasswordProtection(password.toCharArray()).getPassword());
	        Enumeration enumeration = keystore.aliases();
	        alias = null;
	        for (int i = 0; enumeration.hasMoreElements(); i++) {
	            alias = enumeration.nextElement().toString();
	            if (i >= 1) {
	            }
	        }
	        return (PrivateKey) keystore.getKey(alias, new PasswordProtection(password.toCharArray()).getPassword());
	    } finally {
	        if (istream != null) {
	            istream.close();
	        }
	    }
	}
	public static PrivateKey getPrivateKey(String exponent, String modulus) throws Exception {
        BigInteger m = new BigInteger(modulus, 16);
        BigInteger e = new BigInteger(exponent, 16);
        RSAPrivateKeySpec spec = new RSAPrivateKeySpec(m, e);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        return kf.generatePrivate(spec);
    }
    public static String encrypt(String publicKey, String content) {  
		try {
	        RSAPublicKey rdaPublicKey = (RSAPublicKey) getPublicKey(publicKey);
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.ENCRYPT_MODE, rdaPublicKey);
//	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
	        byte[] output = cipher.doFinal(content.getBytes("UTF-8"));
	        return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String encrypt(String publicKeyMod, String publicKeyExp, String content) {  
		try {
	        RSAPublicKey publicKey = getRSAPublicKey(publicKeyExp, publicKeyMod);
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
//	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
	        byte[] output = cipher.doFinal(content.getBytes("UTF-8"));
	        return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String encrypt(PublicKey publicKey, String content) {  
		try {
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
//	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
	        byte[] output = cipher.doFinal(content.getBytes("UTF-8"));
	        return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String encrypt(RSAPublicKey publicKey, String content) {  
		try {
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
	        return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String encrypt(PublicKey publicKey, String content, String algorithms) {  
		try {
	        Cipher cipher = Cipher.getInstance(algorithms);
	        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
	        return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String encrypt(RSAPublicKey publicKey, String content, String algorithms) {  
		try {
	        Cipher cipher = Cipher.getInstance(algorithms);
	        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
	        return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
//	public static String decrypt(String privateKey, String content) {
//		try {
//	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
//	        cipher.init(Cipher.DECRYPT_MODE, privateKey);
//	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
//			return new String(Base64Util.encode(output));
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return null;
//	}
	// android的rsa加密方式是RSA/ECB/NoPadding，而标准jdk是RSA/ECB/PKCS1Padding
	// 默认值："RSA"
	public static String decrypt(String privateKeyMod, String privateKeyExp, String content) {
		try {
			RSAPrivateKey privateKey = getRSAPrivateKey(privateKeyExp, privateKeyMod);
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.DECRYPT_MODE, privateKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
			return new String(output, "UTF-8");
//			return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static String decrypt(PrivateKey privateKey, String content) {
		try {
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.DECRYPT_MODE, privateKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
			return new String(output, "UTF-8");
//			return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static String decrypt(PrivateKey privateKey, String content, String algorithms) {
		try {
	        Cipher cipher = Cipher.getInstance(algorithms);
	        cipher.init(Cipher.DECRYPT_MODE, privateKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
			return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static String decrypt(RSAPrivateKey privateKey, String content) {
		try {
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.DECRYPT_MODE, privateKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
			return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static String decrypt(RSAPrivateKey privateKey, String content, String algorithms) {
		try {
	        Cipher cipher = Cipher.getInstance(algorithms);
	        cipher.init(Cipher.DECRYPT_MODE, privateKey);
	        byte[] output = cipher.doFinal(Base64Util.decodeByte(content));
			return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
    public static String sign(String privateKeyMod, String privateKeyExp, String content) {  
		try {
	        PrivateKey privateKey = getPrivateKey(privateKeyExp, privateKeyMod);
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            signature.update(content.getBytes("utf-8"));
            byte[] output = signature.sign();
            return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String sign(String privateKeyMod, String privateKeyExp, String content, String encode) {  
		try {
	        PrivateKey privateKey = getPrivateKey(privateKeyExp, privateKeyMod);
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            signature.update(content.getBytes(encode));
            byte[] output = signature.sign();
            return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String sign(String privateKeyMod, String privateKeyExp, String content, String encode, String algorithms) {  
		try {
	        PrivateKey privateKey = getPrivateKey(privateKeyExp, privateKeyMod);
            Signature signature = Signature.getInstance(algorithms);
            signature.initSign(privateKey);
            signature.update(content.getBytes(encode));
            byte[] output = signature.sign();
            return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
    public static String sign(PrivateKey privateKey, String content, String encode, String algorithms) {  
		try {
            Signature signature = Signature.getInstance(algorithms);
            signature.initSign(privateKey);
            signature.update(content.getBytes(encode));
            byte[] output = signature.sign();
            return new String(Base64Util.encode(output));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
    }
	public static boolean check(String publicKeyMod, String publicKeyExp, String content, String signature) {
		try {
	        PublicKey publicKey = getPublicKey(publicKeyExp, publicKeyMod);
            Signature signCheck = Signature.getInstance("SHA256withRSA");
            signCheck.initVerify(publicKey);
            signCheck.update(content.getBytes("utf-8"));
            return signCheck.verify(Base64Util.decodeByte(signature));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public static boolean check(String publicKeyMod, String publicKeyExp, String content, String signature, String encode) {
		try {
	        PublicKey publicKey = getPublicKey(publicKeyExp, publicKeyMod);
            Signature signCheck = Signature.getInstance("SHA256withRSA");
            signCheck.initVerify(publicKey);
            signCheck.update(content.getBytes(content));
            return signCheck.verify(Base64Util.decodeByte(signature));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public static boolean check(String publicKeyMod, String publicKeyExp, String content, String signature, String encode, String algorithms) {
		try {
	        PublicKey publicKey = getPublicKey(publicKeyExp, publicKeyMod);
            Signature signCheck = Signature.getInstance(algorithms);
            signCheck.initVerify(publicKey);
            signCheck.update(content.getBytes(content));
            return signCheck.verify(Base64Util.decodeByte(signature));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public static boolean check(PublicKey publicKey, String content, String signature, String encode, String algorithms) {
		try {
            Signature signCheck = Signature.getInstance(algorithms);
            signCheck.initVerify(publicKey);
            signCheck.update(content.getBytes(encode));
            return signCheck.verify(Base64Util.decodeByte(signature));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
    
    public static void generateKeyPair() {
        KeyPairGenerator keyPairGen = null;
        try {
            keyPairGen = KeyPairGenerator.getInstance("RSA");
        } catch (NoSuchAlgorithmException e) {
        }
        keyPairGen.initialize(1024);
        KeyPair keyPair = keyPairGen.generateKeyPair();
        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
        System.out.println("publicKey Mod: " + publicKey.getModulus().toString(16));
        System.out.println("publicKey Exp: " + publicKey.getPublicExponent().toString(16));
        System.out.println("privateKey Mod: " + privateKey.getModulus().toString(16));
        System.out.println("privateKey Exp: " + privateKey.getPrivateExponent().toString(16));
    }

    public static void generateKeyPair(int length) {
        KeyPairGenerator keyPairGen = null;
        try {
            keyPairGen = KeyPairGenerator.getInstance("RSA");
        } catch (NoSuchAlgorithmException e) {
        }
        keyPairGen.initialize(length);
        KeyPair keyPair = keyPairGen.generateKeyPair();
        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
        System.out.println("publicKey Mod: " + publicKey.getModulus().toString(16));
        System.out.println("publicKey Exp: " + publicKey.getPublicExponent().toString(16));
        System.out.println("privateKey Mod: " + privateKey.getModulus().toString(16));
        System.out.println("privateKey Exp: " + privateKey.getPrivateExponent().toString(16));
    }
    /** 
     * 获取文件内容
     * @param strFileName 文件路径+名
     * @return
     * @throws Exception  
     */  
    public static String getFilePublicKey(String strFileName) throws Exception {
    	InputStream in = null;
    	BufferedReader br = null;
        try {
        	File file = new File(strFileName);
        	if (!file.exists()) {
                throw new Exception("秘钥文件不存在！");
        	}
        	in = new FileInputStream(file);
            br= new BufferedReader(new InputStreamReader(in));
            String readLine= null;
            StringBuilder sb= new StringBuilder();
            while((readLine= br.readLine())!=null){
                if("".equals(readLine)
                		|| readLine.charAt(0)=='-'
//                		|| readLine.indexOf("-") > 0
                		){
                    continue;
                }else{
                    sb.append(readLine);
                    sb.append('\r');
                }
            }
            file = null;
            return sb.toString();
        } catch (Exception e) {
            throw new Exception(e.getMessage());  
        } finally {
        	if (in != null) {
        		in.close();
        	}
        	if (br != null) {
        		br.close();
        	}
        }
    }
    
    /** 
     * 获取私钥文件内容
     * @param strFileName 文件路径+名
     * @return
     * @throws Exception  
     */
    public static String getFilePrivateKey(String strFileName) throws Exception {
    	InputStream in = null;
        try {  
        	File file = new File(strFileName);
        	if (!file.exists()) {
                throw new Exception("秘钥文件不存在！");  
        	}
        	in = new FileInputStream(file);
            byte[] byt = new byte[in.available()];
            in.read(byt);
            file = null;
          return Base64Util.encode(byt);  
        } catch (Exception e) {  
            throw new Exception(e.getMessage());  
        } finally {
        	if (in != null) {
        		in.close();
        	}
        }
    }
    /**
     * 从文件中获取字符串
     *
     * @param fileName
     * @param context
     * @return
     */
    public static String loadBase64StrByFile(String fileName, Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            AssetManager assetManager = context.getAssets();
            BufferedReader bf = new BufferedReader(new InputStreamReader(
                    assetManager.open(fileName)));
            String line;
            while ((line = bf.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return stringBuilder.toString();
    }
	protected static InputStream stringToInputStream(String val) throws Exception {
		File file = new File("a.txt");
		OutputStream os = new FileOutputStream(file);
		os.write(Base64Util.decodeByte(val));
		os.flush();
		os.close();
		InputStream is = new FileInputStream(file);
		file.delete();
		return is;
	}
}
