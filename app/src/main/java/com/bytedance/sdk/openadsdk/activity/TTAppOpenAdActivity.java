package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.bx.kg.rb;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.ckl;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.hm.fxn;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.core.zn;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.swx;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements mve.fxn, fxn.InterfaceC0204fxn {
    private static com.bytedance.sdk.openadsdk.fxn.hm.kg jq;
    private com.bytedance.sdk.openadsdk.component.gff ax;
    private com.bytedance.sdk.openadsdk.fxn.hm.kg bx;
    private AdSlot ci;
    private com.bytedance.sdk.openadsdk.component.bh.kg dgx;
    private int dx;
    private boolean ggo;
    private jz iwp;
    private float je;
    private IListenerManager jz;
    private int ke;
    private int mve;
    private ckl mvp;
    private TTAdDislikeToast rlu;
    private float rmu;
    private boolean ud;
    private String ums;
    private com.bytedance.sdk.openadsdk.hm.sg xdg;
    private FrameLayout zn;
    protected final AtomicBoolean fxn = new AtomicBoolean(false);
    protected final mve kg = new mve(Looper.getMainLooper(), this);
    final AtomicBoolean gff = new AtomicBoolean(false);
    final AtomicBoolean hm = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.tw.fxn hie = new com.bytedance.sdk.openadsdk.component.tw.fxn();
    protected boolean rb = false;
    private final AtomicBoolean zu = new AtomicBoolean(false);
    private swx ckl = swx.gff();
    private final AtomicBoolean uhw = new AtomicBoolean(false);
    long bh = 0;
    private volatile boolean rz = false;

    /* renamed from: sg, reason: collision with root package name */
    int f20043sg = -1;
    private final com.bytedance.sdk.openadsdk.component.fxn ils = new com.bytedance.sdk.openadsdk.component.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.fxn, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn() {
            TTAppOpenAdActivity.this.uhw();
            TTAppOpenAdActivity.this.jz();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn
        public void gff() {
            TTAppOpenAdActivity.this.tw();
            TTAppOpenAdActivity.this.ckl.rb();
            TTAppOpenAdActivity.this.dx();
            if (TTAppOpenAdActivity.this.ud) {
                TTAppOpenAdActivity.this.zu();
            }
            if (TTAppOpenAdActivity.this.ax.sg() == null || TTAppOpenAdActivity.this.ax.sg().kg() == null) {
                return;
            }
            TTAppOpenAdActivity.this.ax.sg().kg().fxn(TTAppOpenAdActivity.this);
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn
        public void hm() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void kg(long j, int i) {
            com.bytedance.sdk.openadsdk.component.tw.gff gffVarSg;
            StringBuilder sb = new StringBuilder("onError() called with: totalPlayTime = [");
            sb.append(j);
            sb.append("], percent = [");
            sb.append(i);
            sb.append("]");
            if (TTAppOpenAdActivity.this.ax != null && (gffVarSg = TTAppOpenAdActivity.this.ax.sg()) != null) {
                TTAppOpenAdActivity.this.uhw();
                gffVarSg.fxn(true);
            }
            TTAppOpenAdActivity.this.jz();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn
        public void rb() {
            TTAppOpenAdActivity.this.iwp();
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff.fxn
        public void fxn(long j, long j2) {
            TTAppOpenAdActivity.this.hie.kg(j);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.rb && tTAppOpenAdActivity.ax != null && TTAppOpenAdActivity.this.ax.sg() != null && TTAppOpenAdActivity.this.ax.sg().rb()) {
                TTAppOpenAdActivity.this.ax.sg().tw();
            }
            TTAppOpenAdActivity.this.ckl();
            if (TTAppOpenAdActivity.this.ax instanceof com.bytedance.sdk.openadsdk.component.kg) {
                ((com.bytedance.sdk.openadsdk.component.kg) TTAppOpenAdActivity.this.ax).fxn(j, j2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn, com.bytedance.sdk.openadsdk.component.bh.fxn
        public void kg(View view) {
            TTAppOpenAdActivity.this.gff();
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn, com.bytedance.sdk.openadsdk.component.bh.fxn
        public void kg() {
            TTAppOpenAdActivity.this.rz = true;
            if (com.bytedance.sdk.openadsdk.ums.fxn.fxn("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.jq();
                TTAppOpenAdActivity.this.finish();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn, com.bytedance.sdk.openadsdk.component.bh.fxn
        public void fxn(View view) throws JSONException {
            TTAppOpenAdActivity.this.bx();
        }

        @Override // com.bytedance.sdk.openadsdk.component.fxn, com.bytedance.sdk.openadsdk.component.bh.fxn
        public void fxn(int i, boolean z) {
            if (TTAppOpenAdActivity.this.ax != null) {
                TTAppOpenAdActivity.this.ax.fxn(i, z);
            }
        }
    };
    private final Runnable ij = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() throws JSONException {
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
            com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
            if (TTAppOpenAdActivity.this.zu.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.iwp != null && (hmVarTz = TTAppOpenAdActivity.this.iwp.tz()) != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                hmVarFxn.fxn(0L);
            }
            TTAppOpenAdActivity.this.xdg = new com.bytedance.sdk.openadsdk.hm.sg();
            TTAppOpenAdActivity.this.xdg.fxn(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.ckl.rb();
            if (TTAppOpenAdActivity.this.dgx != null) {
                TTAppOpenAdActivity.this.dgx.kg();
            }
            if (TTAppOpenAdActivity.this.ax != null) {
                TTAppOpenAdActivity.this.ax.rb();
            }
            TTAppOpenAdActivity.this.ums();
            View viewFindViewById = TTAppOpenAdActivity.this.findViewById(R.id.content);
            JSONObject jSONObject = new JSONObject();
            if (viewFindViewById != null) {
                try {
                    jSONObject.put("width", viewFindViewById.getWidth());
                    jSONObject.put("height", viewFindViewById.getHeight());
                    jSONObject.put("alpha", viewFindViewById.getAlpha());
                } catch (JSONException e) {
                    Log.e("TTAppOpenAdActivity", "run: ", e);
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.ke);
            jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.ud ? "video_normal_ad" : "image_normal_ad");
            if (com.bytedance.sdk.openadsdk.component.jq.tw.gff() == null) {
                jSONObject2.put("appicon_acquirefail", "1");
            }
            if (TTAppOpenAdActivity.this.ggo || TTAppOpenAdActivity.this.iwp.xa()) {
                jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.ud());
                TTAppOpenAdActivity.this.fxn(jSONObject2);
            }
            jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.iwp.ke() ? 1 : 0);
            com.bytedance.sdk.openadsdk.hm.gff.fxn(TTAppOpenAdActivity.this.iwp, "open_ad", jSONObject2, (JSONObject) null);
            com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(TTAppOpenAdActivity.this.findViewById(R.id.content), TTAppOpenAdActivity.this.iwp, new rb.fxn(TTAppOpenAdActivity.this.ud()));
            com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(TTAppOpenAdActivity.this.iwp);
            TTAppOpenAdActivity.this.zu.set(true);
        }
    };

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean fxn() {
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        wc.fxn((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                wc.fxn((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        dx.gff("TTAppOpenAdActivity", e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() throws JSONException {
        je();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rmu.kg(getApplicationContext());
        if (!kg(bundle)) {
            finish();
            return;
        }
        if (!zu.rb()) {
            finish();
            return;
        }
        if (bundle != null) {
            com.bytedance.sdk.openadsdk.hm.gff.kg(this.iwp, "open_ad", (JSONObject) null, (JSONObject) null);
        }
        this.ud = jz.rb(this.iwp);
        new StringBuilder("onCreate: isVideo is ").append(this.ud);
        if (this.ud) {
            this.hie.fxn((float) this.iwp.zc().bh());
        } else {
            this.hie.fxn(rmu.hm().iwp(String.valueOf(this.dx)));
        }
        com.bytedance.sdk.openadsdk.component.bh.kg kgVar = new com.bytedance.sdk.openadsdk.component.bh.kg(this.hie);
        this.dgx = kgVar;
        kgVar.fxn(this.ils);
        hie();
        FrameLayout frameLayout = new FrameLayout(this);
        this.zn = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(this.zn);
            this.zn.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r10 = this;
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.core.model.jz r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.zu(r0)     // Catch: java.lang.Throwable -> L23
                        int r0 = r0.bfa()     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.core.model.jz r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.zu(r1)     // Catch: java.lang.Throwable -> L23
                        if (r2 == 0) goto L26
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.core.model.jz r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.zu(r2)     // Catch: java.lang.Throwable -> L23
                        int r2 = r2.qn()     // Catch: java.lang.Throwable -> L23
                        r3 = 2
                        if (r2 != r3) goto L26
                        r2 = 1
                        if (r0 == r2) goto L26
                        goto L27
                    L23:
                        r0 = move-exception
                        goto Lc8
                    L26:
                        r2 = 0
                    L27:
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.kg(r1, r2)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        boolean r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.ckl(r0)     // Catch: java.lang.Throwable -> L23
                        if (r0 == 0) goto L65
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.kg r1 = new com.bytedance.sdk.openadsdk.component.kg     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.core.model.jz r3 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.zu(r2)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        android.widget.FrameLayout r4 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.xdg(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.fxn r5 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.rmu(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        int r6 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.je(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        boolean r7 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dgx(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.tw.fxn r8 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.hm(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.bh.kg r9 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.ud(r0)     // Catch: java.lang.Throwable -> L23
                        r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fxn(r2, r1)     // Catch: java.lang.Throwable -> L23
                        goto La6
                    L65:
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.gff r1 = new com.bytedance.sdk.openadsdk.component.gff     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.core.model.jz r3 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.zu(r2)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        android.widget.FrameLayout r4 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.xdg(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.fxn r5 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.rmu(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        int r6 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.je(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        boolean r7 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dgx(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.tw.fxn r8 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.hm(r0)     // Catch: java.lang.Throwable -> L23
                        r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fxn(r2, r1)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.gff r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fxn(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        float r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.dx(r1)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        float r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.ums(r2)     // Catch: java.lang.Throwable -> L23
                        r0.fxn(r1, r2)     // Catch: java.lang.Throwable -> L23
                    La6:
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.gff r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fxn(r0)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        android.widget.FrameLayout r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.xdg(r1)     // Catch: java.lang.Throwable -> L23
                        r0.fxn(r1)     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.gff r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fxn(r0)     // Catch: java.lang.Throwable -> L23
                        r0.fxn()     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch: java.lang.Throwable -> L23
                        com.bytedance.sdk.openadsdk.component.gff r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.fxn(r0)     // Catch: java.lang.Throwable -> L23
                        r0.kg()     // Catch: java.lang.Throwable -> L23
                        return
                    Lc8:
                        com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this
                        r1.finish()
                        java.lang.String r1 = "TTAppOpenAdActivity"
                        java.lang.String r0 = r0.getMessage()
                        com.bytedance.sdk.component.utils.dx.gff(r1, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass2.run():void");
                }
            });
            try {
                final View decorView = getWindow().getDecorView();
                if (Build.VERSION.SDK_INT >= 35) {
                    decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            List<Rect> boundingRects;
                            try {
                                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                                if (displayCutout != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
                                    decorView.setPadding(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                }
                            } catch (Throwable unused) {
                            }
                            return windowInsets;
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            com.bytedance.sdk.openadsdk.ckl.gff.kg();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        if (this.iwp != null) {
            com.bytedance.sdk.openadsdk.bh.kg.fxn().fxn("videoForceBreak", this.iwp);
        }
        this.kg.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.bh.kg kgVar = this.dgx;
        if (kgVar != null) {
            kgVar.rb();
        }
        com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.iwp);
        com.bytedance.sdk.openadsdk.bx.fxn.gff.kg(this.iwp);
        if (this.ud) {
            com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(this.iwp, this.hie.gff(), this.hie.kg(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(this.iwp, -1L, this.hie.kg(), false);
        }
        if (this.ckl.bh() && this.zu.get()) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(String.valueOf(this.ckl.hm()), this.iwp, "open_ad", this.xdg);
            this.ckl = swx.gff();
        }
        com.bytedance.sdk.openadsdk.component.gff gffVar = this.ax;
        if (gffVar != null) {
            gffVar.gff();
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("recycleRes");
        }
        jq();
        jq = null;
        this.bx = null;
        ckl cklVar = this.mvp;
        if (cklVar != null) {
            cklVar.setCallback(null);
        }
        jz jzVar = this.iwp;
        if (jzVar == null || jz.sg(jzVar) || this.iwp.xir()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.bh.fxn(rmu.fxn()).fxn(this.ci);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onPause();
        this.rb = false;
        rb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        com.bytedance.sdk.openadsdk.component.gff gffVar;
        super.onResume();
        this.rb = true;
        if (this.fxn.getAndSet(true)) {
            if (!this.uhw.get()) {
                hm();
                return;
            }
            jz();
            if (this.ud && (gffVar = this.ax) != null && gffVar.sg() != null) {
                uhw();
                this.ax.sg().fxn(3);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iFxn = this.iwp != null ? zn.fxn().fxn(this.iwp) : -1;
            this.f20043sg = iFxn;
            bundle.putInt("meta_index", iFxn);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.ums);
            bundle.putInt("ad_source", this.ke);
            bundle.putLong("start_show_time", this.bh);
        } catch (Throwable th) {
            dx.gff("TTAppOpenAdActivity", th.getMessage());
        }
        jq = this.bx;
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.f20043sg >= 0) {
            zn.fxn().gff(this.f20043sg);
            this.f20043sg = -1;
        }
        com.bytedance.sdk.openadsdk.utils.hm.fxn(this, this.iwp);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (!this.ggo) {
                this.ckl.rb();
            }
            jz jzVar = this.iwp;
            if (jzVar != null && jzVar.mr() && !this.iwp.jz()) {
                this.iwp.bh(true);
                jz jzVar2 = this.iwp;
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar2, "open_ad", jzVar2.rt());
            }
        } else if (this.zu.get()) {
            if (this.ckl.bh()) {
                com.bytedance.sdk.openadsdk.hm.gff.fxn(String.valueOf(this.ckl.hm()), this.iwp, "open_ad", this.xdg);
            }
            this.ckl = swx.gff();
        }
        com.bytedance.sdk.openadsdk.bx.kg.rb.fxn(this.iwp, z ? 4 : 8);
        com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(this.iwp, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bx() throws JSONException {
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        com.bytedance.sdk.openadsdk.component.gff gffVar;
        com.bytedance.sdk.openadsdk.core.mve.gff(this.dx);
        jz();
        if (this.ud && (gffVar = this.ax) != null && gffVar.sg() != null) {
            uhw();
            this.ax.sg().fxn(4);
        }
        com.bytedance.sdk.openadsdk.component.hm.fxn.fxn(this.iwp, (int) this.hie.gff(), this.dgx.fxn(), this.hie.kg());
        jz jzVar = this.iwp;
        if (jzVar != null && (hmVarTz = jzVar.tz()) != null && (hmVarFxn = hmVarTz.fxn()) != null) {
            com.bytedance.sdk.openadsdk.component.gff gffVar2 = this.ax;
            long jRlu = (gffVar2 == null || gffVar2.sg() == null) ? 0L : this.ax.sg().rlu();
            hmVarFxn.bh(jRlu);
            hmVarFxn.rb(jRlu);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ckl() {
        if (!this.ud || this.iwp.ke()) {
            return;
        }
        this.kg.removeMessages(100);
    }

    private void dgx() {
        int iMin;
        int iMax;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.mve);
        int i = Build.VERSION.SDK_INT;
        if (i != 26) {
            if (i == 27) {
                try {
                    mvp();
                } catch (Throwable th) {
                    dx.gff("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                mvp();
            }
        }
        Pair<Integer, Integer> pairDgx = wc.dgx(getApplicationContext());
        if (this.mve == 2) {
            iMin = Math.max(((Integer) pairDgx.first).intValue(), ((Integer) pairDgx.second).intValue());
            iMax = Math.min(((Integer) pairDgx.first).intValue(), ((Integer) pairDgx.second).intValue());
        } else {
            iMin = Math.min(((Integer) pairDgx.first).intValue(), ((Integer) pairDgx.second).intValue());
            iMax = Math.max(((Integer) pairDgx.first).intValue(), ((Integer) pairDgx.second).intValue());
        }
        this.rmu = iMax;
        this.je = iMin;
        float fFxn = wc.fxn();
        if (wc.gff((Activity) this)) {
            int i2 = this.mve;
            if (i2 == 1) {
                this.rmu -= fFxn;
            } else if (i2 == 2) {
                this.je -= fFxn;
            }
        }
        com.bytedance.sdk.openadsdk.component.gff gffVar = this.ax;
        if (gffVar != null) {
            gffVar.fxn(this.je, this.rmu);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dx() {
        if (this.zu.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.ij);
        } catch (Throwable unused) {
            finish();
        }
    }

    private void hie() {
        if (26 != Build.VERSION.SDK_INT) {
            this.mve = this.iwp.hyg();
        } else if (getResources().getConfiguration().orientation == 1) {
            this.mve = 1;
        } else {
            this.mve = 2;
        }
        dgx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iwp() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdClicked");
        } else {
            com.bytedance.sdk.openadsdk.fxn.hm.kg kgVar = this.bx;
            if (kgVar != null) {
                kgVar.onAdClicked();
            }
        }
        if (rlu.jt().jz(String.valueOf(this.dx))) {
            this.uhw.set(true);
        }
    }

    private void je() throws JSONException {
        if (rmu.hm().dx(String.valueOf(this.dx)) == 1) {
            if (this.hie.gff() >= rmu.hm().ums(String.valueOf(this.dx)) * 1000) {
                bx();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jq() {
        dx.fxn("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdTimeOver");
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.hm.kg kgVar = this.bx;
        if (kgVar != null) {
            kgVar.gff();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jz() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.hm.kg kgVar = this.bx;
        if (kgVar != null) {
            kgVar.kg();
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void mvp() {
        if (this.mve != 2) {
            setRequestedOrientation(1);
        } else if (sg()) {
            setRequestedOrientation(8);
        } else {
            setRequestedOrientation(0);
        }
        if (this.mve == 2 || !wc.gff((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    private void rlu() {
        if (this.mvp == null) {
            ckl cklVar = new ckl(this, this.iwp);
            this.mvp = cklVar;
            cklVar.setDislikeSource("video_player");
            this.mvp.setCallback(new ckl.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                public void fxn(View view) {
                    TTAppOpenAdActivity.this.gff.set(true);
                    TTAppOpenAdActivity.this.rb();
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(TTAppOpenAdActivity.this.iwp, 8);
                }

                @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                public void kg(View view) throws JSONException {
                    TTAppOpenAdActivity.this.gff.set(false);
                    TTAppOpenAdActivity.this.hm();
                    com.bytedance.sdk.openadsdk.bx.fxn.gff.fxn(TTAppOpenAdActivity.this.iwp, 4);
                }

                @Override // com.bytedance.sdk.openadsdk.common.ckl.fxn
                public void fxn(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.hm.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.hm.set(true);
                    TTAppOpenAdActivity.this.rmu();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        frameLayout.addView(this.mvp);
        if (this.rlu == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.rlu = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rmu() {
        this.rlu.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tw() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        jz jzVar = this.iwp;
        int iUms = (jzVar == null || jzVar.kg() < 0) ? rmu.hm().ums(String.valueOf(this.dx)) : this.iwp.kg();
        this.dgx.fxn(this.hie.kg());
        this.dgx.kg(iUms);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int ud() {
        if (this.iwp.xa()) {
            return 5;
        }
        if (this.ggo) {
            return this.ax.hm();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uhw() {
        jz jzVar;
        try {
            if (this.dgx == null || (jzVar = this.iwp) == null || jzVar.msi() == null) {
                return;
            }
            int iKg = this.iwp.msi().kg();
            if (iKg == 1 || iKg == 2) {
                this.dgx.fxn(iKg, this.iwp.msi().fxn(), false);
                com.bytedance.sdk.openadsdk.component.gff gffVar = this.ax;
                if (gffVar == null || gffVar.sg() == null) {
                    return;
                }
                this.ax.sg().kg().fxn(this.hie.fxn());
                this.ax.sg().kg().fxn(1.0f);
            }
        } catch (Throwable th) {
            dx.gff("TTAppOpenAdActivity", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ums() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            fxn("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.fxn.hm.kg kgVar = this.bx;
        if (kgVar != null) {
            kgVar.fxn();
        }
    }

    private void xdg() {
        this.rlu.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zu() {
        if (!this.ud || this.iwp.ke() || this.rz) {
            return;
        }
        this.kg.sendEmptyMessageDelayed(100, 5000L);
    }

    public IListenerManager bh() {
        if (this.jz == null) {
            this.jz = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.fxn.fxn().fxn(7));
        }
        return this.jz;
    }

    public void gff() {
        if (isFinishing()) {
            return;
        }
        if (this.hm.get()) {
            xdg();
            return;
        }
        if (this.mvp == null) {
            try {
                rlu();
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
            }
        }
        ckl cklVar = this.mvp;
        if (cklVar != null) {
            cklVar.fxn();
        }
    }

    public void hm() throws JSONException {
        if (this.gff.get()) {
            return;
        }
        if (this.ud) {
            com.bytedance.sdk.openadsdk.component.gff gffVar = this.ax;
            if (gffVar != null && gffVar.sg() != null && this.ax.sg().bh()) {
                this.ax.sg().dgx();
            }
            zu();
        }
        com.bytedance.sdk.openadsdk.component.bh.kg kgVar = this.dgx;
        if (kgVar != null) {
            kgVar.gff();
        }
    }

    public void rb() {
        if (this.ud) {
            com.bytedance.sdk.openadsdk.component.gff gffVar = this.ax;
            if (gffVar != null && gffVar.sg() != null && this.ax.sg().rb()) {
                this.ax.sg().tw();
            }
            ckl();
        }
        com.bytedance.sdk.openadsdk.component.bh.kg kgVar = this.dgx;
        if (kgVar != null) {
            kgVar.hm();
        }
    }

    public boolean sg() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e) {
            dx.gff("TTAppOpenAdActivity", e.getMessage());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void kg() throws JSONException {
        je();
    }

    private boolean kg(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.iwp = com.bytedance.sdk.openadsdk.core.kg.fxn(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        dx.gff("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e);
                    }
                }
                this.ums = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.iwp = zn.fxn().fxn(zn.fxn(getIntent()));
            this.bx = zn.fxn().hm();
            zn.fxn().rb();
        }
        fxn(getIntent());
        fxn(bundle);
        jz jzVar = this.iwp;
        if (jzVar == null) {
            finish();
            return false;
        }
        this.ci = jzVar.rrd();
        this.iwp.fxn(this.bh);
        this.dx = this.iwp.xs();
        com.bytedance.sdk.openadsdk.utils.kg.fxn(this.iwp);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject fxn(JSONObject jSONObject) {
        if (ud() == 0) {
            return this.ax.fxn(jSONObject);
        }
        return null;
    }

    private void fxn(final String str) {
        yws.gff(new com.bytedance.sdk.component.tw.tw("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.bh().executeAppOpenAdCallback(TTAppOpenAdActivity.this.ums, str);
                } catch (Throwable th) {
                    dx.gff("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void fxn(Intent intent) {
        if (intent != null) {
            this.ke = intent.getIntExtra("ad_source", 0);
            this.bh = intent.getLongExtra("start_show_time", 0L);
        }
    }

    public void fxn(Bundle bundle) {
        if (bundle != null) {
            if (this.bx == null) {
                this.bx = jq;
                jq = null;
            }
            try {
                int i = bundle.getInt("meta_index", -1);
                this.ums = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.ke = bundle.getInt("ad_source", 0);
                this.bh = bundle.getLong("start_show_time", 0L);
                this.iwp = zn.fxn().fxn(i);
            } catch (Throwable th) {
                dx.gff("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        com.bytedance.sdk.openadsdk.core.model.hm hmVarTz;
        com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
        com.bytedance.sdk.openadsdk.component.gff gffVar;
        if (message.what == 100) {
            if (this.ud && (gffVar = this.ax) != null && gffVar.sg() != null) {
                uhw();
                this.ax.sg().fxn(1);
            }
            jz jzVar = this.iwp;
            if (jzVar != null && (hmVarTz = jzVar.tz()) != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                hmVarFxn.fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.GENERAL_LINEAR_AD_ERROR);
            }
            jz();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rlu.hm.fxn.InterfaceC0204fxn
    public void fxn(int i) {
        if (i == 2 || i == 3 || i == 4) {
            uhw();
        }
    }
}
