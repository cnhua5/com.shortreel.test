package p024O0o00O0o00;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p085OOoOOOoO.C1117oOooOoOooO;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0o00ŬO0o00̹Ŭ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0880O0OooO0Ooo extends O0O0oO0O0o {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final PointF f326O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final float[] f327O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final float[] f328O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final PathMeasure f329O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public O0Oo0O0Oo0 f330O0o0oO0o0o;

    public C0880O0OooO0Ooo(List list) {
        super(list);
        this.f326O0Oo0O0Oo0 = new PointF();
        this.f327O0OooO0Ooo = new float[2];
        this.f328O0o00O0o00 = new float[2];
        this.f329O0o0OO0o0O = new PathMeasure();
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public PointF mo210O0Oo0O0Oo0(C1117oOooOoOooO c1117oOooOoOooO, float f) {
        float f2;
        O0Oo0O0Oo0 o0Oo0O0Oo0 = (O0Oo0O0Oo0) c1117oOooOoOooO;
        Path pathM218O0o00O0o00 = o0Oo0O0Oo0.m218O0o00O0o00();
        oOoOoOoO oooooooo = this.f374O000oO000o;
        if (oooooooo == null || c1117oOooOoOooO.f2351O0OOoO0OOo == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) oooooooo.m1811oOooooOooo(o0Oo0O0Oo0.f2350O0O0oO0O0o, o0Oo0O0Oo0.f2351O0OOoO0OOo.floatValue(), (PointF) o0Oo0O0Oo0.f2363oOooooOooo, (PointF) o0Oo0O0Oo0.f2361oOoOoOoO, m260O000oO000o(), f2, m261O00ooO00oo());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathM218O0o00O0o00 == null) {
            return (PointF) c1117oOooOoOooO.f2363oOooooOooo;
        }
        if (this.f330O0o0oO0o0o != o0Oo0O0Oo0) {
            this.f329O0o0OO0o0O.setPath(pathM218O0o00O0o00, false);
            this.f330O0o0oO0o0o = o0Oo0O0Oo0;
        }
        float length = this.f329O0o0OO0o0O.getLength();
        float f3 = f2 * length;
        this.f329O0o0OO0o0O.getPosTan(f3, this.f327O0OooO0Ooo, this.f328O0o00O0o00);
        PointF pointF2 = this.f326O0Oo0O0Oo0;
        float[] fArr = this.f327O0OooO0Ooo;
        pointF2.set(fArr[0], fArr[1]);
        if (f3 < 0.0f) {
            PointF pointF3 = this.f326O0Oo0O0Oo0;
            float[] fArr2 = this.f328O0o00O0o00;
            pointF3.offset(fArr2[0] * f3, fArr2[1] * f3);
        } else if (f3 > length) {
            PointF pointF4 = this.f326O0Oo0O0Oo0;
            float[] fArr3 = this.f328O0o00O0o00;
            float f4 = f3 - length;
            pointF4.offset(fArr3[0] * f4, fArr3[1] * f4);
        }
        return this.f326O0Oo0O0Oo0;
    }
}
