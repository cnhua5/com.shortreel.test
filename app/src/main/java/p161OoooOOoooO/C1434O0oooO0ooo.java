package p161OoooOOoooO;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p174o000oo000o.O0OOoO0OOo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoooOƟOoooOˡƟ.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1434O0oooO0ooo implements InterfaceC1426O0o0OO0o0O {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Set f4671oOOoooOOoo = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m4055O0Oo0O0Oo0() {
        this.f4671oOOoooOOoo.clear();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public List m4056O0OooO0Ooo() {
        return O0o00O0o00.m16111O0OooO0Ooo(this.f4671oOOoooOOoo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m4057O0o00O0o00(O0OOoO0OOo o0OOoO0OOo) {
        this.f4671oOOoooOOoo.add(o0OOoO0OOo);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m4058O0o0OO0o0O(O0OOoO0OOo o0OOoO0OOo) {
        this.f4671oOOoooOOoo.remove(o0OOoO0OOo);
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public void onDestroy() {
        Iterator it = O0o00O0o00.m16111O0OooO0Ooo(this.f4671oOOoooOOoo).iterator();
        while (it.hasNext()) {
            ((O0OOoO0OOo) it.next()).onDestroy();
        }
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public void onStart() {
        Iterator it = O0o00O0o00.m16111O0OooO0Ooo(this.f4671oOOoooOOoo).iterator();
        while (it.hasNext()) {
            ((O0OOoO0OOo) it.next()).onStart();
        }
    }

    @Override // p161OoooOOoooO.InterfaceC1426O0o0OO0o0O
    public void onStop() {
        Iterator it = O0o00O0o00.m16111O0OooO0Ooo(this.f4671oOOoooOOoo).iterator();
        while (it.hasNext()) {
            ((O0OOoO0OOo) it.next()).onStop();
        }
    }
}
