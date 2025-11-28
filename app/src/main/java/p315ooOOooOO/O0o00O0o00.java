package p315ooOOooOO;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* renamed from: ooOOˡooOOႋˡ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes6.dex */
public class O0o00O0o00 implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public static float f18991Ooo0oOoo0o = 4.0f;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static float f18992OooOoOooOo = 2.5f;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public static float f18993Oooo0Oooo0 = 1.0f;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static int f18994OoooOooo = 200;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public ImageView f19001O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public GestureDetector f19002O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public C6668oOooooOooo f19003O0o0oO0o0o;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public View.OnClickListener f19008O0oooO0ooo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public View.OnLongClickListener f19010OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public O00ooO00oo f19011OOo0OOo0;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public float f19014Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public boolean f19015Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public boolean f19016Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public boolean f19017Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean f19018OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public boolean f19019OoO0oOoO0o;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public float f19025Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public float f19026Ooo0OOoo0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Interpolator f19027oOOoooOOoo = new AccelerateDecelerateInterpolator();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f18995O000oO000o = f18994OoooOooo;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f18996O00ooO00oo = f18993Oooo0Oooo0;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f18997O0O0oO0O0o = f18992OooOoOooOo;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f18998O0OOoO0OOo = f18991Ooo0oOoo0o;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f18999O0Oo0O0Oo0 = true;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f19000O0OooO0Ooo = false;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final Matrix f19004O0oO0O0oO0 = new Matrix();

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final Matrix f19005O0oOOO0oOO = new Matrix();

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final Matrix f19006O0oOoO0oOo = new Matrix();

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final RectF f19007O0oo0O0oo0 = new RectF();

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final float[] f19009O0ooO0oo = new float[9];

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f19012OOoOOOoO = 2;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int f19013Oo00oOo00o = 2;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public boolean f19020OoO0OoO0 = false;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public boolean f19021OoOO0OoOO0 = true;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public boolean f19024OoOoOoOo = false;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public ImageView.ScaleType f19022OoOoOOoOoO = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public p315ooOOooOO.oOoOoOoO f19023OoOooOoOoo = new C6664oOooOoOooO();

    /* renamed from: ooOOˡooOOႋˡ.O0o00ŬO0o00̹Ŭ$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final float f19028O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final long f19029O00ooO00oo = System.currentTimeMillis();

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final float f19030O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final float f19031O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final float f19033oOOoooOOoo;

        public O000oO000o(float f, float f2, float f3, float f4) {
            this.f19033oOOoooOOoo = f3;
            this.f19028O000oO000o = f4;
            this.f19030O0O0oO0O0o = f;
            this.f19031O0OOoO0OOo = f2;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final float m18957oOooOoOooO() {
            return O0o00O0o00.this.f19027oOOoooOOoo.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f19029O00ooO00oo) * 1.0f) / O0o00O0o00.this.f18995O000oO000o));
        }

        @Override // java.lang.Runnable
        public void run() {
            float fM18957oOooOoOooO = m18957oOooOoOooO();
            float f = this.f19030O0O0oO0O0o;
            O0o00O0o00.this.f19023OoOooOoOoo.onScale((f + ((this.f19031O0OOoO0OOo - f) * fM18957oOooOoOooO)) / O0o00O0o00.this.m18928OooOoOooOo(), this.f19033oOOoooOOoo, this.f19028O000oO000o);
            if (fM18957oOooOoOooO < 1.0f) {
                AbstractC6667oOooOoOooO.m18964oOooOoOooO(O0o00O0o00.this.f19001O0o00O0o00, this);
            }
        }
    }

    /* renamed from: ooOOˡooOOႋˡ.O0o00ŬO0o00̹Ŭ$O00ooťO00ooӂť, reason: invalid class name */
    public class O00ooO00oo implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f19034O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f19035O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final OverScroller f19037oOOoooOOoo;

        public O00ooO00oo(Context context) {
            this.f19037oOOoooOOoo = new OverScroller(context);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m18958oOooOoOooO() {
            this.f19037oOOoooOOoo.forceFinished(true);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m18959oOooooOooo(int i, int i2, int i3, int i4) {
            int i5;
            int iRound;
            int i6;
            int iRound2;
            RectF rectFM18919OoO0oOoO0o = O0o00O0o00.this.m18919OoO0oOoO0o();
            if (rectFM18919OoO0oOoO0o == null) {
                return;
            }
            int iRound3 = Math.round(-rectFM18919OoO0oOoO0o.left);
            float f = i;
            if (f < rectFM18919OoO0oOoO0o.width()) {
                iRound = Math.round(rectFM18919OoO0oOoO0o.width() - f);
                i5 = 0;
            } else {
                i5 = iRound3;
                iRound = i5;
            }
            int iRound4 = Math.round(-rectFM18919OoO0oOoO0o.top);
            float f2 = i2;
            if (f2 < rectFM18919OoO0oOoO0o.height()) {
                iRound2 = Math.round(rectFM18919OoO0oOoO0o.height() - f2);
                i6 = 0;
            } else {
                i6 = iRound4;
                iRound2 = i6;
            }
            this.f19034O000oO000o = iRound3;
            this.f19035O00ooO00oo = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.f19037oOOoooOOoo.fling(iRound3, iRound4, i3, i4, i5, iRound, i6, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f19037oOOoooOOoo.isFinished() && this.f19037oOOoooOOoo.computeScrollOffset()) {
                int currX = this.f19037oOOoooOOoo.getCurrX();
                int currY = this.f19037oOOoooOOoo.getCurrY();
                O0o00O0o00.this.f19006O0oOoO0oOo.postTranslate(this.f19034O000oO000o - currX, this.f19035O00ooO00oo - currY);
                O0o00O0o00.this.m18917Oo0oOOo0oO();
                this.f19034O000oO000o = currX;
                this.f19035O00ooO00oo = currY;
                AbstractC6667oOooOoOooO.m18964oOooOoOooO(O0o00O0o00.this.f19001O0o00O0o00, this);
            }
        }
    }

    /* renamed from: ooOOˡooOOႋˡ.O0o00ŬO0o00̹Ŭ$oOOooşoOOooವş, reason: invalid class name */
    public static /* synthetic */ class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f19038oOooOoOooO;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f19038oOooOoOooO = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19038oOooOoOooO[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19038oOooOoOooO[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19038oOooOoOooO[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: ooOOˡooOOႋˡ.O0o00ŬO0o00̹Ŭ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements GestureDetector.OnDoubleTapListener {
        public oOoOoOoO() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fM18928OooOoOooOo = O0o00O0o00.this.m18928OooOoOooOo();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (fM18928OooOoOooOo < O0o00O0o00.this.m18926Ooo0OOoo0O()) {
                    O0o00O0o00 o0o00O0o00 = O0o00O0o00.this;
                    o0o00O0o00.m18949o0Oo0o0Oo0(o0o00O0o00.m18926Ooo0OOoo0O(), x, y, true);
                } else if (fM18928OooOoOooOo < O0o00O0o00.this.m18926Ooo0OOoo0O() || fM18928OooOoOooOo >= O0o00O0o00.this.m18925Ooo00Ooo00()) {
                    O0o00O0o00 o0o00O0o002 = O0o00O0o00.this;
                    o0o00O0o002.m18949o0Oo0o0Oo0(o0o00O0o002.m18927Ooo0oOoo0o(), x, y, true);
                } else {
                    O0o00O0o00 o0o00O0o003 = O0o00O0o00.this;
                    o0o00O0o003.m18949o0Oo0o0Oo0(o0o00O0o003.m18925Ooo00Ooo00(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (O0o00O0o00.this.f19008O0oooO0ooo != null) {
                O0o00O0o00.this.f19008O0oooO0ooo.onClick(O0o00O0o00.this.f19001O0o00O0o00);
            }
            RectF rectFM18919OoO0oOoO0o = O0o00O0o00.this.m18919OoO0oOoO0o();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            O0o00O0o00.m18899O0o0oO0o0o(O0o00O0o00.this);
            if (rectFM18919OoO0oOoO0o == null) {
                return false;
            }
            if (!rectFM18919OoO0oOoO0o.contains(x, y)) {
                O0o00O0o00.m18901O0oOOO0oOO(O0o00O0o00.this);
                return false;
            }
            rectFM18919OoO0oOoO0o.width();
            rectFM18919OoO0oOoO0o.height();
            O0o00O0o00.m18900O0oO0O0oO0(O0o00O0o00.this);
            return true;
        }
    }

    /* renamed from: ooOOˡooOOႋˡ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C6664oOooOoOooO implements p315ooOOooOO.oOoOoOoO {
        public C6664oOooOoOooO() {
        }

        @Override // p315ooOOooOO.oOoOoOoO
        public void onDrag(float f, float f2) {
            if (O0o00O0o00.this.f19003O0o0oO0o0o.m18967O000oO000o()) {
                return;
            }
            O0o00O0o00.m18915oOooooOooo(O0o00O0o00.this);
            O0o00O0o00.this.f19006O0oOoO0oOo.postTranslate(f, f2);
            O0o00O0o00.this.m18917Oo0oOOo0oO();
            O0o00O0o00 o0o00O0o00 = O0o00O0o00.this;
            o0o00O0o00.f19015Oo0OoOo0Oo = o0o00O0o00.f19013Oo00oOo00o == 0 && O0o00O0o00.this.m18928OooOoOooOo() != 1.0f;
            O0o00O0o00 o0o00O0o002 = O0o00O0o00.this;
            o0o00O0o002.f19016Oo0o0Oo0o0 = o0o00O0o002.f19013Oo00oOo00o == 1 && O0o00O0o00.this.m18928OooOoOooOo() != 1.0f;
            O0o00O0o00 o0o00O0o003 = O0o00O0o00.this;
            o0o00O0o003.f19017Oo0oOOo0oO = o0o00O0o003.f19012OOoOOOoO == 0 && O0o00O0o00.this.m18928OooOoOooOo() != 1.0f;
            O0o00O0o00 o0o00O0o004 = O0o00O0o00.this;
            o0o00O0o004.f19020OoO0OoO0 = o0o00O0o004.f19012OOoOOOoO == 1 && O0o00O0o00.this.m18928OooOoOooOo() != 1.0f;
            ViewParent parent = O0o00O0o00.this.f19001O0o00O0o00.getParent();
            if (parent == null) {
                return;
            }
            if (!O0o00O0o00.this.f18999O0Oo0O0Oo0 || O0o00O0o00.this.f19003O0o0oO0o0o.m18967O000oO000o() || O0o00O0o00.this.f19000O0OooO0Ooo) {
                if (O0o00O0o00.this.f19012OOoOOOoO == 2 && O0o00O0o00.this.f19024OoOoOoOo && O0o00O0o00.this.f19018OoO0OOoO0O) {
                    parent.requestDisallowInterceptTouchEvent(false);
                    return;
                }
                if ((O0o00O0o00.this.f19012OOoOOOoO != 1 && O0o00O0o00.this.f19012OOoOOOoO != 0) || O0o00O0o00.this.f19024OoOoOoOo || O0o00O0o00.this.f19018OoO0OOoO0O) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                } else {
                    parent.requestDisallowInterceptTouchEvent(false);
                    return;
                }
            }
            if ((O0o00O0o00.this.f19012OOoOOOoO == 2 && !O0o00O0o00.this.f19024OoOoOoOo) || ((O0o00O0o00.this.f19012OOoOOOoO == 0 && f >= 0.0f && O0o00O0o00.this.f19018OoO0OOoO0O) || (O0o00O0o00.this.f19012OOoOOOoO == 1 && f <= -0.0f && O0o00O0o00.this.f19018OoO0OOoO0O))) {
                parent.requestDisallowInterceptTouchEvent(false);
                return;
            }
            if (O0o00O0o00.this.f19013Oo00oOo00o != 2 || !O0o00O0o00.this.f19019OoO0oOoO0o) {
                O0o00O0o00 o0o00O0o005 = O0o00O0o00.this;
                if ((!o0o00O0o005.f19015Oo0OoOo0Oo || f2 <= 0.0f || !o0o00O0o005.f19019OoO0oOoO0o) && (!o0o00O0o005.f19016Oo0o0Oo0o0 || f2 >= 0.0f || !o0o00O0o005.f19019OoO0oOoO0o)) {
                    if (o0o00O0o005.f19024OoOoOoOo) {
                        if ((O0o00O0o00.this.f19013Oo00oOo00o == 0 && f2 > 0.0f && O0o00O0o00.this.f19019OoO0oOoO0o) || (O0o00O0o00.this.f19013Oo00oOo00o == 1 && f2 < 0.0f && O0o00O0o00.this.f19019OoO0oOoO0o)) {
                            parent.requestDisallowInterceptTouchEvent(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            parent.requestDisallowInterceptTouchEvent(false);
        }

        @Override // p315ooOOooOO.oOoOoOoO
        public void onFling(float f, float f2, float f3, float f4) {
            O0o00O0o00 o0o00O0o00 = O0o00O0o00.this;
            o0o00O0o00.f19011OOo0OOo0 = o0o00O0o00.new O00ooO00oo(o0o00O0o00.f19001O0o00O0o00.getContext());
            O00ooO00oo o00ooO00oo = O0o00O0o00.this.f19011OOo0OOo0;
            O0o00O0o00 o0o00O0o002 = O0o00O0o00.this;
            int iM18923OoOooOoOoo = o0o00O0o002.m18923OoOooOoOoo(o0o00O0o002.f19001O0o00O0o00);
            O0o00O0o00 o0o00O0o003 = O0o00O0o00.this;
            o00ooO00oo.m18959oOooooOooo(iM18923OoOooOoOoo, o0o00O0o003.m18922OoOoOOoOoO(o0o00O0o003.f19001O0o00O0o00), (int) f3, (int) f4);
            O0o00O0o00.this.f19001O0o00O0o00.post(O0o00O0o00.this.f19011OOo0OOo0);
        }

        @Override // p315ooOOooOO.oOoOoOoO
        public void onScale(float f, float f2, float f3) {
            if (O0o00O0o00.this.m18928OooOoOooOo() < O0o00O0o00.this.f18998O0OOoO0OOo || f < 1.0f) {
                O0o00O0o00.m18894O0OOoO0OOo(O0o00O0o00.this);
                O0o00O0o00.this.f19006O0oOoO0oOo.postScale(f, f, f2, f3);
                O0o00O0o00.this.m18917Oo0oOOo0oO();
            }
        }
    }

    /* renamed from: ooOOˡooOOႋˡ.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6665oOooooOooo extends GestureDetector.SimpleOnGestureListener {
        public C6665oOooooOooo() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            O0o00O0o00.m18896O0OooO0Ooo(O0o00O0o00.this);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (O0o00O0o00.this.f19010OOOoOOOo != null) {
                O0o00O0o00.this.f19010OOOoOOOo.onLongClick(O0o00O0o00.this.f19001O0o00O0o00);
            }
        }
    }

    public O0o00O0o00(ImageView imageView) {
        this.f19001O0o00O0o00 = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f19014Oo0OOOo0OO = 0.0f;
        this.f19003O0o0oO0o0o = new C6668oOooooOooo(imageView.getContext(), this.f19023OoOooOoOoo);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new C6665oOooooOooo());
        this.f19002O0o0OO0o0O = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new oOoOoOoO());
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static /* synthetic */ O0O0oO0O0o m18894O0OOoO0OOo(O0o00O0o00 o0o00O0o00) {
        o0o00O0o00.getClass();
        return null;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ O0OOoO0OOo m18896O0OooO0Ooo(O0o00O0o00 o0o00O0o00) {
        o0o00O0o00.getClass();
        return null;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static /* synthetic */ InterfaceC6663O0OooO0Ooo m18899O0o0oO0o0o(O0o00O0o00 o0o00O0o00) {
        o0o00O0o00.getClass();
        return null;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static /* synthetic */ p315ooOOooOO.O00ooO00oo m18900O0oO0O0oO0(O0o00O0o00 o0o00O0o00) {
        o0o00O0o00.getClass();
        return null;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static /* synthetic */ p315ooOOooOO.O000oO000o m18901O0oOOO0oOO(O0o00O0o00 o0o00O0o00) {
        o0o00O0o00.getClass();
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ O0Oo0O0Oo0 m18915oOooooOooo(O0o00O0o00 o0o00O0o00) {
        o0o00O0o00.getClass();
        return null;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m18916Oo0o0Oo0o0() {
        O00ooO00oo o00ooO00oo = this.f19011OOo0OOo0;
        if (o00ooO00oo != null) {
            o00ooO00oo.m18958oOooOoOooO();
            this.f19011OOo0OOo0 = null;
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m18917Oo0oOOo0oO() {
        if (m18920OoO0OoO0()) {
            m18933o0000o0000(m18921OoOO0OoOO0());
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final RectF m18918OoO0OOoO0O(Matrix matrix) {
        if (this.f19001O0o00O0o00.getDrawable() == null) {
            return null;
        }
        this.f19007O0oo0O0oo0.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.f19007O0oo0O0oo0);
        return this.f19007O0oo0O0oo0;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public RectF m18919OoO0oOoO0o() {
        m18920OoO0OoO0();
        return m18918OoO0OOoO0O(m18921OoOO0OoOO0());
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final boolean m18920OoO0OoO0() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF rectFM18918OoO0OOoO0O = m18918OoO0OOoO0O(m18921OoOO0OoOO0());
        if (rectFM18918OoO0OOoO0O == null) {
            return false;
        }
        float fHeight = rectFM18918OoO0OOoO0O.height();
        float fWidth = rectFM18918OoO0OOoO0O.width();
        float fM18922OoOoOOoOoO = m18922OoOoOOoOoO(this.f19001O0o00O0o00);
        float f6 = 0.0f;
        if (fHeight > fM18922OoOoOOoOoO || rectFM18918OoO0OOoO0O.top < 0.0f) {
            float f7 = rectFM18918OoO0OOoO0O.top;
            if (f7 >= 0.0f) {
                this.f19013Oo00oOo00o = 0;
                f = -f7;
            } else {
                float f8 = rectFM18918OoO0OOoO0O.bottom;
                if (f8 <= fM18922OoOoOOoOoO) {
                    this.f19013Oo00oOo00o = 1;
                    f = fM18922OoOoOOoOoO - f8;
                } else {
                    this.f19013Oo00oOo00o = -1;
                    f = 0.0f;
                }
            }
        } else {
            int i = oOOoooOOoo.f19038oOooOoOooO[this.f19022OoOoOOoOoO.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f4 = (fM18922OoOoOOoOoO - fHeight) / 2.0f;
                    f5 = rectFM18918OoO0OOoO0O.top;
                } else {
                    f4 = fM18922OoOoOOoOoO - fHeight;
                    f5 = rectFM18918OoO0OOoO0O.top;
                }
                f = f4 - f5;
            } else {
                f = -rectFM18918OoO0OOoO0O.top;
            }
            this.f19013Oo00oOo00o = 2;
        }
        float fM18923OoOooOoOoo = m18923OoOooOoOoo(this.f19001O0o00O0o00);
        if (fWidth > fM18923OoOooOoOoo || rectFM18918OoO0OOoO0O.left < 0.0f) {
            float f9 = rectFM18918OoO0OOoO0O.left;
            if (f9 >= 0.0f) {
                this.f19012OOoOOOoO = 0;
                f6 = -f9;
            } else {
                float f10 = rectFM18918OoO0OOoO0O.right;
                if (f10 <= fM18923OoOooOoOoo) {
                    f6 = fM18923OoOooOoOoo - f10;
                    this.f19012OOoOOOoO = 1;
                } else {
                    this.f19012OOoOOOoO = -1;
                }
            }
        } else {
            int i2 = oOOoooOOoo.f19038oOooOoOooO[this.f19022OoOoOOoOoO.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f2 = (fM18923OoOooOoOoo - fWidth) / 2.0f;
                    f3 = rectFM18918OoO0OOoO0O.left;
                } else {
                    f2 = fM18923OoOooOoOoo - fWidth;
                    f3 = rectFM18918OoO0OOoO0O.left;
                }
                f6 = f2 - f3;
            } else {
                f6 = -rectFM18918OoO0OOoO0O.left;
            }
            this.f19012OOoOOOoO = 2;
        }
        this.f19006O0oOoO0oOo.postTranslate(f6, f);
        return true;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final Matrix m18921OoOO0OoOO0() {
        this.f19005O0oOOO0oOO.set(this.f19004O0oO0O0oO0);
        this.f19005O0oOOO0oOO.postConcat(this.f19006O0oOoO0oOo);
        return this.f19005O0oOOO0oOO;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final int m18922OoOoOOoOoO(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final int m18923OoOooOoOoo(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingStart()) - imageView.getPaddingEnd();
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public Matrix m18924OoOoOoOo() {
        return this.f19005O0oOOO0oOO;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public float m18925Ooo00Ooo00() {
        return this.f18998O0OOoO0OOo;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public float m18926Ooo0OOoo0O() {
        return this.f18997O0O0oO0O0o;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public float m18927Ooo0oOoo0o() {
        return this.f18996O00ooO00oo;
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public float m18928OooOoOooOo() {
        return (float) Math.sqrt(((float) Math.pow(m18932OoooOooo(this.f19006O0oOoO0oOo, 0), 2.0d)) + ((float) Math.pow(m18932OoooOooo(this.f19006O0oOoO0oOo, 3), 2.0d)));
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public ImageView.ScaleType m18929Oooo0Oooo0() {
        return this.f19022OoOoOOoOoO;
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public void m18930OoooOOoooO(boolean z) {
        this.f18999O0Oo0O0Oo0 = z;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final void m18931OooooOoooo() {
        this.f19006O0oOoO0oOo.reset();
        m18948o0OOo0OO(this.f19014Oo0OOOo0OO);
        m18933o0000o0000(m18921OoOO0OoOO0());
        m18920OoO0OoO0();
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public float m18932OoooOooo(Matrix matrix, int i) {
        matrix.getValues(this.f19009O0ooO0oo);
        return this.f19009O0ooO0oo[i];
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m18933o0000o0000(Matrix matrix) {
        this.f19001O0o00O0o00.setImageMatrix(matrix);
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public void m18934o000Oo000O(float f) {
        AbstractC6666O0o0OO0o0O.m18962oOooOoOooO(this.f18996O00ooO00oo, f, this.f18998O0OOoO0OOo);
        this.f18997O0O0oO0O0o = f;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public void m18935o000oo000o(float f) {
        AbstractC6666O0o0OO0o0O.m18962oOooOoOooO(f, this.f18997O0O0oO0O0o, this.f18998O0OOoO0OOo);
        this.f18996O00ooO00oo = f;
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public void m18936o000o000(float f) {
        AbstractC6666O0o0OO0o0O.m18962oOooOoOooO(this.f18996O00ooO00oo, this.f18997O0O0oO0O0o, f);
        this.f18998O0OOoO0OOo = f;
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public void m18937o00O0o00O0(View.OnClickListener onClickListener) {
        this.f19008O0oooO0ooo = onClickListener;
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public void m18938o00OOo00OO(View.OnLongClickListener onLongClickListener) {
        this.f19010OOOoOOOo = onLongClickListener;
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public void m18940o00Oo00O(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f19002O0o0OO0o0O.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public void m18946o0OOOo0OOO(float f) {
        this.f19006O0oOoO0oOo.setRotate(f % 360.0f);
        m18917Oo0oOOo0oO();
    }

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public void m18947o0OOoo0OOo(float f) {
        m18952o0Ooo0Oo(f, false);
    }

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public void m18948o0OOo0OO(float f) {
        this.f19006O0oOoO0oOo.postRotate(f % 360.0f);
        m18917Oo0oOOo0oO();
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public void m18949o0Oo0o0Oo0(float f, float f2, float f3, boolean z) {
        if (z) {
            this.f19001O0o00O0o00.post(new O000oO000o(m18928OooOoOooOo(), f, f2, f3));
        } else {
            this.f19006O0oOoO0oOo.setScale(f, f, f2, f3);
            m18917Oo0oOOo0oO();
        }
    }

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public void m18950o0OoOo0OoO(ImageView.ScaleType scaleType) {
        if (!AbstractC6666O0o0OO0o0O.m18960oOOoooOOoo(scaleType) || scaleType == this.f19022OoOoOOoOoO) {
            return;
        }
        this.f19022OoOoOOoOoO = scaleType;
        m18955o0o0o0o0();
    }

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public void m18951o0Oooo0Ooo(int i) {
        this.f18995O000oO000o = i;
    }

    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters */
    public void m18952o0Ooo0Oo(float f, boolean z) {
        m18949o0Oo0o0Oo0(f, this.f19001O0o00O0o00.getRight() / 2, this.f19001O0o00O0o00.getBottom() / 2, z);
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    public void m18953o0o00o0o00(boolean z) {
        this.f19021OoOO0OoOO0 = z;
        m18955o0o0o0o0();
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public final void m18954o0o0Oo0o0O(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float fM18923OoOooOoOoo = m18923OoOooOoOoo(this.f19001O0o00O0o00);
        float fM18922OoOoOOoOoO = m18922OoOoOOoOoO(this.f19001O0o00O0o00);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f19004O0oO0O0oO0.reset();
        float f = intrinsicWidth;
        float f2 = fM18923OoOooOoOoo / f;
        float f3 = intrinsicHeight;
        float f4 = fM18922OoOoOOoOoO / f3;
        ImageView.ScaleType scaleType = this.f19022OoOoOOoOoO;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f19004O0oO0O0oO0.postTranslate((fM18923OoOooOoOoo - f) / 2.0f, (fM18922OoOoOOoOoO - f3) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            this.f19004O0oO0O0oO0.postScale(fMax, fMax);
            this.f19004O0oO0O0oO0.postTranslate((fM18923OoOooOoOoo - (f * fMax)) / 2.0f, (fM18922OoOoOOoOoO - (f3 * fMax)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            this.f19004O0oO0O0oO0.postScale(fMin, fMin);
            this.f19004O0oO0O0oO0.postTranslate((fM18923OoOooOoOoo - (f * fMin)) / 2.0f, (fM18922OoOoOOoOoO - (f3 * fMin)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, fM18923OoOooOoOoo, fM18922OoOoOOoOoO);
            if (((int) this.f19014Oo0OOOo0OO) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f3, f);
            }
            int i = oOOoooOOoo.f19038oOooOoOooO[this.f19022OoOoOOoOoO.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.f19004O0oO0O0oO0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.f19004O0oO0O0oO0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.f19004O0oO0O0oO0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            } else if ((f3 * 1.0f) / f > (fM18922OoOoOOoOoO * 1.0f) / fM18923OoOooOoOoo) {
                this.f19024OoOoOoOo = true;
                this.f19004O0oO0O0oO0.setRectToRect(rectF, new RectF(0.0f, 0.0f, fM18923OoOooOoOoo, f3 * f2), Matrix.ScaleToFit.START);
            } else {
                this.f19004O0oO0O0oO0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            }
        }
        m18931OooooOoooo();
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters */
    public void m18955o0o0o0o0() {
        if (this.f19021OoOO0OoOO0) {
            m18954o0o0Oo0o0O(this.f19001O0o00O0o00.getDrawable());
        } else {
            m18931OooooOoooo();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        m18954o0o0Oo0o0O(this.f19001O0o00O0o00.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315ooOOooOO.O0o00O0o00.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public void m18939o00Ooo00Oo(p315ooOOooOO.oOOoooOOoo oooooooooo) {
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public void m18941o00o0o00o0(p315ooOOooOO.O000oO000o o000oO000o) {
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public void m18942o00ooo00oo(p315ooOOooOO.O00ooO00oo o00ooO00oo) {
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public void m18943o0O0Oo0O0O(O0OOoO0OOo o0OOoO0OOo) {
    }

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public void m18944o0O0oo0O0o(O0Oo0O0Oo0 o0Oo0O0Oo0) {
    }

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public void m18945o0OO0o0OO0(InterfaceC6663O0OooO0Ooo interfaceC6663O0OooO0Ooo) {
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public void m18956oo000oo000(O0O0oO0O0o o0O0oO0O0o) {
    }
}
