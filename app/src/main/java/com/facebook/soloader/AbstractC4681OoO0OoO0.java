package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;

/* renamed from: com.facebook.soloader.OoO0ƊOoO0јƊ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4681OoO0OoO0 extends com.facebook.soloader.O000oO000o implements InterfaceC4686oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String[] f9362O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Context f9363oOOoooOOoo;

    /* renamed from: com.facebook.soloader.OoO0ƊOoO0јƊ$O000oŠO000o͗Š, reason: invalid class name */
    public static abstract class O000oO000o implements Closeable {
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public abstract void mo7910O0Oo0O0Oo0(File file);

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        /* renamed from: oOOooşoOOooವş */
        public abstract oOoOoOoO[] mo7911oOOoooOOoo();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m7966oOooooOooo(oOOoooOOoo oooooooooo, byte[] bArr, File file) {
            AbstractC4672O0o0oO0o0o.m7920oOOoooOOoo("fb-UnpackingSoSource", "extracting DSO " + oooooooooo.m7968oOOoooOOoo().f9367oOOoooOOoo);
            File file2 = new File(file, oooooooooo.m7968oOOoooOOoo().f9367oOOoooOOoo);
            try {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        int iAvailable = oooooooooo.available();
                        if (iAvailable > 1) {
                            SysUtil.m8002oOOoooOOoo(randomAccessFile.getFD(), iAvailable);
                        }
                        SysUtil.m8004oOooOoOooO(randomAccessFile, oooooooooo.f9364O000oO000o, Integer.MAX_VALUE, bArr);
                        randomAccessFile.setLength(randomAccessFile.getFilePointer());
                        if (file2.setExecutable(true, false)) {
                            randomAccessFile.close();
                        } else {
                            throw new IOException("cannot make file executable: " + file2);
                        }
                    } finally {
                    }
                } catch (IOException e) {
                    AbstractC4672O0o0oO0o0o.m7923oOooooOooo("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e);
                    SysUtil.m8003oOoOoOoO(file2);
                    throw e;
                }
            } finally {
                if (file2.exists() && !file2.setWritable(false)) {
                    AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                }
            }
        }
    }

    /* renamed from: com.facebook.soloader.OoO0ƊOoO0јƊ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements Closeable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final InputStream f9364O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final oOoOoOoO f9365oOOoooOOoo;

        public oOOoooOOoo(oOoOoOoO oooooooo, InputStream inputStream) {
            this.f9365oOOoooOOoo = oooooooo;
            this.f9364O000oO000o = inputStream;
        }

        public int available() {
            return this.f9364O000oO000o.available();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f9364O000oO000o.close();
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public oOoOoOoO m7968oOOoooOOoo() {
            return this.f9365oOOoooOOoo;
        }
    }

    /* renamed from: com.facebook.soloader.OoO0ƊOoO0јƊ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final String f9366O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final String f9367oOOoooOOoo;

        public oOoOoOoO(String str, String str2) {
            this.f9367oOOoooOOoo = str;
            this.f9366O000oO000o = str2;
        }
    }

    /* renamed from: com.facebook.soloader.OoO0ƊOoO0јƊ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C4682oOooOoOooO implements FilenameFilter {
        public C4682oOooOoOooO() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return (str.equals("dso_state") || str.equals("dso_lock") || str.equals("dso_deps")) ? false : true;
        }
    }

    /* renamed from: com.facebook.soloader.OoO0ƊOoO0јƊ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC4683oOooooOooo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ File f9369O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ C4671O0o0OO0o0O f9370O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ boolean f9372oOOoooOOoo;

        public RunnableC4683oOooooOooo(boolean z, File file, C4671O0o0OO0o0O c4671O0o0OO0o0O) {
            this.f9372oOOoooOOoo = z;
            this.f9369O000oO000o = file;
            this.f9370O00ooO00oo = c4671O0o0OO0o0O;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "starting syncer worker");
            try {
                try {
                    if (this.f9372oOOoooOOoo) {
                        SysUtil.m7993O00ooO00oo(AbstractC4681OoO0OoO0.this.f9325oOooOoOooO);
                    }
                    AbstractC4681OoO0OoO0.m7957OOOoOOOo(this.f9369O000oO000o, (byte) 1, this.f9372oOOoooOOoo);
                    AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "releasing dso store lock for " + AbstractC4681OoO0OoO0.this.f9325oOooOoOooO + " (from syncer thread)");
                    this.f9370O00ooO00oo.close();
                } catch (Throwable th) {
                    AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "releasing dso store lock for " + AbstractC4681OoO0OoO0.this.f9325oOooOoOooO + " (from syncer thread)");
                    this.f9370O00ooO00oo.close();
                    throw th;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public AbstractC4681OoO0OoO0(Context context, String str) {
        super(m7955O0oO0O0oO0(context, str), 1);
        this.f9363oOOoooOOoo = context;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static boolean m7954O0o0OO0o0O(int i) {
        return (i & 2) != 0;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static File m7955O0oO0O0oO0(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + "/" + str);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static boolean m7956O0ooO0oo(int i) {
        return (i & 1) != 0;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static void m7957OOOoOOOo(File file, byte b, boolean z) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } finally {
            }
        } catch (SyncFailedException e) {
            AbstractC4672O0o0oO0o0o.m7919O0OOoO0OOo("fb-UnpackingSoSource", "state file sync failed", e);
        }
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: O000oŠO000o͗Š */
    public void mo7952O000oO000o(int i) throws IOException {
        C4671O0o0OO0o0O c4671O0o0OO0o0OM7996O0Oo0O0Oo0;
        SysUtil.m8001O0oO0O0oO0(this.f9325oOooOoOooO);
        if (!this.f9325oOooOoOooO.canWrite() && !this.f9325oOooOoOooO.setWritable(true)) {
            throw new IOException("error adding " + this.f9325oOooOoOooO.getCanonicalPath() + " write permission");
        }
        C4671O0o0OO0o0O c4671O0o0OO0o0O = null;
        try {
            try {
                c4671O0o0OO0o0OM7996O0Oo0O0Oo0 = SysUtil.m7996O0Oo0O0Oo0(this.f9325oOooOoOooO, new File(this.f9325oOooOoOooO, "dso_lock"));
            } catch (Throwable th) {
                th = th;
            }
            try {
                AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "locked dso store " + this.f9325oOooOoOooO);
                if (!this.f9325oOooOoOooO.canWrite() && !this.f9325oOooOoOooO.setWritable(true)) {
                    throw new IOException("error adding " + this.f9325oOooOoOooO.getCanonicalPath() + " write permission");
                }
                if (!m7963O0oo0O0oo0(c4671O0o0OO0o0OM7996O0Oo0O0Oo0, i)) {
                    AbstractC4672O0o0oO0o0o.m7920oOOoooOOoo("fb-UnpackingSoSource", "dso store is up-to-date: " + this.f9325oOooOoOooO);
                    c4671O0o0OO0o0O = c4671O0o0OO0o0OM7996O0Oo0O0Oo0;
                }
                if (c4671O0o0OO0o0O != null) {
                    AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "releasing dso store lock for " + this.f9325oOooOoOooO);
                    c4671O0o0OO0o0O.close();
                } else {
                    AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f9325oOooOoOooO + " (syncer thread started)");
                }
                if (!this.f9325oOooOoOooO.canWrite() || this.f9325oOooOoOooO.setWritable(false)) {
                    return;
                }
                throw new IOException("error removing " + this.f9325oOooOoOooO.getCanonicalPath() + " write permission");
            } catch (Throwable th2) {
                th = th2;
                c4671O0o0OO0o0O = c4671O0o0OO0o0OM7996O0Oo0O0Oo0;
                if (c4671O0o0OO0o0O != null) {
                    AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "releasing dso store lock for " + this.f9325oOooOoOooO);
                    c4671O0o0OO0o0O.close();
                } else {
                    AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f9325oOooOoOooO + " (syncer thread started)");
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (!this.f9325oOooOoOooO.canWrite() || this.f9325oOooOoOooO.setWritable(false)) {
                throw th3;
            }
            throw new IOException("error removing " + this.f9325oOooOoOooO.getCanonicalPath() + " write permission");
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m7958O0Oo0O0Oo0() throws IOException {
        File[] fileArrListFiles = this.f9325oOooOoOooO.listFiles(new C4682oOooOoOooO());
        if (fileArrListFiles == null) {
            throw new IOException("unable to list directory " + this.f9325oOooOoOooO);
        }
        for (File file : fileArrListFiles) {
            AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "Deleting " + file);
            SysUtil.m8003oOoOoOoO(file);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean m7959O0OooO0Ooo(byte[] bArr) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.f9325oOooOoOooO, "dso_deps"), "rw");
            try {
                if (randomAccessFile.length() != 0) {
                    int length = (int) randomAccessFile.length();
                    byte[] bArr2 = new byte[length];
                    if (randomAccessFile.read(bArr2) == length) {
                        boolean zM7960O0o00O0o00 = m7960O0o00O0o00(bArr2, bArr);
                        randomAccessFile.close();
                        return zM7960O0o00O0o00;
                    }
                    AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                }
                randomAccessFile.close();
                return true;
            } finally {
            }
        } catch (IOException e) {
            AbstractC4672O0o0oO0o0o.m7919O0OOoO0OOo("fb-UnpackingSoSource", "failed to compare whether deps changed", e);
            return true;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m7960O0o00O0o00(byte[] bArr, byte[] bArr2) {
        return !Arrays.equals(bArr, bArr2);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public byte[] mo7961O0o0oO0o0o() {
        Parcel parcelObtain = Parcel.obtain();
        O000oO000o o000oO000oMo7909O0oOOO0oOO = mo7909O0oOOO0oOO(false);
        try {
            oOoOoOoO[] ooooooooArrMo7911oOOoooOOoo = o000oO000oMo7909O0oOOO0oOO.mo7911oOOoooOOoo();
            parcelObtain.writeInt(ooooooooArrMo7911oOOoooOOoo.length);
            for (oOoOoOoO oooooooo : ooooooooArrMo7911oOOoooOOoo) {
                parcelObtain.writeString(oooooooo.f9367oOOoooOOoo);
                parcelObtain.writeString(oooooooo.f9366O000oO000o);
            }
            o000oO000oMo7909O0oOOO0oOO.close();
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            return bArrMarshall;
        } catch (Throwable th) {
            if (o000oO000oMo7909O0oOOO0oOO != null) {
                try {
                    o000oO000oMo7909O0oOOO0oOO.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public abstract O000oO000o mo7909O0oOOO0oOO(boolean z);

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void m7962O0oOoO0oOo() throws IOException {
        mo7952O000oO000o(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m7963O0oo0O0oo0(com.facebook.soloader.C4671O0o0OO0o0O r14, int r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.AbstractC4681OoO0OoO0.m7963O0oo0O0oo0(com.facebook.soloader.O0o0OŮO0o0OࢎŮ, int):boolean");
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m7964O0oooO0ooo(String[] strArr) {
        this.f9362O000oO000o = strArr;
    }

    @Override // com.facebook.soloader.InterfaceC4686oOooooOooo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7965oOooOoOooO() throws Throwable {
        try {
            C4671O0o0OO0o0O c4671O0o0OO0o0OM7996O0Oo0O0Oo0 = SysUtil.m7996O0Oo0O0Oo0(this.f9325oOooOoOooO, new File(this.f9325oOooOoOooO, "dso_lock"));
            if (c4671O0o0OO0o0OM7996O0Oo0O0Oo0 != null) {
                c4671O0o0OO0o0OM7996O0Oo0O0Oo0.close();
            }
        } catch (Exception e) {
            AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + getClass().getName() + " (" + this.f9325oOooOoOooO + "): ", e);
        }
    }
}
