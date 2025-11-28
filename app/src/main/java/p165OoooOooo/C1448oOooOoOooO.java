package p165OoooOooo;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.Collections;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p084OOoO0OOoO0.O0OOoO0OOo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoooɖOoooෞɖ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1448oOooOoOooO extends O0OOoO0OOo {

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f4775O0oOOO0oOO;

    public C1448oOooOoOooO() {
        super("Mp4WebvttDecoder");
        this.f4775O0oOOO0oOO = new C6454Oo0oOOo0oO();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static C1116oOooooOooo m4179Oo0OOOo0OO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) throws SubtitleDecoderException {
        CharSequence charSequenceM4105O0oo0O0oo0 = null;
        C1116oOooooOooo.C0022oOooooOooo c0022oOooooOoooM4103O0oOOO0oOO = null;
        while (i > 0) {
            if (i < 8) {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            int i2 = iM17498O0oo0O0oo0 - 8;
            String strM17609OoO0OoO0 = AbstractC6462OooOoOooOo.m17609OoO0OoO0(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo(), i2);
            c6454Oo0oOOo0oO.m17530o00Oo00O(i2);
            i = (i - 8) - i2;
            if (iM17498O0oo0O0oo02 == 1937011815) {
                c0022oOooooOoooM4103O0oOOO0oOO = O00ooO00oo.m4103O0oOOO0oOO(strM17609OoO0OoO0);
            } else if (iM17498O0oo0O0oo02 == 1885436268) {
                charSequenceM4105O0oo0O0oo0 = O00ooO00oo.m4105O0oo0O0oo0(null, strM17609OoO0OoO0.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceM4105O0oo0O0oo0 == null) {
            charSequenceM4105O0oo0O0oo0 = "";
        }
        return c0022oOooooOoooM4103O0oOOO0oOO != null ? c0022oOooooOoooM4103O0oOOO0oOO.m1797O0oOOO0oOO(charSequenceM4105O0oo0O0oo0).m1804oOooOoOooO() : O00ooO00oo.m4100O0o0OO0o0O(charSequenceM4105O0oo0O0oo0);
    }

    @Override // p084OOoO0OOoO0.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public O0Oo0O0Oo0 mo1757OOoOOOoO(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f4775O0oOOO0oOO.m17525o000Oo000O(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f4775O0oOOO0oOO.m17533oOooOoOooO() > 0) {
            if (this.f4775O0oOOO0oOO.m17533oOooOoOooO() < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iM17498O0oo0O0oo0 = this.f4775O0oOOO0oOO.m17498O0oo0O0oo0();
            if (this.f4775O0oOOO0oOO.m17498O0oo0O0oo0() == 1987343459) {
                arrayList.add(m4179Oo0OOOo0OO(this.f4775O0oOOO0oOO, iM17498O0oo0O0oo0 - 8));
            } else {
                this.f4775O0oOOO0oOO.m17530o00Oo00O(iM17498O0oo0O0oo0 - 8);
            }
        }
        return new C1449oOooooOooo(arrayList);
    }
}
