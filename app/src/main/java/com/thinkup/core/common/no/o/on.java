package com.thinkup.core.common.no.o;

import com.thinkup.core.common.no.o.o0;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* loaded from: classes7.dex */
public class on extends o0 {
    public on(String str, int i, long j) {
        super(str, i, j);
    }

    @Override // com.thinkup.core.common.no.o.o0
    public final oo o(o0.o oVar, String str, String str2, int i) throws Throwable {
        final DatagramSocket datagramSocket;
        m mVar = new m((short) (Math.random() * 65535.0d), i, str2);
        byte[] bArrM = mVar.m();
        InetAddress byName = InetAddress.getByName(str);
        DatagramSocket datagramSocket2 = null;
        try {
            datagramSocket = new DatagramSocket();
        } catch (Throwable th) {
            th = th;
        }
        try {
            DatagramPacket datagramPacket = new DatagramPacket(bArrM, bArrM.length, byName, this.m);
            try {
                datagramSocket.setSoTimeout((int) this.o);
            } catch (Throwable unused) {
                datagramSocket.setSoTimeout(500);
            }
            oVar.o.add(new Runnable() { // from class: com.thinkup.core.common.no.o.on.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        datagramSocket.disconnect();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        datagramSocket.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
            datagramSocket.send(datagramPacket);
            DatagramPacket datagramPacket2 = new DatagramPacket(new byte[1500], 1500);
            datagramSocket.receive(datagramPacket2);
            oo ooVar = new oo(str, mVar, datagramPacket2.getData());
            datagramSocket.close();
            return ooVar;
        } catch (Throwable th2) {
            th = th2;
            datagramSocket2 = datagramSocket;
            if (datagramSocket2 != null) {
                datagramSocket2.close();
            }
            throw th;
        }
    }

    private on(String str, int i, long j, int i2) {
        super(str, i, j, i2);
    }
}
