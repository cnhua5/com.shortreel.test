package com.tramini.plugin.o.m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tramini.plugin.o.m.o;
import com.tramini.plugin.o.m0.m0;
import com.tramini.plugin.o.m0.mo;
import com.tramini.plugin.o.m0.o0;
import com.tramini.plugin.o.m0.om;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n {
    private static n m;
    private int m0;
    private Context n;
    boolean o = false;
    private Handler o0 = new Handler(Looper.getMainLooper());
    private BroadcastReceiver om;
    private String[] on;
    private BroadcastReceiver oo;

    /* renamed from: com.tramini.plugin.o.m.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ com.tramini.plugin.m.m o;

        public AnonymousClass1(com.tramini.plugin.m.m mVar) {
            mVar = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.tramini.plugin.o.m0.m.o().o(mVar);
        }
    }

    /* renamed from: com.tramini.plugin.o.m.n$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Context o;

        /* renamed from: com.tramini.plugin.o.m.n$2$1 */
        public class AnonymousClass1 implements com.tramini.plugin.o.oo.n {
            public AnonymousClass1() {
            }

            @Override // com.tramini.plugin.o.oo.n
            public final void o(com.tramini.plugin.m.m mVar) {
                n.this.m(mVar);
            }
        }

        public AnonymousClass2(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (com.tramini.plugin.m.n.o(context).o()) {
                com.tramini.plugin.m.n.o(context).o(new com.tramini.plugin.o.oo.n() { // from class: com.tramini.plugin.o.m.n.2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.tramini.plugin.o.oo.n
                    public final void o(com.tramini.plugin.m.m mVar) {
                        n.this.m(mVar);
                    }
                });
            }
        }
    }

    /* renamed from: com.tramini.plugin.o.m.n$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ com.tramini.plugin.m.m o;

        public AnonymousClass3(com.tramini.plugin.m.m mVar) {
            mVar = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int size;
            try {
                if (n.this.n == null) {
                    return;
                }
                try {
                    if (n.this.oo != null) {
                        m.o(n.this.n).o(n.this.oo);
                        n.this.oo = null;
                    }
                } catch (Throwable unused) {
                }
                n.this.oo = new com.tramini.plugin.o.m();
                IntentFilter intentFilter = new IntentFilter();
                com.tramini.plugin.m.m mVar = mVar;
                List<String> listOo = mVar != null ? mVar.oo() : null;
                if (listOo != null && (size = listOo.size()) > 0) {
                    for (int i = 0; i < size; i++) {
                        intentFilter.addAction(listOo.get(i));
                    }
                }
                m.o(n.this.n).o(n.this.oo, intentFilter);
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: com.tramini.plugin.o.m.n$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String o;

        public AnonymousClass4(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            mo.o(n.this.n, "tramini", o.o0.n, "");
            com.tramini.plugin.o.m0.n.n(str);
            n nVar = n.this;
            n.o(nVar, nVar.n);
        }
    }

    /* renamed from: com.tramini.plugin.o.m.n$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ String o;

        public AnonymousClass5(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                o0.o = new JSONObject(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void n(Context context) {
        this.n = context;
    }

    private static void o0() {
    }

    private void o0(Context context) {
        m(com.tramini.plugin.m.n.o(context).m());
        m(context);
    }

    public final Context m() {
        return this.n;
    }

    public final void n(String str) {
        com.tramini.plugin.o.m0.m.o.o().o(new Runnable() { // from class: com.tramini.plugin.o.m.n.5
            final /* synthetic */ String o;

            public AnonymousClass5(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    o0.o = new JSONObject(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    private void n(Runnable runnable) {
        this.o0.removeCallbacks(runnable);
    }

    public final void m(Context context) {
        com.tramini.plugin.o.m0.m.o.o().o(new Runnable() { // from class: com.tramini.plugin.o.m.n.2
            final /* synthetic */ Context o;

            /* renamed from: com.tramini.plugin.o.m.n$2$1 */
            public class AnonymousClass1 implements com.tramini.plugin.o.oo.n {
                public AnonymousClass1() {
                }

                @Override // com.tramini.plugin.o.oo.n
                public final void o(com.tramini.plugin.m.m mVar) {
                    n.this.m(mVar);
                }
            }

            public AnonymousClass2(Context context2) {
                context = context2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (com.tramini.plugin.m.n.o(context).o()) {
                    com.tramini.plugin.m.n.o(context).o(new com.tramini.plugin.o.oo.n() { // from class: com.tramini.plugin.o.m.n.2.1
                        public AnonymousClass1() {
                        }

                        @Override // com.tramini.plugin.o.oo.n
                        public final void o(com.tramini.plugin.m.m mVar) {
                            n.this.m(mVar);
                        }
                    });
                }
            }
        });
    }

    public void m(com.tramini.plugin.m.m mVar) {
        m(new Runnable() { // from class: com.tramini.plugin.o.m.n.3
            final /* synthetic */ com.tramini.plugin.m.m o;

            public AnonymousClass3(com.tramini.plugin.m.m mVar2) {
                mVar = mVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int size;
                try {
                    if (n.this.n == null) {
                        return;
                    }
                    try {
                        if (n.this.oo != null) {
                            m.o(n.this.n).o(n.this.oo);
                            n.this.oo = null;
                        }
                    } catch (Throwable unused) {
                    }
                    n.this.oo = new com.tramini.plugin.o.m();
                    IntentFilter intentFilter = new IntentFilter();
                    com.tramini.plugin.m.m mVar2 = mVar;
                    List<String> listOo = mVar2 != null ? mVar2.oo() : null;
                    if (listOo != null && (size = listOo.size()) > 0) {
                        for (int i = 0; i < size; i++) {
                            intentFilter.addAction(listOo.get(i));
                        }
                    }
                    m.o(n.this.n).o(n.this.oo, intentFilter);
                } catch (Throwable unused2) {
                }
            }
        });
    }

    public static n o() {
        if (m == null) {
            synchronized (n.class) {
                m = new n();
            }
        }
        return m;
    }

    public final boolean n() {
        return this.m0 != 1;
    }

    public final void m(String str) {
        com.tramini.plugin.o.m0.m.o.o().o(new Runnable() { // from class: com.tramini.plugin.o.m.n.4
            final /* synthetic */ String o;

            public AnonymousClass4(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                mo.o(n.this.n, "tramini", o.o0.n, "");
                com.tramini.plugin.o.m0.n.n(str);
                n nVar = n.this;
                n.o(nVar, nVar.n);
            }
        });
    }

    private void m(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.o0.post(runnable);
        }
    }

    private static void m(Runnable runnable, long j) {
        com.tramini.plugin.o.m0.m.o.o().o(runnable, j);
    }

    public final void o(Context context) {
        if (context == null) {
            return;
        }
        try {
            this.n = context.getApplicationContext();
            if (m0.o(context)) {
                Log.i("Tramini", "init intercept");
                return;
            }
            try {
                if (this.om != null) {
                    m.o(this.n).o(this.om);
                    this.om = null;
                }
            } catch (Throwable unused) {
            }
            this.om = new com.tramini.plugin.o.n();
            IntentFilter intentFilter = new IntentFilter();
            String packageName = this.n.getPackageName();
            intentFilter.addAction(om.o(packageName + packageName));
            m.o(this.n).o(this.om, intentFilter);
        } catch (Throwable unused2) {
        }
    }

    public final synchronized void o(com.tramini.plugin.m.m mVar) {
        if (this.o) {
            return;
        }
        if (mVar != null) {
            this.o = true;
            com.tramini.plugin.o.m0.m.o().o(mVar);
            o().o(new Runnable() { // from class: com.tramini.plugin.o.m.n.1
                final /* synthetic */ com.tramini.plugin.m.m o;

                public AnonymousClass1(com.tramini.plugin.m.m mVar2) {
                    mVar = mVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.tramini.plugin.o.m0.m.o().o(mVar);
                }
            }, UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
        }
    }

    public final void o(String[] strArr) {
        this.on = strArr;
    }

    public final boolean o(String str) {
        String[] strArr = this.on;
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (TextUtils.equals(str2, str)) {
                return true;
            }
        }
        return false;
    }

    public static void o(Runnable runnable) {
        com.tramini.plugin.o.m0.m.o.o().o(runnable);
    }

    public final void o(Runnable runnable, long j) {
        this.o0.postDelayed(runnable, j);
    }

    public final void o(int i) {
        this.m0 = i;
    }

    public static /* synthetic */ void o(n nVar, Context context) {
        nVar.m(com.tramini.plugin.m.n.o(context).m());
        nVar.m(context);
    }
}
