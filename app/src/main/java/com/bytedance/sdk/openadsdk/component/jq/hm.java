package com.bytedance.sdk.openadsdk.component.jq;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.core.widget.xdg;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.wc;

/* loaded from: classes4.dex */
public class hm extends gff {
    private final com.bytedance.sdk.openadsdk.core.bh.tw ckl;
    private final com.bytedance.sdk.openadsdk.core.bh.gff rlu;
    private final com.bytedance.sdk.openadsdk.core.bh.rb rmu;
    private final com.bytedance.sdk.openadsdk.core.bh.hm xdg;
    private final xdg zu;

    public static final class fxn extends Drawable {
        private final boolean hm;
        private static final int rb = Color.parseColor("#b0000000");
        private static final int bh = Color.parseColor("#40000000");
        private final RectF fxn = new RectF();
        private final Paint kg = new Paint();
        private final Path gff = new Path();

        public fxn(Context context) {
            this.hm = com.bytedance.sdk.component.adexpress.hm.kg.fxn(context);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.drawPath(this.gff, this.kg);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(@NonNull Rect rect) {
            float[] fArr;
            super.onBoundsChange(rect);
            this.fxn.set(rect);
            this.gff.reset();
            int iHeight = rect.height() / 2;
            Path path = this.gff;
            RectF rectF = this.fxn;
            if (this.hm) {
                float f = iHeight;
                fArr = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
            } else {
                float f2 = iHeight;
                fArr = new float[]{0.0f, 0.0f, f2, f2, f2, f2, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f3 = rect.right;
            boolean z = this.hm;
            this.kg.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, new int[]{z ? bh : rb, z ? rb : bh}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public hm(Context context, jz jzVar) {
        super(context);
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int iKg = wc.kg(context, 8.0f);
        int iKg2 = wc.kg(context, 9.0f);
        int iKg3 = wc.kg(context, 10.0f);
        int iKg4 = wc.kg(context, 40.0f);
        com.bytedance.sdk.openadsdk.core.widget.gff gffVar = new com.bytedance.sdk.openadsdk.core.widget.gff(context);
        this.mvp = gffVar;
        gffVar.setPadding(iKg2, 0, iKg2, 0);
        this.mvp.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(wc.kg(context, 32.0f), wc.kg(context, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, iKg3, iKg3);
        this.mvp.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar2 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        this.rlu = gffVar2;
        gffVar2.setBackgroundColor(-1);
        gffVar2.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, wc.kg(context, 107.0f));
        layoutParams2.addRule(12);
        gffVar2.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setOrientation(0);
        rbVar.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        rbVar.setLayoutParams(layoutParams3);
        gffVar2.addView(rbVar);
        rmu rmuVar = new rmu(context);
        this.bh = rmuVar;
        rmuVar.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iKg4, iKg4);
        layoutParams4.rightMargin = iKg;
        layoutParams4.setMarginEnd(iKg);
        this.bh.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.f20081sg = twVar;
        twVar.setId(520093761);
        this.f20081sg.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = this.f20081sg;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar2.setEllipsize(truncateAt);
        this.f20081sg.setMaxLines(2);
        this.f20081sg.setTextColor(Color.parseColor("#161823"));
        this.f20081sg.setTextSize(30.0f);
        rbVar.addView(this.bh);
        rbVar.addView(this.f20081sg);
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar3 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, gffVar2.getId());
        layoutParams5.addRule(10);
        gffVar3.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        this.fxn = hmVar;
        hmVar.setId(520093754);
        this.fxn.setScaleType(ImageView.ScaleType.CENTER_CROP);
        gffVar3.addView(this.fxn, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.gff gffVar4 = new com.bytedance.sdk.openadsdk.core.bh.gff(context);
        this.kg = gffVar4;
        gffVar4.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        gffVar3.addView(this.kg, layoutParams6);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar2 = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        this.gff = hmVar2;
        hmVar2.setId(520093756);
        gffVar3.addView(this.gff, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.rb = twVar3;
        twVar3.setId(520093717);
        this.rb.setBackground(dgx.fxn(context, Color.parseColor("#b3000000"), 24));
        this.rb.setEllipsize(truncateAt);
        this.rb.setGravity(17);
        this.rb.setSingleLine(true);
        this.rb.setText(com.bytedance.sdk.component.utils.jz.fxn(context, "tt_video_download_apk"));
        this.rb.setTextColor(-1);
        this.rb.setTextSize(1, 16.0f);
        this.rb.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(wc.kg(context, 236.0f), wc.kg(context, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = wc.kg(context, 32.0f);
        gffVar3.addView(this.rb, layoutParams7);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        this.rmu = rbVar2;
        rbVar2.setOrientation(0);
        rbVar2.setGravity(16);
        rbVar2.setBackground(new fxn(context));
        rbVar2.setPadding(wc.kg(context, 16.0f), wc.kg(context, 8.0f), wc.kg(context, 16.0f), wc.kg(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(10);
        layoutParams8.topMargin = wc.kg(context, 90.0f);
        rbVar2.setLayoutParams(layoutParams8);
        rmu rmuVar2 = new rmu(context);
        this.xdg = rmuVar2;
        rbVar2.addView(rmuVar2, new LinearLayout.LayoutParams(wc.kg(context, 36.0f), wc.kg(context, 36.0f)));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = wc.kg(context, 8.0f);
        rbVar2.addView(rbVar3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar4 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.ckl = twVar4;
        twVar4.setTextColor(-1);
        rbVar3.addView(twVar4, new LinearLayout.LayoutParams(-2, -2));
        xdg xdgVar = new xdg(context, true);
        this.zu = xdgVar;
        rbVar3.addView(xdgVar, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, jzVar);
        this.hm = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, wc.kg(context, 14.0f));
        layoutParams10.gravity = 83;
        gffVar3.addView(this.hm, layoutParams10);
        addView(gffVar3);
        addView(this.mvp);
        addView(gffVar2);
        addView(this.tw);
        addView(rbVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public com.bytedance.sdk.openadsdk.core.bh.hm getAdIconView() {
        return this.xdg;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public com.bytedance.sdk.openadsdk.core.bh.tw getAdTitleTextView() {
        return this.ckl;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public com.bytedance.sdk.openadsdk.core.bh.rb getOverlayLayout() {
        return this.rmu;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public xdg getScoreBar() {
        return this.zu;
    }

    @Override // com.bytedance.sdk.openadsdk.component.jq.gff
    public View getUserInfo() {
        return this.rlu;
    }
}
