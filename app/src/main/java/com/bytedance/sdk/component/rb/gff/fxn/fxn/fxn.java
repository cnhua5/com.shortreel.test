package com.bytedance.sdk.component.rb.gff.fxn.fxn;

import android.util.Log;
import com.bytedance.sdk.component.utils.hie;
import com.kuaishou.weapon.p0.bg;
import com.thinkup.core.common.n.mo;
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
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class fxn implements Closeable {
    static final Pattern fxn = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream gff = new OutputStream() { // from class: com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };
    private final File bh;
    private final int hie;
    private final File hm;
    private long jq;
    final ExecutorService kg;
    private Writer mvp;
    private final File rb;

    /* renamed from: sg, reason: collision with root package name */
    private final File f20019sg;
    private final int tw;
    private int zu;
    private long dgx = 0;
    private final LinkedHashMap<String, kg> rlu = new LinkedHashMap<>(0, 0.75f, true);
    private long ckl = -1;
    private long xdg = 0;
    private final Callable<Void> rmu = new Callable<Void>() { // from class: com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.1
        @Override // java.util.concurrent.Callable
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (fxn.this) {
                try {
                    if (fxn.this.mvp == null) {
                        return null;
                    }
                    fxn.this.tw();
                    if (fxn.this.bh()) {
                        fxn.this.rb();
                        fxn.this.zu = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* renamed from: com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn$fxn, reason: collision with other inner class name */
    public final class C0161fxn {
        private final boolean[] gff;
        private boolean hm;
        private final kg kg;
        private boolean rb;

        /* renamed from: com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn$fxn$fxn, reason: collision with other inner class name */
        public class C0162fxn extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0161fxn.this.hm = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0161fxn.this.hm = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0161fxn.this.hm = true;
                }
            }

            private C0162fxn(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0161fxn.this.hm = true;
                }
            }
        }

        private C0161fxn(kg kgVar) {
            this.kg = kgVar;
            this.gff = kgVar.hm ? null : new boolean[fxn.this.hie];
        }

        public void kg() throws IOException {
            fxn.this.fxn(this, false);
        }

        public OutputStream fxn(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C0162fxn c0162fxn;
            if (i < 0 || i >= fxn.this.hie) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + fxn.this.hie);
            }
            synchronized (fxn.this) {
                try {
                    if (this.kg.rb == this) {
                        if (!this.kg.hm) {
                            this.gff[i] = true;
                        }
                        File fileKg = this.kg.kg(i);
                        try {
                            fileOutputStream = new FileOutputStream(fileKg);
                        } catch (FileNotFoundException unused) {
                            fxn.this.hm.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(fileKg);
                            } catch (FileNotFoundException unused2) {
                                return fxn.gff;
                            }
                        }
                        c0162fxn = new C0162fxn(fileOutputStream);
                    } else {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0162fxn;
        }

        public void fxn() throws IOException {
            if (this.hm) {
                fxn.this.fxn(this, false);
                fxn.this.gff(this.kg.kg);
            } else {
                fxn.this.fxn(this, true);
            }
            this.rb = true;
        }
    }

    public final class gff implements Closeable {
        private final long gff;
        private final InputStream[] hm;
        private final String kg;
        private final long[] rb;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            for (InputStream inputStream : this.hm) {
                hie.fxn(inputStream);
            }
        }

        public InputStream fxn(int i) {
            return this.hm[i];
        }

        private gff(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.kg = str;
            this.gff = j;
            this.hm = inputStreamArr;
            this.rb = jArr;
        }
    }

    public final class kg {
        private long bh;
        private final long[] gff;
        private boolean hm;
        private final String kg;
        private C0161fxn rb;

        private kg(String str) {
            this.kg = str;
            this.gff = new long[fxn.this.hie];
        }

        private IOException kg(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File kg(int i) {
            return new File(fxn.this.hm, this.kg + mo.on0 + i + bg.k);
        }

        public String fxn() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.gff) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fxn(String[] strArr) throws IOException {
            if (strArr.length == fxn.this.hie) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.gff[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw kg(strArr);
                    }
                }
                return;
            }
            throw kg(strArr);
        }

        public File fxn(int i) {
            return new File(fxn.this.hm, this.kg + mo.on0 + i);
        }
    }

    private fxn(File file, int i, int i2, long j, ExecutorService executorService) {
        this.hm = file;
        this.tw = i;
        this.rb = new File(file, "journal");
        this.bh = new File(file, "journal.tmp");
        this.f20019sg = new File(file, "journal.bkp");
        this.hie = i2;
        this.jq = j;
        this.kg = executorService;
    }

    private void sg() {
        if (this.mvp == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tw() throws IOException {
        long j = this.jq;
        long j2 = this.ckl;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.dgx > j) {
            gff(this.rlu.entrySet().iterator().next().getKey());
        }
        this.ckl = -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.mvp == null) {
                return;
            }
            Iterator it = new ArrayList(this.rlu.values()).iterator();
            while (it.hasNext()) {
                kg kgVar = (kg) it.next();
                if (kgVar.rb != null) {
                    kgVar.rb.kg();
                }
            }
            tw();
            this.mvp.close();
            this.mvp = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bh() {
        int i = this.zu;
        return i >= 2000 && i >= this.rlu.size();
    }

    private void gff() throws IOException {
        com.bytedance.sdk.component.rb.gff.fxn.fxn.gff gffVar = new com.bytedance.sdk.component.rb.gff.fxn.fxn.gff(new FileInputStream(this.rb), hm.fxn);
        try {
            String strFxn = gffVar.fxn();
            String strFxn2 = gffVar.fxn();
            String strFxn3 = gffVar.fxn();
            String strFxn4 = gffVar.fxn();
            String strFxn5 = gffVar.fxn();
            if (!"libcore.io.DiskLruCache".equals(strFxn) || !"1".equals(strFxn2) || !Integer.toString(this.tw).equals(strFxn3) || !Integer.toString(this.hie).equals(strFxn4) || !"".equals(strFxn5)) {
                throw new IOException("unexpected journal header: [" + strFxn + ", " + strFxn2 + ", " + strFxn4 + ", " + strFxn5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    hm(gffVar.fxn());
                    i++;
                } catch (EOFException unused) {
                    this.zu = i - this.rlu.size();
                    if (gffVar.kg()) {
                        rb();
                    } else {
                        this.mvp = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.rb, true), hm.fxn));
                    }
                    hie.fxn(gffVar);
                    return;
                }
            }
        } catch (Throwable th) {
            hie.fxn(gffVar);
            throw th;
        }
    }

    private void hm(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.rlu.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        kg kgVar = this.rlu.get(strSubstring);
        if (kgVar == null) {
            kgVar = new kg(strSubstring);
            this.rlu.put(strSubstring, kgVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            kgVar.hm = true;
            kgVar.rb = null;
            kgVar.fxn(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            kgVar.rb = new C0161fxn(kgVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void rb() throws IOException {
        try {
            Writer writer = this.mvp;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.bh), hm.fxn));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.tw));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.hie));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (kg kgVar : this.rlu.values()) {
                    if (kgVar.rb != null) {
                        bufferedWriter.write("DIRTY " + kgVar.kg + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + kgVar.kg + kgVar.fxn() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.rb.exists()) {
                    fxn(this.rb, this.f20019sg, true);
                }
                fxn(this.bh, this.rb, false);
                this.f20019sg.delete();
                this.mvp = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.rb, true), hm.fxn));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C0161fxn kg(String str) throws IOException {
        return fxn(str, -1L);
    }

    public void kg() throws IOException {
        close();
        hm.fxn(this.hm);
    }

    public static fxn fxn(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    fxn(file2, file3, false);
                }
            }
            fxn fxnVar = new fxn(file, i, i2, j, executorService);
            if (fxnVar.rb.exists()) {
                try {
                    fxnVar.gff();
                    fxnVar.hm();
                    return fxnVar;
                } catch (IOException e) {
                    Log.w("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                    fxnVar.kg();
                }
            }
            file.mkdirs();
            fxn fxnVar2 = new fxn(file, i, i2, j, executorService);
            fxnVar2.rb();
            return fxnVar2;
        }
        throw new IllegalArgumentException("valueCount <= 0");
    }

    public synchronized boolean gff(String str) throws IOException {
        try {
            sg();
            rb(str);
            kg kgVar = this.rlu.get(str);
            if (kgVar != null && kgVar.rb == null) {
                for (int i = 0; i < this.hie; i++) {
                    File fileFxn = kgVar.fxn(i);
                    if (fileFxn.exists() && !fileFxn.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileFxn)));
                    }
                    this.dgx -= kgVar.gff[i];
                    kgVar.gff[i] = 0;
                }
                this.zu++;
                this.mvp.append((CharSequence) ("REMOVE " + str + '\n'));
                this.rlu.remove(str);
                if (bh()) {
                    this.kg.submit(this.rmu);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    private void hm() throws IOException {
        fxn(this.bh);
        Iterator<kg> it = this.rlu.values().iterator();
        while (it.hasNext()) {
            kg next = it.next();
            int i = 0;
            if (next.rb != null) {
                next.rb = null;
                while (i < this.hie) {
                    fxn(next.fxn(i));
                    fxn(next.kg(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.hie) {
                    this.dgx += next.gff[i];
                    i++;
                }
            }
        }
    }

    private static void fxn(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void fxn(File file, File file2, boolean z) throws IOException {
        if (z) {
            fxn(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private void rb(String str) {
        if (fxn.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:43|16|17)|45|14) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        r12 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.gff fxn(java.lang.String r12) throws java.lang.Throwable {
        /*
            r11 = this;
            monitor-enter(r11)
            r11.sg()     // Catch: java.lang.Throwable -> L7a
            r11.rb(r12)     // Catch: java.lang.Throwable -> L7a
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn$kg> r0 = r11.rlu     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r0 = r0.get(r12)     // Catch: java.lang.Throwable -> L7a
            com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn$kg r0 = (com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.kg) r0     // Catch: java.lang.Throwable -> L7a
            r1 = 0
            if (r0 != 0) goto L14
            monitor-exit(r11)
            return r1
        L14:
            boolean r2 = com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.kg.hm(r0)     // Catch: java.lang.Throwable -> L7a
            if (r2 != 0) goto L1c
            monitor-exit(r11)
            return r1
        L1c:
            int r2 = r11.hie     // Catch: java.lang.Throwable -> L7a
            java.io.InputStream[] r8 = new java.io.InputStream[r2]     // Catch: java.lang.Throwable -> L7a
            r2 = 0
            r3 = r2
        L22:
            int r4 = r11.hie     // Catch: java.io.FileNotFoundException -> L38 java.lang.Throwable -> L7a
            if (r3 >= r4) goto L3a
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L34 java.io.FileNotFoundException -> L38
            java.io.File r5 = r0.fxn(r3)     // Catch: java.lang.Throwable -> L34 java.io.FileNotFoundException -> L38
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L34 java.io.FileNotFoundException -> L38
            r8[r3] = r4     // Catch: java.lang.Throwable -> L34 java.io.FileNotFoundException -> L38
            int r3 = r3 + 1
            goto L22
        L34:
            r0 = move-exception
            r12 = r0
            r4 = r11
            goto L8d
        L38:
            r4 = r11
            goto L7d
        L3a:
            int r1 = r11.zu     // Catch: java.lang.Throwable -> L7a
            int r1 = r1 + 1
            r11.zu = r1     // Catch: java.lang.Throwable -> L7a
            java.io.Writer r1 = r11.mvp     // Catch: java.lang.Throwable -> L7a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7a
            java.lang.String r3 = "READ "
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L7a
            r2.append(r12)     // Catch: java.lang.Throwable -> L7a
            r3 = 10
            r2.append(r3)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7a
            r1.append(r2)     // Catch: java.lang.Throwable -> L7a
            boolean r1 = r11.bh()     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L65
            java.util.concurrent.ExecutorService r1 = r11.kg     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.Callable<java.lang.Void> r2 = r11.rmu     // Catch: java.lang.Throwable -> L34
            r1.submit(r2)     // Catch: java.lang.Throwable -> L34
        L65:
            com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn$gff r3 = new com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn$gff     // Catch: java.lang.Throwable -> L7a
            long r6 = com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.kg.rb(r0)     // Catch: java.lang.Throwable -> L7a
            long[] r9 = com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.kg.kg(r0)     // Catch: java.lang.Throwable -> L7a
            r10 = 0
            r4 = r11
            r5 = r12
            r3.<init>(r5, r6, r8, r9)     // Catch: java.lang.Throwable -> L77
            monitor-exit(r11)
            return r3
        L77:
            r0 = move-exception
        L78:
            r12 = r0
            goto L8d
        L7a:
            r0 = move-exception
            r4 = r11
            goto L78
        L7d:
            int r12 = r4.hie     // Catch: java.lang.Throwable -> L77
            if (r2 >= r12) goto L8b
            r12 = r8[r2]     // Catch: java.lang.Throwable -> L77
            if (r12 == 0) goto L8b
            com.bytedance.sdk.component.utils.hie.fxn(r12)     // Catch: java.lang.Throwable -> L77
            int r2 = r2 + 1
            goto L7d
        L8b:
            monitor-exit(r11)
            return r1
        L8d:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L77
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn.fxn(java.lang.String):com.bytedance.sdk.component.rb.gff.fxn.fxn.fxn$gff");
    }

    private synchronized C0161fxn fxn(String str, long j) throws IOException {
        sg();
        rb(str);
        kg kgVar = this.rlu.get(str);
        if (j != -1 && (kgVar == null || kgVar.bh != j)) {
            return null;
        }
        if (kgVar != null) {
            if (kgVar.rb != null) {
                return null;
            }
        } else {
            kgVar = new kg(str);
            this.rlu.put(str, kgVar);
        }
        C0161fxn c0161fxn = new C0161fxn(kgVar);
        kgVar.rb = c0161fxn;
        this.mvp.write("DIRTY " + str + '\n');
        this.mvp.flush();
        return c0161fxn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void fxn(C0161fxn c0161fxn, boolean z) throws IOException {
        kg kgVar = c0161fxn.kg;
        if (kgVar.rb == c0161fxn) {
            if (z && !kgVar.hm) {
                for (int i = 0; i < this.hie; i++) {
                    if (c0161fxn.gff[i]) {
                        if (!kgVar.kg(i).exists()) {
                            c0161fxn.kg();
                            return;
                        }
                    } else {
                        c0161fxn.kg();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.hie; i2++) {
                File fileKg = kgVar.kg(i2);
                if (z) {
                    if (fileKg.exists()) {
                        File fileFxn = kgVar.fxn(i2);
                        fileKg.renameTo(fileFxn);
                        long j = kgVar.gff[i2];
                        long length = fileFxn.length();
                        kgVar.gff[i2] = length;
                        this.dgx = (this.dgx - j) + length;
                    }
                } else {
                    fxn(fileKg);
                }
            }
            this.zu++;
            kgVar.rb = null;
            if (!(kgVar.hm | z)) {
                this.rlu.remove(kgVar.kg);
                this.mvp.write("REMOVE " + kgVar.kg + '\n');
            } else {
                kgVar.hm = true;
                this.mvp.write("CLEAN " + kgVar.kg + kgVar.fxn() + '\n');
                if (z) {
                    long j2 = this.xdg;
                    this.xdg = 1 + j2;
                    kgVar.bh = j2;
                }
            }
            this.mvp.flush();
            if (this.dgx > this.jq || bh()) {
                this.kg.submit(this.rmu);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void fxn() throws IOException {
        sg();
        tw();
        this.mvp.flush();
    }
}
