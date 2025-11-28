package p066OOO0OOO0;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.ss.ttm.player.MediaPlayer;
import p140OoOoOoOo.AbstractC1329oOooOoOooO;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* renamed from: OOO0ȻOOO0ůȻ.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoOO0OoOO0 extends AbstractC1329oOooOoOooO {

    /* renamed from: OOO0ȻOOO0ůȻ.OoOO0ƏOoOO0ҞƏ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements AbstractC1329oOooOoOooO.O00ooO00oo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f2000oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f2001oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Ooo00Ooo00 f2002oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C6454Oo0oOOo0oO f2003oOooooOooo = new C6454Oo0oOOo0oO();

        public oOooOoOooO(int i, Ooo00Ooo00 ooo00Ooo00, int i2) {
            this.f2001oOoOoOoO = i;
            this.f2002oOooOoOooO = ooo00Ooo00;
            this.f2000oOOoooOOoo = i2;
        }

        @Override // p140OoOoOoOo.AbstractC1329oOooOoOooO.O00ooO00oo
        /* renamed from: oOooOęoOooOၑę */
        public AbstractC1329oOooOoOooO.O000oO000o mo1162oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j) {
            long position = interfaceC1313O0o0OO0o0O.getPosition();
            int iMin = (int) Math.min(this.f2000oOOoooOOoo, interfaceC1313O0o0OO0o0O.getLength() - position);
            this.f2003oOooooOooo.m17524o0000o0000(iMin);
            interfaceC1313O0o0OO0o0O.peekFully(this.f2003oOooooOooo.m17486O000oO000o(), 0, iMin);
            return m1462oOooooOooo(this.f2003oOooooOooo, j, position);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final AbstractC1329oOooOoOooO.O000oO000o m1462oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, long j2) {
            int iM1500oOooOoOooO;
            int iM1500oOooOoOooO2;
            int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (c6454Oo0oOOo0oO.m17533oOooOoOooO() >= 188 && (iM1500oOooOoOooO2 = (iM1500oOooOoOooO = AbstractC1078Ooo0OOoo0O.m1500oOooOoOooO(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo(), iM17488O0O0oO0O0o)) + 188) <= iM17488O0O0oO0O0o) {
                long jM1499oOoOoOoO = AbstractC1078Ooo0OOoo0O.m1499oOoOoOoO(c6454Oo0oOOo0oO, iM1500oOooOoOooO, this.f2001oOoOoOoO);
                if (jM1499oOoOoOoO != -9223372036854775807L) {
                    long jM17579oOooooOooo = this.f2002oOooOoOooO.m17579oOooooOooo(jM1499oOoOoOoO);
                    if (jM17579oOooooOooo > j) {
                        return j5 == -9223372036854775807L ? AbstractC1329oOooOoOooO.O000oO000o.m3474oOOoooOOoo(jM17579oOooooOooo, j2) : AbstractC1329oOooOoOooO.O000oO000o.m3472O000oO000o(j2 + j4);
                    }
                    if (SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + jM17579oOooooOooo > j) {
                        return AbstractC1329oOooOoOooO.O000oO000o.m3472O000oO000o(j2 + iM1500oOooOoOooO);
                    }
                    j4 = iM1500oOooOoOooO;
                    j5 = jM17579oOooooOooo;
                }
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM1500oOooOoOooO2);
                j3 = iM1500oOooOoOooO2;
            }
            return j5 != -9223372036854775807L ? AbstractC1329oOooOoOooO.O000oO000o.m3473O00ooO00oo(j5, j2 + j3) : AbstractC1329oOooOoOooO.O000oO000o.f4157oOOoooOOoo;
        }

        @Override // p140OoOoOoOo.AbstractC1329oOooOoOooO.O00ooO00oo
        public void onSeekFinished() {
            this.f2003oOooooOooo.m17527o000o000(AbstractC6462OooOoOooOo.f17690O00ooO00oo);
        }
    }

    public OoOO0OoOO0(Ooo00Ooo00 ooo00Ooo00, long j, long j2, int i, int i2) {
        super(new AbstractC1329oOooOoOooO.C1330oOooooOooo(), new oOooOoOooO(i, ooo00Ooo00, i2), j, 0L, j + 1, 0L, j2, 188L, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PARAMS);
    }
}
