package com.thinkup.basead.exoplayer.m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class o0 {
    private final Context m;
    private final m n;
    n o;
    private final BroadcastReceiver o0;

    public interface m {
        void o();
    }

    public final class o extends BroadcastReceiver {
        private o() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            n nVarO = n.o(intent);
            if (nVarO.equals(o0.this.o)) {
                return;
            }
            o0 o0Var = o0.this;
            o0Var.o = nVarO;
            m unused = o0Var.n;
        }

        public /* synthetic */ o(o0 o0Var, byte b) {
            this();
        }
    }

    private o0(Context context, m mVar) {
        this.m = (Context) com.thinkup.basead.exoplayer.mn.o.o(context);
        this.n = (m) com.thinkup.basead.exoplayer.mn.o.o(mVar);
        this.o0 = m00.o >= 21 ? new o(this, (byte) 0) : null;
    }

    private void m() {
        BroadcastReceiver broadcastReceiver = this.o0;
        if (broadcastReceiver != null) {
            this.m.unregisterReceiver(broadcastReceiver);
        }
    }

    private n o() {
        BroadcastReceiver broadcastReceiver = this.o0;
        n nVarO = n.o(broadcastReceiver == null ? null : this.m.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
        this.o = nVarO;
        return nVarO;
    }
}
