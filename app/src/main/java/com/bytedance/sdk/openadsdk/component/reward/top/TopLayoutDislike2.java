package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.core.bh.hm;
import com.bytedance.sdk.openadsdk.core.bh.rb;
import com.bytedance.sdk.openadsdk.core.bh.tw;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.core.widget.bh;
import com.bytedance.sdk.openadsdk.utils.dgx;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class TopLayoutDislike2 extends rb implements fxn<TopLayoutDislike2> {
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private hm mCloseBtn;
    private View mImgDislike;
    private ImageView mImgSound;
    private boolean mIsSoundMute;
    private TextView mNextAdTextTv;
    private rb mPlayableNextAd;
    private CharSequence mProgressStr;
    private ImageView mSkipIV;
    private TextView mTextViewCountDown;
    private kg mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(@NonNull Context context) {
        this(context, null);
    }

    private ImageView getCommonRingBGImageView() {
        hm hmVar = new hm(getContext());
        int iKg = wc.kg(getContext(), 5.0f);
        hmVar.setPadding(iKg, iKg, iKg, iKg);
        hmVar.setScaleType(ImageView.ScaleType.CENTER);
        hmVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.fxn());
        return hmVar;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.kg(view2);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TopLayoutDislike2.this.mIsSoundMute = !r0.mIsSoundMute;
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(TopLayoutDislike2.this.mSkipIV != null ? TopLayoutDislike2.this.mIsSoundMute ? jz.gff(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : jz.gff(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute") : TopLayoutDislike2.this.mIsSoundMute ? dgx.fxn(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : dgx.fxn(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper"));
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        Object tag = TopLayoutDislike2.this.mImgSound.getTag(TopLayoutDislike2.this.mImgSound.getId());
                        TopLayoutDislike2.this.mTopListener.fxn(view2, tag instanceof String ? tag.toString() : "nativeClick");
                    }
                    TopLayoutDislike2.this.mImgSound.setTag(TopLayoutDislike2.this.mImgSound.getId(), null);
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.fxn(view2);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.fxn(view2);
                        }
                    }
                });
            }
        }
        hm hmVar = this.mCloseBtn;
        if (hmVar != null) {
            hmVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.gff(view2);
                    }
                }
            });
        }
        rb rbVar = this.mPlayableNextAd;
        if (rbVar != null) {
            rbVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.hm(view2);
                    }
                }
            });
        }
    }

    private void initView(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        int iKg = wc.kg(getContext(), 16.0f);
        int iKg2 = wc.kg(getContext(), 20.0f);
        int iKg3 = wc.kg(getContext(), 28.0f);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iKg3, iKg3);
        layoutParams.leftMargin = iKg;
        layoutParams.topMargin = iKg2;
        this.mImgSound.setId(xdg.vt);
        this.mImgSound.setLayoutParams(layoutParams);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iKg3, iKg3);
        layoutParams2.topMargin = iKg2;
        layoutParams2.leftMargin = iKg;
        this.mImgDislike.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        tw twVar = new tw(getContext());
        this.mTextViewCountDown = twVar;
        twVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.kg());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, wc.kg(getContext(), 28.0f));
        layoutParams4.topMargin = wc.kg(getContext(), 20.0f);
        int iKg4 = wc.kg(getContext(), 16.0f);
        layoutParams2.rightMargin = iKg4;
        layoutParams4.rightMargin = iKg4;
        int iKg5 = wc.kg(getContext(), 12.0f);
        wc.kg(getContext(), 5.0f);
        this.mTextViewCountDown.setPadding(iKg5, 0, iKg5, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        rb rbVar = new rb(getContext());
        this.mPlayableNextAd = rbVar;
        rbVar.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, iKg3);
        layoutParams5.topMargin = wc.kg(getContext(), 20.0f);
        if (jzVar == null || !jzVar.vak()) {
            layoutParams5.rightMargin = wc.kg(getContext(), 16.0f);
        } else {
            layoutParams5.rightMargin = wc.kg(getContext(), 8.0f);
        }
        this.mPlayableNextAd.setLayoutParams(layoutParams5);
        this.mPlayableNextAd.setBackground(com.bytedance.sdk.openadsdk.core.widget.hm.kg());
        this.mPlayableNextAd.setVisibility(8);
        this.mNextAdTextTv = new tw(getContext());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, wc.kg(getContext(), 28.0f));
        layoutParams6.gravity = 16;
        this.mNextAdTextTv.setLayoutParams(layoutParams6);
        this.mNextAdTextTv.setPadding(iKg5, 0, 0, 0);
        String strUms = ggo.ums(jzVar);
        if (TextUtils.isEmpty(strUms)) {
            this.mNextAdTextTv.setText(jz.kg(getContext(), "tt_multiple_playable_next_ad_tips"));
        } else {
            this.mNextAdTextTv.setText(strUms);
        }
        this.mNextAdTextTv.setGravity(17);
        this.mNextAdTextTv.setTextColor(-1);
        this.mNextAdTextTv.setTextSize(14.0f);
        hm hmVar = new hm(getContext());
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(iKg5, iKg5);
        layoutParams7.rightMargin = iKg5;
        hmVar.setScaleType(ImageView.ScaleType.CENTER);
        layoutParams7.gravity = 16;
        hmVar.setLayoutParams(layoutParams7);
        hmVar.setImageResource(jz.hm(rmu.fxn(), "tt_ad_arrow_right"));
        this.mPlayableNextAd.addView(this.mNextAdTextTv);
        this.mPlayableNextAd.addView(hmVar);
        ImageView commonRingBGImageView2 = getCommonRingBGImageView();
        this.mSkipIV = commonRingBGImageView2;
        commonRingBGImageView2.setId(520093714);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(iKg3, iKg3);
        layoutParams8.topMargin = iKg2;
        layoutParams8.rightMargin = iKg;
        this.mSkipIV.setLayoutParams(layoutParams8);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        hm hmVarKg = bh.kg(getContext());
        this.mCloseBtn = hmVarKg;
        hmVarKg.setId(520093708);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams9.gravity = 8388661;
        layoutParams9.topMargin = wc.kg(getContext(), 20.0f);
        layoutParams9.rightMargin = wc.kg(getContext(), 24.0f);
        this.mCloseBtn.setLayoutParams(layoutParams9);
        this.mCloseBtn.setContentDescription(jz.fxn(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        addView(this.mImgSound);
        addView(this.mImgDislike);
        addView(view);
        addView(this.mPlayableNextAd);
        addView(this.mTextViewCountDown);
        addView(this.mSkipIV);
        addView(this.mCloseBtn);
    }

    private void updateTime(boolean z) {
        if (this.hasShowClose) {
            return;
        }
        if (this.shouldShowSkipTime) {
            this.mSkipIV.setVisibility(8);
            this.mTextViewCountDown.setVisibility(0);
        } else if (z) {
            this.mTextViewCountDown.setVisibility(0);
            this.mSkipIV.setVisibility(8);
        } else {
            this.mTextViewCountDown.setVisibility(8);
            this.mSkipIV.setVisibility(0);
        }
    }

    public void clickDislike() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void clickSound(String str) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setTag(imageView.getId(), str);
            this.mImgSound.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public View getCloseButton() {
        return this.mCloseBtn;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setListener(kg kgVar) {
        this.mTopListener = kgVar;
    }

    public void setShouldShowSkipTime(boolean z) {
        this.shouldShowSkipTime = z;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowDislike(boolean z) {
        View view = this.mImgDislike;
        if (view == null || this.isVast) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowEndCardNextAd(boolean z, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        rb rbVar = this.mPlayableNextAd;
        if (rbVar != null) {
            rbVar.setVisibility(z ? 0 : 8);
            if (this.mNextAdTextTv == null || !z || jzVar == null || jzVar.us() == null) {
                return;
            }
            String strGff = jzVar.us().gff();
            if (TextUtils.isEmpty(strGff)) {
                return;
            }
            this.mNextAdTextTv.setText(strGff);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowPlayableNextAd(boolean z, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        rb rbVar = this.mPlayableNextAd;
        if (rbVar != null) {
            rbVar.setVisibility(z ? 0 : 8);
            if (this.mNextAdTextTv == null || !z) {
                return;
            }
            String strUms = ggo.ums(jzVar);
            if (TextUtils.isEmpty(strUms)) {
                this.mNextAdTextTv.setText(jz.kg(getContext(), "tt_multiple_playable_next_ad_tips"));
            } else {
                this.mNextAdTextTv.setText(strUms);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowSkip(boolean z) {
        TextView textView = this.mTextViewCountDown;
        if (textView == null) {
            return;
        }
        if (!z) {
            textView.setText("");
        }
        if (this.mSkipIV.getVisibility() == 4) {
            return;
        }
        this.hasShowClose = !z;
        this.mSkipIV.setVisibility((z && this.hasCutDown) ? 0 : 8);
        this.mTextViewCountDown.setVisibility(z & (TextUtils.isEmpty(this.mTextViewCountDown.getText()) ^ true) ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowSound(boolean z) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSkipEnable(boolean z) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z);
            this.mSkipIV.setClickable(z);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z);
            this.mTextViewCountDown.setClickable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mTextViewCountDown.setVisibility(8);
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSoundMute(boolean z) {
        this.mIsSoundMute = z;
        this.mImgSound.setImageDrawable(this.mSkipIV != null ? z ? jz.gff(getContext(), "tt_reward_full_mute") : jz.gff(getContext(), "tt_reward_full_unmute") : z ? dgx.fxn(getContext(), "tt_mute_wrapper") : dgx.fxn(getContext(), "tt_unmute_wrapper"));
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    @SuppressLint({"SetTextI18n"})
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV == null) {
            return;
        }
        this.hasCutDown = true;
        if (this.shouldShowSkipTime) {
            this.mTextViewCountDown.setText(((Object) this.mProgressStr) + "s");
            updateTime(false);
            return;
        }
        String str = (String) this.mProgressStr;
        try {
            int i = this.skipTime;
            int i2 = i == 0 ? Integer.parseInt(str) : i - (this.videoDuration - Integer.parseInt(str));
            if (i2 <= 0) {
                this.mTextViewCountDown.setText(((Object) this.mProgressStr) + "s");
                updateTime(false);
                return;
            }
            if (this.skipTime == 0) {
                updateTime(false);
                return;
            }
            this.mTextViewCountDown.setText(i2 + "s");
            updateTime(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2 load(@NonNull com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        initView(jzVar);
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(jz.hm(rmu.fxn(), "tt_reward_full_feedback"));
        if (!rlu.jt().rlu(String.valueOf(jzVar.xs())) || jzVar.fe() == 5 || jzVar.fe() == 6) {
            this.mSkipIV.setImageResource(jz.hm(rmu.fxn(), "tt_close_btn"));
        } else {
            this.mSkipIV.setImageResource(jz.hm(rmu.fxn(), "tt_skip_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = jzVar.zc() == null ? 0 : ((int) jzVar.zc().bh()) * jzVar.zc().iwp();
        if (dx.hm(jzVar) && jzVar.dx() != null) {
            this.videoDuration = (int) jzVar.dx().kg();
        } else if (dx.sg(jzVar) && jzVar.dx() != null) {
            this.videoDuration = (int) jzVar.dx().hm();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (jzVar.md() != 8 || jzVar.rrd() == null) {
            this.skipTime = jzVar.rqh();
        } else {
            this.skipTime = jzVar.gjo();
        }
        if (ggo.gff(jzVar)) {
            this.skipTime = jzVar.my();
            this.videoDuration = jzVar.vrf();
        }
        int i = this.skipTime;
        this.shouldShowSkipTime = i == -1 || i >= this.videoDuration;
        if (jzVar.ew()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgressStr = "";
        setOrientation(0);
    }
}
