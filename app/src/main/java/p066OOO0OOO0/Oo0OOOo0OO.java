package p066OOO0OOO0;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import kotlin.UByte;
import p140OoOoOoOo.AbstractC1329oOooOoOooO;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* renamed from: OOO0ȻOOO0ůȻ.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo0OOOo0OO extends AbstractC1329oOooOoOooO {

    /* renamed from: OOO0ȻOOO0ůȻ.Oo0OOƂOo0OOஐƂ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1068oOooooOooo implements AbstractC1329oOooOoOooO.O00ooO00oo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Ooo00Ooo00 f1962oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C6454Oo0oOOo0oO f1963oOooooOooo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static void m1439oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            int iM1438O0o00O0o00;
            int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
            if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 10) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17488O0O0oO0O0o);
                return;
            }
            c6454Oo0oOOo0oO.m17530o00Oo00O(9);
            int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 7;
            if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < iM17514OoOooOoOoo) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17488O0O0oO0O0o);
                return;
            }
            c6454Oo0oOOo0oO.m17530o00Oo00O(iM17514OoOooOoOoo);
            if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 4) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17488O0O0oO0O0o);
                return;
            }
            if (Oo0OOOo0OO.m1438O0o00O0o00(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo()) == 443) {
                c6454Oo0oOOo0oO.m17530o00Oo00O(4);
                int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
                if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < iM17523OoooOooo) {
                    c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17488O0O0oO0O0o);
                    return;
                }
                c6454Oo0oOOo0oO.m17530o00Oo00O(iM17523OoooOooo);
            }
            while (c6454Oo0oOOo0oO.m17533oOooOoOooO() >= 4 && (iM1438O0o00O0o00 = Oo0OOOo0OO.m1438O0o00O0o00(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo())) != 442 && iM1438O0o00O0o00 != 441 && (iM1438O0o00O0o00 >>> 8) == 1) {
                c6454Oo0oOOo0oO.m17530o00Oo00O(4);
                if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 2) {
                    c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17488O0O0oO0O0o);
                    return;
                }
                c6454Oo0oOOo0oO.m17528o00O0o00O0(Math.min(c6454Oo0oOOo0oO.m17488O0O0oO0O0o(), c6454Oo0oOOo0oO.m17487O00ooO00oo() + c6454Oo0oOOo0oO.m17523OoooOooo()));
            }
        }

        @Override // p140OoOoOoOo.AbstractC1329oOooOoOooO.O00ooO00oo
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC1329oOooOoOooO.O000oO000o mo1162oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j) {
            long position = interfaceC1313O0o0OO0o0O.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC1313O0o0OO0o0O.getLength() - position);
            this.f1963oOooooOooo.m17524o0000o0000(iMin);
            interfaceC1313O0o0OO0o0O.peekFully(this.f1963oOooooOooo.m17486O000oO000o(), 0, iMin);
            return m1440oOooooOooo(this.f1963oOooooOooo, j, position);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final AbstractC1329oOooOoOooO.O000oO000o m1440oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, long j2) {
            int iM17487O00ooO00oo = -1;
            int iM17487O00ooO00oo2 = -1;
            long j3 = -9223372036854775807L;
            while (c6454Oo0oOOo0oO.m17533oOooOoOooO() >= 4) {
                if (Oo0OOOo0OO.m1438O0o00O0o00(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo()) != 442) {
                    c6454Oo0oOOo0oO.m17530o00Oo00O(1);
                } else {
                    c6454Oo0oOOo0oO.m17530o00Oo00O(4);
                    long jM1441O0o0OO0o0O = C1069Oo0OoOo0Oo.m1441O0o0OO0o0O(c6454Oo0oOOo0oO);
                    if (jM1441O0o0OO0o0O != -9223372036854775807L) {
                        long jM17579oOooooOooo = this.f1962oOooOoOooO.m17579oOooooOooo(jM1441O0o0OO0o0O);
                        if (jM17579oOooooOooo > j) {
                            return j3 == -9223372036854775807L ? AbstractC1329oOooOoOooO.O000oO000o.m3474oOOoooOOoo(jM17579oOooooOooo, j2) : AbstractC1329oOooOoOooO.O000oO000o.m3472O000oO000o(j2 + iM17487O00ooO00oo2);
                        }
                        if (SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + jM17579oOooooOooo > j) {
                            return AbstractC1329oOooOoOooO.O000oO000o.m3472O000oO000o(j2 + c6454Oo0oOOo0oO.m17487O00ooO00oo());
                        }
                        iM17487O00ooO00oo2 = c6454Oo0oOOo0oO.m17487O00ooO00oo();
                        j3 = jM17579oOooooOooo;
                    }
                    m1439oOoOoOoO(c6454Oo0oOOo0oO);
                    iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
                }
            }
            return j3 != -9223372036854775807L ? AbstractC1329oOooOoOooO.O000oO000o.m3473O00ooO00oo(j3, j2 + iM17487O00ooO00oo) : AbstractC1329oOooOoOooO.O000oO000o.f4157oOOoooOOoo;
        }

        @Override // p140OoOoOoOo.AbstractC1329oOooOoOooO.O00ooO00oo
        public void onSeekFinished() {
            this.f1963oOooooOooo.m17527o000o000(AbstractC6462OooOoOooOo.f17690O00ooO00oo);
        }

        public C1068oOooooOooo(Ooo00Ooo00 ooo00Ooo00) {
            this.f1962oOooOoOooO = ooo00Ooo00;
            this.f1963oOooooOooo = new C6454Oo0oOOo0oO();
        }
    }

    public Oo0OOOo0OO(Ooo00Ooo00 ooo00Ooo00, long j, long j2) {
        super(new AbstractC1329oOooOoOooO.C1330oOooooOooo(), new C1068oOooooOooo(ooo00Ooo00), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static int m1438O0o00O0o00(byte[] bArr, int i) {
        return (bArr[i + 3] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
    }
}
