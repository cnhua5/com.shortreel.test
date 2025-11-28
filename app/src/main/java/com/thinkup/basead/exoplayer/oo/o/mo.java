package com.thinkup.basead.exoplayer.oo.o;

import android.support.v4.media.session.PlaybackStateCompat;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.o0n;

/* loaded from: classes7.dex */
final class mo {
    private static final int[] m = {m00.om("isom"), m00.om("iso2"), m00.om("iso3"), m00.om("iso4"), m00.om("iso5"), m00.om("iso6"), m00.om("avc1"), m00.om("hvc1"), m00.om("hev1"), m00.om("mp41"), m00.om("mp42"), m00.om("3g2a"), m00.om("3g2b"), m00.om("3gr6"), m00.om("3gs6"), m00.om("3ge6"), m00.om("3gg6"), m00.om("M4V "), m00.om("M4A "), m00.om("f4v "), m00.om("kddi"), m00.om("M4VP"), m00.om("qt  "), m00.om("MSNV")};
    private static final int o = 4096;

    private mo() {
    }

    public static boolean m(com.thinkup.basead.exoplayer.oo.om omVar) {
        return o(omVar, false);
    }

    public static boolean o(com.thinkup.basead.exoplayer.oo.om omVar) {
        return o(omVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean o(com.thinkup.basead.exoplayer.oo.om omVar, boolean z) {
        boolean z2;
        int i;
        long jO0 = omVar.o0();
        long j = -1;
        if (jO0 == -1 || jO0 > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            jO0 = 4096;
        }
        int i2 = (int) jO0;
        o0n o0nVar = new o0n(64);
        boolean z3 = false;
        int i3 = 0;
        byte b = false;
        while (i3 < i2) {
            o0nVar.o(8);
            omVar.o0(o0nVar.o, z3 ? 1 : 0, 8);
            long jM0 = o0nVar.m0();
            int iMo = o0nVar.mo();
            if (jM0 == 1) {
                omVar.o0(o0nVar.o, 8, 8);
                o0nVar.m(16);
                i = 16;
                jM0 = o0nVar.nm();
            } else {
                if (jM0 == 0) {
                    long jO02 = omVar.o0();
                    if (jO02 != j) {
                        jM0 = 8 + (jO02 - omVar.n());
                    }
                }
                i = 8;
            }
            long j2 = i;
            if (jM0 >= j2) {
                i3 += i;
                if (iMo != o.m0o) {
                    if (iMo != o.mmm && iMo != o.mn0) {
                        long j3 = (i3 + jM0) - j2;
                        boolean z4 = z3 ? 1 : 0;
                        if (j3 >= i2) {
                            break;
                        }
                        int i4 = (int) (jM0 - j2);
                        i3 += i4;
                        if (iMo == o.om) {
                            if (i4 < 8) {
                                return z4;
                            }
                            o0nVar.o(i4);
                            omVar.o0(o0nVar.o, z4 ? 1 : 0, i4);
                            int i5 = i4 / 4;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    break;
                                }
                                if (i6 == 1) {
                                    o0nVar.o0(4);
                                } else if (o(o0nVar.mo())) {
                                    b = true;
                                    break;
                                }
                                i6++;
                            }
                            if (b == false) {
                                return false;
                            }
                        } else if (i4 != 0) {
                            omVar.oo(i4);
                        }
                        j = -1;
                        z3 = false;
                    } else {
                        z2 = true;
                        break;
                    }
                }
            } else {
                return z3;
            }
        }
        z2 = false;
        return b == true && z == z2;
    }

    private static boolean o(int i) {
        if ((i >>> 8) == m00.om("3gp")) {
            return true;
        }
        for (int i2 : m) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
