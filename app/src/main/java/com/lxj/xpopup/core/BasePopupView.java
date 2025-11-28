package com.lxj.xpopup.core;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lxj.xpopup.util.KeyboardUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p177o000o000.C6155oOooOoOooO;
import p177o000o000.C6156oOooooOooo;
import p291oo00Ooo00O.C6585oOooooOooo;
import p291oo00Ooo00O.oOooOoOooO;

/* loaded from: classes6.dex */
public abstract class BasePopupView extends FrameLayout implements LifecycleObserver, LifecycleOwner, ViewCompat.OnUnhandledKeyEventListenerCompat {

    /* renamed from: O000oŠO000o͗Š */
    public p177o000o000.oOoOoOoO f13399O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public p177o000o000.O00ooO00oo f13400O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public C6155oOooOoOooO f13401O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final int f13402O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public p305oo0oo0.O000oO000o f13403O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public boolean f13404O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean f13405O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public int f13406O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public boolean f13407O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public Handler f13408O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public LifecycleRegistry f13409O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public oOooOoOooO f13410O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final Runnable f13411O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public RunnableC5459O0OooO0Ooo f13412O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public Runnable f13413O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public Runnable f13414OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public Runnable f13415OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public float f13416OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public float f13417Oo00oOo00o;

    /* renamed from: oOOooşoOOooವş */
    public C6585oOooooOooo f13418oOOoooOOoo;

    /* renamed from: com.lxj.xpopup.core.BasePopupView$O000oŠO000o͗Š */
    public class O000oO000o implements Runnable {
        public O000oO000o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.mo11952OOoOOOoO();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$O00ooťO00ooӂť */
    public class O00ooO00oo implements Runnable {
        public O00ooO00oo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p311ooOO0ooOO0.O0O0oO0O0o o0O0oO0O0o;
            if (BasePopupView.this.getHostWindow() == null) {
                return;
            }
            BasePopupView basePopupView = BasePopupView.this;
            C6585oOooooOooo c6585oOooooOooo = basePopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo != null && (o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo) != null) {
                o0O0oO0O0o.mo18656O0OOoO0OOo(basePopupView);
            }
            BasePopupView.this.mo11966O0o0oO0o0o();
            BasePopupView.this.f13409O0oOOO0oOO.handleLifecycleEvent(Lifecycle.Event.ON_START);
            BasePopupView basePopupView2 = BasePopupView.this;
            if (!(basePopupView2 instanceof FullScreenPopupView)) {
                basePopupView2.m11976Oo0OOOo0OO();
            }
            BasePopupView basePopupView3 = BasePopupView.this;
            if ((basePopupView3 instanceof AttachPopupView) || (basePopupView3 instanceof BubbleAttachPopupView) || (basePopupView3 instanceof PositionPopupView) || (basePopupView3 instanceof PartShadowPopupView)) {
                return;
            }
            basePopupView3.m11979Oo0oOOo0oO();
            BasePopupView.this.mo11975Oo00oOo00o();
            BasePopupView.this.m11973OOOoOOOo();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$O0O0oŦO0O0oࢼŦ */
    public class O0O0oO0O0o implements Runnable {
        public O0O0oO0O0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p311ooOO0ooOO0.O0O0oO0O0o o0O0oO0O0o;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.f13403O0Oo0O0Oo0 = p305oo0oo0.O000oO000o.Show;
            basePopupView.f13409O0oOOO0oOO.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            BasePopupView.this.mo11984OoOooOoOoo();
            BasePopupView basePopupView2 = BasePopupView.this;
            if (basePopupView2 instanceof FullScreenPopupView) {
                basePopupView2.m11976Oo0OOOo0OO();
            }
            BasePopupView basePopupView3 = BasePopupView.this;
            C6585oOooooOooo c6585oOooooOooo = basePopupView3.f13418oOOoooOOoo;
            if (c6585oOooooOooo != null && (o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo) != null) {
                o0O0oO0O0o.mo12616O00ooO00oo(basePopupView3);
            }
            if (BasePopupView.this.getHostWindow() == null || com.lxj.xpopup.util.O000oO000o.m12066O0oOOO0oOO(BasePopupView.this.getHostWindow()) <= 0) {
                return;
            }
            BasePopupView basePopupView4 = BasePopupView.this;
            if (basePopupView4.f13407O0o0oO0o0o) {
                return;
            }
            com.lxj.xpopup.util.O000oO000o.m12075Oo0OOOo0OO(com.lxj.xpopup.util.O000oO000o.m12066O0oOOO0oOO(basePopupView4.getHostWindow()), BasePopupView.this);
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$O0OOoŨO0OOoચŨ */
    public class O0OOoO0OOo implements Runnable {
        public O0OOoO0OOo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewFindViewById;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.f13403O0Oo0O0Oo0 = p305oo0oo0.O000oO000o.Dismiss;
            basePopupView.f13409O0oOOO0oOO.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            C6585oOooooOooo c6585oOooooOooo = BasePopupView.this.f13418oOOoooOOoo;
            if (c6585oOooooOooo == null) {
                return;
            }
            if (c6585oOooooOooo.f18480O0oOOO0oOO.booleanValue()) {
                BasePopupView basePopupView2 = BasePopupView.this;
                if (basePopupView2 instanceof PartShadowPopupView) {
                    KeyboardUtils.m12053oOoOoOoO(basePopupView2);
                }
            }
            BasePopupView.this.mo11985OoOoOoOo();
            p166OoooOooo.oOooOoOooO.f4780O0OOoO0OOo = null;
            BasePopupView basePopupView3 = BasePopupView.this;
            p311ooOO0ooOO0.O0O0oO0O0o o0O0oO0O0o = basePopupView3.f13418oOOoooOOoo.f18481O0oOoO0oOo;
            if (o0O0oO0O0o != null) {
                o0O0oO0O0o.mo12897O0Oo0O0Oo0(basePopupView3);
            }
            Runnable runnable = BasePopupView.this.f13415OOo0OOo0;
            if (runnable != null) {
                runnable.run();
                BasePopupView.this.f13415OOo0OOo0 = null;
            }
            BasePopupView basePopupView4 = BasePopupView.this;
            C6585oOooooOooo c6585oOooooOooo2 = basePopupView4.f13418oOOoooOOoo;
            if (c6585oOooooOooo2.f18494OoO0oOoO0o && c6585oOooooOooo2.f18503OooOoOooOo && basePopupView4.getWindowDecorView() != null && (viewFindViewById = BasePopupView.this.getWindowDecorView().findViewById(R.id.content)) != null) {
                viewFindViewById.setFocusable(true);
                viewFindViewById.setFocusableInTouchMode(true);
            }
            BasePopupView.this.m11969O0oOoO0oOo();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$O0Oo0ũO0Oo0ಒũ */
    public class O0Oo0O0Oo0 implements View.OnKeyListener {
        public O0Oo0O0Oo0() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            return BasePopupView.this.m11987Ooo0OOoo0O(i, keyEvent);
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$O0OooūO0Oooېū */
    public static class RunnableC5459O0OooO0Ooo implements Runnable {

        /* renamed from: oOOooşoOOooವş */
        public View f13424oOOoooOOoo;

        public RunnableC5459O0OooO0Ooo(View view) {
            this.f13424oOOoooOOoo = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f13424oOOoooOOoo;
            if (view != null) {
                KeyboardUtils.m12050O00ooO00oo(view);
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$oOOooşoOOooವş */
    public class oOOoooOOoo implements Runnable {
        public oOOoooOOoo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.mo11952OOoOOOoO();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements KeyboardUtils.InterfaceC5478oOooooOooo {

        /* renamed from: com.lxj.xpopup.core.BasePopupView$oOoOŞoOoO๓Ş$oOooOęoOooOၑę */
        public class oOooOoOooO implements Runnable {
            public oOooOoOooO() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.lxj.xpopup.util.O000oO000o.m12074Oo00oOo00o(BasePopupView.this);
            }
        }

        public oOoOoOoO() {
        }

        @Override // com.lxj.xpopup.util.KeyboardUtils.InterfaceC5478oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo11991oOooOoOooO(int i) {
            p311ooOO0ooOO0.O0O0oO0O0o o0O0oO0O0o;
            BasePopupView.this.m11983OoOoOOoOoO(i);
            BasePopupView basePopupView = BasePopupView.this;
            C6585oOooooOooo c6585oOooooOooo = basePopupView.f13418oOOoooOOoo;
            if (c6585oOooooOooo != null && (o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo) != null) {
                o0O0oO0O0o.mo18658oOoOoOoO(basePopupView, i);
            }
            if (i == 0) {
                BasePopupView.this.post(new oOooOoOooO());
                BasePopupView.this.f13407O0o0oO0o0o = false;
                return;
            }
            BasePopupView basePopupView2 = BasePopupView.this;
            if ((basePopupView2 instanceof PartShadowPopupView) && basePopupView2.f13403O0Oo0O0Oo0 == p305oo0oo0.O000oO000o.Showing) {
                return;
            }
            com.lxj.xpopup.util.O000oO000o.m12075Oo0OOOo0OO(i, basePopupView2);
            BasePopupView.this.f13407O0o0oO0o0o = true;
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$oOooOęoOooOၑę */
    public static /* synthetic */ class C5460oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f13428oOooOoOooO;

        static {
            int[] iArr = new int[p305oo0oo0.oOoOoOoO.values().length];
            f13428oOooOoOooO = iArr;
            try {
                iArr[p305oo0oo0.oOoOoOoO.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateAlphaFromLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateAlphaFromTop.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateAlphaFromRight.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateAlphaFromBottom.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateFromLeft.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateFromTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateFromRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.TranslateFromBottom.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeft.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeftTop.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromTop.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromRightTop.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromRight.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromRightBottom.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromBottom.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.ScrollAlphaFromLeftBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f13428oOooOoOooO[p305oo0oo0.oOoOoOoO.NoAnimation.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$oOoooĚoOoooюĚ */
    public class RunnableC5461oOooooOooo implements Runnable {
        public RunnableC5461oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.m11964O0o00O0o00();
        }
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.f13403O0Oo0O0Oo0 = p305oo0oo0.O000oO000o.Dismiss;
        this.f13404O0OooO0Ooo = false;
        this.f13405O0o00O0o00 = false;
        this.f13406O0o0OO0o0O = -1;
        this.f13407O0o0oO0o0o = false;
        this.f13408O0oO0O0oO0 = new Handler(Looper.getMainLooper());
        this.f13411O0oo0O0oo0 = new O00ooO00oo();
        this.f13413O0ooO0oo = new O0O0oO0O0o();
        this.f13414OOOoOOOo = new O0OOoO0OOo();
        if (context instanceof Application) {
            throw new IllegalArgumentException("XPopup的Context必须是Activity类型！");
        }
        this.f13409O0oOOO0oOO = new LifecycleRegistry(this);
        this.f13402O0OOoO0OOo = ViewConfiguration.get(context).getScaledTouchSlop();
        setId(View.generateViewId());
        View viewInflate = LayoutInflater.from(context).inflate(getInnerLayoutId(), (ViewGroup) this, false);
        viewInflate.setAlpha(0.0f);
        addView(viewInflate);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void m11961O0OOoO0OOo(View view) {
        ViewCompat.removeOnUnhandledKeyEventListener(view, this);
        ViewCompat.addOnUnhandledKeyEventListener(view, this);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo11962O0Oo0O0Oo0() {
    }

    /* renamed from: O0OooūO0Oooېū */
    public void mo11963O0OooO0Ooo() {
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void m11964O0o00O0o00() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            throw new IllegalArgumentException("如果弹窗对象是复用的，则不要设置isDestroyOnDismiss(true)");
        }
        Lifecycle lifecycle = c6585oOooooOooo.f18510o000o000;
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        } else if (getContext() instanceof FragmentActivity) {
            ((FragmentActivity) getContext()).getLifecycle().addObserver(this);
        }
        mo11952OOoOOOoO();
        if (this.f13418oOOoooOOoo.f18503OooOoOooOo) {
            ViewGroup viewGroup = (ViewGroup) getActivity().getWindow().getDecorView();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            viewGroup.addView(this, getLayoutParams());
        } else {
            if (this.f13410O0oOoO0oOo == null) {
                this.f13410O0oOoO0oOo = new oOooOoOooO(getContext()).m18542oOOoooOOoo(this);
            }
            Activity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !this.f13410O0oOoO0oOo.isShowing()) {
                this.f13410O0oOoO0oOo.show();
            }
        }
        KeyboardUtils.m12052oOOoooOOoo(getHostWindow(), this, new oOoOoOoO());
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m11965O0o0OO0o0O() {
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public void mo11966O0o0oO0o0o() {
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final void m11967O0oO0O0oO0(MotionEvent motionEvent) {
        ArrayList arrayList = this.f13418oOOoooOOoo.f18508o0000o0000;
        if (arrayList == null || arrayList.size() <= 0) {
            mo11970O0oo0O0oo0();
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (com.lxj.xpopup.util.O000oO000o.m12071OOOoOOOo(motionEvent.getX(), motionEvent.getY(), (Rect) it.next())) {
                return;
            }
        }
        mo11970O0oo0O0oo0();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void mo11968O0oOOO0oOO() {
        View view;
        View view2;
        ViewCompat.removeOnUnhandledKeyEventListener(this, this);
        if (this.f13404O0OooO0Ooo) {
            this.f13409O0oOOO0oOO.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
        this.f13409O0oOOO0oOO.removeObserver(this);
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo != null) {
            c6585oOooooOooo.f18471O00ooO00oo = null;
            c6585oOooooOooo.f18481O0oOoO0oOo = null;
            Lifecycle lifecycle = c6585oOooooOooo.f18510o000o000;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
                this.f13418oOOoooOOoo.f18510o000o000 = null;
            }
            p177o000o000.oOoOoOoO oooooooo = this.f13418oOOoooOOoo.f18473O0OOoO0OOo;
            if (oooooooo != null) {
                View view3 = oooooooo.f16175oOoOoOoO;
                if (view3 != null) {
                    view3.animate().cancel();
                    this.f13418oOOoooOOoo.f18473O0OOoO0OOo.f16175oOoOoOoO = null;
                }
                this.f13418oOOoooOOoo.f18473O0OOoO0OOo = null;
            }
            if (this.f13418oOOoooOOoo.f18503OooOoOooOo) {
                m11990Oooo0Oooo0();
            }
            this.f13418oOOoooOOoo = null;
        }
        oOooOoOooO oooooooooo = this.f13410O0oOoO0oOo;
        if (oooooooooo != null) {
            if (oooooooooo.isShowing()) {
                this.f13410O0oOoO0oOo.dismiss();
            }
            this.f13410O0oOoO0oOo.f18469oOOoooOOoo = null;
            this.f13410O0oOoO0oOo = null;
        }
        p177o000o000.O00ooO00oo o00ooO00oo = this.f13400O00ooO00oo;
        if (o00ooO00oo != null && (view2 = o00ooO00oo.f16175oOoOoOoO) != null) {
            view2.animate().cancel();
        }
        C6155oOooOoOooO c6155oOooOoOooO = this.f13401O0O0oO0O0o;
        if (c6155oOooOoOooO == null || (view = c6155oOooOoOooO.f16175oOoOoOoO) == null) {
            return;
        }
        view.animate().cancel();
        Bitmap bitmap = this.f13401O0O0oO0O0o.f16182O0OOoO0OOo;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f13401O0O0oO0O0o.f16182O0OOoO0OOo.recycle();
        this.f13401O0O0oO0O0o.f16182O0OOoO0OOo = null;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final void m11969O0oOoO0oOo() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || !c6585oOooooOooo.f18503OooOoOooOo) {
            oOooOoOooO oooooooooo = this.f13410O0oOoO0oOo;
            if (oooooooooo != null) {
                oooooooooo.dismiss();
                return;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo11970O0oo0O0oo0() {
        p311ooOO0ooOO0.O0O0oO0O0o o0O0oO0O0o;
        this.f13408O0oO0O0oO0.removeCallbacks(this.f13411O0oo0O0oo0);
        p305oo0oo0.O000oO000o o000oO000o = this.f13403O0Oo0O0Oo0;
        p305oo0oo0.O000oO000o o000oO000o2 = p305oo0oo0.O000oO000o.Dismissing;
        if (o000oO000o == o000oO000o2 || o000oO000o == p305oo0oo0.O000oO000o.Dismiss) {
            return;
        }
        this.f13403O0Oo0O0Oo0 = o000oO000o2;
        clearFocus();
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo != null && (o0O0oO0O0o = c6585oOooooOooo.f18481O0oOoO0oOo) != null) {
            o0O0oO0O0o.mo18657oOOoooOOoo(this);
        }
        m11965O0o0OO0o0O();
        this.f13409O0oOOO0oOO.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        mo11974OOo0OOo0();
        mo11971O0oooO0ooo();
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public void mo11971O0oooO0ooo() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo != null && c6585oOooooOooo.f18480O0oOOO0oOO.booleanValue() && !(this instanceof PartShadowPopupView)) {
            KeyboardUtils.m12053oOoOoOoO(this);
        }
        this.f13408O0oO0O0oO0.removeCallbacks(this.f13414OOOoOOOo);
        this.f13408O0oO0O0oO0.postDelayed(this.f13414OOOoOOOo, getAnimationDuration());
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public void m11972O0ooO0oo() {
        if (com.lxj.xpopup.util.O000oO000o.m12066O0oOOO0oOO(getHostWindow()) == 0) {
            mo11970O0oo0O0oo0();
        } else {
            KeyboardUtils.m12053oOoOoOoO(this);
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public void m11973OOOoOOOo() {
        this.f13408O0oO0O0oO0.removeCallbacks(this.f13413O0ooO0oo);
        this.f13408O0oO0O0oO0.postDelayed(this.f13413O0ooO0oo, getAnimationDuration());
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo11974OOo0OOo0() {
        C6155oOooOoOooO c6155oOooOoOooO;
        p177o000o000.O00ooO00oo o00ooO00oo;
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return;
        }
        if (c6585oOooooOooo.f18511oOOoooOOoo.booleanValue() && !this.f13418oOOoooOOoo.f18470O000oO000o.booleanValue() && (o00ooO00oo = this.f13400O00ooO00oo) != null) {
            o00ooO00oo.mo16072oOooOoOooO();
        } else if (this.f13418oOOoooOOoo.f18470O000oO000o.booleanValue() && (c6155oOooOoOooO = this.f13401O0O0oO0O0o) != null) {
            c6155oOooOoOooO.mo16072oOooOoOooO();
        }
        p177o000o000.oOoOoOoO oooooooo = this.f13399O000oO000o;
        if (oooooooo != null) {
            oooooooo.mo16072oOooOoOooO();
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11952OOoOOOoO() {
        if (getActivity() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        View activityContentView = getActivityContentView();
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(activityContentView.getWidth(), activityContentView.getHeight());
        } else {
            marginLayoutParams.width = activityContentView.getWidth();
            marginLayoutParams.height = activityContentView.getHeight();
        }
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        marginLayoutParams.leftMargin = (c6585oOooooOooo == null || !c6585oOooooOooo.f18503OooOoOooOo) ? 0 : activityContentView.getLeft();
        marginLayoutParams.topMargin = activityContentView.getTop();
        setLayoutParams(marginLayoutParams);
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public void mo11975Oo00oOo00o() {
        C6155oOooOoOooO c6155oOooOoOooO;
        p177o000o000.O00ooO00oo o00ooO00oo;
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return;
        }
        if (c6585oOooooOooo.f18511oOOoooOOoo.booleanValue() && !this.f13418oOOoooOOoo.f18470O000oO000o.booleanValue() && (o00ooO00oo = this.f13400O00ooO00oo) != null) {
            o00ooO00oo.mo16073oOooooOooo();
        } else if (this.f13418oOOoooOOoo.f18470O000oO000o.booleanValue() && (c6155oOooOoOooO = this.f13401O0O0oO0O0o) != null) {
            c6155oOooOoOooO.mo16073oOooooOooo();
        }
        p177o000o000.oOoOoOoO oooooooo = this.f13399O000oO000o;
        if (oooooooo != null) {
            oooooooo.mo16073oOooooOooo();
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public void m11976Oo0OOOo0OO() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || !c6585oOooooOooo.f18494OoO0oOoO0o) {
            return;
        }
        setFocusableInTouchMode(true);
        setFocusable(true);
        if (Build.VERSION.SDK_INT >= 28) {
            m11961O0OOoO0OOo(this);
        } else {
            setOnKeyListener(new O0Oo0O0Oo0());
        }
        ArrayList arrayList = new ArrayList();
        com.lxj.xpopup.util.O000oO000o.m12063O0o0OO0o0O(arrayList, (ViewGroup) getPopupContentView());
        if (arrayList.size() <= 0) {
            if (this.f13418oOOoooOOoo.f18480O0oOOO0oOO.booleanValue()) {
                m11989OooOoOooOo(this);
                return;
            }
            return;
        }
        this.f13406O0o0OO0o0O = getHostWindow().getAttributes().softInputMode;
        if (this.f13418oOOoooOOoo.f18503OooOoOooOo) {
            getHostWindow().setSoftInputMode(16);
            this.f13405O0o00O0o00 = true;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            EditText editText = (EditText) arrayList.get(i);
            if (Build.VERSION.SDK_INT >= 28) {
                m11961O0OOoO0OOo(editText);
            } else if (!com.lxj.xpopup.util.O000oO000o.m12069O0oooO0ooo(editText)) {
                editText.setOnKeyListener(new O0Oo0O0Oo0());
            }
            if (i == 0) {
                C6585oOooooOooo c6585oOooooOooo2 = this.f13418oOOoooOOoo;
                if (c6585oOooooOooo2.f18493OoO0OOoO0O) {
                    editText.setFocusable(true);
                    editText.setFocusableInTouchMode(true);
                    editText.requestFocus();
                    if (this.f13418oOOoooOOoo.f18480O0oOOO0oOO.booleanValue()) {
                        m11989OooOoOooOo(editText);
                    }
                } else if (c6585oOooooOooo2.f18480O0oOOO0oOO.booleanValue()) {
                    m11989OooOoOooOo(this);
                }
            }
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public p177o000o000.oOoOoOoO m11977Oo0OoOo0Oo() {
        p305oo0oo0.oOoOoOoO oooooooo;
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || (oooooooo = c6585oOooooOooo.f18472O0O0oO0O0o) == null) {
            return null;
        }
        switch (C5460oOooOoOooO.f13428oOooOoOooO[oooooooo.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return new p177o000o000.oOOoooOOoo(getPopupContentView(), getAnimationDuration(), this.f13418oOOoooOOoo.f18472O0O0oO0O0o);
            case 6:
            case 7:
            case 8:
            case 9:
                return new p177o000o000.O0O0oO0O0o(getPopupContentView(), getAnimationDuration(), this.f13418oOOoooOOoo.f18472O0O0oO0O0o);
            case 10:
            case 11:
            case 12:
            case 13:
                return new p177o000o000.O0OOoO0OOo(getPopupContentView(), getAnimationDuration(), this.f13418oOOoooOOoo.f18472O0O0oO0O0o);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return new p177o000o000.O000oO000o(getPopupContentView(), getAnimationDuration(), this.f13418oOOoooOOoo.f18472O0O0oO0O0o);
            case 22:
                return new C6156oOooooOooo(getPopupContentView(), getAnimationDuration());
            default:
                return null;
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public void m11978Oo0o0Oo0o0() {
        if (this.f13400O00ooO00oo == null) {
            this.f13400O00ooO00oo = new p177o000o000.O00ooO00oo(this, getAnimationDuration(), getShadowBgColor());
        }
        if (this.f13418oOOoooOOoo.f18470O000oO000o.booleanValue()) {
            C6155oOooOoOooO c6155oOooOoOooO = new C6155oOooOoOooO(this, getShadowBgColor());
            this.f13401O0O0oO0O0o = c6155oOooOoOooO;
            c6155oOooOoOooO.f16183O0Oo0O0Oo0 = this.f13418oOOoooOOoo.f18511oOOoooOOoo.booleanValue();
            this.f13401O0O0oO0O0o.f16182O0OOoO0OOo = com.lxj.xpopup.util.O000oO000o.m12082OoOO0OoOO0(getActivity().getWindow().getDecorView(), getActivityContentView().getHeight(), 5);
        }
        if ((this instanceof AttachPopupView) || (this instanceof BubbleAttachPopupView) || (this instanceof PartShadowPopupView) || (this instanceof PositionPopupView) || !this.f13404O0OooO0Ooo) {
            mo11953OoO0OoO0();
        }
        if (!this.f13404O0OooO0Ooo) {
            this.f13404O0OooO0Ooo = true;
            mo11982OoOO0OoOO0();
            this.f13409O0oOOO0oOO.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            p311ooOO0ooOO0.O0O0oO0O0o o0O0oO0O0o = this.f13418oOOoooOOoo.f18481O0oOoO0oOo;
            if (o0O0oO0O0o != null) {
                o0O0oO0O0o.mo18659oOooOoOooO(this);
            }
        }
        this.f13408O0oO0O0oO0.post(this.f13411O0oo0O0oo0);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public void m11979Oo0oOOo0oO() {
        C6155oOooOoOooO c6155oOooOoOooO;
        p177o000o000.oOoOoOoO oooooooo;
        getPopupContentView().setAlpha(1.0f);
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || (oooooooo = c6585oOooooOooo.f18473O0OOoO0OOo) == null) {
            p177o000o000.oOoOoOoO ooooooooM11977Oo0OoOo0Oo = m11977Oo0OoOo0Oo();
            this.f13399O000oO000o = ooooooooM11977Oo0OoOo0Oo;
            if (ooooooooM11977Oo0OoOo0Oo == null) {
                this.f13399O000oO000o = getPopupAnimator();
            }
        } else {
            this.f13399O000oO000o = oooooooo;
            if (oooooooo.f16175oOoOoOoO == null) {
                oooooooo.f16175oOoOoOoO = getPopupContentView();
            }
        }
        C6585oOooooOooo c6585oOooooOooo2 = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo2 != null && c6585oOooooOooo2.f18511oOOoooOOoo.booleanValue()) {
            this.f13400O00ooO00oo.mo16071oOoOoOoO();
        }
        C6585oOooooOooo c6585oOooooOooo3 = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo3 != null && c6585oOooooOooo3.f18470O000oO000o.booleanValue() && (c6155oOooOoOooO = this.f13401O0O0oO0O0o) != null) {
            c6155oOooOoOooO.mo16071oOoOoOoO();
        }
        p177o000o000.oOoOoOoO oooooooo2 = this.f13399O000oO000o;
        if (oooooooo2 != null) {
            oooooooo2.mo16071oOoOoOoO();
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public boolean m11980OoO0OOoO0O() {
        return false;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public boolean m11981OoO0oOoO0o() {
        return this.f13403O0Oo0O0Oo0 != p305oo0oo0.O000oO000o.Dismiss;
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public void mo11953OoO0OoO0() {
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public void m11983OoOoOOoOoO(int i) {
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public void mo11984OoOooOoOoo() {
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public void m11986Ooo00Ooo00(MotionEvent motionEvent) {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo != null) {
            if (c6585oOooooOooo.f18496OoOO0OoOO0 || c6585oOooooOooo.f18499OoOoOoOo) {
                if (!c6585oOooooOooo.f18503OooOoOooOo) {
                    getActivity().dispatchTouchEvent(motionEvent);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) getActivity().getWindow().getDecorView();
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (!(childAt instanceof BasePopupView)) {
                        childAt.dispatchTouchEvent(motionEvent);
                    }
                }
            }
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public boolean m11987Ooo0OOoo0O(int i, KeyEvent keyEvent) {
        p311ooOO0ooOO0.O0O0oO0O0o o0O0oO0O0o;
        if (i != 4 || keyEvent.getAction() != 1 || this.f13418oOOoooOOoo == null) {
            return false;
        }
        if (!m11980OoO0OOoO0O() && this.f13418oOOoooOOoo.f18513oOooOoOooO.booleanValue() && ((o0O0oO0O0o = this.f13418oOOoooOOoo.f18481O0oOoO0oOo) == null || !o0O0oO0O0o.mo18654O000oO000o(this))) {
            m11972O0ooO0oo();
        }
        return true;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public BasePopupView m11988Ooo0oOoo0o() {
        oOooOoOooO oooooooooo;
        Activity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
            if (c6585oOooooOooo == null) {
                throw new IllegalArgumentException("popupInfo is null, if your popup object is reused, do not set isDestroyOnDismiss(true) !");
            }
            p305oo0oo0.O000oO000o o000oO000o = this.f13403O0Oo0O0Oo0;
            p305oo0oo0.O000oO000o o000oO000o2 = p305oo0oo0.O000oO000o.Showing;
            if (o000oO000o != o000oO000o2 && o000oO000o != p305oo0oo0.O000oO000o.Dismissing) {
                this.f13403O0Oo0O0Oo0 = o000oO000o2;
                if (c6585oOooooOooo.f18503OooOoOooOo || (oooooooooo = this.f13410O0oOoO0oOo) == null || !oooooooooo.isShowing()) {
                    activity.getWindow().getDecorView().findViewById(R.id.content).post(new RunnableC5461oOooooOooo());
                    return this;
                }
            }
        }
        return this;
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public void m11989OooOoOooOo(View view) {
        if (this.f13418oOOoooOOoo != null) {
            RunnableC5459O0OooO0Ooo runnableC5459O0OooO0Ooo = this.f13412O0oooO0ooo;
            if (runnableC5459O0OooO0Ooo == null) {
                this.f13412O0oooO0ooo = new RunnableC5459O0OooO0Ooo(view);
            } else {
                this.f13408O0oO0O0oO0.removeCallbacks(runnableC5459O0OooO0Ooo);
            }
            this.f13408O0oO0O0oO0.postDelayed(this.f13412O0oooO0ooo, 10L);
        }
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public void m11990Oooo0Oooo0() {
        if (getContext() instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) getContext()).getSupportFragmentManager();
            List<Fragment> fragments = supportFragmentManager.getFragments();
            List<String> internalFragmentNames = getInternalFragmentNames();
            if (fragments == null || fragments.size() <= 0 || internalFragmentNames == null) {
                return;
            }
            for (int i = 0; i < fragments.size(); i++) {
                if (internalFragmentNames.contains(fragments.get(i).getClass().getSimpleName())) {
                    supportFragmentManager.beginTransaction().remove(fragments.get(i)).commitAllowingStateLoss();
                }
            }
        }
    }

    public Activity getActivity() {
        return com.lxj.xpopup.util.O000oO000o.m12057O00ooO00oo(getContext());
    }

    public int getActivityContentLeft() {
        return 0;
    }

    public View getActivityContentView() {
        return ((ViewGroup) getActivity().getWindow().getDecorView()).getChildAt(0);
    }

    public int getAnimationDuration() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        if (c6585oOooooOooo.f18472O0O0oO0O0o == p305oo0oo0.oOoOoOoO.NoAnimation) {
            return 1;
        }
        int i = c6585oOooooOooo.f18506OooooOoooo;
        return i >= 0 ? i : p166OoooOooo.oOooOoOooO.m4183oOooOoOooO() + 1;
    }

    public Window getHostWindow() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null || !c6585oOooooOooo.f18503OooOoOooOo) {
            oOooOoOooO oooooooooo = this.f13410O0oOoO0oOo;
            if (oooooooooo == null) {
                return null;
            }
            return oooooooooo.getWindow();
        }
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    public int getImplLayoutId() {
        return -1;
    }

    public abstract int getInnerLayoutId();

    public List<String> getInternalFragmentNames() {
        return null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f13409O0oOOO0oOO;
    }

    public int getMaxHeight() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        return c6585oOooooOooo.f18476O0o00O0o00;
    }

    public int getMaxWidth() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        return c6585oOooooOooo.f18475O0OooO0Ooo;
    }

    public int getNavBarHeight() {
        return com.lxj.xpopup.util.O000oO000o.m12067O0oOoO0oOo(getHostWindow());
    }

    public p177o000o000.oOoOoOoO getPopupAnimator() {
        return null;
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public int getPopupHeight() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        return c6585oOooooOooo.f18478O0o0oO0o0o;
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public int getPopupWidth() {
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo == null) {
            return 0;
        }
        return c6585oOooooOooo.f18477O0o0OO0o0O;
    }

    public int getShadowBgColor() {
        int i;
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        return (c6585oOooooOooo == null || (i = c6585oOooooOooo.f18507OoooOooo) == 0) ? p166OoooOooo.oOooOoOooO.m4181oOOoooOOoo() : i;
    }

    public int getStatusBarBgColor() {
        int i;
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        return (c6585oOooooOooo == null || (i = c6585oOooooOooo.f18505OoooOOoooO) == 0) ? p166OoooOooo.oOooOoOooO.m4180O000oO000o() : i;
    }

    public int getStatusBarHeight() {
        return com.lxj.xpopup.util.O000oO000o.m12070O0ooO0oo(getHostWindow());
    }

    public View getWindowDecorView() {
        if (getHostWindow() == null) {
            return null;
        }
        return (ViewGroup) getHostWindow().getDecorView();
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        getActivityContentView().post(new oOOoooOOoo());
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m11978Oo0o0Oo0o0();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getActivityContentView().post(new O000oO000o());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        onDetachedFromWindow();
        m11969O0oOoO0oOo();
        mo11968O0oOOO0oOO();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        if (getWindowDecorView() != null) {
            KeyboardUtils.m12049O000oO000o(getHostWindow(), this);
        }
        this.f13408O0oO0O0oO0.removeCallbacksAndMessages(null);
        C6585oOooooOooo c6585oOooooOooo = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo != null) {
            if (c6585oOooooOooo.f18503OooOoOooOo && this.f13405O0o00O0o00) {
                getHostWindow().setSoftInputMode(this.f13406O0o0OO0o0O);
                this.f13405O0o00O0o00 = false;
            }
            if (this.f13418oOOoooOOoo.f18501Ooo0OOoo0O) {
                mo11968O0oOOO0oOO();
            }
        }
        C6585oOooooOooo c6585oOooooOooo2 = this.f13418oOOoooOOoo;
        if (c6585oOooooOooo2 != null && (lifecycle = c6585oOooooOooo2.f18510o000o000) != null) {
            lifecycle.removeObserver(this);
        } else if (getContext() != null && (getContext() instanceof FragmentActivity)) {
            ((FragmentActivity) getContext()).getLifecycle().removeObserver(this);
        }
        this.f13403O0Oo0O0Oo0 = p305oo0oo0.O000oO000o.Dismiss;
        this.f13412O0oooO0ooo = null;
        this.f13407O0o0oO0o0o = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0044  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.View r1 = r9.getPopupImplView()
            r1.getGlobalVisibleRect(r0)
            float r1 = r10.getX()
            float r2 = r10.getY()
            boolean r0 = com.lxj.xpopup.util.O000oO000o.m12071OOOoOOOo(r1, r2, r0)
            r1 = 1
            if (r0 != 0) goto L9d
            int r0 = r10.getAction()
            if (r0 == 0) goto L83
            if (r0 == r1) goto L44
            r2 = 2
            if (r0 == r2) goto L2b
            r2 = 3
            if (r0 == r2) goto L44
            goto L9d
        L2b:
            oo00Oˌoo00Oൄˌ.oOoooĚoOoooюĚ r0 = r9.f13418oOOoooOOoo
            if (r0 == 0) goto L9d
            java.lang.Boolean r0 = r0.f18514oOooooOooo
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3a
            r9.m11967O0oO0O0oO0(r10)
        L3a:
            oo00Oˌoo00Oൄˌ.oOoooĚoOoooюĚ r0 = r9.f13418oOOoooOOoo
            boolean r0 = r0.f18499OoOoOoOo
            if (r0 == 0) goto L9d
            r9.m11986Ooo00Ooo00(r10)
            goto L9d
        L44:
            float r0 = r10.getX()
            float r2 = r9.f13416OOoOOOoO
            float r0 = r0 - r2
            float r2 = r10.getY()
            float r3 = r9.f13417Oo00oOo00o
            float r2 = r2 - r3
            double r3 = (double) r0
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)
            double r7 = (double) r2
            double r5 = java.lang.Math.pow(r7, r5)
            double r3 = r3 + r5
            double r2 = java.lang.Math.sqrt(r3)
            float r0 = (float) r2
            r9.m11986Ooo00Ooo00(r10)
            int r2 = r9.f13402O0OOoO0OOo
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L7d
            oo00Oˌoo00Oൄˌ.oOoooĚoOoooюĚ r0 = r9.f13418oOOoooOOoo
            if (r0 == 0) goto L7d
            java.lang.Boolean r0 = r0.f18514oOooooOooo
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7d
            r9.m11967O0oO0O0oO0(r10)
        L7d:
            r10 = 0
            r9.f13416OOoOOOoO = r10
            r9.f13417Oo00oOo00o = r10
            goto L9d
        L83:
            float r0 = r10.getX()
            r9.f13416OOoOOOoO = r0
            float r0 = r10.getY()
            r9.f13417Oo00oOo00o = r0
            oo00Oˌoo00Oൄˌ.oOoooĚoOoooюĚ r0 = r9.f13418oOOoooOOoo
            if (r0 == 0) goto L9a
            ooOO0ˠooOO0ଇˠ.O0O0oŦO0O0oࢼŦ r0 = r0.f18481O0oOoO0oOo
            if (r0 == 0) goto L9a
            r0.mo18660oOooooOooo(r9)
        L9a:
            r9.m11986Ooo00Ooo00(r10)
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.core.BasePopupView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.view.ViewCompat.OnUnhandledKeyEventListenerCompat
    public boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
        return m11987Ooo0OOoo0O(keyEvent.getKeyCode(), keyEvent);
    }
}
