package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;

/* renamed from: com.google.android.exoplayer2.O0ooOȬO0ooOࡈȬ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4785O0ooOO0ooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f10032oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f10033oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final WifiManager f10034oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public WifiManager.WifiLock f10035oOooooOooo;

    public C4785O0ooOO0ooO(Context context) {
        this.f10034oOooOoOooO = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m8332oOoOoOoO() {
        WifiManager.WifiLock wifiLock = this.f10035oOooooOooo;
        if (wifiLock == null) {
            return;
        }
        if (this.f10033oOoOoOoO && this.f10032oOOoooOOoo) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m8333oOooOoOooO(boolean z) {
        if (z && this.f10035oOooooOooo == null) {
            WifiManager wifiManager = this.f10034oOooOoOooO;
            if (wifiManager == null) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f10035oOooooOooo = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f10033oOoOoOoO = z;
        m8332oOoOoOoO();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m8334oOooooOooo(boolean z) {
        this.f10032oOOoooOOoo = z;
        m8332oOoOoOoO();
    }
}
