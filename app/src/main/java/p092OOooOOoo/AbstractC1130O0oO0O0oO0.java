package p092OOooOOoo;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.container.Mp4Box;
import androidx.media3.extractor.mp4.Sniffer;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOooȹOOooપȹ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1130O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int[] f2544oOooOoOooO = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Mp4Box.TYPE_avc1, Mp4Box.TYPE_hvc1, Mp4Box.TYPE_hev1, Mp4Box.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m2002oOOoooOOoo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, boolean z) {
        return m2003oOoOoOoO(interfaceC1313O0o0OO0o0O, false, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m2003oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i;
        int i2;
        long length = interfaceC1313O0o0OO0o0O.getLength();
        long j = -1;
        int i3 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j2 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i3 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j2 = length;
        }
        int i4 = (int) j2;
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(64);
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (i6 < i4) {
            c6454Oo0oOOo0oO.m17524o0000o0000(8);
            if (!interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), i5, 8, true)) {
                break;
            }
            long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (jM17517Ooo0OOoo0O == 1) {
                interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), 8, 8);
                c6454Oo0oOOo0oO.m17526o000oo000o(16);
                z4 = i5;
                i = i6;
                i2 = 16;
                jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17508Oo0oOOo0oO();
            } else {
                if (jM17517Ooo0OOoo0O == 0) {
                    long length2 = interfaceC1313O0o0OO0o0O.getLength();
                    if (length2 != j) {
                        jM17517Ooo0OOoo0O = (length2 - interfaceC1313O0o0OO0o0O.getPeekPosition()) + 8;
                    }
                }
                z4 = i5;
                i = i6;
                i2 = 8;
            }
            long j3 = i2;
            if (jM17517Ooo0OOoo0O < j3) {
                return z4;
            }
            int i7 = i + i2;
            boolean z6 = z4;
            if (iM17498O0oo0O0oo0 == 1836019574) {
                i4 += (int) jM17517Ooo0OOoo0O;
                if (i3 != 0 && i4 > length) {
                    i4 = (int) length;
                }
                i6 = i7;
                i5 = z6 ? 1 : 0;
                j = -1;
            } else {
                if (iM17498O0oo0O0oo0 == 1836019558 || iM17498O0oo0O0oo0 == 1836475768) {
                    z3 = true;
                    break;
                }
                int i8 = i3;
                if ((i7 + jM17517Ooo0OOoo0O) - j3 >= i4) {
                    break;
                }
                int i9 = (int) (jM17517Ooo0OOoo0O - j3);
                i6 = i7 + i9;
                if (iM17498O0oo0O0oo0 == 1718909296) {
                    if (i9 < 8) {
                        return z6;
                    }
                    c6454Oo0oOOo0oO.m17524o0000o0000(i9);
                    interfaceC1313O0o0OO0o0O.peekFully(c6454Oo0oOOo0oO.m17486O000oO000o(), z6 ? 1 : 0, i9);
                    int i10 = i9 / 4;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                            break;
                        }
                        if (i11 == 1) {
                            c6454Oo0oOOo0oO.m17530o00Oo00O(4);
                        } else if (m2004oOooOoOooO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0(), z2)) {
                            z5 = true;
                            break;
                        }
                        i11++;
                    }
                    if (!z5) {
                        return false;
                    }
                } else if (i9 != 0) {
                    interfaceC1313O0o0OO0o0O.advancePeekPosition(i9);
                }
                i3 = i8;
                j = -1;
                i5 = 0;
            }
        }
        z3 = false;
        return z5 && z == z3;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m2004oOooOoOooO(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : f2544oOooOoOooO) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m2005oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        return m2003oOoOoOoO(interfaceC1313O0o0OO0o0O, true, false);
    }
}
