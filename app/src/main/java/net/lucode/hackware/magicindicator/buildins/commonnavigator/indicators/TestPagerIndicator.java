package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import java.util.List;
import p098Oo00OOo00O.oOooOoOooO;
import p105Oo00Oo00.oOoOoOoO;

/* loaded from: classes8.dex */
public class TestPagerIndicator extends View implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f15986O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f15987O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public RectF f15988O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public RectF f15989O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public List f15990O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Paint f15991oOOoooOOoo;

    public TestPagerIndicator(Context context) {
        super(context);
        this.f15988O0O0oO0O0o = new RectF();
        this.f15989O0OOoO0OOo = new RectF();
        m15855oOooooOooo(context);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    private void m15855oOooooOooo(Context context) {
        Paint paint = new Paint(1);
        this.f15991oOOoooOOoo = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f15986O000oO000o = SupportMenu.CATEGORY_MASK;
        this.f15987O00ooO00oo = -16711936;
    }

    public int getInnerRectColor() {
        return this.f15987O00ooO00oo;
    }

    public int getOutRectColor() {
        return this.f15986O000oO000o;
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo2213oOooOoOooO(List list) {
        this.f15990O0Oo0O0Oo0 = list;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f15991oOOoooOOoo.setColor(this.f15986O000oO000o);
        canvas.drawRect(this.f15988O0O0oO0O0o, this.f15991oOOoooOOoo);
        this.f15991oOOoooOOoo.setColor(this.f15987O00ooO00oo);
        canvas.drawRect(this.f15989O0OOoO0OOo, this.f15991oOOoooOOoo);
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f15990O0Oo0O0Oo0;
        if (list == null || list.isEmpty()) {
            return;
        }
        oOooOoOooO ooooooooooM4007oOooOoOooO = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f15990O0Oo0O0Oo0, i);
        oOooOoOooO ooooooooooM4007oOooOoOooO2 = p159OooOOooO.oOooOoOooO.m4007oOooOoOooO(this.f15990O0Oo0O0Oo0, i + 1);
        RectF rectF = this.f15988O0O0oO0O0o;
        rectF.left = ooooooooooM4007oOooOoOooO.f2709oOooOoOooO + ((ooooooooooM4007oOooOoOooO2.f2709oOooOoOooO - r1) * f);
        rectF.top = ooooooooooM4007oOooOoOooO.f2710oOooooOooo + ((ooooooooooM4007oOooOoOooO2.f2710oOooooOooo - r1) * f);
        rectF.right = ooooooooooM4007oOooOoOooO.f2708oOoOoOoO + ((ooooooooooM4007oOooOoOooO2.f2708oOoOoOoO - r1) * f);
        rectF.bottom = ooooooooooM4007oOooOoOooO.f2707oOOoooOOoo + ((ooooooooooM4007oOooOoOooO2.f2707oOOoooOOoo - r1) * f);
        RectF rectF2 = this.f15989O0OOoO0OOo;
        rectF2.left = ooooooooooM4007oOooOoOooO.f2703O000oO000o + ((ooooooooooM4007oOooOoOooO2.f2703O000oO000o - r1) * f);
        rectF2.top = ooooooooooM4007oOooOoOooO.f2704O00ooO00oo + ((ooooooooooM4007oOooOoOooO2.f2704O00ooO00oo - r1) * f);
        rectF2.right = ooooooooooM4007oOooOoOooO.f2705O0O0oO0O0o + ((ooooooooooM4007oOooOoOooO2.f2705O0O0oO0O0o - r1) * f);
        rectF2.bottom = ooooooooooM4007oOooOoOooO.f2706O0OOoO0OOo + ((ooooooooooM4007oOooOoOooO2.f2706O0OOoO0OOo - r7) * f);
        invalidate();
    }

    @Override // p105Oo00Oo00.oOoOoOoO
    public void onPageSelected(int i) {
    }

    public void setInnerRectColor(int i) {
        this.f15987O00ooO00oo = i;
    }

    public void setOutRectColor(int i) {
        this.f15986O000oO000o = i;
    }
}
