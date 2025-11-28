package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.AbstractC4681OoO0OoO0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: com.facebook.soloader.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4668O0OooO0Ooo extends AbstractC4681OoO0OoO0 {

    /* renamed from: com.facebook.soloader.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO extends AbstractC4681OoO0OoO0.O000oO000o {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final C4669oOooooOooo[] f9337oOOoooOOoo;

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00f7, code lost:
        
            throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r12 + "]");
         */
        /* JADX WARN: Removed duplicated region for block: B:6:0x004c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public oOooOoOooO(com.facebook.soloader.AbstractC4681OoO0OoO0 r20) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 316
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.C4668O0OooO0Ooo.oOooOoOooO.<init>(com.facebook.soloader.O0OooūO0Oooېū, com.facebook.soloader.OoO0ƊOoO0јƊ):void");
        }

        @Override // com.facebook.soloader.AbstractC4681OoO0OoO0.O000oO000o
        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public void mo7910O0Oo0O0Oo0(File file) throws IOException {
            byte[] bArr = new byte[32768];
            for (C4669oOooooOooo c4669oOooooOooo : this.f9337oOOoooOOoo) {
                FileInputStream fileInputStream = new FileInputStream(c4669oOooooOooo.f9338O00ooO00oo);
                try {
                    AbstractC4681OoO0OoO0.oOOoooOOoo oooooooooo = new AbstractC4681OoO0OoO0.oOOoooOOoo(c4669oOooooOooo, fileInputStream);
                    fileInputStream = null;
                    try {
                        m7966oOooooOooo(oooooooooo, bArr, file);
                        oooooooooo.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            }
        }

        @Override // com.facebook.soloader.AbstractC4681OoO0OoO0.O000oO000o
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public AbstractC4681OoO0OoO0.oOoOoOoO[] mo7911oOOoooOOoo() {
            return this.f9337oOOoooOOoo;
        }
    }

    /* renamed from: com.facebook.soloader.O0OooūO0Oooېū$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4669oOooooOooo extends AbstractC4681OoO0OoO0.oOoOoOoO {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final File f9338O00ooO00oo;

        public C4669oOooooOooo(String str, String str2, File file) {
            super(str, str2);
            this.f9338O00ooO00oo = file;
        }
    }

    public C4668O0OooO0Ooo(Context context, String str) {
        super(context, str);
    }

    @Override // com.facebook.soloader.AbstractC4681OoO0OoO0
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public AbstractC4681OoO0OoO0.O000oO000o mo7909O0oOOO0oOO(boolean z) {
        return new oOooOoOooO(this, this);
    }

    @Override // com.facebook.soloader.O000oO000o, com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo7905oOoOoOoO() {
        return "ExoSoSource";
    }
}
