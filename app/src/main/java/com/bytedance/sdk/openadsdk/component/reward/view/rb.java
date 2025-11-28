package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.core.widget.xdg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;
import p154OooOoOooOo.C1418oOooOoOooO;
import p154OooOoOooOo.C1419oOooooOooo;

/* loaded from: classes4.dex */
public class rb extends com.bytedance.sdk.openadsdk.core.bh.rb {
    private TextView bh;
    private xdg fxn;
    private TextView gff;
    private rmu hm;
    private TextView kg;
    private TextView rb;

    /* renamed from: sg */
    private boolean f20101sg;
    private com.bytedance.sdk.openadsdk.component.reward.fxn.fxn tw;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.rb$1 */
    public class AnonymousClass1 implements View.OnLayoutChangeListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int width = ((ViewGroup) rb.this.kg.getParent()).getWidth();
            if (width > 0) {
                rb.this.kg.setMaxWidth((int) (width * 0.45f));
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.rb$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (rb.this.tw != null) {
                com.bytedance.sdk.openadsdk.component.reward.fxn.fxn(rb.this.tw);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.rb$3 */
    public class AnonymousClass3 extends com.bytedance.sdk.openadsdk.core.gff.sg {
        public AnonymousClass3(String str, com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.gff.gff gffVar) {
            super(str, fxnVar, gffVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.rb$4 */
    public class AnonymousClass4 extends com.bytedance.sdk.openadsdk.core.gff.sg {
        public AnonymousClass4(String str, com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.gff.gff gffVar) {
            super(str, fxnVar, gffVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.rb$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        final /* synthetic */ View.OnClickListener fxn;
        final /* synthetic */ jz kg;

        public AnonymousClass5(View.OnClickListener onClickListener, jz jzVar) {
            onClickListener = onClickListener;
            jzVar = jzVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = onClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            if (view == null || !"VAST_ICON".equals(view.getTag(570425345))) {
                if (jzVar.jpi() != null) {
                    jzVar.jpi().fxn().sg(rb.this.tw.bx.mvp());
                }
            } else {
                if (jzVar.jpi() == null || jzVar.jpi().kg() == null) {
                    return;
                }
                jzVar.jpi().kg().fxn(rb.this.tw.bx.mvp());
            }
        }
    }

    public static class fxn implements com.bytedance.sdk.component.rb.xdg {
        private final jz fxn;
        private final String gff;
        private final WeakReference<ImageView> hm;
        private final String kg;

        /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.rb$fxn$1 */
        public class AnonymousClass1 extends com.bytedance.sdk.component.tw.tw {
            final /* synthetic */ int fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ String kg;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, int i, String str2, String str3) {
                super(str);
                i = i;
                str = str2;
                str = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, i + ":" + str);
                    jSONObject.put("url", str);
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.hm.gff.kg(fxn.this.fxn, fxn.this.gff, "load_vast_icon_fail", jSONObject);
            }
        }

        public fxn(ImageView imageView, jz jzVar, String str, String str2) {
            this.hm = new WeakReference<>(imageView);
            this.fxn = jzVar;
            this.kg = str;
            this.gff = str2;
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(com.bytedance.sdk.component.rb.dgx dgxVar) {
            Object objKg = dgxVar.kg();
            if (objKg != null) {
                ImageView imageView = this.hm.get();
                if (objKg instanceof Bitmap) {
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) objKg);
                    }
                } else if (objKg instanceof Drawable) {
                    if (Build.VERSION.SDK_INT >= 28 && C1418oOooOoOooO.m3992oOooOoOooO(objKg)) {
                        C1419oOooooOooo.m3993oOooOoOooO(objKg).start();
                    }
                    if (imageView != null) {
                        imageView.setImageDrawable((Drawable) objKg);
                    }
                }
                com.bytedance.sdk.openadsdk.hm.gff.kg(this.fxn, this.gff, "load_vast_icon_success", (JSONObject) null);
            }
        }

        @Override // com.bytedance.sdk.component.rb.xdg
        public void fxn(int i, String str, @Nullable Throwable th) {
            fxn(i, str, this.kg);
        }

        private void fxn(int i, String str, String str2) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(new com.bytedance.sdk.component.tw.tw("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.rb.fxn.1
                final /* synthetic */ int fxn;
                final /* synthetic */ String gff;
                final /* synthetic */ String kg;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str3, int i2, String str4, String str22) {
                    super(str3);
                    i = i2;
                    str = str4;
                    str = str22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                        jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, i + ":" + str);
                        jSONObject.put("url", str);
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.hm.gff.kg(fxn.this.fxn, fxn.this.gff, "load_vast_icon_fail", jSONObject);
                }
            });
        }
    }

    public rb(@NonNull Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void bh() {
        Context context = getContext();
        setPadding(wc.kg(context, 16.0f), wc.kg(context, 16.0f), wc.kg(context, 16.0f), wc.kg(context, 24.0f));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setOrientation(0);
        rbVar.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = wc.kg(context, 12.0f);
        addView(rbVar, layoutParams);
        rmu rmuVar = new rmu(context);
        this.hm = rmuVar;
        rmuVar.setBackgroundColor(0);
        this.hm.setId(com.bytedance.sdk.openadsdk.utils.xdg.kg);
        rbVar.addView(this.hm, new LinearLayout.LayoutParams(wc.kg(context, 48.0f), wc.kg(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = wc.kg(context, 12.0f);
        rbVar.addView(rbVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.rb = twVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        this.rb.setGravity(16);
        this.rb.setSingleLine(true);
        this.rb.setTextSize(2, 17.0f);
        this.rb.setId(com.bytedance.sdk.openadsdk.utils.xdg.gff);
        this.rb.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        rbVar2.addView(this.rb, new LinearLayout.LayoutParams(-1, -2));
        xdg xdgVar = new xdg(context);
        this.fxn = xdgVar;
        xdgVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.rb);
        rbVar2.addView(this.fxn, new LinearLayout.LayoutParams(-2, wc.kg(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.kg = twVar2;
        twVar2.setGravity(17);
        this.kg.setEllipsize(truncateAt);
        this.kg.setSingleLine(true);
        this.kg.setTextColor(-1);
        this.kg.setTextSize(2, 16.0f);
        this.kg.setId(520093705);
        this.kg.setBackground(fxn(context));
        this.kg.setText(this.tw.kg.rp());
        addView(this.kg, new LinearLayout.LayoutParams(-1, wc.kg(context, 36.0f)));
    }

    private String getCnOrEnBtnText() {
        return this.tw.kg.lu() != 4 ? "View" : "Install";
    }

    private void hm() {
        this.f20101sg = true;
        jz jzVar = this.tw.kg;
        int iFe = jzVar.fe();
        if ((iFe == 43 || iFe == 44) && ggo.kg(jzVar)) {
            gff();
        } else if (this.tw.fqt == 1) {
            bh();
        } else {
            rb();
        }
        if (this.kg == null) {
            this.kg = (TextView) this.tw.wc.findViewById(520093705);
        }
        TextView textView = this.kg;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.rb.1
                public AnonymousClass1() {
                }

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int width = ((ViewGroup) rb.this.kg.getParent()).getWidth();
                    if (width > 0) {
                        rb.this.kg.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (!jzVar.ew()) {
                this.kg.setText(jzVar.fa() == 3 ? getButtonTextForNewStyleBar() : jzVar.rp());
            } else if (jzVar.jpi() != null && TextUtils.isEmpty(jzVar.jpi().bh())) {
                wc.fxn((View) this.kg, 8);
            }
        }
        if (this.hm != null && jzVar.ib() != null && !TextUtils.isEmpty(jzVar.ib().fxn())) {
            String strFxn = jzVar.ib().fxn();
            if (jzVar.ew()) {
                com.bytedance.sdk.openadsdk.jq.hm.fxn(jzVar.ib()).gff(1).fxn(new com.bytedance.sdk.openadsdk.jq.kg(jzVar, jzVar.ib().fxn(), new fxn(this.hm, jzVar, strFxn, this.tw.rb)));
                if (jzVar.jpi() != null && jzVar.jpi().kg() != null) {
                    jzVar.jpi().kg().kg(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.je.kg.kg().fxn(jzVar.ib(), this.hm, jzVar);
            }
        }
        TextView textView2 = this.rb;
        if (textView2 != null) {
            textView2.setText(jzVar.ta());
        }
        TextView textView3 = this.bh;
        if (textView3 != null) {
            textView3.setText(fxn(jzVar));
        }
        if (this.gff != null) {
            String strIwp = ggo.iwp(this.tw.kg);
            if (TextUtils.isEmpty(strIwp)) {
                strIwp = "Play now";
            }
            this.gff.setText(strIwp);
            this.gff.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.rb.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (rb.this.tw != null) {
                        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn(rb.this.tw);
                    }
                }
            });
        }
        xdg xdgVar = this.fxn;
        if (xdgVar != null) {
            wc.fxn((TextView) null, xdgVar, jzVar);
        }
        if (this.tw.fqt == 2 && jzVar.fa() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.kg.getLayoutParams();
            layoutParams.height = wc.kg(this.tw.kee, 55.0f);
            layoutParams.topMargin = wc.kg(this.tw.kee, 20.0f);
            this.kg.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = wc.kg(this.tw.kee, 12.0f);
            setLayoutParams(layoutParams2);
        }
        kg();
    }

    private void rb() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(wc.kg(context, 16.0f), wc.kg(context, 12.0f), wc.kg(context, 16.0f), wc.kg(context, 12.0f));
        rmu rmuVar = new rmu(context);
        this.hm = rmuVar;
        rmuVar.setBackgroundColor(0);
        this.hm.setId(com.bytedance.sdk.openadsdk.utils.xdg.kg);
        addView(this.hm, new LinearLayout.LayoutParams(wc.kg(context, 48.0f), wc.kg(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = wc.kg(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(rbVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.rb = twVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        this.rb.setGravity(16);
        this.rb.setSingleLine(true);
        this.rb.setTextSize(2, 17.0f);
        this.rb.setId(com.bytedance.sdk.openadsdk.utils.xdg.gff);
        this.rb.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        rbVar.addView(this.rb, new LinearLayout.LayoutParams(-1, -2));
        xdg xdgVar = new xdg(context);
        this.fxn = xdgVar;
        xdgVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.rb);
        rbVar.addView(this.fxn, new LinearLayout.LayoutParams(-2, wc.kg(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.kg = twVar2;
        twVar2.setGravity(17);
        this.kg.setEllipsize(truncateAt);
        this.kg.setSingleLine(true);
        this.kg.setTextColor(-1);
        this.kg.setTextSize(2, 16.0f);
        this.kg.setId(520093705);
        this.kg.setBackground(fxn(context));
        this.kg.setText(this.tw.kg.rp());
        addView(this.kg, new LinearLayout.LayoutParams(wc.kg(context, 164.0f), wc.kg(context, 36.0f)));
    }

    public String getButtonTextForNewStyleBar() {
        boolean zEquals;
        String strRp;
        String strGff = qhf.gff(this.tw.kee);
        if (strGff == null) {
            strGff = "";
        }
        try {
            zEquals = strGff.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            zEquals = false;
        }
        if (TextUtils.isEmpty(this.tw.kg.rp())) {
            strRp = this.tw.kg.lu() != 4 ? "View" : "Install";
        } else {
            strRp = this.tw.kg.rp();
            if (strRp == null || !qhf.bh(strRp) || strRp.length() <= 2) {
                if (strRp != null && !qhf.bh(strRp) && strRp.length() > 7 && zEquals) {
                    strRp = getCnOrEnBtnText();
                }
            } else if (zEquals) {
                strRp = getCnOrEnBtnText();
            }
        }
        if (zEquals && !qhf.bh(strRp)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.kg.getLayoutParams();
            layoutParams.bottomMargin = wc.kg(this.tw.kee, 4.0f);
            this.kg.setLayoutParams(layoutParams);
        }
        return strRp;
    }

    public void gff() {
        Context context = getContext();
        int iKg = wc.kg(context, 12.0f);
        setPadding(iKg, iKg, iKg, iKg);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        rbVar.setOrientation(0);
        rbVar.setGravity(16);
        addView(rbVar, layoutParams);
        rmu rmuVar = new rmu(context);
        this.hm = rmuVar;
        rmuVar.setBackgroundColor(0);
        this.hm.setId(com.bytedance.sdk.openadsdk.utils.xdg.kg);
        rbVar.addView(this.hm, new LinearLayout.LayoutParams(wc.kg(context, 54.0f), wc.kg(context, 54.0f)));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = wc.kg(context, 12.0f);
        rbVar.addView(rbVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.rb = twVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        this.rb.setGravity(16);
        this.rb.setSingleLine(true);
        this.rb.setTextSize(2, 17.0f);
        this.rb.setId(com.bytedance.sdk.openadsdk.utils.xdg.gff);
        this.rb.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        rbVar2.addView(this.rb, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.bh = twVar2;
        twVar2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.bh.setTextSize(2, 13.0f);
        this.bh.setMaxLines(2);
        this.bh.setAlpha(0.8f);
        this.bh.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = wc.kg(context, 4.0f);
        rbVar2.addView(this.bh, layoutParams3);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = wc.kg(context, 12.0f);
        rbVar3.setOrientation(0);
        addView(rbVar3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.gff = twVar3;
        twVar3.setGravity(17);
        this.gff.setEllipsize(truncateAt);
        this.gff.setSingleLine(true);
        this.gff.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.gff.setTextSize(2, 16.0f);
        this.gff.setBackground(kg(context));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, wc.kg(context, 36.0f), 1.0f);
        layoutParams5.rightMargin = wc.kg(context, 3.0f);
        rbVar3.addView(this.gff, layoutParams5);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar4 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.kg = twVar4;
        twVar4.setGravity(17);
        this.kg.setEllipsize(truncateAt);
        this.kg.setSingleLine(true);
        this.kg.setTextColor(-1);
        this.kg.setTextSize(2, 16.0f);
        this.kg.setId(520093705);
        this.kg.setBackground(gff(context));
        this.kg.setText(this.tw.kg.rp());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, wc.kg(context, 36.0f), 1.0f);
        layoutParams6.leftMargin = wc.kg(context, 3.0f);
        rbVar3.addView(this.kg, layoutParams6);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0 || this.f20101sg) {
            return;
        }
        hm();
    }

    private String fxn(jz jzVar) {
        return !TextUtils.isEmpty(jzVar.ta()) ? jzVar.ta() : !TextUtils.isEmpty(jzVar.ctw()) ? jzVar.ctw() : "";
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void kg() {
        com.bytedance.sdk.openadsdk.core.gff.rb rbVarRb = this.tw.ggo.rb();
        com.bytedance.sdk.openadsdk.core.gff.kg kgVarHm = this.tw.ggo.hm();
        jz jzVar = this.tw.kg;
        if (jzVar.ibh() == null) {
            return;
        }
        if (jzVar.fa() != 5 && this.kg != null) {
            if (jzVar.ibh().rb) {
                this.kg.setOnClickListener(rbVarRb);
                this.kg.setOnTouchListener(rbVarRb);
            } else {
                this.kg.setOnClickListener(kgVarHm);
            }
        }
        if (jzVar.fa() == 1) {
            if (!jzVar.ibh().fxn) {
                wc.fxn((View) this, (View.OnClickListener) kgVarHm, "TTBaseVideoActivity#mRlDownloadBar");
                this.rb.setOnClickListener(kgVarHm);
                this.fxn.setOnClickListener(kgVarHm);
                this.hm.setOnClickListener(kgVarHm);
                return;
            }
            wc.fxn((View) this, (View.OnClickListener) rbVarRb, "TTBaseVideoActivity#mRlDownloadBar");
            wc.fxn((View) this, (View.OnTouchListener) rbVarRb, "TTBaseVideoActivity#mRlDownloadBar");
            this.rb.setOnClickListener(rbVarRb);
            this.rb.setOnTouchListener(rbVarRb);
            this.fxn.setOnClickListener(rbVarRb);
            this.fxn.setOnTouchListener(rbVarRb);
            this.hm.setOnClickListener(rbVarRb);
            this.hm.setOnTouchListener(rbVarRb);
            return;
        }
        if (jzVar.fa() != 5) {
            if (!jzVar.ibh().gff) {
                wc.fxn((View) this, (View.OnClickListener) kgVarHm, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            } else {
                wc.fxn((View) this, (View.OnClickListener) rbVarRb, "TTBaseVideoActivity#mRlDownloadBar");
                wc.fxn((View) this, (View.OnTouchListener) rbVarRb, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            }
        }
        if (!jzVar.ibh().rb) {
            AnonymousClass5 anonymousClass5 = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.rb.5
                final /* synthetic */ View.OnClickListener fxn;
                final /* synthetic */ jz kg;

                public AnonymousClass5(View.OnClickListener kgVarHm2, jz jzVar2) {
                    onClickListener = kgVarHm2;
                    jzVar = jzVar2;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener = onClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    if (view == null || !"VAST_ICON".equals(view.getTag(570425345))) {
                        if (jzVar.jpi() != null) {
                            jzVar.jpi().fxn().sg(rb.this.tw.bx.mvp());
                        }
                    } else {
                        if (jzVar.jpi() == null || jzVar.jpi().kg() == null) {
                            return;
                        }
                        jzVar.jpi().kg().fxn(rb.this.tw.bx.mvp());
                    }
                }
            };
            TextView textView = this.kg;
            if (textView != null) {
                textView.setOnClickListener(anonymousClass5);
            }
            TextView textView2 = this.rb;
            if (textView2 != null && !TextUtils.isEmpty(textView2.getText())) {
                this.rb.setOnClickListener(anonymousClass5);
            }
            rmu rmuVar = this.hm;
            if (rmuVar != null) {
                rmuVar.setTag(570425345, "VAST_ICON");
                this.hm.setOnClickListener(kgVarHm2);
                return;
            }
            return;
        }
        AnonymousClass3 anonymousClass3 = new com.bytedance.sdk.openadsdk.core.gff.sg("VAST_ACTION_BUTTON", jzVar2.jpi(), rbVarRb) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.rb.3
            public AnonymousClass3(String str, com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.gff.gff rbVarRb2) {
                super(str, fxnVar, rbVarRb2);
            }
        };
        AnonymousClass4 anonymousClass4 = new com.bytedance.sdk.openadsdk.core.gff.sg("VAST_ICON", jzVar2.jpi(), rbVarRb2) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.rb.4
            public AnonymousClass4(String str, com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, com.bytedance.sdk.openadsdk.core.gff.gff rbVarRb2) {
                super(str, fxnVar, rbVarRb2);
            }
        };
        TextView textView3 = this.kg;
        if (textView3 != null) {
            textView3.setOnClickListener(anonymousClass3);
            this.kg.setOnTouchListener(anonymousClass3);
        }
        rmu rmuVar2 = this.hm;
        if (rmuVar2 != null) {
            rmuVar2.setOnClickListener(anonymousClass4);
            this.hm.setOnTouchListener(anonymousClass4);
        }
        TextView textView4 = this.rb;
        if (textView4 == null || TextUtils.isEmpty(textView4.getText())) {
            return;
        }
        this.rb.setOnClickListener(anonymousClass3);
        this.rb.setOnTouchListener(anonymousClass3);
    }

    public void fxn() {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void fxn(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.tw = fxnVar;
        if (fxnVar.kg.fa() == 1) {
            hm();
        }
    }

    private static Drawable fxn(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius(wc.kg(context, 18.0f));
        return gradientDrawable;
    }

    private static Drawable kg(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setAlpha(30);
        gradientDrawable.setCornerRadius(wc.kg(context, 8.0f));
        return gradientDrawable;
    }

    private static Drawable gff(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(wc.kg(context, 8.0f));
        return gradientDrawable;
    }
}
