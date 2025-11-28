package p108Oo0OoOo0Oo;

import android.os.Build;
import android.os.StrictMode;
import com.kuaishou.weapon.p0.bg;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: Oo0OoƃOo0Oo෦ƃ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public final class oOooOoOooO implements Closeable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final File f2798O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final File f2799O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final File f2800O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int f2801O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f2802O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int f2803O0OooO0Ooo;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public Writer f2805O0o0OO0o0O;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public int f2807O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final File f2811oOOoooOOoo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f2804O0o00O0o00 = 0;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final LinkedHashMap f2806O0o0oO0o0o = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public long f2808O0oOOO0oOO = 0;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final ThreadPoolExecutor f2809O0oOoO0oOo = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1160oOooooOooo(null));

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final Callable f2810O0oo0O0oo0 = new CallableC0029oOooOoOooO();

    /* renamed from: Oo0OoƃOo0Oo෦ƃ.oOooOęoOooOၑę$O000oŠO000o͗Š, reason: invalid class name */
    public final class O000oO000o {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final File[] f2813oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long[] f2814oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f2815oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f2816oOooooOooo;

        public /* synthetic */ O000oO000o(oOooOoOooO oooooooooo, String str, long j, File[] fileArr, long[] jArr, CallableC0029oOooOoOooO callableC0029oOooOoOooO) {
            this(str, j, fileArr, jArr);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public File m2249oOooOoOooO(int i) {
            return this.f2813oOOoooOOoo[i];
        }

        public O000oO000o(String str, long j, File[] fileArr, long[] jArr) {
            this.f2815oOooOoOooO = str;
            this.f2816oOooooOooo = j;
            this.f2813oOOoooOOoo = fileArr;
            this.f2814oOoOoOoO = jArr;
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public final class oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f2817O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public oOoOoOoO f2818O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public long f2819O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public File[] f2821oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public File[] f2822oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f2823oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long[] f2824oOooooOooo;

        public /* synthetic */ oOOoooOOoo(oOooOoOooO oooooooooo, String str, CallableC0029oOooOoOooO callableC0029oOooOoOooO) {
            this(str);
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public File m2259O0OooO0Ooo(int i) {
            return this.f2822oOoOoOoO[i];
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public File m2260O0o00O0o00(int i) {
            return this.f2821oOOoooOOoo[i];
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public String m2261O0o0OO0o0O() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f2824oOooooOooo) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public final IOException m2262O0o0oO0o0o(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public final void m2263O0oO0O0oO0(String[] strArr) throws IOException {
            if (strArr.length != oOooOoOooO.this.f2803O0OooO0Ooo) {
                throw m2262O0o0oO0o0o(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f2824oOooooOooo[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m2262O0o0oO0o0o(strArr);
                }
            }
        }

        public oOOoooOOoo(String str) {
            this.f2823oOooOoOooO = str;
            this.f2824oOooooOooo = new long[oOooOoOooO.this.f2803O0OooO0Ooo];
            this.f2822oOoOoOoO = new File[oOooOoOooO.this.f2803O0OooO0Ooo];
            this.f2821oOOoooOOoo = new File[oOooOoOooO.this.f2803O0OooO0Ooo];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < oOooOoOooO.this.f2803O0OooO0Ooo; i++) {
                sb.append(i);
                this.f2822oOoOoOoO[i] = new File(oOooOoOooO.this.f2811oOOoooOOoo, sb.toString());
                sb.append(bg.k);
                this.f2821oOOoooOOoo[i] = new File(oOooOoOooO.this.f2811oOOoooOOoo, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean f2826oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOOoooOOoo f2827oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean[] f2828oOooooOooo;

        public /* synthetic */ oOoOoOoO(oOooOoOooO oooooooooo, oOOoooOOoo oooooooooo2, CallableC0029oOooOoOooO callableC0029oOooOoOooO) {
            this(oooooooooo2);
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m2266O000oO000o() {
            oOooOoOooO.this.m2237Oo0OoOo0Oo(this, true);
            this.f2826oOoOoOoO = true;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public File m2267O00ooO00oo(int i) {
            File fileM2260O0o00O0o00;
            synchronized (oOooOoOooO.this) {
                try {
                    if (this.f2827oOooOoOooO.f2818O00ooO00oo != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f2827oOooOoOooO.f2817O000oO000o) {
                        this.f2828oOooooOooo[i] = true;
                    }
                    fileM2260O0o00O0o00 = this.f2827oOooOoOooO.m2260O0o00O0o00(i);
                    oOooOoOooO.this.f2811oOOoooOOoo.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileM2260O0o00O0o00;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m2268oOooOoOooO() {
            oOooOoOooO.this.m2237Oo0OoOo0Oo(this, false);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m2269oOooooOooo() {
            if (this.f2826oOoOoOoO) {
                return;
            }
            try {
                m2268oOooOoOooO();
            } catch (IOException unused) {
            }
        }

        public oOoOoOoO(oOOoooOOoo oooooooooo) {
            this.f2827oOooOoOooO = oooooooooo;
            this.f2828oOooooOooo = oooooooooo.f2817O000oO000o ? null : new boolean[oOooOoOooO.this.f2803O0OooO0Ooo];
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class CallableC0029oOooOoOooO implements Callable {
        public CallableC0029oOooOoOooO() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (oOooOoOooO.this) {
                try {
                    if (oOooOoOooO.this.f2805O0o0OO0o0O == null) {
                        return null;
                    }
                    oOooOoOooO.this.m2248o000Oo000O();
                    if (oOooOoOooO.this.m2242Ooo0oOoo0o()) {
                        oOooOoOooO.this.m2244OoooOOoooO();
                        oOooOoOooO.this.f2807O0oO0O0oO0 = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class ThreadFactoryC1160oOooooOooo implements ThreadFactory {
        public ThreadFactoryC1160oOooooOooo() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ ThreadFactoryC1160oOooooOooo(CallableC0029oOooOoOooO callableC0029oOooOoOooO) {
            this();
        }
    }

    public oOooOoOooO(File file, int i, int i2, long j) {
        this.f2811oOOoooOOoo = file;
        this.f2801O0OOoO0OOo = i;
        this.f2798O000oO000o = new File(file, "journal");
        this.f2799O00ooO00oo = new File(file, "journal.tmp");
        this.f2800O0O0oO0O0o = new File(file, "journal.bkp");
        this.f2803O0OooO0Ooo = i2;
        this.f2802O0Oo0O0Oo0 = j;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static void m2229Oo0OOOo0OO(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static void m2230OoO0OOoO0O(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static void m2231Ooo00Ooo00(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static oOooOoOooO m2232OooOoOooOo(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m2233o000o000(file2, file3, false);
            }
        }
        oOooOoOooO oooooooooo = new oOooOoOooO(file, i, i2, j);
        if (oooooooooo.f2798O000oO000o.exists()) {
            try {
                oooooooooo.m2246OoooOooo();
                oooooooooo.m2243Oooo0Oooo0();
                return oooooooooo;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                oooooooooo.m2238Oo0oOOo0oO();
            }
        }
        file.mkdirs();
        oOooOoOooO oooooooooo2 = new oOooOoOooO(file, i, i2, j);
        oooooooooo2.m2244OoooOOoooO();
        return oooooooooo2;
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public static void m2233o000o000(File file, File file2, boolean z) throws IOException {
        if (z) {
            m2230OoO0OOoO0O(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m2236Oo00oOo00o() {
        if (this.f2805O0o0OO0o0O == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final synchronized void m2237Oo0OoOo0Oo(oOoOoOoO oooooooo, boolean z) {
        oOOoooOOoo oooooooooo = oooooooo.f2827oOooOoOooO;
        if (oooooooooo.f2818O00ooO00oo != oooooooo) {
            throw new IllegalStateException();
        }
        if (z && !oooooooooo.f2817O000oO000o) {
            for (int i = 0; i < this.f2803O0OooO0Ooo; i++) {
                if (!oooooooo.f2828oOooooOooo[i]) {
                    oooooooo.m2268oOooOoOooO();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!oooooooooo.m2260O0o00O0o00(i).exists()) {
                    oooooooo.m2268oOooOoOooO();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f2803O0OooO0Ooo; i2++) {
            File fileM2260O0o00O0o00 = oooooooooo.m2260O0o00O0o00(i2);
            if (!z) {
                m2230OoO0OOoO0O(fileM2260O0o00O0o00);
            } else if (fileM2260O0o00O0o00.exists()) {
                File fileM2259O0OooO0Ooo = oooooooooo.m2259O0OooO0Ooo(i2);
                fileM2260O0o00O0o00.renameTo(fileM2259O0OooO0Ooo);
                long j = oooooooooo.f2824oOooooOooo[i2];
                long length = fileM2259O0OooO0Ooo.length();
                oooooooooo.f2824oOooooOooo[i2] = length;
                this.f2804O0o00O0o00 = (this.f2804O0o00O0o00 - j) + length;
            }
        }
        this.f2807O0oO0O0oO0++;
        oooooooooo.f2818O00ooO00oo = null;
        if (oooooooooo.f2817O000oO000o || z) {
            oooooooooo.f2817O000oO000o = true;
            this.f2805O0o0OO0o0O.append((CharSequence) "CLEAN");
            this.f2805O0o0OO0o0O.append(' ');
            this.f2805O0o0OO0o0O.append((CharSequence) oooooooooo.f2823oOooOoOooO);
            this.f2805O0o0OO0o0O.append((CharSequence) oooooooooo.m2261O0o0OO0o0O());
            this.f2805O0o0OO0o0O.append('\n');
            if (z) {
                long j2 = this.f2808O0oOOO0oOO;
                this.f2808O0oOOO0oOO = 1 + j2;
                oooooooooo.f2819O0O0oO0O0o = j2;
            }
        } else {
            this.f2806O0o0oO0o0o.remove(oooooooooo.f2823oOooOoOooO);
            this.f2805O0o0OO0o0O.append((CharSequence) "REMOVE");
            this.f2805O0o0OO0o0O.append(' ');
            this.f2805O0o0OO0o0O.append((CharSequence) oooooooooo.f2823oOooOoOooO);
            this.f2805O0o0OO0o0O.append('\n');
        }
        m2231Ooo00Ooo00(this.f2805O0o0OO0o0O);
        if (this.f2804O0o00O0o00 > this.f2802O0Oo0O0Oo0 || m2242Ooo0oOoo0o()) {
            this.f2809O0oOoO0oOo.submit(this.f2810O0oo0O0oo0);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public void m2238Oo0oOOo0oO() throws IOException {
        close();
        p108Oo0OoOo0Oo.oOoOoOoO.m2222oOooooOooo(this.f2811oOOoooOOoo);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public oOoOoOoO m2239OoOO0OoOO0(String str) {
        return m2240OoOooOoOoo(str, -1L);
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final synchronized oOoOoOoO m2240OoOooOoOoo(String str, long j) {
        m2236Oo00oOo00o();
        oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f2806O0o0oO0o0o.get(str);
        CallableC0029oOooOoOooO callableC0029oOooOoOooO = null;
        if (j != -1 && (oooooooooo == null || oooooooooo.f2819O0O0oO0O0o != j)) {
            return null;
        }
        if (oooooooooo == null) {
            oooooooooo = new oOOoooOOoo(this, str, callableC0029oOooOoOooO);
            this.f2806O0o0oO0o0o.put(str, oooooooooo);
        } else if (oooooooooo.f2818O00ooO00oo != null) {
            return null;
        }
        oOoOoOoO oooooooo = new oOoOoOoO(this, oooooooooo, callableC0029oOooOoOooO);
        oooooooooo.f2818O00ooO00oo = oooooooo;
        this.f2805O0o0OO0o0O.append((CharSequence) "DIRTY");
        this.f2805O0o0OO0o0O.append(' ');
        this.f2805O0o0OO0o0O.append((CharSequence) str);
        this.f2805O0o0OO0o0O.append('\n');
        m2231Ooo00Ooo00(this.f2805O0o0OO0o0O);
        return oooooooo;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public synchronized O000oO000o m2241Ooo0OOoo0O(String str) throws Throwable {
        Throwable th;
        try {
            try {
                m2236Oo00oOo00o();
                oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f2806O0o0oO0o0o.get(str);
                if (oooooooooo == null) {
                    return null;
                }
                if (!oooooooooo.f2817O000oO000o) {
                    return null;
                }
                for (File file : oooooooooo.f2822oOoOoOoO) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f2807O0oO0O0oO0++;
                this.f2805O0o0OO0o0O.append((CharSequence) "READ");
                this.f2805O0o0OO0o0O.append(' ');
                this.f2805O0o0OO0o0O.append((CharSequence) str);
                this.f2805O0o0OO0o0O.append('\n');
                if (m2242Ooo0oOoo0o()) {
                    this.f2809O0oOoO0oOo.submit(this.f2810O0oo0O0oo0);
                }
                return new O000oO000o(this, str, oooooooooo.f2819O0O0oO0O0o, oooooooooo.f2822oOoOoOoO, oooooooooo.f2824oOooooOooo, null);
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

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final boolean m2242Ooo0oOoo0o() {
        int i = this.f2807O0oO0O0oO0;
        return i >= 2000 && i >= this.f2806O0o0oO0o0o.size();
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final void m2243Oooo0Oooo0() throws IOException {
        m2230OoO0OOoO0O(this.f2799O00ooO00oo);
        Iterator it = this.f2806O0o0oO0o0o.values().iterator();
        while (it.hasNext()) {
            oOOoooOOoo oooooooooo = (oOOoooOOoo) it.next();
            int i = 0;
            if (oooooooooo.f2818O00ooO00oo == null) {
                while (i < this.f2803O0OooO0Ooo) {
                    this.f2804O0o00O0o00 += oooooooooo.f2824oOooooOooo[i];
                    i++;
                }
            } else {
                oooooooooo.f2818O00ooO00oo = null;
                while (i < this.f2803O0OooO0Ooo) {
                    m2230OoO0OOoO0O(oooooooooo.m2259O0OooO0Ooo(i));
                    m2230OoO0OOoO0O(oooooooooo.m2260O0o00O0o00(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final synchronized void m2244OoooOOoooO() {
        try {
            Writer writer = this.f2805O0o0OO0o0O;
            if (writer != null) {
                m2229Oo0OOOo0OO(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2799O00ooO00oo), p108Oo0OoOo0Oo.oOoOoOoO.f2796oOooOoOooO));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f2801O0OOoO0OOo));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f2803O0OooO0Ooo));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (oOOoooOOoo oooooooooo : this.f2806O0o0oO0o0o.values()) {
                    if (oooooooooo.f2818O00ooO00oo != null) {
                        bufferedWriter.write("DIRTY " + oooooooooo.f2823oOooOoOooO + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + oooooooooo.f2823oOooOoOooO + oooooooooo.m2261O0o0OO0o0O() + '\n');
                    }
                }
                m2229Oo0OOOo0OO(bufferedWriter);
                if (this.f2798O000oO000o.exists()) {
                    m2233o000o000(this.f2798O000oO000o, this.f2800O0O0oO0O0o, true);
                }
                m2233o000o000(this.f2799O00ooO00oo, this.f2798O000oO000o, false);
                this.f2800O0O0oO0O0o.delete();
                this.f2805O0o0OO0o0O = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2798O000oO000o, true), p108Oo0OoOo0Oo.oOoOoOoO.f2796oOooOoOooO));
            } catch (Throwable th) {
                m2229Oo0OOOo0OO(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final void m2245OooooOoooo(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f2806O0o0oO0o0o.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f2806O0o0oO0o0o.get(strSubstring);
        CallableC0029oOooOoOooO callableC0029oOooOoOooO = null;
        if (oooooooooo == null) {
            oooooooooo = new oOOoooOOoo(this, strSubstring, callableC0029oOooOoOooO);
            this.f2806O0o0oO0o0o.put(strSubstring, oooooooooo);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            oooooooooo.f2817O000oO000o = true;
            oooooooooo.f2818O00ooO00oo = null;
            oooooooooo.m2263O0oO0O0oO0(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            oooooooooo.f2818O00ooO00oo = new oOoOoOoO(this, oooooooooo, callableC0029oOooOoOooO);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final void m2246OoooOooo() throws IOException {
        C1161oOooooOooo c1161oOooooOooo = new C1161oOooooOooo(new FileInputStream(this.f2798O000oO000o), p108Oo0OoOo0Oo.oOoOoOoO.f2796oOooOoOooO);
        try {
            String strM2273O0OooO0Ooo = c1161oOooooOooo.m2273O0OooO0Ooo();
            String strM2273O0OooO0Ooo2 = c1161oOooooOooo.m2273O0OooO0Ooo();
            String strM2273O0OooO0Ooo3 = c1161oOooooOooo.m2273O0OooO0Ooo();
            String strM2273O0OooO0Ooo4 = c1161oOooooOooo.m2273O0OooO0Ooo();
            String strM2273O0OooO0Ooo5 = c1161oOooooOooo.m2273O0OooO0Ooo();
            if (!"libcore.io.DiskLruCache".equals(strM2273O0OooO0Ooo) || !"1".equals(strM2273O0OooO0Ooo2) || !Integer.toString(this.f2801O0OOoO0OOo).equals(strM2273O0OooO0Ooo3) || !Integer.toString(this.f2803O0OooO0Ooo).equals(strM2273O0OooO0Ooo4) || !"".equals(strM2273O0OooO0Ooo5)) {
                throw new IOException("unexpected journal header: [" + strM2273O0OooO0Ooo + ", " + strM2273O0OooO0Ooo2 + ", " + strM2273O0OooO0Ooo4 + ", " + strM2273O0OooO0Ooo5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m2245OooooOoooo(c1161oOooooOooo.m2273O0OooO0Ooo());
                    i++;
                } catch (EOFException unused) {
                    this.f2807O0oO0O0oO0 = i - this.f2806O0o0oO0o0o.size();
                    if (c1161oOooooOooo.m2272O0Oo0O0Oo0()) {
                        m2244OoooOOoooO();
                    } else {
                        this.f2805O0o0OO0o0O = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f2798O000oO000o, true), p108Oo0OoOo0Oo.oOoOoOoO.f2796oOooOoOooO));
                    }
                    p108Oo0OoOo0Oo.oOoOoOoO.m2221oOooOoOooO(c1161oOooooOooo);
                    return;
                }
            }
        } catch (Throwable th) {
            p108Oo0OoOo0Oo.oOoOoOoO.m2221oOooOoOooO(c1161oOooooOooo);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f2805O0o0OO0o0O == null) {
                return;
            }
            Iterator it = new ArrayList(this.f2806O0o0oO0o0o.values()).iterator();
            while (it.hasNext()) {
                oOOoooOOoo oooooooooo = (oOOoooOOoo) it.next();
                if (oooooooooo.f2818O00ooO00oo != null) {
                    oooooooooo.f2818O00ooO00oo.m2268oOooOoOooO();
                }
            }
            m2248o000Oo000O();
            m2229Oo0OOOo0OO(this.f2805O0o0OO0o0O);
            this.f2805O0o0OO0o0O = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public synchronized boolean m2247o0000o0000(String str) {
        try {
            m2236Oo00oOo00o();
            oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f2806O0o0oO0o0o.get(str);
            if (oooooooooo != null && oooooooooo.f2818O00ooO00oo == null) {
                for (int i = 0; i < this.f2803O0OooO0Ooo; i++) {
                    File fileM2259O0OooO0Ooo = oooooooooo.m2259O0OooO0Ooo(i);
                    if (fileM2259O0OooO0Ooo.exists() && !fileM2259O0OooO0Ooo.delete()) {
                        throw new IOException("failed to delete " + fileM2259O0OooO0Ooo);
                    }
                    this.f2804O0o00O0o00 -= oooooooooo.f2824oOooooOooo[i];
                    oooooooooo.f2824oOooooOooo[i] = 0;
                }
                this.f2807O0oO0O0oO0++;
                this.f2805O0o0OO0o0O.append((CharSequence) "REMOVE");
                this.f2805O0o0OO0o0O.append(' ');
                this.f2805O0o0OO0o0O.append((CharSequence) str);
                this.f2805O0o0OO0o0O.append('\n');
                this.f2806O0o0oO0o0o.remove(str);
                if (m2242Ooo0oOoo0o()) {
                    this.f2809O0oOoO0oOo.submit(this.f2810O0oo0O0oo0);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final void m2248o000Oo000O() {
        while (this.f2804O0o00O0o00 > this.f2802O0Oo0O0Oo0) {
            m2247o0000o0000((String) ((Map.Entry) this.f2806O0o0oO0o0o.entrySet().iterator().next()).getKey());
        }
    }
}
