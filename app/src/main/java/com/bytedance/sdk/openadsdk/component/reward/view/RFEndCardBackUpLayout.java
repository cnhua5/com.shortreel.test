package com.bytedance.sdk.openadsdk.component.reward.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.core.widget.xdg;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RFEndCardBackUpLayout extends com.bytedance.sdk.openadsdk.core.bh.gff {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    private com.bytedance.sdk.openadsdk.component.reward.fxn.fxn adContext;
    private PAGLogoView adLogo;
    private rmu ivIcon;
    private boolean mInit;
    private xdg rbScore;
    private int shownAdCount;
    private com.bytedance.sdk.openadsdk.core.bh.tw tvDesc;
    private com.bytedance.sdk.openadsdk.core.bh.tw tvDownload;
    private TextView tvTitle;

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                TTWebsiteActivity.fxn(RFEndCardBackUpLayout.this.adContext.zk, RFEndCardBackUpLayout.this.adContext.kg, RFEndCardBackUpLayout.this.adContext.rb);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TTWebsiteActivity.fxn(RFEndCardBackUpLayout.this.adContext.zk, RFEndCardBackUpLayout.this.adContext.kg, RFEndCardBackUpLayout.this.adContext.rb);
        }
    }

    public static final class fxn extends Drawable {
        Path fxn = new Path();
        private final int gff;
        private final Drawable kg;

        public fxn(Context context) {
            this.kg = jz.gff(context, "tt_ad_bg_header_gradient");
            this.gff = wc.kg(context, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.clipPath(this.fxn);
            canvas.drawColor(-1);
            this.kg.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4);
            float f = i3;
            this.kg.setBounds(i, i2, i3, (int) (((1.0f * f) / this.kg.getIntrinsicWidth()) * this.kg.getIntrinsicHeight()));
            this.fxn.reset();
            Path path = this.fxn;
            RectF rectF = new RectF(0.0f, 0.0f, f, i4);
            int i5 = this.gff;
            path.addRoundRect(rectF, i5, i5, Path.Direction.CCW);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.xdg.rrd);
    }

    private void bindDescData(com.bytedance.sdk.openadsdk.core.bh.tw twVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (twVar == null) {
            return;
        }
        String strCtw = jzVar.ctw();
        if (TextUtils.isEmpty(strCtw)) {
            return;
        }
        twVar.setText(strCtw);
    }

    private void bindIconData(com.bytedance.sdk.openadsdk.core.bh.hm hmVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (hmVar == null || jzVar.ib() == null || TextUtils.isEmpty(jzVar.ib().fxn())) {
            return;
        }
        com.bytedance.sdk.openadsdk.je.kg.kg().fxn(jzVar.ib(), hmVar, jzVar);
    }

    private void bindTitleData(TextView textView, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str) {
        if (textView != null) {
            if (jzVar.bz() == null || TextUtils.isEmpty(jzVar.bz().kg())) {
                textView.setText(str);
            } else {
                textView.setText(jzVar.bz().kg());
            }
        }
    }

    private void initData(com.bytedance.sdk.openadsdk.core.model.jz jzVar, com.bytedance.sdk.openadsdk.core.bh.tw twVar) {
        setDownloadButtonData(twVar, jzVar, -1);
        bindIconData(this.ivIcon, jzVar);
        xdg xdgVar = this.rbScore;
        if (xdgVar != null) {
            wc.fxn((TextView) null, xdgVar, jzVar);
            if (jzVar.bz() != null) {
                this.rbScore.setVisibility(0);
            }
        }
        if (this.tvTitle != null) {
            if (jzVar.bz() != null && !TextUtils.isEmpty(jzVar.bz().kg())) {
                this.tvTitle.setText(jzVar.bz().kg());
            } else if (TextUtils.isEmpty(jzVar.qx())) {
                this.tvTitle.setVisibility(8);
            } else {
                this.tvTitle.setText(jzVar.qx());
            }
        }
        if (this.tvDesc != null) {
            String strTa = jzVar.ta();
            if (TextUtils.isEmpty(strTa)) {
                this.tvDesc.setVisibility(8);
            } else {
                this.tvDesc.setText(strTa);
            }
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.fxn(RFEndCardBackUpLayout.this.adContext.zk, RFEndCardBackUpLayout.this.adContext.kg, RFEndCardBackUpLayout.this.adContext.rb);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(wc.kg(context, 16.0f), 0, wc.kg(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(rbVar, layoutParams);
        if (this.adContext.fqt == 2) {
            com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
            rbVar2.setOrientation(0);
            rbVar.addView(rbVar2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(rbVar2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(rbVar);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(rbVar);
        }
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.adContext;
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(fxnVar.zk, fxnVar.kg);
        viewCreatePAGLogoViewByMaterial.setId(520093757);
        rbVar.addView(viewCreatePAGLogoViewByMaterial);
        viewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.fxn(RFEndCardBackUpLayout.this.adContext.zk, RFEndCardBackUpLayout.this.adContext.kg, RFEndCardBackUpLayout.this.adContext.rb);
            }
        });
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(com.bytedance.sdk.openadsdk.core.bh.rb rbVar) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.adContext.kg;
        if (jzVar != null) {
            List<com.bytedance.sdk.openadsdk.core.model.jz> listHm = jzVar.hm().hm();
            for (int i = 0; i < listHm.size() && i < 3; i++) {
                initSingleCardInThreeCardStyle(rbVar, listHm.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(com.bytedance.sdk.openadsdk.core.bh.rb rbVar) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.adContext.kg;
        if (jzVar != null) {
            List<com.bytedance.sdk.openadsdk.core.model.jz> listHm = jzVar.hm().hm();
            for (int i = 0; i < listHm.size() && i < 2; i++) {
                initSingleCardInTwoCardStyle(rbVar, listHm.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(com.bytedance.sdk.openadsdk.core.bh.rb rbVar, int i) {
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.adContext.kg;
        if (jzVar != null) {
            List<com.bytedance.sdk.openadsdk.core.model.jz> listHm = jzVar.hm().hm();
            for (int i2 = 0; i2 < listHm.size() && i2 < i && i2 < 3; i2++) {
                initSingleCardInTwoCardStyleLandscape(rbVar, listHm.get(i2), i2, i);
            }
        }
    }

    private void initSingleCardInThreeCardStyle(com.bytedance.sdk.openadsdk.core.bh.rb rbVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar2.setOrientation(1);
        rbVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i > 0 ? wc.kg(context, 12.0f) : 0, 0, 0);
        rbVar2.setBackground(new fxn(context));
        rbVar.addView(rbVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar3.setOrientation(0);
        rbVar3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = wc.kg(context, 20.0f);
        layoutParams2.leftMargin = wc.kg(context, 17.0f);
        layoutParams2.rightMargin = wc.kg(context, 30.0f);
        rbVar2.addView(rbVar3, layoutParams2);
        rmu rmuVar = new rmu(context);
        rbVar3.addView(rmuVar, new FrameLayout.LayoutParams(wc.kg(context, 70.0f), wc.kg(context, 63.0f)));
        bindIconData(rmuVar, jzVar);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar4 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = wc.kg(context, 7.0f);
        rbVar3.addView(rbVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        twVar.setTextSize(18.0f);
        twVar.setTextColor(Color.parseColor("#161823"));
        twVar.setGravity(GravityCompat.START);
        twVar.setTypeface(null, 1);
        rbVar4.addView(twVar, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(twVar, jzVar, jzVar.qx());
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar2.setSingleLine(true);
        twVar2.setEllipsize(truncateAt);
        twVar2.setTextSize(16.0f);
        twVar2.setTextColor(Color.parseColor("#80161823"));
        rbVar4.addView(twVar2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(twVar2, jzVar);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar5 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar5.setOrientation(0);
        rbVar5.setGravity(16);
        rbVar4.addView(rbVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar3.setTextSize(16.0f);
        twVar3.setTextColor(Color.parseColor("#80161823"));
        rbVar5.addView(twVar3, new ViewGroup.LayoutParams(-2, -2));
        xdg xdgVar = new xdg(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = wc.kg(context, 8.0f);
        rbVar5.addView(xdgVar, layoutParams4);
        wc.fxn(twVar3, xdgVar, jzVar, 18);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar4 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar4.setGravity(17);
        twVar4.setId(520093707);
        twVar4.setText(jz.fxn(context, "tt_video_download_apk"));
        twVar4.setTextColor(-1);
        twVar4.setTextSize(2, 16.0f);
        twVar4.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, wc.kg(context, 36.0f));
        layoutParams5.setMargins(wc.kg(context, 20.0f), wc.kg(context, 22.0f), wc.kg(context, 20.0f), wc.kg(context, 20.0f));
        rbVar2.addView(twVar4, layoutParams5);
        setDownloadButtonData(twVar4, jzVar, i);
    }

    private void initSingleCardInTwoCardStyle(com.bytedance.sdk.openadsdk.core.bh.rb rbVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar2.setOrientation(1);
        rbVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i > 0 ? wc.kg(context, 12.0f) : 0, 0, 0);
        rbVar2.setBackground(new fxn(context));
        rbVar.addView(rbVar2, layoutParams);
        rmu rmuVar = new rmu(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(wc.kg(context, 70.0f), wc.kg(context, 63.0f));
        layoutParams2.setMargins(0, wc.kg(context, 24.0f), 0, wc.kg(context, 12.0f));
        rbVar2.addView(rmuVar, layoutParams2);
        bindIconData(rmuVar, jzVar);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        twVar.setTextSize(18.0f);
        twVar.setTextColor(Color.parseColor("#161823"));
        twVar.setGravity(17);
        twVar.setTypeface(null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(wc.kg(context, 56.0f), 0, wc.kg(context, 56.0f), 0);
        rbVar2.addView(twVar, layoutParams3);
        bindTitleData(twVar, jzVar, jzVar.qx());
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar2.setSingleLine(true);
        twVar2.setEllipsize(truncateAt);
        twVar2.setTextSize(16.0f);
        twVar2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(wc.kg(context, 56.0f), wc.kg(context, 4.0f), wc.kg(context, 56.0f), 0);
        rbVar2.addView(twVar2, layoutParams4);
        bindDescData(twVar2, jzVar);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar3.setOrientation(0);
        rbVar3.setGravity(16);
        rbVar2.addView(rbVar3, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar3.setTextSize(16.0f);
        twVar3.setTextColor(Color.parseColor("#80161823"));
        rbVar3.addView(twVar3, new ViewGroup.LayoutParams(-2, -2));
        xdg xdgVar = new xdg(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = wc.kg(context, 8.0f);
        rbVar3.addView(xdgVar, layoutParams5);
        wc.fxn(twVar3, xdgVar, jzVar, 18);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar4 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar4.setGravity(17);
        twVar4.setId(520093707);
        twVar4.setText(jz.fxn(context, "tt_video_download_apk"));
        twVar4.setTextColor(-1);
        twVar4.setTextSize(2, 16.0f);
        twVar4.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, wc.kg(context, 36.0f));
        layoutParams6.setMargins(wc.kg(context, 20.0f), wc.kg(context, 36.0f), wc.kg(context, 20.0f), wc.kg(context, 20.0f));
        rbVar2.addView(twVar4, layoutParams6);
        setDownloadButtonData(twVar4, jzVar, i);
    }

    private void initSingleCardInTwoCardStyleLandscape(com.bytedance.sdk.openadsdk.core.bh.rb rbVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, int i2) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar2 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar2.setOrientation(1);
        rbVar2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i > 0) {
            layoutParams.setMargins(wc.kg(context, 12.0f), 0, 0, 0);
        }
        rbVar2.setBackground(new fxn(context));
        rbVar.addView(rbVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar3 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar3.setOrientation(0);
        rbVar3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = wc.kg(context, 20.0f);
        layoutParams2.leftMargin = wc.kg(context, 17.0f);
        layoutParams2.rightMargin = wc.kg(context, 30.0f);
        rbVar2.addView(rbVar3, layoutParams2);
        rmu rmuVar = new rmu(context);
        rbVar3.addView(rmuVar, new FrameLayout.LayoutParams(wc.kg(context, 44.0f), wc.kg(context, 44.0f)));
        bindIconData(rmuVar, jzVar);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar4 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = wc.kg(context, 7.0f);
        rbVar3.addView(rbVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        twVar.setTextSize(18.0f);
        twVar.setTextColor(Color.parseColor("#161823"));
        twVar.setGravity(GravityCompat.START);
        twVar.setTypeface(null, 1);
        rbVar4.addView(twVar, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(twVar, jzVar, jzVar.qx());
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar5 = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar5.setOrientation(0);
        rbVar5.setGravity(16);
        rbVar4.addView(rbVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar2.setTextSize(16.0f);
        twVar2.setTextColor(Color.parseColor("#80161823"));
        rbVar5.addView(twVar2, new ViewGroup.LayoutParams(-2, -2));
        xdg xdgVar = new xdg(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = wc.kg(context, 8.0f);
        rbVar5.addView(xdgVar, layoutParams4);
        wc.fxn(twVar2, xdgVar, jzVar, 18);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        if (i2 == 2) {
            twVar3.setSingleLine(true);
        } else {
            twVar3.setLines(2);
        }
        twVar3.setEllipsize(truncateAt);
        twVar3.setTextSize(16.0f);
        twVar3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i3 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i3;
        layoutParams5.leftMargin = i3;
        layoutParams5.topMargin = wc.kg(context, 12.0f);
        rbVar2.addView(twVar3, layoutParams5);
        bindDescData(twVar3, jzVar);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar4 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        twVar4.setGravity(17);
        twVar4.setId(520093707);
        twVar4.setText(jz.fxn(context, "tt_video_download_apk"));
        twVar4.setTextColor(-1);
        twVar4.setTextSize(2, 16.0f);
        twVar4.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, wc.kg(context, 36.0f));
        layoutParams6.setMargins(wc.kg(context, 20.0f), wc.kg(context, 22.0f), wc.kg(context, 20.0f), wc.kg(context, 20.0f));
        rbVar2.addView(twVar4, layoutParams6);
        setDownloadButtonData(twVar4, jzVar, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initViews() {
        com.bytedance.sdk.openadsdk.activity.tw twVar;
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        if (this.adContext.kg.wc() && (twVar = this.adContext.gs) != null && twVar.zk() && this.shownAdCount > 1) {
            initOneSlotMultipleAdsLayout();
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.jz jzVar = this.adContext.kg;
        if (jzVar.ew()) {
            initViewsForVast();
        } else {
            initViewsDefault();
            initData(jzVar, this.tvDownload);
        }
    }

    private void initViewsDefault() {
        Context context = getContext();
        boolean z = this.adContext.kg.hyg() == 1;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.bh.rb rbVar = new com.bytedance.sdk.openadsdk.core.bh.rb(context);
        rbVar.setGravity(1);
        rbVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(wc.kg(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iKg = wc.kg(context, 24.0f);
        layoutParams.rightMargin = iKg;
        layoutParams.leftMargin = iKg;
        addView(rbVar, layoutParams);
        rmu rmuVar = new rmu(context);
        this.ivIcon = rmuVar;
        rmuVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(wc.kg(context, 80.0f), wc.kg(context, 80.0f));
        layoutParams2.bottomMargin = wc.kg(context, 12.0f);
        rbVar.addView(this.ivIcon, layoutParams2);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.tvTitle = twVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        twVar.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(wc.kg(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        rbVar.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.bh.tw twVar2 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.tvDesc = twVar2;
        twVar2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = wc.kg(context, 8.0f);
        rbVar.addView(this.tvDesc, layoutParams3);
        this.rbScore = new xdg(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, wc.kg(context, 16.0f));
        layoutParams4.topMargin = wc.kg(context, 12.0f);
        this.rbScore.setVisibility(8);
        rbVar.addView(this.rbScore, layoutParams4);
        com.bytedance.sdk.openadsdk.core.bh.tw twVar3 = new com.bytedance.sdk.openadsdk.core.bh.tw(context);
        this.tvDownload = twVar3;
        twVar3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(jz.fxn(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(com.bytedance.sdk.openadsdk.utils.dgx.fxn(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, wc.kg(context, 44.0f));
        layoutParams5.topMargin = wc.kg(context, 54.0f);
        rbVar.addView(this.tvDownload, layoutParams5);
        this.adLogo = PAGLogoView.createPAGLogoViewByMaterial(context, this.adContext.kg);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, wc.kg(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = wc.kg(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = wc.kg(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = wc.kg(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.bh.hm hmVar = new com.bytedance.sdk.openadsdk.core.bh.hm(context);
        hmVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.tw);
        hmVar.setVisibility(8);
        addView(hmVar, new FrameLayout.LayoutParams(-1, -1));
        View bhVar = new com.bytedance.sdk.component.jq.bh(context, true);
        bhVar.setVisibility(8);
        bhVar.setId(com.bytedance.sdk.openadsdk.utils.xdg.jq);
        addView(bhVar, new FrameLayout.LayoutParams(-1, -1));
    }

    private void setDownloadButtonData(com.bytedance.sdk.openadsdk.core.bh.tw twVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i) {
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar = this.adContext;
        com.bytedance.sdk.openadsdk.core.gff.rb rbVarFxn = fxnVar.ggo.fxn(fxnVar, jzVar);
        com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar2 = this.adContext;
        rbVarFxn.fxn(com.bytedance.sdk.openadsdk.ud.fxn.fxn.sg.fxn(fxnVar2.zk, fxnVar2.rb));
        if (i != -1) {
            HashMap map = new HashMap();
            int i2 = i + 1;
            map.put("ad_show_order", Integer.valueOf(i2));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i2);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            rbVarFxn.fxn(map);
        }
        twVar.setOnClickListener(rbVarFxn);
        twVar.setOnTouchListener(rbVarFxn);
        CharSequence charSequenceRp = jzVar.rp();
        if (TextUtils.isEmpty(charSequenceRp)) {
            return;
        }
        twVar.setText(charSequenceRp);
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.fxn.fxn fxnVar) {
        this.adContext = fxnVar;
        if (fxnVar.kg.ew()) {
            initViews();
        }
    }

    public void setShownAdCount(int i) {
        this.shownAdCount = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            initViews();
        }
    }
}
