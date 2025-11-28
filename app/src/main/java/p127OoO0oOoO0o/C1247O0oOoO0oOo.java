package p127OoO0oOoO0o;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p118Oo0oOOo0oO.O000oO000o;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoO0oƋOoO0oǯƋ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1247O0oOoO0oOo implements OOo0OOo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f3614O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final OOo0OOo0 f3615O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final oOooOoOooO f3616O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final O000oO000o f3617O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f3618O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f3619O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f3620oOOoooOOoo;

    /* renamed from: OoO0oƋOoO0oǯƋ.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOoooĚoOoooюĚ */
        void mo2994oOooooOooo(O000oO000o o000oO000o, C1247O0oOoO0oOo c1247O0oOoO0oOo);
    }

    public C1247O0oOoO0oOo(OOo0OOo0 oOo0OOo0, boolean z, boolean z2, O000oO000o o000oO000o, oOooOoOooO oooooooooo) {
        this.f3615O00ooO00oo = (OOo0OOo0) AbstractC6160O0OooO0Ooo.m16100O000oO000o(oOo0OOo0);
        this.f3620oOOoooOOoo = z;
        this.f3614O000oO000o = z2;
        this.f3617O0OOoO0OOo = o000oO000o;
        this.f3616O0O0oO0O0o = (oOooOoOooO) AbstractC6160O0OooO0Ooo.m16100O000oO000o(oooooooooo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m3023O000oO000o() {
        boolean z;
        synchronized (this) {
            int i = this.f3618O0Oo0O0Oo0;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f3618O0Oo0O0Oo0 = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f3616O0O0oO0O0o.mo2994oOooooOooo(this.f3617O0OOoO0OOo, this);
        }
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public Object get() {
        return this.f3615O00ooO00oo.get();
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public int getSize() {
        return this.f3615O00ooO00oo.getSize();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m3024oOOoooOOoo() {
        return this.f3620oOOoooOOoo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public OOo0OOo0 m3025oOoOoOoO() {
        return this.f3615O00ooO00oo;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Class mo3026oOooOoOooO() {
        return this.f3615O00ooO00oo.mo3026oOooOoOooO();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void m3027oOooooOooo() {
        if (this.f3619O0OooO0Ooo) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f3618O0Oo0O0Oo0++;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public synchronized void recycle() {
        if (this.f3618O0Oo0O0Oo0 > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f3619O0OooO0Ooo) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f3619O0OooO0Ooo = true;
        if (this.f3614O000oO000o) {
            this.f3615O00ooO00oo.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f3620oOOoooOOoo + ", listener=" + this.f3616O0O0oO0O0o + ", key=" + this.f3617O0OOoO0OOo + ", acquired=" + this.f3618O0Oo0O0Oo0 + ", isRecycled=" + this.f3619O0OooO0Ooo + ", resource=" + this.f3615O00ooO00oo + AbstractJsonLexerKt.END_OBJ;
    }
}
