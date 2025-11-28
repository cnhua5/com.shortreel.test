package com.kwai.network.a;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class v7 implements Closeable {
    public static final Pattern q = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final OutputStream r = new c();
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public long f;
    public int g;
    public final int h;
    public Writer k;
    public int m;
    public long i = 0;
    public int j = 0;
    public final LinkedHashMap<String, e> l = new LinkedHashMap<>(0, 0.75f, true);
    public long n = 0;
    public final ThreadPoolExecutor o = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(this));
    public final Callable<Void> p = new b();

    public class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        public a(v7 v7Var) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ksad-DiskLruCache-" + this.a.getAndIncrement());
        }
    }

    public class b implements Callable<Void> {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (v7.this) {
                try {
                    v7 v7Var = v7.this;
                    if (v7Var.k == null) {
                        return null;
                    }
                    v7Var.f();
                    v7.this.e();
                    if (v7.this.a()) {
                        v7.this.d();
                        v7.this.m = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class c extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i) {
        }
    }

    public final class d {
        public final e a;
        public final boolean[] b;
        public boolean c;

        public class a extends FilterOutputStream {
            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    d.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    d.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    d.this.c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    d.this.c = true;
                }
            }
        }

        public d(e eVar) {
            this.a = eVar;
            this.b = eVar.c ? null : new boolean[v7.this.h];
        }

        public void b() {
            if (!this.c) {
                v7.this.a(this, true);
            } else {
                v7.this.a(this, false);
                v7.this.c(this.a.a);
            }
        }

        public void a() {
            v7.this.a(this, false);
        }

        public OutputStream a(int i) {
            FileOutputStream fileOutputStream;
            a aVar;
            synchronized (v7.this) {
                try {
                    e eVar = this.a;
                    if (eVar.d != this) {
                        throw new IllegalStateException();
                    }
                    if (!eVar.c) {
                        this.b[i] = true;
                    }
                    File fileB = eVar.b(i);
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused) {
                        v7.this.a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused2) {
                            return v7.r;
                        }
                    }
                    aVar = new a(fileOutputStream);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }
    }

    public final class e {
        public final String a;
        public final long[] b;
        public boolean c;
        public d d;
        public long e;

        public e(String str) {
            this.a = str;
            this.b = new long[v7.this.h];
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public File b(int i) {
            return new File(v7.this.a, this.a + "" + i + com.kuaishou.weapon.p0.bg.k);
        }

        public File a(int i) {
            return new File(v7.this.a, this.a + "" + i);
        }
    }

    public final class f implements Closeable {
        public File[] a;
        public final InputStream[] b;

        public f(v7 v7Var, String str, long j, File[] fileArr, InputStream[] inputStreamArr, long[] jArr) {
            this.a = fileArr;
            this.b = inputStreamArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.b) {
                com.kwai.network.a.f.a(inputStream);
            }
        }
    }

    public v7(File file, int i, int i2, long j, int i3) {
        this.a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.h = i2;
        this.f = j;
        this.g = i3;
    }

    public final void b() throws IOException {
        a(this.c);
        Iterator<e> it = this.l.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i = 0;
            if (next.d == null) {
                while (i < this.h) {
                    this.i += next.b[i];
                    this.j++;
                    i++;
                }
            } else {
                next.d = null;
                while (i < this.h) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void c() {
        w7 w7Var = new w7(new FileInputStream(this.b), 8192, j8.a);
        try {
            String strB = w7Var.b();
            String strB2 = w7Var.b();
            String strB3 = w7Var.b();
            String strB4 = w7Var.b();
            String strB5 = w7Var.b();
            if (!"libcore.io.DiskLruCache".equals(strB) || !"1".equals(strB2) || !Integer.toString(this.e).equals(strB3) || !Integer.toString(this.h).equals(strB4) || !"".equals(strB5)) {
                throw new IOException("unexpected journal header: [" + strB + ", " + strB2 + ", " + strB4 + ", " + strB5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    b(w7Var.b());
                    i++;
                } catch (EOFException unused) {
                    this.m = i - this.l.size();
                    com.kwai.network.a.f.a(w7Var);
                    return;
                }
            }
        } catch (Throwable th) {
            com.kwai.network.a.f.a(w7Var);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.k == null) {
                return;
            }
            Iterator it = new ArrayList(this.l.values()).iterator();
            while (it.hasNext()) {
                d dVar = ((e) it.next()).d;
                if (dVar != null) {
                    dVar.a();
                }
            }
            f();
            e();
            com.kwai.network.a.f.a(this.k);
            this.k = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d(String str) {
        if (q.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
    }

    public final void e() {
        while (this.j > this.g) {
            c(this.l.entrySet().iterator().next().getKey());
        }
    }

    public final void f() {
        while (this.i > this.f) {
            c(this.l.entrySet().iterator().next().getKey());
        }
    }

    public static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public final synchronized void d() {
        try {
            Writer writer = this.k;
            if (writer != null) {
                com.kwai.network.a.f.a(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), j8.a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.h));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (e eVar : this.l.values()) {
                    bufferedWriter.write(eVar.d != null ? "DIRTY " + eVar.a + '\n' : "CLEAN " + eVar.a + eVar.a() + '\n');
                }
                com.kwai.network.a.f.a(bufferedWriter);
                if (this.b.exists()) {
                    a(this.b, this.d, true);
                }
                a(this.c, this.b, false);
                this.d.delete();
                this.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), j8.a));
            } catch (Throwable th) {
                com.kwai.network.a.f.a(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized boolean c(String str) {
        try {
            if (this.k != null) {
                d(str);
                e eVar = this.l.get(str);
                if (eVar != null && eVar.d == null) {
                    for (int i = 0; i < this.h; i++) {
                        File fileA = eVar.a(i);
                        if (fileA.exists() && !fileA.delete()) {
                            throw new IOException("failed to delete " + fileA);
                        }
                        long j = this.i;
                        long[] jArr = eVar.b;
                        this.i = j - jArr[i];
                        this.j--;
                        jArr[i] = 0;
                    }
                    this.m++;
                    this.k.append((CharSequence) ("REMOVE " + str + '\n'));
                    this.l.remove(str);
                    if (a()) {
                        this.o.submit(this.p);
                    }
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("cache is closed");
        } finally {
        }
    }

    public final boolean a() {
        int i = this.m;
        return i >= 2000 && i >= this.l.size();
    }

    public final synchronized void a(d dVar, boolean z) {
        e eVar = dVar.a;
        if (eVar.d != dVar) {
            throw new IllegalStateException();
        }
        if (z && !eVar.c) {
            for (int i = 0; i < this.h; i++) {
                if (!dVar.b[i]) {
                    dVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!eVar.b(i).exists()) {
                    dVar.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.h; i2++) {
            File fileB = eVar.b(i2);
            if (!z) {
                a(fileB);
            } else if (fileB.exists()) {
                File fileA = eVar.a(i2);
                fileB.renameTo(fileA);
                long j = eVar.b[i2];
                long length = fileA.length();
                eVar.b[i2] = length;
                this.i = (this.i - j) + length;
                this.j++;
            }
        }
        this.m++;
        eVar.d = null;
        if (eVar.c | z) {
            eVar.c = true;
            this.k.write("CLEAN " + eVar.a + eVar.a() + '\n');
            if (z) {
                long j2 = this.n;
                this.n = 1 + j2;
                eVar.e = j2;
            }
        } else {
            this.l.remove(eVar.a);
            this.k.write("REMOVE " + eVar.a + '\n');
        }
        this.k.flush();
        if (this.i > this.f || this.j > this.g || a()) {
            this.o.submit(this.p);
        }
    }

    public final void b(String str) throws IOException {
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
                this.l.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        e eVar = this.l.get(strSubstring);
        if (eVar == null) {
            eVar = new e(strSubstring);
            this.l.put(strSubstring, eVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            eVar.c = true;
            eVar.d = null;
            if (strArrSplit.length != v7.this.h) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                try {
                    eVar.b[i2] = Long.parseLong(strArrSplit[i2]);
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
                }
            }
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            eVar.d = new d(eVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public final synchronized d a(String str, long j) {
        if (this.k != null) {
            d(str);
            e eVar = this.l.get(str);
            if (j != -1 && (eVar == null || eVar.e != j)) {
                return null;
            }
            if (eVar == null) {
                eVar = new e(str);
                this.l.put(str, eVar);
            } else if (eVar.d != null) {
                return null;
            }
            d dVar = new d(eVar);
            eVar.d = dVar;
            this.k.write("DIRTY " + str + '\n');
            this.k.flush();
            return dVar;
        }
        throw new IllegalStateException("cache is closed");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:47|20|21)|49|18) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        r12 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.kwai.network.a.v7.f a(java.lang.String r12) throws java.lang.Throwable {
        /*
            r11 = this;
            monitor-enter(r11)
            java.io.Writer r0 = r11.k     // Catch: java.lang.Throwable -> L7d
            r1 = 0
            if (r0 != 0) goto L8
            monitor-exit(r11)
            return r1
        L8:
            r11.d(r12)     // Catch: java.lang.Throwable -> L7d
            java.util.LinkedHashMap<java.lang.String, com.kwai.network.a.v7$e> r0 = r11.l     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r0 = r0.get(r12)     // Catch: java.lang.Throwable -> L7d
            com.kwai.network.a.v7$e r0 = (com.kwai.network.a.v7.e) r0     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L17
            monitor-exit(r11)
            return r1
        L17:
            boolean r2 = r0.c     // Catch: java.lang.Throwable -> L7d
            if (r2 != 0) goto L1d
            monitor-exit(r11)
            return r1
        L1d:
            int r2 = r11.h     // Catch: java.lang.Throwable -> L7d
            java.io.File[] r8 = new java.io.File[r2]     // Catch: java.lang.Throwable -> L7d
            java.io.InputStream[] r9 = new java.io.InputStream[r2]     // Catch: java.lang.Throwable -> L7d
            r2 = 0
            r3 = r2
        L25:
            int r4 = r11.h     // Catch: java.io.FileNotFoundException -> L3d java.lang.Throwable -> L7d
            if (r3 >= r4) goto L3f
            java.io.File r4 = r0.a(r3)     // Catch: java.lang.Throwable -> L39 java.io.FileNotFoundException -> L3d
            r8[r3] = r4     // Catch: java.lang.Throwable -> L39 java.io.FileNotFoundException -> L3d
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39 java.io.FileNotFoundException -> L3d
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L39 java.io.FileNotFoundException -> L3d
            r9[r3] = r5     // Catch: java.lang.Throwable -> L39 java.io.FileNotFoundException -> L3d
            int r3 = r3 + 1
            goto L25
        L39:
            r0 = move-exception
            r12 = r0
            r4 = r11
            goto L90
        L3d:
            r4 = r11
            goto L80
        L3f:
            int r1 = r11.m     // Catch: java.lang.Throwable -> L7d
            int r1 = r1 + 1
            r11.m = r1     // Catch: java.lang.Throwable -> L7d
            java.io.Writer r1 = r11.k     // Catch: java.lang.Throwable -> L7d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d
            r2.<init>()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = "READ "
            r2.append(r3)     // Catch: java.lang.Throwable -> L7d
            r2.append(r12)     // Catch: java.lang.Throwable -> L7d
            r3 = 10
            r2.append(r3)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7d
            r1.append(r2)     // Catch: java.lang.Throwable -> L7d
            boolean r1 = r11.a()     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L6d
            java.util.concurrent.ThreadPoolExecutor r1 = r11.o     // Catch: java.lang.Throwable -> L39
            java.util.concurrent.Callable<java.lang.Void> r2 = r11.p     // Catch: java.lang.Throwable -> L39
            r1.submit(r2)     // Catch: java.lang.Throwable -> L39
        L6d:
            com.kwai.network.a.v7$f r3 = new com.kwai.network.a.v7$f     // Catch: java.lang.Throwable -> L7d
            long r6 = r0.e     // Catch: java.lang.Throwable -> L7d
            long[] r10 = r0.b     // Catch: java.lang.Throwable -> L7d
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r11)
            return r3
        L7a:
            r0 = move-exception
        L7b:
            r12 = r0
            goto L90
        L7d:
            r0 = move-exception
            r4 = r11
            goto L7b
        L80:
            int r12 = r4.h     // Catch: java.lang.Throwable -> L7a
            if (r2 >= r12) goto L8e
            r12 = r9[r2]     // Catch: java.lang.Throwable -> L7a
            if (r12 == 0) goto L8e
            com.kwai.network.a.f.a(r12)     // Catch: java.lang.Throwable -> L7a
            int r2 = r2 + 1
            goto L80
        L8e:
            monitor-exit(r11)
            return r1
        L90:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L7a
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.v7.a(java.lang.String):com.kwai.network.a.v7$f");
    }

    public static v7 a(File file, int i, int i2, long j, int i3) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxFileCount <= 0");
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
                a(file2, file3, false);
            }
        }
        v7 v7Var = new v7(file, i, i2, j, i3);
        if (v7Var.b.exists()) {
            try {
                v7Var.c();
                v7Var.b();
                v7Var.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(v7Var.b, true), j8.a));
                return v7Var;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                v7Var.close();
                l8.c(v7Var.a);
            }
        }
        file.mkdirs();
        v7 v7Var2 = new v7(file, i, i2, j, i3);
        v7Var2.d();
        return v7Var2;
    }
}
