package com.thinkup.core.common.n;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.thinkup.core.activity.TUGdprAuthActivity;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.NetTrafficeCallback;
import com.thinkup.core.api.TUGDPRAuthCallback;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.ooo.m00;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oom {
    private static volatile oom oo;
    Context m;
    int n;
    private final String o0 = oom.class.getSimpleName();
    final int o = -100;
    private ConcurrentHashMap<Integer, Boolean> om = new ConcurrentHashMap<>(5);

    /* renamed from: com.thinkup.core.common.n.oom$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context m;
        final /* synthetic */ TUGDPRAuthCallback o;

        public AnonymousClass1(TUGDPRAuthCallback tUGDPRAuthCallback, Context context) {
            tUGDPRAuthCallback = tUGDPRAuthCallback;
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUGdprAuthActivity.mCallback = tUGDPRAuthCallback;
            Intent intent = new Intent(context, (Class<?>) TUGdprAuthActivity.class);
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }

    /* renamed from: com.thinkup.core.common.n.oom$2 */
    public class AnonymousClass2 implements com.thinkup.core.common.n0.o0o {
        final /* synthetic */ NetTrafficeCallback o;

        public AnonymousClass2(NetTrafficeCallback netTrafficeCallback) {
            netTrafficeCallback = netTrafficeCallback;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            NetTrafficeCallback netTrafficeCallback = netTrafficeCallback;
            if (netTrafficeCallback != null) {
                netTrafficeCallback.onErrorCallback(adError.printStackTrace());
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) {
            try {
                if (!(obj instanceof JSONObject)) {
                    NetTrafficeCallback netTrafficeCallback = netTrafficeCallback;
                    if (netTrafficeCallback != null) {
                        netTrafficeCallback.onErrorCallback("There is no result.");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject = (JSONObject) obj;
                if (!jSONObject.has("is_eu")) {
                    NetTrafficeCallback netTrafficeCallback2 = netTrafficeCallback;
                    if (netTrafficeCallback2 != null) {
                        netTrafficeCallback2.onErrorCallback("There is no result.");
                        return;
                    }
                    return;
                }
                if (jSONObject.optInt("is_eu") == 1) {
                    NetTrafficeCallback netTrafficeCallback3 = netTrafficeCallback;
                    if (netTrafficeCallback3 != null) {
                        netTrafficeCallback3.onResultCallback(true);
                        return;
                    }
                    return;
                }
                NetTrafficeCallback netTrafficeCallback4 = netTrafficeCallback;
                if (netTrafficeCallback4 != null) {
                    netTrafficeCallback4.onResultCallback(false);
                }
            } catch (Throwable unused) {
                NetTrafficeCallback netTrafficeCallback5 = netTrafficeCallback;
                if (netTrafficeCallback5 != null) {
                    netTrafficeCallback5.onErrorCallback(UnityAdsConstants.Messages.MSG_INTERNAL_ERROR);
                }
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.core.common.n.oom$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ boolean m;
        final /* synthetic */ int o;

        public AnonymousClass3(int i, boolean z) {
            i = i;
            z = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!oom.this.n(i) || oom.this.m(i, z)) {
                String unused = oom.this.o0;
                oom oomVarO = oom.o(o0n.m().on());
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
                if (TextUtils.isEmpty(com.thinkup.core.common.mo.n.o().n())) {
                    if (oomVarO.n == 2 && mVarM.nnn() == 1 && mVarM.mnn() == 0) {
                        com.thinkup.core.common.oo0.oo.o(1, oomVarO.n, mVarM.nnn(), i);
                    }
                    if (oomVarO.n == 1 && mVarM.nno() == 0 && mVarM.nnn() == 0) {
                        com.thinkup.core.common.oo0.oo.o(2, oomVarO.n, mVarM.nnn(), i);
                    }
                } else {
                    com.thinkup.core.common.oo0.oo.o(3, !z ? 1 : 0, mVarM.nnn(), i);
                }
                oom.this.om.put(Integer.valueOf(i), Boolean.valueOf(z));
            }
        }
    }

    private oom(Context context) {
        this.n = 2;
        if (context != null) {
            this.m = context.getApplicationContext();
        }
        this.n = m00.m(this.m, oo0.m.o, oo0.o.o00, 2);
    }

    public final boolean n() {
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.m).m(o0n.m().o00());
        return (mVarM == null || mVarM.mno()) ? this.n != 1 : this.n == 2 ? mVarM.nnn() == 0 : mVarM.nno() == 1 ? mVarM.nn0() == 0 : this.n == 0 || mVarM.nnn() == 0;
    }

    public final boolean o0() {
        return m00.m(this.m, oo0.m.o, oo0.o.om0, -100) == 1;
    }

    public static oom o(Context context) {
        if (oo == null) {
            synchronized (oom.class) {
                try {
                    if (oo == null) {
                        oo = new oom(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oo;
    }

    public final boolean m() {
        try {
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.m).m(o0n.m().o00());
            if (mVarM != null && !mVarM.mno()) {
                if (mVarM.nnn() == 0) {
                    return true;
                }
                int iNn0 = this.n;
                if (mVarM.nno() == 1) {
                    iNn0 = mVarM.nn0();
                }
                return iNn0 == 0;
            }
            return this.n != 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void o(int i) {
        this.n = i;
        m00.o(this.m, oo0.m.o, oo0.o.o00, i);
    }

    public final boolean m(int i) {
        if (com.thinkup.core.common.mo.n.o().m()) {
            return com.thinkup.core.common.mo.n.o().o(this.m, i);
        }
        return n();
    }

    public final boolean n(int i) {
        return this.om.get(Integer.valueOf(i)) != null;
    }

    public final int o() {
        return this.n;
    }

    public final void o(Context context, TUGDPRAuthCallback tUGDPRAuthCallback) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.core.common.n.oom.1
            final /* synthetic */ Context m;
            final /* synthetic */ TUGDPRAuthCallback o;

            public AnonymousClass1(TUGDPRAuthCallback tUGDPRAuthCallback2, Context context2) {
                tUGDPRAuthCallback = tUGDPRAuthCallback2;
                context = context2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUGdprAuthActivity.mCallback = tUGDPRAuthCallback;
                Intent intent = new Intent(context, (Class<?>) TUGdprAuthActivity.class);
                intent.setFlags(268435456);
                context.startActivity(intent);
            }
        });
    }

    public final boolean m(int i, boolean z) {
        return this.om.get(Integer.valueOf(i)) == null || this.om.get(Integer.valueOf(i)).booleanValue() != z;
    }

    public final void o(NetTrafficeCallback netTrafficeCallback) {
        int iM = m00.m(this.m, oo0.m.o, oo0.o.om0, -100);
        if (iM == -100) {
            new com.thinkup.core.common.n0.o00().o(0, (com.thinkup.core.common.n0.o0o) new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.common.n.oom.2
                final /* synthetic */ NetTrafficeCallback o;

                public AnonymousClass2(NetTrafficeCallback netTrafficeCallback2) {
                    netTrafficeCallback = netTrafficeCallback2;
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadCanceled(int i) {
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadError(int i, String str, AdError adError) {
                    NetTrafficeCallback netTrafficeCallback2 = netTrafficeCallback;
                    if (netTrafficeCallback2 != null) {
                        netTrafficeCallback2.onErrorCallback(adError.printStackTrace());
                    }
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadFinish(int i, Object obj) {
                    try {
                        if (!(obj instanceof JSONObject)) {
                            NetTrafficeCallback netTrafficeCallback2 = netTrafficeCallback;
                            if (netTrafficeCallback2 != null) {
                                netTrafficeCallback2.onErrorCallback("There is no result.");
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObject = (JSONObject) obj;
                        if (!jSONObject.has("is_eu")) {
                            NetTrafficeCallback netTrafficeCallback22 = netTrafficeCallback;
                            if (netTrafficeCallback22 != null) {
                                netTrafficeCallback22.onErrorCallback("There is no result.");
                                return;
                            }
                            return;
                        }
                        if (jSONObject.optInt("is_eu") == 1) {
                            NetTrafficeCallback netTrafficeCallback3 = netTrafficeCallback;
                            if (netTrafficeCallback3 != null) {
                                netTrafficeCallback3.onResultCallback(true);
                                return;
                            }
                            return;
                        }
                        NetTrafficeCallback netTrafficeCallback4 = netTrafficeCallback;
                        if (netTrafficeCallback4 != null) {
                            netTrafficeCallback4.onResultCallback(false);
                        }
                    } catch (Throwable unused) {
                        NetTrafficeCallback netTrafficeCallback5 = netTrafficeCallback;
                        if (netTrafficeCallback5 != null) {
                            netTrafficeCallback5.onErrorCallback(UnityAdsConstants.Messages.MSG_INTERNAL_ERROR);
                        }
                    }
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadStart(int i) {
                }
            });
            return;
        }
        if (iM == 1) {
            if (netTrafficeCallback2 != null) {
                netTrafficeCallback2.onResultCallback(true);
            }
        } else if (netTrafficeCallback2 != null) {
            netTrafficeCallback2.onResultCallback(false);
        }
    }

    public final void o(int i, boolean z) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.n.oom.3
            final /* synthetic */ boolean m;
            final /* synthetic */ int o;

            public AnonymousClass3(int i2, boolean z2) {
                i = i2;
                z = z2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (!oom.this.n(i) || oom.this.m(i, z)) {
                    String unused = oom.this.o0;
                    oom oomVarO = oom.o(o0n.m().on());
                    com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
                    if (TextUtils.isEmpty(com.thinkup.core.common.mo.n.o().n())) {
                        if (oomVarO.n == 2 && mVarM.nnn() == 1 && mVarM.mnn() == 0) {
                            com.thinkup.core.common.oo0.oo.o(1, oomVarO.n, mVarM.nnn(), i);
                        }
                        if (oomVarO.n == 1 && mVarM.nno() == 0 && mVarM.nnn() == 0) {
                            com.thinkup.core.common.oo0.oo.o(2, oomVarO.n, mVarM.nnn(), i);
                        }
                    } else {
                        com.thinkup.core.common.oo0.oo.o(3, !z ? 1 : 0, mVarM.nnn(), i);
                    }
                    oom.this.om.put(Integer.valueOf(i), Boolean.valueOf(z));
                }
            }
        }, 2);
    }
}
