package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.zn;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.hm.gff;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver fxn;
    private fxn gff;
    private int hm = 0;
    private final LruCache<String, jz> kg;

    /* renamed from: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$1 */
    public class AnonymousClass1 extends tw {
        final /* synthetic */ Intent fxn;

        /* renamed from: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$1$1 */
        public class C02241 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ int fxn;
            final /* synthetic */ int gff;
            final /* synthetic */ int hm;
            final /* synthetic */ jz kg;
            final /* synthetic */ int rb;

            public C02241(int i, jz jzVar, int i2, int i3, int i4) {
                i = i;
                jzVar = jzVar;
                i = i2;
                i = i3;
                i = i4;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ip_error_code", i);
                    jz jzVar = jzVar;
                    if (jzVar != null) {
                        jSONObject.put("ip_is_w2a", jzVar.zu());
                    }
                    int i = i;
                    if (i > 0) {
                        if (i == 5) {
                            jSONObject.put("ip_status", i);
                            jSONObject.put("ip_exec_type", IPMiBroadcastReceiver.this.hm);
                        }
                        if (i == -2) {
                            jSONObject.put("ip_progress", i);
                        }
                    }
                    if (i < 0) {
                        jSONObject.put("ip_reason", i);
                    }
                    return jSONObject;
                } catch (Throwable th) {
                    dx.gff("IPMiBroadcastReceiver", th.getMessage());
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Intent intent) {
            super(str);
            intent = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            try {
                int intExtra = 0;
                int intExtra2 = intent.getIntExtra("errorCode", 0);
                if (intExtra2 < 0) {
                    int intExtra3 = intent.getIntExtra("reason", 0);
                    if (intExtra2 == -4 && intExtra3 == -1) {
                        return;
                    } else {
                        i = intExtra3;
                    }
                } else {
                    i = 0;
                }
                if (intExtra2 == 5) {
                    int intExtra4 = intent.getIntExtra("status", 0);
                    if (intExtra4 == -2) {
                        try {
                            intExtra = intent.getIntExtra("progress", 0);
                        } catch (Throwable unused) {
                            IPMiBroadcastReceiver.this.hm = 1;
                        }
                        if (intExtra < 100) {
                            return;
                        }
                    }
                    i2 = intExtra4;
                    i3 = intExtra;
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                String stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                fxn fxnVar = IPMiBroadcastReceiver.this.gff;
                if (intExtra2 > 0 && fxnVar != null) {
                    fxnVar.fxn(stringExtra, intExtra2);
                }
                jz jzVarFxn = IPMiBroadcastReceiver.this.fxn(stringExtra);
                if (jzVarFxn != null) {
                    gff.fxn(System.currentTimeMillis(), jzVarFxn, qhf.fxn(jzVarFxn), "ip_listener_log", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                        final /* synthetic */ int fxn;
                        final /* synthetic */ int gff;
                        final /* synthetic */ int hm;
                        final /* synthetic */ jz kg;
                        final /* synthetic */ int rb;

                        public C02241(int intExtra22, jz jzVarFxn2, int i22, int i32, int i4) {
                            i = intExtra22;
                            jzVar = jzVarFxn2;
                            i = i22;
                            i = i32;
                            i = i4;
                        }

                        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                        public JSONObject fxn() {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("ip_error_code", i);
                                jz jzVar = jzVar;
                                if (jzVar != null) {
                                    jSONObject.put("ip_is_w2a", jzVar.zu());
                                }
                                int i4 = i;
                                if (i4 > 0) {
                                    if (i4 == 5) {
                                        jSONObject.put("ip_status", i);
                                        jSONObject.put("ip_exec_type", IPMiBroadcastReceiver.this.hm);
                                    }
                                    if (i == -2) {
                                        jSONObject.put("ip_progress", i);
                                    }
                                }
                                if (i < 0) {
                                    jSONObject.put("ip_reason", i);
                                }
                                return jSONObject;
                            } catch (Throwable th) {
                                dx.gff("IPMiBroadcastReceiver", th.getMessage());
                                return null;
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                dx.gff("IPMiBroadcastReceiver", th.getMessage());
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$2 */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ Context fxn;

        public AnonymousClass2(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                IPMiBroadcastReceiver.fxn(rmu.fxn(context));
            } catch (Throwable th) {
                dx.gff("IPMiBroadcastReceiver", th.getMessage());
            }
        }
    }

    private IPMiBroadcastReceiver() {
        int i = 10;
        int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("ip_data_config", "ip_ad_cache_count", 10);
        if (iFxn > 0 && iFxn <= 200) {
            i = iFxn;
        }
        this.kg = new LruCache<>(i);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            yws.gff(new tw("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1
                final /* synthetic */ Intent fxn;

                /* renamed from: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver$1$1 */
                public class C02241 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
                    final /* synthetic */ int fxn;
                    final /* synthetic */ int gff;
                    final /* synthetic */ int hm;
                    final /* synthetic */ jz kg;
                    final /* synthetic */ int rb;

                    public C02241(int intExtra22, jz jzVarFxn2, int i22, int i32, int i4) {
                        i = intExtra22;
                        jzVar = jzVarFxn2;
                        i = i22;
                        i = i32;
                        i = i4;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("ip_error_code", i);
                            jz jzVar = jzVar;
                            if (jzVar != null) {
                                jSONObject.put("ip_is_w2a", jzVar.zu());
                            }
                            int i4 = i;
                            if (i4 > 0) {
                                if (i4 == 5) {
                                    jSONObject.put("ip_status", i);
                                    jSONObject.put("ip_exec_type", IPMiBroadcastReceiver.this.hm);
                                }
                                if (i == -2) {
                                    jSONObject.put("ip_progress", i);
                                }
                            }
                            if (i < 0) {
                                jSONObject.put("ip_reason", i);
                            }
                            return jSONObject;
                        } catch (Throwable th) {
                            dx.gff("IPMiBroadcastReceiver", th.getMessage());
                            return null;
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str, Intent intent2) {
                    super(str);
                    intent = intent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    int i4;
                    int i22;
                    int i32;
                    try {
                        int intExtra = 0;
                        int intExtra22 = intent.getIntExtra("errorCode", 0);
                        if (intExtra22 < 0) {
                            int intExtra3 = intent.getIntExtra("reason", 0);
                            if (intExtra22 == -4 && intExtra3 == -1) {
                                return;
                            } else {
                                i4 = intExtra3;
                            }
                        } else {
                            i4 = 0;
                        }
                        if (intExtra22 == 5) {
                            int intExtra4 = intent.getIntExtra("status", 0);
                            if (intExtra4 == -2) {
                                try {
                                    intExtra = intent.getIntExtra("progress", 0);
                                } catch (Throwable unused) {
                                    IPMiBroadcastReceiver.this.hm = 1;
                                }
                                if (intExtra < 100) {
                                    return;
                                }
                            }
                            i22 = intExtra4;
                            i32 = intExtra;
                        } else {
                            i22 = 0;
                            i32 = 0;
                        }
                        String stringExtra = intent.getStringExtra(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                        fxn fxnVar = IPMiBroadcastReceiver.this.gff;
                        if (intExtra22 > 0 && fxnVar != null) {
                            fxnVar.fxn(stringExtra, intExtra22);
                        }
                        jz jzVarFxn2 = IPMiBroadcastReceiver.this.fxn(stringExtra);
                        if (jzVarFxn2 != null) {
                            gff.fxn(System.currentTimeMillis(), jzVarFxn2, qhf.fxn(jzVarFxn2), "ip_listener_log", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                                final /* synthetic */ int fxn;
                                final /* synthetic */ int gff;
                                final /* synthetic */ int hm;
                                final /* synthetic */ jz kg;
                                final /* synthetic */ int rb;

                                public C02241(int intExtra222, jz jzVarFxn22, int i222, int i322, int i42) {
                                    i = intExtra222;
                                    jzVar = jzVarFxn22;
                                    i = i222;
                                    i = i322;
                                    i = i42;
                                }

                                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                                public JSONObject fxn() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("ip_error_code", i);
                                        jz jzVar = jzVar;
                                        if (jzVar != null) {
                                            jSONObject.put("ip_is_w2a", jzVar.zu());
                                        }
                                        int i42 = i;
                                        if (i42 > 0) {
                                            if (i42 == 5) {
                                                jSONObject.put("ip_status", i);
                                                jSONObject.put("ip_exec_type", IPMiBroadcastReceiver.this.hm);
                                            }
                                            if (i == -2) {
                                                jSONObject.put("ip_progress", i);
                                            }
                                        }
                                        if (i < 0) {
                                            jSONObject.put("ip_reason", i);
                                        }
                                        return jSONObject;
                                    } catch (Throwable th) {
                                        dx.gff("IPMiBroadcastReceiver", th.getMessage());
                                        return null;
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        dx.gff("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }

    public void fxn(String str, jz jzVar) {
        if (TextUtils.isEmpty(str) || jzVar == null || this.kg.get(str) != null) {
            return;
        }
        this.kg.put(str, jzVar);
    }

    public jz fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.kg.get(str);
    }

    public void fxn(fxn fxnVar) {
        this.gff = fxnVar;
    }

    public void fxn() {
        this.gff = null;
    }

    public static IPMiBroadcastReceiver fxn(Context context) {
        if (com.bytedance.sdk.openadsdk.ums.fxn.fxn("ip_data_config", "ip_link_listener", 0) == 0) {
            return null;
        }
        if (fxn == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                try {
                    if (fxn == null) {
                        fxn = new IPMiBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        if (Build.VERSION.SDK_INT >= 34 && qhf.bh(context) >= 34) {
                            context.registerReceiver(fxn, intentFilter, 2);
                        } else {
                            context.registerReceiver(fxn, intentFilter);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public static void fxn(Context context, jz jzVar) {
        zn znVarAe;
        if (fxn == null && jzVar != null && (znVarAe = jzVar.ae()) != null && znVarAe.sg()) {
            zu.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.2
                final /* synthetic */ Context fxn;

                public AnonymousClass2(Context context2) {
                    context = context2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPMiBroadcastReceiver.fxn(rmu.fxn(context));
                    } catch (Throwable th) {
                        dx.gff("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }
}
