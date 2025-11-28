package p151Ooo0Ooo0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.shortreel.base.util.view.SuperTextView.SuperTextView;

/* renamed from: Ooo0̭Ooo0ੳ̭.oOooOęoOooOၑę */
/* loaded from: classes6.dex */
public class oOooOoOooO extends SuperTextView.O000oO000o {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public Path f4419O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public RectF f4420O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public Paint f4421O0Oo0O0Oo0;

    /* renamed from: oOoOŞoOoO๓Ş */
    public int f4423oOoOoOoO;

    /* renamed from: oOOooşoOOooವş */
    public int f4422oOOoooOOoo = -99;

    /* renamed from: O000oŠO000o͗Š */
    public int f4417O000oO000o = -99;

    /* renamed from: O00ooťO00ooӂť */
    public boolean f4418O00ooO00oo = false;

    public oOooOoOooO(int i) {
        this.f4423oOoOoOoO = i;
        m12395O0OOoO0OOo(SuperTextView.O000oO000o.oOooOoOooO.BEFORE_DRAWABLE);
        m3710O0OooO0Ooo();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0046  */
    @Override // com.shortreel.base.util.view.SuperTextView.SuperTextView.O000oO000o
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo3709O0O0oO0O0o(com.shortreel.base.util.view.SuperTextView.SuperTextView r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            int r5 = r5.getAction()
            r0 = 1
            r1 = -99
            if (r5 == 0) goto L2a
            if (r5 == r0) goto Lf
            r2 = 3
            if (r5 == r2) goto Lf
            goto L4d
        Lf:
            r5 = 0
            r3.f4418O00ooO00oo = r5
            int r5 = r3.f4417O000oO000o
            if (r5 == r1) goto L22
            int r5 = r4.getCurrentTextColor()
            int r2 = r3.f4417O000oO000o
            if (r5 == r2) goto L22
            r4.setTextColor(r2)
            goto L4d
        L22:
            int r5 = r3.f4423oOoOoOoO
            if (r5 == r1) goto L4d
            r4.postInvalidate()
            goto L4d
        L2a:
            r3.f4418O00ooO00oo = r0
            int r5 = r3.f4417O000oO000o
            if (r5 != r1) goto L36
            int r5 = r4.getCurrentTextColor()
            r3.f4417O000oO000o = r5
        L36:
            int r5 = r3.f4422oOOoooOOoo
            if (r5 == r1) goto L46
            int r5 = r4.getCurrentTextColor()
            int r2 = r3.f4422oOOoooOOoo
            if (r5 == r2) goto L46
            r4.setTextColor(r2)
            goto L4d
        L46:
            int r5 = r3.f4423oOoOoOoO
            if (r5 == r1) goto L4d
            r4.postInvalidate()
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p151Ooo0Ooo0.oOooOoOooO.mo3709O0O0oO0O0o(com.shortreel.base.util.view.SuperTextView.SuperTextView, android.view.MotionEvent):boolean");
    }

    /* renamed from: O0OooūO0Oooېū */
    public final void m3710O0OooO0Ooo() {
        if (this.f4421O0Oo0O0Oo0 == null) {
            this.f4421O0Oo0O0Oo0 = new Paint();
        }
        this.f4421O0Oo0O0Oo0.reset();
        this.f4421O0Oo0O0Oo0.setAntiAlias(true);
        this.f4421O0Oo0O0Oo0.setDither(true);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public SuperTextView.O000oO000o m3711O0o00O0o00(int i) {
        this.f4423oOoOoOoO = i;
        return this;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public SuperTextView.O000oO000o m3712O0o0OO0o0O(int i) {
        this.f4422oOOoooOOoo = i;
        return this;
    }

    @Override // com.shortreel.base.util.view.SuperTextView.SuperTextView.O000oO000o
    /* renamed from: oOOooşoOOooವş */
    public void mo3713oOOoooOOoo(SuperTextView superTextView, Canvas canvas) {
        if (!this.f4418O00ooO00oo || this.f4423oOoOoOoO == -99) {
            return;
        }
        Path path = this.f4419O0O0oO0O0o;
        if (path == null) {
            this.f4419O0O0oO0O0o = new Path();
        } else {
            path.reset();
        }
        RectF rectF = this.f4420O0OOoO0OOo;
        if (rectF == null) {
            this.f4420O0OOoO0OOo = new RectF();
        } else {
            rectF.setEmpty();
        }
        float strokeWidth = superTextView.getStrokeWidth();
        this.f4420O0OOoO0OOo.set(strokeWidth, strokeWidth, superTextView.getWidth() - strokeWidth, superTextView.getHeight() - strokeWidth);
        this.f4419O0O0oO0O0o.addRoundRect(this.f4420O0OOoO0OOo, superTextView.getCorners(), Path.Direction.CW);
        this.f4421O0Oo0O0Oo0.setStyle(Paint.Style.FILL);
        this.f4421O0Oo0O0Oo0.setColor(this.f4423oOoOoOoO);
        canvas.drawPath(this.f4419O0O0oO0O0o, this.f4421O0Oo0O0Oo0);
    }
}
