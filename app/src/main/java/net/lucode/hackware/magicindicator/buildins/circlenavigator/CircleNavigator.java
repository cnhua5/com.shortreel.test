package net.lucode.hackware.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import p178o000o000.AbstractC6157oOooooOooo;

/* loaded from: classes8.dex */
public class CircleNavigator extends View implements p168OoooOooo.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f15927O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f15928O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f15929O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f15930O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f15931O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Interpolator f15932O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Paint f15933O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public List f15934O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public float f15935O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f15936O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public float f15937O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public float f15938O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f15939O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean f15940O0ooO0oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f15941oOOoooOOoo;

    /* renamed from: net.lucode.hackware.magicindicator.buildins.circlenavigator.CircleNavigator$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
    }

    public CircleNavigator(Context context) {
        super(context);
        this.f15932O0OooO0Ooo = new LinearInterpolator();
        this.f15933O0o00O0o00 = new Paint(1);
        this.f15934O0o0OO0o0O = new ArrayList();
        this.f15940O0ooO0oo = true;
        m15840oOoOoOoO(context);
    }

    @Override // p168OoooOooo.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š */
    public void mo4201O000oO000o() {
    }

    @Override // p168OoooOooo.oOooOoOooO
    /* renamed from: O00ooťO00ooӂť */
    public void mo4202O00ooO00oo() {
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m15837O0O0oO0O0o(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i2 = this.f15931O0Oo0O0Oo0;
            return (this.f15941oOOoooOOoo * i2 * 2) + ((i2 - 1) * this.f15929O0O0oO0O0o) + getPaddingLeft() + getPaddingRight() + (this.f15928O00ooO00oo * 2);
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m15838O0OOoO0OOo() {
        this.f15934O0o0OO0o0O.clear();
        if (this.f15931O0Oo0O0Oo0 > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.f15941oOOoooOOoo;
            int i2 = (i * 2) + this.f15929O0O0oO0O0o;
            int paddingLeft = i + ((int) ((this.f15928O00ooO00oo / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i3 = 0; i3 < this.f15931O0Oo0O0Oo0; i3++) {
                this.f15934O0o0OO0o0O.add(new PointF(paddingLeft, height));
                paddingLeft += i2;
            }
            this.f15935O0o0oO0o0o = ((PointF) this.f15934O0o0OO0o0O.get(this.f15930O0OOoO0OOo)).x;
        }
    }

    public oOooOoOooO getCircleClickListener() {
        return null;
    }

    public int getCircleColor() {
        return this.f15927O000oO000o;
    }

    public int getCircleCount() {
        return this.f15931O0Oo0O0Oo0;
    }

    public int getCircleSpacing() {
        return this.f15929O0O0oO0O0o;
    }

    public int getRadius() {
        return this.f15941oOOoooOOoo;
    }

    public Interpolator getStartInterpolator() {
        return this.f15932O0OooO0Ooo;
    }

    public int getStrokeWidth() {
        return this.f15928O00ooO00oo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int m15839oOOoooOOoo(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f15941oOOoooOOoo * 2) + (this.f15928O00ooO00oo * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m15840oOoOoOoO(Context context) {
        this.f15939O0oo0O0oo0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f15941oOOoooOOoo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 3.0d);
        this.f15929O0O0oO0O0o = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 8.0d);
        this.f15928O00ooO00oo = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 1.0d);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m15841oOooOoOooO(Canvas canvas) {
        this.f15933O0o00O0o00.setStyle(Paint.Style.STROKE);
        this.f15933O0o00O0o00.setStrokeWidth(this.f15928O00ooO00oo);
        int size = this.f15934O0o0OO0o0O.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = (PointF) this.f15934O0o0OO0o0O.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f15941oOOoooOOoo, this.f15933O0o00O0o00);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m15842oOooooOooo(Canvas canvas) {
        this.f15933O0o00O0o00.setStyle(Paint.Style.FILL);
        if (this.f15934O0o0OO0o0O.size() > 0) {
            canvas.drawCircle(this.f15935O0o0oO0o0o, (int) ((getHeight() / 2.0f) + 0.5f), this.f15941oOOoooOOoo, this.f15933O0o00O0o00);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f15933O0o00O0o00.setColor(this.f15927O000oO000o);
        m15841oOooOoOooO(canvas);
        m15842oOooooOooo(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m15838O0OOoO0OOo();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m15837O0O0oO0O0o(i), m15839oOOoooOOoo(i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() != 0 || !this.f15936O0oO0O0oO0) {
            return super.onTouchEvent(motionEvent);
        }
        this.f15937O0oOOO0oOO = x;
        this.f15938O0oOoO0oOo = y;
        return true;
    }

    public void setCircleClickListener(oOooOoOooO oooooooooo) {
        if (this.f15936O0oO0O0oO0) {
            return;
        }
        this.f15936O0oO0O0oO0 = true;
    }

    public void setCircleColor(int i) {
        this.f15927O000oO000o = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.f15931O0Oo0O0Oo0 = i;
    }

    public void setCircleSpacing(int i) {
        this.f15929O0O0oO0O0o = i;
        m15838O0OOoO0OOo();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.f15940O0ooO0oo = z;
    }

    public void setRadius(int i) {
        this.f15941oOOoooOOoo = i;
        m15838O0OOoO0OOo();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f15932O0OooO0Ooo = interpolator;
        if (interpolator == null) {
            this.f15932O0OooO0Ooo = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i) {
        this.f15928O00ooO00oo = i;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.f15936O0oO0O0oO0 = z;
    }
}
