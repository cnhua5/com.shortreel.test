package p175o000o000;

import androidx.collection.ArrayMap;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p127OoO0oOoO0o.C1249O0oooO0ooo;
import p127OoO0oOoO0o.O0Oo0O0Oo0;
import p162OooooOoooo.O0O0oO0O0o;

/* renamed from: o000ơo000ࠦơ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final C1249O0oooO0ooo f16135oOoOoOoO = new C1249O0oooO0ooo(Object.class, Object.class, Object.class, Collections.singletonList(new O0Oo0O0Oo0(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new O0O0oO0O0o(), null)), null);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ArrayMap f16136oOooOoOooO = new ArrayMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AtomicReference f16137oOooooOooo = new AtomicReference();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m16015oOOoooOOoo(Class cls, Class cls2, Class cls3, C1249O0oooO0ooo c1249O0oooO0ooo) {
        synchronized (this.f16136oOooOoOooO) {
            ArrayMap arrayMap = this.f16136oOooOoOooO;
            p180o00OOo00OO.O0Oo0O0Oo0 o0Oo0O0Oo0 = new p180o00OOo00OO.O0Oo0O0Oo0(cls, cls2, cls3);
            if (c1249O0oooO0ooo == null) {
                c1249O0oooO0ooo = f16135oOoOoOoO;
            }
            arrayMap.put(o0Oo0O0Oo0, c1249O0oooO0ooo);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m16016oOoOoOoO(C1249O0oooO0ooo c1249O0oooO0ooo) {
        return f16135oOoOoOoO.equals(c1249O0oooO0ooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C1249O0oooO0ooo m16017oOooOoOooO(Class cls, Class cls2, Class cls3) {
        C1249O0oooO0ooo c1249O0oooO0ooo;
        p180o00OOo00OO.O0Oo0O0Oo0 o0Oo0O0Oo0M16018oOooooOooo = m16018oOooooOooo(cls, cls2, cls3);
        synchronized (this.f16136oOooOoOooO) {
            c1249O0oooO0ooo = (C1249O0oooO0ooo) this.f16136oOooOoOooO.get(o0Oo0O0Oo0M16018oOooooOooo);
        }
        this.f16137oOooooOooo.set(o0Oo0O0Oo0M16018oOooooOooo);
        return c1249O0oooO0ooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p180o00OOo00OO.O0Oo0O0Oo0 m16018oOooooOooo(Class cls, Class cls2, Class cls3) {
        p180o00OOo00OO.O0Oo0O0Oo0 o0Oo0O0Oo0 = (p180o00OOo00OO.O0Oo0O0Oo0) this.f16137oOooooOooo.getAndSet(null);
        if (o0Oo0O0Oo0 == null) {
            o0Oo0O0Oo0 = new p180o00OOo00OO.O0Oo0O0Oo0();
        }
        o0Oo0O0Oo0.m16099oOooOoOooO(cls, cls2, cls3);
        return o0Oo0O0Oo0;
    }
}
