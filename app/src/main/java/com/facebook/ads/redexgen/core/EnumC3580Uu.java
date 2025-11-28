package com.facebook.ads.redexgen.core;

import com.facebook.ads.VideoAutoplayBehavior;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.facebook.ads.redexgen.X.Uu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class EnumC3580Uu {
    public static byte[] A00;
    public static String[] A01 = {"t11qfTcdRX3vtzWg9o3D7yzOQIlsgekI", "6i20agDhmSdy9vSyuA65WoFMQBMnYQqu", "rdyvRl0mnrLy9iBwCAplKJJzDaMabc0M", "SOZt7VgRETJYcVg4", "xbstiP5KKiAzncux", "VTcuBCbEWMb14OGNQVtfuGUmCLIRmz1L", "NW0LuK6Vb9eH6jcO6lyYeFn7KSHSxynw", "5brGPIOfpSxIScBaveghLVMlb1271YeU"};
    public static final /* synthetic */ EnumC3580Uu[] A02;
    public static final EnumC3580Uu A03;
    public static final EnumC3580Uu A04;
    public static final EnumC3580Uu A05;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{88, 89, 90, 93, 73, 80, 72, 98, 107, 107, 2, 3};
    }

    static {
        A02();
        A03 = new EnumC3580Uu(A01(0, 7, 61), 0);
        A05 = new EnumC3580Uu(A01(10, 2, 108), 1);
        A04 = new EnumC3580Uu(A01(7, 3, 12), 2);
        A02 = A03();
    }

    public EnumC3580Uu(String str, int i) {
    }

    public static VideoAutoplayBehavior A00(@Nullable EnumC3580Uu enumC3580Uu) {
        if (enumC3580Uu == null) {
            return VideoAutoplayBehavior.DEFAULT;
        }
        switch (C3579Ut.A00[enumC3580Uu.ordinal()]) {
            case 1:
                VideoAutoplayBehavior videoAutoplayBehavior = VideoAutoplayBehavior.DEFAULT;
                if (A01[1].charAt(31) != 'u') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[2] = "tGhoRPzzdwkU9rBMhrkq51QPgJKMKCG7";
                strArr[7] = "oLzw2E9OShYSASB843fXRAiyIcSfpUGD";
                return videoAutoplayBehavior;
            case 2:
                return VideoAutoplayBehavior.ON;
            case 3:
                return VideoAutoplayBehavior.OFF;
            default:
                return VideoAutoplayBehavior.DEFAULT;
        }
    }

    public static /* synthetic */ EnumC3580Uu[] A03() {
        EnumC3580Uu[] enumC3580UuArr = new EnumC3580Uu[3];
        enumC3580UuArr[0] = A03;
        if (A01[5].charAt(31) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "zoiTRupMudK7uDXw";
        strArr[4] = "VFYrxWbIb3tlnjHn";
        enumC3580UuArr[1] = A05;
        enumC3580UuArr[2] = A04;
        return enumC3580UuArr;
    }

    public static EnumC3580Uu valueOf(String str) {
        return (EnumC3580Uu) Enum.valueOf(EnumC3580Uu.class, str);
    }

    public static EnumC3580Uu[] values() {
        return (EnumC3580Uu[]) A02.clone();
    }
}
