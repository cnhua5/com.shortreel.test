package com.thinkup.basead.ui.guidetoclickv2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import com.thinkup.basead.ui.guidetoclickv2.picverify.TextSeekbar;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;

/* loaded from: classes7.dex */
public class PuzzleV2G2CV2View extends BaseLifecycleG2CV2View {
    int m0;
    TextSeekbar mm;
    int mn;
    Animation mo;
    boolean n0;
    int nm;
    private boolean nn;
    ValueAnimator no;
    ImageView o0;
    private final int o00;
    private final int o0o;
    ImageView om;
    ImageView on;
    ImageView oo;

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.PuzzleV2G2CV2View$5, reason: invalid class name */
    public class AnonymousClass5 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass5() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            PuzzleV2G2CV2View puzzleV2G2CV2View = PuzzleV2G2CV2View.this;
            if (puzzleV2G2CV2View.nm != iIntValue) {
                puzzleV2G2CV2View.nm = iIntValue;
                puzzleV2G2CV2View.mm.setProgress(iIntValue);
            }
        }
    }

    public PuzzleV2G2CV2View(Context context) {
        super(context);
        this.o00 = 30;
        this.nm = -1;
        this.o0o = 300;
    }

    private void n(int i) {
        TextSeekbar textSeekbar = this.mm;
        if (textSeekbar != null) {
            textSeekbar.setClickable(false);
            this.mm.setEnabled(false);
            if (this.no == null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 100);
                this.no = valueAnimatorOfInt;
                valueAnimatorOfInt.addUpdateListener(new AnonymousClass5());
                this.no.setDuration(300L);
                this.no.start();
            }
        }
    }

    public static /* synthetic */ int o(int i) {
        if (i < 15) {
            return 0;
        }
        if (i > 85) {
            return 100;
        }
        return i - 15;
    }

    private static int o0(int i) {
        if (i < 15) {
            return 0;
        }
        if (i > 85) {
            return 100;
        }
        return i - 15;
    }

    private void om() throws Throwable {
        removeAllViews();
        o0();
    }

    private void on() {
        if (this.mo != null || this.on == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.m0, 0.0f, 0.0f);
        this.mo = translateAnimation;
        translateAnimation.setDuration(1000L);
        this.mo.setRepeatCount(-1);
        this.on.startAnimation(this.mo);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public boolean canStartNextAnim() {
        ValueAnimator valueAnimator = this.no;
        return valueAnimator == null || !valueAnimator.isRunning();
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View, com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void m() {
        super.m();
        Animation animation = this.mo;
        if (animation != null) {
            animation.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View
    public final int oo() {
        return 45;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View, com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        Animation animation = this.mo;
        if (animation != null) {
            animation.cancel();
        }
    }

    private void m(int i) {
        ImageView imageView = this.oo;
        if (imageView != null) {
            imageView.setTranslationX((i * this.mn) / 100);
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_puzzle_v2", "layout"), this);
        setBackgroundColor(Color.parseColor("#80000000"));
        this.o0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_close_iv", "id"));
        this.oo = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_lucky_bag_iv", "id"));
        this.om = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_lucky_bag_mask_iv", "id"));
        this.on = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_g2c_finger", "id"));
        if (this.oo != null) {
            String strO = on.o().o(m.o0.n0);
            if (!TextUtils.isEmpty(strO)) {
                com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.guidetoclickv2.PuzzleV2G2CV2View.1
                    @Override // com.thinkup.core.common.res.m.o
                    public final void onFail(String str, String str2) {
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onSuccess(String str, Bitmap bitmap) {
                        ImageView imageView = PuzzleV2G2CV2View.this.oo;
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                    }
                });
            }
        }
        if (this.on != null) {
            String strO2 = on.o().o(m.o0.mn);
            if (!TextUtils.isEmpty(strO2)) {
                com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO2), new m.o() { // from class: com.thinkup.basead.ui.guidetoclickv2.PuzzleV2G2CV2View.2
                    @Override // com.thinkup.core.common.res.m.o
                    public final void onFail(String str, String str2) {
                    }

                    @Override // com.thinkup.core.common.res.m.o
                    public final void onSuccess(String str, Bitmap bitmap) {
                        ImageView imageView = PuzzleV2G2CV2View.this.on;
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                    }
                });
            }
        }
        this.m0 = o0o.o(getContext(), 20.0f);
        this.mn = o0o.o(getContext(), 176.0f);
        TextSeekbar textSeekbar = (TextSeekbar) findViewById(o0o.o(getContext(), "myoffer_g2c_picvertify_seekbar", "id"));
        this.mm = textSeekbar;
        if (textSeekbar != null) {
            textSeekbar.hideAll();
            this.mm.setProgressDrawable(null);
            this.mm.setThumb(null);
            this.mm.setThumbOffset(0);
            this.mm.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.PuzzleV2G2CV2View.3
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) throws Throwable {
                    int iO = PuzzleV2G2CV2View.o(i3);
                    if (!z) {
                        PuzzleV2G2CV2View.m(PuzzleV2G2CV2View.this, iO);
                        if (iO == 100 && i3 == 100) {
                            PuzzleV2G2CV2View.m(PuzzleV2G2CV2View.this);
                            return;
                        }
                        return;
                    }
                    PuzzleV2G2CV2View puzzleV2G2CV2View = PuzzleV2G2CV2View.this;
                    if (puzzleV2G2CV2View.n0) {
                        puzzleV2G2CV2View.n0 = false;
                        if (iO > 30) {
                            puzzleV2G2CV2View.nn = false;
                        } else {
                            puzzleV2G2CV2View.nn = true;
                        }
                    }
                    if (!PuzzleV2G2CV2View.this.nn) {
                        seekBar.setProgress(0);
                    } else if (iO > 30) {
                        PuzzleV2G2CV2View.o(PuzzleV2G2CV2View.this, i3);
                    } else {
                        PuzzleV2G2CV2View.m(PuzzleV2G2CV2View.this, iO);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    PuzzleV2G2CV2View puzzleV2G2CV2View = PuzzleV2G2CV2View.this;
                    puzzleV2G2CV2View.n0 = true;
                    ImageView imageView = puzzleV2G2CV2View.on;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    Animation animation = PuzzleV2G2CV2View.this.mo;
                    if (animation != null) {
                        animation.cancel();
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                    if (PuzzleV2G2CV2View.this.nn) {
                        PuzzleV2G2CV2View.m(PuzzleV2G2CV2View.this, 0);
                        ImageView imageView = PuzzleV2G2CV2View.this.on;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        Animation animation = PuzzleV2G2CV2View.this.mo;
                        if (animation != null) {
                            animation.start();
                        }
                    }
                }
            });
        }
        ImageView imageView = this.o0;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.PuzzleV2G2CV2View.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PuzzleV2G2CV2View.this.n();
                }
            });
        }
        if (this.mo != null || this.on == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.m0, 0.0f, 0.0f);
        this.mo = translateAnimation;
        translateAnimation.setDuration(1000L);
        this.mo.setRepeatCount(-1);
        this.on.startAnimation(this.mo);
    }

    public PuzzleV2G2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o00 = 30;
        this.nm = -1;
        this.o0o = 300;
    }

    public static /* synthetic */ void m(PuzzleV2G2CV2View puzzleV2G2CV2View, int i) {
        ImageView imageView = puzzleV2G2CV2View.oo;
        if (imageView != null) {
            imageView.setTranslationX((i * puzzleV2G2CV2View.mn) / 100);
        }
    }

    public static /* synthetic */ void m(PuzzleV2G2CV2View puzzleV2G2CV2View) throws Throwable {
        puzzleV2G2CV2View.removeAllViews();
        puzzleV2G2CV2View.o0();
    }

    public PuzzleV2G2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o00 = 30;
        this.nm = -1;
        this.o0o = 300;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View, com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o() throws Throwable {
        super.o();
        Animation animation = this.mo;
        if (animation != null) {
            animation.start();
        }
    }

    public static /* synthetic */ void o(PuzzleV2G2CV2View puzzleV2G2CV2View, int i) {
        TextSeekbar textSeekbar = puzzleV2G2CV2View.mm;
        if (textSeekbar != null) {
            textSeekbar.setClickable(false);
            puzzleV2G2CV2View.mm.setEnabled(false);
            if (puzzleV2G2CV2View.no == null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 100);
                puzzleV2G2CV2View.no = valueAnimatorOfInt;
                valueAnimatorOfInt.addUpdateListener(puzzleV2G2CV2View.new AnonymousClass5());
                puzzleV2G2CV2View.no.setDuration(300L);
                puzzleV2G2CV2View.no.start();
            }
        }
    }
}
