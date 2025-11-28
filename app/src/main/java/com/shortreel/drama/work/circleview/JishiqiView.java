package com.shortreel.drama.work.circleview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.InterfaceC2447OoooOOoooO;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.databinding.ReelactMoveableViewTimerBinding;
import com.shortreel.drama.work.circleview.JishiqiView;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;
import p220o0o0o0o0.O0OOoO0OOo;
import p234o0ooo0oo.InterfaceC6472oOooooOooo;
import p234o0ooo0oo.O0Oo0O0Oo0;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class JishiqiView extends ConstraintLayout implements InterfaceC1184oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š */
    public long f14515O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public long f14516O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public ReadTimerState f14517O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public int f14518O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public String f14519O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public InterfaceC6472oOooooOooo f14520O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean f14521O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public boolean f14522O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public long f14523O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean f14524O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş */
    public ReelactMoveableViewTimerBinding f14525oOOoooOOoo;

    /* renamed from: com.shortreel.drama.work.circleview.JishiqiView$oOOooşoOOooವş */
    public class oOOoooOOoo implements Callback {
        public oOOoooOOoo() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful() || response.body() == null) {
                return;
            }
            JishiqiView.this.f14517O0O0oO0O0o = (ReadTimerState) response.body();
            JishiqiView jishiqiView = JishiqiView.this;
            jishiqiView.m12697Oo0o0Oo0o0(jishiqiView.f14517O0O0oO0O0o.redpackId);
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.JishiqiView$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements Callback {
        public oOoOoOoO() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful() || response.body() == null) {
                return;
            }
            JishiqiView.this.f14517O0O0oO0O0o = (ReadTimerState) response.body();
            JishiqiView.this.m12688O0oo0O0oo0();
            if (JishiqiView.this.f14517O0O0oO0O0o.preload) {
                O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(2);
            }
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.JishiqiView$oOooOęoOooOၑę */
    public class C5496oOooOoOooO extends AnimatorListenerAdapter {
        public C5496oOooOoOooO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            JishiqiView.this.report("jishiqi", "roundComplete");
            JishiqiView.this.m12695Oo0OOOo0OO();
            if (JishiqiView.this.f14525oOOoooOOoo != null) {
                JishiqiView.this.f14525oOOoooOOoo.f14338oOoOoOoO.m5923O0oo0O0oo0();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
        }
    }

    /* renamed from: com.shortreel.drama.work.circleview.JishiqiView$oOoooĚoOoooюĚ */
    public class C5497oOooooOooo implements Callback {
        public C5497oOooooOooo() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            BaseLog.m12271oOooooOooo("fail = " + th.getMessage());
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response.body() == null || !response.isSuccessful()) {
                return;
            }
            JishiqiView.this.f14522O0o0OO0o0O = true;
            JishiqiView.this.f14517O0O0oO0O0o = (ReadTimerState) response.body();
            if (JishiqiView.this.f14520O0OooO0Ooo != null && JishiqiView.this.f14517O0O0oO0O0o.status == 0) {
                JishiqiView.this.f14520O0OooO0Ooo.mo12671oOooOoOooO(false);
            }
            JishiqiView.this.m12694Oo00oOo00o();
            if (JishiqiView.this.f14517O0O0oO0O0o.preload) {
                O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(2);
            }
        }
    }

    public JishiqiView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    private void m12684OoO0OoO0() {
        ReadTimerState readTimerState;
        int i;
        ReelactMoveableViewTimerBinding reelactMoveableViewTimerBinding = this.f14525oOOoooOOoo;
        if (reelactMoveableViewTimerBinding == null || (readTimerState = this.f14517O0O0oO0O0o) == null || (i = readTimerState.status) == 0 || !this.f14522O0o0OO0o0O || !this.f14521O0o00O0o00) {
            return;
        }
        if (i == 2 && readTimerState.ver == 2) {
            return;
        }
        reelactMoveableViewTimerBinding.f14340oOooooOooo.m5924O0oooO0ooo();
        this.f14525oOOoooOOoo.f14338oOoOoOoO.m5924O0oooO0ooo();
    }

    private float getProgress() {
        ReelactMoveableViewTimerBinding reelactMoveableViewTimerBinding = this.f14525oOOoooOOoo;
        if (reelactMoveableViewTimerBinding == null) {
            return 0.0f;
        }
        float progress = reelactMoveableViewTimerBinding.f14340oOooooOooo.getProgress();
        return progress == 0.0f ? MmKvManager.m12198oOOoooOOoo("key_timer_goldView_progress") : progress;
    }

    private long getProgressTime() {
        ReelactMoveableViewTimerBinding reelactMoveableViewTimerBinding = this.f14525oOOoooOOoo;
        if (reelactMoveableViewTimerBinding == null) {
            return 0L;
        }
        float progress = reelactMoveableViewTimerBinding.f14340oOooooOooo.getProgress();
        if (progress == 0.0f) {
            progress = MmKvManager.m12198oOOoooOOoo("key_timer_goldView_progress");
        }
        if (progress == 0.0f) {
            return 0L;
        }
        return ((long) progress) * MmKvManager.m12189O0O0oO0O0o("key_timer_last_duration");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ void m12686oOoOoOoO(View view) {
    }

    private void setGoldViewDuration(int i) {
        if (this.f14525oOOoooOOoo == null) {
            return;
        }
        long j = this.f14516O00ooO00oo;
        if (j == 0) {
            return;
        }
        float fM2193oOooOoOooO = (float) p103Oo00Oo00.oOOoooOOoo.m2193oOooOoOooO(j, i * 1000, 2);
        BaseLog.m12271oOooooOooo("setGoldViewDuration speed = " + fM2193oOooOoOooO);
        this.f14525oOOoooOOoo.f14338oOoOoOoO.setSpeed(fM2193oOooOoOooO);
    }

    private void setLoadingDuration(long j) {
        if (this.f14525oOOoooOOoo == null) {
            return;
        }
        long j2 = this.f14515O000oO000o;
        if (j2 == 0) {
            this.f14523O0o0oO0o0o = j;
            return;
        }
        float fM2193oOooOoOooO = (float) p103Oo00Oo00.oOOoooOOoo.m2193oOooOoOooO(j2, j, 2);
        BaseLog.m12271oOooooOooo("setLoadingDuration speed = " + fM2193oOooOoOooO);
        this.f14525oOOoooOOoo.f14340oOooooOooo.setSpeed(fM2193oOooOoOooO);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final void m12687O0oOoO0oOo() {
        ((TimerApi) RetrofitManager.m12222oOoOoOoO().create(TimerApi.class)).reportRewardAdComplete(new TimerRequestBody(this.f14519O0Oo0O0Oo0, this.f14517O0O0oO0O0o, (int) MmKvManager.m12189O0O0oO0O0o("key_timer_last_duration"))).enqueue(new oOOoooOOoo());
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final void m12688O0oo0O0oo0() {
        if (this.f14525oOOoooOOoo == null) {
            return;
        }
        ReadTimerState readTimerState = this.f14517O0O0oO0O0o;
        int i = readTimerState.status;
        if (i == 0) {
            setVisibility(4);
        } else if (i == 2 && readTimerState.ver == 2) {
            m12687O0oOoO0oOo();
        } else {
            int i2 = readTimerState.cycle;
            if (i2 != 0) {
                if (i2 != this.f14518O0OOoO0OOo) {
                    this.f14518O0OOoO0OOo = i2;
                    setLoadingDuration(i2);
                }
                m12684OoO0OoO0();
                int i3 = this.f14517O0O0oO0O0o.amount;
                if (i3 > 0) {
                    m12698Oo0oOOo0oO(i3);
                }
            }
        }
        this.f14525oOOoooOOoo.f14337oOOoooOOoo.setText(this.f14517O0O0oO0O0o.note);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public final /* synthetic */ void m12689O0oooO0ooo(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        long jM5963oOOoooOOoo = (long) c2427O0OooO0Ooo.m5963oOOoooOOoo();
        this.f14515O000oO000o = jM5963oOOoooOOoo;
        MmKvManager.m12195O0oO0O0oO0("key_timer_loading_time", jM5963oOOoooOOoo);
        long j = this.f14523O0o0oO0o0o;
        if (j > 0) {
            setLoadingDuration(j);
            this.f14523O0o0oO0o0o = 0L;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final void m12690O0ooO0oo() {
        ((TimerApi) RetrofitManager.m12222oOoOoOoO().create(TimerApi.class)).readTimer(new TimerRequestBody(this.f14519O0Oo0O0Oo0, this.f14517O0O0oO0O0o, (int) getProgressTime())).enqueue(new C5497oOooooOooo());
    }

    /* renamed from: OOOoźOOOoօź */
    public final /* synthetic */ void m12691OOOoOOOo(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        long jM5963oOOoooOOoo = (long) c2427O0OooO0Ooo.m5963oOOoooOOoo();
        this.f14516O00ooO00oo = jM5963oOOoooOOoo;
        MmKvManager.m12195O0oO0O0oO0("key_timer_goldView_time", jM5963oOOoooOOoo);
        setGoldViewDuration(3);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final /* synthetic */ void m12692OOo0OOo0(Boolean bool) {
        if (bool.booleanValue()) {
            InterfaceC6472oOooooOooo interfaceC6472oOooooOooo = this.f14520O0OooO0Ooo;
            if (interfaceC6472oOooooOooo != null) {
                interfaceC6472oOooooOooo.mo12672oOooooOooo(true);
                return;
            }
            return;
        }
        m12684OoO0OoO0();
        InterfaceC6472oOooooOooo interfaceC6472oOooooOooo2 = this.f14520O0OooO0Ooo;
        if (interfaceC6472oOooooOooo2 != null) {
            interfaceC6472oOooooOooo2.mo12672oOooooOooo(false);
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public final void m12693OOoOOOoO() {
        ReelactMoveableViewTimerBinding reelactMoveableViewTimerBinding = this.f14525oOOoooOOoo;
        if (reelactMoveableViewTimerBinding == null) {
            return;
        }
        reelactMoveableViewTimerBinding.f14340oOooooOooo.m5923O0oo0O0oo0();
        this.f14525oOOoooOOoo.f14338oOoOoOoO.m5923O0oo0O0oo0();
        MmKvManager.m12193O0o0OO0o0O("key_timer_goldView_progress", this.f14525oOOoooOOoo.f14340oOooooOooo.getProgress());
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public final void m12694Oo00oOo00o() {
        ReadTimerState readTimerState = this.f14517O0O0oO0O0o;
        if (readTimerState == null || this.f14525oOOoooOOoo == null) {
            return;
        }
        if (readTimerState.status == 0) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        int i = this.f14518O0OOoO0OOo;
        int i2 = this.f14517O0O0oO0O0o.cycle;
        if (i != i2) {
            this.f14518O0OOoO0OOo = i2;
            if (i2 == 0) {
                this.f14518O0OOoO0OOo = 20000;
            }
            MmKvManager.m12195O0oO0O0oO0("key_timer_last_duration", this.f14518O0OOoO0OOo);
            setLoadingDuration(this.f14518O0OOoO0OOo);
        }
        ReadTimerState readTimerState2 = this.f14517O0O0oO0O0o;
        if (readTimerState2.status == 2 && readTimerState2.ver == 2) {
            this.f14525oOOoooOOoo.f14338oOoOoOoO.setProgress(1.0f);
            m12693OOoOOOoO();
            m12687O0oOoO0oOo();
        } else {
            m12684OoO0OoO0();
        }
        this.f14525oOOoooOOoo.f14337oOOoooOOoo.setText(this.f14517O0O0oO0O0o.note);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final void m12695Oo0OOOo0OO() {
        if (this.f14525oOOoooOOoo == null) {
            return;
        }
        ((TimerApi) RetrofitManager.m12222oOoOoOoO().create(TimerApi.class)).report(new TimerRequestBody(this.f14519O0Oo0O0Oo0, this.f14517O0O0oO0O0o, (int) MmKvManager.m12189O0O0oO0O0o("key_timer_last_duration"))).enqueue(new oOoOoOoO());
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public void m12696Oo0OoOo0Oo(int i, String str) {
        this.f14519O0Oo0O0Oo0 = str;
        if (i == 0) {
            m12693OOoOOOoO();
        } else if (i == 1) {
            ReelactMoveableViewTimerBinding reelactMoveableViewTimerBinding = this.f14525oOOoooOOoo;
            if (reelactMoveableViewTimerBinding != null) {
                reelactMoveableViewTimerBinding.f14340oOooooOooo.setProgress(getProgress());
            }
            m12690O0ooO0oo();
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public final void m12697Oo0o0Oo0o0(String str) {
        if (this.f14525oOOoooOOoo == null) {
            return;
        }
        O0Oo0O0Oo0.m17713oOooooOooo((Activity) getContext(), str, new CommonCallBack() { // from class: o0oo̾o0ooޅ̾.O0OOoŨO0OOoચŨ
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f17712oOooOoOooO.m12692OOo0OOo0((Boolean) obj);
            }
        });
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public final void m12698Oo0oOOo0oO(int i) {
        InterfaceC6472oOooooOooo interfaceC6472oOooooOooo;
        ReelactMoveableViewTimerBinding reelactMoveableViewTimerBinding = this.f14525oOOoooOOoo;
        if (reelactMoveableViewTimerBinding == null || (interfaceC6472oOooooOooo = this.f14520O0OooO0Ooo) == null) {
            return;
        }
        interfaceC6472oOooooOooo.mo12670oOoOoOoO(reelactMoveableViewTimerBinding.f14338oOoOoOoO, i + "");
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public void m12699OoO0oOoO0o() {
        if (this.f14521O0o00O0o00) {
            return;
        }
        this.f14521O0o00O0o00 = true;
        m12684OoO0OoO0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f14524O0oO0O0oO0) {
            this.f14524O0oO0O0oO0 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m12693OOoOOOoO();
        this.f14525oOOoooOOoo = null;
    }

    public void setJishiqiListener(InterfaceC6472oOooooOooo interfaceC6472oOooooOooo) {
        this.f14520O0OooO0Ooo = interfaceC6472oOooooOooo;
    }

    public JishiqiView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public JishiqiView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14515O000oO000o = 0L;
        this.f14516O00ooO00oo = 0L;
        this.f14519O0Oo0O0Oo0 = "";
        this.f14521O0o00O0o00 = false;
        this.f14524O0oO0O0oO0 = true;
        this.f14525oOOoooOOoo = ReelactMoveableViewTimerBinding.m12517oOooooOooo(LayoutInflater.from(getContext()), this);
        setVisibility(8);
        setOnClickListener(new View.OnClickListener() { // from class: o0oo̾o0ooޅ̾.O000oŠO000o͗Š
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JishiqiView.m12686oOoOoOoO(view);
            }
        });
        this.f14525oOOoooOOoo.f14340oOooooOooo.m5913O0O0oO0O0o(new C5496oOooOoOooO());
        if (isInEditMode()) {
            return;
        }
        long jM12189O0O0oO0O0o = MmKvManager.m12189O0O0oO0O0o("key_timer_loading_time");
        this.f14515O000oO000o = jM12189O0O0oO0O0o;
        if (jM12189O0O0oO0O0o == 0) {
            this.f14525oOOoooOOoo.f14340oOooooOooo.m5914O0OOoO0OOo(new InterfaceC2447OoooOOoooO() { // from class: o0oo̾o0ooޅ̾.O00ooťO00ooӂť
                @Override // com.airbnb.lottie.InterfaceC2447OoooOOoooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6115oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f17710oOooOoOooO.m12689O0oooO0ooo(c2427O0OooO0Ooo);
                }
            });
        }
        long jM12189O0O0oO0O0o2 = MmKvManager.m12189O0O0oO0O0o("key_timer_goldView_time");
        this.f14516O00ooO00oo = jM12189O0O0oO0O0o2;
        if (jM12189O0O0oO0O0o2 > 0) {
            setGoldViewDuration(3);
        } else if (jM12189O0O0oO0O0o2 == 0) {
            this.f14525oOOoooOOoo.f14338oOoOoOoO.m5914O0OOoO0OOo(new InterfaceC2447OoooOOoooO() { // from class: o0oo̾o0ooޅ̾.O0O0oŦO0O0oࢼŦ
                @Override // com.airbnb.lottie.InterfaceC2447OoooOOoooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6115oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f17711oOooOoOooO.m12691OOOoOOOo(c2427O0OooO0Ooo);
                }
            });
        }
    }
}
