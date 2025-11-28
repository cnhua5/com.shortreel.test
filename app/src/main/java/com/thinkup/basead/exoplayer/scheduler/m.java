package com.thinkup.basead.exoplayer.scheduler;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import com.thinkup.basead.exoplayer.mn.m00;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class m {
    private static final String o = "RequirementsWatcher";
    private final Context m;
    private final n n;
    private final com.thinkup.basead.exoplayer.scheduler.o o0;
    private boolean om;
    private o on;
    private C0482m oo;

    /* renamed from: com.thinkup.basead.exoplayer.scheduler.m$m, reason: collision with other inner class name */
    public class C0482m extends BroadcastReceiver {
        private C0482m() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            Objects.toString(m.this);
            intent.getAction();
            m.this.o(false);
        }

        public /* synthetic */ C0482m(m mVar, byte b) {
            this();
        }
    }

    public interface n {
        void m();

        void o();
    }

    @RequiresApi(api = 21)
    public final class o extends ConnectivityManager.NetworkCallback {
        private o() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            super.onAvailable(network);
            Objects.toString(m.this);
            m.this.o(false);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            super.onLost(network);
            Objects.toString(m.this);
            m.this.o(false);
        }

        public /* synthetic */ o(m mVar, byte b) {
            this();
        }
    }

    private m(Context context, n nVar, com.thinkup.basead.exoplayer.scheduler.o oVar) {
        this.o0 = oVar;
        this.n = nVar;
        this.m = context.getApplicationContext();
        toString();
    }

    private void m() {
        this.m.unregisterReceiver(this.oo);
        this.oo = null;
        if (this.on != null && m00.o >= 21) {
            ((ConnectivityManager) this.m.getSystemService("connectivity")).unregisterNetworkCallback(this.on);
            this.on = null;
        }
        toString();
    }

    private com.thinkup.basead.exoplayer.scheduler.o n() {
        return this.o0;
    }

    @TargetApi(23)
    private void o0() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.m.getSystemService("connectivity");
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(16).build();
        o oVar = new o(this, (byte) 0);
        this.on = oVar;
        connectivityManager.registerNetworkCallback(networkRequestBuild, oVar);
    }

    private static void om() {
    }

    private static /* synthetic */ void on() {
    }

    private void oo() {
        if (m00.o >= 21) {
            ((ConnectivityManager) this.m.getSystemService("connectivity")).unregisterNetworkCallback(this.on);
            this.on = null;
        }
    }

    public final String toString() {
        return super.toString();
    }

    private void o() {
        com.thinkup.basead.exoplayer.mn.o.o(Looper.myLooper());
        o(true);
        IntentFilter intentFilter = new IntentFilter();
        byte b = 0;
        if (this.o0.o() != 0) {
            if (m00.o >= 23) {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.m.getSystemService("connectivity");
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(16).build();
                o oVar = new o(this, b);
                this.on = oVar;
                connectivityManager.registerNetworkCallback(networkRequestBuild, oVar);
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.o0.m()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.o0.n()) {
            if (m00.o >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        C0482m c0482m = new C0482m(this, b);
        this.oo = c0482m;
        this.m.registerReceiver(c0482m, intentFilter, null, new Handler());
        toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(boolean z) {
        boolean zO = this.o0.o(this.m);
        if (z || zO != this.om) {
            this.om = zO;
        }
    }
}
