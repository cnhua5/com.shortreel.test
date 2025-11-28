package p109Oo0OOo0O;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import com.google.android.exoplayer2.scheduler.Requirements;
import p109Oo0OOo0O.C1162oOooOoOooO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0OɇOo0Oঔɇ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1162oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public C1163oOooooOooo f2837O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f2838O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public oOOoooOOoo f2839O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Handler f2840oOOoooOOoo = AbstractC6462OooOoOooOo.m17602Oo00oOo00o();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Requirements f2841oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f2842oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOoOoOoO f2843oOooooOooo;

    /* renamed from: Oo0OɇOo0Oঔɇ.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public final class oOOoooOOoo extends ConnectivityManager.NetworkCallback {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f2845oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean f2846oOooooOooo;

        public oOOoooOOoo() {
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static /* synthetic */ void m2288oOooOoOooO(oOOoooOOoo oooooooooo) {
            if (C1162oOooOoOooO.this.f2839O0O0oO0O0o != null) {
                C1162oOooOoOooO.this.m2283O0O0oO0O0o();
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static /* synthetic */ void m2289oOooooOooo(oOOoooOOoo oooooooooo) {
            if (C1162oOooOoOooO.this.f2839O0O0oO0O0o != null) {
                C1162oOooOoOooO.this.m2281O000oO000o();
            }
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final void m2290oOOoooOOoo() {
            C1162oOooOoOooO.this.f2840oOOoooOOoo.post(new Runnable() { // from class: Oo0OɇOo0Oঔɇ.oOoOŞoOoO๓Ş
                @Override // java.lang.Runnable
                public final void run() {
                    C1162oOooOoOooO.oOOoooOOoo.m2288oOooOoOooO(this.f2836oOOoooOOoo);
                }
            });
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final void m2291oOoOoOoO() {
            C1162oOooOoOooO.this.f2840oOOoooOOoo.post(new Runnable() { // from class: Oo0OɇOo0Oঔɇ.oOoooĚoOoooюĚ
                @Override // java.lang.Runnable
                public final void run() {
                    C1162oOooOoOooO.oOOoooOOoo.m2289oOooooOooo(this.f2848oOOoooOOoo);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            m2291oOoOoOoO();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z) {
            if (z) {
                return;
            }
            m2290oOOoooOOoo();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f2845oOooOoOooO && this.f2846oOooooOooo == zHasCapability) {
                if (zHasCapability) {
                    m2290oOOoooOOoo();
                }
            } else {
                this.f2845oOooOoOooO = true;
                this.f2846oOooooOooo = zHasCapability;
                m2291oOoOoOoO();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            m2291oOoOoOoO();
        }
    }

    /* renamed from: Oo0OɇOo0Oঔɇ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę */
        void mo2136oOooOoOooO(C1162oOooOoOooO c1162oOooOoOooO, int i);
    }

    /* renamed from: Oo0OɇOo0Oঔɇ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C1163oOooooOooo extends BroadcastReceiver {
        public C1163oOooooOooo() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C1162oOooOoOooO.this.m2281O000oO000o();
        }
    }

    public C1162oOooOoOooO(Context context, oOoOoOoO oooooooo, Requirements requirements) {
        this.f2842oOooOoOooO = context.getApplicationContext();
        this.f2843oOooooOooo = oooooooo;
        this.f2841oOoOoOoO = requirements;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m2281O000oO000o() {
        int iM9758O000oO000o = this.f2841oOoOoOoO.m9758O000oO000o(this.f2842oOooOoOooO);
        if (this.f2838O00ooO00oo != iM9758O000oO000o) {
            this.f2838O00ooO00oo = iM9758O000oO000o;
            this.f2843oOooooOooo.mo2136oOooOoOooO(this, iM9758O000oO000o);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Requirements m2282O00ooO00oo() {
        return this.f2841oOoOoOoO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m2283O0O0oO0O0o() {
        if ((this.f2838O00ooO00oo & 3) == 0) {
            return;
        }
        m2281O000oO000o();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m2284O0OOoO0OOo() {
        ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC6466oOooOoOooO.m17693O000oO000o((ConnectivityManager) this.f2842oOooOoOooO.getSystemService("connectivity"));
        oOOoooOOoo oooooooooo = new oOOoooOOoo();
        this.f2839O0O0oO0O0o = oooooooooo;
        connectivityManager.registerDefaultNetworkCallback(oooooooooo);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int m2285O0Oo0O0Oo0() {
        this.f2838O00ooO00oo = this.f2841oOoOoOoO.m9758O000oO000o(this.f2842oOooOoOooO);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f2841oOoOoOoO.m9764O0oOoO0oOo()) {
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24) {
                m2284O0OOoO0OOo();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f2841oOoOoOoO.m9760O0O0oO0O0o()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f2841oOoOoOoO.m9763O0o0oO0o0o()) {
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f2841oOoOoOoO.m9766O0oooO0ooo()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        C1163oOooooOooo c1163oOooooOooo = new C1163oOooooOooo();
        this.f2837O000oO000o = c1163oOooooOooo;
        this.f2842oOooOoOooO.registerReceiver(c1163oOooooOooo, intentFilter, null, this.f2840oOOoooOOoo);
        return this.f2838O00ooO00oo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m2286O0OooO0Ooo() {
        this.f2842oOooOoOooO.unregisterReceiver((BroadcastReceiver) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2837O000oO000o));
        this.f2837O000oO000o = null;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 24 || this.f2839O0O0oO0O0o == null) {
            return;
        }
        m2287O0o00O0o00();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m2287O0o00O0o00() {
        ((ConnectivityManager) AbstractC6466oOooOoOooO.m17693O000oO000o((ConnectivityManager) this.f2842oOooOoOooO.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2839O0O0oO0O0o));
        this.f2839O0O0oO0O0o = null;
    }
}
