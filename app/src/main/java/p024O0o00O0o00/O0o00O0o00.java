package p024O0o00O0o00;

import android.graphics.PointF;
import java.util.List;
import p085OOoOOOoO.C1117oOooOoOooO;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0o00ŬO0o00̹Ŭ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0o00O0o00 extends O0O0oO0O0o {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final PointF f331O0Oo0O0Oo0;

    public O0o00O0o00(List list) {
        super(list);
        this.f331O0Oo0O0Oo0 = new PointF();
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo220O0OooO0Ooo(C1117oOooOoOooO c1117oOooOoOooO, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        Object obj2 = c1117oOooOoOooO.f2363oOooooOooo;
        if (obj2 == null || (obj = c1117oOooOoOooO.f2361oOoOoOoO) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        oOoOoOoO oooooooo = this.f374O000oO000o;
        if (oooooooo != null && (pointF = (PointF) oooooooo.m1811oOooooOooo(c1117oOooOoOooO.f2350O0O0oO0O0o, c1117oOooOoOooO.f2351O0OOoO0OOo.floatValue(), pointF2, pointF3, f, m260O000oO000o(), m261O00ooO00oo())) != null) {
            return pointF;
        }
        PointF pointF4 = this.f331O0Oo0O0Oo0;
        float f4 = pointF2.x;
        float f5 = f4 + (f2 * (pointF3.x - f4));
        float f6 = pointF2.y;
        pointF4.set(f5, f6 + (f3 * (pointF3.y - f6)));
        return this.f331O0Oo0O0Oo0;
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        return mo220O0OooO0Ooo(c1117oOooOoOooO, f, f, f);
    }
}
