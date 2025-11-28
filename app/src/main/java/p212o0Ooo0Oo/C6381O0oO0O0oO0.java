package p212o0Ooo0Oo;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: o0OoΥo0OoࢍΥ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C6381O0oO0O0oO0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f17262O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String f17263O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f17264oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Class f17265oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Method f17266oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ThreadMode f17267oOooooOooo;

    public C6381O0oO0O0oO0(Method method, Class cls, ThreadMode threadMode, int i, boolean z) {
        this.f17266oOooOoOooO = method;
        this.f17267oOooooOooo = threadMode;
        this.f17265oOoOoOoO = cls;
        this.f17264oOOoooOOoo = i;
        this.f17262O000oO000o = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6381O0oO0O0oO0)) {
            return false;
        }
        m16973oOooOoOooO();
        C6381O0oO0O0oO0 c6381O0oO0O0oO0 = (C6381O0oO0O0oO0) obj;
        c6381O0oO0O0oO0.m16973oOooOoOooO();
        return this.f17263O00ooO00oo.equals(c6381O0oO0O0oO0.f17263O00ooO00oo);
    }

    public int hashCode() {
        return this.f17266oOooOoOooO.hashCode();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final synchronized void m16973oOooOoOooO() {
        if (this.f17263O00ooO00oo == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f17266oOooOoOooO.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f17266oOooOoOooO.getName());
            sb.append('(');
            sb.append(this.f17265oOoOoOoO.getName());
            this.f17263O00ooO00oo = sb.toString();
        }
    }
}
