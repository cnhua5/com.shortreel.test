package com.google.android.exoplayer2;

import android.content.Context;
import android.os.PowerManager;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;

/* renamed from: com.google.android.exoplayer2.O0oOȧO0oOɼȧ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0oOO0oO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f10020oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f10021oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final PowerManager f10022oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public PowerManager.WakeLock f10023oOooooOooo;

    public O0oOO0oO(Context context) {
        this.f10022oOooOoOooO = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m8328oOoOoOoO() {
        PowerManager.WakeLock wakeLock = this.f10023oOooooOooo;
        if (wakeLock == null) {
            return;
        }
        if (this.f10021oOoOoOoO && this.f10020oOOoooOOoo) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m8329oOooOoOooO(boolean z) {
        if (z && this.f10023oOooooOooo == null) {
            PowerManager powerManager = this.f10022oOooOoOooO;
            if (powerManager == null) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f10023oOooooOooo = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f10021oOoOoOoO = z;
        m8328oOoOoOoO();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m8330oOooooOooo(boolean z) {
        this.f10020oOOoooOOoo = z;
        m8328oOoOoOoO();
    }
}
