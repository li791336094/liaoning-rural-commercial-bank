package com.cn.lnrcc.utils.base;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/**
 * Base64编码和解码
 * @author baohongli
 *
 */
public class Base64Util {
    private static char[] base64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/="
            .toCharArray();
    private static byte[] codes = new byte[256];
    static {
        for (int i = 0; i < 256; i++) {
            codes[i] = -1;
        }
        for (int i = 'A'; i <= 'Z'; i++) {
            codes[i] = (byte) (i - 'A');
        }
        for (int i = 'a'; i <= 'z'; i++) {
            codes[i] = (byte) (26 + i - 'a');
        }
        for (int i = '0'; i <= '9'; i++) {
            codes[i] = (byte) (52 + i - '0');
        }
        codes['+'] = 62;
        codes['/'] = 63;
    }
	
    /**
     * 将字符串编码为base64字符
     * 默认编码格式：UTF-8
     * @param data 字符
     * @return String
     */
    public static String encode(String data) {
    	String reStr = "";
        try {
        	reStr = new String(encode0(data.getBytes("UTF-8")));
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
	
    /**
     * 将字符串编码为base64字符
     * @param data 字符
     * @param encode 编码格式（UTF-8、gbk等）
     * @return String
     */
    public static String encode(String data, String encode) {
    	String reStr = "";
        try {
        	reStr = new String(encode0(data.getBytes(encode)));
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
	
    /**
     * 将字符串编码为base64字符
     * @param data 字符
     * @param encode 编码格式（UTF-8、gbk等）
     * @return String
     */
    public static String encode(byte[] data) {
    	String reStr = "";
        try {
        	reStr = new String(encode0(data));
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 将base64字符解码为字符串
     * 默认编码格式：UTF-8
     * @param data 字符
     * @return String
     */
    public static String decodeString(String data) {
    	String reStr = "";
        try {
        	reStr = new String(decode0(data.toCharArray()), "UTF-8");
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 将base64字符解码为字符串
     * 默认编码格式：UTF-8
     * @param data 字符
     * @return String
     */
    public static byte[] decodeByte(String data) {
    	byte[] reStr = null;
        try {
        	reStr = decode0(data.toCharArray());
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 将base64字符解码为字符串
     * 默认编码格式：UTF-8
     * @param data 字符
     * @return String
     */
    public static String decodeString(byte[] data) {
    	String reStr = "";
        try {
        	reStr = new String(decode0(new String(data).toCharArray()), "UTF-8");
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 将base64字符解码为字符串
     * 默认编码格式：UTF-8
     * @param data 字符
     * @return String
     */
    public static byte[] decodeByte(byte[] data) {
    	byte[] reStr = null;
        try {
        	reStr = decode0(new String(data).toCharArray());
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 将base64字符解码为字符串
     * @param data 字符
     * @param encode 解码格式（UTF-8、gbk等）
     * @return String
     */
    public static String decodeString(String data, String encode) {
    	String reStr = "";
        try {
        	reStr = new String(decode0(data.toCharArray()), encode);
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 将base64字符解码为字符串
     * 默认编码格式：UTF-8
     * @param data 字符
     * @return String
     */
    public static String decodeString(byte[] data, String encode) {
    	String reStr = "";
        try {
        	reStr = new String(decode0(new String(data, encode).toCharArray()), encode);
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 将base64字符解码为字符串
     * 默认编码格式：UTF-8
     * @param data 字符
     * @return String
     */
    public static byte[] decodeByte(byte[] data, String encode) {
    	byte[] reStr = null;
        try {
        	reStr = decode0(new String(data, encode).toCharArray());
		} catch (Exception e) {
			e.printStackTrace();
		}
        return reStr;
    }
    
    /**
     * 功能：编码byte[]
     *
     * @author baohongli
     * @date 2016年10月03日
     * @param data
     *            源
     * @return char[]
     */
    private static char[] encode0(byte[] data) {
        char[] out = new char[((data.length + 2) / 3) * 4];
        for (int i = 0, index = 0; i < data.length; i += 3, index += 4) {
            boolean quad = false;
            boolean trip = false;
            int val = (0xFF & (int) data[i]);
            val <<= 8;
            if ((i + 1) < data.length) {
                val |= (0xFF & (int) data[i + 1]);
                trip = true;
            }
            val <<= 8;
            if ((i + 2) < data.length) {
                val |= (0xFF & (int) data[i + 2]);
                quad = true;
            }
            out[index + 3] = base64[(quad ? (val & 0x3F) : 64)];
            val >>= 6;
            out[index + 2] = base64[(trip ? (val & 0x3F) : 64)];
            val >>= 6;
            out[index + 1] = base64[val & 0x3F];
            val >>= 6;
            out[index + 0] = base64[val & 0x3F];
        }
        return out;
    }
    
    /**
     * 功能：解码
     *
     * @author baohongli
     * @date 2016年10月03日
     * @param data
     *            编码后的字符数组
     * @return byte[]
     */
    private static byte[] decode0(char[] data) {
        int tempLen = data.length;
        for (int ix = 0; ix < data.length; ix++) {
            if ((data[ix] > 255) || codes[data[ix]] < 0) {
                --tempLen;
            }
        }
        int len = (tempLen / 4) * 3;
        if ((tempLen % 4) == 3) {
            len += 2;
        }
        if ((tempLen % 4) == 2) {
            len += 1;
        }
        byte[] out = new byte[len];
        int shift = 0;
        int accum = 0;
        int index = 0;
        for (int ix = 0; ix < data.length; ix++) {
            int value = (data[ix] > 255) ? -1 : codes[data[ix]];
            if (value >= 0) { // skip over non-code
                accum <<= 6; // bits shift up by 6 each time thru
                shift += 6; // loop, with new bits being put in
                accum |= value; // at the bottom.
                if (shift >= 8) { // whenever there are 8 or more shifted in,
                    shift -= 8; // write them out (from the top, leaving any
                    out[index++] = // excess at the bottom for next iteration.
                    (byte) ((accum >> shift) & 0xff);
                }
            }
        }
        // if there is STILL something wrong we just have to throw up now!
        if (index != out.length) {
            throw new Error("Miscalculated data length (wrote " + index
                    + " instead of " + out.length + ")");
        }
        return out;
    }
    
    /**
     * 功能：编码文件
     *
     * @author baohongli
     * @date 2016年10月03日
     * @param file
     *            源文件
     */
    public static void encode(File file) throws IOException {
        if (!file.exists()) {
            System.exit(0);
        }
        else {
            byte[] decoded = readBytes(file);
            char[] encoded = encode0(decoded);
            writeChars(file, encoded);
        }
        file = null;
    }
    
    /**
     * 功能：解码文件。
     * @param file 文件
     * @throws IOException
     */
    public static void decode(File file) throws IOException {
        if (!file.exists()) {
            System.exit(0);
        } else {
            char[] encoded = readChars(file);
            byte[] decoded = decode0(encoded);
            writeBytes(file, decoded);
        }
        file = null;
    }
    private static byte[] readBytes(File file) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] b = null;
        InputStream fis = null;
        InputStream bis = null;
        try {
            fis = new FileInputStream(file);
            bis = new BufferedInputStream(fis);
            int count = 0;
            byte[] buf = new byte[16384];
            while ((count = bis.read(buf)) != -1) {
                if (count > 0) {
                    baos.write(buf, 0, count);
                }
            }
            b = baos.toByteArray();
        } finally {
            try {
                if (fis != null)
                    fis.close();
                if (bis != null)
                    bis.close();
                if (baos != null)
                    baos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return b;
    }
    private static char[] readChars(File file) throws IOException {
        CharArrayWriter caw = new CharArrayWriter();
        Reader fr = null;
        BufferedReader br = null;
        try {
            fr = new FileReader(file);
            br = new BufferedReader(fr);
            int count = 0;
            char[] buf = new char[16384];
            while ((count = br.read(buf)) != -1) {
                if (count > 0) {
                    caw.write(buf, 0, count);
                }
            }
        } finally {
            try {
                if (caw != null)
                    caw.close();
                if (br != null)
                    br.close();
                if (fr != null)
                    fr.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return caw.toCharArray();
    }
    private static void writeBytes(File file, byte[] data) throws IOException {
        OutputStream fos = null;
        OutputStream bos = null;
        try {
            fos = new FileOutputStream(file);
            bos = new BufferedOutputStream(fos);
            bos.write(data);
        } finally {
            try {
                if (bos != null)
                    bos.close();
                if (fos != null)
                    fos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    private static void writeChars(File file, char[] data) throws IOException {
        Writer fw = null;
        Writer bw = null;
        try {
            fw = new FileWriter(file);
            bw = new BufferedWriter(fw);
            bw.write(data);
        } finally {
            try {
                if (bw != null)
                    bw.close();
                if (fw != null)
                    fw.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
