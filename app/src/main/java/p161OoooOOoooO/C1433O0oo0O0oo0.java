package p161OoooOOoooO;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p173o000Oo000O.oOoOoOoO;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoooOƟOoooOˡƟ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1433O0oo0O0oo0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f4668oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Set f4669oOooOoOooO = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Set f4670oOooooOooo = new HashSet();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m4048O000oO000o() {
        for (oOoOoOoO oooooooo : O0o00O0o00.m16111O0OooO0Ooo(this.f4669oOooOoOooO)) {
            if (!oooooooo.mo15880O00ooO00oo() && !oooooooo.mo15879O000oO000o()) {
                oooooooo.clear();
                if (this.f4668oOoOoOoO) {
                    this.f4670oOooooOooo.add(oooooooo);
                } else {
                    oooooooo.mo15882O0Oo0O0Oo0();
                }
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m4049O00ooO00oo() {
        this.f4668oOoOoOoO = false;
        for (oOoOoOoO oooooooo : O0o00O0o00.m16111O0OooO0Ooo(this.f4669oOooOoOooO)) {
            if (!oooooooo.mo15880O00ooO00oo() && !oooooooo.isRunning()) {
                oooooooo.mo15882O0Oo0O0Oo0();
            }
        }
        this.f4670oOooooOooo.clear();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m4050O0O0oO0O0o(oOoOoOoO oooooooo) {
        this.f4669oOooOoOooO.add(oooooooo);
        if (!this.f4668oOoOoOoO) {
            oooooooo.mo15882O0Oo0O0Oo0();
            return;
        }
        oooooooo.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f4670oOooooOooo.add(oooooooo);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m4051oOOoooOOoo() {
        this.f4668oOoOoOoO = true;
        for (oOoOoOoO oooooooo : O0o00O0o00.m16111O0OooO0Ooo(this.f4669oOooOoOooO)) {
            if (oooooooo.isRunning()) {
                oooooooo.pause();
                this.f4670oOooooOooo.add(oooooooo);
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m4052oOoOoOoO() {
        this.f4668oOoOoOoO = true;
        for (oOoOoOoO oooooooo : O0o00O0o00.m16111O0OooO0Ooo(this.f4669oOooOoOooO)) {
            if (oooooooo.isRunning() || oooooooo.mo15880O00ooO00oo()) {
                oooooooo.clear();
                this.f4670oOooooOooo.add(oooooooo);
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m4053oOooOoOooO(oOoOoOoO oooooooo) {
        boolean z = true;
        if (oooooooo == null) {
            return true;
        }
        boolean zRemove = this.f4669oOooOoOooO.remove(oooooooo);
        if (!this.f4670oOooooOooo.remove(oooooooo) && !zRemove) {
            z = false;
        }
        if (z) {
            oooooooo.clear();
        }
        return z;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m4054oOooooOooo() {
        Iterator it = O0o00O0o00.m16111O0OooO0Ooo(this.f4669oOooOoOooO).iterator();
        while (it.hasNext()) {
            m4053oOooOoOooO((oOoOoOoO) it.next());
        }
        this.f4670oOooooOooo.clear();
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f4669oOooOoOooO.size() + ", isPaused=" + this.f4668oOoOoOoO + "}";
    }
}
