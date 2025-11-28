package com.google.android.exoplayer2.upstream.cache;

import android.database.SQLException;
import android.os.ConditionVariable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;
import p121Oo0oOo0o.C1218O0OooO0Ooo;
import p121Oo0oOo0o.C1220O0o0oO0o0o;
import p121Oo0oOo0o.C1221oOooOoOooO;
import p121Oo0oOo0o.C1222oOooooOooo;
import p121Oo0oOo0o.O000oO000o;
import p121Oo0oOo0o.O0O0oO0O0o;
import p121Oo0oOo0o.O0OOoO0OOo;
import p121Oo0oOo0o.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.upstream.cache.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO implements Cache {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final HashSet f11915O0o0OO0o0O = new HashSet();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final HashMap f11916O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Random f11917O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f11918O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f11919O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f11920O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f11921O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Cache.CacheException f11922O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C1222oOooooOooo f11923oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0OOoO0OOo f11924oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final File f11925oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC4961oOooooOooo f11926oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.upstream.cache.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends Thread {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ ConditionVariable f11928oOOoooOOoo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f11928oOOoooOOoo = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (oOoOoOoO.this) {
                this.f11928oOOoooOOoo.open();
                oOoOoOoO.this.m10075O0o0OO0o0O();
                oOoOoOoO.this.f11926oOooooOooo.onCacheInitialized();
            }
        }
    }

    public oOoOoOoO(File file, InterfaceC4961oOooooOooo interfaceC4961oOooooOooo, p034O0oOO0oO.oOooOoOooO oooooooooo) {
        this(file, interfaceC4961oOooooOooo, oooooooooo, null, false, false);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m10065O0OOoO0OOo(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static long m10066O0Oo0O0Oo0(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static long m10067O0oO0O0oO0(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m10069O0oooO0ooo(name);
                } catch (NumberFormatException unused) {
                    AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static synchronized boolean m10068O0oOOO0oOO(File file) {
        return f11915O0o0OO0o0O.add(file.getAbsoluteFile());
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static long m10069O0oooO0ooo(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m10071O00ooO00oo(C1220O0o0oO0o0o c1220O0o0oO0o0o) {
        this.f11924oOoOoOoO.m2718O0o0oO0o0o(c1220O0o0oO0o0o.f3334oOOoooOOoo).m2700oOooOoOooO(c1220O0o0oO0o0o);
        this.f11920O0Oo0O0Oo0 += c1220O0o0oO0o0o.f3330O00ooO00oo;
        m10077O0oOoO0oOo(c1220O0o0oO0o0o);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public synchronized void m10072O0O0oO0O0o() {
        Cache.CacheException cacheException = this.f11922O0o00O0o00;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized NavigableSet m10073O0OooO0Ooo(String str) {
        O0O0oO0O0o o0O0oO0O0oM2714O0O0oO0O0o;
        try {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
            o0O0oO0O0oM2714O0O0oO0O0o = this.f11924oOoOoOoO.m2714O0O0oO0O0o(str);
        } catch (Throwable th) {
            throw th;
        }
        return (o0O0oO0O0oM2714O0O0oO0O0o == null || o0O0oO0O0oM2714O0O0oO0O0o.m2691O0O0oO0O0o()) ? new TreeSet() : new TreeSet((Collection) o0O0oO0O0oM2714O0O0oO0O0o.m2690O00ooO00oo());
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final C1220O0o0oO0o0o m10074O0o00O0o00(String str, long j, long j2) {
        C1220O0o0oO0o0o c1220O0o0oO0o0oM2689O000oO000o;
        O0O0oO0O0o o0O0oO0O0oM2714O0O0oO0O0o = this.f11924oOoOoOoO.m2714O0O0oO0O0o(str);
        if (o0O0oO0O0oM2714O0O0oO0O0o == null) {
            return C1220O0o0oO0o0o.m2758O0O0oO0O0o(str, j, j2);
        }
        while (true) {
            c1220O0o0oO0o0oM2689O000oO000o = o0O0oO0O0oM2714O0O0oO0O0o.m2689O000oO000o(j, j2);
            if (!c1220O0o0oO0o0oM2689O000oO000o.f3331O0O0oO0O0o || c1220O0o0oO0o0oM2689O000oO000o.f3332O0OOoO0OOo.length() == c1220O0o0oO0o0oM2689O000oO000o.f3330O00ooO00oo) {
                break;
            }
            m10081OOo0OOo0();
        }
        return c1220O0o0oO0o0oM2689O000oO000o;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m10075O0o0OO0o0O() {
        if (!this.f11925oOooOoOooO.exists()) {
            try {
                m10065O0OOoO0OOo(this.f11925oOooOoOooO);
            } catch (Cache.CacheException e) {
                this.f11922O0o00O0o00 = e;
                return;
            }
        }
        File[] fileArrListFiles = this.f11925oOooOoOooO.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f11925oOooOoOooO;
            AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("SimpleCache", str);
            this.f11922O0o00O0o00 = new Cache.CacheException(str);
            return;
        }
        long jM10067O0oO0O0oO0 = m10067O0oO0O0oO0(fileArrListFiles);
        this.f11919O0OOoO0OOo = jM10067O0oO0O0oO0;
        if (jM10067O0oO0O0oO0 == -1) {
            try {
                this.f11919O0OOoO0OOo = m10066O0Oo0O0Oo0(this.f11925oOooOoOooO);
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + this.f11925oOooOoOooO;
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("SimpleCache", str2, e2);
                this.f11922O0o00O0o00 = new Cache.CacheException(str2, e2);
                return;
            }
        }
        try {
            this.f11924oOoOoOoO.m2719O0oO0O0oO0(this.f11919O0OOoO0OOo);
            C1222oOooooOooo c1222oOooooOooo = this.f11923oOOoooOOoo;
            if (c1222oOooooOooo != null) {
                c1222oOooooOooo.m2767O000oO000o(this.f11919O0OOoO0OOo);
                Map mapM2772oOooooOooo = this.f11923oOOoooOOoo.m2772oOooooOooo();
                m10076O0o0oO0o0o(this.f11925oOooOoOooO, true, fileArrListFiles, mapM2772oOooooOooo);
                this.f11923oOOoooOOoo.m2769O0O0oO0O0o(mapM2772oOooooOooo.keySet());
            } else {
                m10076O0o0oO0o0o(this.f11925oOooOoOooO, true, fileArrListFiles, null);
            }
            this.f11924oOoOoOoO.m2722O0ooO0oo();
            try {
                this.f11924oOoOoOoO.m2721O0oooO0ooo();
            } catch (IOException e3) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + this.f11925oOooOoOooO;
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("SimpleCache", str3, e4);
            this.f11922O0o00O0o00 = new Cache.CacheException(str3, e4);
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m10076O0o0oO0o0o(File file, boolean z, File[] fileArr, Map map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                m10076O0o0oO0o0o(file2, false, file2.listFiles(), map);
            } else if (!z || (!O0OOoO0OOo.m2706O0oOOO0oOO(name) && !name.endsWith(".uid"))) {
                C1221oOooOoOooO c1221oOooOoOooO = map != null ? (C1221oOooOoOooO) map.remove(name) : null;
                if (c1221oOooOoOooO != null) {
                    j = c1221oOooOoOooO.f3380oOooOoOooO;
                    j2 = c1221oOooOoOooO.f3381oOooooOooo;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                C1220O0o0oO0o0o c1220O0o0oO0o0oM2756O000oO000o = C1220O0o0oO0o0o.m2756O000oO000o(file2, j, j2, this.f11924oOoOoOoO);
                if (c1220O0o0oO0o0oM2756O000oO000o != null) {
                    m10071O00ooO00oo(c1220O0o0oO0o0oM2756O000oO000o);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m10077O0oOoO0oOo(C1220O0o0oO0o0o c1220O0o0oO0o0o) {
        ArrayList arrayList = (ArrayList) this.f11916O000oO000o.get(c1220O0o0oO0o0o.f3334oOOoooOOoo);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.oOooOoOooO) arrayList.get(size)).onSpanAdded(this, c1220O0o0oO0o0o);
            }
        }
        this.f11926oOooooOooo.onSpanAdded(this, c1220O0o0oO0o0o);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m10078O0oo0O0oo0(O000oO000o o000oO000o) {
        ArrayList arrayList = (ArrayList) this.f11916O000oO000o.get(o000oO000o.f3334oOOoooOOoo);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.oOooOoOooO) arrayList.get(size)).onSpanRemoved(this, o000oO000o);
            }
        }
        this.f11926oOooooOooo.onSpanRemoved(this, o000oO000o);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m10079O0ooO0oo(C1220O0o0oO0o0o c1220O0o0oO0o0o, O000oO000o o000oO000o) {
        ArrayList arrayList = (ArrayList) this.f11916O000oO000o.get(c1220O0o0oO0o0o.f3334oOOoooOOoo);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.oOooOoOooO) arrayList.get(size)).onSpanTouched(this, c1220O0o0oO0o0o, o000oO000o);
            }
        }
        this.f11926oOooooOooo.onSpanTouched(this, c1220O0o0oO0o0o, o000oO000o);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m10080OOOoOOOo(O000oO000o o000oO000o) {
        O0O0oO0O0o o0O0oO0O0oM2714O0O0oO0O0o = this.f11924oOoOoOoO.m2714O0O0oO0O0o(o000oO000o.f3334oOOoooOOoo);
        if (o0O0oO0O0oM2714O0O0oO0O0o == null || !o0O0oO0O0oM2714O0O0oO0O0o.m2695O0o00O0o00(o000oO000o)) {
            return;
        }
        this.f11920O0Oo0O0Oo0 -= o000oO000o.f3330O00ooO00oo;
        if (this.f11923oOOoooOOoo != null) {
            String name = o000oO000o.f3332O0OOoO0OOo.getName();
            try {
                this.f11923oOOoooOOoo.m2768O00ooO00oo(name);
            } catch (IOException unused) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f11924oOoOoOoO.m2720O0oOoO0oOo(o0O0oO0O0oM2714O0O0oO0O0o.f3349oOooooOooo);
        m10078O0oo0O0oo0(o000oO000o);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m10081OOo0OOo0() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f11924oOoOoOoO.m2715O0OOoO0OOo().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((O0O0oO0O0o) it.next()).m2690O00ooO00oo().iterator();
            while (it2.hasNext()) {
                O000oO000o o000oO000o = (O000oO000o) it2.next();
                if (o000oO000o.f3332O0OOoO0OOo.length() != o000oO000o.f3330O00ooO00oo) {
                    arrayList.add(o000oO000o);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m10080OOOoOOOo((O000oO000o) arrayList.get(i));
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final C1220O0o0oO0o0o m10082OOoOOOoO(String str, C1220O0o0oO0o0o c1220O0o0oO0o0o) throws SQLException {
        boolean z;
        if (!this.f11918O0O0oO0O0o) {
            return c1220O0o0oO0o0o;
        }
        String name = ((File) AbstractC6466oOooOoOooO.m17693O000oO000o(c1220O0o0oO0o0o.f3332O0OOoO0OOo)).getName();
        long j = c1220O0o0oO0o0o.f3330O00ooO00oo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1222oOooooOooo c1222oOooooOooo = this.f11923oOOoooOOoo;
        if (c1222oOooooOooo != null) {
            try {
                c1222oOooooOooo.m2770O0OOoO0OOo(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        C1220O0o0oO0o0o c1220O0o0oO0o0oM2696O0o0OO0o0O = this.f11924oOoOoOoO.m2714O0O0oO0O0o(str).m2696O0o0OO0o0O(c1220O0o0oO0o0o, jCurrentTimeMillis, z);
        m10079O0ooO0oo(c1220O0o0oO0o0o, c1220O0o0oO0o0oM2696O0o0OO0o0O);
        return c1220O0o0oO0o0oM2696O0o0OO0o0O;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void commitFile(File file, long j) {
        boolean z = true;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            C1220O0o0oO0o0o c1220O0o0oO0o0o = (C1220O0o0oO0o0o) AbstractC6466oOooOoOooO.m17693O000oO000o(C1220O0o0oO0o0o.m2757O00ooO00oo(file, j, this.f11924oOoOoOoO));
            O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11924oOoOoOoO.m2714O0O0oO0O0o(c1220O0o0oO0o0o.f3334oOOoooOOoo));
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(o0O0oO0O0o.m2692O0OOoO0OOo(c1220O0o0oO0o0o.f3329O000oO000o, c1220O0o0oO0o0o.f3330O00ooO00oo));
            long jM2738oOooOoOooO = O0Oo0O0Oo0.m2738oOooOoOooO(o0O0oO0O0o.m2698oOOoooOOoo());
            if (jM2738oOooOoOooO != -1) {
                if (c1220O0o0oO0o0o.f3329O000oO000o + c1220O0o0oO0o0o.f3330O00ooO00oo > jM2738oOooOoOooO) {
                    z = false;
                }
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(z);
            }
            if (this.f11923oOOoooOOoo == null) {
                m10071O00ooO00oo(c1220O0o0oO0o0o);
                this.f11924oOoOoOoO.m2721O0oooO0ooo();
                notifyAll();
                return;
            }
            try {
                this.f11923oOOoooOOoo.m2770O0OOoO0OOo(file.getName(), c1220O0o0oO0o0o.f3330O00ooO00oo, c1220O0o0oO0o0o.f3333O0Oo0O0Oo0);
                m10071O00ooO00oo(c1220O0o0oO0o0o);
                try {
                    this.f11924oOoOoOoO.m2721O0oooO0ooo();
                    notifyAll();
                    return;
                } catch (IOException e) {
                    throw new Cache.CacheException(e);
                }
            } catch (IOException e2) {
                throw new Cache.CacheException(e2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCachedBytes(String str, long j, long j2) {
        long j3;
        long j4 = j2 == -1 ? Long.MAX_VALUE : j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long j6 = j;
        j3 = 0;
        while (j6 < j5) {
            long cachedLength = getCachedLength(str, j6, j5 - j6);
            if (cachedLength > 0) {
                j3 += cachedLength;
            } else {
                cachedLength = -cachedLength;
            }
            j6 += cachedLength;
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCachedLength(String str, long j, long j2) {
        O0O0oO0O0o o0O0oO0O0oM2714O0O0oO0O0o;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        o0O0oO0O0oM2714O0O0oO0O0o = this.f11924oOoOoOoO.m2714O0O0oO0O0o(str);
        return o0O0oO0O0oM2714O0O0oO0O0o != null ? o0O0oO0O0oM2714O0O0oO0O0o.m2699oOoOoOoO(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized O0Oo0O0Oo0 getContentMetadata(String str) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
        return this.f11924oOoOoOoO.m2716O0OooO0Ooo(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: oOoOŞoOoO๓Ş */
    public synchronized void mo10057oOoOoOoO(O000oO000o o000oO000o) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
        O0O0oO0O0o o0O0oO0O0o = (O0O0oO0O0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11924oOoOoOoO.m2714O0O0oO0O0o(o000oO000o.f3334oOOoooOOoo));
        o0O0oO0O0o.m2697O0o0oO0o0o(o000oO000o.f3329O000oO000o);
        this.f11924oOoOoOoO.m2720O0oOoO0oOo(o0O0oO0O0o.f3349oOooooOooo);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: oOooOęoOooOၑę */
    public synchronized void mo10058oOooOoOooO(String str, C1218O0OooO0Ooo c1218O0OooO0Ooo) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
        m10072O0O0oO0O0o();
        this.f11924oOoOoOoO.m2712O000oO000o(str, c1218O0OooO0Ooo);
        try {
            this.f11924oOoOoOoO.m2721O0oooO0ooo();
        } catch (IOException e) {
            throw new Cache.CacheException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* renamed from: oOoooĚoOoooюĚ */
    public synchronized void mo10059oOooooOooo(O000oO000o o000oO000o) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
        m10080OOOoOOOo(o000oO000o);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void removeResource(String str) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
        Iterator it = m10073O0OooO0Ooo(str).iterator();
        while (it.hasNext()) {
            m10080OOOoOOOo((O000oO000o) it.next());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File startFile(String str, long j, long j2) throws Throwable {
        Throwable th;
        try {
            try {
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
                m10072O0O0oO0O0o();
                O0O0oO0O0o o0O0oO0O0oM2714O0O0oO0O0o = this.f11924oOoOoOoO.m2714O0O0oO0O0o(str);
                AbstractC6466oOooOoOooO.m17693O000oO000o(o0O0oO0O0oM2714O0O0oO0O0o);
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(o0O0oO0O0oM2714O0O0oO0O0o.m2692O0OOoO0OOo(j, j2));
                if (!this.f11925oOooOoOooO.exists()) {
                    try {
                        m10065O0OOoO0OOo(this.f11925oOooOoOooO);
                        m10081OOo0OOo0();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f11926oOooooOooo.onStartFile(this, str, j, j2);
                File file = new File(this.f11925oOooOoOooO, Integer.toString(this.f11917O00ooO00oo.nextInt(10)));
                if (!file.exists()) {
                    m10065O0OOoO0OOo(file);
                }
                return C1220O0o0oO0o0o.m2760O0Oo0O0Oo0(file, o0O0oO0O0oM2714O0O0oO0O0o.f3348oOooOoOooO, j, System.currentTimeMillis());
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

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:? -> B:10:0x001e). Please report as a decompilation issue!!! */
    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized O000oO000o startReadWrite(String str, long j, long j2) throws Throwable {
        try {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
            m10072O0O0oO0O0o();
            while (true) {
                O000oO000o o000oO000oStartReadWriteNonBlocking = startReadWriteNonBlocking(str, j, j2);
                long j3 = j2;
                long j4 = j;
                String str2 = str;
                if (o000oO000oStartReadWriteNonBlocking != null) {
                    return o000oO000oStartReadWriteNonBlocking;
                }
                try {
                    wait();
                    str = str2;
                    j = j4;
                    j2 = j3;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized O000oO000o startReadWriteNonBlocking(String str, long j, long j2) throws Throwable {
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11921O0OooO0Ooo);
            m10072O0O0oO0O0o();
            C1220O0o0oO0o0o c1220O0o0oO0o0oM10074O0o00O0o00 = m10074O0o00O0o00(str, j, j2);
            if (c1220O0o0oO0o0oM10074O0o00O0o00.f3331O0O0oO0O0o) {
                return m10082OOoOOOoO(str, c1220O0o0oO0o0oM10074O0o00O0o00);
            }
            if (this.f11924oOoOoOoO.m2718O0o0oO0o0o(str).m2694O0OooO0Ooo(j, c1220O0o0oO0o0oM10074O0o00O0o00.f3330O00ooO00oo)) {
                return c1220O0o0oO0o0oM10074O0o00O0o00;
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public oOoOoOoO(File file, InterfaceC4961oOooooOooo interfaceC4961oOooooOooo, p034O0oOO0oO.oOooOoOooO oooooooooo, byte[] bArr, boolean z, boolean z2) {
        this(file, interfaceC4961oOooooOooo, new O0OOoO0OOo(oooooooooo, file, bArr, z, z2), (oooooooooo == null || z2) ? null : new C1222oOooooOooo(oooooooooo));
    }

    public oOoOoOoO(File file, InterfaceC4961oOooooOooo interfaceC4961oOooooOooo, O0OOoO0OOo o0OOoO0OOo, C1222oOooooOooo c1222oOooooOooo) {
        if (m10068O0oOOO0oOO(file)) {
            this.f11925oOooOoOooO = file;
            this.f11926oOooooOooo = interfaceC4961oOooooOooo;
            this.f11924oOoOoOoO = o0OOoO0OOo;
            this.f11923oOOoooOOoo = c1222oOooooOooo;
            this.f11916O000oO000o = new HashMap();
            this.f11917O00ooO00oo = new Random();
            this.f11918O0O0oO0O0o = interfaceC4961oOooooOooo.requiresCacheSpanTouches();
            this.f11919O0OOoO0OOo = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new oOooOoOooO("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
