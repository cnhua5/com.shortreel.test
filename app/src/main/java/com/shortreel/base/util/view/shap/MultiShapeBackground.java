package com.shortreel.base.util.view.shap;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.shortreel.drama.R$styleable;
import com.shortreel.drama.work.CoreApplication;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\f2\n\u0010\u0017\u001a\u00020\u0016\"\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\f2\n\u0010\u001a\u001a\u00020\u0016\"\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0015J\u0019\u0010\u001d\u001a\u00020\f2\n\u0010\u0017\u001a\u00020\u0016\"\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0019J\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J%\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\"H\u0002¢\u0006\u0004\b%\u0010&R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010(R\u0016\u0010,\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100R\"\u00105\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00102\u001a\u0004\b*\u0010\u0011\"\u0004\b3\u00104R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00106¨\u00067"}, d2 = {"Lcom/shortreel/base/util/view/shap/MultiShapeBackground;", "", "Landroid/content/res/TypedArray;", "typedArray", "<init>", "(Landroid/content/res/TypedArray;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Path;", "mPath", "", "oOOooşoOOooವş", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Path;)V", "", "oOooOęoOooOၑę", "()Z", "", "color", "O000oŠO000o͗Š", "(I)V", "", "colors", "O00ooťO00ooӂť", "([I)V", "colorsId", "O0O0oŦO0O0oࢼŦ", "O0OooūO0Oooېū", "O0o00ŬO0o00̹Ŭ", "", "selectAlpha", "O0Oo0ũO0Oo0ಒũ", "(F)V", "", "colorList", "Landroid/graphics/Shader;", "oOoooĚoOoooюĚ", "(Landroid/graphics/RectF;Ljava/util/List;)Landroid/graphics/Shader;", "", "Ljava/util/List;", "colorSelectList", "oOoOŞoOoO๓Ş", "I", "orientation", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "getBgPaint", "()Landroid/graphics/Paint;", "bgPaint", "Z", "O0OOoŨO0OOoચŨ", "(Z)V", "isSelect", "F", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MultiShapeBackground {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public boolean isSelect;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public float selectAlpha;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final Paint bgPaint;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public int orientation;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final List colorList;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final List colorSelectList;

    public MultiShapeBackground(TypedArray typedArray) {
        Paint paint = new Paint();
        this.bgPaint = paint;
        this.selectAlpha = 0.7f;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.colorList = new ArrayList();
        this.colorSelectList = new ArrayList();
        Intrinsics.checkNotNull(typedArray);
        int color = typedArray.getColor(R$styleable.DesertShapeText_view_bg, 0);
        int color2 = typedArray.getColor(R$styleable.DesertShapeText_view_start_bg, 0);
        int color3 = typedArray.getColor(R$styleable.DesertShapeText_view_end_bg, 0);
        int color4 = typedArray.getColor(R$styleable.DesertShapeText_view_select_bg, 0);
        int color5 = typedArray.getColor(R$styleable.DesertShapeText_view_select_start_bg, 0);
        int color6 = typedArray.getColor(R$styleable.DesertShapeText_view_select_end_bg, 0);
        this.orientation = typedArray.getInt(R$styleable.DesertShapeText_view_bg_orientation, this.orientation);
        if (color != 0) {
            m12410O000oO000o(color);
        } else if (color2 != 0 || color3 != 0) {
            m12411O00ooO00oo(color2, color3);
        }
        if (color4 != 0) {
            m12415O0OooO0Ooo(color4);
        } else {
            if (color5 == 0 && color6 == 0) {
                return;
            }
            m12416O0o00O0o00(color5, color6);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m12410O000oO000o(int color) {
        this.colorList.clear();
        this.colorList.add(Integer.valueOf(color));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m12411O00ooO00oo(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.colorList.clear();
        for (int i : colors) {
            this.colorList.add(Integer.valueOf(i));
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m12412O0O0oO0O0o(int... colorsId) {
        Intrinsics.checkNotNullParameter(colorsId, "colorsId");
        this.colorList.clear();
        for (int i : colorsId) {
            this.colorList.add(Integer.valueOf(CoreApplication.get().getResources().getColor(i)));
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m12413O0OOoO0OOo(boolean z) {
        this.isSelect = z;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m12414O0Oo0O0Oo0(float selectAlpha) {
        this.selectAlpha = selectAlpha;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m12415O0OooO0Ooo(int color) {
        this.colorSelectList.clear();
        this.colorSelectList.add(Integer.valueOf(color));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m12416O0o00O0o00(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.colorSelectList.clear();
        for (int i : colors) {
            this.colorSelectList.add(Integer.valueOf(i));
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m12417oOOoooOOoo(Canvas canvas, RectF rectF, Path mPath) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Intrinsics.checkNotNullParameter(mPath, "mPath");
        if (this.colorList.isEmpty()) {
            return;
        }
        if (!this.isSelect) {
            this.bgPaint.setAlpha(255);
            if (this.colorList.size() > 1) {
                this.bgPaint.setShader(m12420oOooooOooo(rectF, this.colorList));
            } else {
                this.bgPaint.setShader(null);
                this.bgPaint.setColor(((Number) this.colorList.get(0)).intValue());
            }
        } else if (this.colorSelectList.isEmpty()) {
            this.bgPaint.setAlpha((int) (255 * this.selectAlpha));
        } else if (this.colorSelectList.size() > 1) {
            this.bgPaint.setShader(m12420oOooooOooo(rectF, this.colorSelectList));
        } else {
            this.bgPaint.setShader(null);
            this.bgPaint.setColor(((Number) this.colorSelectList.get(0)).intValue());
        }
        canvas.drawPath(mPath, this.bgPaint);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m12419oOooOoOooO() {
        return !this.colorSelectList.isEmpty();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Shader m12420oOooooOooo(RectF rectF, List colorList) {
        int[] iArr = new int[colorList.size()];
        int size = colorList.size();
        for (int i = 0; i < size; i++) {
            iArr[i] = ((Number) colorList.get(i)).intValue();
        }
        int i2 = this.orientation;
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? new LinearGradient(0.0f, rectF.height(), rectF.width(), rectF.height(), iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, rectF.height(), rectF.width(), 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, rectF.width(), rectF.height(), iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(rectF.width(), 0.0f, rectF.width(), rectF.height(), iArr, (float[]) null, Shader.TileMode.CLAMP);
    }
}
