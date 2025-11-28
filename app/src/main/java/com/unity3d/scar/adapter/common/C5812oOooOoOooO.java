package com.unity3d.scar.adapter.common;

/* renamed from: com.unity3d.scar.adapter.common.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C5812oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f15186oOooOoOooO = 0;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Runnable f15187oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m13370oOOoooOOoo() {
        Runnable runnable;
        if (this.f15186oOooOoOooO > 0 || (runnable = this.f15187oOooooOooo) == null) {
            return;
        }
        runnable.run();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m13371oOoOoOoO(Runnable runnable) {
        this.f15187oOooooOooo = runnable;
        m13370oOOoooOOoo();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m13372oOooOoOooO() {
        this.f15186oOooOoOooO++;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void m13373oOooooOooo() {
        this.f15186oOooOoOooO--;
        m13370oOOoooOOoo();
    }
}
