package com.kwai.network.a;

import android.view.View;
import android.view.ViewTreeObserver;
import com.kwai.network.feature.reward.model.UserAdDataCenter;

/* loaded from: classes6.dex */
public final class m5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View a;

    public m5(View view) {
        this.a = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        UserAdDataCenter.m11884oOooooOooo(this.a.getMeasuredWidth(), this.a.getMeasuredHeight());
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
