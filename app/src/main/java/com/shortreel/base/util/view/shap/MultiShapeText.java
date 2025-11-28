package com.shortreel.base.util.view.shap;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.shortreel.drama.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p103Oo00Oo00.AbstractC1154oOooOoOooO;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/shortreel/base/util/view/shap/MultiShapeText;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "oOooOęoOooOၑę", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "left", "top", "right", "bottom", "setPadding", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "selected", "setSelected", "(Z)V", "Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "oOOooşoOOooವş", "Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "getHelper", "()Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "setHelper", "(Lcom/shortreel/base/util/view/shap/MultiShapeHelper;)V", "helper", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MultiShapeText extends AppCompatTextView {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public MultiShapeHelper helper;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultiShapeText(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    private final void m12447oOooOoOooO(Context context, AttributeSet attrs) {
        MultiShapeHelper multiShapeHelper = new MultiShapeHelper(this);
        this.helper = multiShapeHelper;
        Intrinsics.checkNotNull(multiShapeHelper);
        multiShapeHelper.m12439oOooooOooo(context, attrs);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.DesertShapeText);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.DesertShapeText_textTypeface, -1);
        if (integer > -1) {
            AbstractC1154oOooOoOooO.m2198oOooOoOooO(context, this, integer);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Nullable
    public final MultiShapeHelper getHelper() {
        return this.helper;
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super.onTouchEvent(event);
        MultiShapeHelper multiShapeHelper = this.helper;
        if (multiShapeHelper != null) {
            Intrinsics.checkNotNull(multiShapeHelper);
            multiShapeHelper.m12435O0o0oO0o0o(event);
        }
        return zOnTouchEvent;
    }

    public final void setHelper(@Nullable MultiShapeHelper multiShapeHelper) {
        this.helper = multiShapeHelper;
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        MultiShapeHelper multiShapeHelper = this.helper;
        if (multiShapeHelper != null) {
            Intrinsics.checkNotNull(multiShapeHelper);
            multiShapeHelper.m12434O0o0OO0o0O(selected);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultiShapeText(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MultiShapeText(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        m12447oOooOoOooO(context, attributeSet);
    }

    public /* synthetic */ MultiShapeText(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
