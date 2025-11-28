package com.bytedance.bdtracker;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.bytedance.applog.R;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u0004\u0018\u00010\nJ\b\u0010#\u001a\u00020\u000eH\u0002J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u001fH\u0002J\u001a\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\nH\u0016J\u0010\u0010*\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\nH\u0016J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\nH\u0016J\u0018\u0010,\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\n2\u0006\u0010-\u001a\u00020(H\u0016J\u0010\u0010.\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\nH\u0016J\u0010\u0010/\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\nH\u0016J\u0012\u00100\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u00101\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\u001fH\u0016J&\u00103\u001a\u00020\u000e2\u001e\u00104\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000fJ\u001a\u00105\u001a\u00020\u000e2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\u001bJ\u0006\u00106\u001a\u00020\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fj\u0004\u0018\u0001`\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001bj\u0004\u0018\u0001`\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/applog/exposure/ViewTreeChangeObserver;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/view/View$OnAttachStateChangeListener;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "getApplication", "()Landroid/app/Application;", "currentActivityRef", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "onActivityStoppedCallback", "Lkotlin/Function2;", "", "", "Lcom/bytedance/applog/exposure/ActivityStoppedCallback;", "onDrawListener", "Landroid/view/ViewTreeObserver$OnDrawListener;", "onGlobalFocusChangeListener", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "onGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onScrollChangedListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "onWindowFocusChangeListener", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "viewTreeChangeCallback", "Lkotlin/Function1;", "Lcom/bytedance/applog/exposure/ViewTreeChangeCallback;", "checkObserveViewTree", "view", "Landroid/view/View;", "disposeViewTree", "rootView", "getCurrentActivity", "invokeCallback", "observeViewTree", "onActivityCreated", "activity", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "onViewAttachedToWindow", "onViewDetachedFromWindow", "v", "registerActivityStoppedCallback", TextureRenderKeys.KEY_IS_CALLBACK, "subscribe", "unsubscribe", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class v0 implements Application.ActivityLifecycleCallbacks, View.OnAttachStateChangeListener {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Function1 f8335O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Function2 f8336O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final Application f8337O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public WeakReference f8338oOOoooOOoo = new WeakReference(null);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ViewTreeObserver.OnDrawListener f8330O000oO000o = new ViewTreeObserverOnDrawListenerC2765oOooOoOooO();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public ViewTreeObserver.OnGlobalLayoutListener f8331O00ooO00oo = new oOoOoOoO();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ViewTreeObserver.OnGlobalFocusChangeListener f8332O0O0oO0O0o = new ViewTreeObserverOnGlobalFocusChangeListenerC2766oOooooOooo();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ViewTreeObserver.OnScrollChangedListener f8333O0OOoO0OOo = new oOOoooOOoo();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public ViewTreeObserver.OnWindowFocusChangeListener f8334O0Oo0O0Oo0 = new O000oO000o();

    /* renamed from: com.bytedance.bdtracker.v0$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o implements ViewTreeObserver.OnWindowFocusChangeListener {
        public O000oO000o() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            v0.this.m6984oOooOoOooO();
        }
    }

    /* renamed from: com.bytedance.bdtracker.v0$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements ViewTreeObserver.OnScrollChangedListener {
        public oOOoooOOoo() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            v0.this.m6984oOooOoOooO();
        }
    }

    /* renamed from: com.bytedance.bdtracker.v0$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements ViewTreeObserver.OnGlobalLayoutListener {
        public oOoOoOoO() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            v0.this.m6984oOooOoOooO();
        }
    }

    /* renamed from: com.bytedance.bdtracker.v0$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static final class ViewTreeObserverOnDrawListenerC2765oOooOoOooO implements ViewTreeObserver.OnDrawListener {
        public ViewTreeObserverOnDrawListenerC2765oOooOoOooO() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            v0.this.m6984oOooOoOooO();
        }
    }

    /* renamed from: com.bytedance.bdtracker.v0$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class ViewTreeObserverOnGlobalFocusChangeListenerC2766oOooooOooo implements ViewTreeObserver.OnGlobalFocusChangeListener {
        public ViewTreeObserverOnGlobalFocusChangeListenerC2766oOooooOooo() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
        public final void onGlobalFocusChanged(View view, View view2) {
            v0.this.m6984oOooOoOooO();
        }
    }

    public v0(Application application) {
        this.f8337O0o0OO0o0O = application;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m6981O000oO000o(Function2 function2) {
        this.f8336O0o00O0o00 = function2;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m6982O00ooO00oo(View view) {
        Object tag = view.getTag(R.id.applog_tag_view_exposure_observe_flag);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tag, bool)) {
            return;
        }
        view.setTag(R.id.applog_tag_view_exposure_observe_flag, bool);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnGlobalFocusChangeListener(this.f8332O0O0oO0O0o);
        viewTreeObserver.addOnScrollChangedListener(this.f8333O0OOoO0OOo);
        viewTreeObserver.addOnDrawListener(this.f8330O000oO000o);
        viewTreeObserver.addOnGlobalLayoutListener(this.f8331O00ooO00oo);
        viewTreeObserver.addOnWindowFocusChangeListener(this.f8334O0Oo0O0Oo0);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m6983oOOoooOOoo(Function1 function1) {
        if (this.f8335O0OooO0Ooo == null) {
            this.f8335O0OooO0Ooo = function1;
            this.f8337O0o0OO0o0O.registerActivityLifecycleCallbacks(this);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m6984oOooOoOooO() {
        try {
            Activity activity = (Activity) this.f8338oOOoooOOoo.get();
            if (activity != null) {
                Intrinsics.checkExpressionValueIsNotNull(activity, "currentActivityRef.get() ?: return");
                Function1 function1 = this.f8335O0OooO0Ooo;
                if (function1 != null) {
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m6985oOooooOooo(View view) {
        if (!view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(this);
            return;
        }
        View rootView = view.getRootView();
        Intrinsics.checkExpressionValueIsNotNull(rootView, "view.rootView");
        m6982O00ooO00oo(rootView);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Window window = activity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "activity.window.decorView");
        if (Intrinsics.areEqual(decorView.getTag(R.id.applog_tag_view_exposure_observe_flag), Boolean.TRUE)) {
            decorView.setTag(R.id.applog_tag_view_exposure_observe_flag, Boolean.FALSE);
            ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
            viewTreeObserver.removeOnGlobalFocusChangeListener(this.f8332O0O0oO0O0o);
            viewTreeObserver.removeOnScrollChangedListener(this.f8333O0OOoO0OOo);
            viewTreeObserver.removeOnDrawListener(this.f8330O000oO000o);
            viewTreeObserver.removeOnGlobalLayoutListener(this.f8331O00ooO00oo);
            viewTreeObserver.removeOnWindowFocusChangeListener(this.f8334O0Oo0O0Oo0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f8338oOOoooOOoo = new WeakReference(activity);
        Window window = activity.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
        View decorView = window.getDecorView();
        Intrinsics.checkExpressionValueIsNotNull(decorView, "activity.window.decorView");
        m6982O00ooO00oo(decorView);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Function2 function2;
        Activity activity2 = (Activity) this.f8338oOOoooOOoo.get();
        if (activity2 == null || (function2 = this.f8336O0o00O0o00) == null) {
            return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (view != null) {
            View rootView = view.getRootView();
            Intrinsics.checkExpressionValueIsNotNull(rootView, "view.rootView");
            m6982O00ooO00oo(rootView);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
    }
}
