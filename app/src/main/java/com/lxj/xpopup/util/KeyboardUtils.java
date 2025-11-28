package com.lxj.xpopup.util;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.lxj.xpopup.core.BasePopupView;

/* loaded from: classes6.dex */
public abstract class KeyboardUtils {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final SparseArray f13594oOooOoOooO = new SparseArray();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int f13595oOooooOooo = 0;

    public static class SoftInputReceiver extends ResultReceiver {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public Context f13596oOOoooOOoo;

        public SoftInputReceiver(Context context) {
            super(new Handler());
            this.f13596oOOoooOOoo = context;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
            if (i == 1 || i == 3) {
                KeyboardUtils.m12051O0O0oO0O0o(this.f13596oOOoooOOoo);
            }
            this.f13596oOOoooOOoo = null;
        }
    }

    /* renamed from: com.lxj.xpopup.util.KeyboardUtils$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ int[] f13597O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC5478oOooooOooo f13598O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ Window f13599oOOoooOOoo;

        public oOooOoOooO(Window window, int[] iArr, InterfaceC5478oOooooOooo interfaceC5478oOooooOooo) {
            this.f13599oOOoooOOoo = window;
            this.f13597O000oO000o = iArr;
            this.f13598O00ooO00oo = interfaceC5478oOooooOooo;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int iM12055oOooooOooo = KeyboardUtils.m12055oOooooOooo(this.f13599oOOoooOOoo);
            if (this.f13597O000oO000o[0] != iM12055oOooooOooo) {
                this.f13598O00ooO00oo.mo11991oOooOoOooO(iM12055oOooooOooo);
                this.f13597O000oO000o[0] = iM12055oOooooOooo;
            }
        }
    }

    /* renamed from: com.lxj.xpopup.util.KeyboardUtils$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC5478oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo11991oOooOoOooO(int i);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m12049O000oO000o(Window window, BasePopupView basePopupView) {
        View viewFindViewById;
        if (basePopupView == null || (viewFindViewById = window.findViewById(R.id.content)) == null) {
            return;
        }
        SparseArray sparseArray = f13594oOooOoOooO;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) sparseArray.get(basePopupView.getId());
        if (onGlobalLayoutListener != null) {
            viewFindViewById.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            sparseArray.remove(basePopupView.getId());
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m12050O00ooO00oo(View view) {
        InputMethodManager inputMethodManager;
        if (view == null || (inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method")) == null) {
            return;
        }
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        inputMethodManager.showSoftInput(view, 0, new SoftInputReceiver(view.getContext()));
        inputMethodManager.toggleSoftInput(2, 1);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m12051O0O0oO0O0o(Context context) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 0);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m12052oOOoooOOoo(Window window, BasePopupView basePopupView, InterfaceC5478oOooooOooo interfaceC5478oOooooOooo) {
        if (basePopupView == null) {
            return;
        }
        if ((window.getAttributes().flags & 512) != 0) {
            window.clearFlags(512);
        }
        FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.content);
        oOooOoOooO oooooooooo = new oOooOoOooO(window, new int[]{m12055oOooooOooo(window)}, interfaceC5478oOooooOooo);
        frameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(oooooooooo);
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(oooooooooo);
        f13594oOooOoOooO.append(basePopupView.getId(), oooooooooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m12053oOoOoOoO(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m12055oOooooOooo(Window window) {
        View decorView = window.getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        Log.d("KeyboardUtils", "getDecorViewInvisibleHeight: " + (decorView.getBottom() - rect.bottom));
        int iAbs = Math.abs(decorView.getBottom() - rect.bottom);
        if (iAbs > O000oO000o.m12067O0oOoO0oOo(window) + O000oO000o.m12070O0ooO0oo(window)) {
            return iAbs - f13595oOooooOooo;
        }
        f13595oOooooOooo = iAbs;
        return 0;
    }
}
