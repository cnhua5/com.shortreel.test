package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p098Oo00OOo00O.oOooOoOooO;
import p105Oo00Oo00.oOoOoOoO;
import p178o000o000.AbstractC6157oOooooOooo;

/* loaded from: classes8.dex */
public class TriangularPagerIndicator extends View implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Paint f15992O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f15993O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f15994O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f15995O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f15996O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f15997O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float f15998O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public Path f15999O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public Interpolator f16000O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public float f16001O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List f16002oOOoooOOoo;

    public TriangularPagerIndicator(Context context) {
        super(context);
        this.f15999O0o0OO0o0O = new Path();
        this.f16000O0o0oO0o0o = new LinearInterpolator();
        m15856oOooooOooo(context);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    private void m15856oOooooOooo(Context context) {
        Paint paint = new Paint(1);
        this.f15992O000oO000o = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f15993O00ooO00oo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 3.0d);
        this.f15996O0Oo0O0Oo0 = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 14.0d);
        this.f15995O0OOoO0OOo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 8.0d);
    }

    public int getLineColor() {
        return this.f15994O0O0oO0O0o;
    }

    public int getLineHeight() {
        return this.f15993O00ooO00oo;
    }

    public Interpolator getStartInterpolator() {
        return this.f16000O0o0oO0o0o;
    }

    public int getTriangleHeight() {
        return this.f15995O0OOoO0OOo;
    }

    public int getTriangleWidth() {
        return this.f15996O0Oo0O0Oo0;
    }

    public float getYOffset() {
        return this.f15998O0o00O0o00;
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo2213oOooOoOooO(List list) {
        this.f16002oOOoooOOoo = list;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        this.f15992O000oO000o.setColor(this.f15994O0O0oO0O0o);
        if (this.f15997O0OooO0Ooo) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, (getHeight() - this.f15998O0o00O0o00) - this.f15995O0OOoO0OOo, getWidth(), ((getHeight() - this.f15998O0o00O0o00) - this.f15995O0OOoO0OOo) + this.f15993O00ooO00oo, this.f15992O000oO000o);
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, (getHeight() - this.f15993O00ooO00oo) - this.f15998O0o00O0o00, getWidth(), getHeight() - this.f15998O0o00O0o00, this.f15992O000oO000o);
        }
        this.f15999O0o0OO0o0O.reset();
        if (this.f15997O0OooO0Ooo) {
            this.f15999O0o0OO0o0O.moveTo(this.f16001O0oO0O0oO0 - (this.f15996O0Oo0O0Oo0 / 2), (getHeight() - this.f15998O0o00O0o00) - this.f15995O0OOoO0OOo);
            this.f15999O0o0OO0o0O.lineTo(this.f16001O0oO0O0oO0, getHeight() - this.f15998O0o00O0o00);
            this.f15999O0o0OO0o0O.lineTo(this.f16001O0oO0O0oO0 + (this.f15996O0Oo0O0Oo0 / 2), (getHeight() - this.f15998O0o00O0o00) - this.f15995O0OOoO0OOo);
        } else {
            this.f15999O0o0OO0o0O.moveTo(this.f16001O0oO0O0oO0 - (this.f15996O0Oo0O0Oo0 / 2), getHeight() - this.f15998O0o00O0o00);
            this.f15999O0o0OO0o0O.lineTo(this.f16001O0oO0O0oO0, (getHeight() - this.f15995O0OOoO0OOo) - this.f15998O0o00O0o00);
            this.f15999O0o0OO0o0O.lineTo(this.f16001O0oO0O0oO0 + (this.f15996O0Oo0O0Oo0 / 2), getHeight() - this.f15998O0o00O0o00);
        }
        this.f15999O0o0OO0o0O.close();
        canvas2.drawPath(this.f15999O0o0OO0o0O, this.f15992O000oO000o);
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f16002oOOoooOOoo;
        if (list == null || list.isEmpty()) {
            return;
        }
        oOooOoOooO ooooooooooM4007oOooOoOooO = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f16002oOOoooOOoo, i);
        oOooOoOooO ooooooooooM4007oOooOoOooO2 = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f16002oOOoooOOoo, i + 1);
        int i3 = ooooooooooM4007oOooOoOooO.f2709oOooOoOooO;
        float f2 = i3 + ((ooooooooooM4007oOooOoOooO.f2708oOoOoOoO - i3) / 2);
        int i4 = ooooooooooM4007oOooOoOooO2.f2709oOooOoOooO;
        this.f16001O0oO0O0oO0 = f2 + (((i4 + ((ooooooooooM4007oOooOoOooO2.f2708oOoOoOoO - i4) / 2)) - f2) * this.f16000O0o0oO0o0o.getInterpolation(f));
        invalidate();
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageSelected(int i) {
    }

    public void setLineColor(int i) {
        this.f15994O0O0oO0O0o = i;
    }

    public void setLineHeight(int i) {
        this.f15993O00ooO00oo = i;
    }

    public void setReverse(boolean z) {
        this.f15997O0OooO0Ooo = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f16000O0o0oO0o0o = interpolator;
        if (interpolator == null) {
            this.f16000O0o0oO0o0o = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i) {
        this.f15995O0OOoO0OOo = i;
    }

    public void setTriangleWidth(int i) {
        this.f15996O0Oo0O0Oo0 = i;
    }

    public void setYOffset(float f) {
        this.f15998O0o00O0o00 = f;
    }
}
