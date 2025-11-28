package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.facebook.soloader.O000oŠO000o͗Š */
/* loaded from: classes4.dex */
public class O000oO000o extends Oo0o0Oo0o0 {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final List f9324oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final File f9325oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final int f9326oOooooOooo;

    public O000oO000o(File file, int i) {
        this(file, i, new String[0]);
    }

    /* renamed from: O00ooťO00ooӂť */
    public File m7902O00ooO00oo(String str) {
        File file = new File(this.f9325oOooOoOooO, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int m7903O0O0oO0O0o(String str, int i, File file, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.f9385oOooooOooo == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        if (this.f9324oOoOoOoO.contains(str)) {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", str + " is on the denyList, skip loading from " + file.getCanonicalPath());
            return 0;
        }
        File fileM7902O00ooO00oo = m7902O00ooO00oo(str);
        if (fileM7902O00ooO00oo == null) {
            AbstractC4672O0o0oO0o0o.m7917O00ooO00oo("SoLoader", str + " file not found on " + file.getCanonicalPath());
            return 0;
        }
        String canonicalPath = fileM7902O00ooO00oo.getCanonicalPath();
        AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", str + " file found at " + canonicalPath);
        if ((i & 1) != 0 && (this.f9326oOooooOooo & 2) != 0) {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", str + " loaded implicitly");
            return 2;
        }
        if ((this.f9326oOooooOooo & 1) != 0) {
            O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo(fileM7902O00ooO00oo);
            try {
                AbstractC4675O0oOoO0oOo.m7938O0OOoO0OOo(str, o0OOoO0OOo, i, threadPolicy);
                o0OOoO0OOo.close();
            } catch (Throwable th) {
                try {
                    o0OOoO0OOo.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            AbstractC4672O0o0oO0o0o.m7922oOooOoOooO("SoLoader", "Not resolving dependencies for " + str);
        }
        try {
            SoLoader.f9385oOooooOooo.mo7945oOooOoOooO(canonicalPath, i);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            throw AbstractC4679Oo0OoOo0Oo.m7951oOooooOooo(str, e);
        }
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOOooşoOOooವş */
    public int mo7904oOOoooOOoo(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return m7903O0O0oO0O0o(str, i, this.f9325oOooOoOooO, threadPolicy);
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    /* renamed from: oOoOŞoOoO๓Ş */
    public String mo7905oOoOoOoO() {
        return "DirectorySoSource";
    }

    @Override // com.facebook.soloader.Oo0o0Oo0o0
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.f9325oOooOoOooO.getCanonicalPath());
        } catch (IOException unused) {
            name = this.f9325oOooOoOooO.getName();
        }
        return mo7905oOoOoOoO() + "[root = " + name + " flags = " + this.f9326oOooooOooo + AbstractJsonLexerKt.END_LIST;
    }

    public O000oO000o(File file, int i, String[] strArr) {
        this.f9325oOooOoOooO = file;
        this.f9326oOooooOooo = i;
        this.f9324oOoOoOoO = Arrays.asList(strArr);
    }
}
