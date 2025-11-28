package com.shortreel.base.util.view.SuperTextView;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.shortreel.base.util.view.SuperTextView.oOooOoOooO;
import com.shortreel.drama.R$styleable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import p103Oo00Oo00.AbstractC1154oOooOoOooO;
import p142OoOoOoOo.AbstractC1335oOooooOooo;
import p158OooOOooO.C1422oOooooOooo;

/* loaded from: classes6.dex */
public class SuperTextView extends AppCompatTextView {

    /* renamed from: oOOOOǡoOOOOՔǡ, reason: contains not printable characters */
    public static final int f13999oOOOOoOOOO = O0O0oO0O0o.CENTER.code;

    /* renamed from: oOOOoǢoOOOoӿǢ, reason: contains not printable characters */
    public static final int f14000oOOOooOOOo = O00ooO00oo.BEFORE_TEXT.code;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float f14001O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f14002O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f14003O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f14004O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f14005O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f14006O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float f14007O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f14008O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public O00ooO00oo f14009O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public O00ooO00oo f14010O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public O0O0oO0O0o f14011O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public O0O0oO0O0o f14012O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f14013O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public Paint f14014O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean f14015O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int f14016OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int f14017OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public Drawable f14018OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public Drawable f14019Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public boolean f14020Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public O000oO000o f14021Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public boolean f14022Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public int f14023Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean f14024OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public float f14025OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public int f14026OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public boolean f14027OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public Path f14028OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public Path f14029OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public Thread f14030OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public RectF f14031Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public RectF f14032Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public float[] f14033Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public float[] f14034OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public float[] f14035Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public float[] f14036OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public float[] f14037OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public float[] f14038OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public float f14039o0000o0000;

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public float f14040o000Oo000O;

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public float f14041o000oo000o;

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public float f14042o000o000;

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public float[] f14043o00O0o00O0;

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public float f14044o00OOo00OO;

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public float f14045o00Ooo00Oo;

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public float f14046o00Oo00O;

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public float f14047o00o0o00o0;

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public boolean f14048o00ooo00oo;

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public int f14049o0O0Oo0O0O;

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public Runnable f14050o0O0oo0O0o;

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public int f14051o0OO0o0OO0;

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public EnumC5488O0OooO0Ooo f14052o0OOOo0OOO;

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public LinearGradient f14053o0OOoo0OOo;

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public int f14054o0OOo0OO;

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public boolean f14055o0Oo0o0Oo0;

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public int f14056o0OoOo0OoO;

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public EnumC5488O0OooO0Ooo f14057o0Oooo0Ooo;

    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters */
    public int f14058o0Ooo0Oo;

    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    public boolean f14059o0o00o0o00;

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public int f14060o0o0Oo0o0O;

    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters */
    public LinearGradient f14061o0o0o0o0;

    /* renamed from: o0oO0ǁo0oO0Ҋǁ, reason: contains not printable characters */
    public int f14062o0oO0o0oO0;

    /* renamed from: o0oOOǃo0oOO࣒ǃ, reason: contains not printable characters */
    public BitmapShader f14063o0oOOo0oOO;

    /* renamed from: o0oOǂo0oOЪǂ, reason: contains not printable characters */
    public boolean f14064o0oOo0oO;

    /* renamed from: o0oo0ǅo0oo0࣪ǅ, reason: contains not printable characters */
    public List f14065o0oo0o0oo0;

    /* renamed from: o0ooOǇo0ooO݁Ǉ, reason: contains not printable characters */
    public Runnable f14066o0ooOo0ooO;

    /* renamed from: o0ooǆo0ooӗǆ, reason: contains not printable characters */
    public List f14067o0ooo0oo;

    /* renamed from: oO000ǋoO000ٷǋ, reason: contains not printable characters */
    public boolean f14068oO000oO000;

    /* renamed from: oO00OǍoO00O߾Ǎ, reason: contains not printable characters */
    public boolean f14069oO00OoO00O;

    /* renamed from: oO00oǏoO00oӊǏ, reason: contains not printable characters */
    public String f14070oO00ooO00o;

    /* renamed from: oO0O0ǊoO0O0ѰǊ, reason: contains not printable characters */
    public boolean f14071oO0O0oO0O0;

    /* renamed from: oO0OOǎoO0OOĚǎ, reason: contains not printable characters */
    public String f14072oO0OOoO0OO;

    /* renamed from: oO0OoǓoO0Oo̯Ǔ, reason: contains not printable characters */
    public float f14073oO0OooO0Oo;

    /* renamed from: oO0o0ǔoO0o0Цǔ, reason: contains not printable characters */
    public int f14074oO0o0oO0o0;

    /* renamed from: oO0oOǖoO0oOฒǖ, reason: contains not printable characters */
    public int[] f14075oO0oOoO0oO;

    /* renamed from: oO0ooǗoO0ooԍǗ, reason: contains not printable characters */
    public Canvas f14076oO0oooO0oo;

    /* renamed from: oO0oǕoO0oՏǕ, reason: contains not printable characters */
    public float f14077oO0ooO0o;

    /* renamed from: oOO00ǚoOO00ྰǚ, reason: contains not printable characters */
    public Canvas f14078oOO00oOO00;

    /* renamed from: oOO0OǜoOO0Oβǜ, reason: contains not printable characters */
    public Bitmap f14079oOO0OoOO0O;

    /* renamed from: oOO0ǛoOO0ĝǛ, reason: contains not printable characters */
    public Bitmap f14080oOO0oOO0;

    /* renamed from: oOOO0ǟoOOO0ࠡǟ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f14081oOOO0oOOO0;

    /* renamed from: oOOOǠoOOOྺǠ, reason: contains not printable characters */
    public Rect f14082oOOOoOOO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f14083oOOoooOOoo;

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public boolean f14084oo000oo000;

    /* renamed from: ooO00ǒooO00Οǒ, reason: contains not printable characters */
    public int f14085ooO00ooO00;

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$O000oŠO000o͗Š, reason: invalid class name */
    public static abstract class O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOooOoOooO f14086oOooOoOooO = oOooOoOooO.BEFORE_TEXT;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f14087oOooooOooo = 2;

        /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
        public enum oOooOoOooO {
            BEFORE_DRAWABLE,
            BEFORE_TEXT,
            AT_LAST
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public oOooOoOooO m12393O000oO000o() {
            return this.f14086oOooOoOooO;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int m12394O00ooO00oo() {
            return this.f14087oOooooOooo;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public abstract boolean mo3709O0O0oO0O0o(SuperTextView superTextView, MotionEvent motionEvent);

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public O000oO000o m12395O0OOoO0OOo(oOooOoOooO oooooooooo) {
            this.f14086oOooOoOooO = oooooooooo;
            return this;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final O000oO000o m12396O0Oo0O0Oo0(int i) {
            this.f14087oOooooOooo = i;
            return this;
        }

        /* renamed from: oOOooşoOOooವş */
        public abstract void mo3713oOOoooOOoo(SuperTextView superTextView, Canvas canvas);
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$O00ooťO00ooӂť, reason: invalid class name */
    public enum O00ooO00oo {
        BEFORE_TEXT(0),
        AFTER_TEXT(1);

        public int code;

        O00ooO00oo(int i) {
            this.code = i;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static O00ooO00oo m12399oOooooOooo(int i) {
            for (O00ooO00oo o00ooO00oo : values()) {
                if (o00ooO00oo.code == i) {
                    return o00ooO00oo;
                }
            }
            return BEFORE_TEXT;
        }
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public enum O0O0oO0O0o {
        LEFT(0),
        TOP(1),
        RIGHT(2),
        BOTTOM(3),
        CENTER(4),
        FILL(5),
        LEFT_TOP(6),
        RIGHT_TOP(7),
        LEFT_BOTTOM(8),
        RIGHT_BOTTOM(9);

        public int code;

        O0O0oO0O0o(int i) {
            this.code = i;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static O0O0oO0O0o m12401oOooooOooo(int i) {
            for (O0O0oO0O0o o0O0oO0O0o : values()) {
                if (o0O0oO0O0o.code == i) {
                    return o0O0oO0O0o;
                }
            }
            return CENTER;
        }
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$O0OOoŨO0OOoચŨ, reason: invalid class name */
    public interface O0OOoO0OOo {
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
    public enum O0Oo0O0Oo0 {
        FIT_XY(0),
        FIT_CENTER(1),
        CENTER(2);

        public int code;

        O0Oo0O0Oo0(int i) {
            this.code = i;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static O0Oo0O0Oo0 m12403oOooooOooo(int i) {
            for (O0Oo0O0Oo0 o0Oo0O0Oo0 : values()) {
                if (o0Oo0O0Oo0.code == i) {
                    return o0Oo0O0Oo0;
                }
            }
            return CENTER;
        }
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
    public enum EnumC5488O0OooO0Ooo {
        TOP_TO_BOTTOM(0),
        BOTTOM_TO_TOP(1),
        LEFT_TO_RIGHT(2),
        RIGHT_TO_LEFT(3);

        public int code;

        EnumC5488O0OooO0Ooo(int i) {
            this.code = i;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static EnumC5488O0OooO0Ooo m12405oOooooOooo(int i) {
            for (EnumC5488O0OooO0Ooo enumC5488O0OooO0Ooo : values()) {
                if (enumC5488O0OooO0Ooo.code == i) {
                    return enumC5488O0OooO0Ooo;
                }
            }
            return TOP_TO_BOTTOM;
        }
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements Runnable {
        public oOOoooOOoo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SuperTextView.this.postInvalidate();
        }
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements Runnable {
        public oOoOoOoO() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (SuperTextView.this.f14024OoO0OOoO0O) {
                synchronized (SuperTextView.this.f14050o0O0oo0O0o) {
                    SuperTextView superTextView = SuperTextView.this;
                    superTextView.post(superTextView.f14050o0O0oo0O0o);
                }
                try {
                    Thread.sleep(1000 / SuperTextView.this.f14049o0O0Oo0O0O);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    SuperTextView.this.f14024OoO0OOoO0O = false;
                }
            }
            SuperTextView.this.f14030OoOoOoOo = null;
            if (SuperTextView.this.f14027OoOO0OoOO0) {
                SuperTextView.this.m12388Ooo0oOoo0o();
            }
        }
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5489oOooOoOooO implements oOooOoOooO.InterfaceC0453oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ String f14118oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ boolean f14119oOooooOooo;

        public C5489oOooOoOooO(String str, boolean z) {
            this.f14118oOooOoOooO = str;
            this.f14119oOooooOooo = z;
        }

        @Override // com.shortreel.base.util.view.SuperTextView.oOooOoOooO.InterfaceC0453oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo12406oOooOoOooO(Drawable drawable) {
            if (SuperTextView.this.getContext() == null || drawable == null || !TextUtils.equals(SuperTextView.this.f14072oO0OOoO0OO, this.f14118oOooOoOooO)) {
                return;
            }
            SuperTextView.this.f14064o0oOo0oO = this.f14119oOooooOooo;
            SuperTextView.this.m12383OoOoOOoOoO(drawable);
        }
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.SuperTextView$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5490oOooooOooo implements oOooOoOooO.InterfaceC0453oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ String f14120oOooOoOooO;

        public C5490oOooooOooo(String str) {
            this.f14120oOooOoOooO = str;
        }

        @Override // com.shortreel.base.util.view.SuperTextView.oOooOoOooO.InterfaceC0453oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public void mo12406oOooOoOooO(Drawable drawable) {
            if (SuperTextView.this.getContext() == null || drawable == null || !TextUtils.equals(SuperTextView.this.f14070oO00ooO00o, this.f14120oOooOoOooO)) {
                return;
            }
            SuperTextView.this.m12384OoOooOoOoo(drawable);
        }
    }

    public SuperTextView(Context context) {
        super(context);
        this.f14083oOOoooOOoo = 0;
        this.f14024OoO0OOoO0O = false;
        this.f14027OoOO0OoOO0 = false;
        this.f14033Ooo0oOoo0o = new float[2];
        this.f14034OooOoOooOo = new float[2];
        this.f14035Oooo0Oooo0 = new float[2];
        this.f14038OoooOooo = new float[2];
        this.f14037OooooOoooo = new float[8];
        this.f14036OoooOOoooO = new float[4];
        this.f14043o00O0o00O0 = new float[4];
        this.f14049o0O0Oo0O0O = 60;
        this.f14060o0o0Oo0o0O = -99;
        this.f14062o0oO0o0oO0 = -99;
        this.f14065o0oo0o0oo0 = new ArrayList();
        this.f14067o0ooo0oo = new ArrayList();
        this.f14068oO000oO000 = false;
        this.f14069oO00OoO00O = false;
        this.f14085ooO00ooO00 = -99;
        this.f14073oO0OooO0Oo = -1000.0f;
        this.f14074oO0o0oO0o0 = -99;
        this.f14077oO0ooO0o = -1000.0f;
        this.f14081oOOO0oOOO0 = O0Oo0O0Oo0.CENTER;
        m12357Oo0OOOo0OO(context, null);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    private void m12357Oo0OOOo0OO(Context context, AttributeSet attributeSet) {
        m12376Oo0OoOo0Oo(context, attributeSet);
        this.f14014O0oooO0ooo = new Paint();
        m12378Oo0oOOo0oO();
    }

    private float[] getDrawable2Bounds() {
        int i = 0;
        while (true) {
            float[] fArr = this.f14043o00O0o00O0;
            if (i >= fArr.length) {
                break;
            }
            fArr[i] = 0.0f;
            i++;
        }
        float f = this.f14046o00Oo00O;
        if (f == 0.0f) {
            f = this.f14016OOOoOOOo / 2.0f;
        }
        this.f14046o00Oo00O = f;
        float f2 = this.f14044o00OOo00OO;
        if (f2 == 0.0f) {
            f2 = this.f14017OOo0OOo0 / 2.0f;
        }
        this.f14044o00OOo00OO = f2;
        switch (this.f14012O0oOoO0oOo) {
            case LEFT:
                float[] fArr2 = this.f14043o00O0o00O0;
                float f3 = this.f14045o00Ooo00Oo + 0.0f;
                fArr2[0] = f3;
                float f4 = this.f14044o00OOo00OO;
                float f5 = ((this.f14017OOo0OOo0 / 2.0f) - (f4 / 2.0f)) + this.f14047o00o0o00o0;
                fArr2[1] = f5;
                fArr2[2] = f3 + this.f14046o00Oo00O;
                fArr2[3] = f5 + f4;
                break;
            case TOP:
                float[] fArr3 = this.f14043o00O0o00O0;
                float f6 = this.f14046o00Oo00O;
                float f7 = ((this.f14016OOOoOOOo / 2.0f) - (f6 / 2.0f)) + this.f14045o00Ooo00Oo;
                fArr3[0] = f7;
                float f8 = this.f14047o00o0o00o0 + 0.0f;
                fArr3[1] = f8;
                fArr3[2] = f7 + f6;
                fArr3[3] = f8 + this.f14044o00OOo00OO;
                break;
            case RIGHT:
                float[] fArr4 = this.f14043o00O0o00O0;
                float f9 = this.f14016OOOoOOOo;
                float f10 = this.f14046o00Oo00O;
                float f11 = (f9 - f10) + this.f14045o00Ooo00Oo;
                fArr4[0] = f11;
                float f12 = this.f14017OOo0OOo0 / 2;
                float f13 = this.f14044o00OOo00OO;
                float f14 = (f12 - (f13 / 2.0f)) + this.f14047o00o0o00o0;
                fArr4[1] = f14;
                fArr4[2] = f11 + f10;
                fArr4[3] = f14 + f13;
                break;
            case BOTTOM:
                float[] fArr5 = this.f14043o00O0o00O0;
                float f15 = this.f14046o00Oo00O;
                float f16 = ((this.f14016OOOoOOOo / 2.0f) - (f15 / 2.0f)) + this.f14045o00Ooo00Oo;
                fArr5[0] = f16;
                float f17 = this.f14017OOo0OOo0;
                float f18 = this.f14044o00OOo00OO;
                float f19 = (f17 - f18) + this.f14047o00o0o00o0;
                fArr5[1] = f19;
                fArr5[2] = f16 + f15;
                fArr5[3] = f19 + f18;
                break;
            case CENTER:
                float[] fArr6 = this.f14043o00O0o00O0;
                float f20 = this.f14046o00Oo00O;
                float f21 = ((this.f14016OOOoOOOo / 2.0f) - (f20 / 2.0f)) + this.f14045o00Ooo00Oo;
                fArr6[0] = f21;
                float f22 = this.f14017OOo0OOo0 / 2;
                float f23 = this.f14044o00OOo00OO;
                float f24 = (f22 - (f23 / 2.0f)) + this.f14047o00o0o00o0;
                fArr6[1] = f24;
                fArr6[2] = f21 + f20;
                fArr6[3] = f24 + f23;
                break;
            case FILL:
                float[] fArr7 = this.f14043o00O0o00O0;
                fArr7[0] = 0.0f;
                fArr7[1] = 0.0f;
                fArr7[2] = this.f14016OOOoOOOo;
                fArr7[3] = this.f14017OOo0OOo0;
                break;
            case LEFT_TOP:
                float[] fArr8 = this.f14043o00O0o00O0;
                float f25 = this.f14045o00Ooo00Oo + 0.0f;
                fArr8[0] = f25;
                float f26 = this.f14047o00o0o00o0 + 0.0f;
                fArr8[1] = f26;
                fArr8[2] = f25 + this.f14046o00Oo00O;
                fArr8[3] = f26 + this.f14044o00OOo00OO;
                break;
            case RIGHT_TOP:
                float[] fArr9 = this.f14043o00O0o00O0;
                float f27 = this.f14016OOOoOOOo;
                float f28 = this.f14046o00Oo00O;
                float f29 = (f27 - f28) + this.f14045o00Ooo00Oo;
                fArr9[0] = f29;
                float f30 = this.f14047o00o0o00o0 + 0.0f;
                fArr9[1] = f30;
                fArr9[2] = f29 + f28;
                fArr9[3] = f30 + this.f14044o00OOo00OO;
                break;
            case LEFT_BOTTOM:
                float[] fArr10 = this.f14043o00O0o00O0;
                float f31 = this.f14045o00Ooo00Oo + 0.0f;
                fArr10[0] = f31;
                float f32 = this.f14017OOo0OOo0;
                float f33 = this.f14044o00OOo00OO;
                float f34 = (f32 - f33) + this.f14047o00o0o00o0;
                fArr10[1] = f34;
                fArr10[2] = f31 + this.f14046o00Oo00O;
                fArr10[3] = f34 + f33;
                break;
            case RIGHT_BOTTOM:
                float[] fArr11 = this.f14043o00O0o00O0;
                float f35 = this.f14016OOOoOOOo;
                float f36 = this.f14046o00Oo00O;
                float f37 = (f35 - f36) + this.f14045o00Ooo00Oo;
                fArr11[0] = f37;
                float f38 = this.f14017OOo0OOo0;
                float f39 = this.f14044o00OOo00OO;
                float f40 = (f38 - f39) + this.f14047o00o0o00o0;
                fArr11[1] = f40;
                fArr11[2] = f37 + f36;
                fArr11[3] = f40 + f39;
                break;
        }
        return this.f14043o00O0o00O0;
    }

    private float[] getDrawableBounds() {
        int i = 0;
        while (true) {
            float[] fArr = this.f14036OoooOOoooO;
            if (i >= fArr.length) {
                break;
            }
            fArr[i] = 0.0f;
            i++;
        }
        float f = this.f14039o0000o0000;
        if (f == 0.0f) {
            f = this.f14016OOOoOOOo / 2.0f;
        }
        this.f14039o0000o0000 = f;
        float f2 = this.f14042o000o000;
        if (f2 == 0.0f) {
            f2 = this.f14017OOo0OOo0 / 2.0f;
        }
        this.f14042o000o000 = f2;
        switch (this.f14011O0oOOO0oOO) {
            case LEFT:
                float[] fArr2 = this.f14036OoooOOoooO;
                float f3 = this.f14040o000Oo000O + 0.0f;
                fArr2[0] = f3;
                float f4 = this.f14042o000o000;
                float f5 = ((this.f14017OOo0OOo0 / 2.0f) - (f4 / 2.0f)) + this.f14041o000oo000o;
                fArr2[1] = f5;
                fArr2[2] = f3 + this.f14039o0000o0000;
                fArr2[3] = f5 + f4;
                break;
            case TOP:
                float[] fArr3 = this.f14036OoooOOoooO;
                float f6 = this.f14039o0000o0000;
                float f7 = ((this.f14016OOOoOOOo / 2.0f) - (f6 / 2.0f)) + this.f14040o000Oo000O;
                fArr3[0] = f7;
                float f8 = this.f14041o000oo000o + 0.0f;
                fArr3[1] = f8;
                fArr3[2] = f7 + f6;
                fArr3[3] = f8 + this.f14042o000o000;
                break;
            case RIGHT:
                float[] fArr4 = this.f14036OoooOOoooO;
                float f9 = this.f14016OOOoOOOo;
                float f10 = this.f14039o0000o0000;
                float f11 = (f9 - f10) + this.f14040o000Oo000O;
                fArr4[0] = f11;
                float f12 = this.f14017OOo0OOo0 / 2;
                float f13 = this.f14042o000o000;
                float f14 = (f12 - (f13 / 2.0f)) + this.f14041o000oo000o;
                fArr4[1] = f14;
                fArr4[2] = f11 + f10;
                fArr4[3] = f14 + f13;
                break;
            case BOTTOM:
                float[] fArr5 = this.f14036OoooOOoooO;
                float f15 = this.f14039o0000o0000;
                float f16 = ((this.f14016OOOoOOOo / 2.0f) - (f15 / 2.0f)) + this.f14040o000Oo000O;
                fArr5[0] = f16;
                float f17 = this.f14017OOo0OOo0;
                float f18 = this.f14042o000o000;
                float f19 = (f17 - f18) + this.f14041o000oo000o;
                fArr5[1] = f19;
                fArr5[2] = f16 + f15;
                fArr5[3] = f19 + f18;
                break;
            case CENTER:
                float[] fArr6 = this.f14036OoooOOoooO;
                float f20 = this.f14039o0000o0000;
                float f21 = ((this.f14016OOOoOOOo / 2.0f) - (f20 / 2.0f)) + this.f14040o000Oo000O;
                fArr6[0] = f21;
                float f22 = this.f14017OOo0OOo0 / 2;
                float f23 = this.f14042o000o000;
                float f24 = (f22 - (f23 / 2.0f)) + this.f14041o000oo000o;
                fArr6[1] = f24;
                fArr6[2] = f21 + f20;
                fArr6[3] = f24 + f23;
                break;
            case FILL:
                float[] fArr7 = this.f14036OoooOOoooO;
                fArr7[0] = 0.0f;
                fArr7[1] = 0.0f;
                fArr7[2] = this.f14016OOOoOOOo;
                fArr7[3] = this.f14017OOo0OOo0;
                break;
            case LEFT_TOP:
                float[] fArr8 = this.f14036OoooOOoooO;
                float f25 = this.f14040o000Oo000O + 0.0f;
                fArr8[0] = f25;
                float f26 = this.f14041o000oo000o + 0.0f;
                fArr8[1] = f26;
                fArr8[2] = f25 + this.f14039o0000o0000;
                fArr8[3] = f26 + this.f14042o000o000;
                break;
            case RIGHT_TOP:
                float[] fArr9 = this.f14036OoooOOoooO;
                float f27 = this.f14016OOOoOOOo;
                float f28 = this.f14039o0000o0000;
                float f29 = (f27 - f28) + this.f14040o000Oo000O;
                fArr9[0] = f29;
                float f30 = this.f14041o000oo000o + 0.0f;
                fArr9[1] = f30;
                fArr9[2] = f29 + f28;
                fArr9[3] = f30 + this.f14042o000o000;
                break;
            case LEFT_BOTTOM:
                float[] fArr10 = this.f14036OoooOOoooO;
                float f31 = this.f14040o000Oo000O + 0.0f;
                fArr10[0] = f31;
                float f32 = this.f14017OOo0OOo0;
                float f33 = this.f14042o000o000;
                float f34 = (f32 - f33) + this.f14041o000oo000o;
                fArr10[1] = f34;
                fArr10[2] = f31 + this.f14039o0000o0000;
                fArr10[3] = f34 + f33;
                break;
            case RIGHT_BOTTOM:
                float[] fArr11 = this.f14036OoooOOoooO;
                float f35 = this.f14016OOOoOOOo;
                float f36 = this.f14039o0000o0000;
                float f37 = (f35 - f36) + this.f14040o000Oo000O;
                fArr11[0] = f37;
                float f38 = this.f14017OOo0OOo0;
                float f39 = this.f14042o000o000;
                float f40 = (f38 - f39) + this.f14041o000oo000o;
                fArr11[1] = f40;
                fArr11[2] = f37 + f36;
                fArr11[3] = f40 + f39;
                break;
        }
        return this.f14036OoooOOoooO;
    }

    private void setTextColorNoInvalidate(int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT > 28) {
            setTextColor(i);
            return;
        }
        try {
            Field declaredField = TextView.class.getDeclaredField("mCurTextColor");
            declaredField.setAccessible(true);
            declaredField.set(this, Integer.valueOf(i));
            declaredField.setAccessible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m12362O0OooO0Ooo(O000oO000o o000oO000o) {
        if (o000oO000o != null) {
            o000oO000o.m12396O0Oo0O0Oo0(1);
            this.f14065o0oo0o0oo0.add(this.f14083oOOoooOOoo, o000oO000o);
            this.f14083oOOoooOOoo++;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m12363O0o00O0o00(Canvas canvas) {
        int i = this.f14060o0o0Oo0o0O;
        if (i == -99 && this.f14062o0oO0o0oO0 == -99) {
            return;
        }
        if (this.f14021Oo0OoOo0Oo == null) {
            O000oO000o o000oO000oM3712O0o0OO0o0O = new p151Ooo0Ooo0.oOooOoOooO(i).m3712O0o0OO0o0O(this.f14062o0oO0o0oO0);
            this.f14021Oo0OoOo0Oo = o000oO000oM3712O0o0OO0o0O;
            m12362O0OooO0Ooo(o000oO000oM3712O0o0OO0o0O);
        }
        ((p151Ooo0Ooo0.oOooOoOooO) this.f14021Oo0OoOo0Oo).m3712O0o0OO0o0O(this.f14062o0oO0o0oO0);
        ((p151Ooo0Ooo0.oOooOoOooO) this.f14021Oo0OoOo0Oo).m3711O0o00O0o00(this.f14060o0o0Oo0o0O);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m12364O0o0OO0o0O() {
        if (this.f14050o0O0oo0O0o == null) {
            this.f14050o0O0oo0O0o = new oOOoooOOoo();
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final int[] m12365O0o0oO0o0o(Drawable drawable) {
        int i;
        int i2;
        int i3;
        int i4;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = this.f14016OOOoOOOo;
        }
        if (intrinsicHeight <= 0) {
            intrinsicHeight = this.f14017OOo0OOo0;
        }
        int i5 = this.f14016OOOoOOOo;
        int i6 = this.f14017OOo0OOo0;
        if (this.f14075oO0oOoO0oO == null) {
            this.f14075oO0oOoO0oO = new int[4];
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f14081oOOO0oOOO0;
        if (o0Oo0O0Oo0 == O0Oo0O0Oo0.FIT_CENTER) {
            float f = intrinsicWidth;
            float f2 = intrinsicHeight;
            if (f / i5 > f2 / i6) {
                i4 = (int) (i5 / (f / f2));
                i3 = i5;
            } else {
                i3 = (int) ((f / f2) * i6);
                i4 = i6;
            }
            int[] iArr = this.f14075oO0oOoO0oO;
            iArr[0] = i3;
            iArr[1] = i4;
            iArr[2] = (i5 / 2) - (i3 / 2);
            iArr[3] = (i6 / 2) - (i4 / 2);
        } else if (o0Oo0O0Oo0 == O0Oo0O0Oo0.FIT_XY) {
            int[] iArr2 = this.f14075oO0oOoO0oO;
            iArr2[0] = i5;
            iArr2[1] = i6;
            iArr2[2] = 0;
            iArr2[3] = 0;
        } else {
            float f3 = intrinsicWidth;
            float f4 = intrinsicHeight;
            if (f3 / i5 > f4 / i6) {
                i2 = (int) ((f3 / f4) * i6);
                i = i6;
            } else {
                i = (int) (i5 / (f3 / f4));
                i2 = i5;
            }
            int[] iArr3 = this.f14075oO0oOoO0oO;
            iArr3[0] = i2;
            iArr3[1] = i;
            iArr3[2] = -((i2 / 2) - (i5 / 2));
            iArr3[3] = -((i / 2) - (i6 / 2));
        }
        return this.f14075oO0oOoO0oO;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final LinearGradient m12366O0oO0O0oO0(int i, int i2, EnumC5488O0OooO0Ooo enumC5488O0OooO0Ooo, float f, float f2, float f3, float f4) {
        int i3;
        int i4;
        float f5;
        float f6;
        if (i == 0 || i2 == 0) {
            return null;
        }
        int iOrdinal = enumC5488O0OooO0Ooo.ordinal();
        if (iOrdinal == 0) {
            i3 = i;
            i4 = i2;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    i3 = i;
                    i4 = i2;
                } else {
                    if (iOrdinal != 3) {
                        i3 = i;
                        i4 = i2;
                        f5 = f3;
                        f6 = f4;
                        return new LinearGradient(f, f2, f5, f6, i3, i4, Shader.TileMode.CLAMP);
                    }
                    i4 = i;
                    i3 = i2;
                }
                f6 = f2;
                f5 = f3;
                return new LinearGradient(f, f2, f5, f6, i3, i4, Shader.TileMode.CLAMP);
            }
            i4 = i;
            i3 = i2;
        }
        f5 = f;
        f6 = f4;
        return new LinearGradient(f, f2, f5, f6, i3, i4, Shader.TileMode.CLAMP);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m12367O0oOOO0oOO(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f14063o0oOOo0oOO == null) {
            if (this.f14018OOoOOOoO.getIntrinsicHeight() <= 0 || this.f14018OOoOOOoO.getIntrinsicWidth() <= 0) {
                this.f14018OOoOOOoO.getBounds().set(0, 0, this.f14016OOOoOOOo, this.f14017OOo0OOo0);
            }
            int[] iArrM12365O0o0oO0o0o = m12365O0o0oO0o0o(this.f14018OOoOOOoO);
            if (this.f14081oOOO0oOOO0 == O0Oo0O0Oo0.FIT_CENTER) {
                Canvas canvas3 = this.f14076oO0oooO0oo;
                if (canvas3 == null || canvas3.getWidth() != this.f14016OOOoOOOo || this.f14076oO0oooO0oo.getHeight() != this.f14017OOo0OOo0) {
                    Bitmap bitmap = this.f14080oOO0oOO0;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.f14080oOO0oOO0 = null;
                        this.f14076oO0oooO0oo = null;
                    }
                    Bitmap bitmap2 = this.f14079oOO0OoOO0O;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        this.f14079oOO0OoOO0O = null;
                        this.f14078oOO00oOO00 = null;
                    }
                    int i = this.f14016OOOoOOOo;
                    int i2 = this.f14017OOo0OOo0;
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    this.f14080oOO0oOO0 = Bitmap.createBitmap(i, i2, config);
                    this.f14076oO0oooO0oo = new Canvas(this.f14080oOO0oOO0);
                    this.f14079oOO0OoOO0O = Bitmap.createBitmap(this.f14016OOOoOOOo, this.f14017OOo0OOo0, config);
                    this.f14078oOO00oOO00 = new Canvas(this.f14079oOO0OoOO0O);
                }
            } else {
                Canvas canvas4 = this.f14076oO0oooO0oo;
                if (canvas4 == null || canvas4.getWidth() != iArrM12365O0o0oO0o0o[0] || this.f14076oO0oooO0oo.getHeight() != iArrM12365O0o0oO0o0o[1]) {
                    Bitmap bitmap3 = this.f14080oOO0oOO0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                        this.f14080oOO0oOO0 = null;
                        this.f14076oO0oooO0oo = null;
                    }
                    Bitmap bitmap4 = this.f14079oOO0OoOO0O;
                    if (bitmap4 != null) {
                        bitmap4.recycle();
                        this.f14079oOO0OoOO0O = null;
                        this.f14078oOO00oOO00 = null;
                    }
                    this.f14080oOO0oOO0 = Bitmap.createBitmap(iArrM12365O0o0oO0o0o[0], iArrM12365O0o0oO0o0o[1], Bitmap.Config.ARGB_8888);
                    this.f14076oO0oooO0oo = new Canvas(this.f14080oOO0oOO0);
                }
            }
            Canvas canvas5 = this.f14076oO0oooO0oo;
            PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
            canvas5.drawColor(0, mode);
            Canvas canvas6 = this.f14078oOO00oOO00;
            if (canvas6 != null) {
                canvas6.drawColor(0, mode);
            }
            Bitmap bitmap5 = this.f14080oOO0oOO0;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f14063o0oOOo0oOO = new BitmapShader(bitmap5, tileMode, tileMode);
            z = true;
        } else {
            z = false;
        }
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnCreateDrawableBackgroundShaderEnd", System.currentTimeMillis() - jCurrentTimeMillis));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (this.f14076oO0oooO0oo != null && z) {
            if (this.f14082oOOOoOOO == null) {
                this.f14082oOOOoOOO = new Rect();
            }
            this.f14082oOOOoOOO.set(this.f14018OOoOOOoO.getBounds());
            Rect bounds = this.f14018OOoOOOoO.getBounds();
            int[] iArr = this.f14075oO0oOoO0oO;
            int i3 = iArr[2];
            int i4 = iArr[3];
            bounds.set(i3, i4, iArr[0] + i3, iArr[1] + i4);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (this.f14081oOOO0oOOO0 != O0Oo0O0Oo0.FIT_CENTER || (canvas2 = this.f14078oOO00oOO00) == null) {
                this.f14076oO0oooO0oo.drawColor(0, PorterDuff.Mode.CLEAR);
                this.f14018OOoOOOoO.draw(this.f14076oO0oooO0oo);
            } else {
                PorterDuff.Mode mode2 = PorterDuff.Mode.CLEAR;
                canvas2.drawColor(0, mode2);
                this.f14018OOoOOOoO.draw(this.f14078oOO00oOO00);
                int color = this.f14014O0oooO0ooo.getColor();
                this.f14014O0oooO0ooo.setColor(-1);
                this.f14076oO0oooO0oo.drawColor(0, mode2);
                this.f14076oO0oooO0oo.drawBitmap(this.f14079oOO0OoOO0O, 0.0f, 0.0f, this.f14014O0oooO0ooo);
                this.f14014O0oooO0ooo.setColor(color);
            }
            p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnCopyDrawableBackgroundToShaderEnd", System.currentTimeMillis() - jCurrentTimeMillis3));
            this.f14018OOoOOOoO.getBounds().set(this.f14082oOOOoOOO);
        }
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnUpdateDrawableBackgroundShaderEnd", System.currentTimeMillis() - jCurrentTimeMillis2));
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (this.f14063o0oOOo0oOO != null) {
            Shader shader = this.f14014O0oooO0ooo.getShader();
            int color2 = this.f14014O0oooO0ooo.getColor();
            this.f14014O0oooO0ooo.setColor(-1);
            this.f14014O0oooO0ooo.setShader(this.f14063o0oOOo0oOO);
            canvas.drawPath(this.f14029OoOooOoOoo, this.f14014O0oooO0ooo);
            this.f14014O0oooO0ooo.setShader(shader);
            this.f14014O0oooO0ooo.setColor(color2);
        }
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawDrawableBackgroundShaderEnd", System.currentTimeMillis() - jCurrentTimeMillis4));
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m12368O0oOoO0oOo(Canvas canvas) {
        SuperTextView superTextView;
        Shader shader = getPaint().getShader();
        if (getLayout() != null && getLayout().getLineCount() > 0) {
            float lineLeft = getLayout().getLineLeft(0);
            int lineTop = getLayout().getLineTop(0);
            float lineWidth = getLayout().getLineWidth(0) + lineLeft;
            float height = getLayout().getHeight() + lineTop;
            if (getLayout().getLineCount() > 1) {
                for (int i = 1; i < getLayout().getLineCount(); i++) {
                    if (lineLeft > getLayout().getLineLeft(i)) {
                        lineLeft = getLayout().getLineLeft(i);
                    }
                    if (lineWidth < getLayout().getLineWidth(i) + lineLeft) {
                        lineWidth = getLayout().getLineWidth(i) + lineLeft;
                    }
                }
            }
            float f = lineLeft;
            float f2 = lineWidth;
            if (this.f14061o0o0o0o0 == null) {
                superTextView = this;
                superTextView.f14061o0o0o0o0 = superTextView.m12366O0oO0O0oO0(this.f14058o0Ooo0Oo, this.f14056o0OoOo0OoO, this.f14057o0Oooo0Ooo, f, lineTop, f2, height);
            } else {
                superTextView = this;
            }
            getPaint().setShader(superTextView.f14061o0o0o0o0);
            m12385OoOoOoOo(canvas);
        }
        getPaint().setShader(shader);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m12369O0oo0O0oo0(Canvas canvas) {
        SuperTextView superTextView;
        Path path = this.f14029OoOooOoOoo;
        if (path == null) {
            this.f14029OoOooOoOoo = new Path();
        } else {
            path.reset();
        }
        RectF rectF = this.f14032Ooo0OOoo0O;
        if (rectF == null) {
            this.f14032Ooo0OOoo0O = new RectF();
        } else {
            rectF.setEmpty();
        }
        RectF rectF2 = this.f14032Ooo0OOoo0O;
        float f = this.f14007O0o00O0o00;
        rectF2.set(f, f, this.f14016OOOoOOOo - f, this.f14017OOo0OOo0 - f);
        m12374OOoOOOoO(this.f14001O000oO000o - (this.f14007O0o00O0o00 / 2.0f));
        this.f14029OoOooOoOoo.addRoundRect(this.f14032Ooo0OOoo0O, this.f14037OooooOoooo, Path.Direction.CW);
        m12378Oo0oOOo0oO();
        this.f14014O0oooO0ooo.setStyle(Paint.Style.FILL);
        if (this.f14055o0Oo0o0Oo0) {
            if (this.f14053o0OOoo0OOo == null) {
                superTextView = this;
                superTextView.f14053o0OOoo0OOo = superTextView.m12366O0oO0O0oO0(this.f14051o0OO0o0OO0, this.f14054o0OOo0OO, this.f14052o0OOOo0OOO, 0.0f, 0.0f, this.f14016OOOoOOOo, this.f14017OOo0OOo0);
            } else {
                superTextView = this;
            }
            superTextView.f14014O0oooO0ooo.setShader(superTextView.f14053o0OOoo0OOo);
        } else {
            superTextView = this;
            superTextView.f14014O0oooO0ooo.setColor(superTextView.f14006O0OooO0Ooo);
        }
        canvas.drawPath(superTextView.f14029OoOooOoOoo, superTextView.f14014O0oooO0ooo);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final void m12370O0oooO0ooo(Canvas canvas) {
        if (this.f14019Oo00oOo00o == null || !this.f14015O0ooO0oo) {
            return;
        }
        getDrawable2Bounds();
        Drawable drawable = this.f14019Oo00oOo00o;
        float[] fArr = this.f14043o00O0o00O0;
        drawable.setBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        int i = this.f14074oO0o0oO0o0;
        if (i != -99) {
            this.f14019Oo00oOo00o.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        if (this.f14077oO0ooO0o == -1000.0f) {
            this.f14019Oo00oOo00o.draw(canvas);
            return;
        }
        canvas.save();
        float f = this.f14077oO0ooO0o;
        float[] fArr2 = this.f14043o00O0o00O0;
        float f2 = fArr2[0];
        float f3 = f2 + ((fArr2[2] - f2) / 2.0f);
        float f4 = fArr2[1];
        canvas.rotate(f, f3, f4 + ((fArr2[3] - f4) / 2.0f));
        this.f14019Oo00oOo00o.draw(canvas);
        canvas.restore();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m12371O0ooO0oo(Canvas canvas) {
        if (this.f14018OOoOOOoO != null) {
            if (this.f14064o0oOo0oO) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                m12367O0oOOO0oOO(canvas);
                p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawDrawableBackgroundEnd", System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
            if (this.f14013O0oo0O0oo0) {
                getDrawableBounds();
                Drawable drawable = this.f14018OOoOOOoO;
                float[] fArr = this.f14036OoooOOoooO;
                drawable.setBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
                int i = this.f14085ooO00ooO00;
                if (i != -99) {
                    this.f14018OOoOOOoO.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                }
                if (this.f14073oO0OooO0Oo == -1000.0f) {
                    this.f14018OOoOOOoO.draw(canvas);
                    return;
                }
                canvas.save();
                float f = this.f14073oO0OooO0Oo;
                float[] fArr2 = this.f14036OoooOOoooO;
                float f2 = fArr2[0];
                float f3 = f2 + ((fArr2[2] - f2) / 2.0f);
                float f4 = fArr2[1];
                canvas.rotate(f, f3, f4 + ((fArr2[3] - f4) / 2.0f));
                this.f14018OOoOOOoO.draw(canvas);
                canvas.restore();
            }
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m12372OOOoOOOo(Canvas canvas) {
        if (this.f14007O0o00O0o00 > 0.0f) {
            Path path = this.f14028OoOoOOoOoO;
            if (path == null) {
                this.f14028OoOoOOoOoO = new Path();
            } else {
                path.reset();
            }
            RectF rectF = this.f14031Ooo00Ooo00;
            if (rectF == null) {
                this.f14031Ooo00Ooo00 = new RectF();
            } else {
                rectF.setEmpty();
            }
            RectF rectF2 = this.f14031Ooo00Ooo00;
            float f = this.f14007O0o00O0o00;
            rectF2.set(f / 2.0f, f / 2.0f, this.f14016OOOoOOOo - (f / 2.0f), this.f14017OOo0OOo0 - (f / 2.0f));
            m12374OOoOOOoO(this.f14001O000oO000o);
            this.f14028OoOoOOoOoO.addRoundRect(this.f14031Ooo00Ooo00, this.f14037OooooOoooo, Path.Direction.CW);
            m12378Oo0oOOo0oO();
            this.f14014O0oooO0ooo.setStyle(Paint.Style.STROKE);
            this.f14014O0oooO0ooo.setColor(this.f14008O0o0OO0o0O);
            this.f14014O0oooO0ooo.setStrokeWidth(this.f14007O0o00O0o00);
            canvas.drawPath(this.f14028OoOoOOoOoO, this.f14014O0oooO0ooo);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m12373OOo0OOo0(Canvas canvas) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        setIncludeFontPadding(false);
        setTextColorNoInvalidate(this.f14023Oo0oOOo0oO);
        getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        getPaint().setStrokeWidth(this.f14025OoO0oOoO0o);
        m12385OoOoOoOo(canvas);
        setTextColorNoInvalidate(this.f14026OoO0OoO0);
        getPaint().setStyle(Paint.Style.FILL);
        getPaint().setStrokeWidth(0.0f);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final float[] m12374OOoOOOoO(float f) {
        float[] fArr = this.f14033Ooo0oOoo0o;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float[] fArr2 = this.f14034OooOoOooOo;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        float[] fArr3 = this.f14035Oooo0Oooo0;
        fArr3[0] = 0.0f;
        fArr3[1] = 0.0f;
        float[] fArr4 = this.f14038OoooOooo;
        fArr4[0] = 0.0f;
        fArr4[1] = 0.0f;
        boolean z = this.f14002O00ooO00oo;
        if (z || this.f14003O0O0oO0O0o || this.f14004O0OOoO0OOo || this.f14005O0Oo0O0Oo0) {
            if (z) {
                fArr[0] = f;
                fArr[1] = f;
            }
            if (this.f14003O0O0oO0O0o) {
                fArr2[0] = f;
                fArr2[1] = f;
            }
            if (this.f14004O0OOoO0OOo) {
                fArr3[0] = f;
                fArr3[1] = f;
            }
            if (this.f14005O0Oo0O0Oo0) {
                fArr4[0] = f;
                fArr4[1] = f;
            }
        } else {
            fArr[0] = f;
            fArr[1] = f;
            fArr2[0] = f;
            fArr2[1] = f;
            fArr3[0] = f;
            fArr3[1] = f;
            fArr4[0] = f;
            fArr4[1] = f;
        }
        float[] fArr5 = this.f14037OooooOoooo;
        fArr5[0] = fArr[0];
        fArr5[1] = fArr[1];
        fArr5[2] = fArr2[0];
        fArr5[3] = fArr2[1];
        fArr5[4] = fArr4[0];
        fArr5[5] = fArr4[1];
        fArr5[6] = fArr3[0];
        fArr5[7] = fArr3[1];
        return fArr5;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final byte[] m12375Oo00oOo00o(int i) {
        return AbstractC1335oOooooOooo.m3527oOooooOooo(getContext(), i);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final void m12376Oo0OoOo0Oo(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SuperTextView);
            this.f14001O000oO000o = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_corner, 0.0f);
            this.f14002O00ooO00oo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_left_top_corner, false);
            this.f14003O0O0oO0O0o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_right_top_corner, false);
            this.f14004O0OOoO0OOo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_left_bottom_corner, false);
            this.f14005O0Oo0O0Oo0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_right_bottom_corner, false);
            this.f14006O0OooO0Ooo = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_solid, 0);
            this.f14007O0o00O0o00 = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_stroke_width, 0.0f);
            this.f14008O0o0OO0o0O = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_stroke_color, ViewCompat.MEASURED_STATE_MASK);
            this.f14064o0oOo0oO = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_drawableAsBackground, false);
            if (isInEditMode()) {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SuperTextView_stv_state_drawable);
                this.f14018OOoOOOoO = drawable;
                if (drawable != null) {
                    this.f14018OOoOOOoO = drawable.mutate();
                }
            } else {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SuperTextView_stv_state_drawable, 0);
                if (resourceId != 0) {
                    m12381OoO0OoO0(resourceId);
                } else {
                    try {
                        this.f14018OOoOOOoO = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SuperTextView_stv_state_drawable);
                    } catch (Exception e) {
                        e.printStackTrace();
                        this.f14018OOoOOOoO = null;
                        try {
                            m12386Ooo00Ooo00(typedArrayObtainStyledAttributes.getString(R$styleable.SuperTextView_stv_state_drawable), this.f14064o0oOo0oO);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
            this.f14039o0000o0000 = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable_width, 0.0f);
            this.f14042o000o000 = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable_height, 0.0f);
            this.f14040o000Oo000O = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable_padding_left, 0.0f);
            this.f14041o000oo000o = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable_padding_top, 0.0f);
            this.f14085ooO00ooO00 = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_state_drawable_tint, -99);
            this.f14073oO0OooO0Oo = typedArrayObtainStyledAttributes.getFloat(R$styleable.SuperTextView_stv_state_drawable_rotate, -1000.0f);
            if (isInEditMode()) {
                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SuperTextView_stv_state_drawable2);
                this.f14019Oo00oOo00o = drawable2;
                if (drawable2 != null) {
                    this.f14019Oo00oOo00o = drawable2.mutate();
                }
            } else {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SuperTextView_stv_state_drawable2, 0);
                if (resourceId2 != 0) {
                    m12380OoO0oOoO0o(resourceId2);
                } else {
                    try {
                        this.f14019Oo00oOo00o = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SuperTextView_stv_state_drawable2);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        this.f14019Oo00oOo00o = null;
                        try {
                            m12387Ooo0OOoo0O(typedArrayObtainStyledAttributes.getString(R$styleable.SuperTextView_stv_state_drawable2));
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                }
            }
            this.f14046o00Oo00O = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable2_width, 0.0f);
            this.f14044o00OOo00OO = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable2_height, 0.0f);
            this.f14045o00Ooo00Oo = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable2_padding_left, 0.0f);
            this.f14047o00o0o00o0 = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_state_drawable2_padding_top, 0.0f);
            this.f14074oO0o0oO0o0 = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_state_drawable2_tint, -99);
            this.f14077oO0ooO0o = typedArrayObtainStyledAttributes.getFloat(R$styleable.SuperTextView_stv_state_drawable2_rotate, -1000.0f);
            this.f14013O0oo0O0oo0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_isShowState, false);
            this.f14081oOOO0oOOO0 = O0Oo0O0Oo0.m12403oOooooOooo(typedArrayObtainStyledAttributes.getInteger(R$styleable.SuperTextView_stv_scaleType, O0Oo0O0Oo0.CENTER.code));
            this.f14015O0ooO0oo = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_isShowState2, false);
            int i = R$styleable.SuperTextView_stv_state_drawable_layer;
            int i2 = f14000oOOOooOOOo;
            this.f14009O0o0oO0o0o = O00ooO00oo.m12399oOooooOooo(typedArrayObtainStyledAttributes.getInteger(i, i2));
            this.f14010O0oO0O0oO0 = O00ooO00oo.m12399oOooooOooo(typedArrayObtainStyledAttributes.getInteger(R$styleable.SuperTextView_stv_state_drawable2_layer, i2));
            int i3 = R$styleable.SuperTextView_stv_state_drawable_mode;
            int i4 = f13999oOOOOoOOOO;
            this.f14011O0oOOO0oOO = O0O0oO0O0o.m12401oOooooOooo(typedArrayObtainStyledAttributes.getInteger(i3, i4));
            this.f14012O0oOoO0oOo = O0O0oO0O0o.m12401oOooooOooo(typedArrayObtainStyledAttributes.getInteger(R$styleable.SuperTextView_stv_state_drawable2_mode, i4));
            this.f14022Oo0o0Oo0o0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_text_stroke, false);
            this.f14023Oo0oOOo0oO = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_text_stroke_color, ViewCompat.MEASURED_STATE_MASK);
            this.f14026OoO0OoO0 = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_text_fill_color, ViewCompat.MEASURED_STATE_MASK);
            this.f14025OoO0oOoO0o = typedArrayObtainStyledAttributes.getDimension(R$styleable.SuperTextView_stv_text_stroke_width, 0.0f);
            this.f14020Oo0OOOo0OO = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_autoAdjust, false);
            this.f14051o0OO0o0OO0 = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_shaderStartColor, 0);
            this.f14054o0OOo0OO = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_shaderEndColor, 0);
            int i5 = R$styleable.SuperTextView_stv_shaderMode;
            EnumC5488O0OooO0Ooo enumC5488O0OooO0Ooo = EnumC5488O0OooO0Ooo.TOP_TO_BOTTOM;
            this.f14052o0OOOo0OOO = EnumC5488O0OooO0Ooo.m12405oOooooOooo(typedArrayObtainStyledAttributes.getInteger(i5, enumC5488O0OooO0Ooo.code));
            this.f14055o0Oo0o0Oo0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_shaderEnable, false);
            this.f14058o0Ooo0Oo = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_textShaderStartColor, 0);
            this.f14056o0OoOo0OoO = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_textShaderEndColor, 0);
            this.f14057o0Oooo0Ooo = EnumC5488O0OooO0Ooo.m12405oOooooOooo(typedArrayObtainStyledAttributes.getInteger(R$styleable.SuperTextView_stv_textShaderMode, enumC5488O0OooO0Ooo.code));
            this.f14059o0o00o0o00 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SuperTextView_stv_textShaderEnable, false);
            this.f14060o0o0Oo0o0O = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_pressBgColor, -99);
            this.f14062o0oO0o0oO0 = typedArrayObtainStyledAttributes.getColor(R$styleable.SuperTextView_stv_pressTextColor, -99);
            int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.SuperTextView_textTypeface, -1);
            if (integer > -1) {
                AbstractC1154oOooOoOooO.m2198oOooOoOooO(context, this, integer);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m12377Oo0o0Oo0o0() {
        this.f14066o0ooOo0ooO = new oOoOoOoO();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m12378Oo0oOOo0oO() {
        this.f14014O0oooO0ooo.reset();
        this.f14014O0oooO0ooo.setAntiAlias(true);
        this.f14014O0oooO0ooo.setDither(true);
        this.f14014O0oooO0ooo.setFilterBitmap(true);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean m12379OoO0OOoO0O() {
        return this.f14020Oo0OOOo0OO;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final SuperTextView m12380OoO0oOoO0o(int i) {
        try {
            m12375Oo00oOo00o(i);
            this.f14019Oo00oOo00o = getResources().getDrawable(i).mutate();
        } catch (Exception unused) {
        }
        return this;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final SuperTextView m12381OoO0OoO0(int i) {
        try {
            m12375Oo00oOo00o(i);
            this.f14018OOoOOOoO = getResources().getDrawable(i).mutate();
        } catch (Exception unused) {
        }
        return this;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m12382OoOO0OoOO0(Canvas canvas, O000oO000o.oOooOoOooO oooooooooo) {
        for (int i = 0; i < this.f14065o0oo0o0oo0.size(); i++) {
            O000oO000o o000oO000o = (O000oO000o) this.f14065o0oo0o0oo0.get(i);
            if (oooooooooo == o000oO000o.m12393O000oO000o()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (o000oO000o.m12394O00ooO00oo() == 1 || this.f14020Oo0OOOo0OO) {
                    o000oO000o.mo3713oOOoooOOoo(this, canvas);
                }
                p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawAdjustersEnd", System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public SuperTextView m12383OoOoOOoOoO(Drawable drawable) {
        this.f14018OOoOOOoO = drawable;
        drawable.setCallback(this);
        this.f14063o0oOOo0oOO = null;
        postInvalidate();
        return this;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public SuperTextView m12384OoOooOoOoo(Drawable drawable) {
        this.f14019Oo00oOo00o = drawable;
        drawable.setCallback(this);
        postInvalidate();
        return this;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m12385OoOoOoOo(Canvas canvas) {
        super.onDraw(canvas);
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public SuperTextView m12386Ooo00Ooo00(String str, boolean z) {
        oOooOoOooO.m12407oOooOoOooO();
        this.f14072oO0OOoO0OO = str;
        oOooOoOooO.m12408oOooooOooo(str, new C5489oOooOoOooO(str, z));
        return this;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public SuperTextView m12387Ooo0OOoo0O(String str) {
        oOooOoOooO.m12407oOooOoOooO();
        this.f14070oO00ooO00o = str;
        oOooOoOooO.m12408oOooooOooo(str, new C5490oOooooOooo(str));
        return this;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public void m12388Ooo0oOoo0o() {
        this.f14027OoOO0OoOO0 = true;
        this.f14024OoO0OOoO0O = false;
        if (this.f14030OoOoOoOo == null) {
            m12364O0o0OO0o0O();
            this.f14027OoOO0OoOO0 = true;
            this.f14024OoO0OOoO0O = true;
            if (this.f14066o0ooOo0ooO == null) {
                m12377Oo0o0Oo0o0();
            }
            Thread thread = new Thread(this.f14066o0ooOo0ooO);
            this.f14030OoOoOoOo = thread;
            thread.start();
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public void m12389OooOoOooOo() {
        this.f14024OoO0OOoO0O = false;
        this.f14027OoOO0OoOO0 = false;
    }

    public O000oO000o getAdjuster() {
        if (this.f14065o0oo0o0oo0.size() <= this.f14083oOOoooOOoo) {
            return null;
        }
        return (O000oO000o) this.f14065o0oo0o0oo0.get(r0.size() - 1);
    }

    public List<O000oO000o> getAdjusterList() {
        if (this.f14065o0oo0o0oo0.size() <= this.f14083oOOoooOOoo) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f14083oOOoooOOoo, this.f14065o0oo0o0oo0);
        return arrayList;
    }

    public float getCorner() {
        return this.f14001O000oO000o;
    }

    public float[] getCorners() {
        return this.f14037OooooOoooo;
    }

    public Drawable getDrawable() {
        return this.f14018OOoOOOoO;
    }

    public Drawable getDrawable2() {
        return this.f14019Oo00oOo00o;
    }

    public float getDrawable2Height() {
        return this.f14044o00OOo00OO;
    }

    public float getDrawable2PaddingLeft() {
        return this.f14045o00Ooo00Oo;
    }

    public float getDrawable2PaddingTop() {
        return this.f14047o00o0o00o0;
    }

    public float getDrawable2Rotate() {
        return this.f14077oO0ooO0o;
    }

    public int getDrawable2Tint() {
        return this.f14074oO0o0oO0o0;
    }

    public float getDrawable2Width() {
        return this.f14046o00Oo00O;
    }

    public float getDrawableHeight() {
        return this.f14042o000o000;
    }

    public float getDrawablePaddingLeft() {
        return this.f14040o000Oo000O;
    }

    public float getDrawablePaddingTop() {
        return this.f14041o000oo000o;
    }

    public float getDrawableRotate() {
        return this.f14073oO0OooO0Oo;
    }

    public int getDrawableTint() {
        return this.f14085ooO00ooO00;
    }

    public float getDrawableWidth() {
        return this.f14039o0000o0000;
    }

    public int getFrameRate() {
        return this.f14049o0O0Oo0O0O;
    }

    public int getPressBgColor() {
        return this.f14060o0o0Oo0o0O;
    }

    public int getPressTextColor() {
        return this.f14062o0oO0o0oO0;
    }

    public O0Oo0O0Oo0 getScaleType() {
        return this.f14081oOOO0oOOO0;
    }

    public int getShaderEndColor() {
        return this.f14054o0OOo0OO;
    }

    public EnumC5488O0OooO0Ooo getShaderMode() {
        return this.f14052o0OOOo0OOO;
    }

    public int getShaderStartColor() {
        return this.f14051o0OO0o0OO0;
    }

    public int getSolid() {
        return this.f14006O0OooO0Ooo;
    }

    public O00ooO00oo getStateDrawable2Layer() {
        return this.f14010O0oO0O0oO0;
    }

    public O0O0oO0O0o getStateDrawable2Mode() {
        return this.f14012O0oOoO0oOo;
    }

    public O00ooO00oo getStateDrawableLayer() {
        return this.f14009O0o0oO0o0o;
    }

    public O0O0oO0O0o getStateDrawableMode() {
        return this.f14011O0oOOO0oOO;
    }

    public int getStrokeColor() {
        return this.f14008O0o0OO0o0O;
    }

    public float getStrokeWidth() {
        return this.f14007O0o00O0o00;
    }

    public int getTextFillColor() {
        return this.f14026OoO0OoO0;
    }

    public int getTextShaderEndColor() {
        return this.f14056o0OoOo0OoO;
    }

    public EnumC5488O0OooO0Ooo getTextShaderMode() {
        return this.f14057o0Oooo0Ooo;
    }

    public int getTextShaderStartColor() {
        return this.f14058o0Ooo0Oo;
    }

    public int getTextStrokeColor() {
        return this.f14023Oo0oOOo0oO;
    }

    public float getTextStrokeWidth() {
        return this.f14025OoO0oOoO0o;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        m12389OooOoOooOo();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (getVisibility() != 0 || !isAttachedToWindow() || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawStart", jCurrentTimeMillis));
        this.f14016OOOoOOOo = getWidth();
        this.f14017OOo0OOo0 = getHeight();
        boolean z = (getScrollX() == 0 && getScrollY() == 0) ? false : true;
        if (z) {
            canvas.translate(getScrollX(), getScrollY());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        m12372OOOoOOOo(canvas);
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawStrokeEnd", System.currentTimeMillis() - jCurrentTimeMillis2));
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        m12369O0oo0O0oo0(canvas);
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawSolidEnd", System.currentTimeMillis() - jCurrentTimeMillis3));
        m12363O0o00O0o00(canvas);
        m12382OoOO0OoOO0(canvas, O000oO000o.oOooOoOooO.BEFORE_DRAWABLE);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (this.f14064o0oOo0oO || this.f14009O0o0oO0o0o == O00ooO00oo.BEFORE_TEXT) {
            m12371O0ooO0oo(canvas);
        }
        if (this.f14010O0oO0O0oO0 == O00ooO00oo.BEFORE_TEXT) {
            m12370O0oooO0ooo(canvas);
        }
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawDrawableEnd", System.currentTimeMillis() - jCurrentTimeMillis4));
        m12382OoOO0OoOO0(canvas, O000oO000o.oOooOoOooO.BEFORE_TEXT);
        if (z) {
            canvas.translate(-getScrollX(), -getScrollY());
        }
        if (this.f14022Oo0o0Oo0o0) {
            m12373OOo0OOo0(canvas);
        }
        if (this.f14059o0o00o0o00) {
            m12368O0oOoO0oOo(canvas);
        } else {
            m12385OoOoOoOo(canvas);
        }
        if (z) {
            canvas.translate(getScrollX(), getScrollY());
        }
        if (!this.f14064o0oOo0oO && this.f14009O0o0oO0o0o == O00ooO00oo.AFTER_TEXT) {
            m12371O0ooO0oo(canvas);
        }
        if (this.f14010O0oO0O0oO0 == O00ooO00oo.AFTER_TEXT) {
            m12370O0oooO0ooo(canvas);
        }
        m12382OoOO0OoOO0(canvas, O000oO000o.oOooOoOooO.AT_LAST);
        if (z) {
            canvas.translate(-getScrollX(), -getScrollY());
        }
        p158OooOOooO.oOoOoOoO.m4005oOooOoOooO(null, C1422oOooooOooo.m4006oOooOoOooO("STV-OnDrawEnd", System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 || i2 == i4) {
            return;
        }
        this.f14063o0oOOo0oOO = null;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            z = false;
            for (int i = 0; i < this.f14065o0oo0o0oo0.size(); i++) {
                O000oO000o o000oO000o = (O000oO000o) this.f14065o0oo0o0oo0.get(i);
                if (o000oO000o.mo3709O0O0oO0O0o(this, motionEvent) && (o000oO000o.f14087oOooooOooo == 1 || m12379OoO0OOoO0O())) {
                    this.f14067o0ooo0oo.add(o000oO000o);
                    z = true;
                }
            }
            if (this.f14068oO000oO000 || this.f14069oO00OoO00O) {
                z = true;
            } else {
                this.f14071oO0O0oO0O0 = super.onTouchEvent(motionEvent);
            }
        } else {
            z = false;
            int i2 = 0;
            while (i2 < this.f14067o0ooo0oo.size()) {
                ((O000oO000o) this.f14067o0ooo0oo.get(i2)).mo3709O0O0oO0O0o(this, motionEvent);
                i2++;
                z = true;
            }
            if (this.f14071oO0O0oO0O0) {
                super.onTouchEvent(motionEvent);
            }
            if (action == 1 || action == 3) {
                this.f14067o0ooo0oo.clear();
                this.f14068oO000oO000 = false;
                this.f14069oO00OoO00O = false;
                this.f14071oO0O0oO0O0 = false;
            }
        }
        return z || this.f14071oO0O0oO0O0;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0 && i != 4) {
            this.f14048o00ooo00oo = this.f14024OoO0OOoO0O;
            this.f14084oo000oo000 = this.f14027OoOO0OoOO0;
            m12389OooOoOooOo();
        } else if (this.f14048o00ooo00oo && this.f14084oo000oo000) {
            m12388Ooo0oOoo0o();
        }
    }

    public void setOnDrawableClickedListener(O0OOoO0OOo o0OOoO0OOo) {
    }

    public SuperTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14083oOOoooOOoo = 0;
        this.f14024OoO0OOoO0O = false;
        this.f14027OoOO0OoOO0 = false;
        this.f14033Ooo0oOoo0o = new float[2];
        this.f14034OooOoOooOo = new float[2];
        this.f14035Oooo0Oooo0 = new float[2];
        this.f14038OoooOooo = new float[2];
        this.f14037OooooOoooo = new float[8];
        this.f14036OoooOOoooO = new float[4];
        this.f14043o00O0o00O0 = new float[4];
        this.f14049o0O0Oo0O0O = 60;
        this.f14060o0o0Oo0o0O = -99;
        this.f14062o0oO0o0oO0 = -99;
        this.f14065o0oo0o0oo0 = new ArrayList();
        this.f14067o0ooo0oo = new ArrayList();
        this.f14068oO000oO000 = false;
        this.f14069oO00OoO00O = false;
        this.f14085ooO00ooO00 = -99;
        this.f14073oO0OooO0Oo = -1000.0f;
        this.f14074oO0o0oO0o0 = -99;
        this.f14077oO0ooO0o = -1000.0f;
        this.f14081oOOO0oOOO0 = O0Oo0O0Oo0.CENTER;
        m12357Oo0OOOo0OO(context, attributeSet);
    }

    public void setTracker(p158OooOOooO.oOoOoOoO oooooooo) {
    }

    public SuperTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14083oOOoooOOoo = 0;
        this.f14024OoO0OOoO0O = false;
        this.f14027OoOO0OoOO0 = false;
        this.f14033Ooo0oOoo0o = new float[2];
        this.f14034OooOoOooOo = new float[2];
        this.f14035Oooo0Oooo0 = new float[2];
        this.f14038OoooOooo = new float[2];
        this.f14037OooooOoooo = new float[8];
        this.f14036OoooOOoooO = new float[4];
        this.f14043o00O0o00O0 = new float[4];
        this.f14049o0O0Oo0O0O = 60;
        this.f14060o0o0Oo0o0O = -99;
        this.f14062o0oO0o0oO0 = -99;
        this.f14065o0oo0o0oo0 = new ArrayList();
        this.f14067o0ooo0oo = new ArrayList();
        this.f14068oO000oO000 = false;
        this.f14069oO00OoO00O = false;
        this.f14085ooO00ooO00 = -99;
        this.f14073oO0OooO0Oo = -1000.0f;
        this.f14074oO0o0oO0o0 = -99;
        this.f14077oO0ooO0o = -1000.0f;
        this.f14081oOOO0oOOO0 = O0Oo0O0Oo0.CENTER;
        m12357Oo0OOOo0OO(context, attributeSet);
    }
}
