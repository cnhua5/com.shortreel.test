package p153OooOOOooOO;

import java.io.File;
import java.io.IOException;
import p185o00Oo00O.O0O0oO0O0o;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes5.dex */
public class Oo0o0Oo0o0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f4527oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0O0oO0O0o f4528oOooooOooo;

    public Oo0o0Oo0o0(String str, O0O0oO0O0o o0O0oO0O0o) {
        this.f4527oOooOoOooO = str;
        this.f4528oOooooOooo = o0O0oO0O0o;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m3852oOOoooOOoo() {
        return m3855oOooooOooo().delete();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m3853oOoOoOoO() {
        return m3855oOooooOooo().exists();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m3854oOooOoOooO() {
        try {
            return m3855oOooooOooo().createNewFile();
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Error creating marker: " + this.f4527oOooOoOooO, e);
            return false;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final File m3855oOooooOooo() {
        return this.f4528oOooooOooo.m16327O0O0oO0O0o(this.f4527oOooOoOooO);
    }
}
