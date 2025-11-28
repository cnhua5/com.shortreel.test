package com.thinkup.basead.ui.guidetoclickv2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View;
import com.thinkup.basead.ui.guidetoclickv2.picverify.PictureVerifyView;
import com.thinkup.basead.ui.guidetoclickv2.picverify.TextSeekbar;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class PicVerifyG2CV2View extends BaseG2CV2View {
    ValueAnimator m0;
    private boolean mm;
    private boolean mn;
    int mo;
    private final int n0;
    private final int nm;
    private final int nn;
    private final int no;
    PictureVerifyView o0;
    String om;
    ValueAnimator on;
    TextSeekbar oo;

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.PicVerifyG2CV2View$4, reason: invalid class name */
    public class AnonymousClass4 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass4() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            PicVerifyG2CV2View.this.oo.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.thinkup.basead.ui.guidetoclickv2.PicVerifyG2CV2View$5, reason: invalid class name */
    public class AnonymousClass5 implements ValueAnimator.AnimatorUpdateListener {
        public AnonymousClass5() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            PicVerifyG2CV2View picVerifyG2CV2View = PicVerifyG2CV2View.this;
            if (picVerifyG2CV2View.mo != iIntValue) {
                picVerifyG2CV2View.mo = iIntValue;
                picVerifyG2CV2View.oo.setProgress(iIntValue);
            }
        }
    }

    public PicVerifyG2CV2View(Context context) {
        super(context);
        this.n0 = 30;
        this.no = 15;
        this.nm = 500;
        this.nn = 300;
        this.mo = -1;
    }

    private void o0() {
        this.oo.setProgress(0);
    }

    private void om() {
        ValueAnimator valueAnimator = this.on;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    private void oo() {
        if (this.on == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 15);
            this.on = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new AnonymousClass4());
            this.on.setRepeatMode(2);
            this.on.setRepeatCount(-1);
            this.on.setDuration(500L);
        }
        if (this.on.isStarted() || this.m0 != null) {
            return;
        }
        this.on.start();
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public boolean canStartNextAnim() {
        return this.m0 == null;
    }

    public void loadImage(String str) {
        this.om = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        ValueAnimator valueAnimator = this.on;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.m0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    public static /* synthetic */ void o0(PicVerifyG2CV2View picVerifyG2CV2View) {
        ValueAnimator valueAnimator = picVerifyG2CV2View.on;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_pic_vertify", "layout"), this);
        this.o0 = (PictureVerifyView) findViewById(o0o.o(getContext(), "myoffer_g2c_picvertify", "id"));
        this.oo = (TextSeekbar) findViewById(o0o.o(getContext(), "myoffer_g2c_picvertify_seekbar", "id"));
        final int iO = o0o.o(getContext(), 48.0f);
        this.o0.setBlockSize(iO);
        this.o0.callback(new PictureVerifyView.o() { // from class: com.thinkup.basead.ui.guidetoclickv2.PicVerifyG2CV2View.1
            @Override // com.thinkup.basead.ui.guidetoclickv2.picverify.PictureVerifyView.o
            public final void m() {
            }

            @Override // com.thinkup.basead.ui.guidetoclickv2.picverify.PictureVerifyView.o
            public final void o() {
                m.o oVar = PicVerifyG2CV2View.this.n;
                if (oVar != null) {
                    oVar.o(11, 16);
                }
            }
        });
        if (!TextUtils.isEmpty(this.om)) {
            com.thinkup.core.common.res.m.o(getContext()).o(new oo(1, this.om), new m.o() { // from class: com.thinkup.basead.ui.guidetoclickv2.PicVerifyG2CV2View.2
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (TextUtils.equals(str, PicVerifyG2CV2View.this.om)) {
                        DisplayMetrics displayMetrics = PicVerifyG2CV2View.this.getContext().getResources().getDisplayMetrics();
                        int[] iArrO = mon.o(displayMetrics.widthPixels, displayMetrics.heightPixels, bitmap.getWidth() / bitmap.getHeight());
                        int i3 = iO * 2;
                        if (bitmap.getWidth() < i3 || bitmap.getHeight() < i3) {
                            BaseG2CV2View.m mVar = PicVerifyG2CV2View.this.o;
                            if (mVar != null) {
                                mVar.o();
                                return;
                            }
                            return;
                        }
                        int iO2 = o0o.o(PicVerifyG2CV2View.this.getContext(), 180.0f);
                        if (iArrO[0] < iO2 || iArrO[1] < iO2) {
                            BaseG2CV2View.m mVar2 = PicVerifyG2CV2View.this.o;
                            if (mVar2 != null) {
                                mVar2.o();
                                return;
                            }
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams = PicVerifyG2CV2View.this.o0.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = iArrO[0];
                            layoutParams.height = iArrO[1];
                            PicVerifyG2CV2View.this.o0.setLayoutParams(layoutParams);
                        }
                        PicVerifyG2CV2View.this.o0.setImageBitmap(bitmap);
                        PicVerifyG2CV2View.this.post(new Runnable() { // from class: com.thinkup.basead.ui.guidetoclickv2.PicVerifyG2CV2View.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                ((RelativeLayout.LayoutParams) PicVerifyG2CV2View.this.oo.getLayoutParams()).setMargins(0, (PicVerifyG2CV2View.this.getMeasuredHeight() / 2) + (iO / 2), 0, 0);
                                PicVerifyG2CV2View.this.oo.setVisibility(0);
                                PicVerifyG2CV2View.o(PicVerifyG2CV2View.this);
                            }
                        });
                    }
                }
            });
        }
        this.oo.setProgressDrawable(getResources().getDrawable(o0o.o(getContext(), "myoffer_g2c_seek_bar_bg", mn.n)));
        TextSeekbar textSeekbar = this.oo;
        Context context = getContext();
        int iO2 = o0o.o(getContext(), "myoffer_seek_bar_icon", mn.n);
        textSeekbar.setThumb(new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(context.getResources(), iO2), o0o.o(getContext(), 60.0f), o0o.o(getContext(), 24.0f), false)));
        this.oo.setThumbOffset(0);
        this.oo.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.PicVerifyG2CV2View.3
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                if (!z) {
                    PicVerifyG2CV2View.this.o0.move(i3);
                    if (i3 == 100) {
                        PicVerifyG2CV2View.this.o0.loose();
                        return;
                    }
                    return;
                }
                if (PicVerifyG2CV2View.this.mn) {
                    PicVerifyG2CV2View.this.mn = false;
                    if (i3 > 30) {
                        PicVerifyG2CV2View.this.mm = false;
                    } else {
                        PicVerifyG2CV2View.this.mm = true;
                    }
                }
                if (!PicVerifyG2CV2View.this.mm) {
                    seekBar.setProgress(0);
                } else if (i3 > 30) {
                    PicVerifyG2CV2View.o(PicVerifyG2CV2View.this, i3);
                } else {
                    PicVerifyG2CV2View.this.o0.move(i3);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                PicVerifyG2CV2View.this.mn = true;
                PicVerifyG2CV2View.o0(PicVerifyG2CV2View.this);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                if (PicVerifyG2CV2View.this.mm) {
                    PicVerifyG2CV2View.this.o0.loose();
                }
                PicVerifyG2CV2View.o(PicVerifyG2CV2View.this);
            }
        });
    }

    private void o(int i) {
        this.oo.setClickable(false);
        this.oo.setEnabled(false);
        this.oo.getProgressDrawable().setAlpha(255);
        if (this.m0 == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 100);
            this.m0 = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new AnonymousClass5());
            this.m0.setDuration(300L);
            this.m0.start();
        }
    }

    private BitmapDrawable o(Context context, int i, int i2, int i3) {
        return new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(context.getResources(), i), i2, i3, false));
    }

    public static /* synthetic */ void o(PicVerifyG2CV2View picVerifyG2CV2View) {
        if (picVerifyG2CV2View.on == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 15);
            picVerifyG2CV2View.on = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(picVerifyG2CV2View.new AnonymousClass4());
            picVerifyG2CV2View.on.setRepeatMode(2);
            picVerifyG2CV2View.on.setRepeatCount(-1);
            picVerifyG2CV2View.on.setDuration(500L);
        }
        if (picVerifyG2CV2View.on.isStarted() || picVerifyG2CV2View.m0 != null) {
            return;
        }
        picVerifyG2CV2View.on.start();
    }

    public static /* synthetic */ void o(PicVerifyG2CV2View picVerifyG2CV2View, int i) {
        picVerifyG2CV2View.oo.setClickable(false);
        picVerifyG2CV2View.oo.setEnabled(false);
        picVerifyG2CV2View.oo.getProgressDrawable().setAlpha(255);
        if (picVerifyG2CV2View.m0 == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 100);
            picVerifyG2CV2View.m0 = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(picVerifyG2CV2View.new AnonymousClass5());
            picVerifyG2CV2View.m0.setDuration(300L);
            picVerifyG2CV2View.m0.start();
        }
    }
}
