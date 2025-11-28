package p036O0oOO0oO;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import com.ss.ttvideoengine.model.VideoRef;

/* renamed from: O0oO̘O0oOܘ̘.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOooOoOooO extends p029O0o0O0o0.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f837O000oO000o = 0;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f838O00ooO00oo = 0;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Path f839O0O0oO0O0o = new Path();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (this.f837O000oO000o != iWidth || this.f838O00ooO00oo != iHeight) {
            int i = (iWidth * 30) / VideoRef.VALUE_VIDEO_REF_PEAK;
            this.f839O0O0oO0O0o.reset();
            float f = i;
            float f2 = f * 0.70710677f;
            float f3 = f / 0.70710677f;
            float f4 = iWidth;
            float f5 = f4 / 2.0f;
            float f6 = iHeight;
            this.f839O0O0oO0O0o.moveTo(f5, f6);
            float f7 = f6 / 2.0f;
            this.f839O0O0oO0O0o.lineTo(0.0f, f7);
            float f8 = f7 - f2;
            this.f839O0O0oO0O0o.lineTo(f2, f8);
            float f9 = f / 2.0f;
            float f10 = f5 - f9;
            float f11 = (f6 - f3) - f9;
            this.f839O0O0oO0O0o.lineTo(f10, f11);
            this.f839O0O0oO0O0o.lineTo(f10, 0.0f);
            float f12 = f5 + f9;
            this.f839O0O0oO0O0o.lineTo(f12, 0.0f);
            this.f839O0O0oO0O0o.lineTo(f12, f11);
            this.f839O0O0oO0O0o.lineTo(f4 - f2, f8);
            this.f839O0O0oO0O0o.lineTo(f4, f7);
            this.f839O0O0oO0O0o.close();
            this.f837O000oO000o = iWidth;
            this.f838O00ooO00oo = iHeight;
        }
        canvas.drawPath(this.f839O0O0oO0O0o, this.f616oOOoooOOoo);
    }
}
