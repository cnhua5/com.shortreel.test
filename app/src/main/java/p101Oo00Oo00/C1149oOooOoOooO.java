package p101Oo00Oo00;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.common.base.AbstractC5168oOoOoOoO;
import com.google.common.base.O000oO000o;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p084OOoO0OOoO0.O0OOoO0OOo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p101Oo00Oo00.oOoOoOoO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: Oo00ɑOo00ɭɑ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1149oOooOoOooO extends O0OOoO0OOo {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final Pattern f2759OOOoOOOo = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final boolean f2760O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final C1150oOooooOooo f2761O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public Map f2762O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public float f2763O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public float f2764O0ooO0oo;

    public C1149oOooOoOooO(List list) {
        super("SsaDecoder");
        this.f2764O0ooO0oo = -3.4028235E38f;
        this.f2763O0oooO0ooo = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f2760O0oOOO0oOO = false;
            this.f2761O0oOoO0oOo = null;
            return;
        }
        this.f2760O0oOOO0oOO = true;
        String strM17606Oo0oOOo0oO = AbstractC6462OooOoOooOo.m17606Oo0oOOo0oO((byte[]) list.get(0));
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(strM17606Oo0oOOo0oO.startsWith("Format:"));
        this.f2761O0oOoO0oOo = (C1150oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(C1150oOooooOooo.m2172oOooOoOooO(strM17606Oo0oOOo0oO));
        m2168OoO0OOoO0O(new C6454Oo0oOOo0oO((byte[]) list.get(1)), O000oO000o.f12351oOoOoOoO);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static int m2159Oo0OOOo0OO(long j, List list, List list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i - 1)));
        return i;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static float m2160Oo0OoOo0Oo(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static C1116oOooooOooo m2161Oo0o0Oo0o0(String str, oOoOoOoO oooooooo, oOoOoOoO.C1148oOooooOooo c1148oOooooOooo, float f, float f2) {
        SpannableString spannableString = new SpannableString(str);
        C1116oOooooOooo.C0022oOooooOooo c0022oOooooOoooM1797O0oOOO0oOO = new C1116oOooooOooo.C0022oOooooOooo().m1797O0oOOO0oOO(spannableString);
        if (oooooooo != null) {
            if (oooooooo.f2739oOoOoOoO != null) {
                spannableString.setSpan(new ForegroundColorSpan(oooooooo.f2739oOoOoOoO.intValue()), 0, spannableString.length(), 33);
            }
            if (oooooooo.f2737O0OooO0Ooo == 3 && oooooooo.f2738oOOoooOOoo != null) {
                spannableString.setSpan(new BackgroundColorSpan(oooooooo.f2738oOOoooOOoo.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = oooooooo.f2732O000oO000o;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                c0022oOooooOoooM1797O0oOOO0oOO.m1799O0oo0O0oo0(f3 / f2, 1);
            }
            boolean z = oooooooo.f2733O00ooO00oo;
            if (z && oooooooo.f2734O0O0oO0O0o) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (oooooooo.f2734O0O0oO0O0o) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (oooooooo.f2735O0OOoO0OOo) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (oooooooo.f2736O0Oo0O0Oo0) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i = c1148oOooooOooo.f2757oOooOoOooO;
        if (i == -1) {
            i = oooooooo != null ? oooooooo.f2741oOooooOooo : -1;
        }
        c0022oOooooOoooM1797O0oOOO0oOO.m1798O0oOoO0oOo(m2166Ooo0OOoo0O(i)).m1794O0o0OO0o0O(m2165Ooo00Ooo00(i)).m1791O0Oo0O0Oo0(m2163OoOooOoOoo(i));
        PointF pointF = c1148oOooooOooo.f2758oOooooOooo;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            c0022oOooooOoooM1797O0oOOO0oOO.m1793O0o00O0o00(m2160Oo0OoOo0Oo(c0022oOooooOoooM1797O0oOOO0oOO.m1802oOOoooOOoo()));
            c0022oOooooOoooM1797O0oOOO0oOO.m1790O0OOoO0OOo(m2160Oo0OoOo0Oo(c0022oOooooOoooM1797O0oOOO0oOO.m1803oOoOoOoO()), 0);
        } else {
            c0022oOooooOoooM1797O0oOOO0oOO.m1793O0o00O0o00(pointF.x / f);
            c0022oOooooOoooM1797O0oOOO0oOO.m1790O0OOoO0OOo(c1148oOooooOooo.f2758oOooooOooo.y / f2, 0);
        }
        return c0022oOooooOoooM1797O0oOOO0oOO.m1804oOooOoOooO();
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public static long m2162OoOoOOoOoO(String str) {
        Matcher matcher = f2759OOOoOOOo.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(matcher.group(2))) * 60000000) + (Long.parseLong((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(matcher.group(3))) * 1000000) + (Long.parseLong((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public static int m2163OoOooOoOoo(int i) {
        switch (i) {
            case -1:
                break;
            case 0:
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Unknown alignment: " + i);
                break;
            case 1:
            case 2:
            case 3:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public static Map m2164OoOoOoOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        oOoOoOoO.oOooOoOooO ooooooooooM2154oOooOoOooO = null;
        while (true) {
            String strM17501OOOoOOOo = c6454Oo0oOOo0oO.m17501OOOoOOOo(charset);
            if (strM17501OOOoOOOo == null || (c6454Oo0oOOo0oO.m17533oOooOoOooO() != 0 && c6454Oo0oOOo0oO.m17489O0OOoO0OOo(charset) == '[')) {
                break;
            }
            if (strM17501OOOoOOOo.startsWith("Format:")) {
                ooooooooooM2154oOooOoOooO = oOoOoOoO.oOooOoOooO.m2154oOooOoOooO(strM17501OOOoOOOo);
            } else if (strM17501OOOoOOOo.startsWith("Style:")) {
                if (ooooooooooM2154oOooOoOooO == null) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + strM17501OOOoOOOo);
                } else {
                    oOoOoOoO ooooooooM2153oOooooOooo = oOoOoOoO.m2153oOooooOooo(strM17501OOOoOOOo, ooooooooooM2154oOooOoOooO);
                    if (ooooooooM2153oOooooOooo != null) {
                        linkedHashMap.put(ooooooooM2153oOooooOooo.f2740oOooOoOooO, ooooooooM2153oOooooOooo);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static int m2165Ooo00Ooo00(int i) {
        switch (i) {
            case -1:
                break;
            case 0:
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Unknown alignment: " + i);
                break;
            case 1:
            case 4:
            case 7:
                break;
            case 2:
            case 5:
            case 8:
                break;
            case 3:
            case 6:
            case 9:
                break;
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public static Layout.Alignment m2166Ooo0OOoo0O(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Unknown alignment: " + i);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // p084OOoO0OOoO0.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public O0Oo0O0Oo0 mo1757OOoOOOoO(byte[] bArr, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(bArr, i);
        Charset charsetM2167Oo0oOOo0oO = m2167Oo0oOOo0oO(c6454Oo0oOOo0oO);
        if (!this.f2760O0oOOO0oOO) {
            m2168OoO0OOoO0O(c6454Oo0oOOo0oO, charsetM2167Oo0oOOo0oO);
        }
        m2169OoO0oOoO0o(c6454Oo0oOOo0oO, arrayList, arrayList2, charsetM2167Oo0oOOo0oO);
        return new oOOoooOOoo(arrayList, arrayList2);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final Charset m2167Oo0oOOo0oO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        Charset charsetM17521OoooOOoooO = c6454Oo0oOOo0oO.m17521OoooOOoooO();
        return charsetM17521OoooOOoooO != null ? charsetM17521OoooOOoooO : O000oO000o.f12351oOoOoOoO;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final void m2168OoO0OOoO0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, Charset charset) {
        while (true) {
            String strM17501OOOoOOOo = c6454Oo0oOOo0oO.m17501OOOoOOOo(charset);
            if (strM17501OOOoOOOo == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM17501OOOoOOOo)) {
                m2171OoOO0OoOO0(c6454Oo0oOOo0oO, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM17501OOOoOOOo)) {
                this.f2762O0oo0O0oo0 = m2164OoOoOoOo(c6454Oo0oOOo0oO, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM17501OOOoOOOo)) {
                AbstractC6447O0oo0O0oo0.m17407O00ooO00oo("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM17501OOOoOOOo)) {
                return;
            }
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m2169OoO0oOoO0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, List list, List list2, Charset charset) {
        C1150oOooooOooo c1150oOooooOoooM2172oOooOoOooO = this.f2760O0oOOO0oOO ? this.f2761O0oOoO0oOo : null;
        while (true) {
            String strM17501OOOoOOOo = c6454Oo0oOOo0oO.m17501OOOoOOOo(charset);
            if (strM17501OOOoOOOo == null) {
                return;
            }
            if (strM17501OOOoOOOo.startsWith("Format:")) {
                c1150oOooooOoooM2172oOooOoOooO = C1150oOooooOooo.m2172oOooOoOooO(strM17501OOOoOOOo);
            } else if (strM17501OOOoOOOo.startsWith("Dialogue:")) {
                if (c1150oOooooOoooM2172oOooOoOooO == null) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Skipping dialogue line before complete format: " + strM17501OOOoOOOo);
                } else {
                    m2170OoO0OoO0(strM17501OOOoOOOo, c1150oOooooOoooM2172oOooOoOooO, list, list2);
                }
            }
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m2170OoO0OoO0(String str, C1150oOooooOooo c1150oOooooOooo, List list, List list2) {
        int i;
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", c1150oOooooOooo.f2765O000oO000o);
        if (strArrSplit.length != c1150oOooooOooo.f2765O000oO000o) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM2162OoOoOOoOoO = m2162OoOoOOoOoO(strArrSplit[c1150oOooooOooo.f2768oOooOoOooO]);
        if (jM2162OoOoOOoOoO == -9223372036854775807L) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long jM2162OoOoOOoOoO2 = m2162OoOoOOoOoO(strArrSplit[c1150oOooooOooo.f2769oOooooOooo]);
        if (jM2162OoOoOOoOoO2 == -9223372036854775807L) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f2762O0oo0O0oo0;
        oOoOoOoO oooooooo = (map == null || (i = c1150oOooooOooo.f2767oOoOoOoO) == -1) ? null : (oOoOoOoO) map.get(strArrSplit[i].trim());
        String str2 = strArrSplit[c1150oOooooOooo.f2766oOOoooOOoo];
        C1116oOooooOooo c1116oOooooOoooM2161Oo0o0Oo0o0 = m2161Oo0o0Oo0o0(oOoOoOoO.C1148oOooooOooo.m2155oOOoooOOoo(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), oooooooo, oOoOoOoO.C1148oOooooOooo.m2158oOooooOooo(str2), this.f2764O0ooO0oo, this.f2763O0oooO0ooo);
        int iM2159Oo0OOOo0OO = m2159Oo0OOOo0OO(jM2162OoOoOOoOoO2, list2, list);
        for (int iM2159Oo0OOOo0OO2 = m2159Oo0OOOo0OO(jM2162OoOoOOoOoO, list2, list); iM2159Oo0OOOo0OO2 < iM2159Oo0OOOo0OO; iM2159Oo0OOOo0OO2++) {
            ((List) list.get(iM2159Oo0OOOo0OO2)).add(c1116oOooooOoooM2161Oo0o0Oo0o0);
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m2171OoOO0OoOO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, Charset charset) {
        while (true) {
            String strM17501OOOoOOOo = c6454Oo0oOOo0oO.m17501OOOoOOOo(charset);
            if (strM17501OOOoOOOo == null) {
                return;
            }
            if (c6454Oo0oOOo0oO.m17533oOooOoOooO() != 0 && c6454Oo0oOOo0oO.m17489O0OOoO0OOo(charset) == '[') {
                return;
            }
            String[] strArrSplit = strM17501OOOoOOOo.split(":");
            if (strArrSplit.length == 2) {
                String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(strArrSplit[0].trim());
                strM10735O000oO000o.getClass();
                if (strM10735O000oO000o.equals("playresx")) {
                    this.f2764O0ooO0oo = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM10735O000oO000o.equals("playresy")) {
                    try {
                        this.f2763O0oooO0ooo = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }
}
