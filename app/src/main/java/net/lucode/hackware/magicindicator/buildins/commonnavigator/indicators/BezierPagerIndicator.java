package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.List;
import p105Oo00Oo00.oOoOoOoO;
import p178o000o000.AbstractC6157oOooooOooo;
import p178o000o000.oOooOoOooO;

/* loaded from: classes8.dex */
public class BezierPagerIndicator extends View implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float f15961O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f15962O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f15963O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f15964O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float f15965O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f15966O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float f15967O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public Paint f15968O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public Path f15969O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public List f15970O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public Interpolator f15971O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public Interpolator f15972O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List f15973oOOoooOOoo;

    public BezierPagerIndicator(Context context) {
        super(context);
        this.f15969O0o0oO0o0o = new Path();
        this.f15971O0oOOO0oOO = new AccelerateInterpolator();
        this.f15972O0oOoO0oOo = new DecelerateInterpolator();
        m15852oOoOoOoO(context);
    }

    public float getMaxCircleRadius() {
        return this.f15966O0OooO0Ooo;
    }

    public float getMinCircleRadius() {
        return this.f15967O0o00O0o00;
    }

    public float getYOffset() {
        return this.f15965O0Oo0O0Oo0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m15852oOoOoOoO(Context context) {
        Paint paint = new Paint(1);
        this.f15968O0o0OO0o0O = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f15966O0OooO0Ooo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 3.5d);
        this.f15967O0o00O0o00 = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 2.0d);
        this.f15965O0Oo0O0Oo0 = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 1.5d);
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo2213oOooOoOooO(List list) {
        this.f15973oOOoooOOoo = list;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m15853oOooooOooo(Canvas canvas) {
        this.f15969O0o0oO0o0o.reset();
        float height = (getHeight() - this.f15965O0Oo0O0Oo0) - this.f15966O0OooO0Ooo;
        this.f15969O0o0oO0o0o.moveTo(this.f15964O0OOoO0OOo, height);
        this.f15969O0o0oO0o0o.lineTo(this.f15964O0OOoO0OOo, height - this.f15963O0O0oO0O0o);
        Path path = this.f15969O0o0oO0o0o;
        float f = this.f15964O0OOoO0OOo;
        float f2 = this.f15962O00ooO00oo;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.f15961O000oO000o);
        this.f15969O0o0oO0o0o.lineTo(this.f15962O00ooO00oo, this.f15961O000oO000o + height);
        Path path2 = this.f15969O0o0oO0o0o;
        float f3 = this.f15964O0OOoO0OOo;
        path2.quadTo(((this.f15962O00ooO00oo - f3) / 2.0f) + f3, height, f3, this.f15963O0O0oO0O0o + height);
        this.f15969O0o0oO0o0o.close();
        canvas.drawPath(this.f15969O0o0oO0o0o, this.f15968O0o0OO0o0O);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f15962O00ooO00oo, (getHeight() - this.f15965O0Oo0O0Oo0) - this.f15966O0OooO0Ooo, this.f15961O000oO000o, this.f15968O0o0OO0o0O);
        canvas.drawCircle(this.f15964O0OOoO0OOo, (getHeight() - this.f15965O0Oo0O0Oo0) - this.f15966O0OooO0Ooo, this.f15963O0O0oO0O0o, this.f15968O0o0OO0o0O);
        m15853oOooooOooo(canvas);
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f15973oOOoooOOoo;
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = this.f15970O0oO0O0oO0;
        if (list2 != null && list2.size() > 0) {
            this.f15968O0o0OO0o0O.setColor(oOooOoOooO.m16082oOooOoOooO(f, ((Integer) this.f15970O0oO0O0oO0.get(Math.abs(i) % this.f15970O0oO0O0oO0.size())).intValue(), ((Integer) this.f15970O0oO0O0oO0.get(Math.abs(i + 1) % this.f15970O0oO0O0oO0.size())).intValue()));
        }
        p098Oo00OOo00O.oOooOoOooO ooooooooooM4007oOooOoOooO = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f15973oOOoooOOoo, i);
        p098Oo00OOo00O.oOooOoOooO ooooooooooM4007oOooOoOooO2 = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f15973oOOoooOOoo, i + 1);
        int i3 = ooooooooooM4007oOooOoOooO.f2709oOooOoOooO;
        float f2 = i3 + ((ooooooooooM4007oOooOoOooO.f2708oOoOoOoO - i3) / 2);
        int i4 = ooooooooooM4007oOooOoOooO2.f2709oOooOoOooO;
        float f3 = (i4 + ((ooooooooooM4007oOooOoOooO2.f2708oOoOoOoO - i4) / 2)) - f2;
        this.f15962O00ooO00oo = (this.f15971O0oOOO0oOO.getInterpolation(f) * f3) + f2;
        this.f15964O0OOoO0OOo = f2 + (f3 * this.f15972O0oOoO0oOo.getInterpolation(f));
        float f4 = this.f15966O0OooO0Ooo;
        this.f15961O000oO000o = f4 + ((this.f15967O0o00O0o00 - f4) * this.f15972O0oOoO0oOo.getInterpolation(f));
        float f5 = this.f15967O0o00O0o00;
        this.f15963O0O0oO0O0o = f5 + ((this.f15966O0OooO0Ooo - f5) * this.f15971O0oOOO0oOO.getInterpolation(f));
        invalidate();
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.f15970O0oO0O0oO0 = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f15972O0oOoO0oOo = interpolator;
        if (interpolator == null) {
            this.f15972O0oOoO0oOo = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f) {
        this.f15966O0OooO0Ooo = f;
    }

    public void setMinCircleRadius(float f) {
        this.f15967O0o00O0o00 = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f15971O0oOOO0oOO = interpolator;
        if (interpolator == null) {
            this.f15971O0oOOO0oOO = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f) {
        this.f15965O0Oo0O0Oo0 = f;
    }
}
