package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;
import java.util.List;
import p105Oo00Oo00.oOoOoOoO;
import p178o000o000.AbstractC6157oOooooOooo;
import p178o000o000.oOooOoOooO;

/* loaded from: classes8.dex */
public class LinePagerIndicator extends View implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Interpolator f15974O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Interpolator f15975O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f15976O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public float f15977O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public float f15978O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f15979O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float f15980O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public Paint f15981O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public List f15982O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public List f15983O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public RectF f15984O0oOOO0oOO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f15985oOOoooOOoo;

    public LinePagerIndicator(Context context) {
        super(context);
        this.f15974O000oO000o = new LinearInterpolator();
        this.f15975O00ooO00oo = new LinearInterpolator();
        this.f15984O0oOOO0oOO = new RectF();
        m15854oOooooOooo(context);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    private void m15854oOooooOooo(Context context) {
        Paint paint = new Paint(1);
        this.f15981O0o0OO0o0O = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f15977O0OOoO0OOo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 3.0d);
        this.f15979O0OooO0Ooo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.f15983O0oO0O0oO0;
    }

    public Interpolator getEndInterpolator() {
        return this.f15975O00ooO00oo;
    }

    public float getLineHeight() {
        return this.f15977O0OOoO0OOo;
    }

    public float getLineWidth() {
        return this.f15979O0OooO0Ooo;
    }

    public int getMode() {
        return this.f15985oOOoooOOoo;
    }

    public Paint getPaint() {
        return this.f15981O0o0OO0o0O;
    }

    public float getRoundRadius() {
        return this.f15980O0o00O0o00;
    }

    public Interpolator getStartInterpolator() {
        return this.f15974O000oO000o;
    }

    public float getXOffset() {
        return this.f15978O0Oo0O0Oo0;
    }

    public float getYOffset() {
        return this.f15976O0O0oO0O0o;
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo2213oOooOoOooO(List list) {
        this.f15982O0o0oO0o0o = list;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f15984O0oOOO0oOO;
        float f = this.f15980O0o00O0o00;
        canvas.drawRoundRect(rectF, f, f, this.f15981O0o0OO0o0O);
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrolled(int i, float f, int i2) {
        float fM2135oOooooOooo;
        float fM2135oOooooOooo2;
        float fM2135oOooooOooo3;
        float f2;
        float f3;
        int i3;
        List list = this.f15982O0o0oO0o0o;
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = this.f15983O0oO0O0oO0;
        if (list2 != null && list2.size() > 0) {
            this.f15981O0o0OO0o0O.setColor(oOooOoOooO.m16082oOooOoOooO(f, ((Integer) this.f15983O0oO0O0oO0.get(Math.abs(i) % this.f15983O0oO0O0oO0.size())).intValue(), ((Integer) this.f15983O0oO0O0oO0.get(Math.abs(i + 1) % this.f15983O0oO0O0oO0.size())).intValue()));
        }
        p098Oo00OOo00O.oOooOoOooO ooooooooooM4007oOooOoOooO = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f15982O0o0oO0o0o, i);
        p098Oo00OOo00O.oOooOoOooO ooooooooooM4007oOooOoOooO2 = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f15982O0o0oO0o0o, i + 1);
        int i4 = this.f15985oOOoooOOoo;
        if (i4 == 0) {
            float f4 = ooooooooooM4007oOooOoOooO.f2709oOooOoOooO;
            f3 = this.f15978O0Oo0O0Oo0;
            fM2135oOooooOooo = f4 + f3;
            f2 = ooooooooooM4007oOooOoOooO2.f2709oOooOoOooO + f3;
            fM2135oOooooOooo2 = ooooooooooM4007oOooOoOooO.f2708oOoOoOoO - f3;
            i3 = ooooooooooM4007oOooOoOooO2.f2708oOoOoOoO;
        } else {
            if (i4 != 1) {
                fM2135oOooooOooo = ooooooooooM4007oOooOoOooO.f2709oOooOoOooO + ((ooooooooooM4007oOooOoOooO.m2135oOooooOooo() - this.f15979O0OooO0Ooo) / 2.0f);
                float fM2135oOooooOooo4 = ooooooooooM4007oOooOoOooO2.f2709oOooOoOooO + ((ooooooooooM4007oOooOoOooO2.m2135oOooooOooo() - this.f15979O0OooO0Ooo) / 2.0f);
                fM2135oOooooOooo2 = ((ooooooooooM4007oOooOoOooO.m2135oOooooOooo() + this.f15979O0OooO0Ooo) / 2.0f) + ooooooooooM4007oOooOoOooO.f2709oOooOoOooO;
                fM2135oOooooOooo3 = ((ooooooooooM4007oOooOoOooO2.m2135oOooooOooo() + this.f15979O0OooO0Ooo) / 2.0f) + ooooooooooM4007oOooOoOooO2.f2709oOooOoOooO;
                f2 = fM2135oOooooOooo4;
                this.f15984O0oOOO0oOO.left = fM2135oOooooOooo + ((f2 - fM2135oOooooOooo) * this.f15974O000oO000o.getInterpolation(f));
                this.f15984O0oOOO0oOO.right = fM2135oOooooOooo2 + ((fM2135oOooooOooo3 - fM2135oOooooOooo2) * this.f15975O00ooO00oo.getInterpolation(f));
                this.f15984O0oOOO0oOO.top = (getHeight() - this.f15977O0OOoO0OOo) - this.f15976O0O0oO0O0o;
                this.f15984O0oOOO0oOO.bottom = getHeight() - this.f15976O0O0oO0O0o;
                invalidate();
            }
            float f5 = ooooooooooM4007oOooOoOooO.f2703O000oO000o;
            f3 = this.f15978O0Oo0O0Oo0;
            fM2135oOooooOooo = f5 + f3;
            f2 = ooooooooooM4007oOooOoOooO2.f2703O000oO000o + f3;
            fM2135oOooooOooo2 = ooooooooooM4007oOooOoOooO.f2705O0O0oO0O0o - f3;
            i3 = ooooooooooM4007oOooOoOooO2.f2705O0O0oO0O0o;
        }
        fM2135oOooooOooo3 = i3 - f3;
        this.f15984O0oOOO0oOO.left = fM2135oOooooOooo + ((f2 - fM2135oOooooOooo) * this.f15974O000oO000o.getInterpolation(f));
        this.f15984O0oOOO0oOO.right = fM2135oOooooOooo2 + ((fM2135oOooooOooo3 - fM2135oOooooOooo2) * this.f15975O00ooO00oo.getInterpolation(f));
        this.f15984O0oOOO0oOO.top = (getHeight() - this.f15977O0OOoO0OOo) - this.f15976O0O0oO0O0o;
        this.f15984O0oOOO0oOO.bottom = getHeight() - this.f15976O0O0oO0O0o;
        invalidate();
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.f15983O0oO0O0oO0 = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f15975O00ooO00oo = interpolator;
        if (interpolator == null) {
            this.f15975O00ooO00oo = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f) {
        this.f15977O0OOoO0OOo = f;
    }

    public void setLineWidth(float f) {
        this.f15979O0OooO0Ooo = f;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f15985oOOoooOOoo = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public void setRoundRadius(float f) {
        this.f15980O0o00O0o00 = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f15974O000oO000o = interpolator;
        if (interpolator == null) {
            this.f15974O000oO000o = new LinearInterpolator();
        }
    }

    public void setXOffset(float f) {
        this.f15978O0Oo0O0Oo0 = f;
    }

    public void setYOffset(float f) {
        this.f15976O0O0oO0O0o = f;
    }
}
