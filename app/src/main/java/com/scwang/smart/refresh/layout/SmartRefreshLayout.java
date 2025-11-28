package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.media3.common.C;
import com.scwang.smart.refresh.layout.kernel.R$id;
import com.scwang.smart.refresh.layout.kernel.R$string;
import com.scwang.smart.refresh.layout.kernel.R$styleable;
import p063OO0oOO0o.EnumC1055oOooooOooo;
import p063OO0oOO0o.oOooOoOooO;
import p102Oo00Oo00.InterfaceC1152oOooooOooo;
import p192o00o00.InterfaceC6331oOooOoOooO;
import p192o00o00.InterfaceC6332oOooooOooo;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes6.dex */
public class SmartRefreshLayout extends ViewGroup implements p192o00o00.O00ooO00oo, NestedScrollingParent {

    /* renamed from: oOo00ǦoOo00ႎǦ */
    public static ViewGroup.MarginLayoutParams f13715oOo00oOo00 = new ViewGroup.MarginLayoutParams(-1, -1);

    /* renamed from: O000oŠO000o͗Š */
    public int f13716O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public int f13717O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int f13718O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public int f13719O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int f13720O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public int f13721O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public float f13722O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public float f13723O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public float f13724O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public float f13725O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public float f13726O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public char f13727O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public boolean f13728O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public boolean f13729O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public boolean f13730O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public int f13731OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public int f13732OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public int f13733OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public int f13734Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public int f13735Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public int f13736Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public int f13737Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public Scroller f13738Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public int[] f13739OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public Interpolator f13740OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public VelocityTracker f13741OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public boolean f13742OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public boolean f13743OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ */
    public boolean f13744OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ */
    public boolean f13745OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public boolean f13746Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public boolean f13747Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public boolean f13748Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ */
    public boolean f13749OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ */
    public boolean f13750Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ */
    public boolean f13751OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ */
    public boolean f13752OooooOoooo;

    /* renamed from: OoooƝOoooैƝ */
    public boolean f13753OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ */
    public boolean f13754o0000o0000;

    /* renamed from: o000OƢo000OཱƢ */
    public boolean f13755o000Oo000O;

    /* renamed from: o000oƣo000o০ƣ */
    public boolean f13756o000oo000o;

    /* renamed from: o000ơo000ࠦơ */
    public boolean f13757o000o000;

    /* renamed from: o00O0ƥo00O0υƥ */
    public boolean f13758o00O0o00O0;

    /* renamed from: o00OOƧo00OOਹƧ */
    public boolean f13759o00OOo00OO;

    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public boolean f13760o00Ooo00Oo;

    /* renamed from: o00OƦo00O॔Ʀ */
    public boolean f13761o00Oo00O;

    /* renamed from: o00o0Ʃo00o0శƩ */
    public boolean f13762o00o0o00o0;

    /* renamed from: o00ooƬo00ooญƬ */
    public boolean f13763o00ooo00oo;

    /* renamed from: o0O0OƱo0O0OĦƱ */
    public p102Oo00Oo00.O00ooO00oo f13764o0O0Oo0O0O;

    /* renamed from: o0O0oƲo0O0oၜƲ */
    public int f13765o0O0oo0O0o;

    /* renamed from: o0OO0ƴo0OO0आƴ */
    public boolean f13766o0OO0o0OO0;

    /* renamed from: o0OOOƶo0OOOདƶ */
    public NestedScrollingChildHelper f13767o0OOOo0OOO;

    /* renamed from: o0OOoƷo0OOoݡƷ */
    public NestedScrollingParentHelper f13768o0OOoo0OOo;

    /* renamed from: o0OOƵo0OOཱྀƵ */
    public int[] f13769o0OOo0OO;

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ */
    public int f13770o0Oo0o0Oo0;

    /* renamed from: o0OoOƺo0OoOပƺ */
    public int f13771o0OoOo0OoO;

    /* renamed from: o0Oooƻo0OooԹƻ */
    public oOooOoOooO f13772o0Oooo0Ooo;

    /* renamed from: o0Ooƹo0Ooൕƹ */
    public oOooOoOooO f13773o0Ooo0Oo;

    /* renamed from: o0o00Ƽo0o00ҸƼ */
    public int f13774o0o00o0o00;

    /* renamed from: o0o0Oƾo0o0Oĉƾ */
    public float f13775o0o0Oo0o0O;

    /* renamed from: o0o0ƽo0o0Ȋƽ */
    public int f13776o0o0o0o0;

    /* renamed from: o0oO0ǁo0oO0Ҋǁ */
    public float f13777o0oO0o0oO0;

    /* renamed from: o0oOOǃo0oOO࣒ǃ */
    public float f13778o0oOOo0oOO;

    /* renamed from: o0oOǂo0oOЪǂ */
    public float f13779o0oOo0oO;

    /* renamed from: o0oo0ǅo0oo0࣪ǅ */
    public float f13780o0oo0o0oo0;

    /* renamed from: o0ooOǇo0ooO݁Ǉ */
    public InterfaceC6331oOooOoOooO f13781o0ooOo0ooO;

    /* renamed from: o0ooǆo0ooӗǆ */
    public InterfaceC6331oOooOoOooO f13782o0ooo0oo;

    /* renamed from: oO000ǋoO000ٷǋ */
    public Paint f13783oO000oO000;

    /* renamed from: oO00OǍoO00O߾Ǎ */
    public Handler f13784oO00OoO00O;

    /* renamed from: oO00oǏoO00oӊǏ */
    public EnumC1055oOooooOooo f13785oO00ooO00o;

    /* renamed from: oO0O0ǊoO0O0ѰǊ */
    public InterfaceC6332oOooooOooo f13786oO0O0oO0O0;

    /* renamed from: oO0OOǎoO0OOĚǎ */
    public p192o00o00.O000oO000o f13787oO0OOoO0OO;

    /* renamed from: oO0OoǓoO0Oo̯Ǔ */
    public long f13788oO0OooO0Oo;

    /* renamed from: oO0o0ǔoO0o0Цǔ */
    public int f13789oO0o0oO0o0;

    /* renamed from: oO0oOǖoO0oOฒǖ */
    public boolean f13790oO0oOoO0oO;

    /* renamed from: oO0ooǗoO0ooԍǗ */
    public boolean f13791oO0oooO0oo;

    /* renamed from: oO0oǕoO0oՏǕ */
    public int f13792oO0ooO0o;

    /* renamed from: oOO00ǚoOO00ྰǚ */
    public boolean f13793oOO00oOO00;

    /* renamed from: oOO0OǜoOO0Oβǜ */
    public long f13794oOO0OoOO0O;

    /* renamed from: oOO0ǛoOO0ĝǛ */
    public boolean f13795oOO0oOO0;

    /* renamed from: oOOO0ǟoOOO0ࠡǟ */
    public float f13796oOOO0oOOO0;

    /* renamed from: oOOOOǡoOOOOՔǡ */
    public boolean f13797oOOOOoOOOO;

    /* renamed from: oOOOoǢoOOOoӿǢ */
    public MotionEvent f13798oOOOooOOOo;

    /* renamed from: oOOOǠoOOOྺǠ */
    public float f13799oOOOoOOO;

    /* renamed from: oOOo0ǣoOOo0̞ǣ */
    public Runnable f13800oOOo0oOOo0;

    /* renamed from: oOOooşoOOooವş */
    public int f13801oOOoooOOoo;

    /* renamed from: oOOoǤoOOoʬǤ */
    public ValueAnimator f13802oOOooOOo;

    /* renamed from: oo000ưoo000ວư */
    public boolean f13803oo000oo000;

    /* renamed from: ooO00ǒooO00Οǒ */
    public EnumC1055oOooooOooo f13804ooO00ooO00;

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$O000oŠO000o͗Š */
    public class O000oO000o implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ int f13807O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final /* synthetic */ boolean f13808O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final /* synthetic */ boolean f13809O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public int f13811oOOoooOOoo = 0;

        /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$O000oŠO000o͗Š$oOooOęoOooOၑę */
        public class oOooOoOooO extends AnimatorListenerAdapter {

            /* renamed from: oOOooşoOOooವş */
            public final /* synthetic */ boolean f13813oOOoooOOoo;

            public oOooOoOooO(boolean z) {
                this.f13813oOOoooOOoo = z;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f13795oOO0oOO0 = false;
                    if (this.f13813oOOoooOOoo) {
                        smartRefreshLayout.m12173Oo0OOOo0OO(true);
                    }
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f13785oO00ooO00o == EnumC1055oOooooOooo.LoadFinish) {
                        smartRefreshLayout2.m12171OOoOOOoO(EnumC1055oOooooOooo.None);
                    }
                }
            }
        }

        public O000oO000o(int i, boolean z, boolean z2) {
            this.f13807O000oO000o = i;
            this.f13808O00ooO00oo = z;
            this.f13809O0O0oO0O0o = z2;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ void m12176oOooOoOooO(O000oO000o o000oO000o, int i, boolean z) {
            ValueAnimator.AnimatorUpdateListener animatorUpdateListenerMo1742oOoOoOoO;
            ValueAnimator valueAnimatorMo12183oOooooOooo;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (!smartRefreshLayout.f13754o0000o0000 || i >= 0) {
                animatorUpdateListenerMo1742oOoOoOoO = null;
            } else {
                animatorUpdateListenerMo1742oOoOoOoO = smartRefreshLayout.f13786oO0O0oO0O0.mo1742oOoOoOoO(smartRefreshLayout.f13716O000oO000o);
                if (animatorUpdateListenerMo1742oOoOoOoO != null) {
                    animatorUpdateListenerMo1742oOoOoOoO.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                }
            }
            oOooOoOooO oooooooooo = o000oO000o.new oOooOoOooO(z);
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            int i2 = smartRefreshLayout2.f13716O000oO000o;
            if (i2 > 0) {
                valueAnimatorMo12183oOooooOooo = smartRefreshLayout2.f13787oO0OOoO0OO.mo12183oOooooOooo(0);
            } else {
                if (animatorUpdateListenerMo1742oOoOoOoO != null || i2 == 0) {
                    ValueAnimator valueAnimator = smartRefreshLayout2.f13802oOOooOOo;
                    if (valueAnimator != null) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f13802oOOooOOo.cancel();
                        SmartRefreshLayout.this.f13802oOOooOOo = null;
                    }
                    SmartRefreshLayout.this.f13787oO0OOoO0OO.mo12178O000oO000o(0, false);
                    SmartRefreshLayout.this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.None);
                } else if (z && smartRefreshLayout2.f13748Ooo0oOoo0o) {
                    int i3 = -smartRefreshLayout2.f13771o0OoOo0OoO;
                    if (i2 >= i3) {
                        smartRefreshLayout2.m12171OOoOOOoO(EnumC1055oOooooOooo.None);
                    } else {
                        valueAnimatorMo12183oOooooOooo = smartRefreshLayout2.f13787oO0OOoO0OO.mo12183oOooooOooo(i3);
                    }
                } else {
                    valueAnimatorMo12183oOooooOooo = smartRefreshLayout2.f13787oO0OOoO0OO.mo12183oOooooOooo(0);
                }
                valueAnimatorMo12183oOooooOooo = null;
            }
            if (valueAnimatorMo12183oOooooOooo != null) {
                valueAnimatorMo12183oOooooOooo.addListener(oooooooooo);
            } else {
                oooooooooo.onAnimationEnd(null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x00a4  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 308
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.O000oO000o.run():void");
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$O00ooťO00ooӂť */
    public static /* synthetic */ class O00ooO00oo {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f13814oOooOoOooO;

        static {
            int[] iArr = new int[EnumC1055oOooooOooo.values().length];
            f13814oOooOoOooO = iArr;
            try {
                iArr[EnumC1055oOooooOooo.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13814oOooOoOooO[EnumC1055oOooooOooo.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$O0O0oŦO0O0oࢼŦ */
    public class O0O0oO0O0o implements Runnable {

        /* renamed from: O00ooťO00ooӂť */
        public int f13816O00ooO00oo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public float f13819O0Oo0O0Oo0;

        /* renamed from: oOOooşoOOooವş */
        public int f13821oOOoooOOoo = 0;

        /* renamed from: O000oŠO000o͗Š */
        public int f13815O000oO000o = 10;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public float f13818O0OOoO0OOo = 0.0f;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public long f13817O0O0oO0O0o = AnimationUtils.currentAnimationTimeMillis();

        public O0O0oO0O0o(float f, int i) {
            this.f13819O0Oo0O0Oo0 = f;
            this.f13816O00ooO00oo = i;
            SmartRefreshLayout.this.f13784oO00OoO00O.postDelayed(this, this.f13815O000oO000o);
            if (f > 0.0f) {
                SmartRefreshLayout.this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f13800oOOo0oOOo0 != this || smartRefreshLayout.f13785oO00ooO00o.isFinishing) {
                return;
            }
            if (Math.abs(smartRefreshLayout.f13716O000oO000o) < Math.abs(this.f13816O00ooO00oo)) {
                double d = this.f13819O0Oo0O0Oo0;
                this.f13821oOOoooOOoo = this.f13821oOOoooOOoo + 1;
                this.f13819O0Oo0O0Oo0 = (float) (d * Math.pow(0.949999988079071d, r2 * 2));
            } else if (this.f13816O00ooO00oo != 0) {
                double d2 = this.f13819O0Oo0O0Oo0;
                this.f13821oOOoooOOoo = this.f13821oOOoooOOoo + 1;
                this.f13819O0Oo0O0Oo0 = (float) (d2 * Math.pow(0.44999998807907104d, r2 * 2));
            } else {
                double d3 = this.f13819O0Oo0O0Oo0;
                this.f13821oOOoooOOoo = this.f13821oOOoooOOoo + 1;
                this.f13819O0Oo0O0Oo0 = (float) (d3 * Math.pow(0.8500000238418579d, r2 * 2));
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f13819O0Oo0O0Oo0 * (((jCurrentAnimationTimeMillis - this.f13817O0O0oO0O0o) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.f13817O0O0oO0O0o = jCurrentAnimationTimeMillis;
                float f2 = this.f13818O0OOoO0OOo + f;
                this.f13818O0OOoO0OOo = f2;
                SmartRefreshLayout.this.m12170OOo0OOo0(f2);
                SmartRefreshLayout.this.f13784oO00OoO00O.postDelayed(this, this.f13815O000oO000o);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            EnumC1055oOooooOooo enumC1055oOooooOooo = smartRefreshLayout2.f13804ooO00ooO00;
            boolean z = enumC1055oOooooOooo.isDragging;
            if (z && enumC1055oOooooOooo.isHeader) {
                smartRefreshLayout2.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullDownCanceled);
            } else if (z && enumC1055oOooooOooo.isFooter) {
                smartRefreshLayout2.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullUpCanceled);
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            smartRefreshLayout3.f13800oOOo0oOOo0 = null;
            if (Math.abs(smartRefreshLayout3.f13716O000oO000o) >= Math.abs(this.f13816O00ooO00oo)) {
                int iMin = Math.min(Math.max((int) p078OOOoOOOo.oOoOoOoO.m1607O0Oo0O0Oo0(Math.abs(SmartRefreshLayout.this.f13716O000oO000o - this.f13816O00ooO00oo)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.m12159O0OooO0Ooo(this.f13816O00ooO00oo, 0, smartRefreshLayout4.f13740OoO0oOoO0o, iMin);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$O0OOoŨO0OOoચŨ */
    public class O0OOoO0OOo implements Runnable {

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public float f13824O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public int f13829oOOoooOOoo;

        /* renamed from: O000oŠO000o͗Š */
        public int f13822O000oO000o = 0;

        /* renamed from: O00ooťO00ooӂť */
        public int f13823O00ooO00oo = 10;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public float f13825O0OOoO0OOo = 0.98f;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public long f13826O0Oo0O0Oo0 = 0;

        /* renamed from: O0OooūO0Oooېū */
        public long f13827O0OooO0Ooo = AnimationUtils.currentAnimationTimeMillis();

        public O0OOoO0OOo(float f) {
            this.f13824O0O0oO0O0o = f;
            this.f13829oOOoooOOoo = SmartRefreshLayout.this.f13716O000oO000o;
        }

        /* JADX WARN: Removed duplicated region for block: B:82:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0059  */
        /* renamed from: oOooOęoOooOၑę */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Runnable m12177oOooOoOooO() {
            /*
                r11 = this;
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                OO0ơOO0oԾ̛.oOoooĚoOoooюĚ r1 = r0.f13785oO00ooO00o
                boolean r2 = r1.isFinishing
                r3 = 0
                if (r2 == 0) goto La
                return r3
            La:
                int r2 = r0.f13716O000oO000o
                if (r2 == 0) goto La7
                boolean r1 = r1.isOpening
                if (r1 != 0) goto L26
                boolean r1 = r0.f13759o00OOo00OO
                if (r1 == 0) goto L59
                boolean r1 = r0.f13748Ooo0oOoo0o
                if (r1 == 0) goto L59
                boolean r1 = r0.f13760o00Ooo00Oo
                if (r1 == 0) goto L59
                boolean r1 = r0.f13745OoOoOoOo
                boolean r0 = r0.m12167O0oooO0ooo(r1)
                if (r0 == 0) goto L59
            L26:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                OO0ơOO0oԾ̛.oOoooĚoOoooюĚ r1 = r0.f13785oO00ooO00o
                OO0ơOO0oԾ̛.oOoooĚoOoooюĚ r2 = p063OO0oOO0o.EnumC1055oOooooOooo.Loading
                if (r1 == r2) goto L42
                boolean r1 = r0.f13759o00OOo00OO
                if (r1 == 0) goto L4b
                boolean r1 = r0.f13748Ooo0oOoo0o
                if (r1 == 0) goto L4b
                boolean r1 = r0.f13760o00Ooo00Oo
                if (r1 == 0) goto L4b
                boolean r1 = r0.f13745OoOoOoOo
                boolean r0 = r0.m12167O0oooO0ooo(r1)
                if (r0 == 0) goto L4b
            L42:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r1 = r0.f13716O000oO000o
                int r0 = r0.f13771o0OoOo0OoO
                int r0 = -r0
                if (r1 < r0) goto L59
            L4b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                OO0ơOO0oԾ̛.oOoooĚoOoooюĚ r1 = r0.f13785oO00ooO00o
                OO0ơOO0oԾ̛.oOoooĚoOoooюĚ r2 = p063OO0oOO0o.EnumC1055oOooooOooo.Refreshing
                if (r1 != r2) goto La7
                int r1 = r0.f13716O000oO000o
                int r0 = r0.f13770o0Oo0o0Oo0
                if (r1 <= r0) goto La7
            L59:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r0 = r0.f13716O000oO000o
                float r1 = r11.f13824O0O0oO0O0o
                r2 = 0
                r4 = r0
            L61:
                int r5 = r0 * r4
                if (r5 <= 0) goto La7
                double r5 = (double) r1
                float r1 = r11.f13825O0OOoO0OOo
                double r7 = (double) r1
                int r2 = r2 + 1
                int r1 = r11.f13823O00ooO00oo
                int r1 = r1 * r2
                float r1 = (float) r1
                r9 = 1092616192(0x41200000, float:10.0)
                float r1 = r1 / r9
                double r9 = (double) r1
                double r7 = java.lang.Math.pow(r7, r9)
                double r5 = r5 * r7
                float r1 = (float) r5
                int r5 = r11.f13823O00ooO00oo
                float r5 = (float) r5
                r6 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 * r6
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 / r7
                float r5 = r5 * r1
                float r7 = java.lang.Math.abs(r5)
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 >= 0) goto La3
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                OO0ơOO0oԾ̛.oOoooĚoOoooюĚ r1 = r0.f13785oO00ooO00o
                boolean r2 = r1.isOpening
                if (r2 == 0) goto La2
                OO0ơOO0oԾ̛.oOoooĚoOoooюĚ r2 = p063OO0oOO0o.EnumC1055oOooooOooo.Refreshing
                if (r1 != r2) goto L9b
                int r5 = r0.f13770o0Oo0o0Oo0
                if (r4 > r5) goto La2
            L9b:
                if (r1 == r2) goto La7
                int r0 = r0.f13771o0OoOo0OoO
                int r0 = -r0
                if (r4 >= r0) goto La7
            La2:
                return r3
            La3:
                float r4 = (float) r4
                float r4 = r4 + r5
                int r4 = (int) r4
                goto L61
            La7:
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r11.f13826O0Oo0O0Oo0 = r0
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.os.Handler r0 = r0.f13784oO00OoO00O
                int r1 = r11.f13823O00ooO00oo
                long r1 = (long) r1
                r0.postDelayed(r11, r1)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.O0OOoO0OOo.m12177oOooOoOooO():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f13800oOOo0oOOo0 != this || smartRefreshLayout.f13785oO00ooO00o.isFinishing) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = jCurrentAnimationTimeMillis - this.f13827O0OooO0Ooo;
            float fPow = (float) (this.f13824O0O0oO0O0o * Math.pow(this.f13825O0OOoO0OOo, (jCurrentAnimationTimeMillis - this.f13826O0Oo0O0Oo0) / (1000.0f / this.f13823O00ooO00oo)));
            this.f13824O0O0oO0O0o = fPow;
            float f = fPow * ((j * 1.0f) / 1000.0f);
            if (Math.abs(f) <= 1.0f) {
                SmartRefreshLayout.this.f13800oOOo0oOOo0 = null;
                return;
            }
            this.f13827O0OooO0Ooo = jCurrentAnimationTimeMillis;
            int i = (int) (this.f13829oOOoooOOoo + f);
            this.f13829oOOoooOOoo = i;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.f13716O000oO000o * i > 0) {
                smartRefreshLayout2.f13787oO0OOoO0OO.mo12178O000oO000o(i, true);
                SmartRefreshLayout.this.f13784oO00OoO00O.postDelayed(this, this.f13823O00ooO00oo);
                return;
            }
            smartRefreshLayout2.f13800oOOo0oOOo0 = null;
            smartRefreshLayout2.f13787oO0OOoO0OO.mo12178O000oO000o(0, true);
            p078OOOoOOOo.oOoOoOoO.m1610oOOoooOOoo(SmartRefreshLayout.this.f13786oO0O0oO0O0.mo1734O0O0oO0O0o(), (int) (-this.f13824O0O0oO0O0o));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.f13795oOO0oOO0 || f <= 0.0f) {
                return;
            }
            smartRefreshLayout3.f13795oOO0oOO0 = false;
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$O0Oo0ũO0Oo0ಒũ */
    public class O0Oo0O0Oo0 implements p192o00o00.O000oO000o {
        public O0Oo0O0Oo0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:247:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:249:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:256:0x00ba  */
        @Override // p192o00o00.O000oO000o
        /* renamed from: O000oŠO000o͗Š */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public p192o00o00.O000oO000o mo12178O000oO000o(int r25, boolean r26) {
            /*
                Method dump skipped, instructions count: 874
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.O0Oo0O0Oo0.mo12178O000oO000o(int, boolean):o00̚o00ڐ̚.O000oŠO000o͗Š");
        }

        @Override // p192o00o00.O000oO000o
        /* renamed from: O00ooťO00ooӂť */
        public p192o00o00.O000oO000o mo12179O00ooO00oo(EnumC1055oOooooOooo enumC1055oOooooOooo) {
            switch (O00ooO00oo.f13814oOooOoOooO[enumC1055oOooooOooo.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    EnumC1055oOooooOooo enumC1055oOooooOooo2 = smartRefreshLayout.f13785oO00ooO00o;
                    EnumC1055oOooooOooo enumC1055oOooooOooo3 = EnumC1055oOooooOooo.None;
                    if (enumC1055oOooooOooo2 != enumC1055oOooooOooo3 && smartRefreshLayout.f13716O000oO000o == 0) {
                        smartRefreshLayout.m12171OOoOOOoO(enumC1055oOooooOooo3);
                        break;
                    } else if (smartRefreshLayout.f13716O000oO000o != 0) {
                        mo12183oOooooOooo(0);
                        break;
                    }
                    break;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.f13785oO00ooO00o.isOpening && smartRefreshLayout2.m12167O0oooO0ooo(smartRefreshLayout2.f13742OoOO0OoOO0)) {
                        SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.PullDownToRefresh);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.PullDownToRefresh);
                        break;
                    }
                    break;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.m12167O0oooO0ooo(smartRefreshLayout3.f13745OoOoOoOo)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        EnumC1055oOooooOooo enumC1055oOooooOooo4 = smartRefreshLayout4.f13785oO00ooO00o;
                        if (!enumC1055oOooooOooo4.isOpening && !enumC1055oOooooOooo4.isFinishing && (!smartRefreshLayout4.f13759o00OOo00OO || !smartRefreshLayout4.f13748Ooo0oOoo0o || !smartRefreshLayout4.f13760o00Ooo00Oo)) {
                            smartRefreshLayout4.m12171OOoOOOoO(EnumC1055oOooooOooo.PullUpToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.PullUpToLoad);
                    break;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.f13785oO00ooO00o.isOpening && smartRefreshLayout5.m12167O0oooO0ooo(smartRefreshLayout5.f13742OoOO0OoOO0)) {
                        SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.PullDownCanceled);
                        mo12179O00ooO00oo(EnumC1055oOooooOooo.None);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.PullDownCanceled);
                        break;
                    }
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.m12167O0oooO0ooo(smartRefreshLayout6.f13745OoOoOoOo)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.f13785oO00ooO00o.isOpening && (!smartRefreshLayout7.f13759o00OOo00OO || !smartRefreshLayout7.f13748Ooo0oOoo0o || !smartRefreshLayout7.f13760o00Ooo00Oo)) {
                            smartRefreshLayout7.m12171OOoOOOoO(EnumC1055oOooooOooo.PullUpCanceled);
                            mo12179O00ooO00oo(EnumC1055oOooooOooo.None);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.PullUpCanceled);
                    break;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.f13785oO00ooO00o.isOpening && smartRefreshLayout8.m12167O0oooO0ooo(smartRefreshLayout8.f13742OoOO0OoOO0)) {
                        SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.ReleaseToRefresh);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.ReleaseToRefresh);
                        break;
                    }
                    break;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.m12167O0oooO0ooo(smartRefreshLayout9.f13745OoOoOoOo)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        EnumC1055oOooooOooo enumC1055oOooooOooo5 = smartRefreshLayout10.f13785oO00ooO00o;
                        if (!enumC1055oOooooOooo5.isOpening && !enumC1055oOooooOooo5.isFinishing && (!smartRefreshLayout10.f13759o00OOo00OO || !smartRefreshLayout10.f13748Ooo0oOoo0o || !smartRefreshLayout10.f13760o00Ooo00Oo)) {
                            smartRefreshLayout10.m12171OOoOOOoO(EnumC1055oOooooOooo.ReleaseToLoad);
                            break;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.ReleaseToLoad);
                    break;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.f13785oO00ooO00o.isOpening && smartRefreshLayout11.m12167O0oooO0ooo(smartRefreshLayout11.f13742OoOO0OoOO0)) {
                        SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.ReleaseToTwoLevel);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.ReleaseToTwoLevel);
                        break;
                    }
                    break;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.f13785oO00ooO00o.isOpening && smartRefreshLayout12.m12167O0oooO0ooo(smartRefreshLayout12.f13742OoOO0OoOO0)) {
                        SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.RefreshReleased);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.RefreshReleased);
                        break;
                    }
                    break;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.f13785oO00ooO00o.isOpening && smartRefreshLayout13.m12167O0oooO0ooo(smartRefreshLayout13.f13745OoOoOoOo)) {
                        SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.LoadReleased);
                        break;
                    } else {
                        SmartRefreshLayout.this.setViceState(EnumC1055oOooooOooo.LoadReleased);
                        break;
                    }
                    break;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.m12171OOoOOOoO(enumC1055oOooooOooo);
                    break;
            }
            return null;
        }

        @Override // p192o00o00.O000oO000o
        /* renamed from: oOOooşoOOooವş */
        public p192o00o00.O000oO000o mo12180oOOoooOOoo() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f13785oO00ooO00o == EnumC1055oOooooOooo.TwoLevel) {
                smartRefreshLayout.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.TwoLevelFinish);
                if (SmartRefreshLayout.this.f13716O000oO000o == 0) {
                    mo12178O000oO000o(0, false);
                    SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.None);
                    return this;
                }
                mo12183oOooooOooo(0).setDuration(SmartRefreshLayout.this.f13719O0OOoO0OOo);
            }
            return this;
        }

        @Override // p192o00o00.O000oO000o
        /* renamed from: oOoOŞoOoO๓Ş */
        public p192o00o00.O00ooO00oo mo12181oOoOoOoO() {
            return SmartRefreshLayout.this;
        }

        @Override // p192o00o00.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public p192o00o00.O000oO000o mo12182oOooOoOooO(InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f13783oO000oO000 == null && i != 0) {
                smartRefreshLayout.f13783oO000oO000 = new Paint();
            }
            if (interfaceC6331oOooOoOooO.equals(SmartRefreshLayout.this.f13782o0ooo0oo)) {
                SmartRefreshLayout.this.f13789oO0o0oO0o0 = i;
                return this;
            }
            if (interfaceC6331oOooOoOooO.equals(SmartRefreshLayout.this.f13781o0ooOo0ooO)) {
                SmartRefreshLayout.this.f13792oO0ooO0o = i;
            }
            return this;
        }

        @Override // p192o00o00.O000oO000o
        /* renamed from: oOoooĚoOoooюĚ */
        public ValueAnimator mo12183oOooooOooo(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.m12159O0OooO0Ooo(i, 0, smartRefreshLayout.f13740OoO0oOoO0o, smartRefreshLayout.f13720O0Oo0O0Oo0);
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$oOOooşoOOooವş */
    public class oOOoooOOoo implements Runnable {

        /* renamed from: O000oŠO000o͗Š */
        public final /* synthetic */ int f13831O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final /* synthetic */ Boolean f13832O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final /* synthetic */ boolean f13833O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public int f13835oOOoooOOoo = 0;

        public oOOoooOOoo(int i, Boolean bool, boolean z) {
            this.f13831O000oO000o = i;
            this.f13832O00ooO00oo = bool;
            this.f13833O0O0oO0O0o = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int iMo12147oOooooOooo;
            int i = this.f13835oOOoooOOoo;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                EnumC1055oOooooOooo enumC1055oOooooOooo = smartRefreshLayout.f13785oO00ooO00o;
                EnumC1055oOooooOooo enumC1055oOooooOooo2 = EnumC1055oOooooOooo.None;
                if (enumC1055oOooooOooo == enumC1055oOooooOooo2 && smartRefreshLayout.f13804ooO00ooO00 == EnumC1055oOooooOooo.Refreshing) {
                    smartRefreshLayout.f13804ooO00ooO00 = enumC1055oOooooOooo2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f13802oOOooOOo;
                    if (valueAnimator != null && enumC1055oOooooOooo.isHeader && (enumC1055oOooooOooo.isDragging || enumC1055oOooooOooo == EnumC1055oOooooOooo.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.f13802oOOooOOo.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f13802oOOooOOo = null;
                        if (smartRefreshLayout2.f13787oO0OOoO0OO.mo12183oOooooOooo(0) == null) {
                            SmartRefreshLayout.this.m12171OOoOOOoO(enumC1055oOooooOooo2);
                        } else {
                            SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.PullDownCanceled);
                        }
                    } else if (enumC1055oOooooOooo == EnumC1055oOooooOooo.Refreshing) {
                        this.f13835oOOoooOOoo = i + 1;
                        smartRefreshLayout.f13784oO00OoO00O.postDelayed(this, this.f13831O000oO000o);
                        SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.RefreshFinish);
                        if (this.f13832O00ooO00oo == Boolean.FALSE) {
                            SmartRefreshLayout.this.m12173Oo0OOOo0OO(false);
                        }
                    }
                }
                if (this.f13832O00ooO00oo == Boolean.TRUE) {
                    SmartRefreshLayout.this.m12173Oo0OOOo0OO(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = smartRefreshLayout3.f13782o0ooo0oo;
            if (interfaceC6331oOooOoOooO != null) {
                iMo12147oOooooOooo = interfaceC6331oOooOoOooO.mo12147oOooooOooo(smartRefreshLayout3, this.f13833O0O0oO0O0o);
                SmartRefreshLayout.this.getClass();
            } else {
                iMo12147oOooooOooo = 0;
            }
            if (iMo12147oOooooOooo < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                if (smartRefreshLayout4.f13728O0oo0O0oo0 || smartRefreshLayout4.f13766o0OO0o0OO0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.f13728O0oo0O0oo0) {
                        float f = smartRefreshLayout5.f13725O0oO0O0oO0;
                        smartRefreshLayout5.f13723O0o0OO0o0O = f;
                        smartRefreshLayout5.f13718O0O0oO0O0o = 0;
                        smartRefreshLayout5.f13728O0oo0O0oo0 = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout5.f13724O0o0oO0o0o, (f + smartRefreshLayout5.f13716O000oO000o) - (smartRefreshLayout5.f13801oOOoooOOoo * 2), 0));
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout6.f13724O0o0oO0o0o, smartRefreshLayout6.f13725O0oO0O0oO0 + smartRefreshLayout6.f13716O000oO000o, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.f13766o0OO0o0OO0) {
                        smartRefreshLayout7.f13765o0O0oo0O0o = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout7.f13724O0o0oO0o0o, smartRefreshLayout7.f13725O0oO0O0oO0, 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.f13766o0OO0o0OO0 = false;
                        smartRefreshLayout8.f13718O0O0oO0O0o = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout9.f13716O000oO000o;
                if (i2 <= 0) {
                    if (i2 < 0) {
                        smartRefreshLayout9.m12159O0OooO0Ooo(0, iMo12147oOooooOooo, smartRefreshLayout9.f13740OoO0oOoO0o, smartRefreshLayout9.f13720O0Oo0O0Oo0);
                        return;
                    } else {
                        smartRefreshLayout9.f13787oO0OOoO0OO.mo12178O000oO000o(0, false);
                        SmartRefreshLayout.this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.None);
                        return;
                    }
                }
                ValueAnimator valueAnimatorM12159O0OooO0Ooo = smartRefreshLayout9.m12159O0OooO0Ooo(0, iMo12147oOooooOooo, smartRefreshLayout9.f13740OoO0oOoO0o, smartRefreshLayout9.f13720O0Oo0O0Oo0);
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerMo1742oOoOoOoO = smartRefreshLayout10.f13757o000o000 ? smartRefreshLayout10.f13786oO0O0oO0O0.mo1742oOoOoOoO(smartRefreshLayout10.f13716O000oO000o) : null;
                if (valueAnimatorM12159O0OooO0Ooo == null || animatorUpdateListenerMo1742oOoOoOoO == null) {
                    return;
                }
                valueAnimatorM12159O0OooO0Ooo.addUpdateListener(animatorUpdateListenerMo1742oOoOoOoO);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$oOoOŞoOoO๓Ş */
    public class oOoOoOoO extends AnimatorListenerAdapter {
        public oOoOoOoO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            EnumC1055oOooooOooo enumC1055oOooooOooo;
            EnumC1055oOooooOooo enumC1055oOooooOooo2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f13802oOOooOOo = null;
                if (smartRefreshLayout.f13716O000oO000o == 0 && (enumC1055oOooooOooo = smartRefreshLayout.f13785oO00ooO00o) != (enumC1055oOooooOooo2 = EnumC1055oOooooOooo.None) && !enumC1055oOooooOooo.isOpening && !enumC1055oOooooOooo.isDragging) {
                    smartRefreshLayout.m12171OOoOOOoO(enumC1055oOooooOooo2);
                    return;
                }
                EnumC1055oOooooOooo enumC1055oOooooOooo3 = smartRefreshLayout.f13785oO00ooO00o;
                if (enumC1055oOooooOooo3 != smartRefreshLayout.f13804ooO00ooO00) {
                    smartRefreshLayout.setViceState(enumC1055oOooooOooo3);
                }
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$oOooOęoOooOၑę */
    public class C5485oOooOoOooO extends AnimatorListenerAdapter {

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ boolean f13838oOOoooOOoo;

        public C5485oOooOoOooO(boolean z) {
            this.f13838oOOoooOOoo = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f13838oOOoooOOoo);
            }
        }
    }

    /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$oOoooĚoOoooюĚ */
    public class C5486oOooooOooo extends AnimatorListenerAdapter {

        /* renamed from: oOOooşoOOooವş */
        public final /* synthetic */ boolean f13840oOOoooOOoo;

        public C5486oOooooOooo(boolean z) {
            this.f13840oOOoooOOoo = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f13788oO0OooO0Oo = System.currentTimeMillis();
                SmartRefreshLayout.this.m12171OOoOOOoO(EnumC1055oOooooOooo.Refreshing);
                SmartRefreshLayout.this.getClass();
                SmartRefreshLayout.this.getClass();
                SmartRefreshLayout.this.m12164O0oOOO0oOO(3000);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = smartRefreshLayout.f13782o0ooo0oo;
                if (interfaceC6331oOooOoOooO != null) {
                    float f = smartRefreshLayout.f13775o0o0Oo0o0O;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout.f13770o0Oo0o0Oo0;
                    }
                    interfaceC6331oOooOoOooO.mo12141O00ooO00oo(smartRefreshLayout, smartRefreshLayout.f13770o0Oo0o0Oo0, (int) f);
                }
                SmartRefreshLayout.this.getClass();
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    /* renamed from: O0OooūO0Oooېū */
    public ValueAnimator m12159O0OooO0Ooo(int i, int i2, Interpolator interpolator, int i3) {
        if (this.f13716O000oO000o == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.f13802oOOooOOo;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f13802oOOooOOo.cancel();
            this.f13802oOOooOOo = null;
        }
        this.f13800oOOo0oOOo0 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f13716O000oO000o, i);
        this.f13802oOOooOOo = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i3);
        this.f13802oOOooOOo.setInterpolator(interpolator);
        this.f13802oOOooOOo.addListener(new oOoOoOoO());
        this.f13802oOOooOOo.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: O0oo̙O0oo२̙.oOooOęoOooOၑę
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f1182oOOoooOOoo.f13787oO0OOoO0OO.mo12178O000oO000o(((Integer) valueAnimator2.getAnimatedValue()).intValue(), false);
            }
        });
        this.f13802oOOooOOo.setStartDelay(i2);
        this.f13802oOOooOOo.start();
        return this.f13802oOOooOOo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void m12160O0o00O0o00(float f) {
        EnumC1055oOooooOooo enumC1055oOooooOooo;
        if (this.f13802oOOooOOo == null) {
            if (f > 0.0f && ((enumC1055oOooooOooo = this.f13785oO00ooO00o) == EnumC1055oOooooOooo.Refreshing || enumC1055oOooooOooo == EnumC1055oOooooOooo.TwoLevel)) {
                this.f13800oOOo0oOOo0 = new O0O0oO0O0o(f, this.f13770o0Oo0o0Oo0);
                return;
            }
            if (f < 0.0f && (this.f13785oO00ooO00o == EnumC1055oOooooOooo.Loading || ((this.f13748Ooo0oOoo0o && this.f13759o00OOo00OO && this.f13760o00Ooo00Oo && m12167O0oooO0ooo(this.f13745OoOoOoOo)) || (this.f13752OooooOoooo && !this.f13759o00OOo00OO && m12167O0oooO0ooo(this.f13745OoOoOoOo) && this.f13785oO00ooO00o != EnumC1055oOooooOooo.Refreshing)))) {
                this.f13800oOOo0oOOo0 = new O0O0oO0O0o(f, -this.f13771o0OoOo0OoO);
            } else if (this.f13716O000oO000o == 0 && this.f13750Oooo0Oooo0) {
                this.f13800oOOo0oOOo0 = new O0O0oO0O0o(f, 0);
            }
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public p192o00o00.O00ooO00oo m12161O0o0OO0o0O(int i) {
        return m12162O0o0oO0o0o(i, true, false);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public p192o00o00.O00ooO00oo m12162O0o0oO0o0o(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        O000oO000o o000oO000o = new O000oO000o(i2, z2, z);
        if (i3 > 0) {
            this.f13784oO00OoO00O.postDelayed(o000oO000o, i3);
            return this;
        }
        o000oO000o.run();
        return this;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public p192o00o00.O00ooO00oo m12163O0oO0O0oO0() {
        return m12162O0o0oO0o0o(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f13788oO0OooO0Oo))), 300) << 16, true, true);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public p192o00o00.O00ooO00oo m12164O0oOOO0oOO(int i) {
        return m12165O0oOoO0oOo(i, true, Boolean.FALSE);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public p192o00o00.O00ooO00oo m12165O0oOoO0oOo(int i, boolean z, Boolean bool) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        oOOoooOOoo oooooooooo = new oOOoooOOoo(i2, bool, z);
        if (i3 > 0) {
            this.f13784oO00OoO00O.postDelayed(oooooooooo, i3);
            return this;
        }
        oooooooooo.run();
        return this;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public p192o00o00.O00ooO00oo m12166O0oo0O0oo0() {
        return m12165O0oOoO0oOo(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f13788oO0OooO0Oo))), 300) << 16, true, Boolean.TRUE);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public boolean m12167O0oooO0ooo(boolean z) {
        return z && !this.f13751OoooOOoooO;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public boolean m12168O0ooO0oo(int i) {
        if (i == 0) {
            if (this.f13802oOOooOOo != null) {
                EnumC1055oOooooOooo enumC1055oOooooOooo = this.f13785oO00ooO00o;
                if (enumC1055oOooooOooo.isFinishing || enumC1055oOooooOooo == EnumC1055oOooooOooo.TwoLevelReleased || enumC1055oOooooOooo == EnumC1055oOooooOooo.RefreshReleased || enumC1055oOooooOooo == EnumC1055oOooooOooo.LoadReleased) {
                    return true;
                }
                if (enumC1055oOooooOooo == EnumC1055oOooooOooo.PullDownCanceled) {
                    this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullDownToRefresh);
                } else if (enumC1055oOooooOooo == EnumC1055oOooooOooo.PullUpCanceled) {
                    this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullUpToLoad);
                }
                this.f13802oOOooOOo.setDuration(0L);
                this.f13802oOOooOOo.cancel();
                this.f13802oOOooOOo = null;
            }
            this.f13800oOOo0oOOo0 = null;
        }
        return this.f13802oOOooOOo != null;
    }

    /* renamed from: OOOoźOOOoօź */
    public boolean m12169OOOoOOOo(boolean z, InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO) {
        return z || this.f13751OoooOOoooO || interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1664O00ooO00oo;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public void m12170OOo0OOo0(float f) {
        EnumC1055oOooooOooo enumC1055oOooooOooo;
        float f2 = (!this.f13766o0OO0o0OO0 || this.f13755o000Oo000O || f >= 0.0f || this.f13786oO0O0oO0O0.mo1732O000oO000o()) ? f : 0.0f;
        if (f2 > this.f13721O0OooO0Ooo * 5 && getTag() == null && getTag(R$id.srl_tag) == null) {
            float f3 = this.f13725O0oO0O0oO0;
            int i = this.f13721O0OooO0Ooo;
            if (f3 < i / 6.0f && this.f13724O0o0oO0o0o < i / 16.0f) {
                Toast.makeText(getContext(), "不要再拉了，臣妾做不到啊！", 0).show();
                setTag(R$id.srl_tag, "不要再拉了，臣妾做不到啊！");
            }
        }
        EnumC1055oOooooOooo enumC1055oOooooOooo2 = this.f13785oO00ooO00o;
        if (enumC1055oOooooOooo2 == EnumC1055oOooooOooo.TwoLevel && f2 > 0.0f) {
            this.f13787oO0OOoO0OO.mo12178O000oO000o(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (enumC1055oOooooOooo2 == EnumC1055oOooooOooo.Refreshing && f2 >= 0.0f) {
            int i2 = this.f13770o0Oo0o0Oo0;
            if (f2 < i2) {
                this.f13787oO0OOoO0OO.mo12178O000oO000o((int) f2, true);
            } else {
                float f4 = this.f13775o0o0Oo0o0O;
                if (f4 < 10.0f) {
                    f4 *= i2;
                }
                double d = f4 - i2;
                int iMax = Math.max((this.f13721O0OooO0Ooo * 4) / 3, getHeight());
                int i3 = this.f13770o0Oo0o0Oo0;
                double d2 = iMax - i3;
                double dMax = Math.max(0.0f, (f2 - i3) * this.f13726O0oOOO0oOO);
                double d3 = -dMax;
                if (d2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                    d2 = 1.0d;
                }
                this.f13787oO0OOoO0OO.mo12178O000oO000o(((int) Math.min(d * (1.0d - Math.pow(100.0d, d3 / d2)), dMax)) + this.f13770o0Oo0o0Oo0, true);
            }
        } else if (f2 < 0.0f && (enumC1055oOooooOooo2 == EnumC1055oOooooOooo.Loading || ((this.f13748Ooo0oOoo0o && this.f13759o00OOo00OO && this.f13760o00Ooo00Oo && m12167O0oooO0ooo(this.f13745OoOoOoOo)) || (this.f13752OooooOoooo && !this.f13759o00OOo00OO && m12167O0oooO0ooo(this.f13745OoOoOoOo))))) {
            int i4 = this.f13771o0OoOo0OoO;
            if (f2 > (-i4)) {
                this.f13787oO0OOoO0OO.mo12178O000oO000o((int) f2, true);
            } else {
                float f5 = this.f13777o0oO0o0oO0;
                if (f5 < 10.0f) {
                    f5 *= i4;
                }
                double d4 = f5 - i4;
                int iMax2 = Math.max((this.f13721O0OooO0Ooo * 4) / 3, getHeight());
                int i5 = this.f13771o0OoOo0OoO;
                double d5 = iMax2 - i5;
                double d6 = -Math.min(0.0f, (i5 + f2) * this.f13726O0oOOO0oOO);
                double d7 = -d6;
                if (d5 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                    d5 = 1.0d;
                }
                this.f13787oO0OOoO0OO.mo12178O000oO000o(((int) (-Math.min(d4 * (1.0d - Math.pow(100.0d, d7 / d5)), d6))) - this.f13771o0OoOo0OoO, true);
            }
        } else if (f2 >= 0.0f) {
            float f6 = this.f13775o0o0Oo0o0O;
            double d8 = f6 < 10.0f ? this.f13770o0Oo0o0Oo0 * f6 : f6;
            double dMax2 = Math.max(this.f13721O0OooO0Ooo / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.f13726O0oOOO0oOO * f2);
            double d9 = -dMax3;
            if (dMax2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                dMax2 = 1.0d;
            }
            this.f13787oO0OOoO0OO.mo12178O000oO000o((int) Math.min(d8 * (1.0d - Math.pow(100.0d, d9 / dMax2)), dMax3), true);
        } else {
            float f7 = this.f13777o0oO0o0oO0;
            double d10 = f7 < 10.0f ? this.f13771o0OoOo0OoO * f7 : f7;
            double dMax4 = Math.max(this.f13721O0OooO0Ooo / 2, getHeight());
            double d11 = -Math.min(0.0f, this.f13726O0oOOO0oOO * f2);
            double d12 = -d11;
            if (dMax4 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                dMax4 = 1.0d;
            }
            this.f13787oO0OOoO0OO.mo12178O000oO000o((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d12 / dMax4)), d11)), true);
        }
        if (!this.f13752OooooOoooo || this.f13759o00OOo00OO || !m12167O0oooO0ooo(this.f13745OoOoOoOo) || f2 >= 0.0f || (enumC1055oOooooOooo = this.f13785oO00ooO00o) == EnumC1055oOooooOooo.Refreshing || enumC1055oOooooOooo == EnumC1055oOooooOooo.Loading || enumC1055oOooooOooo == EnumC1055oOooooOooo.LoadFinish) {
            return;
        }
        if (this.f13761o00Oo00O) {
            this.f13800oOOo0oOOo0 = null;
            this.f13787oO0OOoO0OO.mo12183oOooooOooo(-this.f13771o0OoOo0OoO);
        }
        setStateDirectLoading(false);
        this.f13784oO00OoO00O.postDelayed(new Runnable() { // from class: O0oo̙O0oo२̙.oOoooĚoOoooюĚ
            @Override // java.lang.Runnable
            public final void run() {
                this.f1183oOOoooOOoo.m12161O0o0OO0o0O(2000);
            }
        }, this.f13720O0Oo0O0Oo0);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public void m12171OOoOOOoO(EnumC1055oOooooOooo enumC1055oOooooOooo) {
        EnumC1055oOooooOooo enumC1055oOooooOooo2 = this.f13785oO00ooO00o;
        if (enumC1055oOooooOooo2 == enumC1055oOooooOooo) {
            if (this.f13804ooO00ooO00 != enumC1055oOooooOooo2) {
                this.f13804ooO00ooO00 = enumC1055oOooooOooo2;
                return;
            }
            return;
        }
        this.f13785oO00ooO00o = enumC1055oOooooOooo;
        this.f13804ooO00ooO00 = enumC1055oOooooOooo;
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13782o0ooo0oo;
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13781o0ooOo0ooO;
        if (interfaceC6331oOooOoOooO != null) {
            interfaceC6331oOooOoOooO.mo2173O0OOoO0OOo(this, enumC1055oOooooOooo2, enumC1055oOooooOooo);
        }
        if (interfaceC6331oOooOoOooO2 != null) {
            interfaceC6331oOooOoOooO2.mo2173O0OOoO0OOo(this, enumC1055oOooooOooo2, enumC1055oOooooOooo);
        }
        if (enumC1055oOooooOooo == EnumC1055oOooooOooo.LoadFinish) {
            this.f13795oOO0oOO0 = false;
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public void m12172Oo00oOo00o() {
        EnumC1055oOooooOooo enumC1055oOooooOooo = this.f13785oO00ooO00o;
        if (enumC1055oOooooOooo == EnumC1055oOooooOooo.TwoLevel) {
            if (this.f13737Oo0o0Oo0o0 <= -1000 || this.f13716O000oO000o <= getHeight() / 2) {
                if (this.f13728O0oo0O0oo0) {
                    this.f13787oO0OOoO0OO.mo12180oOOoooOOoo();
                    return;
                }
                return;
            } else {
                ValueAnimator valueAnimatorMo12183oOooooOooo = this.f13787oO0OOoO0OO.mo12183oOooooOooo(getHeight());
                if (valueAnimatorMo12183oOooooOooo != null) {
                    valueAnimatorMo12183oOooooOooo.setDuration(this.f13719O0OOoO0OOo);
                    return;
                }
                return;
            }
        }
        EnumC1055oOooooOooo enumC1055oOooooOooo2 = EnumC1055oOooooOooo.Loading;
        if (enumC1055oOooooOooo == enumC1055oOooooOooo2 || (this.f13748Ooo0oOoo0o && this.f13759o00OOo00OO && this.f13760o00Ooo00Oo && this.f13716O000oO000o < 0 && m12167O0oooO0ooo(this.f13745OoOoOoOo))) {
            int i = this.f13716O000oO000o;
            int i2 = this.f13771o0OoOo0OoO;
            if (i < (-i2)) {
                this.f13787oO0OOoO0OO.mo12183oOooooOooo(-i2);
                return;
            } else {
                if (i > 0) {
                    this.f13787oO0OOoO0OO.mo12183oOooooOooo(0);
                    return;
                }
                return;
            }
        }
        EnumC1055oOooooOooo enumC1055oOooooOooo3 = this.f13785oO00ooO00o;
        EnumC1055oOooooOooo enumC1055oOooooOooo4 = EnumC1055oOooooOooo.Refreshing;
        if (enumC1055oOooooOooo3 == enumC1055oOooooOooo4) {
            int i3 = this.f13716O000oO000o;
            int i4 = this.f13770o0Oo0o0Oo0;
            if (i3 > i4) {
                this.f13787oO0OOoO0OO.mo12183oOooooOooo(i4);
                return;
            } else {
                if (i3 < 0) {
                    this.f13787oO0OOoO0OO.mo12183oOooooOooo(0);
                    return;
                }
                return;
            }
        }
        if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.PullDownToRefresh) {
            this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullDownCanceled);
            return;
        }
        if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.PullUpToLoad) {
            this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.PullUpCanceled);
            return;
        }
        if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.ReleaseToRefresh) {
            this.f13787oO0OOoO0OO.mo12179O00ooO00oo(enumC1055oOooooOooo4);
            return;
        }
        if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.ReleaseToLoad) {
            this.f13787oO0OOoO0OO.mo12179O00ooO00oo(enumC1055oOooooOooo2);
            return;
        }
        if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.ReleaseToTwoLevel) {
            this.f13787oO0OOoO0OO.mo12179O00ooO00oo(EnumC1055oOooooOooo.TwoLevelReleased);
            return;
        }
        if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.RefreshReleased) {
            if (this.f13802oOOooOOo == null) {
                this.f13787oO0OOoO0OO.mo12183oOooooOooo(this.f13770o0Oo0o0Oo0);
            }
        } else if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.LoadReleased) {
            if (this.f13802oOOooOOo == null) {
                this.f13787oO0OOoO0OO.mo12183oOooooOooo(-this.f13771o0OoOo0OoO);
            }
        } else if (enumC1055oOooooOooo3 == EnumC1055oOooooOooo.LoadFinish) {
            Log.d("SmartRefreshLayout", "overSpinner 时 LoadFinish 状态无任何操作即可");
        } else if (this.f13716O000oO000o != 0) {
            this.f13787oO0OOoO0OO.mo12183oOooooOooo(0);
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public p192o00o00.O00ooO00oo m12173Oo0OOOo0OO(boolean z) {
        EnumC1055oOooooOooo enumC1055oOooooOooo = this.f13785oO00ooO00o;
        if (enumC1055oOooooOooo == EnumC1055oOooooOooo.Refreshing && z) {
            m12166O0oo0O0oo0();
            return this;
        }
        if (enumC1055oOooooOooo == EnumC1055oOooooOooo.Loading && z) {
            m12163O0oO0O0oO0();
            return this;
        }
        if (this.f13759o00OOo00OO != z) {
            this.f13759o00OOo00OO = z;
            InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13781o0ooOo0ooO;
            if (interfaceC6331oOooOoOooO instanceof p192o00o00.oOoOoOoO) {
                if (((p192o00o00.oOoOoOoO) interfaceC6331oOooOoOooO).mo12148oOooOoOooO(z)) {
                    this.f13760o00Ooo00Oo = true;
                    if (this.f13759o00OOo00OO && this.f13748Ooo0oOoo0o && this.f13716O000oO000o > 0 && this.f13781o0ooOo0ooO.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1668oOOoooOOoo && m12167O0oooO0ooo(this.f13745OoOoOoOo) && m12169OOOoOOOo(this.f13742OoOO0OoOO0, this.f13782o0ooo0oo)) {
                        this.f13781o0ooOo0ooO.getView().setTranslationY(this.f13716O000oO000o);
                        return this;
                    }
                } else {
                    this.f13760o00Ooo00Oo = false;
                    new RuntimeException("Footer:" + this.f13781o0ooOo0ooO + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public boolean m12174Oo0OoOo0Oo(float f) {
        if (f == 0.0f) {
            f = this.f13737Oo0o0Oo0o0;
        }
        if (Math.abs(f) > this.f13735Oo0OOOo0OO) {
            int i = this.f13716O000oO000o;
            if (i * f < 0.0f) {
                EnumC1055oOooooOooo enumC1055oOooooOooo = this.f13785oO00ooO00o;
                if (enumC1055oOooooOooo == EnumC1055oOooooOooo.Refreshing || enumC1055oOooooOooo == EnumC1055oOooooOooo.Loading || (i < 0 && this.f13759o00OOo00OO)) {
                    this.f13800oOOo0oOOo0 = new O0OOoO0OOo(f).m12177oOooOoOooO();
                    return true;
                }
                if (enumC1055oOooooOooo.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.f13750Oooo0Oooo0 && (this.f13745OoOoOoOo || this.f13753OoooOooo)) || ((this.f13785oO00ooO00o == EnumC1055oOooooOooo.Loading && i >= 0) || (this.f13752OooooOoooo && m12167O0oooO0ooo(this.f13745OoOoOoOo))))) || (f > 0.0f && ((this.f13750Oooo0Oooo0 && this.f13742OoOO0OoOO0) || this.f13753OoooOooo || (this.f13785oO00ooO00o == EnumC1055oOooooOooo.Refreshing && this.f13716O000oO000o <= 0)))) {
                this.f13797oOOOOoOOOO = false;
                this.f13738Oo0oOOo0oO.fling(0, 0, 0, (int) (-f), 0, 0, C.RATE_UNSET_INT, Integer.MAX_VALUE);
                this.f13738Oo0oOOo0oO.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f13738Oo0oOOo0oO.getCurrY();
        if (this.f13738Oo0oOOo0oO.computeScrollOffset()) {
            int finalY = this.f13738Oo0oOOo0oO.getFinalY();
            if ((finalY >= 0 || !((this.f13742OoOO0OoOO0 || this.f13753OoooOooo) && this.f13786oO0O0oO0O0.mo1736O0Oo0O0Oo0())) && (finalY <= 0 || !((this.f13745OoOoOoOo || this.f13753OoooOooo) && this.f13786oO0O0oO0O0.mo1732O000oO000o()))) {
                this.f13797oOOOOoOOOO = true;
                invalidate();
            } else {
                if (this.f13797oOOOOoOOOO) {
                    m12160O0o00O0o00(finalY > 0 ? -this.f13738Oo0oOOo0oO.getCurrVelocity() : this.f13738Oo0oOOo0oO.getCurrVelocity());
                }
                this.f13738Oo0oOOo0oO.forceFinished(true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:345:0x00e8, code lost:
    
        if (r2.isFooter == false) goto L347;
     */
    /* JADX WARN: Removed duplicated region for block: B:338:0x00d8  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        InterfaceC6332oOooooOooo interfaceC6332oOooooOooo = this.f13786oO0O0oO0O0;
        View view2 = interfaceC6332oOooooOooo != null ? interfaceC6332oOooooOooo.getView() : null;
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13782o0ooo0oo;
        if (interfaceC6331oOooOoOooO != null && interfaceC6331oOooOoOooO.getView() == view) {
            if (!m12167O0oooO0ooo(this.f13742OoOO0OoOO0) || (!this.f13749OooOoOooOo && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.f13716O000oO000o, view.getTop());
                int i = this.f13789oO0o0oO0o0;
                if (i != 0 && (paint2 = this.f13783oO000oO000) != null) {
                    paint2.setColor(i);
                    if (this.f13782o0ooo0oo.getSpinnerStyle().f1669oOoOoOoO) {
                        iMax = view.getBottom();
                    } else if (this.f13782o0ooo0oo.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1668oOOoooOOoo) {
                        iMax = view.getBottom() + this.f13716O000oO000o;
                    }
                    int i2 = iMax;
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), i2, this.f13783oO000oO000);
                    iMax = i2;
                }
                if ((this.f13743OoOoOOoOoO && this.f13782o0ooo0oo.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1664O00ooO00oo) || this.f13782o0ooo0oo.getSpinnerStyle().f1669oOoOoOoO) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13781o0ooOo0ooO;
        if (interfaceC6331oOooOoOooO2 != null && interfaceC6331oOooOoOooO2.getView() == view) {
            if (!m12167O0oooO0ooo(this.f13745OoOoOoOo) || (!this.f13749OooOoOooOo && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f13716O000oO000o, view.getBottom());
                int i3 = this.f13792oO0ooO0o;
                if (i3 != 0 && (paint = this.f13783oO000oO000) != null) {
                    paint.setColor(i3);
                    if (this.f13781o0ooOo0ooO.getSpinnerStyle().f1669oOoOoOoO) {
                        iMin = view.getTop();
                    } else if (this.f13781o0ooOo0ooO.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1668oOOoooOOoo) {
                        iMin = view.getTop() + this.f13716O000oO000o;
                    }
                    int i4 = iMin;
                    canvas.drawRect(0.0f, i4, getWidth(), view.getBottom(), this.f13783oO000oO000);
                    iMin = i4;
                }
                if ((this.f13744OoOooOoOoo && this.f13781o0ooOo0ooO.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1664O00ooO00oo) || this.f13781o0ooOo0ooO.getSpinnerStyle().f1669oOoOoOoO) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // p192o00o00.O00ooO00oo
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f13768o0OOoo0OOo.getNestedScrollAxes();
    }

    @Nullable
    public p192o00o00.oOoOoOoO getRefreshFooter() {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13781o0ooOo0ooO;
        if (interfaceC6331oOooOoOooO instanceof p192o00o00.oOoOoOoO) {
            return (p192o00o00.oOoOoOoO) interfaceC6331oOooOoOooO;
        }
        return null;
    }

    @Nullable
    public p192o00o00.oOOoooOOoo getRefreshHeader() {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13782o0ooo0oo;
        if (interfaceC6331oOooOoOooO instanceof p192o00o00.oOOoooOOoo) {
            return (p192o00o00.oOOoooOOoo) interfaceC6331oOooOoOooO;
        }
        return null;
    }

    @NonNull
    public EnumC1055oOooooOooo getState() {
        return this.f13785oO00ooO00o;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        if (this.f13756o000oo000o) {
            return this.f13753OoooOooo || this.f13742OoOO0OoOO0 || this.f13745OoOoOoOo;
        }
        return false;
    }

    @Override // p192o00o00.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public p192o00o00.O00ooO00oo mo12175oOooOoOooO(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO;
        super.onAttachedToWindow();
        boolean z = true;
        this.f13793oOO00oOO00 = true;
        if (!isInEditMode()) {
            if (this.f13781o0ooOo0ooO != null) {
                if (!this.f13745OoOoOoOo && this.f13762o00o0o00o0) {
                    z = false;
                }
                this.f13745OoOoOoOo = z;
            }
            if (this.f13786oO0O0oO0O0 == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13782o0ooo0oo;
                    if ((interfaceC6331oOooOoOooO2 == null || childAt != interfaceC6331oOooOoOooO2.getView()) && ((interfaceC6331oOooOoOooO = this.f13781o0ooOo0ooO) == null || childAt != interfaceC6331oOooOoOooO.getView())) {
                        this.f13786oO0O0oO0O0 = new p083OOo0OOo0.oOooOoOooO(childAt);
                    }
                }
            }
            if (this.f13786oO0O0oO0O0 == null) {
                int iM1611oOoOoOoO = p078OOOoOOOo.oOoOoOoO.m1611oOoOoOoO(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R$string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                p083OOo0OOo0.oOooOoOooO oooooooooo = new p083OOo0OOo0.oOooOoOooO(textView);
                this.f13786oO0O0oO0O0 = oooooooooo;
                oooooooooo.getView().setPadding(iM1611oOoOoOoO, iM1611oOoOoOoO, iM1611oOoOoOoO, iM1611oOoOoOoO);
            }
            View viewFindViewById = findViewById(this.f13731OOOoOOOo);
            View viewFindViewById2 = findViewById(this.f13732OOo0OOo0);
            this.f13786oO0O0oO0O0.mo1735O0OOoO0OOo(this.f13764o0O0Oo0O0O);
            this.f13786oO0O0oO0O0.mo1744oOooooOooo(this.f13755o000Oo000O);
            this.f13786oO0O0oO0O0.mo1733O00ooO00oo(this.f13787oO0OOoO0OO, viewFindViewById, viewFindViewById2);
            if (this.f13716O000oO000o != 0) {
                m12171OOoOOOoO(EnumC1055oOooooOooo.None);
                InterfaceC6332oOooooOooo interfaceC6332oOooooOooo = this.f13786oO0O0oO0O0;
                this.f13716O000oO000o = 0;
                interfaceC6332oOooooOooo.mo1741oOOoooOOoo(0, this.f13733OOoOOOoO, this.f13734Oo00oOo00o);
            }
        }
        int[] iArr = this.f13739OoO0OOoO0O;
        if (iArr != null) {
            InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO3 = this.f13782o0ooo0oo;
            if (interfaceC6331oOooOoOooO3 != null) {
                interfaceC6331oOooOoOooO3.setPrimaryColors(iArr);
            }
            InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO4 = this.f13781o0ooOo0ooO;
            if (interfaceC6331oOooOoOooO4 != null) {
                interfaceC6331oOooOoOooO4.setPrimaryColors(this.f13739OoO0OOoO0O);
            }
        }
        InterfaceC6332oOooooOooo interfaceC6332oOooooOooo2 = this.f13786oO0O0oO0O0;
        if (interfaceC6332oOooooOooo2 != null) {
            super.bringChildToFront(interfaceC6332oOooooOooo2.getView());
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO5 = this.f13782o0ooo0oo;
        if (interfaceC6331oOooOoOooO5 != null && interfaceC6331oOooOoOooO5.getSpinnerStyle().f1671oOooooOooo) {
            super.bringChildToFront(this.f13782o0ooo0oo.getView());
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO6 = this.f13781o0ooOo0ooO;
        if (interfaceC6331oOooOoOooO6 == null || !interfaceC6331oOooOoOooO6.getSpinnerStyle().f1671oOooooOooo) {
            return;
        }
        super.bringChildToFront(this.f13781o0ooOo0ooO.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f13793oOO00oOO00 = false;
        this.f13762o00o0o00o0 = true;
        this.f13800oOOo0oOOo0 = null;
        ValueAnimator valueAnimator = this.f13802oOOooOOo;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f13802oOOooOOo.removeAllUpdateListeners();
            this.f13802oOOooOOo.setDuration(0L);
            this.f13802oOOooOOo.cancel();
            this.f13802oOOooOOo = null;
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13782o0ooo0oo;
        if (interfaceC6331oOooOoOooO != null && this.f13785oO00ooO00o == EnumC1055oOooooOooo.Refreshing) {
            interfaceC6331oOooOoOooO.mo12147oOooooOooo(this, false);
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13781o0ooOo0ooO;
        if (interfaceC6331oOooOoOooO2 != null && this.f13785oO00ooO00o == EnumC1055oOooooOooo.Loading) {
            interfaceC6331oOooOoOooO2.mo12147oOooooOooo(this, false);
        }
        if (this.f13716O000oO000o != 0) {
            this.f13787oO0OOoO0OO.mo12178O000oO000o(0, true);
        }
        EnumC1055oOooooOooo enumC1055oOooooOooo = this.f13785oO00ooO00o;
        EnumC1055oOooooOooo enumC1055oOooooOooo2 = EnumC1055oOooooOooo.None;
        if (enumC1055oOooooOooo != enumC1055oOooooOooo2) {
            m12171OOoOOOoO(enumC1055oOooooOooo2);
        }
        Handler handler = this.f13784oO00OoO00O;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f13795oOO0oOO0 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x004d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L9e
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = p078OOOoOOOo.oOoOoOoO.m1603O000oO000o(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = r7
            goto L30
        L24:
            boolean r7 = r9 instanceof p192o00o00.InterfaceC6331oOooOoOooO
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2e
            r6 = r8
            goto L2f
        L2e:
            r6 = r3
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            OOo0̡OOo0హ̡.oOooOęoOooOၑę r4 = new OOo0̡OOo0హ̡.oOooOęoOooOၑę
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f13786oO0O0oO0O0 = r4
            if (r5 != r8) goto L48
            if (r0 != r1) goto L46
        L44:
            r1 = r3
            goto L4f
        L46:
            r7 = r2
            goto L44
        L48:
            if (r0 != r7) goto L4d
            r1 = r2
            r7 = r8
            goto L4f
        L4d:
            r1 = r2
            r7 = r1
        L4f:
            r4 = r3
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r7) goto L65
            if (r1 != r2) goto L65
            o00̚o00ڐ̚.oOooOęoOooOၑę r6 = r11.f13782o0ooo0oo
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof p192o00o00.oOOoooOOoo
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof p192o00o00.oOoOoOoO
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.f13745OoOoOoOo
            if (r6 != 0) goto L78
            boolean r6 = r11.f13762o00o0o00o0
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = r3
            goto L79
        L78:
            r6 = r8
        L79:
            r11.f13745OoOoOoOo = r6
            boolean r6 = r5 instanceof p192o00o00.oOoOoOoO
            if (r6 == 0) goto L82
            o00̚o00ڐ̚.oOoOŞoOoO๓Ş r5 = (p192o00o00.oOoOoOoO) r5
            goto L88
        L82:
            com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.f13781o0ooOo0ooO = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof p192o00o00.oOOoooOOoo
            if (r6 == 0) goto L92
            o00̚o00ڐ̚.oOOooşoOOooವş r5 = (p192o00o00.oOOoooOOoo) r5
            goto L98
        L92:
            com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.f13782o0ooo0oo = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = super.getChildAt(i5);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R$id.srl_tag))) {
                InterfaceC6332oOooooOooo interfaceC6332oOooooOooo = this.f13786oO0O0oO0O0;
                if (interfaceC6332oOooooOooo != null && interfaceC6332oOooooOooo.getView() == childAt) {
                    boolean z2 = isInEditMode() && this.f13749OooOoOooOo && m12167O0oooO0ooo(this.f13742OoOO0OoOO0) && this.f13782o0ooo0oo != null;
                    View view = this.f13786oO0O0oO0O0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f13715oOo00oOo00;
                    int i6 = marginLayoutParams.leftMargin + paddingLeft;
                    int i7 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i6;
                    int measuredHeight = view.getMeasuredHeight() + i7;
                    if (z2 && m12169OOOoOOOo(this.f13746Ooo00Ooo00, this.f13782o0ooo0oo)) {
                        int i8 = this.f13770o0Oo0o0Oo0;
                        i7 += i8;
                        measuredHeight += i8;
                    }
                    view.layout(i6, i7, measuredWidth, measuredHeight);
                }
                InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13782o0ooo0oo;
                if (interfaceC6331oOooOoOooO != null && interfaceC6331oOooOoOooO.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.f13749OooOoOooOo && m12167O0oooO0ooo(this.f13742OoOO0OoOO0);
                    View view2 = this.f13782o0ooo0oo.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f13715oOo00oOo00;
                    int i9 = marginLayoutParams2.leftMargin;
                    int i10 = marginLayoutParams2.topMargin + this.f13774o0o00o0o00;
                    int measuredWidth2 = view2.getMeasuredWidth() + i9;
                    int measuredHeight2 = view2.getMeasuredHeight() + i10;
                    if (!z3 && this.f13782o0ooo0oo.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1668oOOoooOOoo) {
                        int i11 = this.f13770o0Oo0o0Oo0;
                        i10 -= i11;
                        measuredHeight2 -= i11;
                    }
                    view2.layout(i9, i10, measuredWidth2, measuredHeight2);
                }
                InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13781o0ooOo0ooO;
                if (interfaceC6331oOooOoOooO2 != null && interfaceC6331oOooOoOooO2.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.f13749OooOoOooOo && m12167O0oooO0ooo(this.f13745OoOoOoOo);
                    View view3 = this.f13781o0ooOo0ooO.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f13715oOo00oOo00;
                    p063OO0oOO0o.oOoOoOoO spinnerStyle = this.f13781o0ooOo0ooO.getSpinnerStyle();
                    int i12 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.f13776o0o0o0o0;
                    if (this.f13759o00OOo00OO && this.f13760o00Ooo00Oo && this.f13748Ooo0oOoo0o && this.f13786oO0O0oO0O0 != null && this.f13781o0ooOo0ooO.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1668oOOoooOOoo && m12167O0oooO0ooo(this.f13745OoOoOoOo)) {
                        View view4 = this.f13786oO0O0oO0O0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == p063OO0oOO0o.oOoOoOoO.f1666O0OOoO0OOo) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.f13776o0o0o0o0;
                    } else {
                        if (z4 || spinnerStyle == p063OO0oOO0o.oOoOoOoO.f1665O0O0oO0O0o || spinnerStyle == p063OO0oOO0o.oOoOoOoO.f1664O00ooO00oo) {
                            iMax = this.f13771o0OoOo0OoO;
                        } else if (spinnerStyle.f1669oOoOoOoO && this.f13716O000oO000o < 0) {
                            iMax = Math.max(m12167O0oooO0ooo(this.f13745OoOoOoOo) ? -this.f13716O000oO000o : 0, 0);
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i12, measuredHeight3, view3.getMeasuredWidth() + i12, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2 = isInEditMode() && this.f13749OooOoOooOo;
        int childCount = super.getChildCount();
        int i7 = 0;
        int measuredWidth = 0;
        int measuredHeight = 0;
        while (i7 < childCount) {
            View childAt = super.getChildAt(i7);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(R$id.srl_tag))) {
                z = z2;
            } else {
                InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13782o0ooo0oo;
                if (interfaceC6331oOooOoOooO == null || interfaceC6331oOooOoOooO.getView() != childAt) {
                    z = z2;
                    f = 10.0f;
                } else {
                    View view = this.f13782o0ooo0oo.getView();
                    f = 10.0f;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f13715oOo00oOo00;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int iMax = this.f13770o0Oo0o0Oo0;
                    oOooOoOooO oooooooooo = this.f13773o0Ooo0Oo;
                    z = z2;
                    if (oooooooooo.f1685oOooOoOooO < oOooOoOooO.f1676O0Oo0O0Oo0.f1685oOooOoOooO) {
                        int i8 = layoutParams.height;
                        if (i8 > 0) {
                            int i9 = i8 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            oOooOoOooO oooooooooo2 = oOooOoOooO.f1674O0O0oO0O0o;
                            if (oooooooooo.m1319oOooOoOooO(oooooooooo2)) {
                                this.f13770o0Oo0o0Oo0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.f13773o0Ooo0Oo = oooooooooo2;
                            }
                            iMax = i9;
                        } else if (i8 == -2 && (this.f13782o0ooo0oo.getSpinnerStyle() != p063OO0oOO0o.oOoOoOoO.f1666O0OOoO0OOo || !this.f13773o0Ooo0Oo.f1686oOooooOooo)) {
                            int iMax2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax2, Integer.MIN_VALUE));
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != iMax2) {
                                    oOooOoOooO oooooooooo3 = this.f13773o0Ooo0Oo;
                                    oOooOoOooO oooooooooo4 = oOooOoOooO.f1672O000oO000o;
                                    if (oooooooooo3.m1319oOooOoOooO(oooooooooo4)) {
                                        this.f13770o0Oo0o0Oo0 = measuredHeight2 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.f13773o0Ooo0Oo = oooooooooo4;
                                    }
                                }
                                iMax = -1;
                            }
                        }
                    }
                    if (this.f13782o0ooo0oo.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1666O0OOoO0OOo) {
                        iMax = View.MeasureSpec.getSize(i2);
                        i6 = -1;
                        i5 = 0;
                    } else {
                        if (!this.f13782o0ooo0oo.getSpinnerStyle().f1669oOoOoOoO || z) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            iMax = Math.max(0, m12167O0oooO0ooo(this.f13742OoOO0OoOO0) ? this.f13716O000oO000o : 0);
                        }
                        i6 = -1;
                    }
                    if (iMax != i6) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i5), 1073741824));
                    }
                    oOooOoOooO oooooooooo5 = this.f13773o0Ooo0Oo;
                    if (!oooooooooo5.f1686oOooooOooo) {
                        float f2 = this.f13775o0o0Oo0o0O;
                        if (f2 < 10.0f) {
                            f2 *= this.f13770o0Oo0o0Oo0;
                        }
                        this.f13773o0Ooo0Oo = oooooooooo5.m1320oOooooOooo();
                        this.f13782o0ooo0oo.mo12142O0O0oO0O0o(this.f13787oO0OOoO0OO, this.f13770o0Oo0o0Oo0, (int) f2);
                    }
                    if (z && m12167O0oooO0ooo(this.f13742OoOO0OoOO0)) {
                        measuredWidth += view.getMeasuredWidth();
                        measuredHeight += view.getMeasuredHeight();
                    }
                }
                InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO2 = this.f13781o0ooOo0ooO;
                if (interfaceC6331oOooOoOooO2 == null || interfaceC6331oOooOoOooO2.getView() != childAt) {
                    i3 = 0;
                } else {
                    View view2 = this.f13781o0ooOo0ooO.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f13715oOo00oOo00;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int iMax3 = this.f13771o0OoOo0OoO;
                    oOooOoOooO oooooooooo6 = this.f13772o0Oooo0Ooo;
                    if (oooooooooo6.f1685oOooOoOooO < oOooOoOooO.f1676O0Oo0O0Oo0.f1685oOooOoOooO) {
                        int i10 = layoutParams2.height;
                        if (i10 > 0) {
                            iMax3 = marginLayoutParams2.bottomMargin + i10 + marginLayoutParams2.topMargin;
                            oOooOoOooO oooooooooo7 = oOooOoOooO.f1674O0O0oO0O0o;
                            if (oooooooooo6.m1319oOooOoOooO(oooooooooo7)) {
                                this.f13771o0OoOo0OoO = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.f13772o0Oooo0Ooo = oooooooooo7;
                            }
                        } else if (i10 == -2 && (this.f13781o0ooOo0ooO.getSpinnerStyle() != p063OO0oOO0o.oOoOoOoO.f1666O0OOoO0OOo || !this.f13772o0Oooo0Ooo.f1686oOooooOooo)) {
                            int iMax4 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(iMax4, Integer.MIN_VALUE));
                            int measuredHeight3 = view2.getMeasuredHeight();
                            if (measuredHeight3 > 0) {
                                if (measuredHeight3 != iMax4) {
                                    oOooOoOooO oooooooooo8 = this.f13772o0Oooo0Ooo;
                                    oOooOoOooO oooooooooo9 = oOooOoOooO.f1672O000oO000o;
                                    if (oooooooooo8.m1319oOooOoOooO(oooooooooo9)) {
                                        this.f13771o0OoOo0OoO = measuredHeight3 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.f13772o0Oooo0Ooo = oooooooooo9;
                                    }
                                }
                                iMax3 = -1;
                            }
                        }
                    }
                    if (this.f13781o0ooOo0ooO.getSpinnerStyle() == p063OO0oOO0o.oOoOoOoO.f1666O0OOoO0OOo) {
                        iMax3 = View.MeasureSpec.getSize(i2);
                        i4 = -1;
                        i3 = 0;
                    } else {
                        if (!this.f13781o0ooOo0ooO.getSpinnerStyle().f1669oOoOoOoO || z) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            iMax3 = Math.max(0, m12167O0oooO0ooo(this.f13745OoOoOoOo) ? -this.f13716O000oO000o : 0);
                        }
                        i4 = -1;
                    }
                    if (iMax3 != i4) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax3 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i3), 1073741824));
                    }
                    oOooOoOooO oooooooooo10 = this.f13772o0Oooo0Ooo;
                    if (!oooooooooo10.f1686oOooooOooo) {
                        float f3 = this.f13777o0oO0o0oO0;
                        if (f3 < f) {
                            f3 *= this.f13771o0OoOo0OoO;
                        }
                        this.f13772o0Oooo0Ooo = oooooooooo10.m1320oOooooOooo();
                        this.f13781o0ooOo0ooO.mo12142O0O0oO0O0o(this.f13787oO0OOoO0OO, this.f13771o0OoOo0OoO, (int) f3);
                    }
                    if (z && m12167O0oooO0ooo(this.f13745OoOoOoOo)) {
                        measuredWidth += view2.getMeasuredWidth();
                        measuredHeight += view2.getMeasuredHeight();
                    }
                }
                InterfaceC6332oOooooOooo interfaceC6332oOooooOooo = this.f13786oO0O0oO0O0;
                if (interfaceC6332oOooooOooo != null && interfaceC6332oOooooOooo.getView() == childAt) {
                    View view3 = this.f13786oO0O0oO0O0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f13715oOo00oOo00;
                    view3.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || ((this.f13782o0ooo0oo == null || !m12167O0oooO0ooo(this.f13742OoOO0OoOO0) || !m12169OOOoOOOo(this.f13746Ooo00Ooo00, this.f13782o0ooo0oo)) ? i3 : 1) == 0) ? i3 : this.f13770o0Oo0o0Oo0) + ((!z || ((this.f13781o0ooOo0ooO == null || !m12167O0oooO0ooo(this.f13745OoOoOoOo) || !m12169OOOoOOOo(this.f13747Ooo0OOoo0O, this.f13781o0ooOo0ooO)) ? i3 : 1) == 0) ? i3 : this.f13771o0OoOo0OoO), layoutParams3.height));
                    measuredWidth += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    measuredHeight += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i7++;
            z2 = z;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(measuredWidth + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(measuredHeight + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i2));
        this.f13724O0o0oO0o0o = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f13767o0OOOo0OOO.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.f13795oOO0oOO0 && f2 > 0.0f) || m12174Oo0OoOo0Oo(-f2) || this.f13767o0OOOo0OOO.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.f13765o0O0oo0O0o;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.f13765o0O0oo0O0o)) {
                int i5 = this.f13765o0O0oo0O0o;
                this.f13765o0O0oo0O0o = 0;
                i4 = i5;
            } else {
                this.f13765o0O0oo0O0o -= i2;
                i4 = i2;
            }
            m12170OOo0OOo0(this.f13765o0O0oo0O0o);
        } else if (i2 > 0 && this.f13795oOO0oOO0) {
            int i6 = i3 - i2;
            this.f13765o0O0oo0O0o = i6;
            m12170OOo0OOo0(i6);
            i4 = i2;
        }
        this.f13767o0OOOo0OOO.dispatchNestedPreScroll(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        p102Oo00Oo00.O00ooO00oo o00ooO00oo;
        ViewParent parent;
        p102Oo00Oo00.O00ooO00oo o00ooO00oo2;
        boolean zDispatchNestedScroll = this.f13767o0OOOo0OOO.dispatchNestedScroll(i, i2, i3, i4, this.f13769o0OOo0OO);
        int i5 = i4 + this.f13769o0OOo0OO[1];
        if ((i5 < 0 && ((this.f13742OoOO0OoOO0 || this.f13753OoooOooo) && (this.f13765o0O0oo0O0o != 0 || (o00ooO00oo2 = this.f13764o0O0Oo0O0O) == null || o00ooO00oo2.mo1530oOooooOooo(this.f13786oO0O0oO0O0.getView())))) || (i5 > 0 && ((this.f13745OoOoOoOo || this.f13753OoooOooo) && (this.f13765o0O0oo0O0o != 0 || (o00ooO00oo = this.f13764o0O0Oo0O0O) == null || o00ooO00oo.mo1529oOooOoOooO(this.f13786oO0O0oO0O0.getView()))))) {
            EnumC1055oOooooOooo enumC1055oOooooOooo = this.f13804ooO00ooO00;
            if (enumC1055oOooooOooo == EnumC1055oOooooOooo.None || enumC1055oOooooOooo.isOpening) {
                this.f13787oO0OOoO0OO.mo12179O00ooO00oo(i5 > 0 ? EnumC1055oOooooOooo.PullUpToLoad : EnumC1055oOooooOooo.PullDownToRefresh);
                if (!zDispatchNestedScroll && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i6 = this.f13765o0O0oo0O0o - i5;
            this.f13765o0O0oo0O0o = i6;
            m12170OOo0OOo0(i6);
        }
        if (!this.f13795oOO0oOO0 || i2 >= 0) {
            return;
        }
        this.f13795oOO0oOO0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f13768o0OOoo0OOo.onNestedScrollAccepted(view, view2, i);
        this.f13767o0OOOo0OOO.startNestedScroll(i & 2);
        this.f13765o0O0oo0O0o = this.f13716O000oO000o;
        this.f13766o0OO0o0OO0 = true;
        m12168O0ooO0oo(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) {
            return this.f13753OoooOooo || this.f13742OoOO0OoOO0 || this.f13745OoOoOoOo;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        this.f13768o0OOoo0OOo.onStopNestedScroll(view);
        this.f13766o0OO0o0OO0 = false;
        this.f13765o0O0oo0O0o = 0;
        m12172Oo00oOo00o();
        this.f13767o0OOOo0OOO.stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (ViewCompat.isNestedScrollingEnabled(this.f13786oO0O0oO0O0.mo1734O0O0oO0O0o())) {
            this.f13729O0oooO0ooo = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f13756o000oo000o = z;
        this.f13767o0OOOo0OOO.setNestedScrollingEnabled(z);
    }

    public void setStateDirectLoading(boolean z) {
        EnumC1055oOooooOooo enumC1055oOooooOooo = this.f13785oO00ooO00o;
        EnumC1055oOooooOooo enumC1055oOooooOooo2 = EnumC1055oOooooOooo.Loading;
        if (enumC1055oOooooOooo != enumC1055oOooooOooo2) {
            this.f13788oO0OooO0Oo = System.currentTimeMillis();
            this.f13795oOO0oOO0 = true;
            m12171OOoOOOoO(enumC1055oOooooOooo2);
            m12161O0o0OO0o0O(2000);
            InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13781o0ooOo0ooO;
            if (interfaceC6331oOooOoOooO != null) {
                float f = this.f13777o0oO0o0oO0;
                if (f < 10.0f) {
                    f *= this.f13771o0OoOo0OoO;
                }
                interfaceC6331oOooOoOooO.mo12141O00ooO00oo(this, this.f13771o0OoOo0OoO, (int) f);
            }
        }
    }

    public void setStateLoading(boolean z) {
        C5485oOooOoOooO c5485oOooOoOooO = new C5485oOooOoOooO(z);
        m12171OOoOOOoO(EnumC1055oOooooOooo.LoadReleased);
        ValueAnimator valueAnimatorMo12183oOooooOooo = this.f13787oO0OOoO0OO.mo12183oOooooOooo(-this.f13771o0OoOo0OoO);
        if (valueAnimatorMo12183oOooooOooo != null) {
            valueAnimatorMo12183oOooooOooo.addListener(c5485oOooOoOooO);
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13781o0ooOo0ooO;
        if (interfaceC6331oOooOoOooO != null) {
            float f = this.f13777o0oO0o0oO0;
            if (f < 10.0f) {
                f *= this.f13771o0OoOo0OoO;
            }
            interfaceC6331oOooOoOooO.mo12146oOOoooOOoo(this, this.f13771o0OoOo0OoO, (int) f);
        }
        if (valueAnimatorMo12183oOooooOooo == null) {
            c5485oOooOoOooO.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        C5486oOooooOooo c5486oOooooOooo = new C5486oOooooOooo(z);
        m12171OOoOOOoO(EnumC1055oOooooOooo.RefreshReleased);
        ValueAnimator valueAnimatorMo12183oOooooOooo = this.f13787oO0OOoO0OO.mo12183oOooooOooo(this.f13770o0Oo0o0Oo0);
        if (valueAnimatorMo12183oOooooOooo != null) {
            valueAnimatorMo12183oOooooOooo.addListener(c5486oOooooOooo);
        }
        InterfaceC6331oOooOoOooO interfaceC6331oOooOoOooO = this.f13782o0ooo0oo;
        if (interfaceC6331oOooOoOooO != null) {
            float f = this.f13775o0o0Oo0o0O;
            if (f < 10.0f) {
                f *= this.f13770o0Oo0o0Oo0;
            }
            interfaceC6331oOooOoOooO.mo12146oOOoooOOoo(this, this.f13770o0Oo0o0Oo0, (int) f);
        }
        if (valueAnimatorMo12183oOooooOooo == null) {
            c5486oOooooOooo.onAnimationEnd(null);
        }
    }

    public void setViceState(EnumC1055oOooooOooo enumC1055oOooooOooo) {
        EnumC1055oOooooOooo enumC1055oOooooOooo2 = this.f13785oO00ooO00o;
        if (enumC1055oOooooOooo2.isDragging && enumC1055oOooooOooo2.isHeader != enumC1055oOooooOooo.isHeader) {
            m12171OOoOOOoO(EnumC1055oOooooOooo.None);
        }
        if (this.f13804ooO00ooO00 != enumC1055oOooooOooo) {
            this.f13804ooO00ooO00 = enumC1055oOooooOooo;
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13719O0OOoO0OOo = 300;
        this.f13720O0Oo0O0Oo0 = 300;
        this.f13726O0oOOO0oOO = 0.5f;
        this.f13727O0oOoO0oOo = 'n';
        this.f13731OOOoOOOo = -1;
        this.f13732OOo0OOo0 = -1;
        this.f13733OOoOOOoO = -1;
        this.f13734Oo00oOo00o = -1;
        this.f13742OoOO0OoOO0 = true;
        this.f13745OoOoOoOo = false;
        this.f13743OoOoOOoOoO = true;
        this.f13744OoOooOoOoo = true;
        this.f13746Ooo00Ooo00 = true;
        this.f13747Ooo0OOoo0O = true;
        this.f13748Ooo0oOoo0o = false;
        this.f13749OooOoOooOo = true;
        this.f13750Oooo0Oooo0 = true;
        this.f13753OoooOooo = false;
        this.f13752OooooOoooo = true;
        this.f13751OoooOOoooO = false;
        this.f13754o0000o0000 = true;
        this.f13757o000o000 = true;
        this.f13755o000Oo000O = true;
        this.f13756o000oo000o = true;
        this.f13758o00O0o00O0 = false;
        this.f13761o00Oo00O = false;
        this.f13759o00OOo00OO = false;
        this.f13760o00Ooo00Oo = false;
        this.f13762o00o0o00o0 = false;
        this.f13763o00ooo00oo = false;
        this.f13803oo000oo000 = false;
        this.f13769o0OOo0OO = new int[2];
        this.f13767o0OOOo0OOO = new NestedScrollingChildHelper(this);
        this.f13768o0OOoo0OOo = new NestedScrollingParentHelper(this);
        oOooOoOooO oooooooooo = oOooOoOooO.f1684oOoOoOoO;
        this.f13773o0Ooo0Oo = oooooooooo;
        this.f13772o0Oooo0Ooo = oooooooooo;
        this.f13775o0o0Oo0o0O = 2.5f;
        this.f13777o0oO0o0oO0 = 2.5f;
        this.f13779o0oOo0oO = 1.0f;
        this.f13778o0oOOo0oOO = 1.0f;
        this.f13780o0oo0o0oo0 = 0.16666667f;
        this.f13787oO0OOoO0OO = new O0Oo0O0Oo0();
        EnumC1055oOooooOooo enumC1055oOooooOooo = EnumC1055oOooooOooo.None;
        this.f13785oO00ooO00o = enumC1055oOooooOooo;
        this.f13804ooO00ooO00 = enumC1055oOooooOooo;
        this.f13788oO0OooO0Oo = 0L;
        this.f13789oO0o0oO0o0 = 0;
        this.f13792oO0ooO0o = 0;
        this.f13795oOO0oOO0 = false;
        this.f13794oOO0OoOO0O = 0L;
        this.f13796oOOO0oOOO0 = 0.0f;
        this.f13799oOOOoOOO = 0.0f;
        this.f13797oOOOOoOOOO = false;
        this.f13798oOOOooOOOo = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f13784oO00OoO00O = new Handler(Looper.getMainLooper());
        this.f13738Oo0oOOo0oO = new Scroller(context);
        this.f13741OoO0OoO0 = VelocityTracker.obtain();
        this.f13721O0OooO0Ooo = context.getResources().getDisplayMetrics().heightPixels;
        this.f13740OoO0oOoO0o = new p078OOOoOOOo.oOoOoOoO(p078OOOoOOOo.oOoOoOoO.f2143oOooooOooo);
        this.f13801oOOoooOOoo = viewConfiguration.getScaledTouchSlop();
        this.f13735Oo0OOOo0OO = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f13736Oo0OoOo0Oo = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f13771o0OoOo0OoO = p078OOOoOOOo.oOoOoOoO.m1611oOoOoOoO(60.0f);
        this.f13770o0Oo0o0Oo0 = p078OOOoOOOo.oOoOoOoO.m1611oOoOoOoO(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        this.f13726O0oOOO0oOO = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.f13726O0oOOO0oOO);
        this.f13775o0o0Oo0o0O = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f13775o0o0Oo0o0O);
        this.f13777o0oO0o0oO0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.f13777o0oO0o0oO0);
        this.f13779o0oOo0oO = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.f13779o0oOo0oO);
        this.f13778o0oOOo0oOO = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.f13778o0oOOo0oOO);
        this.f13742OoOO0OoOO0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.f13742OoOO0OoOO0);
        this.f13720O0Oo0O0Oo0 = typedArrayObtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.f13720O0Oo0O0Oo0);
        this.f13745OoOoOoOo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMore, this.f13745OoOoOoOo);
        this.f13770o0Oo0o0Oo0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderHeight, this.f13770o0Oo0o0Oo0);
        this.f13771o0OoOo0OoO = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterHeight, this.f13771o0OoOo0OoO);
        this.f13774o0o00o0o00 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.f13774o0o00o0o00);
        this.f13776o0o0o0o0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.f13776o0o0o0o0);
        this.f13758o00O0o00O0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f13758o00O0o00O0);
        this.f13761o00Oo00O = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.f13761o00Oo00O);
        this.f13746Ooo00Ooo00 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.f13746Ooo00Ooo00);
        this.f13747Ooo0OOoo0O = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.f13747Ooo0OOoo0O);
        this.f13749OooOoOooOo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.f13749OooOoOooOo);
        this.f13752OooooOoooo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.f13752OooooOoooo);
        this.f13750Oooo0Oooo0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.f13750Oooo0Oooo0);
        this.f13751OoooOOoooO = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.f13751OoooOOoooO);
        this.f13754o0000o0000 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.f13754o0000o0000);
        this.f13757o000o000 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.f13757o000o000);
        this.f13755o000Oo000O = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.f13755o000Oo000O);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.f13748Ooo0oOoo0o);
        this.f13748Ooo0oOoo0o = z;
        this.f13748Ooo0oOoo0o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z);
        this.f13743OoOoOOoOoO = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.f13743OoOoOOoOoO);
        this.f13744OoOooOoOoo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.f13744OoOooOoOoo);
        this.f13753OoooOooo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.f13753OoooOooo);
        this.f13731OOOoOOOo = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.f13731OOOoOOOo);
        this.f13732OOo0OOo0 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.f13732OOo0OOo0);
        this.f13733OOoOOOoO = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.f13733OOoOOOoO);
        this.f13734Oo00oOo00o = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.f13734Oo00oOo00o);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.f13756o000oo000o);
        this.f13756o000oo000o = z2;
        this.f13767o0OOOo0OOO.setNestedScrollingEnabled(z2);
        this.f13762o00o0o00o0 = this.f13762o00o0o00o0 || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.f13763o00ooo00oo = this.f13763o00ooo00oo || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.f13803oo000oo000 = this.f13803oo000oo000 || typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.f13773o0Ooo0Oo = typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlHeaderHeight) ? oOooOoOooO.f1676O0Oo0O0Oo0 : this.f13773o0Ooo0Oo;
        this.f13772o0Oooo0Ooo = typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_srlFooterHeight) ? oOooOoOooO.f1676O0Oo0O0Oo0 : this.f13772o0Oooo0Ooo;
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f13739OoO0OOoO0O = new int[]{color2, color};
            } else {
                this.f13739OoO0OOoO0O = new int[]{color2};
            }
        } else if (color != 0) {
            this.f13739OoO0OOoO0O = new int[]{0, color};
        }
        if (this.f13751OoooOOoooO && !this.f13762o00o0o00o0 && !this.f13745OoOoOoOo) {
            this.f13745OoOoOoOo = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: oOooOęoOooOၑę */
        public int f13805oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public p063OO0oOO0o.oOoOoOoO f13806oOooooOooo;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f13805oOooOoOooO = 0;
            this.f13806oOooooOooo = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.f13805oOooOoOooO = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f13805oOooOoOooO);
            if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.f13806oOooooOooo = p063OO0oOO0o.oOoOoOoO.f1667O0Oo0O0Oo0[typedArrayObtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, p063OO0oOO0o.oOoOoOoO.f1668oOOoooOOoo.f1670oOooOoOooO)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f13805oOooOoOooO = 0;
            this.f13806oOooooOooo = null;
        }
    }

    public static void setDefaultRefreshFooterCreator(@NonNull InterfaceC1152oOooooOooo interfaceC1152oOooooOooo) {
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull p102Oo00Oo00.oOoOoOoO oooooooo) {
    }

    public static void setDefaultRefreshInitializer(@NonNull p102Oo00Oo00.oOOoooOOoo oooooooooo) {
    }
}
