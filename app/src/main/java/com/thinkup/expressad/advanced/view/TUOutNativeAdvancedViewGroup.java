package com.thinkup.expressad.advanced.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.expressad.advanced.o0.n;

/* loaded from: classes7.dex */
public class TUOutNativeAdvancedViewGroup extends RelativeLayout {
    private n o;

    /* renamed from: com.thinkup.expressad.advanced.view.TUOutNativeAdvancedViewGroup$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ int o;

        public AnonymousClass1(int i) {
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (TUOutNativeAdvancedViewGroup.this.o != null) {
                TUOutNativeAdvancedViewGroup.this.o.o0(i);
            }
        }
    }

    public TUOutNativeAdvancedViewGroup(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.o != null) {
            o(1);
            if (getVisibility() == 0) {
                o(2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n nVar = this.o;
        if (nVar != null) {
            nVar.oo(1);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            o(2);
            if (getParent() != null) {
                o(1);
                return;
            }
            return;
        }
        n nVar = this.o;
        if (nVar != null) {
            nVar.oo(2);
        }
    }

    public void setProvider(n nVar) {
        this.o = nVar;
    }

    public TUOutNativeAdvancedViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void o(int i) {
        postDelayed(new Runnable() { // from class: com.thinkup.expressad.advanced.view.TUOutNativeAdvancedViewGroup.1
            final /* synthetic */ int o;

            public AnonymousClass1(int i2) {
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (TUOutNativeAdvancedViewGroup.this.o != null) {
                    TUOutNativeAdvancedViewGroup.this.o.o0(i);
                }
            }
        }, 200L);
    }

    public TUOutNativeAdvancedViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
