package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p098Oo00OOo00O.oOooOoOooO;
import p105Oo00Oo00.oOoOoOoO;
import p178o000o000.AbstractC6157oOooooOooo;

/* loaded from: classes8.dex */
public class WrapPagerIndicator extends View implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f16003O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f16004O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f16005O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Interpolator f16006O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Interpolator f16007O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public List f16008O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Paint f16009O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public RectF f16010O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f16011O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f16012oOOoooOOoo;

    public WrapPagerIndicator(Context context) {
        super(context);
        this.f16006O0OOoO0OOo = new LinearInterpolator();
        this.f16007O0Oo0O0Oo0 = new LinearInterpolator();
        this.f16010O0o0OO0o0O = new RectF();
        m15857oOooooOooo(context);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    private void m15857oOooooOooo(Context context) {
        Paint paint = new Paint(1);
        this.f16009O0o00O0o00 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f16012oOOoooOOoo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 6.0d);
        this.f16003O000oO000o = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 10.0d);
    }

    public Interpolator getEndInterpolator() {
        return this.f16007O0Oo0O0Oo0;
    }

    public int getFillColor() {
        return this.f16004O00ooO00oo;
    }

    public int getHorizontalPadding() {
        return this.f16003O000oO000o;
    }

    public Paint getPaint() {
        return this.f16009O0o00O0o00;
    }

    public float getRoundRadius() {
        return this.f16005O0O0oO0O0o;
    }

    public Interpolator getStartInterpolator() {
        return this.f16006O0OOoO0OOo;
    }

    public int getVerticalPadding() {
        return this.f16012oOOoooOOoo;
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo2213oOooOoOooO(List list) {
        this.f16008O0OooO0Ooo = list;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f16009O0o00O0o00.setColor(this.f16004O00ooO00oo);
        RectF rectF = this.f16010O0o0OO0o0O;
        float f = this.f16005O0O0oO0O0o;
        canvas.drawRoundRect(rectF, f, f, this.f16009O0o00O0o00);
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f16008O0OooO0Ooo;
        if (list == null || list.isEmpty()) {
            return;
        }
        oOooOoOooO ooooooooooM4007oOooOoOooO = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f16008O0OooO0Ooo, i);
        oOooOoOooO ooooooooooM4007oOooOoOooO2 = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f16008O0OooO0Ooo, i + 1);
        RectF rectF = this.f16010O0o0OO0o0O;
        int i3 = ooooooooooM4007oOooOoOooO.f2703O000oO000o;
        rectF.left = (i3 - this.f16003O000oO000o) + ((ooooooooooM4007oOooOoOooO2.f2703O000oO000o - i3) * this.f16007O0Oo0O0Oo0.getInterpolation(f));
        RectF rectF2 = this.f16010O0o0OO0o0O;
        rectF2.top = ooooooooooM4007oOooOoOooO.f2704O00ooO00oo - this.f16012oOOoooOOoo;
        int i4 = ooooooooooM4007oOooOoOooO.f2705O0O0oO0O0o;
        rectF2.right = this.f16003O000oO000o + i4 + ((ooooooooooM4007oOooOoOooO2.f2705O0O0oO0O0o - i4) * this.f16006O0OOoO0OOo.getInterpolation(f));
        RectF rectF3 = this.f16010O0o0OO0o0O;
        rectF3.bottom = ooooooooooM4007oOooOoOooO.f2706O0OOoO0OOo + this.f16012oOOoooOOoo;
        if (!this.f16011O0o0oO0o0o) {
            this.f16005O0O0oO0O0o = rectF3.height() / 2.0f;
        }
        invalidate();
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageSelected(int i) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f16007O0Oo0O0Oo0 = interpolator;
        if (interpolator == null) {
            this.f16007O0Oo0O0Oo0 = new LinearInterpolator();
        }
    }

    public void setFillColor(int i) {
        this.f16004O00ooO00oo = i;
    }

    public void setHorizontalPadding(int i) {
        this.f16003O000oO000o = i;
    }

    public void setRoundRadius(float f) {
        this.f16005O0O0oO0O0o = f;
        this.f16011O0o0oO0o0o = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f16006O0OOoO0OOo = interpolator;
        if (interpolator == null) {
            this.f16006O0OOoO0OOo = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i) {
        this.f16012oOOoooOOoo = i;
    }
}
