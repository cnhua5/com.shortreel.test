package p120Oo0oOo0o;

import com.ss.ttvideoengine.TTVideoEngineInterface;

/* renamed from: Oo0oɈOo0oٰɈ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1203O0oOoO0oOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f3256O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f3257oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f3258oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f3259oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f3260oOooooOooo;

    public C1203O0oOoO0oOo(Object obj) {
        this(obj, -1L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1203O0oOoO0oOo)) {
            return false;
        }
        C1203O0oOoO0oOo c1203O0oOoO0oOo = (C1203O0oOoO0oOo) obj;
        return this.f3259oOooOoOooO.equals(c1203O0oOoO0oOo.f3259oOooOoOooO) && this.f3260oOooooOooo == c1203O0oOoO0oOo.f3260oOooooOooo && this.f3258oOoOoOoO == c1203O0oOoO0oOo.f3258oOoOoOoO && this.f3257oOOoooOOoo == c1203O0oOoO0oOo.f3257oOOoooOOoo && this.f3256O000oO000o == c1203O0oOoO0oOo.f3256O000oO000o;
    }

    public int hashCode() {
        return ((((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f3259oOooOoOooO.hashCode()) * 31) + this.f3260oOooooOooo) * 31) + this.f3258oOoOoOoO) * 31) + ((int) this.f3257oOOoooOOoo)) * 31) + this.f3256O000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C1203O0oOoO0oOo m2653oOooOoOooO(Object obj) {
        return this.f3259oOooOoOooO.equals(obj) ? this : new C1203O0oOoO0oOo(obj, this.f3260oOooooOooo, this.f3258oOoOoOoO, this.f3257oOOoooOOoo, this.f3256O000oO000o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m2654oOooooOooo() {
        return this.f3260oOooooOooo != -1;
    }

    public C1203O0oOoO0oOo(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public C1203O0oOoO0oOo(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public C1203O0oOoO0oOo(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    public C1203O0oOoO0oOo(C1203O0oOoO0oOo c1203O0oOoO0oOo) {
        this.f3259oOooOoOooO = c1203O0oOoO0oOo.f3259oOooOoOooO;
        this.f3260oOooooOooo = c1203O0oOoO0oOo.f3260oOooooOooo;
        this.f3258oOoOoOoO = c1203O0oOoO0oOo.f3258oOoOoOoO;
        this.f3257oOOoooOOoo = c1203O0oOoO0oOo.f3257oOOoooOOoo;
        this.f3256O000oO000o = c1203O0oOoO0oOo.f3256O000oO000o;
    }

    public C1203O0oOoO0oOo(Object obj, int i, int i2, long j, int i3) {
        this.f3259oOooOoOooO = obj;
        this.f3260oOooooOooo = i;
        this.f3258oOoOoOoO = i2;
        this.f3257oOOoooOOoo = j;
        this.f3256O000oO000o = i3;
    }
}
