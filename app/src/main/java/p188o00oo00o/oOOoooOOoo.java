package p188o00oo00o;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o00oɓo00oǚɓ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f16958O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final O0O0oO0O0o f16959O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String[] f16960O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final String f16961O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final String f16962O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final oOOoooOOoo f16963O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final HashMap f16964O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final HashMap f16965O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public List f16966O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f16967oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f16968oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f16969oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f16970oOooooOooo;

    public oOOoooOOoo(String str, String str2, long j, long j2, O0O0oO0O0o o0O0oO0O0o, String[] strArr, String str3, String str4, oOOoooOOoo oooooooooo) {
        this.f16969oOooOoOooO = str;
        this.f16970oOooooOooo = str2;
        this.f16962O0Oo0O0Oo0 = str4;
        this.f16959O00ooO00oo = o0O0oO0O0o;
        this.f16960O0O0oO0O0o = strArr;
        this.f16968oOoOoOoO = str2 != null;
        this.f16967oOOoooOOoo = j;
        this.f16958O000oO000o = j2;
        this.f16961O0OOoO0OOo = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(str3);
        this.f16963O0OooO0Ooo = oooooooooo;
        this.f16964O0o00O0o00 = new HashMap();
        this.f16965O0o0OO0o0O = new HashMap();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m16755O000oO000o(SpannableStringBuilder spannableStringBuilder) {
        for (C6325oOooOoOooO c6325oOooOoOooO : (C6325oOooOoOooO[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C6325oOooOoOooO.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c6325oOooOoOooO), spannableStringBuilder.getSpanEnd(c6325oOooOoOooO), "");
        }
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            if (spannableStringBuilder.charAt(i) == ' ') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - i2;
                if (i4 > 0) {
                    spannableStringBuilder.delete(i, i4 + i);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == ' ') {
                    spannableStringBuilder.delete(i6, i5 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
            if (spannableStringBuilder.charAt(i7) == ' ') {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    spannableStringBuilder.delete(i7, i8);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static SpannableStringBuilder m16756O0o00O0o00(String str, Map map) {
        if (!map.containsKey(str)) {
            C1116oOooooOooo.C0022oOooooOooo c0022oOooooOooo = new C1116oOooooOooo.C0022oOooooOooo();
            c0022oOooooOooo.m1797O0oOOO0oOO(new SpannableStringBuilder());
            map.put(str, c0022oOooooOooo);
        }
        return (SpannableStringBuilder) AbstractC6466oOooOoOooO.m17693O000oO000o(((C1116oOooooOooo.C0022oOooooOooo) map.get(str)).m1787O000oO000o());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static oOOoooOOoo m16757oOOoooOOoo(String str) {
        return new oOOoooOOoo(null, O00ooO00oo.m16717oOooooOooo(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static oOOoooOOoo m16758oOoOoOoO(String str, long j, long j2, O0O0oO0O0o o0O0oO0O0o, String[] strArr, String str2, String str3, oOOoooOOoo oooooooooo) {
        return new oOOoooOOoo(str, null, j, j2, o0O0oO0O0o, strArr, str2, str3, oooooooooo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOOoooOOoo m16759O00ooO00oo(int i) {
        List list = this.f16966O0o0oO0o0o;
        if (list != null) {
            return (oOOoooOOoo) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int m16760O0O0oO0O0o() {
        List list = this.f16966O0o0oO0o0o;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public List m16761O0OOoO0OOo(long j, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        m16766O0oO0O0oO0(j, this.f16961O0OOoO0OOo, arrayList);
        TreeMap treeMap = new TreeMap();
        m16768O0oOoO0oOo(j, false, this.f16961O0OOoO0OOo, treeMap);
        m16767O0oOOO0oOO(j, map, map2, this.f16961O0OOoO0OOo, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                O000oO000o o000oO000o = (O000oO000o) AbstractC6466oOooOoOooO.m17693O000oO000o((O000oO000o) map2.get(pair.first));
                arrayList2.add(new C1116oOooooOooo.C0022oOooooOooo().m1788O00ooO00oo(bitmapDecodeByteArray).m1793O0o00O0o00(o000oO000o.f16933oOooooOooo).m1794O0o0OO0o0O(0).m1790O0OOoO0OOo(o000oO000o.f16931oOoOoOoO, 0).m1791O0Oo0O0Oo0(o000oO000o.f16924O000oO000o).m1796O0oO0O0oO0(o000oO000o.f16925O00ooO00oo).m1789O0O0oO0O0o(o000oO000o.f16926O0O0oO0O0o).m1801O0ooO0oo(o000oO000o.f16929O0OooO0Ooo).m1804oOooOoOooO());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            O000oO000o o000oO000o2 = (O000oO000o) AbstractC6466oOooOoOooO.m17693O000oO000o((O000oO000o) map2.get(entry.getKey()));
            C1116oOooooOooo.C0022oOooooOooo c0022oOooooOooo = (C1116oOooooOooo.C0022oOooooOooo) entry.getValue();
            m16755O000oO000o((SpannableStringBuilder) AbstractC6466oOooOoOooO.m17693O000oO000o(c0022oOooooOooo.m1787O000oO000o()));
            c0022oOooooOooo.m1790O0OOoO0OOo(o000oO000o2.f16931oOoOoOoO, o000oO000o2.f16930oOOoooOOoo);
            c0022oOooooOooo.m1791O0Oo0O0Oo0(o000oO000o2.f16924O000oO000o);
            c0022oOooooOooo.m1793O0o00O0o00(o000oO000o2.f16933oOooooOooo);
            c0022oOooooOooo.m1796O0oO0O0oO0(o000oO000o2.f16925O00ooO00oo);
            c0022oOooooOooo.m1799O0oo0O0oo0(o000oO000o2.f16928O0Oo0O0Oo0, o000oO000o2.f16927O0OOoO0OOo);
            c0022oOooooOooo.m1801O0ooO0oo(o000oO000o2.f16929O0OooO0Ooo);
            arrayList2.add(c0022oOooooOooo.m1804oOooOoOooO());
        }
        return arrayList2;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m16762O0Oo0O0Oo0(TreeSet treeSet, boolean z) {
        boolean zEquals = "p".equals(this.f16969oOooOoOooO);
        boolean zEquals2 = "div".equals(this.f16969oOooOoOooO);
        if (z || zEquals || (zEquals2 && this.f16962O0Oo0O0Oo0 != null)) {
            long j = this.f16967oOOoooOOoo;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f16958O000oO000o;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f16966O0o0oO0o0o == null) {
            return;
        }
        for (int i = 0; i < this.f16966O0o0oO0o0o.size(); i++) {
            ((oOOoooOOoo) this.f16966O0o0oO0o0o.get(i)).m16762O0Oo0O0Oo0(treeSet, z || zEquals);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public long[] m16763O0OooO0Ooo() {
        TreeSet treeSet = new TreeSet();
        int i = 0;
        m16762O0Oo0O0Oo0(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public String[] m16764O0o0OO0o0O() {
        return this.f16960O0O0oO0O0o;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean m16765O0o0oO0o0o(long j) {
        long j2 = this.f16967oOOoooOOoo;
        if (j2 == -9223372036854775807L && this.f16958O000oO000o == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && this.f16958O000oO000o == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= this.f16958O000oO000o) {
            return j2 <= j && j < this.f16958O000oO000o;
        }
        return true;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m16766O0oO0O0oO0(long j, String str, List list) {
        if (!"".equals(this.f16961O0OOoO0OOo)) {
            str = this.f16961O0OOoO0OOo;
        }
        if (m16765O0o0oO0o0o(j) && "div".equals(this.f16969oOooOoOooO) && this.f16962O0Oo0O0Oo0 != null) {
            list.add(new Pair(str, this.f16962O0Oo0O0Oo0));
            return;
        }
        for (int i = 0; i < m16760O0O0oO0O0o(); i++) {
            m16759O00ooO00oo(i).m16766O0oO0O0oO0(j, str, list);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m16767O0oOOO0oOO(long j, Map map, Map map2, String str, Map map3) {
        if (m16765O0o0oO0o0o(j)) {
            String str2 = "".equals(this.f16961O0OOoO0OOo) ? str : this.f16961O0OOoO0OOo;
            Iterator it = this.f16965O0o0OO0o0O.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f16964O0o00O0o00.containsKey(str3) ? ((Integer) this.f16964O0o00O0o00.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    m16770oOooooOooo(map, (C1116oOooooOooo.C0022oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o((C1116oOooooOooo.C0022oOooooOooo) map3.get(str3)), iIntValue, iIntValue2, ((O000oO000o) AbstractC6466oOooOoOooO.m17693O000oO000o((O000oO000o) map2.get(str2))).f16929O0OooO0Ooo);
                }
            }
            for (int i = 0; i < m16760O0O0oO0O0o(); i++) {
                m16759O00ooO00oo(i).m16767O0oOOO0oOO(j, map, map2, str2, map3);
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m16768O0oOoO0oOo(long j, boolean z, String str, Map map) {
        boolean z2;
        Map map2;
        long j2;
        this.f16964O0o00O0o00.clear();
        this.f16965O0o0OO0o0O.clear();
        if ("metadata".equals(this.f16969oOooOoOooO)) {
            return;
        }
        if (!"".equals(this.f16961O0OOoO0OOo)) {
            str = this.f16961O0OOoO0OOo;
        }
        String str2 = str;
        if (this.f16968oOoOoOoO && z) {
            m16756O0o00O0o00(str2, map).append((CharSequence) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f16970oOooooOooo));
            return;
        }
        if ("br".equals(this.f16969oOooOoOooO) && z) {
            m16756O0o00O0o00(str2, map).append('\n');
            return;
        }
        if (m16765O0o0oO0o0o(j)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f16964O0o00O0o00.put((String) entry.getKey(), Integer.valueOf(((CharSequence) AbstractC6466oOooOoOooO.m17693O000oO000o(((C1116oOooooOooo.C0022oOooooOooo) entry.getValue()).m1787O000oO000o())).length()));
            }
            boolean zEquals = "p".equals(this.f16969oOooOoOooO);
            int i = 0;
            while (i < m16760O0O0oO0O0o()) {
                oOOoooOOoo ooooooooooM16759O00ooO00oo = m16759O00ooO00oo(i);
                if (z || zEquals) {
                    z2 = true;
                    map2 = map;
                    j2 = j;
                } else {
                    z2 = false;
                    j2 = j;
                    map2 = map;
                }
                ooooooooooM16759O00ooO00oo.m16768O0oOoO0oOo(j2, z2, str2, map2);
                i++;
                j = j2;
                map = map2;
            }
            Map map3 = map;
            if (zEquals) {
                O00ooO00oo.m16715oOoOoOoO(m16756O0o00O0o00(str2, map3));
            }
            for (Map.Entry entry2 : map3.entrySet()) {
                this.f16965O0o0OO0o0O.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) AbstractC6466oOooOoOooO.m17693O000oO000o(((C1116oOooooOooo.C0022oOooooOooo) entry2.getValue()).m1787O000oO000o())).length()));
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16769oOooOoOooO(oOOoooOOoo oooooooooo) {
        if (this.f16966O0o0oO0o0o == null) {
            this.f16966O0o0oO0o0o = new ArrayList();
        }
        this.f16966O0o0oO0o0o.add(oooooooooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m16770oOooooOooo(Map map, C1116oOooooOooo.C0022oOooooOooo c0022oOooooOooo, int i, int i2, int i3) {
        O0O0oO0O0o o0O0oO0O0oM16713O00ooO00oo = O00ooO00oo.m16713O00ooO00oo(this.f16959O00ooO00oo, this.f16960O0O0oO0O0o, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0022oOooooOooo.m1787O000oO000o();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c0022oOooooOooo.m1797O0oOOO0oOO(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (o0O0oO0O0oM16713O00ooO00oo != null) {
            O00ooO00oo.m16716oOooOoOooO(spannableStringBuilder2, i, i2, o0O0oO0O0oM16713O00ooO00oo, this.f16963O0OooO0Ooo, map, i3);
            if ("p".equals(this.f16969oOooOoOooO)) {
                if (o0O0oO0O0oM16713O00ooO00oo.m16724O0o00O0o00() != Float.MAX_VALUE) {
                    c0022oOooooOooo.m1795O0o0oO0o0o((o0O0oO0O0oM16713O00ooO00oo.m16724O0o00O0o00() * (-90.0f)) / 100.0f);
                }
                if (o0O0oO0O0oM16713O00ooO00oo.m16726O0o0oO0o0o() != null) {
                    c0022oOooooOooo.m1798O0oOoO0oOo(o0O0oO0O0oM16713O00ooO00oo.m16726O0o0oO0o0o());
                }
                if (o0O0oO0O0oM16713O00ooO00oo.m16721O0OOoO0OOo() != null) {
                    c0022oOooooOooo.m1792O0OooO0Ooo(o0O0oO0O0oM16713O00ooO00oo.m16721O0OOoO0OOo());
                }
            }
        }
    }
}
