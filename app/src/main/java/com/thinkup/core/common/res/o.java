package com.thinkup.core.common.res;

import com.kuaishou.weapon.p0.bg;
import com.thinkup.core.common.n.mo;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class o implements Closeable {
    static final String m = "journal.tmp";
    private static final String m0 = "REMOVE";
    private static final Charset mm = Charset.forName("UTF-8");
    private static final int mn = 8192;
    private static final String mo = "READ";
    static final String n = "libcore.io.DiskLruCache";
    static final String o = "journal";
    static final String o0 = "1";
    private static final String om = "CLEAN";
    private static final String on = "DIRTY";
    static final long oo = -1;
    private final File n0;
    private final File nm;
    private final File no;
    private final long o00;
    private Writer o0n;
    private int ooo;
    private long o0m = 0;
    private final LinkedHashMap<String, m> oo0 = new LinkedHashMap<>(0, 0.75f, true);
    private long oom = 0;
    private final ExecutorService oon = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final Callable<Void> om0 = new Callable<Void>() { // from class: com.thinkup.core.common.res.o.1
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (o.this) {
                try {
                    if (o.this.o0n == null) {
                        return null;
                    }
                    o.this.n0();
                    if (o.this.m0()) {
                        o.this.o0();
                        o.oo(o.this);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };
    private final int nn = 1;
    private final int o0o = 1;

    public final class m {
        private final String m;
        private final long[] n;
        private boolean o0;
        private long om;
        private C0556o oo;

        public /* synthetic */ m(o oVar, String str, byte b) {
            this(str);
        }

        private m(String str) {
            this.m = str;
            this.n = new long[o.this.o0o];
        }

        private static IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public static /* synthetic */ boolean o(m mVar) {
            mVar.o0 = true;
            return true;
        }

        public final File m(int i) {
            return new File(o.this.n0, this.m + mo.on0 + i + bg.k);
        }

        public final String o() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.n) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        private void o(String[] strArr) throws IOException {
            if (strArr.length == o.this.o0o) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.n[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public final File o(int i) {
            return new File(o.this.n0, this.m + mo.on0 + i);
        }

        public static /* synthetic */ void o(m mVar, String[] strArr) throws IOException {
            if (strArr.length == o.this.o0o) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        mVar.n[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }
    }

    public final class n implements Closeable {
        private final String m;
        private final long n;
        private final InputStream[] o0;

        public /* synthetic */ n(o oVar, String str, long j, InputStream[] inputStreamArr, byte b) {
            this(str, j, inputStreamArr);
        }

        private C0556o m() {
            return o.this.o(this.m, this.n);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            for (InputStream inputStream : this.o0) {
                o.o((Closeable) inputStream);
            }
        }

        public final InputStream o() {
            return this.o0[0];
        }

        private n(String str, long j, InputStream[] inputStreamArr) {
            this.m = str;
            this.n = j;
            this.o0 = inputStreamArr;
        }

        private String o(int i) {
            return o.o(this.o0[i]);
        }
    }

    /* renamed from: com.thinkup.core.common.res.o$o, reason: collision with other inner class name */
    public final class C0556o {
        private final m m;
        private boolean n;

        /* renamed from: com.thinkup.core.common.res.o$o$o, reason: collision with other inner class name */
        public class C0558o extends FilterOutputStream {
            public /* synthetic */ C0558o(C0556o c0556o, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0556o.m(C0556o.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0556o.m(C0556o.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    C0556o.m(C0556o.this);
                }
            }

            private C0558o(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    C0556o.m(C0556o.this);
                }
            }
        }

        public /* synthetic */ C0556o(o oVar, m mVar, byte b) {
            this(mVar);
        }

        public static /* synthetic */ boolean m(C0556o c0556o) {
            c0556o.n = true;
            return true;
        }

        private String n(int i) {
            InputStream inputStreamM = m(i);
            if (inputStreamM != null) {
                return o.o(inputStreamM);
            }
            return null;
        }

        private C0556o(m mVar) {
            this.m = mVar;
        }

        private InputStream m(int i) {
            synchronized (o.this) {
                try {
                    if (this.m.oo != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.m.o0) {
                        return null;
                    }
                    return new FileInputStream(this.m.o(i));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final OutputStream o(int i) {
            C0558o c0558o;
            synchronized (o.this) {
                try {
                    if (this.m.oo != this) {
                        throw new IllegalStateException();
                    }
                    c0558o = new C0558o(this, new FileOutputStream(this.m.m(i)), (byte) 0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0558o;
        }

        private void o(int i, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter;
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                outputStreamWriter = new OutputStreamWriter(o(i), o.mm);
            } catch (Throwable th) {
                th = th;
            }
            try {
                outputStreamWriter.write(str);
                o.o(outputStreamWriter);
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter2 = outputStreamWriter;
                o.o(outputStreamWriter2);
                throw th;
            }
        }

        public final void m() {
            o.this.o(this, false);
        }

        public final void o() {
            if (this.n) {
                o.this.o(this, false);
                o.this.n(this.m.m);
            } else {
                o.this.o(this, true);
            }
        }
    }

    private o(File file, long j) {
        this.n0 = file;
        this.no = new File(file, o);
        this.nm = new File(file, m);
        this.o00 = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m0() {
        int i = this.ooo;
        return i >= 2000 && i >= this.oo0.size();
    }

    private void mm() {
        if (this.o0n == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private synchronized void mn() {
        mm();
        n0();
        this.o0n.flush();
    }

    private boolean mo() {
        return this.o0n == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0() {
        while (this.o0m > this.o00) {
            n(this.oo0.entrySet().iterator().next().getKey());
        }
    }

    private void no() throws IOException {
        close();
        o(this.n0);
    }

    public static /* synthetic */ int oo(o oVar) {
        oVar.ooo = 0;
        return 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.o0n == null) {
                return;
            }
            Iterator it = new ArrayList(this.oo0.values()).iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                if (mVar.oo != null) {
                    mVar.oo.m();
                }
            }
            n0();
            this.o0n.close();
            this.o0n = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String m(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder(80);
        while (true) {
            int i = inputStream.read();
            if (i == -1) {
                throw new EOFException();
            }
            if (i == 10) {
                int length = sb.length();
                if (length > 0) {
                    int i2 = length - 1;
                    if (sb.charAt(i2) == '\r') {
                        sb.setLength(i2);
                    }
                }
                return sb.toString();
            }
            sb.append((char) i);
        }
    }

    private void n() throws IOException {
        m(this.nm);
        Iterator<m> it = this.oo0.values().iterator();
        while (it.hasNext()) {
            m next = it.next();
            int i = 0;
            if (next.oo == null) {
                while (i < this.o0o) {
                    this.o0m += next.n[i];
                    i++;
                }
            } else {
                next.oo = null;
                while (i < this.o0o) {
                    m(next.o(i));
                    m(next.m(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void o0(String str) throws IOException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length < 2) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        String str2 = strArrSplit[1];
        byte b = 0;
        if (strArrSplit[0].equals(m0) && strArrSplit.length == 2) {
            this.oo0.remove(str2);
            return;
        }
        m mVar = this.oo0.get(str2);
        if (mVar == null) {
            mVar = new m(this, str2, b);
            this.oo0.put(str2, mVar);
        }
        if (!strArrSplit[0].equals(om) || strArrSplit.length != this.o0o + 2) {
            if (strArrSplit[0].equals(on) && strArrSplit.length == 2) {
                mVar.oo = new C0556o(this, mVar, b);
                return;
            } else {
                if (!strArrSplit[0].equals(mo) || strArrSplit.length != 2) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        m.o(mVar);
        mVar.oo = null;
        int length = strArrSplit.length;
        int length2 = strArrSplit.length;
        if (2 > length) {
            throw new IllegalArgumentException();
        }
        if (2 > length2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i = length - 2;
        int iMin = Math.min(i, length2 - 2);
        Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
        System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
        m.o(mVar, (String[]) objArr);
    }

    private long om() {
        return this.o00;
    }

    private synchronized long on() {
        return this.o0m;
    }

    private File oo() {
        return this.n0;
    }

    private static void oo(String str) {
        if (str.contains(" ") || str.contains("\n") || str.contains("\r")) {
            throw new IllegalArgumentException("keys must not contain spaces or newlines: \"" + str + "\"");
        }
    }

    private static <T> T[] o(T[] tArr, int i) {
        int length = tArr.length;
        if (2 > i) {
            throw new IllegalArgumentException();
        }
        if (2 <= length) {
            int i2 = i - 2;
            int iMin = Math.min(i2, length - 2);
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i2));
            System.arraycopy(tArr, 2, tArr2, 0, iMin);
            return tArr2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    private void m() throws IOException {
        String strM;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.no), 8192);
        try {
            String strM2 = m(bufferedInputStream);
            String strM3 = m(bufferedInputStream);
            String strM4 = m(bufferedInputStream);
            String strM5 = m(bufferedInputStream);
            String strM6 = m(bufferedInputStream);
            if (!n.equals(strM2) || !"1".equals(strM3) || !Integer.toString(this.nn).equals(strM4) || !Integer.toString(this.o0o).equals(strM5) || !"".equals(strM6)) {
                throw new IOException("unexpected journal header: [" + strM2 + ", " + strM3 + ", " + strM5 + ", " + strM6 + "]");
            }
            while (true) {
                try {
                    strM = m(bufferedInputStream);
                    String[] strArrSplit = strM.split(" ");
                    if (strArrSplit.length >= 2) {
                        String str = strArrSplit[1];
                        byte b = 0;
                        if (strArrSplit[0].equals(m0) && strArrSplit.length == 2) {
                            this.oo0.remove(str);
                        } else {
                            m mVar = this.oo0.get(str);
                            if (mVar == null) {
                                mVar = new m(this, str, b);
                                this.oo0.put(str, mVar);
                            }
                            if (strArrSplit[0].equals(om) && strArrSplit.length == this.o0o + 2) {
                                m.o(mVar);
                                mVar.oo = null;
                                int length = strArrSplit.length;
                                int length2 = strArrSplit.length;
                                if (2 > length) {
                                    throw new IllegalArgumentException();
                                }
                                if (2 <= length2) {
                                    int i = length - 2;
                                    int iMin = Math.min(i, length2 - 2);
                                    Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
                                    System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
                                    m.o(mVar, (String[]) objArr);
                                } else {
                                    throw new ArrayIndexOutOfBoundsException();
                                }
                            } else if (strArrSplit[0].equals(on) && strArrSplit.length == 2) {
                                mVar.oo = new C0556o(this, mVar, b);
                            } else if (!strArrSplit[0].equals(mo) || strArrSplit.length != 2) {
                                break;
                            }
                        }
                    } else {
                        throw new IOException("unexpected journal line: ".concat(strM));
                    }
                } catch (EOFException unused) {
                    o((Closeable) bufferedInputStream);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strM));
        } catch (Throwable th) {
            o((Closeable) bufferedInputStream);
            throw th;
        }
    }

    private static String o(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    String string = stringWriter.toString();
                    reader.close();
                    return string;
                }
            }
        } catch (Throwable th) {
            reader.close();
            throw th;
        }
    }

    public final synchronized boolean n(String str) {
        try {
            mm();
            oo(str);
            m mVar = this.oo0.get(str);
            if (mVar != null && mVar.oo == null) {
                for (int i = 0; i < this.o0o; i++) {
                    File fileO = mVar.o(i);
                    if (fileO.delete()) {
                        this.o0m -= mVar.n[i];
                        mVar.n[i] = 0;
                    } else {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileO)));
                    }
                }
                this.ooo++;
                this.o0n.append((CharSequence) ("REMOVE " + str + '\n'));
                this.oo0.remove(str);
                if (m0()) {
                    this.oon.submit(this.om0);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public static void o(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    private static void o(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    o(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
                }
            }
            return;
        }
        throw new IllegalArgumentException("not a directory: ".concat(String.valueOf(file)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o0() {
        try {
            Writer writer = this.o0n;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.nm), 8192);
            bufferedWriter.write(n);
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.nn));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.o0o));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (m mVar : this.oo0.values()) {
                if (mVar.oo != null) {
                    bufferedWriter.write("DIRTY " + mVar.m + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + mVar.m + mVar.o() + '\n');
                }
            }
            bufferedWriter.close();
            this.nm.renameTo(this.no);
            this.o0n = new BufferedWriter(new FileWriter(this.no, true), 8192);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static o o(File file, long j) throws IOException {
        if (j > 0) {
            o oVar = new o(file, j);
            if (oVar.no.exists()) {
                try {
                    oVar.m();
                    oVar.n();
                    oVar.o0n = new BufferedWriter(new FileWriter(oVar.no, true), 8192);
                    return oVar;
                } catch (IOException unused) {
                    oVar.close();
                    o(oVar.n0);
                }
            }
            file.mkdirs();
            o oVar2 = new o(file, j);
            oVar2.o0();
            return oVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private static String n(InputStream inputStream) {
        return o((Reader) new InputStreamReader(inputStream, mm));
    }

    public final synchronized n o(String str) throws Throwable {
        Throwable th;
        try {
            try {
                mm();
                oo(str);
                m mVar = this.oo0.get(str);
                if (mVar == null) {
                    return null;
                }
                if (!mVar.o0) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.o0o];
                for (int i = 0; i < this.o0o; i++) {
                    try {
                        try {
                            inputStreamArr[i] = new FileInputStream(mVar.o(i));
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
                this.ooo++;
                this.o0n.append((CharSequence) ("READ " + str + '\n'));
                if (m0()) {
                    this.oon.submit(this.om0);
                }
                this.o0n.flush();
                return new n(this, str, mVar.om, inputStreamArr, (byte) 0);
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

    private static void m(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public final C0556o m(String str) {
        return o(str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized C0556o o(String str, long j) {
        mm();
        oo(str);
        m mVar = this.oo0.get(str);
        if (j != -1 && (mVar == null || mVar.om != j)) {
            return null;
        }
        byte b = 0;
        if (mVar != null) {
            if (mVar.oo != null) {
                return null;
            }
        } else {
            mVar = new m(this, str, b);
            this.oo0.put(str, mVar);
        }
        C0556o c0556o = new C0556o(this, mVar, b);
        mVar.oo = c0556o;
        this.o0n.write("DIRTY " + str + '\n');
        this.o0n.flush();
        return c0556o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(C0556o c0556o, boolean z) {
        try {
            m mVar = c0556o.m;
            if (mVar.oo == c0556o) {
                if (z && !mVar.o0) {
                    for (int i = 0; i < this.o0o; i++) {
                        if (!mVar.m(i).exists()) {
                            c0556o.m();
                            throw new IllegalStateException("edit didn't create file ".concat(String.valueOf(i)));
                        }
                    }
                }
                for (int i2 = 0; i2 < this.o0o; i2++) {
                    File fileM = mVar.m(i2);
                    if (z) {
                        if (fileM.exists()) {
                            File fileO = mVar.o(i2);
                            fileM.renameTo(fileO);
                            long j = mVar.n[i2];
                            long length = fileO.length();
                            mVar.n[i2] = length;
                            this.o0m = (this.o0m - j) + length;
                        }
                    } else {
                        m(fileM);
                    }
                }
                this.ooo++;
                mVar.oo = null;
                if (!(mVar.o0 | z)) {
                    this.oo0.remove(mVar.m);
                    this.o0n.write("REMOVE " + mVar.m + '\n');
                } else {
                    m.o(mVar);
                    this.o0n.write("CLEAN " + mVar.m + mVar.o() + '\n');
                    if (z) {
                        long j2 = this.oom;
                        this.oom = 1 + j2;
                        mVar.om = j2;
                    }
                }
                this.o0n.flush();
                if (this.o0m > this.o00 || m0()) {
                    this.oon.submit(this.om0);
                }
            } else {
                throw new IllegalStateException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ String o(InputStream inputStream) {
        return o((Reader) new InputStreamReader(inputStream, mm));
    }
}
