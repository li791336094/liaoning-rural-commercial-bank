package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cryto;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.PriorityBlockingQueue;

public class ConnectPool {
	private static ConnectPool instance = null;
	private static Map<String, ConnectPool> connectPoolMap = new HashMap<String, ConnectPool>();// 锟斤拷锟接筹拷map
	private PriorityBlockingQueue<SocketIO> pbQueue = null;
	private ClientPCollator clientCollator = null;
	private int count = 0;
	private static Object lock = new Object();

	public static synchronized ConnectPool getInstance() {
		synchronized (lock) {
			if (instance == null) {
				instance = new ConnectPool();
			}
			return instance;
		}
	}

	public static synchronized ConnectPool getInstance(String HsmHost,
			int HsmPort, int poolNumber) {
		synchronized (lock) {
			if (connectPoolMap.get(HsmHost) == null) {
				instance = new ConnectPool(HsmHost, HsmPort, poolNumber);
				connectPoolMap.put(HsmHost, instance);
			}
			return connectPoolMap.get(HsmHost);
		}
	}

	private ConnectPool() {
		initialize(1);
	}

	private ConnectPool(String HsmHost, int HsmPort, int poolNumber) {
		initialize(poolNumber);
	}

	public void initialize(int poolNumber) {
		try {
			count = poolNumber;
			clientCollator = new ClientPCollator();
			pbQueue = new PriorityBlockingQueue<SocketIO>(count + 1,
					clientCollator);
			for (int i = 0; i < count; i++) {
				pbQueue.put(new SocketIO(i));
			}
		} catch (Exception e) {
			e.getMessage();
		}
	}

	public void removeConnect(SocketIO socket) {
		pbQueue.remove(socket);
	}

	public synchronized SocketIO getConnect() {
		SocketIO socket = null;
		try {
			socket = (SocketIO) pbQueue.take();
		} catch (Exception e) {
			e.getMessage();
			return null;
		}

		return socket;
	}

	public void putConnect(SocketIO socket) {
		if (pbQueue.size() < count)
			pbQueue.put(socket);
	}

	class ClientPCollator implements Comparator<Object> {
		public int compare(Object o1, Object o2) { // throws ClassCastException
			if (o1 instanceof SocketIO && o2 instanceof SocketIO) {
				SocketIO client1 = (SocketIO) o1;
				SocketIO client2 = (SocketIO) o2;
				int prior1 = client1.IsConnected() ? 1 : 2; // 锟斤拷锟斤拷锟接碉拷锟斤拷锟饺硷拷锟斤拷为2锟斤拷未锟斤拷锟斤拷为1
				int prior2 = client2.IsConnected() ? 1 : 2;

				if (prior1 > prior2) { // 锟斤拷锟饺硷拷锟斤拷叩锟�
					return 1;
				} else if (prior1 == prior2) {
					return 0;
				} else {
					return -1;
				}
			} else {
				ClassCastException cce = new ClassCastException(
						"锟饺斤拷时应锟斤拷锟斤拷UnionSocket锟斤拷");
				throw cce;
			}
		}
	}

}
