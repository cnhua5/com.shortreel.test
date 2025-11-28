package com.thinkup.core.common.o0m.o;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.video.AudioStats;
import com.thinkup.core.common.o0m.o.m;
import com.thinkup.core.common.o0m.o.oo;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte;

/* loaded from: classes7.dex */
public abstract class o implements SharedPreferences, SharedPreferences.Editor {
    protected static final String m = "parse dara failed";
    static final String m0 = "gc finish";
    protected static final String mm = ".kvb";
    protected static final String mn = ".kvc";
    protected static final String mo = ".kva";
    protected static final String n = "open file failed";
    protected static final String n0 = ".tmp";
    protected static final int nm = 1073741824;
    protected static final int no = 268435456;
    protected static final String o = "both files error";
    protected static final String o0 = "map failed";
    protected static final int o00 = 12;
    protected static final int o0m;
    protected static final int o0n;
    protected static final String om = "Encrypt failed";
    static final String on = "truncate finish";
    protected static final String oo = "miss cipher";
    protected static final int oo0 = 8192;
    protected static final int ooo = 80;
    protected int m00;
    protected int m0o;
    protected int mmm;
    protected String moo;
    protected final Map<String, com.thinkup.core.common.o0m.o.o.m> om0;
    protected final com.thinkup.core.common.o0m.o.o.o omm;
    protected int omn;
    protected long on0;
    protected om onn;
    protected final String oom;
    protected final String oon;
    private static final byte[] mno = new byte[0];
    protected static final int[] nn = {0, 1, 4, 4, 8, 8};
    protected final int o0o = m0.n;
    protected final com.thinkup.core.common.o0m.o.o.n omo = m0.o;
    protected final HashMap<String, m.AbstractC0544m> ono = new HashMap<>();
    protected volatile boolean onm = false;
    protected final List<String> m0m = new ArrayList();
    protected boolean m0n = false;
    protected boolean mo0 = false;
    protected final no mom = new no();
    protected final no mon = new no();
    protected final oo mm0 = new oo();
    protected final Executor mmo = new mo();
    protected final ArrayList<C0545o> mmn = new ArrayList<>();
    protected final ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> mn0 = new ArrayList<>();
    private final Handler mnm = new Handler(Looper.getMainLooper());

    /* renamed from: com.thinkup.core.common.o0m.o.o$o */
    public static class C0545o implements Comparable<C0545o> {
        int m;
        int o;

        public C0545o(int i, int i2) {
            this.o = i;
            this.m = i2;
        }

        private int o(C0545o c0545o) {
            return this.o - c0545o.o;
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(C0545o c0545o) {
            return this.o - c0545o.o;
        }
    }

    static {
        int iM = n0.m();
        o0m = iM;
        o0n = Math.max(iM, 32768);
    }

    public o(String str, String str2, com.thinkup.core.common.o0m.o.o.m[] mVarArr, com.thinkup.core.common.o0m.o.o.o oVar) {
        this.oom = str;
        this.oon = str2;
        this.omm = oVar;
        HashMap map = new HashMap();
        if (mVarArr != null) {
            for (com.thinkup.core.common.o0m.o.o.m mVar : mVarArr) {
                String strO = mVar.o();
                if (map.containsKey(strO)) {
                    m("duplicate encoder tag:".concat(String.valueOf(strO)));
                } else {
                    map.put(strO, mVar);
                }
            }
        }
        map.put("StringSet", mn.o);
        this.om0 = map;
    }

    public static boolean m(int i) {
        return (i & 1073741824) != 0;
    }

    private static void m0(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    private void mm() {
        om omVar = this.onn;
        if (omVar == null || omVar.o.length != o0m) {
            this.onn = new om(o0m);
        } else {
            omVar.o(4, 0L);
        }
        this.onn.o(0, o(0));
    }

    private float mn(String str) {
        return getFloat(str, 0.0f);
    }

    private synchronized boolean mo(String str) {
        return getBoolean(str, false);
    }

    private long n0(String str) {
        return getLong(str, 0L);
    }

    private String nm(String str) {
        return getString(str, "");
    }

    private byte[] nn(String str) {
        return m(str, mno);
    }

    private double no(String str) {
        return o(str, AudioStats.AUDIO_AMPLITUDE_NONE);
    }

    public static long o(long j, int i) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    private synchronized Set<String> o00(String str) {
        return (Set) o0(str);
    }

    public /* synthetic */ void o0o(String str) {
        if (this.mm0.o(str)) {
            return;
        }
        n0.n(new File(this.oom + this.oon, str));
    }

    private static void om(int i) {
        if (i > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    private static int oo(int i) {
        return i & (-1073741825);
    }

    @Override // android.content.SharedPreferences
    public synchronized boolean contains(String str) {
        return this.ono.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    @Override // android.content.SharedPreferences
    public synchronized Map<String, Object> getAll() {
        Object objValueOf;
        int size = this.ono.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, m.AbstractC0544m> entry : this.ono.entrySet()) {
            String key = entry.getKey();
            m.AbstractC0544m value = entry.getValue();
            switch (value.o()) {
                case 1:
                    objValueOf = Boolean.valueOf(((m.n) value).m);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((m.om) value).m);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((m.oo) value).m);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((m.on) value).m);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((m.o0) value).m);
                    break;
                case 6:
                    m.mo moVar = (m.mo) value;
                    if (moVar.om) {
                        objValueOf = o(moVar, this.omm);
                        break;
                    } else {
                        objValueOf = moVar.n;
                        break;
                    }
                case 7:
                    m.o oVar = (m.o) value;
                    if (oVar.om) {
                        objValueOf = o(oVar, this.omm);
                        break;
                    } else {
                        objValueOf = oVar.n;
                        break;
                    }
                case 8:
                    m.m0 m0Var = (m.m0) value;
                    if (m0Var.om) {
                        objValueOf = o(m0Var, this.omm);
                        break;
                    } else {
                        objValueOf = ((m.m0) value).n;
                        break;
                    }
                default:
                    objValueOf = null;
                    break;
            }
            if (objValueOf != null) {
                map.put(key, objValueOf);
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public synchronized boolean getBoolean(String str, boolean z) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 1) {
            return ((m.n) abstractC0544m).m;
        }
        return z;
    }

    @Override // android.content.SharedPreferences
    public synchronized float getFloat(String str, float f) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 3) {
            return ((m.oo) abstractC0544m).m;
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public synchronized int getInt(String str, int i) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 2) {
            return ((m.om) abstractC0544m).m;
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public synchronized long getLong(String str, long j) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 4) {
            return ((m.on) abstractC0544m).m;
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public synchronized String getString(String str, String str2) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 6) {
            m.mo moVar = (m.mo) abstractC0544m;
            if (!moVar.om) {
                return (String) moVar.n;
            }
            Object objO = this.mon.o(str);
            if (objO instanceof String) {
                return (String) objO;
            }
            String strO = o(moVar, this.omm);
            if (strO != null && !strO.isEmpty()) {
                this.mon.o(str, strO);
                return strO;
            }
            remove(str);
            return str2;
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> setO00 = o00(str);
        return setO00 != null ? setO00 : set;
    }

    public abstract void m0();

    public abstract void mo();

    public final void n(int i) {
        ArrayList<C0545o> arrayList = this.mmn;
        Collections.sort(arrayList);
        C0545o c0545o = arrayList.get(0);
        int size = arrayList.size();
        boolean z = true;
        int i2 = 0;
        for (int i3 = 1; i3 < size; i3++) {
            C0545o c0545o2 = arrayList.get(i3);
            if (c0545o2.o == c0545o.m) {
                c0545o.m = c0545o2.m;
            } else {
                i2++;
                if (i2 != i3) {
                    arrayList.set(i2, c0545o2);
                }
                c0545o = c0545o2;
            }
        }
        int i4 = i2 + 1;
        if (size > i4) {
            arrayList.subList(i4, size).clear();
        }
        C0545o c0545o3 = this.mmn.get(0);
        int i5 = c0545o3.o;
        int i6 = this.omn;
        int i7 = i6 - this.mmm;
        int i8 = i7 - 12;
        int i9 = i7 - i5;
        int i10 = i6 - i5;
        boolean z2 = i8 < i10 + i9;
        if (!z2) {
            this.on0 ^= this.onn.m(i5, i10);
        }
        int size2 = this.mmn.size();
        int i11 = size2 - 1;
        int i12 = this.omn - this.mmn.get(i11).m;
        int i13 = i12 > 0 ? size2 : i11;
        int[] iArr = new int[i13];
        int[] iArr2 = new int[i13];
        int i14 = c0545o3.o;
        int i15 = c0545o3.m;
        int i16 = 1;
        while (i16 < size2) {
            boolean z3 = z;
            C0545o c0545o4 = this.mmn.get(i16);
            int i17 = i16;
            int i18 = c0545o4.o - i15;
            int i19 = size2;
            byte[] bArr = this.onn.o;
            System.arraycopy(bArr, i15, bArr, i14, i18);
            int i20 = i17 - 1;
            iArr[i20] = i15;
            iArr2[i20] = i15 - i14;
            i14 += i18;
            i15 = c0545o4.m;
            i16 = i17 + 1;
            z = z3;
            size2 = i19;
        }
        if (i12 > 0) {
            byte[] bArr2 = this.onn.o;
            System.arraycopy(bArr2, i15, bArr2, i14, i12);
            iArr[i11] = i15;
            iArr2[i11] = i15 - i14;
        }
        oo();
        if (z2) {
            this.on0 = this.onn.m(12, i8);
        } else {
            this.on0 ^= this.onn.m(i5, i9);
        }
        this.omn = i7;
        o(i5, i, i9);
        for (m.AbstractC0544m abstractC0544m : this.ono.values()) {
            int i21 = abstractC0544m.o;
            if (i21 > i5) {
                int i22 = i13 - 1;
                int i23 = 0;
                while (true) {
                    if (i23 > i22) {
                        break;
                    }
                    int i24 = (i23 + i22) >>> 1;
                    int i25 = iArr[i24];
                    if (i25 >= i21) {
                        if (i25 <= i21) {
                            i22 = i24;
                            break;
                        }
                        i22 = i24 - 1;
                    } else {
                        i23 = i24 + 1;
                    }
                }
                int i26 = iArr2[i22];
                abstractC0544m.o -= i26;
                if (abstractC0544m.o() >= 6) {
                    ((m.mm) abstractC0544m).o0 -= i26;
                }
            }
        }
        n(m0);
    }

    public abstract void o(byte b, int i);

    public abstract void o(int i, int i2, int i3);

    public abstract void o(int i, long j, int i2);

    public abstract void o(long j, long j2, int i);

    public abstract void o(on onVar);

    public void o0() {
        this.omn = 12;
        this.on0 = 0L;
        this.ono.clear();
        this.mon.o();
        this.mom.o();
        oo();
    }

    public abstract void o0(int i);

    public abstract void om(String str);

    public void on() {
    }

    public abstract void on(String str);

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putBoolean(String str, boolean z) {
        try {
            if (this.mo0) {
                return this;
            }
            m0(str);
            on();
            m.AbstractC0544m abstractC0544m = this.ono.get(str);
            if (abstractC0544m != null && abstractC0544m.o() != 1) {
                remove(str);
                abstractC0544m = null;
            }
            m.n nVar = (m.n) abstractC0544m;
            if (nVar == null) {
                if (!o(str, (byte) 1)) {
                    return this;
                }
                om omVar = this.onn;
                int i = omVar.m;
                omVar.o(z ? (byte) 1 : (byte) 0);
                mo();
                this.ono.put(str, new m.n(i, z));
                om(str);
            } else if (nVar.m != z) {
                nVar.m = z;
                o(z ? (byte) 1 : (byte) 0, nVar.o);
                om(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putFloat(String str, float f) {
        try {
            if (this.mo0) {
                return this;
            }
            m0(str);
            on();
            m.AbstractC0544m abstractC0544m = this.ono.get(str);
            if (abstractC0544m != null && abstractC0544m.o() != 3) {
                remove(str);
                abstractC0544m = null;
            }
            m.oo ooVar = (m.oo) abstractC0544m;
            if (ooVar == null) {
                if (!o(str, (byte) 3)) {
                    return this;
                }
                om omVar = this.onn;
                int i = omVar.m;
                omVar.m(o(f));
                mo();
                this.ono.put(str, new m.oo(i, f));
                om(str);
            } else if (ooVar.m != f) {
                ooVar.m = f;
                o(o(f), (this.onn.o(ooVar.o) ^ r1) & 4294967295L, ooVar.o);
                om(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putInt(String str, int i) {
        try {
            if (this.mo0) {
                return this;
            }
            m0(str);
            on();
            m.AbstractC0544m abstractC0544m = this.ono.get(str);
            if (abstractC0544m != null && abstractC0544m.o() != 2) {
                remove(str);
                abstractC0544m = null;
            }
            m.om omVar = (m.om) abstractC0544m;
            if (omVar == null) {
                if (!o(str, (byte) 2)) {
                    return this;
                }
                om omVar2 = this.onn;
                int i2 = omVar2.m;
                com.thinkup.core.common.o0m.o.o.o oVar = this.omm;
                omVar2.m(oVar != null ? oVar.n() : i);
                mo();
                this.ono.put(str, new m.om(i2, i));
                om(str);
            } else if (omVar.m != i) {
                com.thinkup.core.common.o0m.o.o.o oVar2 = this.omm;
                int iN = oVar2 != null ? oVar2.n() : i;
                int iO = this.omm != null ? this.onn.o(omVar.o) : omVar.m;
                omVar.m = i;
                o(iN, (iO ^ iN) & 4294967295L, omVar.o);
                om(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putLong(String str, long j) throws Throwable {
        Throwable th;
        o oVar;
        try {
            try {
                if (this.mo0) {
                    return this;
                }
                m0(str);
                on();
                m.AbstractC0544m abstractC0544m = this.ono.get(str);
                if (abstractC0544m != null) {
                    try {
                        if (abstractC0544m.o() != 4) {
                            remove(str);
                            abstractC0544m = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                m.on onVar = (m.on) abstractC0544m;
                if (onVar != null) {
                    if (onVar.m != j) {
                        com.thinkup.core.common.o0m.o.o.o oVar2 = this.omm;
                        long jOo = oVar2 != null ? oVar2.oo() : j;
                        long jN = (this.omm != null ? this.onn.n(onVar.o) : onVar.m) ^ jOo;
                        onVar.m = j;
                        oVar = this;
                        oVar.o(jOo, jN, onVar.o);
                        om(str);
                    }
                    return oVar;
                }
                if (!o(str, (byte) 4)) {
                    return this;
                }
                om omVar = this.onn;
                int i = omVar.m;
                com.thinkup.core.common.o0m.o.o.o oVar3 = this.omm;
                omVar.o(oVar3 != null ? oVar3.oo() : j);
                mo();
                this.ono.put(str, new m.on(i, j));
                om(str);
                oVar = this;
                return oVar;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putString(String str, String str2) {
        try {
            if (this.mo0) {
                return this;
            }
            m0(str);
            if (str2 == null) {
                remove(str);
            } else {
                m.AbstractC0544m abstractC0544m = this.ono.get(str);
                m.AbstractC0544m abstractC0544m2 = abstractC0544m;
                if (abstractC0544m != null) {
                    byte bO = abstractC0544m.o();
                    abstractC0544m2 = abstractC0544m;
                    if (bO != 6) {
                        remove(str);
                        abstractC0544m2 = null;
                    }
                }
                m.mo moVar = (m.mo) abstractC0544m2;
                if (moVar != null && !moVar.om && str2.equals(moVar.n)) {
                    return this;
                }
                on();
                if (this.omm != null || str2.length() * 3 >= this.o0o) {
                    byte[] bytes = str2.isEmpty() ? mno : str2.getBytes(StandardCharsets.UTF_8);
                    com.thinkup.core.common.o0m.o.o.o oVar = this.omm;
                    if (oVar != null) {
                        bytes = oVar.o();
                    }
                    byte[] bArr = bytes;
                    if (bArr == null) {
                        o(new Exception(om));
                        return this;
                    }
                    o(str, str2, bArr, moVar, (byte) 6);
                } else {
                    int iM = om.m(str2);
                    if (moVar == null) {
                        int iM2 = om.m(str);
                        om(iM2);
                        int i = iM2 + 4;
                        this.m0o = i + iM;
                        mn();
                        this.onn.o((byte) 6);
                        o(str, iM2);
                        m(str2, iM);
                        HashMap<String, m.AbstractC0544m> map = this.ono;
                        int i2 = this.m00;
                        map.put(str, new m.mo(i2, i + i2, str2, iM, false));
                        mo();
                    } else {
                        int i3 = moVar.o;
                        int i4 = i3 - moVar.o0;
                        int i5 = moVar.oo;
                        boolean z = false;
                        if (i5 == iM) {
                            this.on0 = this.onn.m(i3, i5) ^ this.on0;
                            if (iM == str2.length()) {
                                str2.getBytes(0, iM, this.onn.o, moVar.o);
                            } else {
                                om omVar = this.onn;
                                omVar.m = moVar.o;
                                omVar.o(str2);
                            }
                            this.m00 = moVar.o;
                            this.m0o = iM;
                        } else {
                            this.m0o = i4 + iM;
                            mn();
                            this.onn.o((byte) 6);
                            int i6 = i4 - 3;
                            om omVar2 = this.onn;
                            byte[] bArr2 = omVar2.o;
                            System.arraycopy(bArr2, moVar.o0 + 1, bArr2, omVar2.m, i6);
                            this.onn.m += i6;
                            m(str2, iM);
                            o((byte) 6, moVar.o0, moVar.o + moVar.oo);
                            str = moVar.om ? (String) moVar.n : null;
                            moVar.om = false;
                            int i7 = this.m00;
                            moVar.o0 = i7;
                            moVar.o = i7 + i4;
                            moVar.oo = iM;
                            z = true;
                        }
                        moVar.n = str2;
                        mo();
                        if (z) {
                            m0();
                        }
                        if (str != null) {
                            on(str);
                        }
                    }
                }
                om(str);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public synchronized SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        try {
            if (this.mo0) {
                return this;
            }
            if (set == null) {
                remove(str);
            } else {
                o(str, (String) set, (com.thinkup.core.common.o0m.o.o.m<String>) mn.o);
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences
    public synchronized void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener == null) {
            return;
        }
        if (!this.mn0.contains(onSharedPreferenceChangeListener)) {
            this.mn0.add(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences
    public synchronized void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.mn0.remove(onSharedPreferenceChangeListener);
    }

    private void mn() {
        o0(this.m0o);
        int i = this.omn;
        this.m00 = i;
        this.omn = this.m0o + i;
        this.onn.m = i;
    }

    public final void m() {
        try {
            n0.n(new File(this.oom, this.oon + mn));
            n0.n(new File(this.oom, this.oon + ".tmp"));
        } catch (Exception e) {
            o(e);
        }
    }

    public final int o(int i) {
        return this.omm == null ? i : i | 1073741824;
    }

    public final int om() {
        return this.omn <= 16384 ? 8192 : 16384;
    }

    public final void oo() {
        this.mmm = 0;
        this.mmn.clear();
    }

    public static int o(int i, int i2) {
        if (i2 < 268435456) {
            int i3 = o0m;
            if (i2 <= i3) {
                return i3;
            }
            while (i < i2) {
                i <<= 1;
            }
            return i;
        }
        throw new IllegalStateException("data size out of limit");
    }

    public final synchronized void oo(final String str) {
        if (this.mn0.isEmpty()) {
            return;
        }
        Iterator<SharedPreferences.OnSharedPreferenceChangeListener> it = this.mn0.iterator();
        while (it.hasNext()) {
            final SharedPreferences.OnSharedPreferenceChangeListener next = it.next();
            this.mnm.post(new Runnable() { // from class: com.thinkup.core.common.o0m.o.oOOooşoOOooವş
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15097oOOoooOOoo.o(next, str);
                }
            });
        }
    }

    private void m(int i, int i2) {
        this.mmm += i2 - i;
        this.mmn.add(new C0545o(i, i2));
    }

    private int mm(String str) {
        return getInt(str, 0);
    }

    public final void o() throws Throwable {
        com.thinkup.core.common.o0m.o.o.m mVar;
        com.thinkup.core.common.o0m.o.o.m[] mVarArr = (com.thinkup.core.common.o0m.o.o.m[]) this.om0.values().toArray(new com.thinkup.core.common.o0m.o.o.m[this.om0.size()]);
        String str = "temp_" + this.oon;
        on onVar = new on(this.oom, str, mVarArr, this.omm, 2);
        onVar.n00 = false;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, m.AbstractC0544m> entry : this.ono.entrySet()) {
            String key = entry.getKey();
            m.AbstractC0544m value = entry.getValue();
            if (value instanceof m.mo) {
                m.mo moVar = (m.mo) value;
                if (moVar.om) {
                    arrayList.add((String) moVar.n);
                    String strO = o(moVar, (com.thinkup.core.common.o0m.o.o.o) null);
                    if (strO != null) {
                        onVar.putString(key, strO);
                    }
                } else {
                    onVar.putString(key, (String) moVar.n);
                }
            } else if (value instanceof m.n) {
                onVar.putBoolean(key, ((m.n) value).m);
            } else if (value instanceof m.om) {
                onVar.putInt(key, ((m.om) value).m);
            } else if (value instanceof m.on) {
                onVar.putLong(key, ((m.on) value).m);
            } else if (value instanceof m.oo) {
                onVar.putFloat(key, ((m.oo) value).m);
            } else if (value instanceof m.o0) {
                onVar.m(key, ((m.o0) value).m);
            } else if (value instanceof m.o) {
                m.o oVar = (m.o) value;
                if (oVar.om) {
                    arrayList.add((String) oVar.n);
                    byte[] bArrO = o(oVar, (com.thinkup.core.common.o0m.o.o.o) null);
                    if (bArrO != null) {
                        onVar.o(key, bArrO);
                    }
                } else {
                    onVar.o(key, (byte[]) oVar.n);
                }
            } else if (value instanceof m.m0) {
                m.m0 m0Var = (m.m0) value;
                if (m0Var.om) {
                    arrayList.add((String) m0Var.n);
                    Object objO = o(m0Var, (com.thinkup.core.common.o0m.o.o.o) null);
                    if (objO != null && (mVar = m0Var.m) != null) {
                        onVar.o(key, (String) objO, (com.thinkup.core.common.o0m.o.o.m<String>) mVar);
                    }
                } else {
                    com.thinkup.core.common.o0m.o.o.m mVar2 = m0Var.m;
                    if (mVar2 != null) {
                        onVar.o(key, (String) m0Var.n, (com.thinkup.core.common.o0m.o.o.m<String>) mVar2);
                    }
                }
            }
        }
        onVar.contains("");
        this.onn = onVar.onn;
        this.on0 = onVar.on0;
        this.omn = onVar.omn;
        oo();
        this.ono.clear();
        this.ono.putAll(onVar.ono);
        o(onVar);
        while (onVar.mm0.o()) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
        File file = new File(this.oom, str);
        String str2 = this.oom + this.oon;
        n0.o(file, str2);
        n0.n(file);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            n0.n(new File(str2, (String) it.next()));
        }
        this.m0n = false;
    }

    public final void m(String str) {
        com.thinkup.core.common.o0m.o.o.n nVar = this.omo;
        if (nVar != null) {
            nVar.m(this.oon, new Exception(str));
        }
    }

    public final synchronized <T> T o0(String str) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 8) {
            m.m0 m0Var = (m.m0) abstractC0544m;
            if (m0Var.om) {
                T t = (T) this.mon.o(str);
                if (t != null) {
                    return t;
                }
                T t2 = (T) o(m0Var, this.omm);
                if (t2 == null) {
                    remove(str);
                    return null;
                }
                this.mon.o(str, t2);
                return t2;
            }
            return (T) m0Var.n;
        }
        return null;
    }

    public final void m(Exception exc) {
        com.thinkup.core.common.o0m.o.o.n nVar = this.omo;
        if (nVar != null) {
            nVar.o(this.oon, exc);
        }
    }

    private synchronized byte[] m(String str, byte[] bArr) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 7) {
            m.o oVar = (m.o) abstractC0544m;
            if (oVar.om) {
                Object objO = this.mon.o(str);
                if (objO instanceof byte[]) {
                    return (byte[]) objO;
                }
                byte[] bArrO = o(oVar, this.omm);
                if (bArrO != null && bArrO.length != 0) {
                    this.mon.o(str, bArrO);
                    return bArrO;
                }
                remove(str);
                return bArr;
            }
            return (byte[]) oVar.n;
        }
        return bArr;
    }

    public final synchronized SharedPreferences.Editor m(String str, double d) throws Throwable {
        Throwable th;
        o oVar;
        try {
            try {
                if (this.mo0) {
                    return this;
                }
                m0(str);
                on();
                m.AbstractC0544m abstractC0544m = this.ono.get(str);
                if (abstractC0544m != null) {
                    try {
                        if (abstractC0544m.o() != 5) {
                            remove(str);
                            abstractC0544m = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                m.o0 o0Var = (m.o0) abstractC0544m;
                if (o0Var != null) {
                    if (o0Var.m != d) {
                        long jO = o(d);
                        long jN = jO ^ this.onn.n(o0Var.o);
                        o0Var.m = d;
                        oVar = this;
                        oVar.o(jO, jN, o0Var.o);
                        om(str);
                    }
                    return oVar;
                }
                if (!o(str, (byte) 5)) {
                    return this;
                }
                om omVar = this.onn;
                int i = omVar.m;
                omVar.o(o(d));
                mo();
                this.ono.put(str, new m.o0(i, d));
                om(str);
                oVar = this;
                return oVar;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final void n() {
        o0();
        mm();
    }

    public final void n(String str) {
        com.thinkup.core.common.o0m.o.o.n nVar = this.omo;
        if (nVar != null) {
            nVar.o(this.oon, str);
        }
    }

    private void m(String str, int i) {
        this.onn.o((short) i);
        if (i == str.length()) {
            om omVar = this.onn;
            str.getBytes(0, i, omVar.o, omVar.m);
        } else {
            this.onn.o(str);
        }
    }

    private int m(String str, byte[] bArr, byte b) {
        if (!o(str, b, bArr.length + 2)) {
            return 0;
        }
        this.onn.o((short) bArr.length);
        om omVar = this.onn;
        int i = omVar.m;
        omVar.o(bArr);
        return i;
    }

    public final boolean o(File file) {
        long length = file.length();
        if (length != 0 && length < 268435456) {
            int i = (int) length;
            int iO = o(o0m, i);
            om omVar = this.onn;
            if (omVar != null && omVar.o.length == iO) {
                omVar.m = 0;
            } else {
                omVar = new om(new byte[iO]);
                this.onn = omVar;
            }
            n0.o(file, omVar.o, i);
            int iN = omVar.n();
            if (iN < 0) {
                return false;
            }
            int i2 = (-1073741825) & iN;
            boolean zM = m(iN);
            long jO0 = omVar.o0();
            this.omn = i2 + 12;
            if (i2 >= 0 && i2 <= i - 12 && jO0 == omVar.m(12, i2) && o(zM)) {
                this.on0 = jO0;
                return true;
            }
        }
        return false;
    }

    public final void o(final String str) {
        m0.o().execute(new Runnable() { // from class: com.thinkup.core.common.o0m.o.O000oŠO000o͗Š
            @Override // java.lang.Runnable
            public final void run() {
                this.f15089oOOoooOOoo.o0o(str);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x01cb, code lost:
    
        throw new java.lang.Exception(com.thinkup.core.common.o0m.o.o.m);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(boolean r17) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0m.o.o.o(boolean):boolean");
    }

    private void o(int i, String str, int i2, int i3, com.thinkup.core.common.o0m.o.o.o oVar) throws Exception {
        int length;
        om omVar;
        if (oVar == null) {
            omVar = this.onn;
            length = i;
        } else {
            om omVar2 = this.onn;
            System.arraycopy(omVar2.o, omVar2.m, new byte[i], 0, i);
            byte[] bArrM = oVar.m();
            om omVar3 = new om(bArrM);
            length = bArrM.length;
            omVar = omVar3;
        }
        int iO = omVar.o() & UByte.MAX_VALUE;
        String strO0 = omVar.o0(iO);
        com.thinkup.core.common.o0m.o.o.m mVar = this.om0.get(strO0);
        int i4 = length - (iO + 1);
        if (i4 < 0) {
            throw new Exception(m);
        }
        if (mVar != null) {
            try {
                m.m0 m0Var = new m.m0(i2, i3 + 2, mVar.o(omVar.o, omVar.m, i4), i, false);
                m0Var.m = mVar;
                this.ono.put(str, m0Var);
                return;
            } catch (Exception e) {
                o(e);
                return;
            }
        }
        m("object with tag: " + strO0 + " without encoder");
    }

    private static void o(ArrayList<C0545o> arrayList) {
        Collections.sort(arrayList);
        int i = 0;
        C0545o c0545o = arrayList.get(0);
        int size = arrayList.size();
        for (int i2 = 1; i2 < size; i2++) {
            C0545o c0545o2 = arrayList.get(i2);
            if (c0545o2.o == c0545o.m) {
                c0545o.m = c0545o2.m;
            } else {
                i++;
                if (i != i2) {
                    arrayList.set(i, c0545o2);
                }
                c0545o = c0545o2;
            }
        }
        int i3 = i + 1;
        if (size > i3) {
            arrayList.subList(i3, size).clear();
        }
    }

    private void o(int i, int[] iArr, int[] iArr2) {
        for (m.AbstractC0544m abstractC0544m : this.ono.values()) {
            int i2 = abstractC0544m.o;
            if (i2 > i) {
                int length = iArr.length - 1;
                int i3 = 0;
                while (true) {
                    if (i3 > length) {
                        break;
                    }
                    int i4 = (i3 + length) >>> 1;
                    int i5 = iArr[i4];
                    if (i5 >= i2) {
                        if (i5 <= i2) {
                            length = i4;
                            break;
                        }
                        length = i4 - 1;
                    } else {
                        i3 = i4 + 1;
                    }
                }
                int i6 = iArr2[length];
                abstractC0544m.o -= i6;
                if (abstractC0544m.o() >= 6) {
                    ((m.mm) abstractC0544m).o0 -= i6;
                }
            }
        }
    }

    public final void o(File file, File file2) {
        try {
            if (o(file)) {
                return;
            }
        } catch (IOException e) {
            m(e);
        }
        n();
        try {
            if (o(file2)) {
                return;
            }
        } catch (IOException e2) {
            m(e2);
        }
        n();
    }

    public final void o(Exception exc) {
        com.thinkup.core.common.o0m.o.o.n nVar = this.omo;
        if (nVar != null) {
            nVar.m(this.oon, exc);
        }
    }

    public final synchronized double o(String str, double d) {
        m.AbstractC0544m abstractC0544m = this.ono.get(str);
        if (abstractC0544m != null && abstractC0544m.o() == 5) {
            return ((m.o0) abstractC0544m).m;
        }
        return d;
    }

    private String o(m.mo moVar, com.thinkup.core.common.o0m.o.o.o oVar) {
        String str = (String) moVar.n;
        byte[] bArrM = (byte[]) this.mom.o(str);
        if (bArrM == null) {
            try {
                bArrM = n0.m(new File(this.oom + this.oon, str));
            } catch (Exception e) {
                o(e);
            }
        }
        if (bArrM != null) {
            if (oVar != null) {
                bArrM = oVar.m();
            }
            if (bArrM != null) {
                return new String(bArrM, StandardCharsets.UTF_8);
            }
            return null;
        }
        return null;
    }

    private byte[] o(m.o oVar, com.thinkup.core.common.o0m.o.o.o oVar2) {
        String str = (String) oVar.n;
        byte[] bArrM = (byte[]) this.mom.o(str);
        if (bArrM == null) {
            try {
                bArrM = n0.m(new File(this.oom + this.oon, str));
            } catch (Exception e) {
                o(e);
                return null;
            }
        }
        if (bArrM != null) {
            return oVar2 != null ? oVar2.m() : bArrM;
        }
        return null;
    }

    private Object o(m.m0 m0Var, com.thinkup.core.common.o0m.o.o.o oVar) {
        String str = (String) m0Var.n;
        byte[] bArrM = (byte[]) this.mom.o(str);
        if (bArrM == null) {
            try {
                bArrM = n0.m(new File(this.oom + this.oon, str));
            } catch (Exception e) {
                o(e);
                return null;
            }
        }
        if (bArrM != null) {
            if (oVar != null) {
                bArrM = oVar.m();
            }
            int i = bArrM[0] & UByte.MAX_VALUE;
            String strO = this.onn.o(bArrM, 1, i);
            com.thinkup.core.common.o0m.o.o.m mVar = this.om0.get(strO);
            if (mVar != null) {
                m0Var.m = mVar;
                int i2 = i + 1;
                return mVar.o(bArrM, i2, bArrM.length - i2);
            }
            m(new Exception("No encoder for tag:".concat(String.valueOf(strO))));
            return null;
        }
        m(new Exception("Read object data failed"));
        return null;
    }

    private void o(String str, String str2, m.mo moVar) {
        int iM = om.m(str2);
        if (moVar == null) {
            int iM2 = om.m(str);
            om(iM2);
            int i = iM2 + 4;
            this.m0o = i + iM;
            mn();
            this.onn.o((byte) 6);
            o(str, iM2);
            m(str2, iM);
            HashMap<String, m.AbstractC0544m> map = this.ono;
            int i2 = this.m00;
            map.put(str, new m.mo(i2, i + i2, str2, iM, false));
            mo();
            return;
        }
        int i3 = moVar.o;
        int i4 = i3 - moVar.o0;
        int i5 = moVar.oo;
        boolean z = false;
        if (i5 == iM) {
            this.on0 = this.onn.m(i3, i5) ^ this.on0;
            if (iM == str2.length()) {
                str2.getBytes(0, iM, this.onn.o, moVar.o);
            } else {
                om omVar = this.onn;
                omVar.m = moVar.o;
                omVar.o(str2);
            }
            this.m00 = moVar.o;
            this.m0o = iM;
        } else {
            this.m0o = i4 + iM;
            mn();
            this.onn.o((byte) 6);
            int i6 = i4 - 3;
            om omVar2 = this.onn;
            byte[] bArr = omVar2.o;
            System.arraycopy(bArr, moVar.o0 + 1, bArr, omVar2.m, i6);
            this.onn.m += i6;
            m(str2, iM);
            o((byte) 6, moVar.o0, moVar.o + moVar.oo);
            str = moVar.om ? (String) moVar.n : null;
            moVar.om = false;
            int i7 = this.m00;
            moVar.o0 = i7;
            moVar.o = i7 + i4;
            moVar.oo = iM;
            z = true;
        }
        moVar.n = str2;
        mo();
        if (z) {
            m0();
        }
        if (str != null) {
            on(str);
        }
    }

    public final synchronized SharedPreferences.Editor o(String str, byte[] bArr) throws Throwable {
        Throwable th;
        o oVar;
        try {
            try {
                if (this.mo0) {
                    return this;
                }
                m0(str);
                try {
                    if (bArr == null) {
                        remove(str);
                        oVar = this;
                    } else {
                        on();
                        m.AbstractC0544m abstractC0544m = this.ono.get(str);
                        m.AbstractC0544m abstractC0544m2 = abstractC0544m;
                        if (abstractC0544m != null) {
                            byte bO = abstractC0544m.o();
                            abstractC0544m2 = abstractC0544m;
                            if (bO != 7) {
                                remove(str);
                                abstractC0544m2 = null;
                            }
                        }
                        m.o oVar2 = (m.o) abstractC0544m2;
                        com.thinkup.core.common.o0m.o.o.o oVar3 = this.omm;
                        byte[] bArrO = oVar3 != null ? oVar3.o() : bArr;
                        if (bArrO == null) {
                            o(new Exception(om));
                            return this;
                        }
                        oVar = this;
                        oVar.o(str, bArr, bArrO, oVar2, (byte) 7);
                        om(str);
                    }
                    return oVar;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final synchronized <T> SharedPreferences.Editor o(String str, T t, com.thinkup.core.common.o0m.o.o.m<T> mVar) throws Throwable {
        Throwable th;
        byte[] bArrO;
        try {
            try {
                if (this.mo0) {
                    return this;
                }
                m0(str);
                if (mVar != null) {
                    String strO = mVar.o();
                    if (!strO.isEmpty() && strO.length() <= 50) {
                        if (!this.om0.containsKey(strO)) {
                            throw new IllegalArgumentException("Encoder hasn't been registered");
                        }
                        try {
                            if (t == null) {
                                remove(str);
                                return this;
                            }
                            m.AbstractC0544m abstractC0544m = null;
                            try {
                                bArrO = mVar.o(t);
                            } catch (Exception e) {
                                o(e);
                                bArrO = null;
                            }
                            if (bArrO == null) {
                                remove(str);
                                return this;
                            }
                            on();
                            m.AbstractC0544m abstractC0544m2 = this.ono.get(str);
                            if (abstractC0544m2 == null || abstractC0544m2.o() == 8) {
                                abstractC0544m = abstractC0544m2;
                            } else {
                                remove(str);
                            }
                            m.m0 m0Var = (m.m0) abstractC0544m;
                            int iM = om.m(strO);
                            om omVar = new om(iM + 1 + bArrO.length);
                            omVar.o((byte) iM);
                            omVar.o(strO);
                            omVar.o(bArrO);
                            byte[] bArrO2 = omVar.o;
                            com.thinkup.core.common.o0m.o.o.o oVar = this.omm;
                            if (oVar != null) {
                                bArrO2 = oVar.o();
                            }
                            byte[] bArr = bArrO2;
                            if (bArr == null) {
                                return this;
                            }
                            o(str, t, bArr, m0Var, (byte) 8);
                            om(str);
                            return this;
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                    throw new IllegalArgumentException("Invalid encoder tag:".concat(strO));
                }
                throw new IllegalArgumentException("Encoder is null");
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public /* synthetic */ void o(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener, String str) {
        onSharedPreferenceChangeListener.onSharedPreferenceChanged(this, str);
    }

    public synchronized void o(Map<String, Object> map, Map<Class, com.thinkup.core.common.o0m.o.o.m> map2) {
        try {
            if (this.mo0) {
                return;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        m(key, ((Double) value).doubleValue());
                    } else if (value instanceof byte[]) {
                        o(key, (byte[]) value);
                    } else {
                        if (value instanceof Set) {
                            Set<String> set = (Set) value;
                            if (set.isEmpty() || (set.iterator().next() instanceof String)) {
                                putStringSet(key, set);
                            }
                        }
                        if (map2 != null) {
                            com.thinkup.core.common.o0m.o.o.m mVar = map2.get(value.getClass());
                            if (mVar != null) {
                                o(key, (String) value, (com.thinkup.core.common.o0m.o.o.m<String>) mVar);
                            } else {
                                m(new Exception("missing encoder for type:" + value.getClass()));
                            }
                        } else {
                            m(new Exception("missing encoders"));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void o(Map<String, Object> map) {
        o(map, (Map<Class, com.thinkup.core.common.o0m.o.o.m>) null);
    }

    private void o(String str, Object obj, Map<Class, com.thinkup.core.common.o0m.o.o.m> map) throws Throwable {
        if (obj instanceof Set) {
            Set<String> set = (Set) obj;
            if (set.isEmpty() || (set.iterator().next() instanceof String)) {
                putStringSet(str, set);
                return;
            }
        }
        if (map != null) {
            com.thinkup.core.common.o0m.o.o.m mVar = map.get(obj.getClass());
            if (mVar != null) {
                o(str, (String) obj, (com.thinkup.core.common.o0m.o.o.m<String>) mVar);
                return;
            }
            m(new Exception("missing encoder for type:" + obj.getClass()));
            return;
        }
        m(new Exception("missing encoders"));
    }

    private boolean o(String str, byte b) {
        return o(str, b, nn[b]);
    }

    private boolean o(String str, byte b, int i) {
        com.thinkup.core.common.o0m.o.o.o oVar = this.omm;
        if (oVar != null) {
            str.getBytes(StandardCharsets.UTF_8);
            byte[] bArrO = oVar.o();
            if (bArrO == null) {
                o(new Exception(om));
                return false;
            }
            int length = bArrO.length;
            o(length, i, b);
            this.onn.o((byte) length);
            om omVar = this.onn;
            System.arraycopy(bArrO, 0, omVar.o, omVar.m, length);
            this.onn.m += length;
            return true;
        }
        int iM = om.m(str);
        o(iM, i, b);
        o(str, iM);
        return true;
    }

    private void o(int i, int i2, byte b) {
        om(i);
        this.m0o = i + 2 + i2;
        mn();
        this.onn.o(b);
    }

    private void o(String str, int i) {
        this.onn.o((byte) i);
        if (i == str.length()) {
            om omVar = this.onn;
            str.getBytes(0, i, omVar.o, omVar.m);
            this.onn.m += i;
            return;
        }
        this.onn.o(str);
    }

    public void o(byte b, int i, int i2) {
        m(i, i2);
        byte[] bArr = this.onn.o;
        this.on0 = (((bArr[i] ^ r9) & 255) << ((i & 7) << 3)) ^ this.on0;
        bArr[i] = (byte) (b | (-128));
    }

    public void o(int i, byte[] bArr) {
        int length = bArr.length;
        this.on0 ^= this.onn.m(i, length);
        om omVar = this.onn;
        omVar.m = i;
        omVar.o(bArr);
        this.on0 = this.onn.m(i, length) ^ this.on0;
    }

    private int o(float f) {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        com.thinkup.core.common.o0m.o.o.o oVar = this.omm;
        return oVar != null ? oVar.n() : iFloatToRawIntBits;
    }

    private long o(double d) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        com.thinkup.core.common.o0m.o.o.o oVar = this.omm;
        return oVar != null ? oVar.oo() : jDoubleToRawLongBits;
    }

    private void o(String str, Object obj, byte[] bArr, m.mm mmVar, byte b) {
        if (mmVar == null) {
            o(str, obj, bArr, b);
        } else if (!mmVar.om && mmVar.oo == bArr.length) {
            o(mmVar.o, bArr);
            mmVar.n = obj;
        } else {
            o(str, obj, bArr, mmVar);
        }
    }

    private void o(String str, Object obj, byte[] bArr, byte b) {
        int length;
        m.AbstractC0544m m0Var;
        int iO = o(str, bArr, b);
        if (iO > 0) {
            boolean z = this.moo != null;
            if (z) {
                this.mon.o(str, obj);
                obj = this.moo;
                this.moo = null;
                length = 32;
            } else {
                length = bArr.length;
            }
            Object obj2 = obj;
            int i = length;
            if (b == 6) {
                m0Var = new m.mo(this.m00, iO, (String) obj2, i, z);
            } else if (b == 7) {
                m0Var = new m.o(this.m00, iO, obj2, i, z);
            } else {
                m0Var = new m.m0(this.m00, iO, obj2, i, z);
            }
            this.ono.put(str, m0Var);
            mo();
        }
    }

    private void o(String str, Object obj, byte[] bArr, m.mm mmVar) {
        int iO = o(str, bArr, mmVar.o());
        if (iO > 0) {
            String str2 = mmVar.om ? (String) mmVar.n : null;
            o(mmVar.o(), mmVar.o0, mmVar.o + mmVar.oo);
            boolean z = this.moo != null;
            mmVar.o0 = this.m00;
            mmVar.o = iO;
            mmVar.om = z;
            if (z) {
                this.mon.o(str, obj);
                mmVar.n = this.moo;
                mmVar.oo = 32;
                this.moo = null;
            } else {
                mmVar.n = obj;
                mmVar.oo = bArr.length;
            }
            mo();
            m0();
            if (str2 != null) {
                on(str2);
            }
        }
    }

    private int o(final String str, final byte[] bArr, byte b) {
        this.moo = null;
        if (bArr.length < this.o0o) {
            return m(str, bArr, b);
        }
        n("Large value, key: " + str + ", size: " + bArr.length);
        final String strO = n0.o();
        byte[] bArr2 = new byte[32];
        strO.getBytes(0, 32, bArr2, 0);
        int iM = m(str, bArr2, (byte) (b | n.m));
        if (iM > 0) {
            this.mom.o(strO, bArr);
            this.mm0.o(strO, new oo.o() { // from class: com.thinkup.core.common.o0m.o.O00ooťO00ooӂť
                @Override // com.thinkup.core.common.o0m.o.oo.o
                public final void execute(AtomicBoolean atomicBoolean) {
                    this.f15092oOooOoOooO.o(strO, bArr, str, atomicBoolean);
                }
            });
            this.moo = strO;
        }
        return iM;
    }

    public /* synthetic */ void o(String str, byte[] bArr, String str2, AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            return;
        }
        if (n0.o(new File(this.oom + this.oon, str), bArr, atomicBoolean)) {
            return;
        }
        n("Write large value with key:" + str2 + " failed");
    }
}
