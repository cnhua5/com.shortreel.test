package com.thinkup.expressad.splash.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.o0o;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o0.n;
import com.thinkup.expressad.shake.MBShakeView;
import com.thinkup.expressad.widget.FeedBackButton;

/* loaded from: classes7.dex */
public class BaseTUSplashNativeView extends RelativeLayout {
    private static final String o0n = "MBSplashNativeView";
    protected RelativeLayout m;
    protected int m0;
    private int m00;
    private int m0m;
    private int m0n;
    private int m0o;
    protected int mm;
    private boolean mm0;
    private String mmm;
    private String mmn;
    private boolean mmo;
    protected int mn;
    private String mn0;
    private String mnm;
    private String mnn;
    private String mno;
    protected int mo;
    private int mo0;
    private float mom;
    private float mon;
    private int moo;
    protected TextView n;
    protected boolean n0;
    protected boolean nm;
    protected TUSplashView nn;
    protected boolean no;
    protected TextView o;
    protected TextView o0;
    protected o0 o00;
    protected com.thinkup.core.express.n.m o0m;
    protected MBShakeView o0o;
    protected TextView om;
    private FeedBackButton om0;
    private MBNoRecycledCrashImageView omm;
    private TextView omn;
    private RelativeLayout omo;
    protected MBSplashClickView on;
    private MBNoRecycledCrashImageView on0;
    private TextView onm;
    private int onn;
    private TextView ono;
    protected TextView oo;
    private MBNoRecycledCrashImageView oo0;
    private RelativeLayout oom;
    private ImageView oon;
    private MBNoRecycledCrashImageView ooo;

    /* renamed from: com.thinkup.expressad.splash.view.BaseTUSplashNativeView$1, reason: invalid class name */
    public class AnonymousClass1 implements n {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    if (bitmap.getWidth() < bitmap.getHeight()) {
                        BaseTUSplashNativeView.o(BaseTUSplashNativeView.this);
                        BaseTUSplashNativeView.this.omo.setVisibility(4);
                        BaseTUSplashNativeView.this.ooo.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        BaseTUSplashNativeView.this.ooo.setImageBitmap(bitmap);
                    } else if (BaseTUSplashNativeView.this.m0n == 1) {
                        BaseTUSplashNativeView.this.omo.setVisibility(0);
                        try {
                            Bitmap bitmapO = o0o.o(bitmap, oom.m(o0n.m().on(), 10.0f));
                            if (bitmapO != null && !bitmapO.isRecycled()) {
                                BaseTUSplashNativeView.this.on0.setScaleType(ImageView.ScaleType.FIT_XY);
                                BaseTUSplashNativeView.this.on0.setImageBitmap(bitmapO);
                            }
                        } catch (Throwable th) {
                            try {
                                th.getMessage();
                                BaseTUSplashNativeView.this.on0.setImageBitmap(bitmap);
                            } catch (Throwable th2) {
                                th2.getMessage();
                            }
                        }
                        BaseTUSplashNativeView.this.omn.setText(BaseTUSplashNativeView.this.o00.on0m());
                        BaseTUSplashNativeView.on(BaseTUSplashNativeView.this);
                    } else {
                        BaseTUSplashNativeView.this.omo.setVisibility(4);
                        BaseTUSplashNativeView.this.ooo.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        BaseTUSplashNativeView.this.ooo.setImageBitmap(bitmap);
                    }
                    try {
                        m0.o(o0n.m().on(), bitmap, new m0.o() { // from class: com.thinkup.expressad.splash.view.BaseTUSplashNativeView.1.1
                            @Override // com.thinkup.core.common.ooo.m0.o
                            public final void o() {
                            }

                            @Override // com.thinkup.core.common.ooo.m0.o
                            public final void o(Bitmap bitmap2) {
                                if (bitmap2 == null || bitmap2.isRecycled()) {
                                    return;
                                }
                                BaseTUSplashNativeView.this.oo0.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                BaseTUSplashNativeView.this.oo0.setImageBitmap(bitmap2);
                            }
                        });
                    } catch (Throwable unused) {
                        BaseTUSplashNativeView.this.ooo.setImageBitmap(bitmap);
                    }
                } catch (Throwable th3) {
                    th3.getMessage();
                }
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.BaseTUSplashNativeView$3, reason: invalid class name */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseTUSplashNativeView.this.o(1);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.BaseTUSplashNativeView$4, reason: invalid class name */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseTUSplashNativeView.this.o(0);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.BaseTUSplashNativeView$5, reason: invalid class name */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseTUSplashNativeView baseTUSplashNativeView = BaseTUSplashNativeView.this;
            if (baseTUSplashNativeView.n0) {
                if (baseTUSplashNativeView.nn.getSplashJSBridgeImpl() != null && BaseTUSplashNativeView.this.nn.getSplashJSBridgeImpl().getSplashBridgeListener() != null) {
                    BaseTUSplashNativeView.this.nn.getSplashJSBridgeImpl().getSplashBridgeListener().n();
                }
                BaseTUSplashNativeView.this.o.setVisibility(4);
                BaseTUSplashNativeView.this.o.setEnabled(false);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.BaseTUSplashNativeView$6, reason: invalid class name */
    public class AnonymousClass6 implements com.thinkup.expressad.foundation.om.o {
        public AnonymousClass6() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void m() {
            BaseTUSplashNativeView baseTUSplashNativeView = BaseTUSplashNativeView.this;
            baseTUSplashNativeView.nm = false;
            BaseTUSplashNativeView.o(baseTUSplashNativeView, true);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void n() {
            BaseTUSplashNativeView baseTUSplashNativeView = BaseTUSplashNativeView.this;
            baseTUSplashNativeView.nm = false;
            BaseTUSplashNativeView.o(baseTUSplashNativeView, true);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void o() {
            BaseTUSplashNativeView baseTUSplashNativeView = BaseTUSplashNativeView.this;
            baseTUSplashNativeView.nm = true;
            BaseTUSplashNativeView.o(baseTUSplashNativeView, false);
        }
    }

    public BaseTUSplashNativeView(Context context) {
        super(context);
        this.no = false;
        this.nm = false;
    }

    private void mm() {
        o0 o0Var = this.o00;
        if (o0Var != null) {
            o0Var.n0(this.mmm);
        }
        if (com.thinkup.expressad.foundation.om.m.o().m()) {
            com.thinkup.expressad.foundation.om.m.o().o(this.mmm, new AnonymousClass6());
            com.thinkup.expressad.foundation.om.m.o().o(this.mmm, this.om0);
            com.thinkup.expressad.foundation.om.m.o().o(this.mmm, this.o00);
        } else {
            FeedBackButton feedBackButton = this.om0;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
            }
        }
    }

    private void mn() {
        if (this.o0m != null) {
            com.thinkup.core.express.n.o.o().o(this.o0m);
        }
    }

    private void n0() {
        if (this.o0m != null) {
            com.thinkup.core.express.n.o.o().m(this.o0m);
        }
    }

    private void on() {
        Drawable drawable;
        oom.o(this.oon, this.o00, getContext(), true);
        try {
            drawable = getResources().getDrawable(mn.o(getContext().getApplicationContext(), "thinkup_splash_m_circle", mn.n));
        } catch (Throwable th) {
            th = th;
            drawable = null;
        }
        try {
            drawable.setBounds(0, 0, oom.m(getContext(), 10.0f), oom.m(getContext(), 10.0f));
        } catch (Throwable th2) {
            th = th2;
            th.getMessage();
            if (this.m0n == 1) {
            }
            if (this.mo0 != 0) {
                this.ono.setCompoundDrawables(drawable, null, null, null);
            }
            this.ono.setText(mn.o(o0n.m().on(), "thinkup_splash_ad_text", "string"));
            this.onm.setVisibility(4);
            return;
        }
        if (this.m0n == 1 || !this.mmo) {
            if (this.mo0 != 0 && drawable != null) {
                this.ono.setCompoundDrawables(drawable, null, null, null);
            }
            this.ono.setText(mn.o(o0n.m().on(), "thinkup_splash_ad_text", "string"));
            this.onm.setVisibility(4);
            return;
        }
        if (this.mo0 != 0 && drawable != null) {
            this.onm.setCompoundDrawables(drawable, null, null, null);
        }
        this.onm.setText(mn.o(o0n.m().on(), "thinkup_splash_ad_text", "string"));
        this.ono.setVisibility(4);
    }

    public void m() {
    }

    public void o() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.mo != 1 || this.o0o == null || this.o0m == null) {
                return;
            }
            mn();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.mom = motionEvent.getRawX();
        this.mon = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.o;
        if (textView == null || textView.getParent() == null || !(this.o.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = ((ViewGroup) this.o.getParent()).getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            int iM = ((RelativeLayout.LayoutParams) layoutParams).topMargin + com.thinkup.core.common.ooo.o0o.m(getContext());
            int[] iArr = new int[2];
            this.o.getLocationOnScreen(iArr);
            int i5 = iArr[1];
            if (i5 < iM) {
                int i6 = iM - i5;
                ViewParent parent = this.o.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop() + i6, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom() + i6);
                }
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (!z) {
            n0();
        } else {
            if (this.mo != 1 || this.o0o == null || this.o0m == null) {
                return;
            }
            mn();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
            n0();
        } else {
            if (this.mo != 1 || this.o0o == null || this.o0m == null) {
                return;
            }
            mn();
        }
    }

    public void release() {
        try {
            if (this.o0m != null) {
                n0();
                this.o0m = null;
            }
            com.thinkup.expressad.foundation.om.m.o().n(this.mmm);
            detachAllViewsFromParent();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void setIsPause(boolean z) {
        this.no = z;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        try {
            RelativeLayout relativeLayout = this.oom;
            if (relativeLayout == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            int i5 = this.moo;
            layoutParams.leftMargin = i + i5;
            layoutParams.rightMargin = i2 + i5;
            layoutParams.topMargin = i3 + i5;
            layoutParams.bottomMargin = i5 + i4;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void updateCountDown(int i) {
        String str;
        if (this.o != null) {
            this.m00 = i;
            if (i <= 0) {
                str = this.mnn;
            } else if (this.n0) {
                str = this.mno + " " + i + this.mn0;
            } else {
                str = i + this.mn0 + " " + this.mnm;
            }
            this.o.setText(str);
        }
    }

    private void m0() {
        if (this.m0m == 1) {
            this.on.setVisibility(8);
        } else if (this.mo == 1) {
            this.on.setVisibility(8);
        } else {
            this.on.initView(this.o00.nomm);
        }
    }

    private void mo() {
        if (this.m0o == 1) {
            setOnClickListener(new AnonymousClass3());
        } else {
            this.on.setOnClickListener(new AnonymousClass4());
        }
        this.o.setOnClickListener(new AnonymousClass5());
    }

    private void n() {
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.m0n == 1 ? mn.o(getContext().getApplicationContext(), "thinkup_splash_portrait", "layout") : mn.o(getContext().getApplicationContext(), "thinkup_splash_landscape", "layout"), (ViewGroup) null);
            addView(viewInflate);
            this.oo0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_image_bg", "id"));
            this.ooo = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_image", "id"));
            this.oom = (RelativeLayout) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_topcontroller", "id"));
            this.oon = (ImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_link", "id"));
            this.om0 = (FeedBackButton) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_feedback", "id"));
            this.o = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_skip", "id"));
            this.omo = (RelativeLayout) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_landscape_foreground", "id"));
            this.omm = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_icon", "id"));
            this.omn = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_title", "id"));
            this.on0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_foregroundimage", "id"));
            this.ono = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_adrect", "id"));
            this.m = (RelativeLayout) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_layout_appinfo", "id"));
            this.n = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_appinfo", "id"));
            this.o0 = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_privacy", "id"));
            this.oo = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_permission", "id"));
            this.om = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_app_desc", "id"));
            this.on = (MBSplashClickView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_click", "id"));
            this.onm = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_adcircle", "id"));
            int iO = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip", "string");
            int iO2 = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip_not", "string");
            int iO3 = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip_s", "string");
            int iO4 = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip_action", "string");
            this.mno = getContext().getResources().getString(iO);
            this.mnm = getContext().getResources().getString(iO2);
            this.mn0 = getContext().getResources().getString(iO3);
            this.mnn = getContext().getResources().getString(iO4);
            this.moo = oom.m(getContext(), 9.0f);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static /* synthetic */ boolean o(BaseTUSplashNativeView baseTUSplashNativeView) {
        baseTUSplashNativeView.mmo = true;
        return true;
    }

    private void o0() {
        try {
            this.mm0 = getContext().getResources().getConfiguration().locale.getLanguage().contains(com.thinkup.expressad.video.dynview.o.o.mno);
        } catch (Throwable th) {
            th.getMessage();
        }
        o0 o0Var = this.o00;
        if (o0Var != null) {
            o0Var.n0(this.mmm);
        }
        if (com.thinkup.expressad.foundation.om.m.o().m()) {
            com.thinkup.expressad.foundation.om.m.o().o(this.mmm, new AnonymousClass6());
            com.thinkup.expressad.foundation.om.m.o().o(this.mmm, this.om0);
            com.thinkup.expressad.foundation.om.m.o().o(this.mmm, this.o00);
        } else {
            FeedBackButton feedBackButton = this.om0;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
            }
        }
        if (TextUtils.isEmpty(this.o00.onoo())) {
            this.ooo.setVisibility(4);
        } else {
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(this.o00.onoo(), new AnonymousClass1());
        }
        on();
        o();
        if (this.m0m == 1 || this.mo == 1) {
            this.on.setVisibility(8);
        } else {
            this.on.initView(this.o00.nomm);
        }
        if (this.m0o == 1) {
            setOnClickListener(new AnonymousClass3());
        } else {
            this.on.setOnClickListener(new AnonymousClass4());
        }
        this.o.setOnClickListener(new AnonymousClass5());
        m();
        updateCountDown(this.onn);
    }

    private void om() {
        if (TextUtils.isEmpty(this.o00.ono0())) {
            this.omm.setVisibility(4);
        } else {
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(this.o00.ono0(), new AnonymousClass2());
        }
    }

    private void oo() {
        if (TextUtils.isEmpty(this.o00.onoo())) {
            this.ooo.setVisibility(4);
        } else {
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(this.o00.onoo(), new AnonymousClass1());
        }
    }

    public final void o(int i) {
        if (this.nn.getSplashJSBridgeImpl() == null || this.nn.getSplashJSBridgeImpl().getSplashBridgeListener() == null) {
            return;
        }
        try {
            this.nn.getSplashJSBridgeImpl().getSplashBridgeListener().o(com.thinkup.expressad.splash.o.o.o.o(com.thinkup.expressad.splash.o.o.o.o(i, this.mom, this.mon), this.o00));
        } catch (Throwable th) {
            th.getMessage();
            this.nn.getSplashJSBridgeImpl().getSplashBridgeListener().o(this.o00);
        }
    }

    public BaseTUSplashNativeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseTUSplashNativeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.no = false;
        this.nm = false;
    }

    /* renamed from: com.thinkup.expressad.splash.view.BaseTUSplashNativeView$2, reason: invalid class name */
    public class AnonymousClass2 implements n {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            Bitmap bitmapO;
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    try {
                        if (BaseTUSplashNativeView.this.omm == null || (bitmapO = o0o.o(bitmap, oom.m(o0n.m().on(), 40.0f))) == null || bitmapO.isRecycled()) {
                            return;
                        }
                        BaseTUSplashNativeView.this.omm.setImageBitmap(bitmapO);
                    } catch (Throwable th) {
                        th.getMessage();
                        BaseTUSplashNativeView.this.omm.setImageBitmap(bitmap);
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            BaseTUSplashNativeView.this.omm.setVisibility(4);
        }
    }

    public BaseTUSplashNativeView(Context context, TUSplashView tUSplashView, com.thinkup.expressad.splash.o.m mVar) {
        int iO;
        super(context);
        this.no = false;
        this.nm = false;
        if (mVar != null) {
            this.mmm = mVar.m();
            this.mmn = mVar.o();
            this.o00 = mVar.n();
            this.nn = tUSplashView;
            this.onn = mVar.oo();
            this.m0m = mVar.om();
            this.m0o = mVar.on();
            this.m0 = mVar.m0();
            this.mo = mVar.mo();
            this.mm = mVar.mm();
            this.mn = mVar.mn();
            this.m0n = mVar.n0();
            this.n0 = mVar.o0();
            this.mo0 = mVar.no();
            try {
                if (this.m0n == 1) {
                    iO = mn.o(getContext().getApplicationContext(), "thinkup_splash_portrait", "layout");
                } else {
                    iO = mn.o(getContext().getApplicationContext(), "thinkup_splash_landscape", "layout");
                }
                View viewInflate = LayoutInflater.from(getContext()).inflate(iO, (ViewGroup) null);
                addView(viewInflate);
                this.oo0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_image_bg", "id"));
                this.ooo = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_image", "id"));
                this.oom = (RelativeLayout) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_topcontroller", "id"));
                this.oon = (ImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_link", "id"));
                this.om0 = (FeedBackButton) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_feedback", "id"));
                this.o = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_skip", "id"));
                this.omo = (RelativeLayout) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_landscape_foreground", "id"));
                this.omm = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_icon", "id"));
                this.omn = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_title", "id"));
                this.on0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_iv_foregroundimage", "id"));
                this.ono = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_adrect", "id"));
                this.m = (RelativeLayout) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_layout_appinfo", "id"));
                this.n = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_appinfo", "id"));
                this.o0 = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_privacy", "id"));
                this.oo = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_permission", "id"));
                this.om = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_app_desc", "id"));
                this.on = (MBSplashClickView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_click", "id"));
                this.onm = (TextView) viewInflate.findViewById(mn.o(getContext().getApplicationContext(), "thinkup_splash_tv_adcircle", "id"));
                int iO2 = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip", "string");
                int iO3 = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip_not", "string");
                int iO4 = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip_s", "string");
                int iO5 = mn.o(getContext().getApplicationContext(), "thinkup_splash_count_time_can_skip_action", "string");
                this.mno = getContext().getResources().getString(iO2);
                this.mnm = getContext().getResources().getString(iO3);
                this.mn0 = getContext().getResources().getString(iO4);
                this.mnn = getContext().getResources().getString(iO5);
                this.moo = oom.m(getContext(), 9.0f);
            } catch (Throwable th) {
                th.getMessage();
            }
            try {
                this.mm0 = getContext().getResources().getConfiguration().locale.getLanguage().contains(com.thinkup.expressad.video.dynview.o.o.mno);
            } catch (Throwable th2) {
                th2.getMessage();
            }
            o0 o0Var = this.o00;
            if (o0Var != null) {
                o0Var.n0(this.mmm);
            }
            if (com.thinkup.expressad.foundation.om.m.o().m()) {
                com.thinkup.expressad.foundation.om.m.o().o(this.mmm, new AnonymousClass6());
                com.thinkup.expressad.foundation.om.m.o().o(this.mmm, this.om0);
                com.thinkup.expressad.foundation.om.m.o().o(this.mmm, this.o00);
            } else {
                FeedBackButton feedBackButton = this.om0;
                if (feedBackButton != null) {
                    feedBackButton.setVisibility(8);
                }
            }
            if (!TextUtils.isEmpty(this.o00.onoo())) {
                com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(this.o00.onoo(), new AnonymousClass1());
            } else {
                this.ooo.setVisibility(4);
            }
            on();
            o();
            if (this.m0m == 1 || this.mo == 1) {
                this.on.setVisibility(8);
            } else {
                this.on.initView(this.o00.nomm);
            }
            if (this.m0o == 1) {
                setOnClickListener(new AnonymousClass3());
            } else {
                this.on.setOnClickListener(new AnonymousClass4());
            }
            this.o.setOnClickListener(new AnonymousClass5());
            m();
            updateCountDown(this.onn);
            return;
        }
        throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
    }

    private void o(boolean z) {
        if (this.nn.getSplashJSBridgeImpl() == null || this.nn.getSplashJSBridgeImpl().getSplashBridgeListener() == null) {
            return;
        }
        this.nn.getSplashJSBridgeImpl().getSplashBridgeListener().o(z ? 2 : 1, this.m00);
    }

    public static /* synthetic */ void o(BaseTUSplashNativeView baseTUSplashNativeView, boolean z) {
        if (baseTUSplashNativeView.nn.getSplashJSBridgeImpl() == null || baseTUSplashNativeView.nn.getSplashJSBridgeImpl().getSplashBridgeListener() == null) {
            return;
        }
        baseTUSplashNativeView.nn.getSplashJSBridgeImpl().getSplashBridgeListener().o(z ? 2 : 1, baseTUSplashNativeView.m00);
    }

    public static /* synthetic */ void on(BaseTUSplashNativeView baseTUSplashNativeView) {
        if (!TextUtils.isEmpty(baseTUSplashNativeView.o00.ono0())) {
            com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).o(baseTUSplashNativeView.o00.ono0(), baseTUSplashNativeView.new AnonymousClass2());
        } else {
            baseTUSplashNativeView.omm.setVisibility(4);
        }
    }
}
