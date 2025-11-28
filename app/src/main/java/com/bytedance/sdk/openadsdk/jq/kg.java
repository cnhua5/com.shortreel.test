package com.bytedance.sdk.openadsdk.jq;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.rb.dgx;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg<T> implements xdg<T> {
    private final long fxn = SystemClock.elapsedRealtime();
    private final xdg<T> gff;
    private final jz hm;
    private final String kg;

    /* renamed from: com.bytedance.sdk.openadsdk.jq.kg$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.rmu.hm {
        final /* synthetic */ jz fxn;

        public AnonymousClass1(jz jzVar) {
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("load_img");
            jz jzVar = jzVar;
            if (jzVar != null) {
                fxnVar.gff(jzVar.ci(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                fxnVar.hm(qhf.gff(jzVar.va()));
            }
            fxnVar.fxn(BuildConfig.VERSION_NAME);
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.jq.kg$2 */
    public class AnonymousClass2 implements com.bytedance.sdk.openadsdk.ckl.kg {
        final /* synthetic */ long fxn;
        final /* synthetic */ int gff;
        final /* synthetic */ int kg;

        public AnonymousClass2(long j, int i, int i2) {
            j = j;
            i = i;
            i = i2;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            jSONObject.put("url", kg.this.kg);
            jSONObject.put("preload_size", i);
            jSONObject.put("local_cache", i);
            jSONObject.put("image_mode", kg.this.hm.pfi());
            jSONObject.put("use_new_img", hm.kg() ? 1 : 0);
            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("load_image_success").fxn(kg.this.hm.va()).kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.jq.kg$3 */
    public class AnonymousClass3 implements com.bytedance.sdk.openadsdk.rmu.hm {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("load_img");
            if (kg.this.hm != null) {
                fxnVar.gff(kg.this.hm.ci(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                fxnVar.hm(qhf.gff(kg.this.hm.va()));
            }
            fxnVar.fxn(BuildConfig.VERSION_NAME);
            return fxnVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.jq.kg$4 */
    public class AnonymousClass4 implements com.bytedance.sdk.openadsdk.ckl.kg {
        final /* synthetic */ long fxn;
        final /* synthetic */ Throwable gff;
        final /* synthetic */ String hm;
        final /* synthetic */ int kg;

        public AnonymousClass4(long j, int i, Throwable th, String str) {
            j = j;
            i = i;
            th = th;
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            jSONObject.put("url", kg.this.kg);
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
            Throwable th = th;
            if (th instanceof NullPointerException) {
                ApmHelper.reportCustomError("image load fail", "image_load", th);
            }
            jSONObject.put("error_message", str);
            jSONObject.put("image_mode", kg.this.hm.pfi());
            jSONObject.put("use_new_img", hm.kg() ? 1 : 0);
            return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("load_image_error").fxn(kg.this.hm.va()).kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.jq.kg$5 */
    public class AnonymousClass5 implements com.bytedance.sdk.openadsdk.rmu.hm {
        public AnonymousClass5() {
        }

        @Override // com.bytedance.sdk.openadsdk.rmu.hm
        public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
            com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
            fxnVar.kg("load_img");
            if (kg.this.hm != null) {
                fxnVar.gff(kg.this.hm.ci(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                fxnVar.hm(qhf.gff(kg.this.hm.va()));
            }
            fxnVar.fxn(BuildConfig.VERSION_NAME);
            return fxnVar;
        }
    }

    public kg(jz jzVar, String str, xdg<T> xdgVar) {
        this.gff = xdgVar;
        this.hm = jzVar;
        this.kg = str;
        if (hm.kg()) {
            com.bytedance.sdk.openadsdk.rmu.gff.fxn(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.jq.kg.1
                final /* synthetic */ jz fxn;

                public AnonymousClass1(jz jzVar2) {
                    jzVar = jzVar2;
                }

                @Override // com.bytedance.sdk.openadsdk.rmu.hm
                public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                    fxnVar.kg("load_img");
                    jz jzVar2 = jzVar;
                    if (jzVar2 != null) {
                        fxnVar.gff(jzVar2.ci(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                        fxnVar.hm(qhf.gff(jzVar.va()));
                    }
                    fxnVar.fxn(BuildConfig.VERSION_NAME);
                    return fxnVar;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.rb.xdg
    public void fxn(dgx<T> dgxVar) {
        xdg<T> xdgVar = this.gff;
        if (xdgVar != null) {
            xdgVar.fxn(dgxVar);
        }
        if (this.hm != null) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("load_image_success", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.jq.kg.2
                final /* synthetic */ long fxn;
                final /* synthetic */ int gff;
                final /* synthetic */ int kg;

                public AnonymousClass2(long j, int i, int i2) {
                    j = j;
                    i = i;
                    i = i2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                @Nullable
                public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", j);
                    jSONObject.put("url", kg.this.kg);
                    jSONObject.put("preload_size", i);
                    jSONObject.put("local_cache", i);
                    jSONObject.put("image_mode", kg.this.hm.pfi());
                    jSONObject.put("use_new_img", hm.kg() ? 1 : 0);
                    return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("load_image_success").fxn(kg.this.hm.va()).kg(jSONObject.toString());
                }
            });
            if (hm.kg()) {
                com.bytedance.sdk.openadsdk.rmu.gff.kg(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.jq.kg.3
                    public AnonymousClass3() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("load_img");
                        if (kg.this.hm != null) {
                            fxnVar.gff(kg.this.hm.ci(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                            fxnVar.hm(qhf.gff(kg.this.hm.va()));
                        }
                        fxnVar.fxn(BuildConfig.VERSION_NAME);
                        return fxnVar;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.component.rb.xdg
    public void fxn(int i, String str, @Nullable Throwable th) {
        xdg<T> xdgVar = this.gff;
        if (xdgVar != null) {
            xdgVar.fxn(i, str, th);
        }
        jz jzVar = this.hm;
        if (jzVar != null) {
            if (!TextUtils.isEmpty(qhf.fxn(jzVar))) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn("load_image_error", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.jq.kg.4
                    final /* synthetic */ long fxn;
                    final /* synthetic */ Throwable gff;
                    final /* synthetic */ String hm;
                    final /* synthetic */ int kg;

                    public AnonymousClass4(long j, int i2, Throwable th2, String str2) {
                        j = j;
                        i = i2;
                        th = th2;
                        str = str2;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.kg
                    @Nullable
                    public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", j);
                        jSONObject.put("url", kg.this.kg);
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                        Throwable th2 = th;
                        if (th2 instanceof NullPointerException) {
                            ApmHelper.reportCustomError("image load fail", "image_load", th2);
                        }
                        jSONObject.put("error_message", str);
                        jSONObject.put("image_mode", kg.this.hm.pfi());
                        jSONObject.put("use_new_img", hm.kg() ? 1 : 0);
                        return com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn("load_image_error").fxn(kg.this.hm.va()).kg(jSONObject.toString());
                    }
                });
            }
            if (hm.kg()) {
                com.bytedance.sdk.openadsdk.rmu.gff.gff(new com.bytedance.sdk.openadsdk.rmu.hm() { // from class: com.bytedance.sdk.openadsdk.jq.kg.5
                    public AnonymousClass5() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.rmu.hm
                    public com.bytedance.sdk.openadsdk.rmu.kg.fxn generatorModel() {
                        com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                        fxnVar.kg("load_img");
                        if (kg.this.hm != null) {
                            fxnVar.gff(kg.this.hm.ci(PerfUtils.NATIVE_SECURITY_SESSION_ID));
                            fxnVar.hm(qhf.gff(kg.this.hm.va()));
                        }
                        fxnVar.fxn(BuildConfig.VERSION_NAME);
                        return fxnVar;
                    }
                });
            }
        }
    }
}
