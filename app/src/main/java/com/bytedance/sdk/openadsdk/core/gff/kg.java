package com.bytedance.sdk.openadsdk.core.gff;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.gff.gff;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.mvp;
import com.bytedance.sdk.openadsdk.core.model.xdg;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg extends gff {
    private static int ils = Integer.MIN_VALUE;
    protected final jz bh;
    protected com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh ckl;
    protected fxn dgx;
    private String fxn;
    private boolean gff;
    protected mvp hie;
    protected Context hm;
    protected com.bytedance.sdk.openadsdk.core.jq.kg je;
    protected WeakReference<View> jq;
    private WeakReference<Activity> kg;
    protected PAGNativeAd mvp;
    public xdg rb;
    protected com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff rlu;
    protected com.bytedance.sdk.openadsdk.core.hm.fxn rmu;

    /* renamed from: sg */
    protected final String f20110sg;
    protected final int tw;
    protected int ud;
    protected Map<String, Object> xdg;
    protected boolean zu;

    public interface fxn {
        void fxn(View view, int i);
    }

    public kg(@NonNull Context context, @NonNull jz jzVar, @NonNull String str, int i) {
        this.zu = false;
        this.ud = 0;
        this.gff = false;
        this.hm = context;
        this.bh = jzVar;
        this.f20110sg = str;
        this.tw = i;
    }

    public boolean fxn(mvp mvpVar, Map<String, Object> map) {
        return false;
    }

    public void gff(int i) {
        this.ke = i;
    }

    public View hm() {
        WeakReference<Activity> weakReference = this.kg;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.kg.get().findViewById(R.id.content);
    }

    public void kg(int i) {
        this.mve = i;
    }

    public void rb(boolean z) {
        this.zu = z;
    }

    public static boolean kg(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || fxn(view.getContext()) == view.getId() || com.bytedance.sdk.openadsdk.utils.xdg.uz == view.getId() || com.bytedance.sdk.openadsdk.utils.xdg.pfi == view.getId();
    }

    public void fxn(com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh bhVar) {
        this.ckl = bhVar;
    }

    public String rb() {
        return this.fxn;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.jq.kg kgVar) {
        this.je = kgVar;
    }

    public void hm(int i) {
        this.ud = i;
    }

    public void fxn(PAGNativeAd pAGNativeAd) {
        this.mvp = pAGNativeAd;
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.hm.fxn fxnVar) {
        this.rmu = fxnVar;
    }

    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar) {
        this.rlu = gffVar;
    }

    public void fxn(fxn fxnVar) {
        this.dgx = fxnVar;
    }

    public void fxn(Activity activity) {
        if (activity == null) {
            return;
        }
        this.kg = new WeakReference<>(activity);
    }

    public kg(@NonNull Context context, @NonNull jz jzVar, @NonNull String str, int i, boolean z) {
        this(context, jzVar, str, i);
        this.gff = z;
    }

    public void fxn(View view) {
        if (view == null) {
            return;
        }
        this.jq = new WeakReference<>(view);
    }

    public void fxn(Map<String, Object> map) {
        Map<String, Object> map2 = this.xdg;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.xdg);
        }
        this.xdg = map;
    }

    public void fxn(int i) {
        this.zn = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context] */
    @Override // com.bytedance.sdk.openadsdk.core.gff.gff
    public void fxn(View view, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
        int i;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        if (this.hm == null) {
            this.hm = rmu.fxn();
        }
        if ((this.gff || !fxn(view, 1, f, f2, f3, f4, sparseArray, z)) && this.hm != null) {
            xdg xdgVar = this.rb;
            if (xdgVar != null) {
                int i2 = xdgVar.tw;
                JSONObject jSONObject3 = xdgVar.jq;
                JSONObject jSONObject4 = xdgVar.rlu;
                z2 = xdgVar.zu;
                i = i2;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                i = -1;
                z2 = false;
                jSONObject = null;
                jSONObject2 = null;
            }
            long j = this.bx;
            long j2 = this.uhw;
            WeakReference<View> weakReference = this.jq;
            mvp mvpVarFxn = fxn(f, f2, f3, f4, sparseArray, j, j2, weakReference == null ? null : weakReference.get(), rb(), wc.tw(this.hm), wc.hie(this.hm), wc.jq(this.hm), i, jSONObject, jSONObject2);
            this.hie = mvpVarFxn;
            if (fxn(mvpVarFxn, this.xdg)) {
                return;
            }
            if (this.rlu != null) {
                if (this.xdg == null) {
                    this.xdg = new HashMap();
                }
                this.xdg.put("duration", Long.valueOf(this.rlu.bh()));
            }
            jz jzVar = this.bh;
            if (!this.gff && !z2) {
                fxn fxnVar = this.dgx;
                if (fxnVar != null) {
                    fxnVar.fxn(view, -1);
                }
                if (fxn(view, z)) {
                    boolean zKg = ggo.kg(jzVar);
                    String strFxn = zKg ? this.f20110sg : qhf.fxn(this.tw);
                    if (view != null) {
                        try {
                            if (((Boolean) view.getTag(520093762)).booleanValue()) {
                                yws.fxn(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    Activity activityFxn = view != null ? com.bytedance.sdk.component.utils.kg.fxn(view) : null;
                    boolean zFxn = yws.fxn(activityFxn == null ? this.hm : activityFxn, jzVar, this.tw, this.mvp, this.rmu, strFxn, this.ckl, zKg, 0);
                    yws.fxn(false);
                    if (zFxn || jzVar == null || jzVar.vd() == null || jzVar.vd().gff() != 2) {
                        if (jzVar != null && !zFxn && TextUtils.isEmpty(jzVar.rhk()) && com.bytedance.sdk.openadsdk.hm.kg.fxn(this.f20110sg)) {
                            com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(this.hm, this.f20110sg).gff(jzVar);
                        }
                        com.bytedance.sdk.openadsdk.hm.gff.fxn("click", jzVar, this.hie, this.f20110sg, zFxn, this.xdg, z ? 1 : 2);
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn("click", jzVar, this.hie, this.f20110sg, true, this.xdg, z ? 1 : 2);
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = jzVar.tz();
            if (hmVarTz == null || jzVar.ew() || (hmVarFxn = hmVarTz.fxn()) == null) {
                return;
            }
            com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.rlu;
            hmVarFxn.sg(gffVar != null ? gffVar.bh() : 0L);
        }
    }

    public boolean fxn(View view, boolean z) {
        return fxn(view, this.bh, z);
    }

    public static boolean fxn(View view, jz jzVar, boolean z) {
        if (view != null && jzVar != null) {
            try {
                int i = com.bytedance.sdk.component.adexpress.dynamic.fxn.dx;
                String strValueOf = String.valueOf(view.getTag(i));
                if (view.getTag(i) != null && !TextUtils.isEmpty(strValueOf)) {
                    if ("click".equals(strValueOf)) {
                        return z;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (kg(view)) {
                return jzVar.hb() != 1 || z;
            }
            if (jzVar.kwn() == 1 && !z) {
                return false;
            }
        }
        return true;
    }

    public mvp fxn(float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, long j, long j2, View view, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        return new mvp.fxn().bh(f).rb(f2).hm(f3).gff(f4).kg(j).fxn(j2).fxn(wc.fxn(view)).kg(wc.gff(view)).hm(this.ke).rb(this.mve).bh(this.zn).fxn(sparseArray).kg(jq.kg().fxn() ? 1 : 2).fxn(str).fxn(f5).gff(i).kg(f6).fxn(i2).fxn(jSONObject).kg(jSONObject2).fxn();
    }

    public boolean fxn(View view, int i, float f, float f2, float f3, float f4, SparseArray<gff.fxn> sparseArray, boolean z) {
        if (this.je == null) {
            return false;
        }
        this.je.fxn(view, i, new xdg.fxn().hm(f).gff(f2).kg(f3).fxn(f4).kg(this.bx).fxn(this.uhw).fxn(sparseArray).fxn(z).fxn());
        return true;
    }

    private static int fxn(Context context) {
        if (ils == Integer.MIN_VALUE) {
            ils = com.bytedance.sdk.component.utils.jz.rb(context, "btn_native_creative");
        }
        return ils;
    }

    public void fxn(String str) {
        this.fxn = str;
    }
}
