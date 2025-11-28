package p195o0O0o0O0;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.base.O000oO000o;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.UByte;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p084OOoO0OOoO0.O0OOoO0OOo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: o0O0ɕo0O0݅ɕ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends O0OOoO0OOo {

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f17029O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final boolean f17030O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final int f17031O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final String f17032O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final int f17033O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final float f17034OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final int f17035OOo0OOo0;

    public oOooOoOooO(List list) {
        super("Tx3gDecoder");
        this.f17029O0oOOO0oOO = new C6454Oo0oOOo0oO();
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f17031O0oo0O0oo0 = 0;
            this.f17033O0ooO0oo = -1;
            this.f17032O0oooO0ooo = "sans-serif";
            this.f17030O0oOoO0oOo = false;
            this.f17034OOOoOOOo = 0.85f;
            this.f17035OOo0OOo0 = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f17031O0oo0O0oo0 = bArr[24];
        this.f17033O0ooO0oo = ((bArr[26] & UByte.MAX_VALUE) << 24) | ((bArr[27] & UByte.MAX_VALUE) << 16) | ((bArr[28] & UByte.MAX_VALUE) << 8) | (bArr[29] & UByte.MAX_VALUE);
        this.f17032O0oooO0ooo = "Serif".equals(AbstractC6462OooOoOooOo.m17609OoO0OoO0(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.f17035OOo0OOo0 = i;
        boolean z = (bArr[0] & 32) != 0;
        this.f17030O0oOoO0oOo = z;
        if (z) {
            this.f17034OOOoOOOo = AbstractC6462OooOoOooOo.m17594O0oOOO0oOO(((bArr[11] & UByte.MAX_VALUE) | ((bArr[10] & UByte.MAX_VALUE) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.f17034OOOoOOOo = 0.85f;
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static void m16818Oo0OoOo0Oo(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static void m16819Oo0o0Oo0o0(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static void m16820Oo0oOOo0oO(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static String m16821OoO0oOoO0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws SubtitleDecoderException {
        m16818Oo0OoOo0Oo(c6454Oo0oOOo0oO.m17533oOooOoOooO() >= 2);
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        if (iM17523OoooOooo == 0) {
            return "";
        }
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        Charset charsetM17521OoooOOoooO = c6454Oo0oOOo0oO.m17521OoooOOoooO();
        int iM17487O00ooO00oo2 = iM17523OoooOooo - (c6454Oo0oOOo0oO.m17487O00ooO00oo() - iM17487O00ooO00oo);
        if (charsetM17521OoooOOoooO == null) {
            charsetM17521OoooOOoooO = O000oO000o.f12351oOoOoOoO;
        }
        return c6454Oo0oOOo0oO.m17515OoOoOoOo(iM17487O00ooO00oo2, charsetM17521OoooOOoooO);
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static void m16822OoO0OoO0(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    @Override // p084OOoO0OOoO0.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public O0Oo0O0Oo0 mo1757OOoOOOoO(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f17029O0oOOO0oOO.m17525o000Oo000O(bArr, i);
        String strM16821OoO0oOoO0o = m16821OoO0oOoO0o(this.f17029O0oOOO0oOO);
        if (strM16821OoO0oOoO0o.isEmpty()) {
            return C6334oOooooOooo.f17036O000oO000o;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM16821OoO0oOoO0o);
        m16820Oo0oOOo0oO(spannableStringBuilder, this.f17031O0oo0O0oo0, 0, 0, spannableStringBuilder.length(), 16711680);
        m16819Oo0o0Oo0o0(spannableStringBuilder, this.f17033O0ooO0oo, -1, 0, spannableStringBuilder.length(), 16711680);
        m16822OoO0OoO0(spannableStringBuilder, this.f17032O0oooO0ooo, 0, spannableStringBuilder.length());
        float fM17594O0oOOO0oOO = this.f17034OOOoOOOo;
        while (this.f17029O0oOOO0oOO.m17533oOooOoOooO() >= 8) {
            int iM17487O00ooO00oo = this.f17029O0oOOO0oOO.m17487O00ooO00oo();
            int iM17498O0oo0O0oo0 = this.f17029O0oOOO0oOO.m17498O0oo0O0oo0();
            int iM17498O0oo0O0oo02 = this.f17029O0oOOO0oOO.m17498O0oo0O0oo0();
            if (iM17498O0oo0O0oo02 == 1937013100) {
                m16818Oo0OoOo0Oo(this.f17029O0oOOO0oOO.m17533oOooOoOooO() >= 2);
                int iM17523OoooOooo = this.f17029O0oOOO0oOO.m17523OoooOooo();
                for (int i2 = 0; i2 < iM17523OoooOooo; i2++) {
                    m16823Oo0OOOo0OO(this.f17029O0oOOO0oOO, spannableStringBuilder);
                }
            } else if (iM17498O0oo0O0oo02 == 1952608120 && this.f17030O0oOoO0oOo) {
                m16818Oo0OoOo0Oo(this.f17029O0oOOO0oOO.m17533oOooOoOooO() >= 2);
                fM17594O0oOOO0oOO = AbstractC6462OooOoOooOo.m17594O0oOOO0oOO(this.f17029O0oOOO0oOO.m17523OoooOooo() / this.f17035OOo0OOo0, 0.0f, 0.95f);
            }
            this.f17029O0oOOO0oOO.m17528o00O0o00O0(iM17487O00ooO00oo + iM17498O0oo0O0oo0);
        }
        return new C6334oOooooOooo(new C1116oOooooOooo.C0022oOooooOooo().m1797O0oOOO0oOO(spannableStringBuilder).m1790O0OOoO0OOo(fM17594O0oOOO0oOO, 0).m1791O0Oo0O0Oo0(0).m1804oOooOoOooO());
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m16823Oo0OOOo0OO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        m16818Oo0OoOo0Oo(c6454Oo0oOOo0oO.m17533oOooOoOooO() >= 12);
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        int iM17523OoooOooo2 = c6454Oo0oOOo0oO.m17523OoooOooo();
        c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if (iM17523OoooOooo2 > spannableStringBuilder.length()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Tx3gDecoder", "Truncating styl end (" + iM17523OoooOooo2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM17523OoooOooo2 = spannableStringBuilder.length();
        }
        int i = iM17523OoooOooo2;
        if (iM17523OoooOooo < i) {
            m16820Oo0oOOo0oO(spannableStringBuilder, iM17514OoOooOoOoo, this.f17031O0oo0O0oo0, iM17523OoooOooo, i, 0);
            m16819Oo0o0Oo0o0(spannableStringBuilder, iM17498O0oo0O0oo0, this.f17033O0ooO0oo, iM17523OoooOooo, i, 0);
            return;
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("Tx3gDecoder", "Ignoring styl with start (" + iM17523OoooOooo + ") >= end (" + i + ").");
    }
}
