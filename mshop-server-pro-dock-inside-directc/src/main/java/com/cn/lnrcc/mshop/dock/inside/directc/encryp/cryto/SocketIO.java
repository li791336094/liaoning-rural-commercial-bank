package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;

public class SocketIO {
	private Socket h;
	private BufferedOutputStream byteos;
	private BufferedInputStream bytein;

	public boolean ok = false;
	public String conerrmsg = null;

	public SocketIO() {

	}

	public SocketIO(int iserial) {
		h = null;
		byteos = null;
		bytein = null;
		ok = false;
		conerrmsg = null;
	}

	protected boolean IsConnected() {
		return this.ok;
	}

	public boolean connectHSM(String ip, int port, int timeout)
			throws Exception {
		try {
			h = new Socket();
			h.connect(new InetSocketAddress(ip, port), 5000);
			h.setSoLinger(true, 0);
			h.setSoTimeout(timeout * 1000);

			byteos = new BufferedOutputStream(h.getOutputStream());
			bytein = new BufferedInputStream(h.getInputStream());
			ok = true;
		} catch (SocketException e) {
			ok = false;
		} catch (Exception e) {
			ok = false;
		} finally {
			if (!ok) {
				allClose();
				return false;
			}
		}
		return true;
	}

	public byte[] BytesHsmCmd(byte[] in, int alllen) {
		try {
			SendToHSM(in, alllen);
			// System.out.println("Send to hsm::"+new String(in,"GBK"));
		} catch (Exception e) {
			return "-5524".getBytes();
		}
		return ReceFromHSM();
	}

	private void SendToHSM(byte[] in, int alllen) throws Exception {
		byteos.write(in, 0, alllen);
		byteos.flush();
	}

	/**
	 * 锟斤拷支锟街憋拷锟侥筹拷锟斤拷锟角可憋拷锟�
	 * @return
	 */
	private byte[] ReceFromHSM() {
		byte[] outbyte = null;
		int offset = 0;
		int count = 0;
		int j = 0, k = 0;
		int len = 0;
		byte[] msgHeadLenBuf = new byte[8];

		try {
			if (UnionStr.msgHeadLen == 2) {
				j = bytein.read();
				k = bytein.read();
				len = j * 256 + k;
			} else {
				bytein.read(msgHeadLenBuf, 0, UnionStr.msgHeadLen);
				len = Integer.valueOf(new String(msgHeadLenBuf));
			}

			outbyte = new byte[len + 200];
			while (offset < len) {
				count = bytein.read(outbyte, offset, len - offset);
				offset += count;
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return "-5524".getBytes();
		}
		byte[] retbytes = new byte[offset + UnionStr.msgHeadLen];
		if (UnionStr.msgHeadLen == 2) {
			retbytes[0] = (byte) j;
			retbytes[1] = (byte) k;
			System.arraycopy(outbyte, 0, retbytes, 2, offset);
		} else {
			System.arraycopy(msgHeadLenBuf, 0, retbytes, 0, UnionStr.msgHeadLen);
			System.arraycopy(outbyte, 0, retbytes, UnionStr.msgHeadLen, offset);
		}
		return retbytes;
	}

	public void allClose() {
		try {
			if (bytein != null) {
				bytein.close();
				bytein = null;
			}
			if (byteos != null) {
				byteos.close();
				byteos = null;
			}
			if (h != null) {
				h.close();
				h = null;
			}
		} catch (Exception e) {
			;
		}
		this.ok = false;
	}

	public void IOClose() {
		try {
			if (bytein != null) {
				bytein.close();
				bytein = null;
			}
			if (byteos != null) {
				byteos.close();
				byteos = null;
			}
		} catch (Exception e) {
			;
		}
	}
}