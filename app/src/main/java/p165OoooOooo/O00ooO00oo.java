package p165OoooOooo;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p164OoooOooo.C1443oOooOoOooO;
import p164OoooOooo.C1444oOooooOooo;
import p165OoooOooo.O00ooO00oo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoooɖOoooෞɖ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O00ooO00oo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Map f4724oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Map f4725oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Pattern f4726oOooOoOooO = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Pattern f4727oOooooOooo = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: OoooɖOoooෞɖ.O00ooťO00ooӂť$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public CharSequence f4736oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public long f4737oOooOoOooO = 0;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public long f4738oOooooOooo = 0;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f4735oOOoooOOoo = 2;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public float f4728O000oO000o = -3.4028235E38f;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f4729O00ooO00oo = 1;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int f4730O0O0oO0O0o = 0;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public float f4731O0OOoO0OOo = -3.4028235E38f;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f4732O0Oo0O0Oo0 = Integer.MIN_VALUE;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public float f4733O0OooO0Ooo = 1.0f;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public int f4734O0o00O0o00 = Integer.MIN_VALUE;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static float m4116O000oO000o(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static int m4117O00ooO00oo(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static float m4118oOOoooOOoo(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static Layout.Alignment m4119oOoOoOoO(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Unknown textAlignment: " + i);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static float m4120oOooooOooo(float f, int i) {
            if (f == -3.4028235E38f || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return f != -3.4028235E38f ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public C1116oOooooOooo.C0022oOooooOooo m4121O0O0oO0O0o() {
            float fM4116O000oO000o = this.f4731O0OOoO0OOo;
            if (fM4116O000oO000o == -3.4028235E38f) {
                fM4116O000oO000o = m4116O000oO000o(this.f4735oOOoooOOoo);
            }
            int iM4117O00ooO00oo = this.f4732O0Oo0O0Oo0;
            if (iM4117O00ooO00oo == Integer.MIN_VALUE) {
                iM4117O00ooO00oo = m4117O00ooO00oo(this.f4735oOOoooOOoo);
            }
            C1116oOooooOooo.C0022oOooooOooo c0022oOooooOoooM1801O0ooO0oo = new C1116oOooooOooo.C0022oOooooOooo().m1798O0oOoO0oOo(m4119oOoOoOoO(this.f4735oOOoooOOoo)).m1790O0OOoO0OOo(m4120oOooooOooo(this.f4728O000oO000o, this.f4729O00ooO00oo), this.f4729O00ooO00oo).m1791O0Oo0O0Oo0(this.f4730O0O0oO0O0o).m1793O0o00O0o00(fM4116O000oO000o).m1794O0o0OO0o0O(iM4117O00ooO00oo).m1796O0oO0O0oO0(Math.min(this.f4733O0OooO0Ooo, m4118oOOoooOOoo(iM4117O00ooO00oo, fM4116O000oO000o))).m1801O0ooO0oo(this.f4734O0o00O0o00);
            CharSequence charSequence = this.f4736oOoOoOoO;
            if (charSequence != null) {
                c0022oOooooOoooM1801O0ooO0oo.m1797O0oOOO0oOO(charSequence);
            }
            return c0022oOooooOoooM1801O0ooO0oo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public p165OoooOooo.O000oO000o m4122oOooOoOooO() {
            return new p165OoooOooo.O000oO000o(m4121O0O0oO0O0o().m1804oOooOoOooO(), this.f4737oOooOoOooO, this.f4738oOooooOooo);
        }
    }

    /* renamed from: OoooɖOoooෞɖ.O00ooťO00ooӂť$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements Comparable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final p165OoooOooo.oOOoooOOoo f4739O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f4740oOOoooOOoo;

        public oOOoooOOoo(int i, p165OoooOooo.oOOoooOOoo oooooooooo) {
            this.f4740oOOoooOOoo = i;
            this.f4739O000oO000o = oooooooooo;
        }

        @Override // java.lang.Comparable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(oOOoooOOoo oooooooooo) {
            return Integer.compare(this.f4740oOOoooOOoo, oooooooooo.f4740oOOoooOOoo);
        }
    }

    /* renamed from: OoooɖOoooෞɖ.O00ooťO00ooӂť$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Set f4741oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final String f4742oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f4743oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f4744oOooooOooo;

        public oOoOoOoO(String str, int i, String str2, Set set) {
            this.f4744oOooooOooo = i;
            this.f4743oOooOoOooO = str;
            this.f4742oOoOoOoO = str2;
            this.f4741oOOoooOOoo = set;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOoOoOoO m4124oOooOoOooO(String str, int i) {
            String str2;
            String strTrim = str.trim();
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM17661oOO00oOO00 = AbstractC6462OooOoOooOo.m17661oOO00oOO00(strTrim, "\\.");
            String str3 = strArrM17661oOO00oOO00[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < strArrM17661oOO00oOO00.length; i2++) {
                hashSet.add(strArrM17661oOO00oOO00[i2]);
            }
            return new oOoOoOoO(str3, i, str2, hashSet);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static oOoOoOoO m4125oOooooOooo() {
            return new oOoOoOoO("", 0, "", Collections.EMPTY_SET);
        }
    }

    /* renamed from: OoooɖOoooෞɖ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1446oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static final Comparator f4745oOoOoOoO = new Comparator() { // from class: OoooɖOoooෞɖ.O0O0oŦO0O0oࢼŦ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((O00ooO00oo.C1446oOooooOooo) obj).f4746oOooOoOooO.f4744oOooooOooo, ((O00ooO00oo.C1446oOooooOooo) obj2).f4746oOooOoOooO.f4744oOooooOooo);
            }
        };

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOoOoOoO f4746oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f4747oOooooOooo;

        public C1446oOooooOooo(oOoOoOoO oooooooo, int i) {
            this.f4746oOooOoOooO = oooooooo;
            this.f4747oOooooOooo = i;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f4725oOoOoOoO = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f4724oOOoooOOoo = Collections.unmodifiableMap(map2);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m4093O000oO000o(SpannableStringBuilder spannableStringBuilder, p165OoooOooo.oOOoooOOoo oooooooooo, int i, int i2) {
        if (oooooooooo == null) {
            return;
        }
        if (oooooooooo.m4142O0Oo0O0Oo0() != -1) {
            p164OoooOooo.oOoOoOoO.m4092oOooOoOooO(spannableStringBuilder, new StyleSpan(oooooooooo.m4142O0Oo0O0Oo0()), i, i2, 33);
        }
        if (oooooooooo.m4145O0o0OO0o0O()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (oooooooooo.m4146O0o0oO0o0o()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (oooooooooo.m4144O0o00O0o00()) {
            p164OoooOooo.oOoOoOoO.m4092oOooOoOooO(spannableStringBuilder, new ForegroundColorSpan(oooooooooo.m4162oOoOoOoO()), i, i2, 33);
        }
        if (oooooooooo.m4143O0OooO0Ooo()) {
            p164OoooOooo.oOoOoOoO.m4092oOooOoOooO(spannableStringBuilder, new BackgroundColorSpan(oooooooooo.m4163oOooOoOooO()), i, i2, 33);
        }
        if (oooooooooo.m4161oOOoooOOoo() != null) {
            p164OoooOooo.oOoOoOoO.m4092oOooOoOooO(spannableStringBuilder, new TypefaceSpan(oooooooooo.m4161oOOoooOOoo()), i, i2, 33);
        }
        int iM4139O00ooO00oo = oooooooooo.m4139O00ooO00oo();
        if (iM4139O00ooO00oo == 1) {
            p164OoooOooo.oOoOoOoO.m4092oOooOoOooO(spannableStringBuilder, new AbsoluteSizeSpan((int) oooooooooo.m4138O000oO000o(), true), i, i2, 33);
        } else if (iM4139O00ooO00oo == 2) {
            p164OoooOooo.oOoOoOoO.m4092oOooOoOooO(spannableStringBuilder, new RelativeSizeSpan(oooooooooo.m4138O000oO000o()), i, i2, 33);
        } else if (iM4139O00ooO00oo == 3) {
            p164OoooOooo.oOoOoOoO.m4092oOooOoOooO(spannableStringBuilder, new RelativeSizeSpan(oooooooooo.m4138O000oO000o() / 100.0f), i, i2, 33);
        }
        if (oooooooooo.m4164oOooooOooo()) {
            spannableStringBuilder.setSpan(new C1443oOooOoOooO(), i, i2, 33);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m4094O00ooO00oo(String str, int i) {
        int iIndexOf = str.indexOf(62, i);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m4095O0O0oO0O0o(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static List m4096O0OOoO0OOo(List list, String str, oOoOoOoO oooooooo) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            p165OoooOooo.oOOoooOOoo oooooooooo = (p165OoooOooo.oOOoooOOoo) list.get(i);
            int iM4141O0OOoO0OOo = oooooooooo.m4141O0OOoO0OOo(str, oooooooo.f4743oOooOoOooO, oooooooo.f4741oOOoooOOoo, oooooooo.f4742oOoOoOoO);
            if (iM4141O0OOoO0OOo > 0) {
                arrayList.add(new oOOoooOOoo(iM4141O0OOoO0OOo, oooooooooo));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static int m4097O0Oo0O0Oo0(List list, String str, oOoOoOoO oooooooo) {
        List listM4096O0OOoO0OOo = m4096O0OOoO0OOo(list, str, oooooooo);
        for (int i = 0; i < listM4096O0OOoO0OOo.size(); i++) {
            p165OoooOooo.oOOoooOOoo oooooooooo = ((oOOoooOOoo) listM4096O0OOoO0OOo.get(i)).f4739O000oO000o;
            if (oooooooooo.m4140O0O0oO0O0o() != -1) {
                return oooooooooo.m4140O0O0oO0O0o();
            }
        }
        return -1;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String m4098O0OooO0Ooo(String str) {
        String strTrim = str.trim();
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!strTrim.isEmpty());
        return AbstractC6462OooOoOooOo.m17663oOO0oOO0(strTrim, "[ \\.]")[0];
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m4099O0o00O0o00(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static C1116oOooooOooo m4100O0o0OO0o0O(CharSequence charSequence) {
        O000oO000o o000oO000o = new O000oO000o();
        o000oO000o.f4736oOoOoOoO = charSequence;
        return o000oO000o.m4121O0O0oO0O0o().m1804oOooOoOooO();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static p165OoooOooo.O000oO000o m4101O0o0oO0o0o(String str, Matcher matcher, C6454Oo0oOOo0oO c6454Oo0oOOo0oO, List list) {
        O000oO000o o000oO000o = new O000oO000o();
        try {
            o000oO000o.f4737oOooOoOooO = O0Oo0O0Oo0.m4133oOoOoOoO((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)));
            o000oO000o.f4738oOooooOooo = O0Oo0O0Oo0.m4133oOoOoOoO((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2)));
            m4104O0oOoO0oOo((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(3)), o000oO000o);
            StringBuilder sb = new StringBuilder();
            String strM17499O0oooO0ooo = c6454Oo0oOOo0oO.m17499O0oooO0ooo();
            while (!TextUtils.isEmpty(strM17499O0oooO0ooo)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM17499O0oooO0ooo.trim());
                strM17499O0oooO0ooo = c6454Oo0oOOo0oO.m17499O0oooO0ooo();
            }
            o000oO000o.f4736oOoOoOoO = m4105O0oo0O0oo0(str, sb.toString(), list);
            return o000oO000o.m4122oOooOoOooO();
        } catch (NumberFormatException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static p165OoooOooo.O000oO000o m4102O0oO0O0oO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, List list) {
        String strM17499O0oooO0ooo = c6454Oo0oOOo0oO.m17499O0oooO0ooo();
        if (strM17499O0oooO0ooo == null) {
            return null;
        }
        Pattern pattern = f4726oOooOoOooO;
        Matcher matcher = pattern.matcher(strM17499O0oooO0ooo);
        if (matcher.matches()) {
            return m4101O0o0oO0o0o(null, matcher, c6454Oo0oOOo0oO, list);
        }
        String strM17499O0oooO0ooo2 = c6454Oo0oOOo0oO.m17499O0oooO0ooo();
        if (strM17499O0oooO0ooo2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM17499O0oooO0ooo2);
        if (matcher2.matches()) {
            return m4101O0o0oO0o0o(strM17499O0oooO0ooo.trim(), matcher2, c6454Oo0oOOo0oO, list);
        }
        return null;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static C1116oOooooOooo.C0022oOooooOooo m4103O0oOOO0oOO(String str) {
        O000oO000o o000oO000o = new O000oO000o();
        m4104O0oOoO0oOo(str, o000oO000o);
        return o000oO000o.m4121O0O0oO0O0o();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static void m4104O0oOoO0oOo(String str, O000oO000o o000oO000o) {
        Matcher matcher = f4727oOooooOooo.matcher(str);
        while (matcher.find()) {
            String str2 = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1));
            String str3 = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m4106O0oooO0ooo(str3, o000oO000o);
                } else if ("align".equals(str2)) {
                    o000oO000o.f4735oOOoooOOoo = m4110OOoOOOoO(str3);
                } else if (m.nom.equals(str2)) {
                    m4109OOo0OOo0(str3, o000oO000o);
                } else if ("size".equals(str2)) {
                    o000oO000o.f4733O0OooO0Ooo = O0Oo0O0Oo0.m4135oOooooOooo(str3);
                } else if ("vertical".equals(str2)) {
                    o000oO000o.f4734O0o00O0o00 = m4111Oo00oOo00o(str3);
                } else {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static SpannedString m4105O0oo0O0oo0(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    m4115oOooooOooo(str2.substring(i, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int iM4094O00ooO00oo = i + 1;
                if (iM4094O00ooO00oo < str2.length()) {
                    boolean z = str2.charAt(iM4094O00ooO00oo) == '/';
                    iM4094O00ooO00oo = m4094O00ooO00oo(str2, iM4094O00ooO00oo);
                    int i2 = iM4094O00ooO00oo - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = iM4094O00ooO00oo - 1;
                    }
                    String strSubstring = str2.substring(i3, i2);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM4098O0OooO0Ooo = m4098O0OooO0Ooo(strSubstring);
                        if (m4099O0o00O0o00(strM4098O0OooO0Ooo)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    oOoOoOoO oooooooo = (oOoOoOoO) arrayDeque.pop();
                                    m4112oOOoooOOoo(str, oooooooo, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new C1446oOooooOooo(oooooooo, spannableStringBuilder.length()));
                                    }
                                    if (oooooooo.f4743oOooOoOooO.equals(strM4098O0OooO0Ooo)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(oOoOoOoO.m4124oOooOoOooO(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = iM4094O00ooO00oo;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m4112oOOoooOOoo(str, (oOoOoOoO) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m4112oOOoooOOoo(str, oOoOoOoO.m4125oOooooOooo(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static void m4106O0oooO0ooo(String str, O000oO000o o000oO000o) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            o000oO000o.f4730O0O0oO0O0o = m4107O0ooO0oo(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            o000oO000o.f4728O000oO000o = O0Oo0O0Oo0.m4135oOooooOooo(str);
            o000oO000o.f4729O00ooO00oo = 0;
        } else {
            o000oO000o.f4728O000oO000o = Integer.parseInt(str);
            o000oO000o.f4729O00ooO00oo = 1;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static int m4107O0ooO0oo(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static int m4108OOOoOOOo(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static void m4109OOo0OOo0(String str, O000oO000o o000oO000o) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            o000oO000o.f4732O0Oo0O0Oo0 = m4108OOOoOOOo(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        o000oO000o.f4731O0OOoO0OOo = O0Oo0O0Oo0.m4135oOooooOooo(str);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static int m4110OOoOOOoO(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static int m4111Oo00oOo00o(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m4112oOOoooOOoo(String str, oOoOoOoO oooooooo, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i;
        int length;
        i = oooooooo.f4744oOooooOooo;
        length = spannableStringBuilder.length();
        String str2 = oooooooo.f4743oOooOoOooO;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case "c":
                m4114oOooOoOooO(spannableStringBuilder, oooooooo.f4741oOOoooOOoo, i, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case "ruby":
                m4113oOoOoOoO(spannableStringBuilder, str, oooooooo, list, list2);
                break;
            default:
                return;
        }
        List listM4096O0OOoO0OOo = m4096O0OOoO0OOo(list2, str, oooooooo);
        for (int i2 = 0; i2 < listM4096O0OOoO0OOo.size(); i2++) {
            m4093O000oO000o(spannableStringBuilder, ((oOOoooOOoo) listM4096O0OOoO0OOo.get(i2)).f4739O000oO000o, i, length);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m4113oOoOoOoO(SpannableStringBuilder spannableStringBuilder, String str, oOoOoOoO oooooooo, List list, List list2) {
        int iM4097O0Oo0O0Oo0 = m4097O0Oo0O0Oo0(list2, str, oooooooo);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, C1446oOooooOooo.f4745oOoOoOoO);
        int i = oooooooo.f4744oOooooOooo;
        int length = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if ("rt".equals(((C1446oOooooOooo) arrayList.get(i2)).f4746oOooOoOooO.f4743oOooOoOooO)) {
                C1446oOooooOooo c1446oOooooOooo = (C1446oOooooOooo) arrayList.get(i2);
                int iM4095O0O0oO0O0o = m4095O0O0oO0O0o(m4097O0Oo0O0Oo0(list2, str, c1446oOooooOooo.f4746oOooOoOooO), iM4097O0Oo0O0Oo0, 1);
                int i3 = c1446oOooooOooo.f4746oOooOoOooO.f4744oOooooOooo - length;
                int i4 = c1446oOooooOooo.f4747oOooooOooo - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i3, i4);
                spannableStringBuilder.delete(i3, i4);
                spannableStringBuilder.setSpan(new C1444oOooooOooo(charSequenceSubSequence.toString(), iM4095O0O0oO0O0o), i, i3, 33);
                length += charSequenceSubSequence.length();
                i = i3;
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m4114oOooOoOooO(SpannableStringBuilder spannableStringBuilder, Set set, int i, int i2) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f4725oOoOoOoO;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str)).intValue()), i, i2, 33);
            } else {
                Map map2 = f4724oOOoooOOoo;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str)).intValue()), i, i2, 33);
                }
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m4115oOooooOooo(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append(Typography.greater);
                break;
            case "lt":
                spannableStringBuilder.append(Typography.less);
                break;
            case "amp":
                spannableStringBuilder.append(Typography.amp);
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }
}
