package p161OoooOOoooO;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: OoooOƟOoooOˡƟ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0o00O0o00 implements InterfaceC1425O0OooO0Ooo, LifecycleObserver {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Lifecycle f4654O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Set f4655oOOoooOOoo = new HashSet();

    public O0o00O0o00(Lifecycle lifecycle) {
        this.f4654O000oO000o = lifecycle;
        lifecycle.addObserver(this);
    }

    @Override // p161OoooOOoooO.InterfaceC1425O0OooO0Ooo
    /* renamed from: oOooOęoOooOၑę */
    public void mo4031oOooOoOooO(InterfaceC1426O0o0OO0o0O interfaceC1426O0o0OO0o0O) {
        this.f4655oOOoooOOoo.add(interfaceC1426O0o0OO0o0O);
        if (this.f4654O000oO000o.getState() == Lifecycle.State.DESTROYED) {
            interfaceC1426O0o0OO0o0O.onDestroy();
        } else if (this.f4654O000oO000o.getState().isAtLeast(Lifecycle.State.STARTED)) {
            interfaceC1426O0o0OO0o0O.onStart();
        } else {
            interfaceC1426O0o0OO0o0O.onStop();
        }
    }

    @Override // p161OoooOOoooO.InterfaceC1425O0OooO0Ooo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo4032oOooooOooo(InterfaceC1426O0o0OO0o0O interfaceC1426O0o0OO0o0O) {
        this.f4655oOOoooOOoo.remove(interfaceC1426O0o0OO0o0O);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = p180o00OOo00OO.O0o00O0o00.m16111O0OooO0Ooo(this.f4655oOOoooOOoo).iterator();
        while (it.hasNext()) {
            ((InterfaceC1426O0o0OO0o0O) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = p180o00OOo00OO.O0o00O0o00.m16111O0OooO0Ooo(this.f4655oOOoooOOoo).iterator();
        while (it.hasNext()) {
            ((InterfaceC1426O0o0OO0o0O) it.next()).onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = p180o00OOo00OO.O0o00O0o00.m16111O0OooO0Ooo(this.f4655oOOoooOOoo).iterator();
        while (it.hasNext()) {
            ((InterfaceC1426O0o0OO0o0O) it.next()).onStop();
        }
    }
}
