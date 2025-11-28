package p165OoooOooo;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoooɖOoooෞɖ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo extends p084OOoO0OOoO0.O0OOoO0OOo {

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f4748O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final oOoOoOoO f4749O0oOoO0oOo;

    public O0OOoO0OOo() {
        super("WebvttDecoder");
        this.f4748O0oOOO0oOO = new C6454Oo0oOOo0oO();
        this.f4749O0oOoO0oOo = new oOoOoOoO();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static int m4130Oo0OOOo0OO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int i = -1;
        int iM17487O00ooO00oo = 0;
        while (i == -1) {
            iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            String strM17499O0oooO0ooo = c6454Oo0oOOo0oO.m17499O0oooO0ooo();
            i = strM17499O0oooO0ooo == null ? 0 : "STYLE".equals(strM17499O0oooO0ooo) ? 2 : strM17499O0oooO0ooo.startsWith("NOTE") ? 1 : 3;
        }
        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        return i;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static void m4131Oo0OoOo0Oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        while (!TextUtils.isEmpty(c6454Oo0oOOo0oO.m17499O0oooO0ooo())) {
        }
    }

    @Override // p084OOoO0OOoO0.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public O0Oo0O0Oo0 mo1757OOoOOOoO(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        O000oO000o o000oO000oM4102O0oO0O0oO0;
        this.f4748O0oOOO0oOO.m17525o000Oo000O(bArr, i);
        ArrayList arrayList = new ArrayList();
        try {
            O0Oo0O0Oo0.m4132oOOoooOOoo(this.f4748O0oOOO0oOO);
            while (!TextUtils.isEmpty(this.f4748O0oOOO0oOO.m17499O0oooO0ooo())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM4130Oo0OOOo0OO = m4130Oo0OOOo0OO(this.f4748O0oOOO0oOO);
                if (iM4130Oo0OOOo0OO == 0) {
                    return new O0o00O0o00(arrayList2);
                }
                if (iM4130Oo0OOOo0OO == 1) {
                    m4131Oo0OoOo0Oo(this.f4748O0oOOO0oOO);
                } else if (iM4130Oo0OOOo0OO == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    this.f4748O0oOOO0oOO.m17499O0oooO0ooo();
                    arrayList.addAll(this.f4749O0oOoO0oOo.m4177oOOoooOOoo(this.f4748O0oOOO0oOO));
                } else if (iM4130Oo0OOOo0OO == 3 && (o000oO000oM4102O0oO0O0oO0 = O00ooO00oo.m4102O0oO0O0oO0(this.f4748O0oOOO0oOO, arrayList)) != null) {
                    arrayList2.add(o000oO000oM4102O0oO0O0oO0);
                }
            }
        } catch (ParserException e) {
            throw new SubtitleDecoderException(e);
        }
    }
}
