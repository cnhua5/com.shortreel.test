package com.shortreel.base.util.view.shap;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0015¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\bR(\u0010&\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/shortreel/base/util/view/shap/MultiShapeLinear;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "left", "top", "right", "bottom", "", "setPadding", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "selected", "setSelected", "(Z)V", "oOooOęoOooOၑę", "Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "value", "oOOooşoOOooವş", "Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "getHelper", "()Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "helper", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
/* loaded from: classes6.dex */
public final class MultiShapeLinear extends LinearLayout {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public MultiShapeHelper helper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiShapeLinear(@NotNull Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        m12440oOooOoOooO(context, null);
    }

    @Nullable
    public final MultiShapeHelper getHelper() {
        return this.helper;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m12440oOooOoOooO(Context context, AttributeSet attrs) {
        MultiShapeHelper multiShapeHelper = new MultiShapeHelper(this);
        this.helper = multiShapeHelper;
        Intrinsics.checkNotNull(multiShapeHelper);
        multiShapeHelper.m12439oOooooOooo(context, attrs);
        setWillNotDraw(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getVisibility() == 8 || getVisibility() == 4) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.helper != null && getVisibility() == 0) {
                MultiShapeHelper multiShapeHelper = this.helper;
                Intrinsics.checkNotNull(multiShapeHelper);
                multiShapeHelper.m12428O00ooO00oo(canvas);
                canvas.save();
                canvas.restore();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MultiShapeHelper multiShapeHelper = this.helper;
        if (multiShapeHelper != null) {
            Intrinsics.checkNotNull(multiShapeHelper);
            multiShapeHelper.m12435O0o0oO0o0o(event);
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public void setPadding(int left, int top2, int right, int bottom) {
        MultiShapeHelper multiShapeHelper = this.helper;
        if (multiShapeHelper == null) {
            super.setPadding(left, top2, right, bottom);
            return;
        }
        Intrinsics.checkNotNull(multiShapeHelper);
        int iM12438oOooOoOooO = left + multiShapeHelper.m12438oOooOoOooO();
        MultiShapeHelper multiShapeHelper2 = this.helper;
        Intrinsics.checkNotNull(multiShapeHelper2);
        int iM12438oOooOoOooO2 = top2 + multiShapeHelper2.m12438oOooOoOooO();
        MultiShapeHelper multiShapeHelper3 = this.helper;
        Intrinsics.checkNotNull(multiShapeHelper3);
        int iM12438oOooOoOooO3 = right + multiShapeHelper3.m12438oOooOoOooO();
        MultiShapeHelper multiShapeHelper4 = this.helper;
        Intrinsics.checkNotNull(multiShapeHelper4);
        super.setPadding(iM12438oOooOoOooO, iM12438oOooOoOooO2, iM12438oOooOoOooO3, bottom + multiShapeHelper4.m12438oOooOoOooO());
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        MultiShapeHelper multiShapeHelper = this.helper;
        if (multiShapeHelper != null) {
            Intrinsics.checkNotNull(multiShapeHelper);
            multiShapeHelper.m12434O0o0OO0o0O(selected);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiShapeLinear(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        m12440oOooOoOooO(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiShapeLinear(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        m12440oOooOoOooO(context, attributeSet);
    }
}
