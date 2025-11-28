package com.thinkup.expressad.video.module;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.common.C;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.o0.oo;
import com.thinkup.expressad.foundation.on.o0.n;
import com.thinkup.expressad.shake.MBShakeView;
import com.thinkup.expressad.video.dynview.om.m0;
import com.thinkup.expressad.video.dynview.widget.TUBaitClickView;
import com.thinkup.expressad.video.dynview.widget.TULevelLayoutView;
import com.thinkup.expressad.video.module.o.o.mm;
import com.thinkup.expressad.video.signal.factory.m;
import com.thinkup.expressad.video.signal.om;
import com.thinkup.expressad.videocommon.view.RoundImageView;
import com.thinkup.expressad.videocommon.view.StarLevelView;
import com.thinkup.expressad.widget.FeedBackButton;
import com.thinkup.expressad.widget.o;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUNativeEndCardView extends TUBaseView implements om {
    private static final String nm = "thinkup_reward_endcard_native_hor";
    private static final String nn = "thinkup_reward_endcard_native_land";
    private static final String o00 = "thinkup_reward_endcard_native_half_portrait";
    private static final String o0o = "thinkup_reward_endcard_native_half_landscape";
    private FeedBackButton m00;
    private Runnable m0m;
    private RelativeLayout m0n;
    private Runnable m0o;
    private boolean mm0;
    private boolean mmm;
    private AlphaAnimation mmn;
    private boolean mmo;
    private int mn0;
    private int mnm;
    private int mnn;
    private int mno;
    private m mo0;
    private boolean mom;
    private int mon;
    private boolean moo;
    private boolean n00;
    private int n0m;
    private String n0n;
    private Bitmap n0o;
    private oo nm0;
    private com.thinkup.core.express.n.m nmm;
    private TUBaitClickView nmn;
    private MBShakeView nmo;
    private int nn0;
    private boolean nno;
    private View no0;
    private boolean nom;
    private String non;
    private TextView noo;
    private ViewGroup o0m;
    private ViewGroup o0n;
    private ImageView om0;
    private ImageView omm;
    private ImageView omn;
    private ImageView omo;
    private TextView on0;
    private TextView onm;
    private LinearLayout onn;
    private TextView ono;
    private RelativeLayout oo0;
    private ImageView oom;
    private ImageView oon;
    private RelativeLayout ooo;

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUNativeEndCardView.o(TUNativeEndCardView.this);
            if (TUNativeEndCardView.this.no0 != null) {
                TUNativeEndCardView.this.no0.setVisibility(0);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$11 */
    public class AnonymousClass11 implements n {
        public AnonymousClass11() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            try {
                if (TUNativeEndCardView.this.oon != null) {
                    TUNativeEndCardView tUNativeEndCardView = TUNativeEndCardView.this;
                    if (tUNativeEndCardView.mo) {
                        tUNativeEndCardView.oon.setBackgroundDrawable(null);
                    }
                    TUNativeEndCardView.this.oon.setImageBitmap(bitmap);
                }
                TUNativeEndCardView.o(TUNativeEndCardView.this, bitmap);
            } catch (Throwable unused) {
                if (TUNativeEndCardView.this.oom != null) {
                    TUNativeEndCardView.this.oom.setVisibility(4);
                }
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$12 */
    public class AnonymousClass12 implements n {
        public AnonymousClass12() {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled() || bitmap.isRecycled()) {
                return;
            }
            try {
                int iM = oom.m(TUNativeEndCardView.this.o, 12.0f);
                TUNativeEndCardView.this.omo.getLayoutParams().height = iM;
                TUNativeEndCardView.this.omo.getLayoutParams().width = (int) (iM * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()));
                TUNativeEndCardView.this.omo.setImageBitmap(bitmap);
                TUNativeEndCardView.this.omo.setBackgroundColor(1426063360);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$13 */
    public class AnonymousClass13 implements Runnable {
        final /* synthetic */ Bitmap o;

        /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$13$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUNativeEndCardView tUNativeEndCardView = TUNativeEndCardView.this;
                if (tUNativeEndCardView.mo) {
                    tUNativeEndCardView.oom.setBackgroundDrawable(null);
                }
                TUNativeEndCardView.this.oom.setImageBitmap(TUNativeEndCardView.this.n0o);
            }
        }

        public AnonymousClass13(Bitmap bitmap) {
            this.o = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUNativeEndCardView tUNativeEndCardView = TUNativeEndCardView.this;
            tUNativeEndCardView.n0o = tUNativeEndCardView.blurBitmap(this.o);
            if (TUNativeEndCardView.this.n0o == null || TUNativeEndCardView.this.n0o.isRecycled() || TUNativeEndCardView.this.oom == null) {
                return;
            }
            TUNativeEndCardView.this.oom.post(new Runnable() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.13.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUNativeEndCardView tUNativeEndCardView2 = TUNativeEndCardView.this;
                    if (tUNativeEndCardView2.mo) {
                        tUNativeEndCardView2.oom.setBackgroundDrawable(null);
                    }
                    TUNativeEndCardView.this.oom.setImageBitmap(TUNativeEndCardView.this.n0o);
                }
            });
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$14 */
    public class AnonymousClass14 implements View.OnClickListener {
        public AnonymousClass14() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TUNativeEndCardView.this.oo.o(104, "");
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$15 */
    public class AnonymousClass15 implements View.OnClickListener {
        public AnonymousClass15() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            if (TUNativeEndCardView.this.moo) {
                TUNativeEndCardView.o(TUNativeEndCardView.this, 1);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$16 */
    public class AnonymousClass16 extends o {
        public AnonymousClass16() {
        }

        @Override // com.thinkup.expressad.widget.o
        public final void o(View view) throws JSONException {
            TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$17 */
    public class AnonymousClass17 extends o {
        public AnonymousClass17() {
        }

        @Override // com.thinkup.expressad.widget.o
        public final void o(View view) throws JSONException {
            TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$2 */
    public class AnonymousClass2 extends o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.expressad.widget.o
        public final void o(View view) throws JSONException {
            TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0 o0Var = TUNativeEndCardView.this.m;
            if (o0Var != null && !o0Var.mm() && TUNativeEndCardView.this.m.oo() != 2) {
                TUNativeEndCardView.this.m0n.setPadding(TUNativeEndCardView.this.mn0, TUNativeEndCardView.this.mnm, TUNativeEndCardView.this.mno, TUNativeEndCardView.this.mnn);
                TUNativeEndCardView.this.m0n.startAnimation(TUNativeEndCardView.this.mmn);
            }
            TUNativeEndCardView.this.m0n.setVisibility(0);
            if (TUNativeEndCardView.this.no0.getVisibility() != 0 && TUNativeEndCardView.this.mom) {
                TUNativeEndCardView.this.no0.setVisibility(0);
            }
            TUNativeEndCardView.o0m(TUNativeEndCardView.this);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$4 */
    public class AnonymousClass4 implements com.thinkup.expressad.foundation.om.o {
        public AnonymousClass4() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void m() {
            TUNativeEndCardView.this.mmm = false;
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void n() {
            TUNativeEndCardView.this.mmm = false;
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void o() {
            TUNativeEndCardView.this.mmm = true;
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$6 */
    public class AnonymousClass6 extends com.thinkup.core.express.n.m {
        public AnonymousClass6(int i, int i2) {
            super(i, i2);
        }

        @Override // com.thinkup.core.express.n.m
        public final void o() throws JSONException {
            if (!TUNativeEndCardView.this.mmm && TUNativeEndCardView.this.mmo && TUNativeEndCardView.this.isShown()) {
                TUNativeEndCardView tUNativeEndCardView = TUNativeEndCardView.this;
                tUNativeEndCardView.on = 0.0f;
                tUNativeEndCardView.m0 = 0.0f;
                TUNativeEndCardView.o(tUNativeEndCardView, 4);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$7 */
    public class AnonymousClass7 implements View.OnAttachStateChangeListener {
        public AnonymousClass7() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NonNull View view) {
            if (TUNativeEndCardView.this.nmm != null) {
                TUNativeEndCardView.this.nno = true;
                TUNativeEndCardView.this.o();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NonNull View view) {
            TUNativeEndCardView.this.m();
            TUNativeEndCardView.this.nmm = null;
            TUNativeEndCardView.this.nno = false;
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$8 */
    public class AnonymousClass8 implements View.OnClickListener {
        public AnonymousClass8() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$9 */
    public class AnonymousClass9 implements Runnable {
        public AnonymousClass9() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            TUNativeEndCardView.o(TUNativeEndCardView.this, 2);
        }
    }

    public TUNativeEndCardView(Context context) {
        super(context);
        this.moo = false;
        this.mom = false;
        this.mon = 0;
        this.mm0 = false;
        this.mmo = false;
        this.mmm = false;
        this.n00 = false;
        this.n0m = 1;
        this.nn0 = 1;
        this.nno = false;
    }

    private static void nn() {
    }

    public static /* synthetic */ void o0m(TUNativeEndCardView tUNativeEndCardView) {
        if (!com.thinkup.expressad.foundation.om.m.o().m()) {
            FeedBackButton feedBackButton = tUNativeEndCardView.m00;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        tUNativeEndCardView.m.n0(tUNativeEndCardView.non);
        com.thinkup.expressad.foundation.om.m.o().o(tUNativeEndCardView.non + "_2", tUNativeEndCardView.new AnonymousClass4());
        com.thinkup.expressad.foundation.om.m.o().o(tUNativeEndCardView.non + "_2", tUNativeEndCardView.m);
        com.thinkup.expressad.foundation.om.m.o().n(tUNativeEndCardView.non + "_1");
        com.thinkup.expressad.foundation.om.m.o().o(tUNativeEndCardView.non + "_2", tUNativeEndCardView.m00);
        if (tUNativeEndCardView.m00 != null) {
            com.thinkup.expressad.foundation.om.m.o().o(tUNativeEndCardView.non + "_2", tUNativeEndCardView.m00);
        }
    }

    @TargetApi(17)
    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
            RenderScript renderScriptCreate = RenderScript.create(this.o.getApplicationContext());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(25.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            renderScriptCreate.destroy();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean canBackPress() {
        View view = this.no0;
        return view != null && view.getVisibility() == 0;
    }

    public void clearMoreOfferBitmap() {
        oo ooVar;
        ArrayList<o0> arrayList;
        o0 o0Var = this.m;
        if (o0Var == null || !o0Var.mm() || (ooVar = this.nm0) == null || (arrayList = ooVar.moo) == null || arrayList.size() <= 0) {
            return;
        }
        Iterator<o0> it = this.nm0.moo.iterator();
        while (it.hasNext()) {
            o0 next = it.next();
            if (!TextUtils.isEmpty(next.ono0())) {
                com.thinkup.expressad.foundation.on.o0.m.o(o0n.m().on()).n(next.ono0());
            }
        }
    }

    public boolean ctaViewCanGet(View view, boolean z) {
        try {
            View viewFindViewById = view.findViewById(filterFindViewId(z, "thinkup_tv_cta"));
            if (viewFindViewById instanceof TextView) {
                this.noo = (TextView) viewFindViewById;
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
        return this.noo != null;
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void init(Context context) {
    }

    public boolean isDyXmlSuccess() {
        return this.n00;
    }

    public void notifyShowListener() {
        this.oo.o(110, "");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int i;
        int i2;
        int i3;
        TUBaitClickView tUBaitClickView;
        super.onAttachedToWindow();
        if (this.m0o == null) {
            this.m0o = new Runnable() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TUNativeEndCardView.o(TUNativeEndCardView.this);
                    if (TUNativeEndCardView.this.no0 != null) {
                        TUNativeEndCardView.this.no0.setVisibility(0);
                    }
                }
            };
        }
        Runnable runnable = this.m0o;
        if (runnable != null) {
            postDelayed(runnable, this.mon * 1000);
            if (!this.mmo) {
                this.mmo = true;
            }
            try {
                o0 o0Var = this.m;
                if (o0Var != null && o0Var.mm()) {
                    String strMo0 = this.m.mo0();
                    if (TextUtils.isEmpty(strMo0)) {
                        strMo0 = this.m.mmn();
                    }
                    String strO = omm.o(strMo0, "alac");
                    if (!TextUtils.isEmpty(strO) && strO.equals("1")) {
                        postDelayed(new AnonymousClass9(), 1000L);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        try {
            o0 o0Var2 = this.m;
            if (o0Var2 != null && o0Var2.mm()) {
                String strMo02 = this.m.mo0();
                if (TextUtils.isEmpty(strMo02)) {
                    strMo02 = this.m.mmn();
                }
                String strO2 = omm.o(strMo02, "bait_click");
                try {
                    i3 = Integer.parseInt(strO2);
                } catch (Throwable th2) {
                    th2.getMessage();
                    i3 = 1;
                }
                if (!TextUtils.isEmpty(strO2) && i3 != 0 && (tUBaitClickView = this.nmn) != null) {
                    tUBaitClickView.setVisibility(0);
                    this.nmn.init(C.ENCODING_PCM_24BIT_BIG_ENDIAN, i3);
                    if (this.m.o0n() == 1302) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setColor(C.ENCODING_PCM_24BIT_BIG_ENDIAN);
                        gradientDrawable.setStroke(0, SupportMenu.CATEGORY_MASK);
                        gradientDrawable.setCornerRadius(25.0f);
                        this.nmn.setBackground(gradientDrawable);
                    }
                    this.nmn.startAnimation();
                    this.nmn.setOnClickListener(new AnonymousClass8());
                }
            }
        } catch (Throwable th3) {
            th3.getMessage();
        }
        try {
            o0 o0Var3 = this.m;
            if (o0Var3 != null && o0Var3.mm()) {
                String strMo03 = this.m.mo0();
                if (TextUtils.isEmpty(strMo03)) {
                    strMo03 = this.m.mmn();
                }
                String strO3 = omm.o(strMo03, "shake_strength");
                String strO4 = omm.o(strMo03, "shake_time");
                if (!TextUtils.isEmpty("1") && this.nmo == null) {
                    TUBaitClickView tUBaitClickView2 = this.nmn;
                    if (tUBaitClickView2 != null) {
                        tUBaitClickView2.setVisibility(8);
                    }
                    MBShakeView mBShakeView = new MBShakeView(getContext());
                    this.nmo = mBShakeView;
                    mBShakeView.initView(this.m.nomm, true);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    if (isLandscape()) {
                        layoutParams.addRule(13);
                    } else {
                        layoutParams.addRule(2, filterFindViewId(this.n00, "thinkup_iv_logo"));
                        layoutParams.addRule(14);
                        this.nmo.setPadding(0, 0, 0, oom.m(getContext(), 20.0f));
                    }
                    this.nmo.setLayoutParams(layoutParams);
                    RelativeLayout relativeLayout = this.oo0;
                    if (relativeLayout != null && relativeLayout.isShown()) {
                        if (this.noo != null) {
                            this.oo0.addView(this.nmo);
                        }
                        this.noo.setVisibility(4);
                        this.nmo.setOnClickListener(new AnonymousClass5());
                        int i4 = 10;
                        if (!TextUtils.isEmpty(strO3) && (i2 = Integer.parseInt(strO3)) >= 0) {
                            i4 = i2;
                        }
                        int i5 = 5000;
                        if (!TextUtils.isEmpty(strO4) && (i = Integer.parseInt(strO4)) > 0) {
                            i5 = i * 1000;
                        }
                        this.nmm = new AnonymousClass6(i4, i5);
                        this.nmo.addOnAttachStateChangeListener(new AnonymousClass7());
                    }
                }
            }
        } catch (Throwable th4) {
            th4.getMessage();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.m0o;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.m0m;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        if (this.nmm != null) {
            com.thinkup.core.express.n.o.o().m(this.nmm);
            this.nmm = null;
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        o0 o0Var = this.m;
        if (o0Var == null || !o0Var.mm()) {
            RelativeLayout relativeLayout = this.m0n;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            this.o0 = configuration.orientation;
            if (this.o0 == 2) {
                removeView(this.o0m);
                o(this.o0n);
            } else {
                removeView(this.o0n);
                o(this.o0m);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (!z) {
            m();
        } else {
            if (!this.nno || this.nmo == null || this.nmm == null) {
                return;
            }
            o();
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
            m();
        } else {
            if (!this.nno || this.nmm == null) {
                return;
            }
            o();
        }
    }

    @Override // com.thinkup.expressad.video.signal.om
    public void preLoadData(m mVar) {
        this.mo0 = mVar;
        try {
            if (this.m == null || !this.om) {
                return;
            }
            com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(this.m.onoo(), new AnonymousClass11());
            com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(this.m.ono0(), new mm(this.om0, oom.m(o0n.m().on(), 8.0f)));
            this.on0.setText(this.m.on0m());
            TextView textView = this.noo;
            if (textView != null) {
                textView.setText(this.m.nomm);
            }
            TextView textView2 = this.ono;
            if (textView2 != null) {
                textView2.setText(this.m.on0n());
            }
            TextView textView3 = this.onm;
            if (textView3 != null) {
                textView3.setText(this.m.omnn() + ")");
            }
            this.onn.removeAllViews();
            double dOmnm = this.m.omnm();
            if (dOmnm <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                dOmnm = 5.0d;
            }
            LinearLayout linearLayout = this.onn;
            if (linearLayout instanceof StarLevelView) {
                ((StarLevelView) linearLayout).initScore(dOmnm);
            }
            LinearLayout linearLayout2 = this.onn;
            if (linearLayout2 instanceof TULevelLayoutView) {
                ((TULevelLayoutView) linearLayout2).setRatingAndUser(dOmnm, this.m.omnn());
            }
            if (!TextUtils.isEmpty(this.m.mo0()) && this.m.mo0().contains("alecfc=1")) {
                this.moo = true;
            }
            com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(TextUtils.isEmpty(this.m.ooom()) ? com.thinkup.expressad.m.nmo : this.m.ooom(), new AnonymousClass12());
            oom.o(this.omm, this.m, this.o, true);
            if (this.mom) {
                return;
            }
            this.no0.setVisibility(8);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void release() {
        try {
            removeAllViews();
            AlphaAnimation alphaAnimation = this.mmn;
            if (alphaAnimation != null) {
                alphaAnimation.cancel();
            }
            this.m0o = null;
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void setCloseBtnDelay(int i) {
        this.mon = i;
    }

    public void setLayout() {
        if (!this.mo) {
            om();
            return;
        }
        new com.thinkup.expressad.video.dynview.mm.n();
        com.thinkup.expressad.video.dynview.n nVarO = com.thinkup.expressad.video.dynview.mm.n.o(getContext(), this.m, this.mm, "en_");
        this.n0m = nVarO.no();
        com.thinkup.expressad.video.dynview.m.o();
        com.thinkup.expressad.video.dynview.m.o(nVarO, new AnonymousClass10());
    }

    public void setMoreOfferCampaignUnit(oo ooVar) {
        ArrayList<o0> arrayList;
        MBShakeView mBShakeView;
        o0 o0Var = this.m;
        if (o0Var == null || !o0Var.mm()) {
            return;
        }
        this.nm0 = ooVar;
        if (ooVar == null || (arrayList = ooVar.moo) == null || arrayList.size() <= 5 || (mBShakeView = this.nmo) == null) {
            return;
        }
        mBShakeView.setPadding(0, 0, 0, oom.m(getContext(), 5.0f));
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        this.mn0 = i;
        this.mno = i2;
        this.mnm = i3;
        this.mnn = i4;
        mm();
    }

    public void setOnPause() {
        this.mmo = false;
    }

    public void setOnResume() {
        this.mmo = true;
    }

    public void setUnitId(String str) {
        this.non = str;
    }

    private void m0() throws Resources.NotFoundException {
        com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(this.m.onoo(), new AnonymousClass11());
        com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(this.m.ono0(), new mm(this.om0, oom.m(o0n.m().on(), 8.0f)));
        this.on0.setText(this.m.on0m());
        TextView textView = this.noo;
        if (textView != null) {
            textView.setText(this.m.nomm);
        }
        TextView textView2 = this.ono;
        if (textView2 != null) {
            textView2.setText(this.m.on0n());
        }
        TextView textView3 = this.onm;
        if (textView3 != null) {
            textView3.setText(this.m.omnn() + ")");
        }
        this.onn.removeAllViews();
        double dOmnm = this.m.omnm();
        if (dOmnm <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            dOmnm = 5.0d;
        }
        LinearLayout linearLayout = this.onn;
        if (linearLayout instanceof StarLevelView) {
            ((StarLevelView) linearLayout).initScore(dOmnm);
        }
        LinearLayout linearLayout2 = this.onn;
        if (linearLayout2 instanceof TULevelLayoutView) {
            ((TULevelLayoutView) linearLayout2).setRatingAndUser(dOmnm, this.m.omnn());
        }
        if (!TextUtils.isEmpty(this.m.mo0()) && this.m.mo0().contains("alecfc=1")) {
            this.moo = true;
        }
        com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(TextUtils.isEmpty(this.m.ooom()) ? com.thinkup.expressad.m.nmo : this.m.ooom(), new AnonymousClass12());
        oom.o(this.omm, this.m, this.o, true);
        if (this.mom) {
            return;
        }
        this.no0.setVisibility(8);
    }

    private void mm() {
        RelativeLayout relativeLayout;
        if (!this.om || (relativeLayout = this.m0n) == null) {
            return;
        }
        relativeLayout.postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                o0 o0Var = TUNativeEndCardView.this.m;
                if (o0Var != null && !o0Var.mm() && TUNativeEndCardView.this.m.oo() != 2) {
                    TUNativeEndCardView.this.m0n.setPadding(TUNativeEndCardView.this.mn0, TUNativeEndCardView.this.mnm, TUNativeEndCardView.this.mno, TUNativeEndCardView.this.mnn);
                    TUNativeEndCardView.this.m0n.startAnimation(TUNativeEndCardView.this.mmn);
                }
                TUNativeEndCardView.this.m0n.setVisibility(0);
                if (TUNativeEndCardView.this.no0.getVisibility() != 0 && TUNativeEndCardView.this.mom) {
                    TUNativeEndCardView.this.no0.setVisibility(0);
                }
                TUNativeEndCardView.o0m(TUNativeEndCardView.this);
            }
        }, 200L);
    }

    private void mn() {
        if (!com.thinkup.expressad.foundation.om.m.o().m()) {
            FeedBackButton feedBackButton = this.m00;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        this.m.n0(this.non);
        com.thinkup.expressad.foundation.om.m.o().o(this.non + "_2", new AnonymousClass4());
        com.thinkup.expressad.foundation.om.m.o().o(this.non + "_2", this.m);
        com.thinkup.expressad.foundation.om.m.o().n(this.non + "_1");
        com.thinkup.expressad.foundation.om.m.o().o(this.non + "_2", this.m00);
        if (this.m00 != null) {
            com.thinkup.expressad.foundation.om.m.o().o(this.non + "_2", this.m00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int mo() {
        /*
            r6 = this;
            int r0 = r6.nn0
            java.lang.String r1 = "thinkup_reward_endcard_native_land"
            java.lang.String r2 = "thinkup_reward_endcard_native_half_landscape"
            java.lang.String r3 = "thinkup_reward_endcard_native_hor"
            java.lang.String r4 = "thinkup_reward_endcard_native_half_portrait"
            if (r0 != 0) goto L1e
            boolean r0 = r6.nom
            if (r0 == 0) goto L11
            r3 = r4
        L11:
            boolean r0 = r6.isLandscape()
            if (r0 == 0) goto L31
            boolean r0 = r6.nom
            if (r0 == 0) goto L1c
        L1b:
            r1 = r2
        L1c:
            r3 = r1
            goto L31
        L1e:
            r5 = 1
            if (r0 != r5) goto L27
            boolean r5 = r6.nom
            if (r5 == 0) goto L29
            r3 = r4
            goto L29
        L27:
            java.lang.String r3 = ""
        L29:
            r4 = 2
            if (r0 != r4) goto L31
            boolean r0 = r6.nom
            if (r0 == 0) goto L1c
            goto L1b
        L31:
            int r0 = r6.findLayout(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUNativeEndCardView.mo():int");
    }

    private void n0() {
        int i;
        int i2;
        try {
            o0 o0Var = this.m;
            if (o0Var != null && o0Var.mm()) {
                String strMo0 = this.m.mo0();
                if (TextUtils.isEmpty(strMo0)) {
                    strMo0 = this.m.mmn();
                }
                String strO = omm.o(strMo0, "shake_strength");
                String strO2 = omm.o(strMo0, "shake_time");
                if (!TextUtils.isEmpty("1") && this.nmo == null) {
                    TUBaitClickView tUBaitClickView = this.nmn;
                    if (tUBaitClickView != null) {
                        tUBaitClickView.setVisibility(8);
                    }
                    MBShakeView mBShakeView = new MBShakeView(getContext());
                    this.nmo = mBShakeView;
                    mBShakeView.initView(this.m.nomm, true);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    if (isLandscape()) {
                        layoutParams.addRule(13);
                    } else {
                        layoutParams.addRule(2, filterFindViewId(this.n00, "thinkup_iv_logo"));
                        layoutParams.addRule(14);
                        this.nmo.setPadding(0, 0, 0, oom.m(getContext(), 20.0f));
                    }
                    this.nmo.setLayoutParams(layoutParams);
                    RelativeLayout relativeLayout = this.oo0;
                    if (relativeLayout != null && relativeLayout.isShown()) {
                        if (this.noo != null) {
                            this.oo0.addView(this.nmo);
                        }
                        this.noo.setVisibility(4);
                        this.nmo.setOnClickListener(new AnonymousClass5());
                        int i3 = 10;
                        if (!TextUtils.isEmpty(strO) && (i2 = Integer.parseInt(strO)) >= 0) {
                            i3 = i2;
                        }
                        int i4 = 5000;
                        if (!TextUtils.isEmpty(strO2) && (i = Integer.parseInt(strO2)) > 0) {
                            i4 = i * 1000;
                        }
                        this.nmm = new AnonymousClass6(i3, i4);
                        this.nmo.addOnAttachStateChangeListener(new AnonymousClass7());
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void nm() {
        try {
            o0 o0Var = this.m;
            if (o0Var != null && o0Var.mm()) {
                String strMo0 = this.m.mo0();
                if (TextUtils.isEmpty(strMo0)) {
                    strMo0 = this.m.mmn();
                }
                String strO = omm.o(strMo0, "alac");
                if (TextUtils.isEmpty(strO) || !strO.equals("1")) {
                    return;
                }
                postDelayed(new AnonymousClass9(), 1000L);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void no() {
        int i;
        TUBaitClickView tUBaitClickView;
        try {
            o0 o0Var = this.m;
            if (o0Var != null && o0Var.mm()) {
                String strMo0 = this.m.mo0();
                if (TextUtils.isEmpty(strMo0)) {
                    strMo0 = this.m.mmn();
                }
                String strO = omm.o(strMo0, "bait_click");
                try {
                    i = Integer.parseInt(strO);
                } catch (Throwable th) {
                    th.getMessage();
                    i = 1;
                }
                if (TextUtils.isEmpty(strO) || i == 0 || (tUBaitClickView = this.nmn) == null) {
                    return;
                }
                tUBaitClickView.setVisibility(0);
                this.nmn.init(C.ENCODING_PCM_24BIT_BIG_ENDIAN, i);
                if (this.m.o0n() == 1302) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(C.ENCODING_PCM_24BIT_BIG_ENDIAN);
                    gradientDrawable.setStroke(0, SupportMenu.CATEGORY_MASK);
                    gradientDrawable.setCornerRadius(25.0f);
                    this.nmn.setBackground(gradientDrawable);
                }
                this.nmn.startAnimation();
                this.nmn.setOnClickListener(new AnonymousClass8());
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public static /* synthetic */ boolean o(TUNativeEndCardView tUNativeEndCardView) {
        tUNativeEndCardView.mom = true;
        return true;
    }

    public void om() {
        int iMo = mo();
        if (iMo > 0) {
            this.om = m(iMo);
            on();
        }
    }

    public void on() {
        com.thinkup.expressad.video.module.o.o oVar;
        n();
        if (!this.om && (oVar = this.oo) != null) {
            oVar.o(104, "");
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.mmn = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    private void oo() {
        new com.thinkup.expressad.video.dynview.mm.n();
        com.thinkup.expressad.video.dynview.n nVarO = com.thinkup.expressad.video.dynview.mm.n.o(getContext(), this.m, this.mm, "en_");
        this.n0m = nVarO.no();
        com.thinkup.expressad.video.dynview.m.o();
        com.thinkup.expressad.video.dynview.m.o(nVarO, new AnonymousClass10());
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public final void n() {
        View view = this.no0;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.14
                public AnonymousClass14() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TUNativeEndCardView.this.oo.o(104, "");
                }
            });
        }
        if (this.om) {
            this.oo0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.15
                public AnonymousClass15() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws JSONException {
                    if (TUNativeEndCardView.this.moo) {
                        TUNativeEndCardView.o(TUNativeEndCardView.this, 1);
                    }
                }
            });
            TextView textView = this.noo;
            if (textView != null) {
                textView.setOnClickListener(new o() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.16
                    public AnonymousClass16() {
                    }

                    @Override // com.thinkup.expressad.widget.o
                    public final void o(View view2) throws JSONException {
                        TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
                    }
                });
            }
            this.om0.setOnClickListener(new o() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.17
                public AnonymousClass17() {
                }

                @Override // com.thinkup.expressad.widget.o
                public final void o(View view2) throws JSONException {
                    TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
                }
            });
            this.oon.setOnClickListener(new o() { // from class: com.thinkup.expressad.video.module.TUNativeEndCardView.2
                public AnonymousClass2() {
                }

                @Override // com.thinkup.expressad.widget.o
                public final void o(View view2) throws JSONException {
                    TUNativeEndCardView.o(TUNativeEndCardView.this, 0);
                }
            });
        }
    }

    private boolean m(int i) {
        if (isLandscape()) {
            ViewGroup viewGroup = (ViewGroup) this.n.inflate(i, (ViewGroup) null);
            this.o0n = viewGroup;
            addView(viewGroup);
            return m(this.o0n);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.n.inflate(i, (ViewGroup) null);
        this.o0m = viewGroup2;
        addView(viewGroup2);
        return m(this.o0m);
    }

    private void o(Bitmap bitmap) {
        try {
            com.thinkup.expressad.foundation.on.mo.o.m().execute(new AnonymousClass13(bitmap));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUNativeEndCardView$10 */
    public class AnonymousClass10 implements m0 {
        public AnonymousClass10() {
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.o oVar) {
            TUNativeEndCardView.this.addView(oVar.o());
            TUNativeEndCardView.this.n00 = oVar.n();
            if (TUNativeEndCardView.this.ctaViewCanGet(oVar.o(), TUNativeEndCardView.this.n00)) {
                TUNativeEndCardView tUNativeEndCardView = TUNativeEndCardView.this;
                tUNativeEndCardView.om = tUNativeEndCardView.m(oVar.o());
                TUNativeEndCardView.this.on();
            } else {
                TUNativeEndCardView.this.n00 = false;
                TUNativeEndCardView tUNativeEndCardView2 = TUNativeEndCardView.this;
                tUNativeEndCardView2.mo = false;
                tUNativeEndCardView2.om();
            }
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.n.m mVar) {
            mVar.m();
        }
    }

    private void o(View view) {
        if (view == null) {
            setLayout();
            preLoadData(this.mo0);
        } else {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            addView(view);
            m(view);
            n();
        }
        mm();
    }

    public boolean m(View view) {
        try {
            this.oo0 = (RelativeLayout) view.findViewById(filterFindViewId(this.n00, "thinkup_native_ec_layout"));
            this.ooo = (RelativeLayout) view.findViewById(filterFindViewId(this.n00, "thinkup_native_ec_layer_layout"));
            this.oon = (ImageView) view.findViewById(filterFindViewId(this.n00, "thinkup_iv_adbanner"));
            this.om0 = (ImageView) view.findViewById(filterFindViewId(this.n00, "thinkup_iv_icon"));
            this.omo = (ImageView) view.findViewById(filterFindViewId(this.n00, "thinkup_iv_flag"));
            this.omn = (ImageView) view.findViewById(filterFindViewId(this.n00, "thinkup_iv_logo"));
            this.omm = (ImageView) view.findViewById(filterFindViewId(this.n00, "thinkup_iv_link"));
            this.on0 = (TextView) view.findViewById(filterFindViewId(this.n00, "thinkup_tv_apptitle"));
            this.onn = (LinearLayout) view.findViewById(filterFindViewId(this.n00, "thinkup_sv_starlevel"));
            this.no0 = view.findViewById(filterFindViewId(this.n00, "thinkup_iv_close"));
            View viewFindViewById = view.findViewById(filterFindViewId(this.n00, "thinkup_tv_cta"));
            if (viewFindViewById != null && (viewFindViewById instanceof TextView)) {
                this.noo = (TextView) viewFindViewById;
            }
            this.m00 = (FeedBackButton) view.findViewById(filterFindViewId(this.n00, "thinkup_native_endcard_feed_btn"));
            this.m0n = (RelativeLayout) view.findViewById(filterFindViewId(this.n00, "thinkup_native_ec_controller"));
            this.oom = (ImageView) view.findViewById(filterFindViewId(this.n00, "thinkup_iv_adbanner_bg"));
            this.nmn = (TUBaitClickView) findViewById(filterFindViewId(this.n00, "thinkup_animation_click_view"));
            this.ono = (TextView) view.findViewById(filterFindViewId(this.n00, "thinkup_tv_appdesc"));
            if (!this.mo) {
                this.ono = (TextView) view.findViewById(filterFindViewId(this.n00, "thinkup_tv_appdesc"));
                TextView textView = (TextView) view.findViewById(filterFindViewId(this.n00, "thinkup_tv_number"));
                this.onm = textView;
                return isNotNULL(this.oon, this.om0, this.on0, this.ono, textView, this.onn, this.no0, this.noo);
            }
            ImageView imageView = this.oon;
            if (imageView != null && (imageView instanceof RoundImageView)) {
                ((RoundImageView) imageView).setBorderRadius(10);
            }
            ImageView imageView2 = this.om0;
            if (imageView2 != null && (imageView2 instanceof RoundImageView)) {
                ((RoundImageView) imageView2).setBorderRadius(10);
            }
            return isNotNULL(this.oon, this.om0, this.on0, this.onn, this.no0);
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    private void n(int i) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, o(i));
                if (this.m.mn() == 5) {
                    jSONObject.put("camp_position", 0);
                }
            } catch (JSONException e) {
                e = e;
                jSONObject2 = jSONObject;
                e.printStackTrace();
                jSONObject = jSONObject2;
                this.oo.o(105, jSONObject);
            }
        } catch (JSONException e2) {
            e = e2;
        }
        this.oo.o(105, jSONObject);
    }

    public TUNativeEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.moo = false;
        this.mom = false;
        this.mon = 0;
        this.mm0 = false;
        this.mmo = false;
        this.mmm = false;
        this.n00 = false;
        this.n0m = 1;
        this.nn0 = 1;
        this.nno = false;
    }

    public final void o() {
        if (this.nmm != null) {
            com.thinkup.core.express.n.o.o().o(this.nmm);
        }
    }

    public static /* synthetic */ void o(TUNativeEndCardView tUNativeEndCardView, Bitmap bitmap) {
        try {
            com.thinkup.expressad.foundation.on.mo.o.m().execute(tUNativeEndCardView.new AnonymousClass13(bitmap));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static /* synthetic */ void o(TUNativeEndCardView tUNativeEndCardView, int i) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmoo, tUNativeEndCardView.o(i));
                if (tUNativeEndCardView.m.mn() == 5) {
                    jSONObject.put("camp_position", 0);
                }
            } catch (JSONException e) {
                e = e;
                jSONObject2 = jSONObject;
                e.printStackTrace();
                jSONObject = jSONObject2;
                tUNativeEndCardView.oo.o(105, jSONObject);
            }
        } catch (JSONException e2) {
            e = e2;
        }
        tUNativeEndCardView.oo.o(105, jSONObject);
    }

    public TUNativeEndCardView(Context context, AttributeSet attributeSet, boolean z, int i, boolean z2, int i2, int i3) {
        super(context, attributeSet, z, i, z2, i2, i3);
        this.moo = false;
        this.mom = false;
        this.mon = 0;
        this.mm0 = false;
        this.mmo = false;
        this.mmm = false;
        this.n00 = false;
        this.n0m = 1;
        this.nn0 = 1;
        this.nno = false;
    }

    public final void m() {
        if (this.nmm != null) {
            com.thinkup.core.express.n.o.o().m(this.nmm);
        }
    }
}
