package p175o000o000;

import androidx.collection.ArrayMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p180o00OOo00OO.O0Oo0O0Oo0;

/* renamed from: o000ơo000ࠦơ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AtomicReference f16133oOooOoOooO = new AtomicReference();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ArrayMap f16134oOooooOooo = new ArrayMap();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List m16013oOooOoOooO(Class cls, Class cls2, Class cls3) {
        List list;
        O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) this.f16133oOooOoOooO.getAndSet(null);
        if (o0Oo0O0Oo0 == null) {
            o0Oo0O0Oo0 = new O0Oo0O0Oo0(cls, cls2, cls3);
        } else {
            o0Oo0O0Oo0.m16099oOooOoOooO(cls, cls2, cls3);
        }
        synchronized (this.f16134oOooooOooo) {
            list = (List) this.f16134oOooooOooo.get(o0Oo0O0Oo0);
        }
        this.f16133oOooOoOooO.set(o0Oo0O0Oo0);
        return list;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16014oOooooOooo(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f16134oOooooOooo) {
            this.f16134oOooooOooo.put(new O0Oo0O0Oo0(cls, cls2, cls3), list);
        }
    }
}
