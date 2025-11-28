package com.ss.ttvideoengine.utils;

import android.os.SystemClock;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import kotlin.UByte;

/* loaded from: classes7.dex */
public class SntpClient {
    private static final int NTP_LEAP_NOSYNC = 3;
    private static final int NTP_MODE_BROADCAST = 5;
    private static final int NTP_MODE_CLIENT = 3;
    private static final int NTP_MODE_SERVER = 4;
    private static final int NTP_PACKET_SIZE = 48;
    private static final int NTP_PORT = 123;
    private static final int NTP_STRATUM_DEATH = 0;
    private static final int NTP_STRATUM_MAX = 15;
    private static final int NTP_VERSION = 3;
    private static final long OFFSET_1900_TO_1970 = 2208988800L;
    private static final int ORIGINATE_TIME_OFFSET = 24;
    private static final int RECEIVE_TIME_OFFSET = 32;
    private static final String TAG = "SntpClient";
    private static final int TRANSMIT_TIME_OFFSET = 40;
    private long mNtpTime;
    private long mNtpTimeReference;
    private long mRoundTripTime;

    public static class InvalidServerReplyException extends Exception {
        public InvalidServerReplyException(String str) {
            super(str);
        }
    }

    private static void checkValidServerReply(byte b, byte b2, int i, long j) throws InvalidServerReplyException {
        if (b == 3) {
            throw new InvalidServerReplyException("unsynchronized server");
        }
        if (b2 != 4 && b2 != 5) {
            throw new InvalidServerReplyException("untrusted mode: " + ((int) b2));
        }
        if (i != 0 && i <= 15) {
            if (j == 0) {
                throw new InvalidServerReplyException("zero transmitTime");
            }
        } else {
            throw new InvalidServerReplyException("untrusted stratum: " + i);
        }
    }

    private long read32(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & 128) == 128) {
            i2 = (i2 & 127) + 128;
        }
        if ((i3 & 128) == 128) {
            i3 = (i3 & 127) + 128;
        }
        if ((i4 & 128) == 128) {
            i4 = (i4 & 127) + 128;
        }
        if ((i5 & 128) == 128) {
            i5 = (i5 & 127) + 128;
        }
        return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
    }

    private long readTimeStamp(byte[] bArr, int i) {
        long j = read32(bArr, i);
        long j2 = read32(bArr, i + 4);
        if (j == 0 && j2 == 0) {
            return 0L;
        }
        return ((j - OFFSET_1900_TO_1970) * 1000) + ((j2 * 1000) / 4294967296L);
    }

    private void writeTimeStamp(byte[] bArr, int i, long j) {
        if (j == 0) {
            Arrays.fill(bArr, i, i + 8, (byte) 0);
            return;
        }
        long j2 = j / 1000;
        long j3 = j - (j2 * 1000);
        long j4 = j2 + OFFSET_1900_TO_1970;
        bArr[i] = (byte) (j4 >> 24);
        bArr[i + 1] = (byte) (j4 >> 16);
        bArr[i + 2] = (byte) (j4 >> 8);
        bArr[i + 3] = (byte) j4;
        long j5 = (j3 * 4294967296L) / 1000;
        bArr[i + 4] = (byte) (j5 >> 24);
        bArr[i + 5] = (byte) (j5 >> 16);
        bArr[i + 6] = (byte) (j5 >> 8);
        bArr[i + 7] = (byte) (Math.random() * 255.0d);
    }

    public long getNtpTime() {
        return this.mNtpTime;
    }

    public long getNtpTimeReference() {
        return this.mNtpTimeReference;
    }

    public long getRoundTripTime() {
        return this.mRoundTripTime;
    }

    public boolean requestTime(String str, int i) {
        try {
            return requestTime(InetAddress.getByName(str), 123, i);
        } catch (Exception e) {
            TTVideoEngineLog.d(e);
            return false;
        }
    }

    public boolean requestTime(InetAddress inetAddress, int i, int i2) throws Throwable {
        boolean z;
        DatagramSocket datagramSocket;
        byte[] bArr;
        long jElapsedRealtime;
        long j;
        long j2;
        byte b;
        byte b2;
        int i3;
        long timeStamp;
        DatagramSocket datagramSocket2 = null;
        try {
            try {
                datagramSocket = new DatagramSocket();
                try {
                    try {
                        datagramSocket.setSoTimeout(i2);
                        bArr = new byte[48];
                        DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, inetAddress, i);
                        bArr[0] = 27;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        writeTimeStamp(bArr, 40, jCurrentTimeMillis);
                        datagramSocket.send(datagramPacket);
                        datagramSocket.receive(new DatagramPacket(bArr, 48));
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        j = jElapsedRealtime - jElapsedRealtime2;
                        j2 = jCurrentTimeMillis + j;
                        byte b3 = bArr[0];
                        b = (byte) ((b3 >> 6) & 3);
                        b2 = (byte) (b3 & 7);
                        i3 = bArr[1] & UByte.MAX_VALUE;
                        timeStamp = readTimeStamp(bArr, 24);
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        datagramSocket2 = datagramSocket;
                        if (datagramSocket2 != null) {
                            datagramSocket2.close();
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    z = false;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
        try {
            long timeStamp2 = readTimeStamp(bArr, 32);
            long timeStamp3 = readTimeStamp(bArr, 40);
            checkValidServerReply(b, b2, i3, timeStamp3);
            long j3 = j - (timeStamp3 - timeStamp2);
            long j4 = ((timeStamp2 - timeStamp) + (timeStamp3 - j2)) / 2;
            TTVideoEngineLog.d(TAG, "requestTime round trip: " + j3 + "ms, clock offset: " + j4 + "ms");
            this.mNtpTime = j2 + j4;
            this.mNtpTimeReference = jElapsedRealtime;
            this.mRoundTripTime = j3;
            datagramSocket.close();
            return true;
        } catch (Exception e3) {
            e = e3;
            datagramSocket2 = datagramSocket;
            TTVideoEngineLog.d(e);
            if (datagramSocket2 != null) {
                datagramSocket2.close();
            }
            return z;
        }
    }
}
