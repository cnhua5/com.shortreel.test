package p126OoO0OOoO0O;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1230O0oOOO0oOO implements InterfaceC1227O0o0OO0o0O {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Bitmap.Config[] f3445O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final Bitmap.Config[] f3446O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final Bitmap.Config[] f3447O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Bitmap.Config[] f3448O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Bitmap.Config[] f3449oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOoOoOoO f3451oOooOoOooO = new oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0O0oO0O0o f3452oOooooOooo = new O0O0oO0O0o();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f3450oOoOoOoO = new HashMap();

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends p126OoO0OOoO0O.oOoOoOoO {
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public C1231oOooooOooo m2898O000oO000o(int i, Bitmap.Config config) {
            C1231oOooooOooo c1231oOooooOooo = (C1231oOooooOooo) m2902oOooooOooo();
            c1231oOooooOooo.m2900oOooooOooo(i, config);
            return c1231oOooooOooo;
        }

        @Override // p126OoO0OOoO0O.oOoOoOoO
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1231oOooooOooo mo2871oOooOoOooO() {
            return new C1231oOooooOooo(this);
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3453oOooOoOooO;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f3453oOooOoOooO = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3453oOooOoOooO[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3453oOooOoOooO[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3453oOooOoOooO[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1231oOooooOooo implements InterfaceC1228O0o0oO0o0o {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public Bitmap.Config f3454oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOoOoOoO f3455oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f3456oOooooOooo;

        public C1231oOooooOooo(oOoOoOoO oooooooo) {
            this.f3455oOooOoOooO = oooooooo;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C1231oOooooOooo) {
                C1231oOooooOooo c1231oOooooOooo = (C1231oOooooOooo) obj;
                if (this.f3456oOooooOooo == c1231oOooooOooo.f3456oOooooOooo && O0o00O0o00.m16127oOOoooOOoo(this.f3454oOoOoOoO, c1231oOooooOooo.f3454oOoOoOoO)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.f3456oOooooOooo * 31;
            Bitmap.Config config = this.f3454oOoOoOoO;
            return i + (config != null ? config.hashCode() : 0);
        }

        @Override // p126OoO0OOoO0O.InterfaceC1228O0o0oO0o0o
        /* renamed from: oOooOęoOooOၑę */
        public void mo2867oOooOoOooO() {
            this.f3455oOooOoOooO.m2901oOoOoOoO(this);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m2900oOooooOooo(int i, Bitmap.Config config) {
            this.f3456oOooooOooo = i;
            this.f3454oOoOoOoO = config;
        }

        public String toString() {
            return C1230O0oOOO0oOO.m2893O0OOoO0OOo(this.f3456oOooooOooo, this.f3454oOoOoOoO);
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f3449oOOoooOOoo = configArr;
        f3445O000oO000o = configArr;
        f3446O00ooO00oo = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f3447O0O0oO0O0o = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f3448O0OOoO0OOo = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m2893O0OOoO0OOo(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static Bitmap.Config[] m2894O0Oo0O0Oo0(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f3445O000oO000o;
        }
        int i = oOooOoOooO.f3453oOooOoOooO[config.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new Bitmap.Config[]{config} : f3448O0OOoO0OOo : f3447O0O0oO0O0o : f3446O00ooO00oo : f3449oOOoooOOoo;
    }

    @Override // p126OoO0OOoO0O.InterfaceC1227O0o0OO0o0O
    /* renamed from: O000oŠO000o͗Š */
    public String mo2887O000oO000o(Bitmap bitmap) {
        return m2893O0OOoO0OOo(O0o00O0o00.m16109O0OOoO0OOo(bitmap), bitmap.getConfig());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m2895O00ooO00oo(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapM2897O0OooO0Ooo = m2897O0OooO0Ooo(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapM2897O0OooO0Ooo.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM2897O0OooO0Ooo.remove(num);
                return;
            } else {
                navigableMapM2897O0OooO0Ooo.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo2887O000oO000o(bitmap) + ", this: " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p126OoO0OOoO0O.C1230O0oOOO0oOO.C1231oOooooOooo m2896O0O0oO0O0o(int r9, android.graphics.Bitmap.Config r10) {
        /*
            r8 = this;
            OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoOŞoOoO๓Ş r0 = r8.f3451oOooOoOooO
            OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ r0 = r0.m2898O000oO000o(r9, r10)
            android.graphics.Bitmap$Config[] r1 = m2894O0Oo0O0Oo0(r10)
            int r2 = r1.length
            r3 = 0
        Lc:
            if (r3 >= r2) goto L4c
            r4 = r1[r3]
            java.util.NavigableMap r5 = r8.m2897O0OooO0Ooo(r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.Object r5 = r5.ceilingKey(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L49
            int r6 = r5.intValue()
            int r7 = r9 * 8
            if (r6 > r7) goto L49
            int r1 = r5.intValue()
            if (r1 != r9) goto L39
            if (r4 != 0) goto L33
            if (r10 == 0) goto L4c
            goto L39
        L33:
            boolean r9 = r4.equals(r10)
            if (r9 != 0) goto L4c
        L39:
            OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoOŞoOoO๓Ş r9 = r8.f3451oOooOoOooO
            r9.m2901oOoOoOoO(r0)
            OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoOŞoOoO๓Ş r9 = r8.f3451oOooOoOooO
            int r10 = r5.intValue()
            OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ r9 = r9.m2898O000oO000o(r10, r4)
            return r9
        L49:
            int r3 = r3 + 1
            goto Lc
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p126OoO0OOoO0O.C1230O0oOOO0oOO.m2896O0O0oO0O0o(int, android.graphics.Bitmap$Config):OoO0OƌOoO0Oҏƌ.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final NavigableMap m2897O0OooO0Ooo(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f3450oOoOoOoO.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3450oOoOoOoO.put(config, treeMap);
        return treeMap;
    }

    @Override // p126OoO0OOoO0O.InterfaceC1227O0o0OO0o0O
    /* renamed from: oOOooşoOOooವş */
    public Bitmap mo2888oOOoooOOoo(int i, int i2, Bitmap.Config config) {
        C1231oOooooOooo c1231oOooooOoooM2896O0O0oO0O0o = m2896O0O0oO0O0o(O0o00O0o00.m16108O0O0oO0O0o(i, i2, config), config);
        Bitmap bitmap = (Bitmap) this.f3452oOooooOooo.m2845oOooOoOooO(c1231oOooooOoooM2896O0O0oO0O0o);
        if (bitmap != null) {
            m2895O00ooO00oo(Integer.valueOf(c1231oOooooOoooM2896O0O0oO0O0o.f3456oOooooOooo), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    @Override // p126OoO0OOoO0O.InterfaceC1227O0o0OO0o0O
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2889oOoOoOoO(Bitmap bitmap) {
        C1231oOooooOooo c1231oOooooOoooM2898O000oO000o = this.f3451oOooOoOooO.m2898O000oO000o(O0o00O0o00.m16109O0OOoO0OOo(bitmap), bitmap.getConfig());
        this.f3452oOooooOooo.m2843oOOoooOOoo(c1231oOooooOoooM2898O000oO000o, bitmap);
        NavigableMap navigableMapM2897O0OooO0Ooo = m2897O0OooO0Ooo(bitmap.getConfig());
        Integer num = (Integer) navigableMapM2897O0OooO0Ooo.get(Integer.valueOf(c1231oOooooOoooM2898O000oO000o.f3456oOooooOooo));
        navigableMapM2897O0OooO0Ooo.put(Integer.valueOf(c1231oOooooOoooM2898O000oO000o.f3456oOooooOooo), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // p126OoO0OOoO0O.InterfaceC1227O0o0OO0o0O
    /* renamed from: oOooOęoOooOၑę */
    public String mo2890oOooOoOooO(int i, int i2, Bitmap.Config config) {
        return m2893O0OOoO0OOo(O0o00O0o00.m16108O0O0oO0O0o(i, i2, config), config);
    }

    @Override // p126OoO0OOoO0O.InterfaceC1227O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo2891oOooooOooo(Bitmap bitmap) {
        return O0o00O0o00.m16109O0OOoO0OOo(bitmap);
    }

    @Override // p126OoO0OOoO0O.InterfaceC1227O0o0OO0o0O
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f3452oOooooOooo.m2842O00ooO00oo();
        if (bitmap != null) {
            m2895O00ooO00oo(Integer.valueOf(O0o00O0o00.m16109O0OOoO0OOo(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f3452oOooooOooo);
        sb.append(", sortedSizes=(");
        for (Map.Entry entry : this.f3450oOoOoOoO.entrySet()) {
            sb.append(entry.getKey());
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f3450oOoOoOoO.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
