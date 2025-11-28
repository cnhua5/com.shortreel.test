package p273oOo00oOo00;

/* renamed from: oOo00ǦoOo00ႎǦ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6528O0OooO0Ooo implements O0o00O0o00 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final O0o00O0o00 f18215oOOoooOOoo = m18148oOooooOooo(Integer.MAX_VALUE, true, true);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f18216oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f18217oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f18218oOooooOooo;

    public C6528O0OooO0Ooo(int i, boolean z, boolean z2) {
        this.f18217oOooOoOooO = i;
        this.f18218oOooooOooo = z;
        this.f18216oOoOoOoO = z2;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O0o00O0o00 m18148oOooooOooo(int i, boolean z, boolean z2) {
        return new C6528O0OooO0Ooo(i, z, z2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6528O0OooO0Ooo)) {
            return false;
        }
        C6528O0OooO0Ooo c6528O0OooO0Ooo = (C6528O0OooO0Ooo) obj;
        return this.f18217oOooOoOooO == c6528O0OooO0Ooo.f18217oOooOoOooO && this.f18218oOooooOooo == c6528O0OooO0Ooo.f18218oOooooOooo && this.f18216oOoOoOoO == c6528O0OooO0Ooo.f18216oOoOoOoO;
    }

    public int hashCode() {
        return (this.f18217oOooOoOooO ^ (this.f18218oOooooOooo ? 4194304 : 0)) ^ (this.f18216oOoOoOoO ? 8388608 : 0);
    }

    @Override // p273oOo00oOo00.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean mo18149oOooOoOooO() {
        return this.f18218oOooooOooo;
    }
}
