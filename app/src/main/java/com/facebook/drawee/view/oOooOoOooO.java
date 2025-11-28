package com.facebook.drawee.view;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.facebook.drawee.view.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO {

    /* renamed from: com.facebook.drawee.view.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0257oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f8588oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f8589oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m7260oOooOoOooO(int i) {
        return i == 0 || i == -2;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m7261oOooooOooo(C0257oOooOoOooO c0257oOooOoOooO, float f, ViewGroup.LayoutParams layoutParams, int i, int i2) {
        if (f <= 0.0f || layoutParams == null) {
            return;
        }
        if (m7260oOooOoOooO(layoutParams.height)) {
            c0257oOooOoOooO.f8589oOooooOooo = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0257oOooOoOooO.f8588oOooOoOooO) - i) / f) + i2), c0257oOooOoOooO.f8589oOooooOooo), 1073741824);
        } else if (m7260oOooOoOooO(layoutParams.width)) {
            c0257oOooOoOooO.f8588oOooOoOooO = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0257oOooOoOooO.f8589oOooooOooo) - i2) * f) + i), c0257oOooOoOooO.f8588oOooOoOooO), 1073741824);
        }
    }
}
