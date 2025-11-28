package com.bytedance.adsdk.ugeno.kg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.ckl;
import com.bytedance.adsdk.ugeno.core.dgx;
import com.bytedance.adsdk.ugeno.core.hie;
import com.bytedance.adsdk.ugeno.core.je;
import com.bytedance.adsdk.ugeno.core.kg.hm;
import com.bytedance.adsdk.ugeno.core.kg.rb;
import com.bytedance.adsdk.ugeno.core.rlu;
import com.bytedance.adsdk.ugeno.core.sg;
import com.bytedance.adsdk.ugeno.core.tw;
import com.bytedance.adsdk.ugeno.core.xdg;
import com.bytedance.adsdk.ugeno.core.zu;
import com.bytedance.adsdk.ugeno.fxn;
import com.bytedance.adsdk.ugeno.fxn.bh;
import com.bytedance.adsdk.ugeno.hm;
import com.bytedance.adsdk.ugeno.hm.jq;
import com.bytedance.adsdk.ugeno.kg.fxn;
import com.bytedance.adsdk.ugeno.sg.fxn;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.express.m.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class gff<T extends View> implements View.OnTouchListener, ckl.fxn, ckl.kg, hm {
    protected bh afz;
    protected Map<Integer, rlu> an;
    private boolean asy;
    protected float ax;
    protected float bfa;
    protected float bgy;
    protected fxn<ViewGroup> bh;
    private boolean bmc;
    protected boolean bx;
    private com.bytedance.adsdk.ugeno.hm.fxn.fxn bz;
    protected boolean ci;
    private boolean cj;
    protected float ckl;
    private boolean ctw;
    protected float deg;
    protected String dgx;
    protected float dpn;
    protected float dx;
    protected boolean ei;
    protected float fa;
    protected boolean fe;
    protected fxn.C0141fxn fqm;
    protected boolean fqt;
    protected boolean fsb;
    private boolean fxn;
    protected ViewGroup.LayoutParams gaw;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.kg.kg gb;
    protected JSONObject gff;
    protected float ggo;
    private JSONObject gq;
    protected float gs;
    protected String hb;
    protected boolean hie;
    protected JSONObject hm;
    protected jq hx;

    @Deprecated
    private rb ib;
    protected float ibh;
    protected float ig;
    protected boolean ij;
    protected boolean ils;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.kg.gff iqs;
    protected boolean iwp;
    private boolean izz;
    private boolean jch;
    protected float je;
    private com.bytedance.adsdk.ugeno.core.fxn jg;
    protected dgx jq;
    private boolean jt;
    protected boolean jz;
    protected float ke;
    protected boolean kee;
    protected Context kg;
    protected boolean kwc;
    protected int kwn;
    protected float ln;
    private GradientDrawable lu;
    protected tw lz;
    protected float mcr;
    private String mq;
    protected float mve;
    protected String mvp;
    protected float ncz;
    protected float np;

    @Deprecated
    private hm.fxn nu;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.kg.bh on;
    protected xdg oot;
    private boolean oox;
    private boolean op;
    private String opx;
    private je pek;
    private float pfi;
    protected float pjf;
    protected float ps;
    protected String qhf;
    protected boolean qn;
    protected boolean qu;
    private boolean qx;
    protected T rb;
    private hie rhk;
    protected float rlu;
    protected float rmu;
    protected float rns;
    private boolean rp;
    protected float rrd;
    protected boolean rz;

    /* renamed from: sg */
    protected fxn<ViewGroup> f19935sg;
    protected int swx;
    private boolean ta;
    protected sg.fxn tw;
    protected float ud;
    protected boolean uhw;
    private boolean ul;
    private boolean um;
    protected float ums;
    private boolean unf;
    protected float uws;
    protected com.bytedance.adsdk.ugeno.core.bh uz;
    private boolean vd;
    private boolean vkm;
    protected com.bytedance.adsdk.ugeno.fxn.fxn vts;
    protected ImageView.ScaleType wc;
    protected float xdg;
    private boolean xga;
    protected float xtn;
    private long yup;
    protected boolean yws;
    protected ckl yx;
    private boolean zc;
    protected float zk;
    protected float zn;
    protected float zu;
    protected int zz;

    /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            gff gffVar = gff.this;
            if (gffVar.lz != null) {
                boolean unused = gffVar.asy;
            }
        }
    }

    /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.d("GesThrough_UGenWidget", "UGenWidget onClick handling");
            gff gffVar = gff.this;
            if (gffVar.yx == null || !gffVar.asy) {
                return;
            }
            gff gffVar2 = gff.this;
            ckl cklVar = gffVar2.yx;
            rlu rluVar = gffVar2.an.get(1);
            gff gffVar3 = gff.this;
            cklVar.fxn(rluVar, gffVar3, gffVar3);
        }
    }

    /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$3 */
    public class AnonymousClass3 {
        public AnonymousClass3() {
        }
    }

    /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$4 */
    public class AnonymousClass4 implements fxn.InterfaceC0134fxn {

        /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$4$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap fxn;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                gff.this.fxn(new BitmapDrawable(bitmap));
            }
        }

        /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$4$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ Bitmap fxn;

            public AnonymousClass2(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                gff.this.fxn(new BitmapDrawable(bitmap));
            }
        }

        public AnonymousClass4() {
        }

        @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
        public void fxn(Bitmap bitmap) {
            if (bitmap == null) {
                return;
            }
            gff gffVar = gff.this;
            if (!gffVar.ei) {
                com.bytedance.adsdk.ugeno.sg.tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.kg.gff.4.2
                    final /* synthetic */ Bitmap fxn;

                    public AnonymousClass2(Bitmap bitmap2) {
                        bitmap = bitmap2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        gff.this.fxn(new BitmapDrawable(bitmap));
                    }
                });
                return;
            }
            Bitmap bitmapFxn = com.bytedance.adsdk.ugeno.sg.tw.fxn(gffVar.kg, bitmap2, (int) gffVar.zk);
            if (bitmapFxn != null) {
                com.bytedance.adsdk.ugeno.sg.tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.kg.gff.4.1
                    final /* synthetic */ Bitmap fxn;

                    public AnonymousClass1(Bitmap bitmapFxn2) {
                        bitmap = bitmapFxn2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        gff.this.fxn(new BitmapDrawable(bitmap));
                    }
                });
            }
        }
    }

    public gff(Context context) {
        this(context, null);
    }

    private void fe() {
        float f = this.fsb ? this.deg : this.ps;
        float f2 = this.kwc ? this.pjf : this.ps;
        float f3 = this.fqt ? this.np : this.ps;
        float f4 = this.fe ? this.xtn : this.ps;
        this.lu.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
    }

    private void fqt() {
        if (TextUtils.equals("dashed", this.hb)) {
            GradientDrawable gradientDrawable = this.lu;
            float f = this.ln;
            gradientDrawable.setStroke((int) f, this.kwn, 3.0f * f, f);
        } else {
            if (!TextUtils.equals("dotted", this.hb)) {
                this.lu.setStroke((int) this.ln, this.kwn);
                return;
            }
            GradientDrawable gradientDrawable2 = this.lu;
            float f2 = this.ln;
            gradientDrawable2.setStroke((int) f2, this.kwn, f2 / 2.0f, f2);
        }
    }

    private void hie() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.dgx);
        this.rb.setContentDescription(sb);
    }

    @Deprecated
    private void hm() throws JSONException {
        com.bytedance.adsdk.ugeno.core.kg.hm hmVarHm;
        this.rb.setVisibility(this.zz);
        float f = this.rrd;
        if (f != 0.0f) {
            this.rb.setRotation(f);
        }
        sg.fxn fxnVar = this.tw;
        if (fxnVar != null && TextUtils.isEmpty(fxnVar.kg())) {
            this.rb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.kg.gff.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    gff gffVar = gff.this;
                    if (gffVar.lz != null) {
                        boolean unused = gffVar.asy;
                    }
                }
            });
        } else if (kg(1) && !this.izz) {
            this.rb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.kg.gff.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Log.d("GesThrough_UGenWidget", "UGenWidget onClick handling");
                    gff gffVar = gff.this;
                    if (gffVar.yx == null || !gffVar.asy) {
                        return;
                    }
                    gff gffVar2 = gff.this;
                    ckl cklVar = gffVar2.yx;
                    rlu rluVar = gffVar2.an.get(1);
                    gff gffVar3 = gff.this;
                    cklVar.fxn(rluVar, gffVar3, gffVar3);
                }
            });
        }
        if (this.yx != null && kg(4)) {
            if (kg(1)) {
                Log.d("GesThrough_UGenWidget", "onSlide & onTap, view.id: " + ils());
                this.ul = true;
                this.ib = new rb(this.kg, this.an.get(4), this.an.get(1), this.ul, kwc());
            } else {
                Log.d("GesThrough_UGenWidget", "onSlide only, view.id: " + ils());
                this.ib = new rb(this.kg, this.an.get(4), this.ul, kwc());
            }
        }
        if (this.yx != null && kg(1) && this.izz) {
            Log.d("GesThrough_UGenWidget", "onTap only, mOnlyTap: " + this.izz + ", view.id: " + ils());
            this.iqs = new com.bytedance.adsdk.ugeno.core.kg.gff(this.kg, this.an.get(1));
        }
        jq();
        if (this.yx != null && kg(3) && (hmVarHm = com.bytedance.adsdk.ugeno.rb.fxn().hm()) != null) {
            this.nu = hmVarHm.fxn(this.kg, this);
            new Object() { // from class: com.bytedance.adsdk.ugeno.kg.gff.3
                public AnonymousClass3() {
                }
            };
        }
        if (this.yx != null && kg(9)) {
            com.bytedance.adsdk.ugeno.core.kg.bh bhVar = new com.bytedance.adsdk.ugeno.core.kg.bh(this.kg, this.an.get(9), this);
            this.on = bhVar;
            bhVar.fxn(this.yx);
        }
        if (kg(10)) {
            com.bytedance.adsdk.ugeno.core.kg.kg kgVar = new com.bytedance.adsdk.ugeno.core.kg.kg(this.kg, this.an.get(10), this);
            this.gb = kgVar;
            kgVar.fxn(this.yx);
        }
    }

    private void jq() throws JSONException {
        rlu rluVar;
        if (this.yx == null || !kg(18) || (rluVar = this.an.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectGff = rluVar.gff();
        if (jSONObjectGff != null) {
            try {
                jSONObjectGff.put("rotateZ", com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectGff.optString("rotateZ"), this.hm));
            } catch (JSONException unused) {
            }
        }
        this.yx.fxn(rluVar, this, this);
    }

    public sg.fxn ax() {
        return this.tw;
    }

    public gff<T> bh(String str) {
        return gff(str);
    }

    public ckl bx() {
        return this.yx;
    }

    public boolean ci() {
        return this.hie;
    }

    public float ckl() {
        return this.ncz;
    }

    public float deg() {
        T t = this.rb;
        if (t instanceof com.bytedance.adsdk.ugeno.fxn.sg) {
            return ((com.bytedance.adsdk.ugeno.fxn.sg) t).getRipple();
        }
        return 0.0f;
    }

    public T dgx() {
        return this.rb;
    }

    public float dx() {
        return this.ibh;
    }

    public void ei() {
    }

    public boolean fsb() {
        return this.jch;
    }

    public T fxn() {
        return null;
    }

    public ViewGroup.LayoutParams ggo() {
        return this.gaw;
    }

    public String ij() {
        return this.mvp;
    }

    public String ils() {
        return this.dgx;
    }

    public float iwp() {
        return this.dpn;
    }

    public float je() {
        return this.mcr;
    }

    public float jz() {
        return this.ps;
    }

    public JSONObject ke() {
        return this.gff;
    }

    public void kee() {
    }

    public void kg(JSONObject jSONObject) {
        this.hm = jSONObject;
        rlu();
    }

    public boolean kwc() {
        return this.vd;
    }

    public void mve() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapFxn;
        if (TextUtils.isEmpty(this.qhf)) {
            if (this.qu) {
                fxn(this.fqm);
                return;
            } else {
                this.lu.setColor(this.swx);
                hm(this.swx);
                return;
            }
        }
        if (!this.qhf.startsWith("local://")) {
            zn();
            return;
        }
        String strReplace = this.qhf.replace("local://", "");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.ei ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.kg.getResources().openRawResource(com.bytedance.adsdk.ugeno.sg.hm.kg(this.kg, strReplace)), null, options);
            if (this.ei && (bitmapFxn = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, bitmapDecodeStream, (int) this.zk)) != null) {
                bitmapDrawable = new BitmapDrawable(this.kg.getResources(), bitmapFxn);
                fxn(bitmapDrawable);
            } else {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.kg.getResources(), bitmapDecodeStream);
                bitmapDrawable = bitmapDrawable2;
                fxn(bitmapDrawable);
            }
        } catch (Throwable unused) {
        }
    }

    public JSONObject mvp() {
        return this.hm;
    }

    public float np() {
        T t = this.rb;
        if (t instanceof com.bytedance.adsdk.ugeno.fxn.sg) {
            return ((com.bytedance.adsdk.ugeno.fxn.sg) t).getShine();
        }
        return 0.0f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        rb rbVar;
        ckl cklVar;
        com.bytedance.adsdk.ugeno.core.kg.gff gffVar;
        Log.d("GesThrough_UGenWidget", "UGenWidget onTouch event: " + motionEvent.toString());
        int action = motionEvent.getAction();
        if (action == 0) {
            ei();
        } else if (action == 1 || action == 3) {
            kee();
        }
        xdg xdgVar = this.oot;
        if (xdgVar != null) {
            xdgVar.fxn(this, motionEvent);
        }
        if (kg(17) && motionEvent.getAction() == 0) {
            this.yx.fxn(this.an.get(17), this, this);
        }
        if (kg(1) && this.izz && (cklVar = this.yx) != null && (gffVar = this.iqs) != null) {
            return gffVar.fxn(cklVar, this, motionEvent);
        }
        ckl cklVar2 = this.yx;
        if (cklVar2 != null && (rbVar = this.ib) != null) {
            return rbVar.fxn(cklVar2, this, motionEvent, kwc());
        }
        jq jqVar = this.hx;
        if (jqVar != null) {
            return jqVar.fxn(motionEvent);
        }
        return false;
    }

    public float pjf() {
        T t = this.rb;
        if (t instanceof com.bytedance.adsdk.ugeno.fxn.sg) {
            return ((com.bytedance.adsdk.ugeno.fxn.sg) t).getStretch();
        }
        return 0.0f;
    }

    public boolean ps() {
        return this.uws > 0.0f;
    }

    public boolean qhf() {
        return this.qn;
    }

    public gff<T> rb(String str) {
        return kg(str);
    }

    public void rlu() {
        this.vd = this.hm.optBoolean("gesture_through_enable", false);
        Log.d("GesThrough_UGenWidget", "mGestureThroughEnabled: " + this.vd);
    }

    public float rmu() {
        return this.ig;
    }

    public fxn rz() {
        return this.bh;
    }

    public void sg() {
        com.bytedance.adsdk.ugeno.core.fxn fxnVar = this.jg;
        if (fxnVar != null) {
            hie hieVar = new hie(this.rb, fxnVar);
            this.rhk = hieVar;
            hieVar.fxn();
        }
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVar2 = this.vts;
        if (fxnVar2 != null) {
            fxnVar2.fxn();
        }
        bh bhVar = this.afz;
        if (bhVar != null) {
            bhVar.kg();
        }
        jq jqVar = this.hx;
        if (jqVar != null) {
            jqVar.rb();
        }
        if (this.gb != null && kg(10)) {
            this.gb.fxn();
        }
        if (this.on != null && kg(9)) {
            this.on.fxn();
        }
        rb rbVar = this.ib;
        if (rbVar != null) {
            rbVar.fxn();
        }
        this.yup = System.currentTimeMillis();
    }

    public int swx() {
        return (int) this.zu;
    }

    public void tw() {
        hie hieVar = this.rhk;
        if (hieVar != null) {
            hieVar.kg();
        }
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVar = this.vts;
        if (fxnVar != null) {
            fxnVar.gff();
        }
        bh bhVar = this.afz;
        if (bhVar != null) {
            bhVar.gff();
        }
    }

    public float ud() {
        return this.fa;
    }

    public long uhw() {
        return this.yup;
    }

    public float ums() {
        return this.rrd;
    }

    public int wc() {
        return this.swx;
    }

    public float xdg() {
        return this.bfa;
    }

    public float xtn() {
        T t = this.rb;
        if (t instanceof com.bytedance.adsdk.ugeno.fxn.sg) {
            return ((com.bytedance.adsdk.ugeno.fxn.sg) t).getRubIn();
        }
        return 0.0f;
    }

    public int yws() {
        return (int) this.rlu;
    }

    public com.bytedance.adsdk.ugeno.hm.fxn.fxn zk() {
        return this.bz;
    }

    public void zn() {
        com.bytedance.adsdk.ugeno.rb.fxn().kg().fxn(this.jq, this.qhf, new fxn.InterfaceC0134fxn() { // from class: com.bytedance.adsdk.ugeno.kg.gff.4

            /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$4$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap fxn;

                public AnonymousClass1(Bitmap bitmapFxn2) {
                    bitmap = bitmapFxn2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    gff.this.fxn(new BitmapDrawable(bitmap));
                }
            }

            /* renamed from: com.bytedance.adsdk.ugeno.kg.gff$4$2 */
            public class AnonymousClass2 implements Runnable {
                final /* synthetic */ Bitmap fxn;

                public AnonymousClass2(Bitmap bitmap2) {
                    bitmap = bitmap2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    gff.this.fxn(new BitmapDrawable(bitmap));
                }
            }

            public AnonymousClass4() {
            }

            @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
            public void fxn(Bitmap bitmap2) {
                if (bitmap2 == null) {
                    return;
                }
                gff gffVar = gff.this;
                if (!gffVar.ei) {
                    com.bytedance.adsdk.ugeno.sg.tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.kg.gff.4.2
                        final /* synthetic */ Bitmap fxn;

                        public AnonymousClass2(Bitmap bitmap22) {
                            bitmap = bitmap22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            gff.this.fxn(new BitmapDrawable(bitmap));
                        }
                    });
                    return;
                }
                Bitmap bitmapFxn2 = com.bytedance.adsdk.ugeno.sg.tw.fxn(gffVar.kg, bitmap22, (int) gffVar.zk);
                if (bitmapFxn2 != null) {
                    com.bytedance.adsdk.ugeno.sg.tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.kg.gff.4.1
                        final /* synthetic */ Bitmap fxn;

                        public AnonymousClass1(Bitmap bitmapFxn22) {
                            bitmap = bitmapFxn22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            gff.this.fxn(new BitmapDrawable(bitmap));
                        }
                    });
                }
            }
        });
    }

    public void zu() {
        this.rb.setPadding((int) (this.rz ? this.mve : this.ke), (int) (this.ij ? this.ggo : this.ke), (int) (this.ils ? this.zn : this.ke), (int) (this.yws ? this.ax : this.ke));
    }

    public gff(Context context, fxn<ViewGroup> fxnVar) {
        this.rlu = -2.0f;
        this.zu = -2.0f;
        this.hb = "solid";
        this.zz = 0;
        this.qn = true;
        this.rns = 0.0f;
        this.ncz = 0.0f;
        this.bfa = 0.0f;
        this.bgy = 1.0f;
        this.ig = 1.0f;
        this.mcr = 1.0f;
        this.gs = 0.0f;
        this.fa = 0.0f;
        this.ibh = 0.0f;
        this.rrd = 0.0f;
        this.dpn = 1.0f;
        this.qx = true;
        this.asy = true;
        this.xga = false;
        this.unf = false;
        this.vd = false;
        this.pfi = 12.0f;
        this.kg = context;
        this.bh = fxnVar;
        this.an = new HashMap();
        this.lu = new GradientDrawable();
        this.rb = (T) fxn();
    }

    private ImageView.ScaleType dgx(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.wc = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.wc = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.wc = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.wc = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.wc;
    }

    private void gff() {
        if (this.fxn) {
            this.rb.setTranslationX(this.ncz);
        }
        if (this.bmc) {
            this.rb.setTranslationY(this.bfa);
        }
        if (this.vkm) {
            this.rb.setScaleX(this.ig);
        }
        if (this.oox) {
            this.rb.setScaleY(this.mcr);
        }
        if (this.jt) {
            this.rb.setRotation(this.gs);
        }
        if (this.cj) {
            this.rb.setRotationX(this.fa);
        }
        if (this.op) {
            this.rb.setRotationY(-this.ibh);
        }
        if (this.zc) {
            this.rb.setAlpha(this.dpn);
        }
        float f = this.rrd;
        if (f != 0.0f) {
            this.rb.setRotation(f);
        }
        if (this.jt || this.cj || this.op) {
            this.rb.setCameraDistance(10000.0f);
        }
    }

    private boolean mvp(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, o.m0);
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public void bh() {
        if (this.pek == null || this.ctw) {
            return;
        }
        this.ctw = true;
    }

    public void fxn(JSONObject jSONObject) throws JSONException {
        this.hm = jSONObject;
        rlu();
        JSONObject jSONObject2 = this.gff;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        fxn.C0140fxn c0140fxnHie = this.bh != null ? this.bh.hie() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strFxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(this.gff.optString(next), jSONObject);
            fxn(next, strFxn);
            if (c0140fxnHie != null) {
                c0140fxnHie.fxn(this.kg, next, strFxn);
            }
        }
        if (c0140fxnHie != null) {
            fxn(c0140fxnHie.fxn());
        }
        if (this.gq == null || this.hm == null) {
            return;
        }
        try {
            if (!ci()) {
                this.hm.put("i18n", this.gq);
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("i18n", this.gq);
            this.hm.put("xNode", jSONObject3);
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public void rb() {
        if (this.pek == null || this.um) {
            return;
        }
        this.um = true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void kg() throws JSONException {
        mve();
        zu();
        gff(this.zz);
        gff();
        hm();
        jq jqVar = this.hx;
        if (jqVar != null) {
            jqVar.fxn();
            this.hx.kg();
            this.hx.gff();
        }
        this.rb.setOnTouchListener(this);
        hie();
        ViewGroup viewGroup = (ViewGroup) this.rb.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.qx);
        }
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVar = this.vts;
        if (fxnVar != null) {
            fxnVar.hm();
        }
        bh bhVar = this.afz;
        if (bhVar != null) {
            bhVar.fxn();
        }
        jq jqVar2 = this.hx;
        if (jqVar2 != null) {
            jqVar2.hm();
        }
        if (this.yx == null || !kg(22)) {
            return;
        }
        this.yx.fxn(this.an.get(22), this, this);
    }

    public com.bytedance.adsdk.ugeno.fxn.fxn hie(String str) {
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVar = this.vts;
        if (fxnVar != null && TextUtils.equals(str, fxnVar.rb())) {
            return this.vts;
        }
        bh bhVar = this.afz;
        if (bhVar != null) {
            return bhVar.fxn(str);
        }
        return null;
    }

    public void bh(int i) {
        if (ci()) {
            T t = this.rb;
            if (t instanceof kg) {
                ((kg) t).kg(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof kg) {
                ((kg) viewParent).kg(this.rb, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.rb.getLayoutParams();
        layoutParams.height = i;
        this.rb.setLayoutParams(layoutParams);
    }

    public void rb(int i) {
        if (ci()) {
            T t = this.rb;
            if (t instanceof kg) {
                ((kg) t).fxn(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof kg) {
                ((kg) viewParent).fxn(this.rb, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.rb.getLayoutParams();
        layoutParams.width = i;
        this.rb.setLayoutParams(layoutParams);
    }

    public void tw(String str) {
        this.mvp = str;
    }

    public List<com.bytedance.adsdk.ugeno.hm.hm.gff> jq(String str) {
        jq jqVar;
        if (TextUtils.isEmpty(str) || (jqVar = this.hx) == null) {
            return null;
        }
        return jqVar.fxn(str);
    }

    public void sg(String str) {
        this.dgx = str;
    }

    public void fxn(je jeVar) {
        this.pek = jeVar;
    }

    public void fxn(xdg xdgVar) {
        this.oot = xdgVar;
    }

    public void fxn(ckl cklVar) {
        this.yx = cklVar;
    }

    public void gff(int i) {
        ViewParent viewParent = (ViewGroup) this.rb.getParent();
        if (viewParent instanceof kg) {
            ((kg) viewParent).gff(this.rb, i);
        } else {
            this.rb.setVisibility(i);
        }
    }

    public void fxn(fxn.C0141fxn c0141fxn) {
        if (c0141fxn == null) {
            return;
        }
        this.lu.setShape(0);
        this.lu.setOrientation(c0141fxn.fxn);
        if (Build.VERSION.SDK_INT >= 29) {
            this.lu.setColors(c0141fxn.kg, c0141fxn.gff);
        } else {
            this.lu.setColors(c0141fxn.kg);
        }
        fe();
        fqt();
        this.rb.setBackground(this.lu);
    }

    public boolean kg(int i) {
        Map<Integer, rlu> map = this.an;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    public void gff(JSONObject jSONObject) {
        this.gff = jSONObject;
    }

    public gff<T> kg(String str) {
        if (TextUtils.isEmpty(this.mvp) || !TextUtils.equals(this.mvp, str)) {
            return null;
        }
        return this;
    }

    public gff<T> gff(String str) {
        if (hie(str) != null) {
            return this;
        }
        return null;
    }

    public void kg(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.an == null) {
            return;
        }
        try {
            int iFxn = zu.fxn(str).fxn();
            rlu rluVar = new rlu();
            rluVar.fxn(iFxn);
            rluVar.fxn(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (iFxn == 3) {
                try {
                    this.pfi = Float.parseFloat(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("shakeAmplitude"), this.hm));
                } catch (NumberFormatException unused) {
                    this.pfi = 12.0f;
                }
            }
            if (!(this.yx instanceof com.bytedance.adsdk.ugeno.core.fxn.kg)) {
                fxn(iFxn, jSONObject, rluVar);
                return;
            }
            throw null;
        } catch (JSONException unused2) {
        }
    }

    public void fxn(Drawable drawable) {
        this.rb.setBackground(drawable);
    }

    public void fxn(ViewGroup.LayoutParams layoutParams) {
        T t = this.rb;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.gaw = layoutParams;
    }

    public void hm(int i) {
        this.lu.setShape(0);
        this.lu.setColor(i);
        fe();
        fqt();
        this.rb.setBackground(this.lu);
    }

    public void fxn(boolean z, boolean z2) {
        if (this.rb != null) {
            fxn(this.gaw);
            if (z) {
                rb((int) this.rlu);
            }
            if (z2) {
                bh((int) this.zu);
            }
        }
    }

    public gff<T> hm(String str) {
        return fxn(str);
    }

    public void fxn(sg.fxn fxnVar) {
        this.tw = fxnVar;
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public void kg(Canvas canvas) {
        if (this instanceof fxn) {
            com.bytedance.adsdk.ugeno.fxn.fxn fxnVar = this.vts;
            if (fxnVar != null) {
                fxnVar.kg(canvas);
            }
            bh bhVar = this.afz;
            if (bhVar != null) {
                bhVar.kg(canvas);
            }
        }
    }

    public gff<T> fxn(String str) {
        if (TextUtils.isEmpty(this.dgx) || !TextUtils.equals(this.dgx, str)) {
            return null;
        }
        return this;
    }

    public void fxn(boolean z) {
        this.hie = z;
    }

    public void fxn(fxn fxnVar) {
        this.bh = fxnVar;
    }

    public void fxn(dgx dgxVar) {
        this.jq = dgxVar;
    }

    public void fxn(tw twVar) {
        this.lz = twVar;
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public void kg(int i, int i2, int i3, int i4) {
        hie hieVar = this.rhk;
        if (hieVar != null) {
            hieVar.fxn(i, i2);
        }
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVar = this.vts;
        if (fxnVar != null) {
            fxnVar.fxn(i, i2);
        }
        bh bhVar = this.afz;
        if (bhVar != null) {
            bhVar.fxn(i, i2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void fxn(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    c = 0;
                    break;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    c = 1;
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    c = 2;
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    c = 3;
                    break;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    c = 4;
                    break;
                }
                break;
            case -1375815020:
                if (str.equals("minWidth")) {
                    c = 5;
                    break;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    c = 6;
                    break;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    c = 7;
                    break;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    c = '\b';
                    break;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    c = '\t';
                    break;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    c = '\n';
                    break;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    c = 11;
                    break;
                }
                break;
            case -1291329255:
                if (str.equals("events")) {
                    c = '\f';
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c = '\r';
                    break;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    c = 14;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c = 15;
                    break;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    c = 16;
                    break;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    c = 17;
                    break;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    c = 18;
                    break;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    c = 19;
                    break;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    c = 20;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 21;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 22;
                    break;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    c = 23;
                    break;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    c = 24;
                    break;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    c = 25;
                    break;
                }
                break;
            case -133587431:
                if (str.equals("minHeight")) {
                    c = 26;
                    break;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    c = 27;
                    break;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    c = 28;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c = 29;
                    break;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    c = 30;
                    break;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    c = 31;
                    break;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    c = ' ';
                    break;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    c = '!';
                    break;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    c = '\"';
                    break;
                }
                break;
            case 109250890:
                if (str.equals(TextureRenderKeys.KEY_IS_SCALE)) {
                    c = '#';
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c = Typography.dollar;
                    break;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    c = '%';
                    break;
                }
                break;
            case 314070383:
                if (str.equals("animations")) {
                    c = Typography.amp;
                    break;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    c = '\'';
                    break;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    c = '(';
                    break;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    c = ')';
                    break;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    c = '*';
                    break;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    c = '+';
                    break;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    c = AbstractJsonLexerKt.COMMA;
                    break;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    c = '-';
                    break;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    c = '.';
                    break;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    c = '/';
                    break;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    c = '0';
                    break;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    c = '1';
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c = '2';
                    break;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    c = '3';
                    break;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    c = '4';
                    break;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    c = '5';
                    break;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    c = '6';
                    break;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    c = '7';
                    break;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    c = '8';
                    break;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    c = '9';
                    break;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    c = AbstractJsonLexerKt.COLON;
                    break;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    c = ';';
                    break;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    c = Typography.less;
                    break;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    c = '=';
                    break;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    c = Typography.greater;
                    break;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    c = '?';
                    break;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    c = '@';
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = 'A';
                    break;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    c = 'B';
                    break;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    c = 'C';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.asy = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, true);
                break;
            case 1:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 18:
            case '!':
            case '\'':
            case '0':
            case '3':
            case '6':
            case '>':
            case '@':
                kg(str, str2);
                break;
            case 2:
                this.fxn = true;
                this.ncz = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case 3:
                this.bmc = true;
                this.bfa = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f));
                break;
            case 4:
                this.mve = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.rz = true;
                break;
            case 5:
                this.dx = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case 11:
            case '7':
                if (com.bytedance.adsdk.ugeno.sg.fxn.gff(str2)) {
                    this.qu = true;
                    this.fqm = com.bytedance.adsdk.ugeno.sg.fxn.kg(str2);
                    break;
                } else {
                    this.swx = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2, 0);
                    this.qu = false;
                    break;
                }
            case '\f':
                this.hx = jq.fxn(this, str2);
                break;
            case '\r':
                this.zc = true;
                this.dpn = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 1.0f);
                break;
            case 14:
                this.deg = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.fsb = true;
                break;
            case 15:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.zu = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.zu = -2.0f;
                } else {
                    this.zu = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                }
                this.unf = true;
                break;
            case 16:
                this.ckl = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                break;
            case 17:
                this.je = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.bx = true;
                break;
            case 19:
            case '8':
                this.qhf = str2;
                break;
            case 20:
                this.jt = true;
                this.gs = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case 21:
                this.vkm = true;
                this.ig = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case 22:
                this.oox = true;
                this.mcr = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case 23:
                this.ke = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.ci = true;
                break;
            case 24:
                this.mq = str2;
                break;
            case 25:
                this.ud = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.uhw = true;
                break;
            case 26:
                this.ums = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case 27:
                this.dgx = str2;
                break;
            case 28:
                this.gq = com.bytedance.adsdk.ugeno.sg.kg.fxn(str2, (JSONObject) null);
                break;
            case 29:
                this.mvp = str2;
                break;
            case 30:
                float fFxn = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                this.zk = fFxn;
                if (fFxn > 0.0f) {
                    this.ei = true;
                    break;
                }
                break;
            case 31:
                this.ggo = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.ij = true;
                break;
            case ' ':
                this.opx = str2;
                break;
            case '\"':
                this.uws = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case '#':
                this.vkm = true;
                this.oox = true;
                float[] fArrGff = com.bytedance.adsdk.ugeno.fxn.hm.gff(str2);
                this.ig = fArrGff[0];
                this.mcr = fArrGff[1];
                break;
            case '$':
                if (TextUtils.equals(str2, "match_parent")) {
                    this.rlu = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.rlu = -2.0f;
                } else {
                    this.rlu = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                }
                this.xga = true;
                break;
            case '%':
                this.ax = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.yws = true;
                break;
            case '&':
                List<com.bytedance.adsdk.ugeno.fxn.gff> listFxn = com.bytedance.adsdk.ugeno.fxn.hm.fxn(str2, this.hm);
                if (listFxn != null && !listFxn.isEmpty()) {
                    this.afz = new bh(this.kg, this, listFxn);
                    break;
                }
                break;
            case '(':
                this.pjf = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.kwc = true;
                break;
            case ')':
                this.qx = mvp(str2);
                break;
            case '*':
                this.np = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.fqt = true;
                break;
            case '+':
                this.xtn = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.fe = true;
                break;
            case ',':
                this.zn = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.ils = true;
                break;
            case '-':
                this.kwn = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                break;
            case '.':
                this.hb = str2;
                break;
            case '/':
                this.ln = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                break;
            case '1':
                this.rmu = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.jz = true;
                break;
            case '2':
                this.fxn = true;
                this.bmc = true;
                float[] fArrGff2 = com.bytedance.adsdk.ugeno.fxn.hm.gff(str2);
                this.ncz = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, fArrGff2[0]);
                this.bfa = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, fArrGff2[1]);
                break;
            case '4':
                try {
                    this.vts = new com.bytedance.adsdk.ugeno.fxn.fxn(this.kg, this, com.bytedance.adsdk.ugeno.fxn.hm.fxn(new JSONObject(str2), this.hm));
                    break;
                } catch (JSONException unused) {
                    return;
                }
            case '5':
                this.jg = com.bytedance.adsdk.ugeno.core.fxn.fxn(str2, this);
                break;
            case '9':
                this.kee = true;
                this.wc = dgx(str2);
                break;
            case ':':
                this.ps = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                break;
            case ';':
                this.cj = true;
                this.fa = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case '<':
                this.op = true;
                this.ibh = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case '=':
                this.rrd = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, 0.0f);
                break;
            case '?':
                this.jch = com.bytedance.adsdk.ugeno.sg.gff.fxn(str2, false);
                break;
            case 'A':
                if (TextUtils.equals("visible", str2)) {
                    this.zz = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.zz = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals(o.m0, str2)) {
                    this.zz = 8;
                }
                this.rb.setVisibility(this.zz);
                break;
            case 'B':
                this.xdg = com.bytedance.adsdk.ugeno.sg.tw.fxn(this.kg, str2);
                this.iwp = true;
                break;
            case 'C':
                this.qn = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    public gff kg(gff gffVar) {
        return (gffVar.rz() == null && (gffVar instanceof fxn)) ? gffVar : kg(gffVar.rz());
    }

    @Deprecated
    public void fxn(int i, JSONObject jSONObject, rlu rluVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
        if (jSONObjectOptJSONObject != null) {
            rlu rluVar2 = new rlu();
            rluVar2.fxn(jSONObjectOptJSONObject);
            rluVar2.fxn(this);
            rluVar.fxn(rluVar2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
        if (jSONObjectOptJSONObject2 != null) {
            rlu rluVar3 = new rlu();
            rluVar3.fxn(jSONObjectOptJSONObject2);
            rluVar3.fxn(this);
            rluVar.kg(rluVar3);
        }
        rluVar.fxn(jSONObject);
        this.an.put(Integer.valueOf(i), rluVar);
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public int[] fxn(int i, int i2) {
        if (this.uws > 0.0f) {
            if (this.xga) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.uws;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.unf) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.uws;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.pek != null && !this.ta) {
            this.ta = true;
        }
        return new int[]{i, i2};
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public void fxn(int i, int i2, int i3, int i4) {
        if (this.pek == null || this.rp) {
            return;
        }
        this.rp = true;
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public void fxn(Canvas canvas, IAnimation iAnimation) {
        hie hieVar = this.rhk;
        if (hieVar != null) {
            hieVar.fxn(canvas, iAnimation);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.hm
    public void fxn(Canvas canvas) {
        if (this instanceof fxn) {
            return;
        }
        com.bytedance.adsdk.ugeno.fxn.fxn fxnVar = this.vts;
        if (fxnVar != null) {
            fxnVar.fxn(canvas);
        }
        bh bhVar = this.afz;
        if (bhVar != null) {
            bhVar.fxn(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ckl.kg
    public void fxn(rlu rluVar) {
        fxn<ViewGroup> fxnVar;
        gff<T> gffVarHm;
        if (rluVar == null || rluVar.gff() == null || !TextUtils.equals(rluVar.gff().optString("type"), "onDismiss")) {
            return;
        }
        String strOptString = rluVar.gff().optString("nodeId");
        gff(8);
        this.f19935sg = (fxn) kg(this);
        if (TextUtils.isEmpty(strOptString) || (fxnVar = this.f19935sg) == null || (gffVarHm = fxnVar.hm(strOptString)) == null) {
            return;
        }
        gffVarHm.gff(8);
    }

    public void fxn(com.bytedance.adsdk.ugeno.hm.fxn.fxn fxnVar) {
        this.bz = fxnVar;
    }

    public void fxn(String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.hm.hm.gff> listJq = jq(str);
        if (listJq == null || listJq.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.hm.hm.gff gffVar : listJq) {
            gffVar.fxn(this.hx);
            gffVar.fxn(objArr);
        }
    }

    public void fxn(com.bytedance.adsdk.ugeno.core.rb rbVar) {
        jq jqVar = this.hx;
        if (jqVar != null) {
            jqVar.fxn(rbVar);
        }
    }

    public void fxn(com.bytedance.adsdk.ugeno.core.bh bhVar) {
        this.uz = bhVar;
    }

    public void fxn(com.bytedance.adsdk.ugeno.hm.rlu rluVar) {
        jq jqVar = this.hx;
        if (jqVar != null) {
            jqVar.fxn(rluVar);
        }
    }
}
