package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import com.facebook.soloader.AbstractC4681OoO0OoO0;
import com.facebook.soloader.O0o00O0o00;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipEntry;

/* renamed from: com.facebook.soloader.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4684oOoOoOoO extends O0o00O0o00 {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int f9389O0OOoO0OOo;

    /* renamed from: com.facebook.soloader.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends O0o00O0o00.C4670oOooooOooo {

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final boolean f9390O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final File f9391O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final int f9392O0OooO0Ooo;

        public oOooOoOooO(O0o00O0o00 o0o00O0o00, boolean z) {
            super(o0o00O0o00);
            this.f9390O0OOoO0OOo = z;
            this.f9391O0Oo0O0Oo0 = new File(C4684oOoOoOoO.this.f9363oOOoooOOoo.getApplicationInfo().nativeLibraryDir);
            this.f9392O0OooO0Ooo = C4684oOoOoOoO.this.f9389O0OOoO0OOo;
        }

        @Override // com.facebook.soloader.O0o00O0o00.C4670oOooooOooo
        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public O0o00O0o00.oOooOoOooO[] mo7914O0o00O0o00() {
            O0o00O0o00.oOooOoOooO[] ooooooooooArr = this.f9346oOOoooOOoo;
            if (ooooooooooArr != null) {
                return ooooooooooArr;
            }
            O0o00O0o00.oOooOoOooO[] ooooooooooArrM7913O0OooO0Ooo = m7913O0OooO0Ooo();
            this.f9346oOOoooOOoo = ooooooooooArrM7913O0OooO0Ooo;
            if (this.f9390O0OOoO0OOo) {
                AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("BackupSoSource", "Unconditonally extracting all DSOs from zip");
                return this.f9346oOOoooOOoo;
            }
            if ((this.f9392O0OooO0Ooo & 1) == 0) {
                AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("BackupSoSource", "Self-extraction preferred (PREFER_ANDROID_LIBS_DRIECTORY not set)");
                return this.f9346oOOoooOOoo;
            }
            for (O0o00O0o00.oOooOoOooO oooooooooo : ooooooooooArrM7913O0OooO0Ooo) {
                if (m8021O0oO0O0oO0(oooooooooo.f9341O00ooO00oo, oooooooooo.f9367oOOoooOOoo)) {
                    return this.f9346oOOoooOOoo;
                }
            }
            O0o00O0o00.oOooOoOooO[] ooooooooooArr2 = new O0o00O0o00.oOooOoOooO[0];
            this.f9346oOOoooOOoo = ooooooooooArr2;
            return ooooooooooArr2;
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public boolean m8021O0oO0O0oO0(ZipEntry zipEntry, String str) {
            String name = zipEntry.getName();
            File file = new File(this.f9391O0Oo0O0Oo0, str);
            try {
                if (!file.getCanonicalPath().startsWith(this.f9391O0Oo0O0Oo0.getCanonicalPath())) {
                    AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("BackupSoSource", "Not allowing consideration of " + name + ": " + str + " not in lib dir.");
                    return false;
                }
                if (!file.isFile()) {
                    AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("BackupSoSource", "Allowing consideration of " + name + ": " + str + " not in system lib dir");
                    return true;
                }
                long length = file.length();
                long size = zipEntry.getSize();
                if (length == size) {
                    AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("BackupSoSource", "Not allowing consideration of " + name + ": deferring to libdir");
                    return false;
                }
                AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("BackupSoSource", "Allowing consideration of " + file + ": sysdir file length is " + length + ", but the file is " + size + " bytes long in the APK");
                return true;
            } catch (IOException e) {
                AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("BackupSoSource", "Not allowing consideration of " + name + ": " + str + ", IOException when constructing path: " + e.toString());
                return false;
            }
        }
    }

    public C4684oOoOoOoO(Context context, File file, String str, int i) {
        super(context, str, file, "^lib/([^/]+)/([^/]+\\.so)$");
        this.f9389O0OOoO0OOo = i;
    }

    @Override // com.facebook.soloader.AbstractC4681OoO0OoO0
    /* renamed from: O0o0oůO0o0oͻů */
    public byte[] mo7961O0o0oO0o0o() throws IOException {
        File canonicalFile = this.f9339O00ooO00oo.getCanonicalFile();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            parcelObtain.writeInt(SysUtil.m7994O0O0oO0O0o(this.f9363oOOoooOOoo));
            if ((this.f9389O0OOoO0OOo & 1) == 0) {
                parcelObtain.writeByte((byte) 0);
                return parcelObtain.marshall();
            }
            String str = this.f9363oOOoooOOoo.getApplicationInfo().nativeLibraryDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            File canonicalFile2 = new File(str).getCanonicalFile();
            if (!canonicalFile2.exists()) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile2.getPath());
            parcelObtain.writeLong(canonicalFile2.lastModified());
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.facebook.soloader.AbstractC4681OoO0OoO0
    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public AbstractC4681OoO0OoO0.O000oO000o mo7909O0oOOO0oOO(boolean z) {
        return new oOooOoOooO(this, z);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public boolean m8020OOoOOOoO() throws IOException {
        oOooOoOooO oooooooooo = new oOooOoOooO(this, false);
        try {
            boolean z = oooooooooo.m7913O0OooO0Ooo().length != 0;
            oooooooooo.close();
            return z;
        } catch (Throwable th) {
            try {
                oooooooooo.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.O000oO000o, com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo7905oOoOoOoO() {
        return "BackupSoSource";
    }
}
