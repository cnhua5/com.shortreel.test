package com.bytedance.sdk.openadsdk.ud.fxn.fxn;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.zn;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.hm.rlu;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.thinkup.expressad.foundation.o0.on;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm implements bh {
    protected String fxn;
    protected int hm;
    private final WeakReference<Context> rb;
    protected boolean kg = false;
    protected final AtomicBoolean gff = new AtomicBoolean(false);
    private boolean bh = false;

    /* renamed from: com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm$1 */
    public class AnonymousClass1 extends tw {
        final /* synthetic */ boolean fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z) {
            super(str);
            z = z;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            if (z) {
                jq.fxn("oem_store", "1");
            } else {
                jq.fxn("oem_store", PerfUtils.RANDOM_ID);
            }
        }
    }

    public hm(Context context, String str) {
        this.rb = new WeakReference<>(context);
        this.fxn = str;
        "====tag===".concat(String.valueOf(str));
        if (rmu.fxn() == null) {
            rmu.kg(context);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public boolean fxn(jz jzVar) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public void gff(jz jzVar) {
        if (fxn() == null) {
            return;
        }
        if (kg(jzVar)) {
            this.gff.set(true);
            jzVar.rb(true);
            return;
        }
        if (fxn(jzVar)) {
            jzVar.rb(true);
            return;
        }
        if (fxn(jzVar, false)) {
            return;
        }
        if (hm(jzVar)) {
            jzVar.rb(true);
        } else {
            if (jzVar.bz() != null || jzVar.rhk() == null) {
                return;
            }
            yws.fxn(fxn(), jzVar.rhk(), jzVar, qhf.fxn(this.fxn), this.fxn, true);
            jzVar.rb(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public boolean hm(jz jzVar) {
        if (jzVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.bh bhVarBz = jzVar.bz();
        this.gff.set(true);
        return bhVarBz != null && fxn(fxn(), jzVar, bhVarBz.fxn(), bhVarBz.gff());
    }

    public boolean kg(jz jzVar) throws JSONException {
        com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.fxn, 1, null);
        if (jzVar.vd() == null) {
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.fxn, -1, null);
            return false;
        }
        String strFxn = jzVar.vd().fxn();
        if (TextUtils.isEmpty(strFxn)) {
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.fxn, -2, jzVar.vd().hm());
        } else {
            Uri uri = Uri.parse(strFxn);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            qhf.kg kgVarFxn = qhf.fxn(fxn(), intent);
            if (kgVarFxn.kg > 0) {
                if (!(fxn() instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                try {
                    HashMap map = new HashMap();
                    fxn(jzVar, map);
                    map.put("matched_count", Integer.valueOf(kgVarFxn.kg));
                    map.put("url", strFxn);
                    ComponentName componentName = kgVarFxn.fxn;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.fxn, "open_url_app", map);
                    fxn().startActivity(intent);
                    rlu.fxn().fxn(map).fxn(jzVar, this.fxn);
                    com.bytedance.sdk.openadsdk.hm.gff.fxn("dp_start_act_success", jzVar, this.fxn, map);
                    return true;
                } catch (Throwable th) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(on.mo, th.getMessage());
                        jSONObject.put("intent", intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.fxn, -4, jSONObject);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.fxn, -3, jSONObject2);
            }
        }
        if (this.kg && !this.gff.get()) {
            return false;
        }
        this.kg = true;
        HashMap map2 = new HashMap();
        fxn(jzVar, map2);
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.fxn, "open_fallback_url", map2);
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public void fxn(boolean z) {
        this.bh = z;
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public void fxn(int i) {
        this.hm = i;
    }

    public boolean fxn(Context context, jz jzVar, String str, String str2) {
        return fxn(context, str, str2, this.fxn, jzVar);
    }

    public static boolean fxn(Context context, String str, String str2, String str3, jz jzVar) {
        if (gff.fxn()) {
            return rb.fxn(context, str, str2, str3, jzVar);
        }
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str3, "store_open", (JSONObject) null);
                com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri uri = Uri.parse("market://details?id=".concat(str2));
                intent2.setData(uri);
                Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent2, 65536).iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(uri);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(268435456);
                        }
                        context.startActivity(intent3);
                        com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str3, "store_open", (JSONObject) null);
                        com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    public Context fxn() {
        WeakReference<Context> weakReference = this.rb;
        return (weakReference == null || weakReference.get() == null) ? rmu.fxn() : this.rb.get();
    }

    private void fxn(jz jzVar, Map<String, Object> map) {
        if (jzVar != null && jzVar.bc() == 0) {
            map.put("auto_click", Boolean.valueOf(!jzVar.ckl()));
        }
        if (jzVar != null && jzVar.bc() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.hm >= 11));
        }
        map.put("can_query_install", 1);
    }

    public boolean fxn(jz jzVar, boolean z) {
        IPMiBroadcastReceiver iPMiBroadcastReceiverFxn;
        if (jzVar != null) {
            try {
                zn znVarAe = jzVar.ae();
                if (znVarAe != null && !TextUtils.isEmpty(znVarAe.jq())) {
                    if (znVarAe.sg() && jzVar.bz() != null && !TextUtils.isEmpty(jzVar.bz().gff()) && (iPMiBroadcastReceiverFxn = IPMiBroadcastReceiver.fxn(fxn())) != null) {
                        iPMiBroadcastReceiverFxn.fxn(jzVar.bz().gff(), jzVar);
                    }
                    boolean zFxn = kg.fxn(fxn(), znVarAe.jq(), jzVar);
                    com.bytedance.sdk.openadsdk.utils.yws.kg((tw) new tw("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm.1
                        final /* synthetic */ boolean fxn;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(String str, boolean zFxn2) {
                            super(str);
                            z = zFxn2;
                        }

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            if (z) {
                                jq.fxn("oem_store", "1");
                            } else {
                                jq.fxn("oem_store", PerfUtils.RANDOM_ID);
                            }
                        }
                    });
                    return zFxn2;
                }
            } catch (Throwable th) {
                dx.gff("GPDownLoader", th.getMessage());
            }
        }
        return false;
    }
}
