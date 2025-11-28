package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p026O0o0oO0o0o.C0891oOooooOooo;
import p031O0oO0O0oO0.O000oO000o;
import p038O0oo0O0oo0.oOoOoOoO;
import p040O0oooO0ooo.AbstractC0981OOoOOOoO;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p081OOo0OOo0.O00ooO00oo;
import p081OOo0OOo0.O0OOoO0OOo;

/* renamed from: com.airbnb.lottie.Ooo0OƗOoo0OઘƗ */
/* loaded from: classes3.dex */
public class C2442Ooo0OOoo0O extends Drawable implements Drawable.Callback, Animatable {

    /* renamed from: o00OOƧo00OOਹƧ */
    public static final boolean f7064o00OOo00OO;

    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public static final List f7065o00Ooo00Oo;

    /* renamed from: o00o0Ʃo00o0శƩ */
    public static final Executor f7066o00o0o00o0;

    /* renamed from: O000oŠO000o͗Š */
    public final O0OOoO0OOo f7067O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public boolean f7068O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean f7069O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean f7070O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public EnumC2443oOooooOooo f7071O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final ArrayList f7072O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public C0891oOooooOooo f7073O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public String f7074O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public p026O0o0oO0o0o.oOooOoOooO f7075O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public Map f7076O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public String f7077O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public final C2445OooOoOooOo f7078O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public boolean f7079O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public oOoOoOoO f7080O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public boolean f7081O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public int f7082OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public boolean f7083OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public boolean f7084OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public boolean f7085Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public boolean f7086Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public boolean f7087Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public o00Oo00O f7088Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public boolean f7089Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public Canvas f7090OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public Bitmap f7091OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public final Matrix f7092OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public Rect f7093OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public Paint f7094OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ */
    public Rect f7095OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ */
    public RectF f7096OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public Rect f7097Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public RectF f7098Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public RectF f7099Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ */
    public Matrix f7100OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ */
    public float[] f7101Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ */
    public EnumC2456oOooOoOooO f7102OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ */
    public boolean f7103OooooOoooo;

    /* renamed from: OoooƝOoooैƝ */
    public Matrix f7104OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ */
    public final ValueAnimator.AnimatorUpdateListener f7105o0000o0000;

    /* renamed from: o000OƢo000OཱƢ */
    public Handler f7106o000Oo000O;

    /* renamed from: o000oƣo000o০ƣ */
    public Runnable f7107o000oo000o;

    /* renamed from: o000ơo000ࠦơ */
    public final Semaphore f7108o000o000;

    /* renamed from: o00O0ƥo00O0υƥ */
    public final Runnable f7109o00O0o00O0;

    /* renamed from: o00OƦo00O॔Ʀ */
    public float f7110o00Oo00O;

    /* renamed from: oOOooşoOOooವş */
    public C2427O0OooO0Ooo f7111oOOoooOOoo;

    /* renamed from: com.airbnb.lottie.Ooo0OƗOoo0OઘƗ$oOooOęoOooOၑę */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo);
    }

    /* renamed from: com.airbnb.lottie.Ooo0OƗOoo0OઘƗ$oOoooĚoOoooюĚ */
    public enum EnumC2443oOooooOooo {
        NONE,
        PLAY,
        RESUME
    }

    static {
        f7064o00OOo00OO = Build.VERSION.SDK_INT <= 25;
        f7065o00Ooo00Oo = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        f7066o00o0o00o0 = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new O00ooO00oo());
    }

    public C2442Ooo0OOoo0O() {
        O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo();
        this.f7067O000oO000o = o0OOoO0OOo;
        this.f7068O00ooO00oo = true;
        this.f7069O0O0oO0O0o = false;
        this.f7070O0OOoO0OOo = false;
        this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
        this.f7072O0OooO0Ooo = new ArrayList();
        this.f7078O0oOoO0oOo = new C2445OooOoOooOo();
        this.f7079O0oo0O0oo0 = false;
        this.f7081O0ooO0oo = true;
        this.f7082OOOoOOOo = 255;
        this.f7087Oo0OoOo0Oo = false;
        this.f7088Oo0o0Oo0o0 = o00Oo00O.AUTOMATIC;
        this.f7089Oo0oOOo0oO = false;
        this.f7092OoO0OoO0 = new Matrix();
        this.f7101Oooo0Oooo0 = new float[9];
        this.f7103OooooOoooo = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.OoO0OƌOoO0Oҏƌ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2442Ooo0OOoo0O.m6007O0O0oO0O0o(this.f7051oOOoooOOoo, valueAnimator);
            }
        };
        this.f7105o0000o0000 = animatorUpdateListener;
        this.f7108o000o000 = new Semaphore(1);
        this.f7109o00O0o00O0 = new Runnable() { // from class: com.airbnb.lottie.OoOO0ƏOoOO0ҞƏ
            @Override // java.lang.Runnable
            public final void run() {
                C2442Ooo0OOoo0O.m6011O0o00O0o00(this.f7056oOOoooOOoo);
            }
        };
        this.f7110o00Oo00O = -3.4028235E38f;
        o0OOoO0OOo.addUpdateListener(animatorUpdateListener);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static /* synthetic */ void m6007O0O0oO0O0o(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, ValueAnimator valueAnimator) {
        if (c2442Ooo0OOoo0O.m6035OoOO0OoOO0()) {
            c2442Ooo0OOoo0O.invalidateSelf();
            return;
        }
        oOoOoOoO oooooooo = c2442Ooo0OOoo0O.f7080O0oooO0ooo;
        if (oooooooo != null) {
            oooooooo.mo753Oooo0Oooo0(c2442Ooo0OOoo0O.f7067O000oO000o.m1634O0o00O0o00());
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static /* synthetic */ void m6011O0o00O0o00(final C2442Ooo0OOoo0O c2442Ooo0OOoo0O) {
        oOoOoOoO oooooooo = c2442Ooo0OOoo0O.f7080O0oooO0ooo;
        if (oooooooo == null) {
            return;
        }
        try {
            c2442Ooo0OOoo0O.f7108o000o000.acquire();
            oooooooo.mo753Oooo0Oooo0(c2442Ooo0OOoo0O.f7067O000oO000o.m1634O0o00O0o00());
            if (f7064o00OOo00OO && c2442Ooo0OOoo0O.f7103OooooOoooo) {
                if (c2442Ooo0OOoo0O.f7106o000Oo000O == null) {
                    c2442Ooo0OOoo0O.f7106o000Oo000O = new Handler(Looper.getMainLooper());
                    c2442Ooo0OOoo0O.f7107o000oo000o = new Runnable() { // from class: com.airbnb.lottie.Oo0o0ƄOo0o0కƄ
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2442Ooo0OOoo0O.m6014O0oO0O0oO0(this.f7049oOOoooOOoo);
                        }
                    };
                }
                c2442Ooo0OOoo0O.f7106o000Oo000O.post(c2442Ooo0OOoo0O.f7107o000oo000o);
            }
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            c2442Ooo0OOoo0O.f7108o000o000.release();
            throw th;
        }
        c2442Ooo0OOoo0O.f7108o000o000.release();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static /* synthetic */ void m6014O0oO0O0oO0(C2442Ooo0OOoo0O c2442Ooo0OOoo0O) {
        Drawable.Callback callback = c2442Ooo0OOoo0O.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(c2442Ooo0OOoo0O);
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void m6021O0oo0O0oo0(Animator.AnimatorListener animatorListener) {
        this.f7067O000oO000o.addListener(animatorListener);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public boolean m6022O0oooO0ooo(Context context) {
        if (this.f7069O0O0oO0O0o) {
            return true;
        }
        return this.f7068O00ooO00oo && O000oO000o.m5936O00ooO00oo().mo278oOooOoOooO(context) == p025O0o0OO0o0O.oOooOoOooO.STANDARD_MOTION;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public void m6023O0ooO0oo(final O000oO000o o000oO000o, final Object obj, final p085OOoOOOoO.oOoOoOoO oooooooo) {
        oOoOoOoO oooooooo2 = this.f7080O0oooO0ooo;
        if (oooooooo2 == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.Oo00oƀOo00oરƀ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7042oOooOoOooO.m6023O0ooO0oo(o000oO000o, obj, oooooooo);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (o000oO000o == O000oO000o.f626oOoOoOoO) {
            oooooooo2.mo139oOoOoOoO(obj, oooooooo);
        } else if (o000oO000o.m530oOOoooOOoo() != null) {
            o000oO000o.m530oOOoooOOoo().mo139oOoOoOoO(obj, oooooooo);
        } else {
            List listM6065o0Oooo0Ooo = m6065o0Oooo0Ooo(o000oO000o);
            for (int i = 0; i < listM6065o0Oooo0Ooo.size(); i++) {
                ((O000oO000o) listM6065o0Oooo0Ooo.get(i)).m530oOOoooOOoo().mo139oOoOoOoO(obj, oooooooo);
            }
            zIsEmpty = true ^ listM6065o0Oooo0Ooo.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == o0000o0000.f7151OoOO0OoOO0) {
                m6091oOOOooOOOo(m6051o00O0o00O0());
            }
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public final void m6024OOOoOOOo() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            return;
        }
        oOoOoOoO oooooooo = new oOoOoOoO(this, AbstractC0981OOoOOOoO.m865oOooooOooo(c2427O0OooO0Ooo), c2427O0OooO0Ooo.m5951O0o00O0o00(), c2427O0OooO0Ooo);
        this.f7080O0oooO0ooo = oooooooo;
        if (this.f7084OOoOOOoO) {
            oooooooo.mo752Ooo0oOoo0o(true);
        }
        this.f7080O0oooO0ooo.m755o0000o0000(this.f7081O0ooO0oo);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public void m6025OOo0OOo0() {
        if (this.f7067O000oO000o.isRunning()) {
            this.f7067O000oO000o.cancel();
            if (!isVisible()) {
                this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
            }
        }
        this.f7111oOOoooOOoo = null;
        this.f7080O0oooO0ooo = null;
        this.f7073O0o00O0o00 = null;
        this.f7110o00Oo00O = -3.4028235E38f;
        this.f7067O000oO000o.m1632O0Oo0O0Oo0();
        invalidateSelf();
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public final void m6026OOoOOOoO() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            return;
        }
        this.f7089Oo0oOOo0oO = this.f7088Oo0o0Oo0o0.m6134oOooooOooo(Build.VERSION.SDK_INT, c2427O0OooO0Ooo.m5957O0oo0O0oo0(), c2427O0OooO0Ooo.m5953O0o0oO0o0o());
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public final void m6027Oo00oOo00o(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final void m6028Oo0OOOo0OO(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public final void m6029Oo0OoOo0Oo(Canvas canvas) {
        oOoOoOoO oooooooo = this.f7080O0oooO0ooo;
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (oooooooo == null || c2427O0OooO0Ooo == null) {
            return;
        }
        this.f7092OoO0OoO0.reset();
        if (!getBounds().isEmpty()) {
            this.f7092OoO0OoO0.preTranslate(r2.left, r2.top);
            this.f7092OoO0OoO0.preScale(r2.width() / c2427O0OooO0Ooo.m5966oOooooOooo().width(), r2.height() / c2427O0OooO0Ooo.m5966oOooooOooo().height());
        }
        oooooooo.mo135O0Oo0O0Oo0(canvas, this.f7092OoO0OoO0, this.f7082OOOoOOOo, null);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public void m6030Oo0o0Oo0o0(EnumC2444Ooo0oOoo0o enumC2444Ooo0oOoo0o, boolean z) {
        boolean zM6106oOooOoOooO = this.f7078O0oOoO0oOo.m6106oOooOoOooO(enumC2444Ooo0oOoo0o, z);
        if (this.f7111oOOoooOOoo == null || !zM6106oOooOoOooO) {
            return;
        }
        m6024OOOoOOOo();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public void m6031Oo0oOOo0oO() {
        this.f7072O0OooO0Ooo.clear();
        this.f7067O000oO000o.m1633O0OooO0Ooo();
        if (isVisible()) {
            return;
        }
        this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public EnumC2456oOooOoOooO m6032OoO0OOoO0O() {
        EnumC2456oOooOoOooO enumC2456oOooOoOooO = this.f7102OoooOOoooO;
        return enumC2456oOooOoOooO != null ? enumC2456oOooOoOooO : O000oO000o.m5941oOOoooOOoo();
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public final void m6033OoO0oOoO0o() {
        if (this.f7090OoO0OOoO0O != null) {
            return;
        }
        this.f7090OoO0OOoO0O = new Canvas();
        this.f7099Ooo0oOoo0o = new RectF();
        this.f7100OooOoOooOo = new Matrix();
        this.f7104OoooOooo = new Matrix();
        this.f7093OoOO0OoOO0 = new Rect();
        this.f7096OoOoOoOo = new RectF();
        this.f7094OoOoOOoOoO = new p019O0Oo0O0Oo0.oOooOoOooO();
        this.f7095OoOooOoOoo = new Rect();
        this.f7097Ooo00Ooo00 = new Rect();
        this.f7098Ooo0OOoo0O = new RectF();
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public final void m6034OoO0OoO0(int i, int i2) {
        Bitmap bitmap = this.f7091OoO0oOoO0o;
        if (bitmap == null || bitmap.getWidth() < i || this.f7091OoO0oOoO0o.getHeight() < i2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.f7091OoO0oOoO0o = bitmapCreateBitmap;
            this.f7090OoO0OOoO0O.setBitmap(bitmapCreateBitmap);
            this.f7103OooooOoooo = true;
            return;
        }
        if (this.f7091OoO0oOoO0o.getWidth() > i || this.f7091OoO0oOoO0o.getHeight() > i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f7091OoO0oOoO0o, 0, 0, i, i2);
            this.f7091OoO0oOoO0o = bitmapCreateBitmap2;
            this.f7090OoO0OOoO0O.setBitmap(bitmapCreateBitmap2);
            this.f7103OooooOoooo = true;
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public boolean m6035OoOO0OoOO0() {
        return m6032OoO0OOoO0O() == EnumC2456oOooOoOooO.ENABLED;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public boolean m6036OoOoOOoOoO() {
        return this.f7087Oo0OoOo0Oo;
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public boolean m6037OoOooOoOoo() {
        return this.f7081O0ooO0oo;
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public Bitmap m6038OoOoOoOo(String str) {
        C0891oOooooOooo c0891oOooooOoooM6043Oooo0Oooo0 = m6043Oooo0Oooo0();
        if (c0891oOooooOoooM6043Oooo0Oooo0 != null) {
            return c0891oOooooOoooM6043Oooo0Oooo0.m287oOooOoOooO(str);
        }
        return null;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public C2427O0OooO0Ooo m6039Ooo00Ooo00() {
        return this.f7111oOOoooOOoo;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public final Context m6040Ooo0OOoo0O() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public final p026O0o0oO0o0o.oOooOoOooO m6041Ooo0oOoo0o() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f7075O0o0oO0o0o == null) {
            p026O0o0oO0o0o.oOooOoOooO oooooooooo = new p026O0o0oO0o0o.oOooOoOooO(getCallback(), null);
            this.f7075O0o0oO0o0o = oooooooooo;
            String str = this.f7077O0oOOO0oOO;
            if (str != null) {
                oooooooooo.m282oOoOoOoO(str);
            }
        }
        return this.f7075O0o0oO0o0o;
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public int m6042OooOoOooOo() {
        return (int) this.f7067O000oO000o.m1635O0o0OO0o0O();
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public final C0891oOooooOooo m6043Oooo0Oooo0() {
        C0891oOooooOooo c0891oOooooOooo = this.f7073O0o00O0o00;
        if (c0891oOooooOooo != null && !c0891oOooooOooo.m288oOooooOooo(m6040Ooo0OOoo0O())) {
            this.f7073O0o00O0o00 = null;
        }
        if (this.f7073O0o00O0o00 == null) {
            this.f7073O0o00O0o00 = new C0891oOooooOooo(getCallback(), this.f7074O0o0OO0o0O, null, this.f7111oOOoooOOoo.m5950O0OooO0Ooo());
        }
        return this.f7073O0o00O0o00;
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public boolean m6044OoooOOoooO() {
        return this.f7079O0oo0O0oo0;
    }

    /* renamed from: OooooƞOooooלƞ */
    public C2446Oooo0Oooo0 m6045OooooOoooo(String str) {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            return null;
        }
        return (C2446Oooo0Oooo0) c2427O0OooO0Ooo.m5950O0OooO0Ooo().get(str);
    }

    /* renamed from: OoooƝOoooैƝ */
    public String m6046OoooOooo() {
        return this.f7074O0o0OO0o0O;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        oOoOoOoO oooooooo = this.f7080O0oooO0ooo;
        if (oooooooo == null) {
            return;
        }
        boolean zM6035OoOO0OoOO0 = m6035OoOO0OoOO0();
        if (zM6035OoOO0OoOO0) {
            try {
                this.f7108o000o000.acquire();
            } catch (InterruptedException unused) {
                if (O000oO000o.m5938O0OOoO0OOo()) {
                    O000oO000o.m5942oOoOoOoO("Drawable#draw");
                }
                if (!zM6035OoOO0OoOO0) {
                    return;
                }
                this.f7108o000o000.release();
                if (oooooooo.m754OoooOOoooO() == this.f7067O000oO000o.m1634O0o00O0o00()) {
                    return;
                }
            } catch (Throwable th) {
                if (O000oO000o.m5938O0OOoO0OOo()) {
                    O000oO000o.m5942oOoOoOoO("Drawable#draw");
                }
                if (zM6035OoOO0OoOO0) {
                    this.f7108o000o000.release();
                    if (oooooooo.m754OoooOOoooO() != this.f7067O000oO000o.m1634O0o00O0o00()) {
                        f7066o00o0o00o0.execute(this.f7109o00O0o00O0);
                    }
                }
                throw th;
            }
        }
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("Drawable#draw");
        }
        if (zM6035OoOO0OoOO0 && m6102oo00oo00()) {
            m6091oOOOooOOOo(this.f7067O000oO000o.m1634O0o00O0o00());
        }
        if (this.f7070O0OOoO0OOo) {
            try {
                if (this.f7089Oo0oOOo0oO) {
                    m6064o0OoOo0OoO(canvas, oooooooo);
                } else {
                    m6029Oo0OoOo0Oo(canvas);
                }
            } catch (Throwable th2) {
                p081OOo0OOo0.O000oO000o.m1628oOooooOooo("Lottie crashed in draw!", th2);
            }
        } else if (this.f7089Oo0oOOo0oO) {
            m6064o0OoOo0OoO(canvas, oooooooo);
        } else {
            m6029Oo0OoOo0Oo(canvas);
        }
        this.f7103OooooOoooo = false;
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("Drawable#draw");
        }
        if (zM6035OoOO0OoOO0) {
            this.f7108o000o000.release();
            if (oooooooo.m754OoooOOoooO() == this.f7067O000oO000o.m1634O0o00O0o00()) {
                return;
            }
            f7066o00o0o00o0.execute(this.f7109o00O0o00O0);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f7082OOOoOOOo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            return -1;
        }
        return c2427O0OooO0Ooo.m5966oOooooOooo().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            return -1;
        }
        return c2427O0OooO0Ooo.m5966oOooooOooo().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f7103OooooOoooo) {
            return;
        }
        this.f7103OooooOoooo = true;
        if ((!f7064o00OOo00OO || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m6058o0O0oo0O0o();
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public p031O0oO0O0oO0.O0OOoO0OOo m6047o0000o0000() {
        Iterator it = f7065o00Ooo00Oo.iterator();
        p031O0oO0O0oO0.O0OOoO0OOo o0OOoO0OOoM5952O0o0OO0o0O = null;
        while (it.hasNext()) {
            o0OOoO0OOoM5952O0o0OO0o0O = this.f7111oOOoooOOoo.m5952O0o0OO0o0O((String) it.next());
            if (o0OOoO0OOoM5952O0o0OO0o0O != null) {
                break;
            }
        }
        return o0OOoO0OOoM5952O0o0OO0o0O;
    }

    /* renamed from: o000OƢo000OཱƢ */
    public float m6048o000Oo000O() {
        return this.f7067O000oO000o.m1638O0oOOO0oOO();
    }

    /* renamed from: o000oƣo000o০ƣ */
    public o00O0o00O0 m6049o000oo000o() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo != null) {
            return c2427O0OooO0Ooo.m5954O0oO0O0oO0();
        }
        return null;
    }

    /* renamed from: o000ơo000ࠦơ */
    public float m6050o000o000() {
        return this.f7067O000oO000o.m1637O0oO0O0oO0();
    }

    /* renamed from: o00O0ƥo00O0υƥ */
    public float m6051o00O0o00O0() {
        return this.f7067O000oO000o.m1634O0o00O0o00();
    }

    /* renamed from: o00OOƧo00OOਹƧ */
    public int m6052o00OOo00OO() {
        return this.f7067O000oO000o.getRepeatCount();
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public int m6053o00Ooo00Oo() {
        return this.f7067O000oO000o.getRepeatMode();
    }

    /* renamed from: o00OƦo00O॔Ʀ */
    public o00Oo00O m6054o00Oo00O() {
        return this.f7089Oo0oOOo0oO ? o00Oo00O.SOFTWARE : o00Oo00O.HARDWARE;
    }

    /* renamed from: o00o0Ʃo00o0శƩ */
    public float m6055o00o0o00o0() {
        return this.f7067O000oO000o.m1639O0oOoO0oOo();
    }

    /* renamed from: o00ooƬo00ooญƬ */
    public AbstractC2453o00Ooo00Oo m6056o00ooo00oo() {
        return null;
    }

    /* renamed from: o0O0OƱo0O0OĦƱ */
    public final boolean m6057o0O0Oo0O0O() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r0).getClipChildren();
        }
        return false;
    }

    /* renamed from: o0O0oƲo0O0oၜƲ */
    public boolean m6058o0O0oo0O0o() {
        O0OOoO0OOo o0OOoO0OOo = this.f7067O000oO000o;
        if (o0OOoO0OOo == null) {
            return false;
        }
        return o0OOoO0OOo.isRunning();
    }

    /* renamed from: o0OO0ƴo0OO0आƴ */
    public boolean m6059o0OO0o0OO0() {
        if (isVisible()) {
            return this.f7067O000oO000o.isRunning();
        }
        EnumC2443oOooooOooo enumC2443oOooooOooo = this.f7071O0Oo0O0Oo0;
        return enumC2443oOooooOooo == EnumC2443oOooooOooo.PLAY || enumC2443oOooooOooo == EnumC2443oOooooOooo.RESUME;
    }

    /* renamed from: o0OOOƶo0OOOདƶ */
    public boolean m6060o0OOOo0OOO() {
        return this.f7086Oo0OOOo0OO;
    }

    /* renamed from: o0OOoƷo0OOoݡƷ */
    public boolean m6061o0OOoo0OOo(EnumC2444Ooo0oOoo0o enumC2444Ooo0oOoo0o) {
        return this.f7078O0oOoO0oOo.m6107oOooooOooo(enumC2444Ooo0oOoo0o);
    }

    /* renamed from: o0OOƵo0OOཱྀƵ */
    public boolean m6062o0OOo0OO() {
        return this.f7085Oo00oOo00o;
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ */
    public void m6063o0Oo0o0Oo0() {
        this.f7072O0OooO0Ooo.clear();
        this.f7067O000oO000o.m1642O0ooO0oo();
        if (isVisible()) {
            return;
        }
        this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
    }

    /* renamed from: o0OoOƺo0OoOပƺ */
    public final void m6064o0OoOo0OoO(Canvas canvas, oOoOoOoO oooooooo) {
        if (this.f7111oOOoooOOoo == null || oooooooo == null) {
            return;
        }
        m6033OoO0oOoO0o();
        canvas.getMatrix(this.f7100OooOoOooOo);
        canvas.getClipBounds(this.f7093OoOO0OoOO0);
        m6027Oo00oOo00o(this.f7093OoOO0OoOO0, this.f7096OoOoOoOo);
        this.f7100OooOoOooOo.mapRect(this.f7096OoOoOoOo);
        m6028Oo0OOOo0OO(this.f7096OoOoOoOo, this.f7093OoOO0OoOO0);
        if (this.f7081O0ooO0oo) {
            this.f7099Ooo0oOoo0o.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            oooooooo.mo134O000oO000o(this.f7099Ooo0oOoo0o, null, false);
        }
        this.f7100OooOoOooOo.mapRect(this.f7099Ooo0oOoo0o);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m6069o0o0o0o0(this.f7099Ooo0oOoo0o, fWidth, fHeight);
        if (!m6057o0O0Oo0O0O()) {
            RectF rectF = this.f7099Ooo0oOoo0o;
            Rect rect = this.f7093OoOO0OoOO0;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f7099Ooo0oOoo0o.width());
        int iCeil2 = (int) Math.ceil(this.f7099Ooo0oOoo0o.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        m6034OoO0OoO0(iCeil, iCeil2);
        if (this.f7103OooooOoooo) {
            this.f7100OooOoOooOo.getValues(this.f7101Oooo0Oooo0);
            float[] fArr = this.f7101Oooo0Oooo0;
            float f = fArr[0];
            float f2 = fArr[4];
            this.f7092OoO0OoO0.set(this.f7100OooOoOooOo);
            this.f7092OoO0OoO0.preScale(fWidth, fHeight);
            Matrix matrix = this.f7092OoO0OoO0;
            RectF rectF2 = this.f7099Ooo0oOoo0o;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f7092OoO0OoO0.postScale(1.0f / f, 1.0f / f2);
            this.f7091OoO0oOoO0o.eraseColor(0);
            this.f7090OoO0OOoO0O.setMatrix(AbstractC1103O0o0oO0o0o.f2219oOooOoOooO);
            this.f7090OoO0OOoO0O.scale(f, f2);
            oooooooo.mo135O0Oo0O0Oo0(this.f7090OoO0OOoO0O, this.f7092OoO0OoO0, this.f7082OOOoOOOo, null);
            this.f7100OooOoOooOo.invert(this.f7104OoooOooo);
            this.f7104OoooOooo.mapRect(this.f7098Ooo0OOoo0O, this.f7099Ooo0oOoo0o);
            m6028Oo0OOOo0OO(this.f7098Ooo0OOoo0O, this.f7097Ooo00Ooo00);
        }
        this.f7095OoOooOoOoo.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f7091OoO0oOoO0o, this.f7095OoOooOoOoo, this.f7097Ooo00Ooo00, this.f7094OoOoOOoOoO);
    }

    /* renamed from: o0Oooƻo0OooԹƻ */
    public List m6065o0Oooo0Ooo(O000oO000o o000oO000o) {
        if (this.f7080O0oooO0ooo == null) {
            p081OOo0OOo0.O000oO000o.m1626oOoOoOoO("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f7080O0oooO0ooo.mo140oOooOoOooO(o000oO000o, 0, arrayList, new O000oO000o(new String[0]));
        return arrayList;
    }

    /* renamed from: o0Ooƹo0Ooൕƹ */
    public void m6066o0Ooo0Oo() {
        if (this.f7080O0oooO0ooo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OoOoƒOoOoतƒ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7061oOooOoOooO.m6066o0Ooo0Oo();
                }
            });
            return;
        }
        m6026OOoOOOoO();
        if (m6022O0oooO0ooo(m6040Ooo0OOoo0O()) || m6052o00OOo00OO() == 0) {
            if (isVisible()) {
                this.f7067O000oO000o.m1641O0oooO0ooo();
                this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
            } else {
                this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.PLAY;
            }
        }
        if (m6022O0oooO0ooo(m6040Ooo0OOoo0O())) {
            return;
        }
        p031O0oO0O0oO0.O0OOoO0OOo o0OOoO0OOoM6047o0000o0000 = m6047o0000o0000();
        if (o0OOoO0OOoM6047o0000o0000 != null) {
            m6077oO00OoO00O((int) o0OOoO0OOoM6047o0000o0000.f633oOooooOooo);
        } else {
            m6077oO00OoO00O((int) (m6055o00o0o00o0() < 0.0f ? m6048o000Oo000O() : m6050o000o000()));
        }
        this.f7067O000oO000o.m1633O0OooO0Ooo();
        if (isVisible()) {
            return;
        }
        this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ */
    public void m6067o0o00o0o00() {
        if (this.f7080O0oooO0ooo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.Oo0oOƆOo0oOࡂƆ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7050oOooOoOooO.m6067o0o00o0o00();
                }
            });
            return;
        }
        m6026OOoOOOoO();
        if (m6022O0oooO0ooo(m6040Ooo0OOoo0O()) || m6052o00OOo00OO() == 0) {
            if (isVisible()) {
                this.f7067O000oO000o.m1646Oo00oOo00o();
                this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
            } else {
                this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.RESUME;
            }
        }
        if (m6022O0oooO0ooo(m6040Ooo0OOoo0O())) {
            return;
        }
        m6077oO00OoO00O((int) (m6055o00o0o00o0() < 0.0f ? m6048o000Oo000O() : m6050o000o000()));
        this.f7067O000oO000o.m1633O0OooO0Ooo();
        if (isVisible()) {
            return;
        }
        this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ */
    public void m6068o0o0Oo0o0O(boolean z) {
        this.f7085Oo00oOo00o = z;
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ */
    public final void m6069o0o0o0o0(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    /* renamed from: o0oO0ǁo0oO0Ҋǁ */
    public void m6070o0oO0o0oO0(boolean z) {
        this.f7086Oo0OOOo0OO = z;
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ */
    public void m6071o0oOOo0oOO(boolean z) {
        if (z != this.f7087Oo0OoOo0Oo) {
            this.f7087Oo0OoOo0Oo = z;
            invalidateSelf();
        }
    }

    /* renamed from: o0oOǂo0oOЪǂ */
    public void m6072o0oOo0oO(EnumC2456oOooOoOooO enumC2456oOooOoOooO) {
        this.f7102OoooOOoooO = enumC2456oOooOoOooO;
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ */
    public void m6073o0oo0o0oo0(boolean z) {
        if (z != this.f7081O0ooO0oo) {
            this.f7081O0ooO0oo = z;
            oOoOoOoO oooooooo = this.f7080O0oooO0ooo;
            if (oooooooo != null) {
                oooooooo.m755o0000o0000(z);
            }
            invalidateSelf();
        }
    }

    /* renamed from: o0ooOǇo0ooO݁Ǉ */
    public void m6074o0ooOo0ooO(String str) {
        this.f7077O0oOOO0oOO = str;
        p026O0o0oO0o0o.oOooOoOooO ooooooooooM6041Ooo0oOoo0o = m6041Ooo0oOoo0o();
        if (ooooooooooM6041Ooo0oOoo0o != null) {
            ooooooooooM6041Ooo0oOoo0o.m282oOoOoOoO(str);
        }
    }

    /* renamed from: o0ooǆo0ooӗǆ */
    public boolean m6075o0ooo0oo(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        if (this.f7111oOOoooOOoo == c2427O0OooO0Ooo) {
            return false;
        }
        this.f7103OooooOoooo = true;
        m6025OOo0OOo0();
        this.f7111oOOoooOOoo = c2427O0OooO0Ooo;
        m6024OOOoOOOo();
        this.f7067O000oO000o.m1648Oo0OoOo0Oo(c2427O0OooO0Ooo);
        m6091oOOOooOOOo(this.f7067O000oO000o.getAnimatedFraction());
        Iterator it = new ArrayList(this.f7072O0OooO0Ooo).iterator();
        while (it.hasNext()) {
            oOooOoOooO oooooooooo = (oOooOoOooO) it.next();
            if (oooooooooo != null) {
                oooooooooo.mo6004oOooOoOooO(c2427O0OooO0Ooo);
            }
            it.remove();
        }
        this.f7072O0OooO0Ooo.clear();
        c2427O0OooO0Ooo.m5962OOoOOOoO(this.f7083OOo0OOo0);
        m6026OOoOOOoO();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* renamed from: oO000ǋoO000ٷǋ */
    public void m6076oO000oO000(Map map) {
        if (map == this.f7076O0oO0O0oO0) {
            return;
        }
        this.f7076O0oO0O0oO0 = map;
        invalidateSelf();
    }

    /* renamed from: oO00OǍoO00O߾Ǎ */
    public void m6077oO00OoO00O(final int i) {
        if (this.f7111oOOoooOOoo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.Ooo00ƕOoo00ชƕ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7062oOooOoOooO.m6077oO00OoO00O(i);
                }
            });
        } else {
            this.f7067O000oO000o.m1649Oo0o0Oo0o0(i);
        }
    }

    /* renamed from: oO00oǏoO00oӊǏ */
    public void m6078oO00ooO00o(InterfaceC2455oOoOoOoO interfaceC2455oOoOoOoO) {
        C0891oOooooOooo c0891oOooooOooo = this.f7073O0o00O0o00;
        if (c0891oOooooOooo != null) {
            c0891oOooooOooo.m285oOOoooOOoo(interfaceC2455oOoOoOoO);
        }
    }

    /* renamed from: oO0O0ǊoO0O0ѰǊ */
    public void m6079oO0O0oO0O0(AbstractC2457oOooooOooo abstractC2457oOooooOooo) {
        p026O0o0oO0o0o.oOooOoOooO oooooooooo = this.f7075O0o0oO0o0o;
        if (oooooooooo != null) {
            oooooooooo.m281oOOoooOOoo(abstractC2457oOooooOooo);
        }
    }

    /* renamed from: oO0OOǎoO0OOĚǎ */
    public void m6080oO0OOoO0OO(boolean z) {
        this.f7069O0O0oO0O0o = z;
    }

    /* renamed from: oO0OoǓoO0Oo̯Ǔ */
    public void m6081oO0OooO0Oo(boolean z) {
        this.f7079O0oo0O0oo0 = z;
    }

    /* renamed from: oO0o0ǔoO0o0Цǔ */
    public void m6082oO0o0oO0o0(final int i) {
        if (this.f7111oOOoooOOoo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OOo0ŻOOo0૭Ż
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7036oOooOoOooO.m6082oO0o0oO0o0(i);
                }
            });
        } else {
            this.f7067O000oO000o.m1650Oo0oOOo0oO(i + 0.99f);
        }
    }

    /* renamed from: oO0oOǖoO0oOฒǖ */
    public void m6083oO0oOoO0oO(final float f) {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.Oo0OOƂOo0OOஐƂ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo2) {
                    this.f7044oOooOoOooO.m6083oO0oOoO0oO(f);
                }
            });
        } else {
            this.f7067O000oO000o.m1650Oo0oOOo0oO(AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(c2427O0OooO0Ooo.m5956O0oOoO0oOo(), this.f7111oOOoooOOoo.m5946O00ooO00oo(), f));
        }
    }

    /* renamed from: oO0ooǗoO0ooԍǗ */
    public void m6084oO0oooO0oo(final int i, final int i2) {
        if (this.f7111oOOoooOOoo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.Oo0OoƃOo0Oo෦ƃ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7047oOooOoOooO.m6084oO0oooO0oo(i, i2);
                }
            });
        } else {
            this.f7067O000oO000o.m1653OoO0OoO0(i, i2 + 0.99f);
        }
    }

    /* renamed from: oO0oǕoO0oՏǕ */
    public void m6085oO0ooO0o(final String str) {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OoO0ƊOoO0јƊ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo2) {
                    this.f7054oOooOoOooO.m6085oO0ooO0o(str);
                }
            });
            return;
        }
        p031O0oO0O0oO0.O0OOoO0OOo o0OOoO0OOoM5952O0o0OO0o0O = c2427O0OooO0Ooo.m5952O0o0OO0o0O(str);
        if (o0OOoO0OOoM5952O0o0OO0o0O != null) {
            m6082oO0o0oO0o0((int) (o0OOoO0OOoM5952O0o0OO0o0O.f633oOooooOooo + o0OOoO0OOoM5952O0o0OO0o0O.f631oOoOoOoO));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + mo.on0);
    }

    /* renamed from: oOO00ǚoOO00ྰǚ */
    public void m6086oOO00oOO00(final String str) {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OOOoźOOOoօź
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo2) {
                    this.f7034oOooOoOooO.m6086oOO00oOO00(str);
                }
            });
            return;
        }
        p031O0oO0O0oO0.O0OOoO0OOo o0OOoO0OOoM5952O0o0OO0o0O = c2427O0OooO0Ooo.m5952O0o0OO0o0O(str);
        if (o0OOoO0OOoM5952O0o0OO0o0O != null) {
            int i = (int) o0OOoO0OOoM5952O0o0OO0o0O.f633oOooooOooo;
            m6084oO0oooO0oo(i, ((int) o0OOoO0OOoM5952O0o0OO0o0O.f631oOoOoOoO) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + mo.on0);
        }
    }

    /* renamed from: oOO0OǜoOO0Oβǜ */
    public void m6087oOO0OoOO0O(final String str) {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OoO0oƋOoO0oǯƋ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo2) {
                    this.f7052oOooOoOooO.m6087oOO0OoOO0O(str);
                }
            });
            return;
        }
        p031O0oO0O0oO0.O0OOoO0OOo o0OOoO0OOoM5952O0o0OO0o0O = c2427O0OooO0Ooo.m5952O0o0OO0o0O(str);
        if (o0OOoO0OOoM5952O0o0OO0o0O != null) {
            m6088oOO0oOO0((int) o0OOoO0OOoM5952O0o0OO0o0O.f633oOooooOooo);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + mo.on0);
    }

    /* renamed from: oOO0ǛoOO0ĝǛ */
    public void m6088oOO0oOO0(final int i) {
        if (this.f7111oOOoooOOoo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OOoOŽOOoOࣗŽ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7038oOooOoOooO.m6088oOO0oOO0(i);
                }
            });
        } else {
            this.f7067O000oO000o.m1652OoO0oOoO0o(i);
        }
    }

    /* renamed from: oOOO0ǟoOOO0ࠡǟ */
    public void m6089oOOO0oOOO0(final float f) {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OoOoOƓOoOoOಢƓ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo2) {
                    this.f7057oOooOoOooO.m6089oOOO0oOOO0(f);
                }
            });
        } else {
            m6088oOO0oOO0((int) AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(c2427O0OooO0Ooo.m5956O0oOoO0oOo(), this.f7111oOOoooOOoo.m5946O00ooO00oo(), f));
        }
    }

    /* renamed from: oOOOOǡoOOOOՔǡ */
    public void m6090oOOOOoOOOO(boolean z) {
        this.f7083OOo0OOo0 = z;
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo != null) {
            c2427O0OooO0Ooo.m5962OOoOOOoO(z);
        }
    }

    /* renamed from: oOOOoǢoOOOoӿǢ */
    public void m6091oOOOooOOOo(final float f) {
        if (this.f7111oOOoooOOoo == null) {
            this.f7072O0OooO0Ooo.add(new oOooOoOooO() { // from class: com.airbnb.lottie.OoOooƔOoOooғƔ
                @Override // com.airbnb.lottie.C2442Ooo0OOoo0O.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo6004oOooOoOooO(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
                    this.f7059oOooOoOooO.m6091oOOOooOOOo(f);
                }
            });
            return;
        }
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("Drawable#setProgress");
        }
        this.f7067O000oO000o.m1649Oo0o0Oo0o0(this.f7111oOOoooOOoo.m5948O0OOoO0OOo(f));
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("Drawable#setProgress");
        }
    }

    /* renamed from: oOOOǠoOOOྺǠ */
    public void m6092oOOOoOOO(boolean z) {
        if (this.f7084OOoOOOoO == z) {
            return;
        }
        this.f7084OOoOOOoO = z;
        oOoOoOoO oooooooo = this.f7080O0oooO0ooo;
        if (oooooooo != null) {
            oooooooo.mo752Ooo0oOoo0o(z);
        }
    }

    /* renamed from: oOOo0ǣoOOo0̞ǣ */
    public void m6093oOOo0oOOo0(o00Oo00O o00oo00o) {
        this.f7088Oo0o0Oo0o0 = o00oo00o;
        m6026OOoOOOoO();
    }

    /* renamed from: oOOoǤoOOoʬǤ */
    public void m6094oOOooOOo(int i) {
        this.f7067O000oO000o.setRepeatCount(i);
    }

    /* renamed from: oOo00ǦoOo00ႎǦ */
    public void m6095oOo00oOo00(int i) {
        this.f7067O000oO000o.setRepeatMode(i);
    }

    /* renamed from: oOo0OǨoOo0OకǨ */
    public void m6096oOo0OoOo0O(boolean z) {
        this.f7070O0OOoO0OOo = z;
    }

    /* renamed from: oOoOOǫoOoOOͧǫ */
    public void m6097oOoOOoOoOO(float f) {
        this.f7067O000oO000o.m1651OoO0OOoO0O(f);
    }

    /* renamed from: oOoo0ǬoOoo0ŒǬ */
    public void m6098oOoo0oOoo0(AbstractC2453o00Ooo00Oo abstractC2453o00Ooo00Oo) {
    }

    /* renamed from: oOooǭoOooୢǭ */
    public void m6099oOoooOoo(boolean z) {
        this.f7067O000oO000o.m1654OoOO0OoOO0(z);
    }

    /* renamed from: oo000ưoo000ວư */
    public Typeface m6100oo000oo000(p031O0oO0O0oO0.oOoOoOoO oooooooo) {
        Map map = this.f7076O0oO0O0oO0;
        if (map != null) {
            String strM546oOooOoOooO = oooooooo.m546oOooOoOooO();
            if (map.containsKey(strM546oOooOoOooO)) {
                return (Typeface) map.get(strM546oOooOoOooO);
            }
            String strM547oOooooOooo = oooooooo.m547oOooooOooo();
            if (map.containsKey(strM547oOooooOooo)) {
                return (Typeface) map.get(strM547oOooooOooo);
            }
            String str = oooooooo.m546oOooOoOooO() + "-" + oooooooo.m545oOoOoOoO();
            if (map.containsKey(str)) {
                return (Typeface) map.get(str);
            }
        }
        p026O0o0oO0o0o.oOooOoOooO ooooooooooM6041Ooo0oOoo0o = m6041Ooo0oOoo0o();
        if (ooooooooooM6041Ooo0oOoo0o != null) {
            return ooooooooooM6041Ooo0oOoo0o.m284oOooooOooo(oooooooo);
        }
        return null;
    }

    /* renamed from: oo00Oǯoo00Oڻǯ */
    public boolean m6101oo00Ooo00O() {
        return this.f7076O0oO0O0oO0 == null && this.f7111oOOoooOOoo.m5964oOoOoOoO().size() > 0;
    }

    /* renamed from: oo00Ǯoo00ൾǮ */
    public final boolean m6102oo00oo00() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f7111oOOoooOOoo;
        if (c2427O0OooO0Ooo == null) {
            return false;
        }
        float f = this.f7110o00Oo00O;
        float fM1634O0o00O0o00 = this.f7067O000oO000o.m1634O0o00O0o00();
        this.f7110o00Oo00O = fM1634O0o00O0o00;
        return Math.abs(fM1634O0o00O0o00 - f) * c2427O0OooO0Ooo.m5963oOOoooOOoo() >= 50.0f;
    }

    /* renamed from: ooO00ǒooO00Οǒ */
    public void m6103ooO00ooO00(String str) {
        this.f7074O0o0OO0o0O = str;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f7082OOOoOOOo = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        p081OOo0OOo0.O000oO000o.m1626oOoOoOoO("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            EnumC2443oOooooOooo enumC2443oOooooOooo = this.f7071O0Oo0O0Oo0;
            if (enumC2443oOooooOooo == EnumC2443oOooooOooo.PLAY) {
                m6066o0Ooo0Oo();
                return visible;
            }
            if (enumC2443oOooooOooo == EnumC2443oOooooOooo.RESUME) {
                m6067o0o00o0o00();
                return visible;
            }
        } else {
            if (this.f7067O000oO000o.isRunning()) {
                m6063o0Oo0o0Oo0();
                this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f7071O0Oo0O0Oo0 = EnumC2443oOooooOooo.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m6066o0Ooo0Oo();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m6031Oo0oOOo0oO();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
