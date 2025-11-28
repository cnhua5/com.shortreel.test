package com.thinkup.expressad.m.m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.o0.o0;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class o {
    public static int m = 10000;
    public static int m0 = 0;
    public static int mm = 2;
    public static int mn = 3;
    public static int mo = 1;
    public static final int n = 1;
    public static int n0 = 4;
    private static String nm = "RetryReportControl";
    public static int no = 5;
    public static String o = "mtg_retry_report=1";
    public static final int o0 = 2;
    private static int o0m = 0;
    private static int o0o = 0;
    public static int om = 50;
    public static int on = 600000;
    public static int oo = 3;
    private ConcurrentHashMap<String, com.thinkup.expressad.m.m.m> nn;
    private n o00;
    private BroadcastReceiver o0n;
    private final Handler oo0;

    /* renamed from: com.thinkup.expressad.m.m.o$1, reason: invalid class name */
    public class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                o.this.oo0.sendEmptyMessage(2);
            }
        }
    }

    public static class m extends Handler {
        public m(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                o.o(o.o());
            } else {
                Object obj = message.obj;
                if (obj instanceof String) {
                    o.o().o((String) obj, com.thinkup.expressad.m.m.m.o);
                }
            }
        }
    }

    /* renamed from: com.thinkup.expressad.m.m.o$o, reason: collision with other inner class name */
    public static class C0575o {
        private static o o = new o(0);

        private C0575o() {
        }
    }

    public /* synthetic */ o(byte b) {
        this();
    }

    private void n() {
        try {
            if (this.o0n == null) {
                this.o0n = new AnonymousClass1();
                Context contextOn = o0n.m().on();
                if (contextOn != null) {
                    contextOn.registerReceiver(this.o0n, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void o0() {
        Context contextOn;
        if (this.o0n == null || (contextOn = o0n.m().on()) == null) {
            return;
        }
        contextOn.unregisterReceiver(this.o0n);
    }

    private o() {
        this.nn = new ConcurrentHashMap<>();
        this.o00 = new n(om);
        this.oo0 = new m(Looper.getMainLooper());
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
        oo = oVarM.mnm();
        m = oVarM.n00() * 1000;
        on = oVarM.mnn() * 1000;
        o0o = oVarM.mno();
        o0m = oVarM.mn0();
        try {
            if (this.o0n == null) {
                this.o0n = new AnonymousClass1();
                Context contextOn = o0n.m().on();
                if (contextOn != null) {
                    contextOn.registerReceiver(this.o0n, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void m() {
        n nVar = this.o00;
        if (nVar != null) {
            Iterator<String> it = nVar.o().iterator();
            while (it.hasNext()) {
                o(it.next(), com.thinkup.expressad.m.m.m.m);
            }
        }
    }

    public static o o() {
        return C0575o.o;
    }

    private void o(String str, com.thinkup.expressad.m.m.m mVar) {
        if (this.o00 == null) {
            this.o00 = new n(om);
        }
        this.o00.o(str, mVar);
    }

    private static boolean m(int i) {
        return i == mo || i == mm;
    }

    private void o(String str) {
        Message messageObtainMessage = this.oo0.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = str;
        this.oo0.sendMessageDelayed(messageObtainMessage, m);
    }

    private static boolean n(int i) {
        return o(i) || m(i) || i == no;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str, int i) {
        String str2;
        n nVar = this.o00;
        if (nVar != null) {
            com.thinkup.expressad.m.m.m mVarM = nVar.m(str);
            this.o00.o(str);
            if (mVarM == null) {
                com.thinkup.expressad.m.m.m mVar = this.nn.get(str);
                if (mVar == null || System.currentTimeMillis() > mVar.m0() + on || mVar.on() >= oo || i == com.thinkup.expressad.m.m.m.m) {
                    return;
                }
                o(str);
                return;
            }
            if (System.currentTimeMillis() <= mVarM.m0() + on) {
                mVarM.o(i);
                this.nn.put(str, mVarM);
                if (omm.n(str) == 0) {
                    str2 = str + "?" + o;
                } else {
                    str2 = str + "&" + o;
                }
                com.thinkup.expressad.m.o.o(o0n.m().on(), mVarM.om(), mVarM.oo(), str2, mVarM.o(), mVarM.m(), mVarM.o0());
                return;
            }
            int i2 = com.thinkup.expressad.m.m.m.o;
        }
    }

    private static boolean o(int i) {
        return i == n0 || i == mn;
    }

    public final void o(String str, String str2, o0 o0Var, String str3, boolean z, boolean z2, int i) {
        if ((o(i) || m(i) || i == no) && !TextUtils.isEmpty(str)) {
            String strReplace = str.replace("?" + o, "").replace("&" + o, "");
            if (this.nn == null) {
                this.nn = new ConcurrentHashMap<>();
            }
            com.thinkup.expressad.m.m.m mVarRemove = this.nn.remove(strReplace);
            if (mVarRemove == null) {
                mVarRemove = new com.thinkup.expressad.m.m.m(str, str2);
                mVarRemove.m(i);
                mVarRemove.o(z);
                mVarRemove.m(z2);
                mVarRemove.o(o0Var);
                mVarRemove.o(str3);
            } else if (mVarRemove.n() != com.thinkup.expressad.m.m.m.m) {
                mVarRemove.m(str2);
            }
            if ((!o(i) || o0o == 0) && ((!m(i) || o0m == 0) && i != no)) {
                return;
            }
            if (System.currentTimeMillis() < mVarRemove.m0() + on) {
                if (this.o00 == null) {
                    this.o00 = new n(om);
                }
                this.o00.o(strReplace, mVarRemove);
                if (mVarRemove.n() != com.thinkup.expressad.m.m.m.o || mVarRemove.on() > oo) {
                    return;
                }
                o(strReplace);
                return;
            }
            mVarRemove.n();
        }
    }

    public static /* synthetic */ void o(o oVar) {
        n nVar = oVar.o00;
        if (nVar != null) {
            Iterator<String> it = nVar.o().iterator();
            while (it.hasNext()) {
                oVar.o(it.next(), com.thinkup.expressad.m.m.m.m);
            }
        }
    }
}
