package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import p105Oo00Oo00.InterfaceC1157oOooooOooo;
import p178o000o000.AbstractC6157oOooooOooo;

/* loaded from: classes8.dex */
public class ClipPagerTitleView extends View implements InterfaceC1157oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f16013O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f16014O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f16015O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f16016O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Paint f16017O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Rect f16018O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String f16019oOOoooOOoo;

    public ClipPagerTitleView(Context context) {
        super(context);
        this.f16018O0OooO0Ooo = new Rect();
        m15858O000oO000o(context);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m15858O000oO000o(Context context) {
        int iM16083oOooOoOooO = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 16.0d);
        Paint paint = new Paint(1);
        this.f16017O0Oo0O0Oo0 = paint;
        paint.setTextSize(iM16083oOooOoOooO);
        int iM16083oOooOoOooO2 = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 10.0d);
        setPadding(iM16083oOooOoOooO2, 0, iM16083oOooOoOooO2, 0);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m15859O00ooO00oo(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 0 ? size : this.f16018O0OooO0Ooo.height() + getPaddingTop() + getPaddingBottom() : Math.min(this.f16018O0OooO0Ooo.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m15860O0O0oO0O0o() {
        Paint paint = this.f16017O0Oo0O0Oo0;
        String str = this.f16019oOOoooOOoo;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f16018O0OooO0Ooo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m15861O0OOoO0OOo(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 0 ? size : this.f16018O0OooO0Ooo.width() + getPaddingLeft() + getPaddingRight() : Math.min(this.f16018O0OooO0Ooo.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    public int getClipColor() {
        return this.f16014O00ooO00oo;
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f16017O0Oo0O0Oo0.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f16018O0OooO0Ooo.width() / 2);
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f16018O0OooO0Ooo.width() / 2);
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f16017O0Oo0O0Oo0.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f16019oOOoooOOoo;
    }

    public int getTextColor() {
        return this.f16013O000oO000o;
    }

    public float getTextSize() {
        return this.f16017O0Oo0O0Oo0.getTextSize();
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public void mo2209oOOoooOOoo(int i, int i2, float f, boolean z) {
        this.f16015O0O0oO0O0o = !z;
        this.f16016O0OOoO0OOo = 1.0f - f;
        invalidate();
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2210oOoOoOoO(int i, int i2) {
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public void mo2211oOooOoOooO(int i, int i2, float f, boolean z) {
        this.f16015O0O0oO0O0o = z;
        this.f16016O0OOoO0OOo = f;
        invalidate();
    }

    @Override // p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo2212oOooooOooo(int i, int i2) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = (getWidth() - this.f16018O0OooO0Ooo.width()) / 2;
        Paint.FontMetrics fontMetrics = this.f16017O0Oo0O0Oo0.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f16017O0Oo0O0Oo0.setColor(this.f16013O000oO000o);
        float f = width;
        float f2 = height;
        canvas.drawText(this.f16019oOOoooOOoo, f, f2, this.f16017O0Oo0O0Oo0);
        canvas.save();
        if (this.f16015O0O0oO0O0o) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f16016O0OOoO0OOo, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f16016O0OOoO0OOo), 0.0f, getWidth(), getHeight());
        }
        this.f16017O0Oo0O0Oo0.setColor(this.f16014O00ooO00oo);
        canvas.drawText(this.f16019oOOoooOOoo, f, f2, this.f16017O0Oo0O0Oo0);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        m15860O0O0oO0O0o();
        setMeasuredDimension(m15861O0OOoO0OOo(i), m15859O00ooO00oo(i2));
    }

    public void setClipColor(int i) {
        this.f16014O00ooO00oo = i;
        invalidate();
    }

    public void setText(String str) {
        this.f16019oOOoooOOoo = str;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.f16013O000oO000o = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f16017O0Oo0O0Oo0.setTextSize(f);
        requestLayout();
    }
}
