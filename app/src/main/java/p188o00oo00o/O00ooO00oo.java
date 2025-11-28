package p188o00oo00o;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;
import p164OoooOooo.C1443oOooOoOooO;
import p164OoooOooo.C1444oOooooOooo;
import p164OoooOooo.oOOoooOOoo;
import p164OoooOooo.oOoOoOoO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o00oɓo00oǚɓ.O00ooťO00ooӂť */
/* loaded from: classes4.dex */
public abstract class O00ooO00oo {
    /* renamed from: O000oŠO000o͗Š */
    public static oOOoooOOoo m16712O000oO000o(oOOoooOOoo oooooooooo, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(oooooooooo);
        while (!arrayDeque.isEmpty()) {
            oOOoooOOoo oooooooooo2 = (oOOoooOOoo) arrayDeque.pop();
            O0O0oO0O0o o0O0oO0O0oM16713O00ooO00oo = m16713O00ooO00oo(oooooooooo2.f16959O00ooO00oo, oooooooooo2.m16764O0o0OO0o0O(), map);
            if (o0O0oO0O0oM16713O00ooO00oo != null && o0O0oO0O0oM16713O00ooO00oo.m16723O0OooO0Ooo() == 3) {
                return oooooooooo2;
            }
            for (int iM16760O0O0oO0O0o = oooooooooo2.m16760O0O0oO0O0o() - 1; iM16760O0O0oO0O0o >= 0; iM16760O0O0oO0O0o--) {
                arrayDeque.push(oooooooooo2.m16759O00ooO00oo(iM16760O0O0oO0O0o));
            }
        }
        return null;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static O0O0oO0O0o m16713O00ooO00oo(O0O0oO0O0o o0O0oO0O0o, String[] strArr, Map map) {
        int i = 0;
        if (o0O0oO0O0o == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (O0O0oO0O0o) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                O0O0oO0O0o o0O0oO0O0o2 = new O0O0oO0O0o();
                int length = strArr.length;
                while (i < length) {
                    o0O0oO0O0o2.m16753oOooOoOooO((O0O0oO0O0o) map.get(strArr[i]));
                    i++;
                }
                return o0O0oO0O0o2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return o0O0oO0O0o.m16753oOooOoOooO((O0O0oO0O0o) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    o0O0oO0O0o.m16753oOooOoOooO((O0O0oO0O0o) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return o0O0oO0O0o;
    }

    /* renamed from: oOOooşoOOooವş */
    public static oOOoooOOoo m16714oOOoooOOoo(oOOoooOOoo oooooooooo, Map map) {
        while (oooooooooo != null) {
            O0O0oO0O0o o0O0oO0O0oM16713O00ooO00oo = m16713O00ooO00oo(oooooooooo.f16959O00ooO00oo, oooooooooo.m16764O0o0OO0o0O(), map);
            if (o0O0oO0O0oM16713O00ooO00oo != null && o0O0oO0O0oM16713O00ooO00oo.m16723O0OooO0Ooo() == 1) {
                return oooooooooo;
            }
            oooooooooo = oooooooooo.f16963O0OooO0Ooo;
        }
        return null;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m16715oOoOoOoO(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m16716oOooOoOooO(Spannable spannable, int i, int i2, O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo oooooooooo, Map map, int i3) {
        oOOoooOOoo ooooooooooM16712O000oO000o;
        O0O0oO0O0o o0O0oO0O0oM16713O00ooO00oo;
        int i4;
        if (o0O0oO0O0o.m16725O0o0OO0o0O() != -1) {
            spannable.setSpan(new StyleSpan(o0O0oO0O0o.m16725O0o0OO0o0O()), i, i2, 33);
        }
        if (o0O0oO0O0o.m16731O0oooO0ooo()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (o0O0oO0O0o.m16733OOOoOOOo()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (o0O0oO0O0o.m16730O0oo0O0oo0()) {
            oOoOoOoO.m4092oOooOoOooO(spannable, new ForegroundColorSpan(o0O0oO0O0o.m16752oOoOoOoO()), i, i2, 33);
        }
        if (o0O0oO0O0o.m16729O0oOoO0oOo()) {
            oOoOoOoO.m4092oOooOoOooO(spannable, new BackgroundColorSpan(o0O0oO0O0o.m16754oOooooOooo()), i, i2, 33);
        }
        if (o0O0oO0O0o.m16751oOOoooOOoo() != null) {
            oOoOoOoO.m4092oOooOoOooO(spannable, new TypefaceSpan(o0O0oO0O0o.m16751oOOoooOOoo()), i, i2, 33);
        }
        if (o0O0oO0O0o.m16728O0oOOO0oOO() != null) {
            C6326oOooooOooo c6326oOooooOooo = (C6326oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(o0O0oO0O0o.m16728O0oOOO0oOO());
            int i5 = c6326oOooooOooo.f16994oOooOoOooO;
            if (i5 == -1) {
                i5 = (i3 == 2 || i3 == 1) ? 3 : 1;
                i4 = 1;
            } else {
                i4 = c6326oOooooOooo.f16995oOooooOooo;
            }
            int i6 = c6326oOooooOooo.f16993oOoOoOoO;
            if (i6 == -2) {
                i6 = 1;
            }
            oOoOoOoO.m4092oOooOoOooO(spannable, new oOOoooOOoo(i5, i4, i6), i, i2, 33);
        }
        int iM16723O0OooO0Ooo = o0O0oO0O0o.m16723O0OooO0Ooo();
        if (iM16723O0OooO0Ooo == 2) {
            oOOoooOOoo ooooooooooM16714oOOoooOOoo = m16714oOOoooOOoo(oooooooooo, map);
            if (ooooooooooM16714oOOoooOOoo != null && (ooooooooooM16712O000oO000o = m16712O000oO000o(ooooooooooM16714oOOoooOOoo, map)) != null) {
                if (ooooooooooM16712O000oO000o.m16760O0O0oO0O0o() != 1 || ooooooooooM16712O000oO000o.m16759O00ooO00oo(0).f16970oOooooOooo == null) {
                    AbstractC6447O0oo0O0oo0.m17407O00ooO00oo("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(ooooooooooM16712O000oO000o.m16759O00ooO00oo(0).f16970oOooooOooo);
                    O0O0oO0O0o o0O0oO0O0oM16713O00ooO00oo2 = m16713O00ooO00oo(ooooooooooM16712O000oO000o.f16959O00ooO00oo, ooooooooooM16712O000oO000o.m16764O0o0OO0o0O(), map);
                    int iM16722O0Oo0O0Oo0 = o0O0oO0O0oM16713O00ooO00oo2 != null ? o0O0oO0O0oM16713O00ooO00oo2.m16722O0Oo0O0Oo0() : -1;
                    if (iM16722O0Oo0O0Oo0 == -1 && (o0O0oO0O0oM16713O00ooO00oo = m16713O00ooO00oo(ooooooooooM16714oOOoooOOoo.f16959O00ooO00oo, ooooooooooM16714oOOoooOOoo.m16764O0o0OO0o0O(), map)) != null) {
                        iM16722O0Oo0O0Oo0 = o0O0oO0O0oM16713O00ooO00oo.m16722O0Oo0O0Oo0();
                    }
                    spannable.setSpan(new C1444oOooooOooo(str, iM16722O0Oo0O0Oo0), i, i2, 33);
                }
            }
        } else if (iM16723O0OooO0Ooo == 3 || iM16723O0OooO0Ooo == 4) {
            spannable.setSpan(new C6325oOooOoOooO(), i, i2, 33);
        }
        if (o0O0oO0O0o.m16727O0oO0O0oO0()) {
            oOoOoOoO.m4092oOooOoOooO(spannable, new C1443oOooOoOooO(), i, i2, 33);
        }
        int iM16719O00ooO00oo = o0O0oO0O0o.m16719O00ooO00oo();
        if (iM16719O00ooO00oo == 1) {
            oOoOoOoO.m4092oOooOoOooO(spannable, new AbsoluteSizeSpan((int) o0O0oO0O0o.m16718O000oO000o(), true), i, i2, 33);
        } else if (iM16719O00ooO00oo == 2) {
            oOoOoOoO.m4092oOooOoOooO(spannable, new RelativeSizeSpan(o0O0oO0O0o.m16718O000oO000o()), i, i2, 33);
        } else {
            if (iM16719O00ooO00oo != 3) {
                return;
            }
            oOoOoOoO.m4092oOooOoOooO(spannable, new RelativeSizeSpan(o0O0oO0O0o.m16718O000oO000o() / 100.0f), i, i2, 33);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static String m16717oOooooOooo(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }
}
