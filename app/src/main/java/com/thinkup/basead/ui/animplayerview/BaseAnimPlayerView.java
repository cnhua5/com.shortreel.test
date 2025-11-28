package com.thinkup.basead.ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.ui.WrapRoundImageView;
import com.thinkup.basead.ui.animplayerview.BasePlayerView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.res.image.RecycleImageView;
import com.thinkup.core.common.res.m;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public abstract class BaseAnimPlayerView extends BasePlayerView {
    long m;
    private boolean m0;
    long n;
    protected final String o;
    protected List<Bitmap> o0;
    protected RecycleImageView om;
    private boolean omn;
    protected WrapRoundImageView on;
    protected String oo;

    /* renamed from: com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Handler handler;
            while (true) {
                BaseAnimPlayerView baseAnimPlayerView = BaseAnimPlayerView.this;
                if (!baseAnimPlayerView.o0m) {
                    return;
                }
                if (baseAnimPlayerView.oo0 || (handler = baseAnimPlayerView.oom) == null) {
                    try {
                        Thread.sleep(10L);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } else {
                    try {
                        handler.sendEmptyMessage(1);
                    } catch (Throwable unused) {
                    }
                    try {
                        Thread.sleep(200L);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
        }
    }

    public BaseAnimPlayerView(Context context) {
        super(context);
        this.o = getClass().getSimpleName();
        this.m = 0L;
        this.n = 0L;
        this.oo = "";
        this.m0 = false;
        this.omn = false;
        mo();
    }

    public static /* synthetic */ boolean m(BaseAnimPlayerView baseAnimPlayerView) {
        baseAnimPlayerView.m0 = false;
        return false;
    }

    private void mm() {
        if (this.ooo != null) {
            return;
        }
        this.o0m = true;
        Thread thread = new Thread(new AnonymousClass3());
        this.ooo = thread;
        thread.setName("thinkup_type_anim_player_progress");
        this.ooo.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mn() {
        this.o0m = false;
        this.ooo = null;
    }

    private void mo() {
        this.oom = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                BaseAnimPlayerView baseAnimPlayerView = BaseAnimPlayerView.this;
                if (baseAnimPlayerView.oon != null && baseAnimPlayerView.o0m) {
                    long jElapsedRealtime = baseAnimPlayerView.m + SystemClock.elapsedRealtime();
                    BaseAnimPlayerView baseAnimPlayerView2 = BaseAnimPlayerView.this;
                    baseAnimPlayerView.mm = jElapsedRealtime - baseAnimPlayerView2.n;
                    if (!baseAnimPlayerView2.o0n && !baseAnimPlayerView2.oo0) {
                        baseAnimPlayerView2.o0n = true;
                        BasePlayerView.o oVar = baseAnimPlayerView2.oon;
                        if (oVar != null) {
                            oVar.o();
                        }
                    }
                    BaseAnimPlayerView baseAnimPlayerView3 = BaseAnimPlayerView.this;
                    BasePlayerView.o oVar2 = baseAnimPlayerView3.oon;
                    if (oVar2 != null) {
                        oVar2.o(baseAnimPlayerView3.mm);
                    }
                    BaseAnimPlayerView baseAnimPlayerView4 = BaseAnimPlayerView.this;
                    if (!baseAnimPlayerView4.nm && baseAnimPlayerView4.mm >= baseAnimPlayerView4.mn) {
                        baseAnimPlayerView4.nm = true;
                        BasePlayerView.o oVar3 = baseAnimPlayerView4.oon;
                        if (oVar3 != null) {
                            oVar3.o(25);
                        }
                    } else if (!baseAnimPlayerView4.nn && baseAnimPlayerView4.mm >= baseAnimPlayerView4.n0) {
                        baseAnimPlayerView4.nn = true;
                        BasePlayerView.o oVar4 = baseAnimPlayerView4.oon;
                        if (oVar4 != null) {
                            oVar4.o(50);
                        }
                    } else if (!baseAnimPlayerView4.o00 && baseAnimPlayerView4.mm >= baseAnimPlayerView4.no) {
                        baseAnimPlayerView4.o00 = true;
                        BasePlayerView.o oVar5 = baseAnimPlayerView4.oon;
                        if (oVar5 != null) {
                            oVar5.o(75);
                        }
                    }
                    BaseAnimPlayerView baseAnimPlayerView5 = BaseAnimPlayerView.this;
                    if (baseAnimPlayerView5.oo0 || baseAnimPlayerView5.mm < baseAnimPlayerView5.mo) {
                        return;
                    }
                    baseAnimPlayerView5.mn();
                    BaseAnimPlayerView.m(BaseAnimPlayerView.this);
                    BaseAnimPlayerView baseAnimPlayerView6 = BaseAnimPlayerView.this;
                    baseAnimPlayerView6.oo0 = true;
                    BasePlayerView.o oVar6 = baseAnimPlayerView6.oon;
                    if (oVar6 != null) {
                        oVar6.n();
                    }
                    BaseAnimPlayerView.this.m0();
                }
            }
        };
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public long getCurrentPosition() {
        return this.mm;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public long getVideoLength() {
        return this.mo;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public boolean hasVideo() {
        return this.om0 != null;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void init(ooo oooVar, oom oomVar, boolean z, List<Bitmap> list, oo ooVar) {
        super.init(oooVar, oomVar, z, list, ooVar);
        this.o0 = list;
        this.oo = oooVar.on0();
        long jMax = Math.max(this.omo.nn.o00o(), oo());
        this.mo = jMax;
        this.mn = Math.round(jMax * 0.25f);
        this.n0 = Math.round(this.mo * 0.5f);
        this.no = Math.round(this.mo * 0.75f);
        BasePlayerView.o oVar = this.oon;
        if (oVar != null) {
            oVar.m(this.mo);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BasePlayerView.o oVar2 = BaseAnimPlayerView.this.oon;
                if (oVar2 != null) {
                    oVar2.m(1);
                }
            }
        });
        om();
        List<Bitmap> list2 = this.o0;
        (list2 == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(list2.size())).toString();
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public boolean isMute() {
        return this.o0o;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public boolean isPlaying() {
        return this.m0;
    }

    public abstract void m();

    public abstract void n();

    public abstract void o();

    public abstract void o0();

    public void om() {
        if (TextUtils.isEmpty(this.oo)) {
            o(on.o(on.n0, on.mnm));
        }
    }

    public final void on() {
        o(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release(5);
    }

    public int oo() {
        return 0;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void pause() {
        if (this.m0) {
            this.m += SystemClock.elapsedRealtime() - this.n;
        }
        this.m0 = false;
        mn();
        m();
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void release(int i) {
        mn();
        m0();
        Handler handler = this.oom;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        o0();
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void setListener(BasePlayerView.o oVar) {
        this.oon = oVar;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void setMute(boolean z) {
        this.o0o = z;
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void start() {
        if (this.omn) {
            return;
        }
        this.m0 = !this.oo0;
        this.n = SystemClock.elapsedRealtime();
        if (this.ooo == null) {
            this.o0m = true;
            Thread thread = new Thread(new AnonymousClass3());
            this.ooo = thread;
            thread.setName("thinkup_type_anim_player_progress");
            this.ooo.start();
        }
        if (this.m0) {
            o();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public void stop() {
        this.m0 = false;
        mn();
        n();
        m0();
    }

    public final void o(final int i, final int i2) {
        RecycleImageView recycleImageView = new RecycleImageView(getContext());
        this.om = recycleImageView;
        recycleImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.om, -1, -1);
        this.on = new WrapRoundImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.on.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(this.on, layoutParams);
        com.thinkup.core.common.res.m.o(getContext()).o(new com.thinkup.core.common.res.oo(1, this.oo), i, i2, new m.o() { // from class: com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView.4
            @Override // com.thinkup.core.common.res.m.o
            public final void onFail(String str, String str2) {
                BaseAnimPlayerView.this.o(on.o(on.n0, on.mnm));
            }

            @Override // com.thinkup.core.common.res.m.o
            public final void onSuccess(String str, Bitmap bitmap) {
                if (TextUtils.equals(str, BaseAnimPlayerView.this.oo)) {
                    BaseAnimPlayerView.this.on.setBitmapAndResize(bitmap, i, i2);
                    m0.o(BaseAnimPlayerView.this.getContext(), bitmap, new m0.o() { // from class: com.thinkup.basead.ui.animplayerview.BaseAnimPlayerView.4.1
                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o() {
                        }

                        @Override // com.thinkup.core.common.ooo.m0.o
                        public final void o(Bitmap bitmap2) {
                            BaseAnimPlayerView.this.om.setImageBitmap(bitmap2);
                        }
                    });
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.3f, 1.0f);
                    alphaAnimation.setFillAfter(true);
                    alphaAnimation.setDuration(100L);
                    BaseAnimPlayerView.this.on.startAnimation(alphaAnimation);
                    BaseAnimPlayerView.this.om.startAnimation(alphaAnimation);
                }
            }
        });
    }

    public BaseAnimPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = getClass().getSimpleName();
        this.m = 0L;
        this.n = 0L;
        this.oo = "";
        this.m0 = false;
        this.omn = false;
        mo();
    }

    @Override // com.thinkup.basead.ui.animplayerview.BasePlayerView
    public final void o(om omVar) {
        this.omn = true;
        super.o(omVar);
    }

    public BaseAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = getClass().getSimpleName();
        this.m = 0L;
        this.n = 0L;
        this.oo = "";
        this.m0 = false;
        this.omn = false;
        mo();
    }
}
