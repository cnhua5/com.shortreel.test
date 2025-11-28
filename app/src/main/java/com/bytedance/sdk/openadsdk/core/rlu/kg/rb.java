package com.bytedance.sdk.openadsdk.core.rlu.kg;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.rb.xdg;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.gff.fxn;
import com.bytedance.sdk.openadsdk.core.gff.kg;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rlu.kg.bh;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.core.widget.dx;
import com.bytedance.sdk.openadsdk.core.widget.ud;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class rb implements com.bykv.vk.openvk.fxn.fxn.fxn.bh.fxn, com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg<jz>, mve.fxn, fxn.InterfaceC0189fxn, dx.kg, ud.fxn {
    com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh ax;
    View bh;
    int bx;
    com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff ci;
    TextView ckl;
    ImageView dgx;
    int dx;
    protected final int fxn;
    ViewGroup gff;
    boolean ggo;
    View hie;
    com.bykv.vk.openvk.fxn.fxn.fxn.bh.kg hm;
    boolean ij;
    com.bytedance.sdk.openadsdk.core.gff.fxn ils;
    boolean iwp;
    int je;
    View jq;
    int jz;
    Context ke;
    protected final int kg;
    dx mve;
    View mvp;
    private final String qhf;
    ImageView rb;
    com.bytedance.sdk.openadsdk.core.widget.fxn rlu;
    int rmu;
    com.bytedance.sdk.openadsdk.core.gff.fxn rz;

    /* renamed from: sg */
    View f20162sg;
    private long swx;
    ImageView tw;
    int ud;
    jz uhw;
    boolean ums;
    TextView xdg;
    private bh.fxn yws;
    fxn zn;
    TextView zu;

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.rb$1 */
    public class AnonymousClass1 implements kg.fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            if (rb.this.yws != null) {
                rb.this.yws.fxn(view, i);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.rb$2 */
    public class AnonymousClass2 extends com.bytedance.sdk.openadsdk.core.gff.fxn {
        public AnonymousClass2(Context context, jz jzVar, String str, int i) {
            super(context, jzVar, str, i);
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.fxn
        public boolean gff() {
            View view = rb.this.hie;
            if (view != null && view.getVisibility() == 0) {
                return true;
            }
            View view2 = rb.this.mvp;
            if (view2 != null && view2.getVisibility() == 0) {
                return true;
            }
            com.bytedance.sdk.openadsdk.core.widget.fxn fxnVar = rb.this.rlu;
            if (fxnVar != null && fxnVar.getVisibility() == 0) {
                return true;
            }
            TextView textView = rb.this.zu;
            return textView != null && textView.getVisibility() == 0;
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.fxn
        public boolean kg() {
            dx dxVar = rb.this.mve;
            boolean zFxn = dxVar != null ? dxVar.fxn() : false;
            rb.this.rb.getVisibility();
            return zFxn || rb.this.rb.getVisibility() == 0;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.rb$3 */
    public class AnonymousClass3 implements kg.fxn {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            if (rb.this.yws != null) {
                rb.this.yws.fxn(view, i);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.rb$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (rb.this.xdg()) {
                TextView textView = rb.this.xdg;
                if (textView == null || textView.getVisibility() != 0) {
                    rb rbVar = rb.this;
                    rbVar.zn.fxn(rbVar, view);
                }
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.rb$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.mvp.kg fxn;

        public AnonymousClass6(com.bytedance.sdk.openadsdk.core.mvp.kg kgVar) {
            kgVar = kgVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.mvp.kg kgVar;
            com.bytedance.sdk.openadsdk.core.widget.fxn fxnVar = rb.this.rlu;
            if (fxnVar == null || !fxnVar.isShown() || (kgVar = kgVar) == null) {
                return;
            }
            kgVar.kg(rb.this.getVideoProgress());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.rb$7 */
    public class AnonymousClass7 extends tw {
        final /* synthetic */ int fxn;
        final /* synthetic */ jz gff;
        final /* synthetic */ String kg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(String str, int i, String str2, jz jzVar) {
            super(str);
            i = i;
            str = str2;
            jzVar = jzVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, i + ":" + str);
                jSONObject.put("url", rb.this.uhw.ib().fxn());
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.hm.gff.kg(rb.this.uhw, rb.this.uhw != null ? qhf.gff(jzVar.md()) : null, "load_vast_icon_fail", jSONObject);
        }
    }

    public rb(Context context, ViewGroup viewGroup, boolean z, int i, jz jzVar, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar, boolean z2) {
        this.fxn = VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266;
        this.kg = 160;
        this.ums = true;
        this.ggo = true;
        this.ij = true;
        this.qhf = Build.MODEL;
        if (this instanceof hm) {
            return;
        }
        this.ke = rmu.fxn().getApplicationContext();
        hm(z2);
        this.gff = viewGroup;
        this.ums = z;
        this.bx = i;
        this.ci = gffVar;
        this.uhw = jzVar;
        hm(8);
        fxn(context, this.gff);
        hm();
        mvp();
    }

    private boolean uhw() {
        return jz.rb(this.uhw) && (!com.bytedance.sdk.openadsdk.core.dgx.hm.fxn(this.uhw.bfa()) ? this.uhw.hx() == null : this.uhw.jt() == null) && this.uhw.ncz() == 1;
    }

    public void bh() {
    }

    public boolean bx() {
        return (this.bx & 4) != 4 || this.ums;
    }

    public void ckl() {
        dx dxVar = this.mve;
        if (dxVar != null) {
            dxVar.fxn(false);
        }
    }

    public void dgx() {
        fxn(true, false);
    }

    public void dx() {
        ImageView imageView = this.dgx;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.fxn fxnVar = this.rlu;
        if (fxnVar != null) {
            fxnVar.setImageBitmap(null);
        }
    }

    public void fxn(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.gff.fxn.InterfaceC0189fxn
    public long getVideoProgress() {
        if (this.swx <= 0) {
            jz jzVar = this.uhw;
            if (jzVar != null && jzVar.zc() != null) {
                this.swx = (long) (this.uhw.zc().bh() * 1000.0d);
            }
            com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar = this.ci;
            if (gffVar != null) {
                this.swx = gffVar.jq();
            }
        }
        return this.swx;
    }

    public void gff(boolean z) {
    }

    public boolean hie() {
        return false;
    }

    public void hm() {
        this.hm.fxn(this);
        this.rb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.rb.4
            public AnonymousClass4() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (rb.this.xdg()) {
                    TextView textView = rb.this.xdg;
                    if (textView == null || textView.getVisibility() != 0) {
                        rb rbVar = rb.this;
                        rbVar.zn.fxn(rbVar, view);
                    }
                }
            }
        });
    }

    public boolean iwp() {
        return this.iwp;
    }

    @TargetApi(14)
    public void je() {
        wc.fxn((View) this.gff, 0);
        com.bykv.vk.openvk.fxn.fxn.fxn.bh.kg kgVar = this.hm;
        if (kgVar != null) {
            wc.fxn(kgVar.getView(), 0);
        }
    }

    public void jq() {
        hm(8);
        if (bx()) {
            this.hm.setVisibility(8);
        }
        ImageView imageView = this.tw;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        hm(8);
        wc.fxn(this.hie, 8);
        wc.fxn((View) this.dgx, 8);
        wc.fxn(this.mvp, 8);
        wc.fxn((View) this.rlu, 8);
        wc.fxn((View) this.zu, 8);
        wc.fxn((View) this.ckl, 8);
        dx dxVar = this.mve;
        if (dxVar != null) {
            dxVar.fxn(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ud.fxn
    public boolean jz() {
        dx dxVar = this.mve;
        return dxVar != null && dxVar.fxn();
    }

    public void kg(@Nullable ViewGroup viewGroup) {
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mvp() {
        /*
            r9 = this;
            boolean r0 = r9.ggo
            if (r0 == 0) goto L7
            java.lang.String r0 = "embeded_ad"
            goto L9
        L7:
            java.lang.String r0 = "embeded_ad_landingpage"
        L9:
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r9.uhw
            boolean r1 = r1.xap()
            r2 = 1
            if (r1 == 0) goto L18
            java.lang.String r0 = "rewarded_video"
            r1 = 7
        L15:
            r7 = r0
            r8 = r1
            goto L32
        L18:
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r9.uhw
            boolean r1 = r1.ab()
            if (r1 == 0) goto L24
            java.lang.String r0 = "fullscreen_interstitial_ad"
            r1 = 5
            goto L15
        L24:
            com.bytedance.sdk.openadsdk.core.model.jz r1 = r9.uhw
            boolean r1 = r1.kaj()
            if (r1 == 0) goto L30
            java.lang.String r0 = "banner_ad"
            r1 = 2
            goto L15
        L30:
            r7 = r0
            r8 = r2
        L32:
            com.bytedance.sdk.openadsdk.core.model.jz r0 = r9.uhw
            int r0 = r0.lu()
            r1 = 4
            if (r0 != r1) goto L43
            android.content.Context r0 = r9.ke
            com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh r0 = com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(r0, r7)
            r9.ax = r0
        L43:
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = new com.bytedance.sdk.openadsdk.core.gff.fxn
            android.content.Context r1 = r9.ke
            com.bytedance.sdk.openadsdk.core.model.jz r3 = r9.uhw
            r0.<init>(r1, r3, r7, r8)
            r9.rz = r0
            r0.fxn(r9)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r9.rz
            r0.kg(r2)
            boolean r0 = r9.ggo
            if (r0 == 0) goto L60
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r9.rz
            r0.fxn(r2)
            goto L6b
        L60:
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r9.rz
            r1 = 0
            r0.fxn(r1)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r9.rz
            r0.gff(r2)
        L6b:
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r9.rz
            com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff r1 = r9.ci
            r0.fxn(r1)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r9.rz
            r0.rb(r2)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r9.rz
            com.bytedance.sdk.openadsdk.core.rlu.kg.rb$1 r1 = new com.bytedance.sdk.openadsdk.core.rlu.kg.rb$1
            r1.<init>()
            r0.fxn(r1)
            com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh r0 = r9.ax
            if (r0 == 0) goto L8c
            com.bytedance.sdk.openadsdk.core.gff.fxn r1 = r9.rz
            if (r1 == 0) goto L8c
            r1.fxn(r0)
        L8c:
            boolean r0 = r9.uhw()
            if (r0 == 0) goto Lcd
            com.bytedance.sdk.openadsdk.core.rlu.kg.rb$2 r3 = new com.bytedance.sdk.openadsdk.core.rlu.kg.rb$2
            android.content.Context r5 = r9.ke
            com.bytedance.sdk.openadsdk.core.model.jz r6 = r9.uhw
            r4 = r9
            r3.<init>(r5, r6, r7, r8)
            r4.ils = r3
            com.bytedance.sdk.openadsdk.core.rlu.kg.rb$3 r0 = new com.bytedance.sdk.openadsdk.core.rlu.kg.rb$3
            r0.<init>()
            r3.fxn(r0)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r4.ils
            r0.kg(r2)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r4.ils
            boolean r1 = r4.ggo
            r0.fxn(r1)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r4.ils
            com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff r1 = r4.ci
            r0.fxn(r1)
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r4.ils
            r0.rb(r2)
            com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh r0 = r4.ax
            if (r0 == 0) goto Lc7
            com.bytedance.sdk.openadsdk.core.gff.fxn r1 = r4.ils
            r1.fxn(r0)
        Lc7:
            com.bytedance.sdk.openadsdk.core.gff.fxn r0 = r4.ils
            r0.fxn(r9)
            return
        Lcd:
            r4 = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rlu.kg.rb.mvp():void");
    }

    public void rb() {
    }

    public com.bykv.vk.openvk.fxn.fxn.fxn.bh.kg rlu() {
        return this.hm;
    }

    public void rmu() {
        wc.bh(this.bh);
        wc.bh(this.f20162sg);
        if (this.rb.getVisibility() == 0) {
            wc.fxn((View) this.rb, 8);
        }
    }

    public void sg() {
        jz jzVar;
        wc.bh(this.bh);
        wc.bh(this.f20162sg);
        if (this.tw != null && (jzVar = this.uhw) != null && jzVar.zc() != null && this.uhw.zc().hie() != null) {
            wc.bh(this.tw);
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.uhw.zc().hie(), this.uhw.zc().gff(), this.uhw.zc().kg(), this.tw, this.uhw);
        }
        if (this.rb.getVisibility() == 0) {
            wc.fxn((View) this.rb, 8);
        }
    }

    public void tw() {
        wc.rb(this.bh);
    }

    public void ud() {
        try {
            wc.fxn(this.hie, 8);
            wc.fxn((View) this.dgx, 8);
            wc.fxn(this.mvp, 8);
            wc.fxn((View) this.rlu, 8);
            wc.fxn((View) this.zu, 8);
            wc.fxn((View) this.ckl, 8);
            wc.fxn((View) this.xdg, 8);
        } catch (Exception unused) {
        }
    }

    public boolean ums() {
        return this.ums;
    }

    public boolean xdg() {
        return this.zn != null;
    }

    public void zu() {
        if (this.zn == null || this.mve != null) {
            return;
        }
        System.currentTimeMillis();
        dx dxVar = new dx();
        this.mve = dxVar;
        dxVar.fxn(this.ke, this.gff);
        this.mve.fxn(this.zn, this);
        System.currentTimeMillis();
    }

    private void bh(int i) {
        wc.fxn(this.mvp, i);
    }

    private int rb(int i) {
        if (this.ud <= 0 || this.dx <= 0) {
            return 0;
        }
        int iKg = wc.kg(this.ke, 228.0f);
        int iKg2 = wc.kg(this.ke, 160.0f);
        int i2 = (int) (this.dx * ((i * 1.0f) / this.ud));
        return i2 > iKg ? iKg : i2 < iKg2 ? iKg2 : i2;
    }

    public void fxn(long j) {
    }

    public void gff(int i) {
        wc.fxn((View) this.gff, 0);
        com.bykv.vk.openvk.fxn.fxn.fxn.bh.kg kgVar = this.hm;
        if (kgVar != null) {
            kgVar.setVisibility(i);
        }
    }

    public void kg(boolean z) {
    }

    public void fxn(long j, long j2) {
    }

    public void hm(boolean z) {
        this.ggo = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = this.rz;
            if (fxnVar != null) {
                fxnVar.fxn(true);
            }
            com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar2 = this.ils;
            if (fxnVar2 != null) {
                fxnVar2.fxn(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar3 = this.rz;
        if (fxnVar3 != null) {
            fxnVar3.fxn(false);
        }
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar4 = this.ils;
        if (fxnVar4 != null) {
            fxnVar4.fxn(false);
        }
    }

    public boolean kg(int i) {
        return false;
    }

    public void fxn(Message message) {
    }

    public void kg(boolean z, boolean z2) {
        ImageView imageView = this.rb;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(dgx.fxn(this.ke, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(dgx.fxn(this.ke, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void fxn(View view, boolean z) {
    }

    public void gff(int i, int i2) {
        this.ud = i;
        this.dx = i2;
    }

    public void fxn(@Nullable ViewGroup viewGroup) {
    }

    public void fxn(String str) {
    }

    public void gff(@Nullable ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.gff.getParent() == null) {
            viewGroup.addView(this.gff);
        }
        hm(0);
    }

    public void kg(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.gff.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.gff.setLayoutParams(layoutParams);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void fxn(Object obj, WeakReference weakReference, boolean z) {
        fxn((jz) obj, (WeakReference<Context>) weakReference, z);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg
    public View gff() {
        return this.gff;
    }

    public void fxn(bh.fxn fxnVar) {
        this.yws = fxnVar;
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg
    public void kg() {
        wc.rb(this.bh);
        wc.rb(this.f20162sg);
        ImageView imageView = this.tw;
        if (imageView != null) {
            wc.rb(imageView);
        }
    }

    public void fxn(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar = this.rz;
        if (fxnVar != null) {
            fxnVar.fxn(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.gff.fxn fxnVar2 = this.ils;
        if (fxnVar2 != null) {
            fxnVar2.fxn(pAGNativeAd);
        }
    }

    public void hm(int i) {
        this.jz = i;
        wc.fxn((View) this.gff, i);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.rlu.kg.rb$5 */
    public class AnonymousClass5 implements xdg {
        final /* synthetic */ jz fxn;

        public AnonymousClass5(jz jzVar) {
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            Object objKg = dgxVar.kg();
            if (objKg != null) {
                if (objKg instanceof Bitmap) {
                    com.bytedance.sdk.openadsdk.core.widget.fxn fxnVar = rb.this.rlu;
                    if (fxnVar != null) {
                        fxnVar.setImageBitmap((Bitmap) objKg);
                    }
                } else if ((objKg instanceof Drawable) && rb.this.rlu != null) {
                    if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                        C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
                    }
                    rb.this.rlu.setImageDrawable((Drawable) objKg);
                }
                com.bytedance.sdk.openadsdk.hm.gff.kg(rb.this.uhw, rb.this.uhw != null ? qhf.gff(jzVar.md()) : null, "load_vast_icon_success", (JSONObject) null);
            }
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
            rb.this.fxn(i, str, jzVar);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.bh.fxn
    public void kg(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.hm.getHolder()) {
            return;
        }
        this.iwp = false;
        if (xdg()) {
            this.zn.kg(this, surfaceHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [com.bykv.vk.openvk.fxn.fxn.fxn.bh.hm] */
    public void fxn(Context context, View view) {
        com.bykv.vk.openvk.fxn.fxn.fxn.bh.gff gffVar;
        System.currentTimeMillis();
        jz jzVar = this.uhw;
        if ((jzVar == null || ((!jzVar.pu() && !this.uhw.kaj()) || rlu.jt().uz())) && view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar2 = this.ci;
        if (gffVar2 != null && gffVar2.ckl()) {
            gffVar = new com.bykv.vk.openvk.fxn.fxn.fxn.bh.hm(this.ke);
        } else {
            gffVar = new com.bykv.vk.openvk.fxn.fxn.fxn.bh.gff(this.ke);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(gffVar, 0, layoutParams);
        }
        wc.fxn((View) gffVar, 8);
        this.hm = gffVar;
        this.rb = (ImageView) view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.jg);
        this.bh = view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.jch);
        this.f20162sg = view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.opx);
        this.tw = (ImageView) view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.lu);
        this.jq = view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.op);
        System.currentTimeMillis();
    }

    public rb(Context context, ViewGroup viewGroup, boolean z, int i, jz jzVar, com.bykv.vk.openvk.fxn.fxn.fxn.hm.gff gffVar) {
        this(context, viewGroup, z, i, jzVar, gffVar, true);
    }

    public void fxn(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.jq) == null || view2.getParent() == null || this.hie != null) {
            return;
        }
        this.hie = this.jq;
        this.dgx = (ImageView) view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.qx);
        this.mvp = view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.zc);
        this.rlu = (com.bytedance.sdk.openadsdk.core.widget.fxn) view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.wc);
        this.zu = (TextView) view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.zk);
        this.ckl = (TextView) view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.ei);
        this.xdg = (TextView) view.findViewById(com.bytedance.sdk.openadsdk.utils.xdg.kee);
    }

    public boolean fxn(int i, com.bykv.vk.openvk.fxn.fxn.fxn.gff.kg kgVar, boolean z) {
        dx dxVar = this.mve;
        return dxVar == null || dxVar.fxn(i, kgVar, z);
    }

    public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.hm.fxn fxnVar) {
        if (fxnVar instanceof fxn) {
            this.zn = (fxn) fxnVar;
            zu();
        }
    }

    public void fxn(int i, int i2) {
        if (i == -1) {
            i = wc.gff(this.ke);
        }
        if (i <= 0) {
            return;
        }
        this.rmu = i;
        if (!ums() && !hie() && (this.bx & 8) != 8) {
            this.je = rb(i);
        } else {
            this.je = i2;
        }
        kg(this.rmu, this.je);
    }

    public void fxn() {
        fxn(false, this.ums);
        ud();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg
    public void fxn(boolean z) {
        this.ij = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x021b  */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(com.bytedance.sdk.openadsdk.core.model.jz r7, java.lang.ref.WeakReference<android.content.Context> r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rlu.kg.rb.fxn(com.bytedance.sdk.openadsdk.core.model.jz, java.lang.ref.WeakReference, boolean):void");
    }

    public void fxn(int i, String str, jz jzVar) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(new tw("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.rlu.kg.rb.7
            final /* synthetic */ int fxn;
            final /* synthetic */ jz gff;
            final /* synthetic */ String kg;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(String str2, int i2, String str3, jz jzVar2) {
                super(str2);
                i = i2;
                str = str3;
                jzVar = jzVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, i + ":" + str);
                    jSONObject.put("url", rb.this.uhw.ib().fxn());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.hm.gff.kg(rb.this.uhw, rb.this.uhw != null ? qhf.gff(jzVar.md()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.bh.fxn
    public void fxn(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.hm.getHolder()) {
            return;
        }
        this.iwp = true;
        if (xdg()) {
            this.zn.fxn(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.bh.fxn
    public void fxn(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != this.hm.getHolder()) {
            return;
        }
        xdg();
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.bh.fxn
    public void fxn(SurfaceTexture surfaceTexture, int i, int i2) {
        this.iwp = true;
        if (xdg()) {
            this.zn.fxn(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.bh.fxn
    public boolean fxn(SurfaceTexture surfaceTexture) {
        this.iwp = false;
        if (!xdg()) {
            return true;
        }
        this.zn.kg(this, surfaceTexture);
        return true;
    }

    public void fxn(boolean z, boolean z2, boolean z3) {
        wc.fxn((View) this.rb, (!z || this.bh.getVisibility() == 0) ? 8 : 0);
    }

    public void fxn(boolean z, boolean z2) {
        wc.fxn((View) this.rb, 8);
    }

    @Override // com.bykv.vk.openvk.fxn.fxn.fxn.hm.kg
    public void fxn(Drawable drawable) {
        ViewGroup viewGroup = this.gff;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
