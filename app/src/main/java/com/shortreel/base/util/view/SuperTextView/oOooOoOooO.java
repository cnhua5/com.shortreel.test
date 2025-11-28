package com.shortreel.base.util.view.SuperTextView;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import p135OoOOOoOO.InterfaceC1274oOooooOooo;

/* renamed from: com.shortreel.base.util.view.SuperTextView.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public InterfaceC1274oOooooOooo f14122oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p135OoOOOoOO.oOooOoOooO f14123oOooooOooo;

    /* renamed from: com.shortreel.base.util.view.SuperTextView.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0453oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        void mo12406oOooOoOooO(Drawable drawable);
    }

    /* renamed from: com.shortreel.base.util.view.SuperTextView.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final oOooOoOooO f14124oOooOoOooO = new oOooOoOooO();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m12407oOooOoOooO() {
        if (oOooooOooo.f14124oOooOoOooO.f14122oOooOoOooO == null) {
            oOooooOooo.f14124oOooOoOooO.f14122oOooOoOooO = oOooooOooo.f14124oOooOoOooO.f14123oOooooOooo;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m12408oOooooOooo(String str, InterfaceC0453oOooOoOooO interfaceC0453oOooOoOooO) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (oOooooOooo.f14124oOooOoOooO.f14122oOooOoOooO == null) {
            throw new IllegalStateException("You must first install one engine!");
        }
        oOooooOooo.f14124oOooOoOooO.f14122oOooOoOooO.mo3235oOooOoOooO(str, interfaceC0453oOooOoOooO);
    }

    public oOooOoOooO() {
        this.f14123oOooooOooo = new p135OoOOOoOO.oOooOoOooO();
    }
}
