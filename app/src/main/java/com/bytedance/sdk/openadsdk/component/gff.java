package com.bytedance.sdk.openadsdk.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.bh;
import com.bytedance.sdk.openadsdk.component.jq.rb;
import com.bytedance.sdk.openadsdk.core.bh.tw;
import com.bytedance.sdk.openadsdk.core.gff.kg;
import com.bytedance.sdk.openadsdk.core.model.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.core.widget.xdg;
import com.bytedance.sdk.openadsdk.utils.rmu;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class gff {
    protected final int bh;
    private com.bytedance.sdk.openadsdk.component.tw.gff bx;
    private PAGLogoView ckl;
    protected tw dgx;
    private tw dx;
    protected final Activity fxn;
    protected final boolean gff;
    protected com.bytedance.sdk.openadsdk.core.bh.hm hie;
    protected final FrameLayout hm;
    private float iwp;
    private rmu je;
    protected View jq;

    @NonNull
    private final com.bytedance.sdk.openadsdk.component.jq.tw jz = new com.bytedance.sdk.openadsdk.component.jq.tw();
    private com.bytedance.sdk.openadsdk.core.bh.hm ke;
    protected final jz kg;
    private xdg mve;
    protected final com.bytedance.sdk.openadsdk.component.tw.fxn mvp;
    protected final com.bytedance.sdk.openadsdk.component.fxn rb;
    private RelativeLayout rlu;
    private ImageView rmu;

    /* renamed from: sg */
    protected int f20079sg;
    protected FrameLayout tw;
    private tw ud;
    private tw uhw;
    private float ums;
    private tw xdg;
    private View zn;
    private ImageView zu;

    /* renamed from: com.bytedance.sdk.openadsdk.component.gff$1 */
    public class AnonymousClass1 implements rb.fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.component.jq.rb.fxn
        public void fxn(View view, int i) {
            gff.this.rb.rb();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.gff$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                gff gffVar = gff.this;
                TTWebsiteActivity.fxn(gffVar.fxn, gffVar.kg, "open_ad");
            } catch (Throwable th) {
                dx.gff("AppOpenAdNativeManager", th.getMessage());
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.gff$3 */
    public class AnonymousClass3 implements kg.fxn {
        public AnonymousClass3() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
        public void fxn(View view, int i) {
            gff.this.rb.rb();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.gff$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.bytedance.sdk.openadsdk.component.fxn fxnVar = gff.this.rb;
            if (fxnVar != null) {
                fxnVar.kg(view);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.gff$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.bytedance.sdk.openadsdk.component.fxn fxnVar = gff.this.rb;
            if (fxnVar != null) {
                fxnVar.fxn(view);
            }
        }
    }

    public static class fxn implements bh.gff {
        WeakReference<Activity> fxn;
        private final WeakReference<gff> kg;

        public fxn(Activity activity, gff gffVar) {
            this.fxn = new WeakReference<>(activity);
            this.kg = new WeakReference<>(gffVar);
        }

        @Override // com.bytedance.sdk.openadsdk.component.bh.gff
        public void fxn(Object obj) {
            gff gffVar;
            if (this.fxn.get() == null || this.fxn.get().isFinishing() || (gffVar = this.kg.get()) == null) {
                return;
            }
            gffVar.fxn(obj);
        }
    }

    public static class kg implements rmu.fxn {
        private final WeakReference<gff> fxn;

        public kg(gff gffVar) {
            this.fxn = new WeakReference<>(gffVar);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.rmu.fxn
        public void fxn() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.rmu.fxn
        public void fxn(com.bytedance.sdk.openadsdk.je.fxn.kg kgVar) {
            gff gffVar;
            if (!kgVar.rb() || (gffVar = this.fxn.get()) == null) {
                return;
            }
            gffVar.fxn(kgVar);
            if (kgVar.kg() != null) {
                gffVar.fxn(kgVar.fxn());
            }
        }
    }

    public gff(Activity activity, jz jzVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.fxn fxnVar, int i, boolean z, com.bytedance.sdk.openadsdk.component.tw.fxn fxnVar2) {
        this.fxn = activity;
        this.kg = jzVar;
        this.hm = frameLayout;
        this.f20079sg = i;
        this.gff = z;
        this.rb = fxnVar;
        this.bh = jzVar.xs();
        this.mvp = fxnVar2;
    }

    private void hie() {
        je jeVar = this.kg.mq().get(0);
        com.bytedance.sdk.openadsdk.utils.rmu.fxn(new com.bytedance.sdk.openadsdk.je.fxn(jeVar.fxn(), jeVar.sg()), jeVar.kg(), jeVar.gff(), new kg(this), com.bytedance.sdk.openadsdk.component.sg.fxn.kg(TextUtils.isEmpty(jeVar.sg()) ? com.bytedance.sdk.component.utils.rb.fxn(jeVar.fxn()) : jeVar.sg()).getParent(), 25);
    }

    private void jq() {
        if (this.ud != null) {
            if (this.kg.bz() != null && !TextUtils.isEmpty(this.kg.bz().kg())) {
                this.ud.setText(this.kg.bz().kg());
            } else if (TextUtils.isEmpty(this.kg.qx())) {
                this.ud.setVisibility(8);
            } else {
                this.ud.setText(this.kg.qx());
            }
        }
        if (this.dx != null) {
            if (TextUtils.isEmpty(this.kg.ta())) {
                this.dx.setVisibility(8);
            } else {
                this.dx.setText(this.kg.ta());
            }
        }
        if (this.je != null && this.kg.ib() != null && !TextUtils.isEmpty(this.kg.ib().fxn())) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.kg.ib().fxn(), this.kg.ib().kg(), this.kg.ib().gff(), this.je, this.kg);
        }
        this.rb.gff();
    }

    private void tw() {
        boolean z;
        this.jz.fxn();
        this.xdg.setText(this.kg.rp());
        if (this.kg.ke()) {
            jq();
            return;
        }
        if (this.gff) {
            kg(0);
            fxn(8);
            if (fxn(this.tw)) {
                this.rb.gff();
            } else {
                this.rb.hm();
            }
            bh.fxn(this.kg, new fxn(this.fxn, this), 25);
        } else {
            kg(8);
            fxn(0);
            hie();
            this.rb.gff();
        }
        boolean z2 = true;
        if (this.uhw == null) {
            z = false;
        } else {
            if (TextUtils.isEmpty(this.kg.qx())) {
                if (this.kg.bz() != null) {
                    this.uhw.setText(this.kg.bz().kg());
                }
                z = false;
            } else {
                this.uhw.setText(this.kg.qx());
            }
            z = true;
        }
        if (this.ke != null) {
            com.bytedance.sdk.openadsdk.je.kg.kg().fxn(this.kg.ib(), this.ke, this.kg);
        }
        xdg xdgVar = this.mve;
        if (xdgVar != null) {
            wc.fxn((TextView) null, xdgVar, this.kg);
            if (this.kg.bz() == null || this.kg.bz().hm() < AudioStats.AUDIO_AMPLITUDE_NONE) {
                this.mve.setVisibility(8);
                z2 = z;
            }
        } else {
            z2 = z;
        }
        View view = this.zn;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    public void bh() {
        this.jq.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.gff.4
            public AnonymousClass4() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.fxn fxnVar = gff.this.rb;
                if (fxnVar != null) {
                    fxnVar.kg(view);
                }
            }
        });
        this.hie.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.gff.5
            public AnonymousClass5() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.fxn fxnVar = gff.this.rb;
                if (fxnVar != null) {
                    fxnVar.fxn(view);
                }
            }
        });
    }

    public JSONObject fxn(JSONObject jSONObject) {
        return null;
    }

    public void gff() {
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar = this.bx;
        if (gffVar != null) {
            gffVar.mvp();
        }
    }

    public int hm() {
        return -1;
    }

    public void kg() {
        if (this.kg.xa()) {
            this.rb.gff();
        } else {
            tw();
        }
    }

    public void rb() {
    }

    public com.bytedance.sdk.openadsdk.component.tw.gff sg() {
        return this.bx;
    }

    public void fxn(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.jq.gff hmVar = new com.bytedance.sdk.openadsdk.component.jq.hm(this.fxn, this.kg);
        int iFsb = this.kg.fsb();
        if (iFsb == 5) {
            hmVar = new com.bytedance.sdk.openadsdk.component.jq.bh(this.fxn, this.kg);
        } else if (iFsb == 4) {
            hmVar = new com.bytedance.sdk.openadsdk.component.jq.rb(this.fxn, this.kg);
        }
        com.bytedance.sdk.openadsdk.component.jq.gff gffVar = hmVar;
        this.rlu = gffVar;
        viewGroup.addView(gffVar);
        this.rmu = gffVar.getBackImage();
        this.tw = gffVar.getVideoContainer();
        this.zu = gffVar.getImageView();
        this.xdg = gffVar.getClickButton();
        this.ckl = gffVar.getAdLogo();
        this.uhw = gffVar.getAdTitleTextView();
        this.ke = gffVar.getAdIconView();
        this.mve = gffVar.getScoreBar();
        this.zn = gffVar.getOverlayLayout();
        if (this.kg.ke()) {
            this.je = gffVar.getIconOnlyView();
            this.ud = gffVar.getTitle();
            this.dx = gffVar.getContent();
        }
        if (gffVar.getDspAdChoice() != null) {
            gffVar.getDspAdChoice().fxn(14, this.kg);
        }
        if (!this.kg.xa()) {
            this.jz.fxn(gffVar, this.kg, this.iwp, this.ums, this.gff);
        }
        this.jq = gffVar.getTopDisLike();
        this.hie = gffVar.getTopSkip();
        this.dgx = gffVar.getTopCountDown();
        if (gffVar instanceof com.bytedance.sdk.openadsdk.component.jq.rb) {
            ((com.bytedance.sdk.openadsdk.component.jq.rb) gffVar).setRenderListener(new rb.fxn() { // from class: com.bytedance.sdk.openadsdk.component.gff.1
                public AnonymousClass1() {
                }

                @Override // com.bytedance.sdk.openadsdk.component.jq.rb.fxn
                public void fxn(View view, int i) {
                    gff.this.rb.rb();
                }
            });
        }
    }

    private void kg(int i) {
        wc.fxn((View) this.tw, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void fxn() {
        this.ckl.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.gff.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    gff gffVar = gff.this;
                    TTWebsiteActivity.fxn(gffVar.fxn, gffVar.kg, "open_ad");
                } catch (Throwable th) {
                    dx.gff("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        bh();
        if (this.kg.xa()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.fxn.fxn fxnVarFxn = com.bytedance.sdk.openadsdk.component.fxn.kg.fxn(this.kg, this.fxn, this.mvp);
        fxnVarFxn.fxn(new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.component.gff.3
            public AnonymousClass3() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.gff.kg.fxn
            public void fxn(View view, int i) {
                gff.this.rb.rb();
            }
        });
        fxnVarFxn.fxn(this.bx);
        if (this.kg.xtn() == 1) {
            this.rlu.setOnClickListener(fxnVarFxn);
            this.rlu.setOnTouchListener(fxnVarFxn);
        }
        this.xdg.setOnClickListener(fxnVarFxn);
        this.xdg.setOnTouchListener(fxnVarFxn);
    }

    public boolean fxn(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.tw.gff gffVar = new com.bytedance.sdk.openadsdk.component.tw.gff(this.fxn);
        this.bx = gffVar;
        return gffVar.fxn(frameLayout, this.rb, this.kg);
    }

    public void fxn(Object obj) {
        try {
            if (obj instanceof Bitmap) {
                this.rmu.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.rmu.fxn().getResources(), (Bitmap) obj));
            }
        } catch (Throwable unused) {
            dx.gff("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
        }
    }

    public void fxn(com.bytedance.sdk.openadsdk.je.fxn.kg kgVar) {
        if (kgVar.kg() != null) {
            this.zu.setImageBitmap(kgVar.kg());
            return;
        }
        Drawable drawableHm = kgVar.hm();
        if (drawableHm != null) {
            this.zu.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(drawableHm)) {
                C1419oOooooOooo.m3993oOooOoOooO(drawableHm).start();
            }
            this.zu.setImageDrawable(drawableHm);
            return;
        }
        if (this.kg.mq() == null || this.kg.mq().get(0) == null) {
            return;
        }
        Drawable drawableFxn = com.bytedance.sdk.openadsdk.utils.rmu.fxn(kgVar.gff(), this.kg.mq().get(0).kg());
        this.zu.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.zu.setImageDrawable(drawableFxn);
    }

    public void fxn(int i) {
        wc.fxn((View) this.zu, i);
    }

    public void fxn(float f, float f2) {
        this.iwp = f;
        this.ums = f2;
    }

    public void fxn(int i, boolean z) {
        tw twVar;
        if (this.hie == null || (twVar = this.dgx) == null) {
            return;
        }
        if (z) {
            if (twVar.getVisibility() != 8) {
                this.dgx.setVisibility(8);
            }
            if (this.hie.getVisibility() != 0) {
                this.hie.setVisibility(0);
                return;
            }
            return;
        }
        this.dgx.setText(i + "s");
        if (this.dgx.getVisibility() != 0) {
            this.dgx.setVisibility(0);
        }
    }
}
