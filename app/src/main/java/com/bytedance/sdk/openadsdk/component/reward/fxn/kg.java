package com.bytedance.sdk.openadsdk.component.reward.fxn;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.zn;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    private static final SparseArray<WeakReference<jz>> fxn = new SparseArray<>();

    public static void fxn(fxn fxnVar, Intent intent, Bundle bundle) {
        fxn(intent, fxnVar);
        fxn(bundle, fxnVar);
    }

    public static jz fxn(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.rlu.hm.kg kgVar) {
        if (!com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            com.bytedance.sdk.openadsdk.core.model.fxn fxnVarKg = zn.fxn().kg(zn.fxn(intent));
            jzVarDgx = fxnVarKg != null ? fxnVarKg.dgx() : null;
            if (kgVar != null) {
                kgVar.fxn(bundle);
            }
            zn.fxn().rb();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    jzVarDgx = com.bytedance.sdk.openadsdk.core.model.fxn.kg(new JSONObject(stringExtra)).dgx();
                }
            } catch (Exception e) {
                dx.fxn("TTAD.RFDM", "", e);
            }
        }
        if (bundle != null) {
            try {
                WeakReference<jz> weakReference = fxn.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    jzVarDgx = weakReference.get();
                }
            } catch (Throwable th) {
                dx.fxn("TTAD.RFDM", "", th);
            }
        }
        if (jzVarDgx != null) {
            jzVarDgx.fxn(jzVarDgx.ln(), 7);
        }
        return jzVarDgx;
    }

    public static void fxn(Intent intent, fxn fxnVar) {
        if (intent == null) {
            return;
        }
        fxnVar.bx.gff(intent.getBooleanExtra("video_is_cached", false));
        fxnVar.np = intent.getStringExtra("multi_process_listener_key");
        fxnVar.hb = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void fxn(Bundle bundle, fxn fxnVar) {
        if (bundle == null) {
            return;
        }
        fxnVar.np = bundle.getString("multi_process_listener_key");
        fxnVar.bx.gff(bundle.getBoolean("video_is_cached", false));
        fxnVar.pjf = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            fxnVar.bx.kg(bundle.getLong("video_current", 0L));
        }
        fxnVar.fxn(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void fxn(fxn fxnVar, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            jz jzVar = fxnVar.kg;
            fxn.append(jzVar.hashCode(), new WeakReference<>(jzVar));
            bundle.putInt("meta_tmp", jzVar.hashCode());
            bundle.putString("multi_process_listener_key", fxnVar.np);
            bundle.putBoolean("video_is_cached", fxnVar.bx.ci());
            bundle.putLong("video_current", fxnVar.bx.mvp());
            bundle.putBoolean("is_mute", fxnVar.pjf);
            bundle.putBoolean("has_show_skip_btn", fxnVar.zz);
        } catch (Throwable th) {
            dx.fxn("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    public static void fxn(jz jzVar, Intent intent, Bundle bundle) {
        if (bundle == null || jzVar == null) {
            return;
        }
        try {
            fxn.append(jzVar.hashCode(), new WeakReference<>(jzVar));
            bundle.putInt("meta_tmp", jzVar.hashCode());
            if (intent != null) {
                bundle.putString("multi_process_listener_key", intent.getStringExtra("multi_process_listener_key"));
                bundle.putBoolean("video_is_cached", intent.getBooleanExtra("video_is_cached", false));
            }
        } catch (Throwable th) {
            dx.fxn("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void fxn(android.content.Intent r2, android.app.Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.fxn r5, java.lang.String r6) {
        /*
            if (r3 != 0) goto L8
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r2.addFlags(r3)
            goto L1d
        L8:
            android.view.WindowManager r3 = r3.getWindowManager()     // Catch: java.lang.Exception -> L15
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch: java.lang.Exception -> L15
            int r3 = r3.getRotation()     // Catch: java.lang.Exception -> L15
            goto L1e
        L15:
            r3 = move-exception
            java.lang.String r0 = "TTAD.RFDM"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.dx.fxn(r0, r1, r3)
        L1d:
            r3 = 0
        L1e:
            java.lang.String r0 = "orientation_angle"
            r2.putExtra(r0, r3)
            java.lang.String r3 = "video_is_cached"
            r2.putExtra(r3, r4)
            boolean r3 = com.bytedance.sdk.openadsdk.multipro.kg.gff()
            if (r3 == 0) goto L44
            org.json.JSONObject r3 = r5.rlu()
            if (r3 != 0) goto L35
            return
        L35:
            java.lang.String r4 = "multi_process_ad_info"
            java.lang.String r3 = r3.toString()
            r2.putExtra(r4, r3)
            java.lang.String r3 = "multi_process_listener_key"
            r2.putExtra(r3, r6)
            return
        L44:
            com.bytedance.sdk.openadsdk.core.zn r3 = com.bytedance.sdk.openadsdk.core.zn.fxn()
            r3.rb()
            com.bytedance.sdk.openadsdk.core.zn r3 = com.bytedance.sdk.openadsdk.core.zn.fxn()
            int r3 = r3.fxn(r5)
            java.lang.String r4 = "meta_index"
            r2.putExtra(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.fxn.kg.fxn(android.content.Intent, android.app.Activity, boolean, com.bytedance.sdk.openadsdk.core.model.fxn, java.lang.String):void");
    }
}
