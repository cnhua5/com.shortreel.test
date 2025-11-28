package com.facebook.ads.redexgen.core;

import android.util.Pair;
import androidx.media3.extractor.WavUtil;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Kn, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3318Kn {
    public static byte[] A00;
    public static String[] A01 = {"sX38XYxjSWs23SpIJtTv7zqsiULa6NDN", "GVdzvLjErUQlCiFlI6sj0UXKxa4oVMD1", "mIptDDVqgJzdzMBxnTdyNQyM9U5NEVN", "EbHk890dVqPqb4rol71PU8NjsI2mWG9N", "NaaYWHcYaAW6JEQtPhbZM5A", "ny7KRitGLB3lrMhzsw8kbWX2NySq0vmW", "JAavj5eiIDuEB7ikgcXMWWkFbaDdUxIE", "svQ0hoJoeE45w1Y6xC2"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3316Kl A02(InterfaceC4383lN interfaceC4383lN) throws IOException {
        byte[] bArr;
        C4J c4j = new C4J(16);
        C3317Km c3317KmA03 = A03(WavUtil.FMT_FOURCC, interfaceC4383lN, c4j);
        C3M.A08(c3317KmA03.A01 >= 16);
        interfaceC4383lN.AG9(c4j.A0l(), 0, 16);
        c4j.A0f(0);
        int iA0G = c4j.A0G();
        int iA0G2 = c4j.A0G();
        int iA0F = c4j.A0F();
        int iA0F2 = c4j.A0F();
        int iA0G3 = c4j.A0G();
        int iA0G4 = c4j.A0G();
        int i = ((int) c3317KmA03.A01) - 16;
        if (i > 0) {
            bArr = new byte[i];
            interfaceC4383lN.AG9(bArr, 0, i);
        } else {
            bArr = AbstractC29064a.A07;
        }
        interfaceC4383lN.AJJ((int) (interfaceC4383lN.A8a() - interfaceC4383lN.A8f()));
        return new C3316Kl(iA0G, iA0G2, iA0F, iA0F2, iA0G3, iA0G4, bArr);
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{59, 16, 13, 22, 19, 88, 17, 11, 88, 12, 23, 23, 88, 20, 25, 10, 31, 29, 88, 80, 6, 74, 63, 58, 83, 81, 88, 12, 23, 88, 11, 19, 17, 8, 67, 88, 17, 28, 66, 88, 45, 3, 10, 11, 22, 13, 10, 3, 68, 17, 10, 15, 10, 11, 19, 10, 68, 51, 37, 50, 68, 7, 12, 17, 10, 15, 94, 68, 105, 82, 79, 73, 76, 76, 83, 78, 72, 89, 88, 28, 90, 83, 78, 81, 28, 72, 69, 76, 89, 6, 28, 105, 95, 72, 118, 91, 95, 90, 91, 76, 108, 91, 95, 90, 91, 76};
    }

    static {
        A05();
    }

    public static long A00(InterfaceC4383lN interfaceC4383lN) throws IOException {
        C4J c4j = new C4J(8);
        C3317Km chunkHeader = C3317Km.A00(interfaceC4383lN, c4j);
        if (chunkHeader.A00 != 1685272116) {
            interfaceC4383lN.AI1();
            return -1L;
        }
        interfaceC4383lN.A3z(8);
        c4j.A0f(0);
        interfaceC4383lN.AG9(c4j.A0l(), 0, 8);
        long sampleDataSize = c4j.A0N();
        interfaceC4383lN.AJJ(((int) chunkHeader.A01) + 8);
        return sampleDataSize;
    }

    public static Pair<Long, Long> A01(InterfaceC4383lN interfaceC4383lN) throws IOException {
        interfaceC4383lN.AI1();
        C3317Km c3317KmA03 = A03(1684108385, interfaceC4383lN, new C4J(8));
        interfaceC4383lN.AJJ(8);
        return Pair.create(Long.valueOf(interfaceC4383lN.A8f()), Long.valueOf(c3317KmA03.A01));
    }

    public static C3317Km A03(int i, InterfaceC4383lN interfaceC4383lN, C4J c4j) throws IOException {
        C3317Km c3317KmA00 = C3317Km.A00(interfaceC4383lN, c4j);
        while (c3317KmA00.A00 != i) {
            AnonymousClass44.A07(A04(91, 15, 125), A04(40, 28, 39) + c3317KmA00.A00);
            long j = c3317KmA00.A01 + 8;
            if (j <= 2147483647L) {
                interfaceC4383lN.AJJ((int) j);
                c3317KmA00 = C3317Km.A00(interfaceC4383lN, c4j);
            } else {
                throw C28622i.A00(A04(0, 40, 59) + c3317KmA00.A00);
            }
        }
        return c3317KmA00;
    }

    public static boolean A06(InterfaceC4383lN interfaceC4383lN) throws IOException {
        C4J c4j = new C4J(8);
        C3317Km c3317KmA00 = C3317Km.A00(interfaceC4383lN, c4j);
        if (c3317KmA00.A00 != 1380533830) {
            int i = c3317KmA00.A00;
            if (A01[1].charAt(26) == 'h') {
                throw new RuntimeException();
            }
            A01[4] = "7d3HBnqB6pKujyEoyh9Hov6";
            if (i != 1380333108) {
                return false;
            }
        }
        interfaceC4383lN.AG9(c4j.A0l(), 0, 4);
        c4j.A0f(0);
        int iA0C = c4j.A0C();
        if (iA0C != 1463899717) {
            AnonymousClass44.A05(A04(91, 15, 125), A04(68, 23, 127) + iA0C);
            return false;
        }
        return true;
    }
}
