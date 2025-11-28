package p325ooo0ooo0;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p153OooOOOooOO.O0Oo0O0Oo0;
import p303oo0ooo0o.O00ooO00oo;
import p325ooo0ooo0.O0O0oO0O0o;

/* renamed from: ooo0ɴooo0นɴ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0OOoO0OOo implements oOoOoOoO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Charset f19173oOOoooOOoo = Charset.forName("UTF-8");

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public O0O0oO0O0o f19174oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final File f19175oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f19176oOooooOooo;

    /* renamed from: ooo0ɴooo0นɴ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements O0O0oO0O0o.oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ byte[] f19178oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ int[] f19179oOooooOooo;

        public oOooOoOooO(byte[] bArr, int[] iArr) {
            this.f19178oOooOoOooO = bArr;
            this.f19179oOooooOooo = iArr;
        }

        @Override // p325ooo0ooo0.O0O0oO0O0o.oOOoooOOoo
        /* renamed from: oOooOęoOooOၑę */
        public void mo19130oOooOoOooO(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.f19178oOooOoOooO, this.f19179oOooooOooo[0], i);
                int[] iArr = this.f19179oOooooOooo;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    /* renamed from: ooo0ɴooo0นɴ.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6689oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final byte[] f19180oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f19181oOooooOooo;

        public C6689oOooooOooo(byte[] bArr, int i) {
            this.f19180oOooOoOooO = bArr;
            this.f19181oOooooOooo = i;
        }
    }

    public O0OOoO0OOo(File file, int i) {
        this.f19175oOooOoOooO = file;
        this.f19176oOooooOooo = i;
    }

    @Override // p325ooo0ooo0.oOoOoOoO
    /* renamed from: O000oŠO000o͗Š */
    public String mo19079O000oO000o() {
        byte[] bArrMo19082oOooOoOooO = mo19082oOooOoOooO();
        if (bArrMo19082oOooOoOooO != null) {
            return new String(bArrMo19082oOooOoOooO, f19173oOOoooOOoo);
        }
        return null;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m19131O00ooO00oo(long j, String str) {
        if (this.f19174oOoOoOoO == null) {
            return;
        }
        if (str == null) {
            str = AbstractJsonLexerKt.NULL;
        }
        try {
            int i = this.f19176oOooooOooo / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.f19174oOoOoOoO.m19114O0o00O0o00(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f19173oOOoooOOoo));
            while (!this.f19174oOoOoOoO.m19119Oo0OoOo0Oo() && this.f19174oOoOoOoO.m19127OooooOoooo() > this.f19176oOooooOooo) {
                this.f19174oOoOoOoO.m19123Ooo0oOoo0o();
            }
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("There was a problem writing to the Crashlytics log.", e);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final C6689oOooooOooo m19132O0O0oO0O0o() {
        if (!this.f19175oOooOoOooO.exists()) {
            return null;
        }
        m19133O0OOoO0OOo();
        O0O0oO0O0o o0O0oO0O0o = this.f19174oOoOoOoO;
        if (o0O0oO0O0o == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[o0O0oO0O0o.m19127OooooOoooo()];
        try {
            this.f19174oOoOoOoO.m19118Oo00oOo00o(new oOooOoOooO(bArr, iArr));
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new C6689oOooooOooo(bArr, iArr[0]);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m19133O0OOoO0OOo() {
        if (this.f19174oOoOoOoO == null) {
            try {
                this.f19174oOoOoOoO = new O0O0oO0O0o(this.f19175oOooOoOooO);
            } catch (IOException e) {
                O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Could not open log file: " + this.f19175oOooOoOooO, e);
            }
        }
    }

    @Override // p325ooo0ooo0.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public void mo19080oOOoooOOoo() throws IOException {
        O0Oo0O0Oo0.m3733O00ooO00oo(this.f19174oOoOoOoO, "There was a problem closing the Crashlytics log file.");
        this.f19174oOoOoOoO = null;
    }

    @Override // p325ooo0ooo0.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo19081oOoOoOoO(long j, String str) {
        m19133O0OOoO0OOo();
        m19131O00ooO00oo(j, str);
    }

    @Override // p325ooo0ooo0.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public byte[] mo19082oOooOoOooO() {
        C6689oOooooOooo c6689oOooooOoooM19132O0O0oO0O0o = m19132O0O0oO0O0o();
        if (c6689oOooooOoooM19132O0O0oO0O0o == null) {
            return null;
        }
        int i = c6689oOooooOoooM19132O0O0oO0O0o.f19181oOooooOooo;
        byte[] bArr = new byte[i];
        System.arraycopy(c6689oOooooOoooM19132O0O0oO0O0o.f19180oOooOoOooO, 0, bArr, 0, i);
        return bArr;
    }

    @Override // p325ooo0ooo0.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo19083oOooooOooo() throws IOException {
        mo19080oOOoooOOoo();
        this.f19175oOooOoOooO.delete();
    }
}
