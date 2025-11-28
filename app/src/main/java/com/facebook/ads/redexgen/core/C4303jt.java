package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.thinkup.core.common.o0m.o.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.jt */
/* loaded from: assets/audience_network.dex */
public final class C4303jt implements InterfaceC3307Kc {
    public static byte[] A02;
    public static String[] A03 = {"H5L2tIFZt", "7T8ctTOgfri2uFWYkrl4fLjFw3zYZmyw", "rpSuNqLmPSNrp8BaktpsZc4frut4njZi", "OS1ujTmztQNXT6hqD6nsoX0kfRSYmmsY", "PkY6KfFeVbpCvwlFdEj", "TmaVkoyYGnCbszGh0vcMc", "p0AihzwiszaEN", "o1l4pHohEGjnpBhSGl6NtukXiQnI0CCo"};
    public final int A00;
    public final List<C4594or> A01;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private List<C4594or> A03(C3306Kb c3306Kb) {
        String strA02;
        int i;
        if (A05(32)) {
            return this.A01;
        }
        C4J c4j = new C4J(c3306Kb.A03);
        List<C4594or> arrayList = this.A01;
        while (c4j.A07() > 0) {
            int iA0I = c4j.A0I();
            int iA09 = c4j.A09() + c4j.A0I();
            if (iA0I == 134) {
                arrayList = new ArrayList<>();
                int iA0I2 = c4j.A0I() & 31;
                for (int i2 = 0; i2 < iA0I2; i2++) {
                    String strA0W = c4j.A0W(3);
                    int iA0I3 = c4j.A0I();
                    boolean z = (iA0I3 & 128) != 0;
                    if (z) {
                        strA02 = A02(19, 19, 47);
                        i = iA0I3 & 63;
                    } else {
                        strA02 = A02(0, 19, 57);
                        i = 1;
                    }
                    byte bA0I = (byte) c4j.A0I();
                    c4j.A0g(1);
                    List<byte[]> listA04 = null;
                    if (z) {
                        boolean z2 = (bA0I & n.m) != 0;
                        if (A03[5].length() != 21) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A03;
                        strArr[6] = "Fx9tcNCtSciYr";
                        strArr[4] = "fWuzF8xs7o61BMX22RC";
                        listA04 = C3U.A04(z2);
                    }
                    arrayList.add(new C2D().A11(strA02).A10(strA0W).A0Z(i).A12(listA04).A14());
                }
            }
            c4j.A0f(iA09);
        }
        return arrayList;
    }

    public static void A04() {
        A02 = new byte[]{-30, -15, -15, -19, -22, -28, -30, -11, -22, -16, -17, -80, -28, -26, -30, -82, -73, -79, -71, -40, -25, -25, -29, -32, -38, -40, -21, -32, -26, -27, -90, -38, -36, -40, -92, -82, -89, -81, 12, 27, 27, 23, 20, 14, 12, 31, 20, 26, 25, -38, 33, 25, 15, -39, 15, 33, 13, -39, 12, 20, 31, -61, -46, -46, -50, -53, -59, -61, -42, -53, -47, -48, -111, -38, -113, -43, -59, -42, -57, -107, -105};
    }

    static {
        A04();
    }

    public C4303jt() {
        this(0);
    }

    @MetaExoPlayerCustomization("Replaces ImmutableList.of with MetaExoPlayerCustomizedCollections")
    public C4303jt(int i) {
        this(i, MetaExoPlayerCustomizedCollections.A03(new C4594or[0]));
    }

    public C4303jt(int i, List<C4594or> list) {
        this.A00 = i;
        this.A01 = list;
    }

    private KX A00(C3306Kb c3306Kb) {
        return new KX(A03(c3306Kb));
    }

    private C3312Kh A01(C3306Kb c3306Kb) {
        return new C3312Kh(A03(c3306Kb));
    }

    private boolean A05(int i) {
        return (this.A00 & i) != 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3307Kc
    public final SparseArray<InterfaceC3310Kf> A5I() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3307Kc
    public final InterfaceC3310Kf A5N(int i, C3306Kb c3306Kb) {
        switch (i) {
            case 2:
            case 128:
                return new C4292ji(new C4300jq(A01(c3306Kb)));
            case 3:
            case 4:
                return new C4292ji(new C4294jk(c3306Kb.A01));
            case 15:
                if (A05(2)) {
                    return null;
                }
                return new C4292ji(new C4304ju(false, c3306Kb.A01));
            case 16:
                return new C4292ji(new C4299jp(A01(c3306Kb)));
            case 17:
                if (A05(2)) {
                    return null;
                }
                return new C4292ji(new C4295jl(c3306Kb.A01));
            case 21:
                return new C4292ji(new C4296jm());
            case 27:
                if (A05(4)) {
                    return null;
                }
                return new C4292ji(new C4298jo(A00(c3306Kb), A05(1), A05(8)));
            case 36:
                return new C4292ji(new C4297jn(A00(c3306Kb)));
            case 89:
                return new C4292ji(new C4301jr(c3306Kb.A02));
            case 129:
            case 135:
                return new C4292ji(new C4310k0(c3306Kb.A01));
            case 130:
                if (!A05(64)) {
                    return null;
                }
                break;
            case 134:
                if (A05(16)) {
                    return null;
                }
                return new C4287jd(new C4293jj(A02(61, 20, 26)));
            case 138:
                break;
            case 172:
                return new C4292ji(new C4307jx(c3306Kb.A01));
            case 257:
                return new C4287jd(new C4293jj(A02(38, 23, 99)));
            default:
                return null;
        }
        return new C4292ji(new C4302js(c3306Kb.A01));
    }
}
