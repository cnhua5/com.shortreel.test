package com.shortreel.base.util.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/shortreel/base/util/utils/UiUtils;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "topMargin", "", "oOooOęoOooOၑę", "(Landroid/view/View;I)V", "oOoooĚoOoooюĚ", "(Landroid/view/View;)V", "height", "oOoOŞoOoO๓Ş", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UiUtils {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final UiUtils f13888oOooOoOooO = new UiUtils();

    private UiUtils() {
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final void m12252oOoOoOoO(View view, int height) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final void m12253oOooOoOooO(View view, int topMargin) {
        Intrinsics.checkNotNullParameter(view, "view");
        BaseLog.m12269oOoOoOoO("UiUtil", "setMarginTop: topMargin= " + topMargin);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = topMargin;
        view.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final void m12254oOooooOooo(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = StatusViewUtils.m12321oOooOoOooO(context);
        view.setLayoutParams(layoutParams);
    }
}
