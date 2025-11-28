package com.shortreel.base.util.view.shap;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.R$styleable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00002\n\u0010\u001e\u001a\u00020\u001d\"\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0019¢\u0006\u0004\b&\u0010\u001cJ\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020!¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010\u0005R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00107R\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010@R\u0016\u0010C\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010BR\u0011\u0010E\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b.\u0010D¨\u0006F"}, d2 = {"Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "", "Landroid/view/View;", "mView", "<init>", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "oOoooĚoOoooюĚ", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "O00ooťO00ooӂť", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "O0o0oůO0o0oͻů", "(Landroid/view/MotionEvent;)V", "", "selected", "O0o0OŮO0o0OࢎŮ", "(Z)V", "", "color", "O0O0oŦO0O0oࢼŦ", "(I)Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "", "colorsId", "O0OOoŨO0OOoચŨ", "([I)Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "", "selectAlpha", "O0o00ŬO0o00̹Ŭ", "(F)Lcom/shortreel/base/util/view/shap/MultiShapeHelper;", "borderColor", "O0Oo0ũO0Oo0ಒũ", "borderSize", "O0OooūO0Oooېū", "oOoOŞoOoO๓Ş", "()V", "O000oŠO000o͗Š", "view", "oOOooşoOOooವş", "oOooOęoOooOၑę", "Landroid/view/View;", "Lcom/shortreel/base/util/view/shap/MultiShapeBackground;", "Lcom/shortreel/base/util/view/shap/MultiShapeBackground;", "mBg", "Lcom/shortreel/base/util/view/shap/MultiShapeRadius;", "Lcom/shortreel/base/util/view/shap/MultiShapeRadius;", "mRadius", "Lcom/shortreel/base/util/view/shap/MultiShapeShadow;", "Lcom/shortreel/base/util/view/shap/MultiShapeShadow;", "mShadow", "Lcom/shortreel/base/util/view/shap/MultiShapeBorder;", "Lcom/shortreel/base/util/view/shap/MultiShapeBorder;", "mBorder", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "mPath", "Z", "canClick", "()I", "shadowSize", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MultiShapeHelper {

    /* renamed from: O000oŠO000o͗Š, reason: from kotlin metadata */
    public MultiShapeBorder mBorder;

    /* renamed from: O00ooťO00ooӂť, reason: from kotlin metadata */
    public RectF rectF;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: from kotlin metadata */
    public Path mPath;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: from kotlin metadata */
    public boolean canClick;

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public MultiShapeShadow mShadow;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public MultiShapeRadius mRadius;

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final View mView;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public MultiShapeBackground mBg;

    public MultiShapeHelper(View view) {
        this.mView = view;
    }

    /* renamed from: O000oŠO000o͗Š */
    public final void m12427O000oO000o() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), this.mView.getPaddingTop(), this.mView.getPaddingRight(), this.mView.getPaddingBottom());
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m12428O00ooO00oo(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        View view = this.mView;
        if (view == null) {
            return;
        }
        m12436oOOoooOOoo(view);
        MultiShapeShadow multiShapeShadow = this.mShadow;
        Intrinsics.checkNotNull(multiShapeShadow);
        if (multiShapeShadow.m12446oOooooOooo()) {
            this.mView.setLayerType(1, null);
            Path path = this.mPath;
            Intrinsics.checkNotNull(path);
            MultiShapeShadow multiShapeShadow2 = this.mShadow;
            Intrinsics.checkNotNull(multiShapeShadow2);
            canvas.drawPath(path, multiShapeShadow2.getMPaint());
        }
        MultiShapeBackground multiShapeBackground = this.mBg;
        Intrinsics.checkNotNull(multiShapeBackground);
        RectF rectF = this.rectF;
        Intrinsics.checkNotNull(rectF);
        Path path2 = this.mPath;
        Intrinsics.checkNotNull(path2);
        multiShapeBackground.m12417oOOoooOOoo(canvas, rectF, path2);
        MultiShapeBorder multiShapeBorder = this.mBorder;
        Intrinsics.checkNotNull(multiShapeBorder);
        RectF rectF2 = this.rectF;
        Intrinsics.checkNotNull(rectF2);
        MultiShapeShadow multiShapeShadow3 = this.mShadow;
        Intrinsics.checkNotNull(multiShapeShadow3);
        boolean zM12446oOooooOooo = multiShapeShadow3.m12446oOooooOooo();
        MultiShapeRadius multiShapeRadius = this.mRadius;
        Intrinsics.checkNotNull(multiShapeRadius);
        multiShapeBorder.m12422oOooOoOooO(canvas, rectF2, zM12446oOooooOooo, multiShapeRadius.getRadiusArray());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final MultiShapeHelper m12429O0O0oO0O0o(int color) {
        MultiShapeBackground multiShapeBackground = this.mBg;
        if (multiShapeBackground != null) {
            Intrinsics.checkNotNull(multiShapeBackground);
            multiShapeBackground.m12410O000oO000o(color);
        }
        return this;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final MultiShapeHelper m12430O0OOoO0OOo(int... colorsId) {
        Intrinsics.checkNotNullParameter(colorsId, "colorsId");
        MultiShapeBackground multiShapeBackground = this.mBg;
        if (multiShapeBackground != null) {
            Intrinsics.checkNotNull(multiShapeBackground);
            multiShapeBackground.m12412O0O0oO0O0o(Arrays.copyOf(colorsId, colorsId.length));
        }
        return this;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final MultiShapeHelper m12431O0Oo0O0Oo0(int borderColor) {
        MultiShapeBorder multiShapeBorder = this.mBorder;
        if (multiShapeBorder != null) {
            Intrinsics.checkNotNull(multiShapeBorder);
            multiShapeBorder.m12423oOooooOooo(borderColor);
        }
        return this;
    }

    /* renamed from: O0OooūO0Oooېū */
    public final MultiShapeHelper m12432O0OooO0Ooo(float borderSize) {
        MultiShapeBorder multiShapeBorder = this.mBorder;
        if (multiShapeBorder != null) {
            Intrinsics.checkNotNull(multiShapeBorder);
            multiShapeBorder.m12421oOoOoOoO(borderSize);
        }
        return this;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final MultiShapeHelper m12433O0o00O0o00(float selectAlpha) {
        MultiShapeBackground multiShapeBackground = this.mBg;
        if (multiShapeBackground != null && selectAlpha > 0.0f && selectAlpha < 1.0f) {
            this.canClick = true;
            Intrinsics.checkNotNull(multiShapeBackground);
            multiShapeBackground.m12414O0Oo0O0Oo0(selectAlpha);
        }
        return this;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m12434O0o0OO0o0O(boolean selected) {
        if (this.mBg == null) {
            return;
        }
        View view = this.mView;
        Intrinsics.checkNotNull(view);
        if (view.isSelected() || selected) {
            MultiShapeBackground multiShapeBackground = this.mBg;
            Intrinsics.checkNotNull(multiShapeBackground);
            multiShapeBackground.m12413O0OOoO0OOo(true);
            this.mView.invalidate();
            return;
        }
        MultiShapeBackground multiShapeBackground2 = this.mBg;
        Intrinsics.checkNotNull(multiShapeBackground2);
        if (multiShapeBackground2.getIsSelect()) {
            MultiShapeBackground multiShapeBackground3 = this.mBg;
            Intrinsics.checkNotNull(multiShapeBackground3);
            multiShapeBackground3.m12413O0OOoO0OOo(false);
            this.mView.invalidate();
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final void m12435O0o0oO0o0o(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.mView == null) {
            return;
        }
        if (!this.canClick) {
            MultiShapeBackground multiShapeBackground = this.mBg;
            Intrinsics.checkNotNull(multiShapeBackground);
            if (!multiShapeBackground.m12419oOooOoOooO()) {
                return;
            }
        }
        int action = event.getAction();
        if (action == 0) {
            m12434O0o0OO0o0O(true);
            BaseLog.m12270oOooOoOooO("onTouchEvent", "onTouchEvent: ACTION_DOWN");
        } else {
            if (action == 1 || action == 3) {
                m12434O0o0OO0o0O(false);
                BaseLog.m12270oOooOoOooO("onTouchEvent", "onTouchEvent: ACTION_UP");
                return;
            }
            BaseLog.m12270oOooOoOooO("onTouchEvent", "onTouchEvent: default" + event.getAction());
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public final void m12436oOOoooOOoo(View view) {
        if (this.mPath == null) {
            this.mPath = new Path();
        }
        Path path = this.mPath;
        Intrinsics.checkNotNull(path);
        path.reset();
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.checkNotNull(rectF);
        MultiShapeShadow multiShapeShadow = this.mShadow;
        Intrinsics.checkNotNull(multiShapeShadow);
        float mShadowSize = multiShapeShadow.getMShadowSize();
        MultiShapeShadow multiShapeShadow2 = this.mShadow;
        Intrinsics.checkNotNull(multiShapeShadow2);
        float mShadowSize2 = multiShapeShadow2.getMShadowSize();
        int width = view.getWidth();
        MultiShapeShadow multiShapeShadow3 = this.mShadow;
        Intrinsics.checkNotNull(multiShapeShadow3);
        float mShadowSize3 = width - multiShapeShadow3.getMShadowSize();
        int height = view.getHeight();
        Intrinsics.checkNotNull(this.mShadow);
        rectF.set(mShadowSize, mShadowSize2, mShadowSize3, height - r4.getMShadowSize());
        Path path2 = this.mPath;
        Intrinsics.checkNotNull(path2);
        RectF rectF2 = this.rectF;
        Intrinsics.checkNotNull(rectF2);
        MultiShapeRadius multiShapeRadius = this.mRadius;
        Intrinsics.checkNotNull(multiShapeRadius);
        path2.addRoundRect(rectF2, multiShapeRadius.getRadiusArray(), Path.Direction.CW);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m12437oOoOoOoO() {
        View view = this.mView;
        if (view != null) {
            view.invalidate();
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public final int m12438oOooOoOooO() {
        MultiShapeShadow multiShapeShadow = this.mShadow;
        if (multiShapeShadow == null) {
            return 0;
        }
        Intrinsics.checkNotNull(multiShapeShadow);
        return multiShapeShadow.getMShadowSize();
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final void m12439oOooooOooo(Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.DesertShapeText);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mBg = new MultiShapeBackground(typedArrayObtainStyledAttributes);
        this.mRadius = new MultiShapeRadius(typedArrayObtainStyledAttributes);
        this.mShadow = new MultiShapeShadow(typedArrayObtainStyledAttributes);
        this.mBorder = new MultiShapeBorder(typedArrayObtainStyledAttributes);
        this.canClick = typedArrayObtainStyledAttributes.getBoolean(R$styleable.DesertShapeText_view_Click, false);
        m12433O0o00O0o00(typedArrayObtainStyledAttributes.getFloat(R$styleable.DesertShapeText_view_Click_Alpha, 0.0f));
        typedArrayObtainStyledAttributes.recycle();
        m12427O000oO000o();
    }
}
