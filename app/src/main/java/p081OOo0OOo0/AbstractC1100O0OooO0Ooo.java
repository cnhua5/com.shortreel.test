package p081OOo0OOo0;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p020O0OooO0Ooo.O0o00O0o00;
import p031O0oO0O0oO0.C0941oOooOoOooO;
import p031O0oO0O0oO0.O000oO000o;
import p033O0oOoO0oOo.C0955O0oOOO0oOO;

/* renamed from: OOo0ŻOOo0૭Ż.O0OooūO0Oooېū */
/* loaded from: classes3.dex */
public abstract class AbstractC1100O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę */
    public static final PointF f2177oOooOoOooO = new PointF();

    /* renamed from: O000oŠO000o͗Š */
    public static int m1658O000oO000o(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static int m1659O00ooO00oo(float f, float f2) {
        return m1660O0O0oO0O0o((int) f, (int) f2);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static int m1660O0O0oO0O0o(int i, int i2) {
        return i - (i2 * m1658O000oO000o(i, i2));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static void m1661O0OOoO0OOo(C0955O0oOOO0oOO c0955O0oOOO0oOO, Path path) {
        Path path2;
        path.reset();
        PointF pointFM641oOooooOooo = c0955O0oOOO0oOO.m641oOooooOooo();
        path.moveTo(pointFM641oOooooOooo.x, pointFM641oOooooOooo.y);
        f2177oOooOoOooO.set(pointFM641oOooooOooo.x, pointFM641oOooooOooo.y);
        int i = 0;
        while (i < c0955O0oOOO0oOO.m640oOooOoOooO().size()) {
            C0941oOooOoOooO c0941oOooOoOooO = (C0941oOooOoOooO) c0955O0oOOO0oOO.m640oOooOoOooO().get(i);
            PointF pointFM552oOooOoOooO = c0941oOooOoOooO.m552oOooOoOooO();
            PointF pointFM553oOooooOooo = c0941oOooOoOooO.m553oOooooOooo();
            PointF pointFM551oOoOoOoO = c0941oOooOoOooO.m551oOoOoOoO();
            PointF pointF = f2177oOooOoOooO;
            if (pointFM552oOooOoOooO.equals(pointF) && pointFM553oOooooOooo.equals(pointFM551oOoOoOoO)) {
                path.lineTo(pointFM551oOoOoOoO.x, pointFM551oOoOoOoO.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM552oOooOoOooO.x, pointFM552oOooOoOooO.y, pointFM553oOooooOooo.x, pointFM553oOooooOooo.y, pointFM551oOoOoOoO.x, pointFM551oOoOoOoO.y);
            }
            pointF.set(pointFM551oOoOoOoO.x, pointFM551oOoOoOoO.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (c0955O0oOOO0oOO.m638oOOoooOOoo()) {
            path3.close();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static float m1662O0Oo0O0Oo0(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: O0OooūO0Oooېū */
    public static int m1663O0OooO0Ooo(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static void m1664O0o00O0o00(O000oO000o o000oO000o, int i, List list, O000oO000o o000oO000o2, O0o00O0o00 o0o00O0o00) {
        if (o000oO000o.m531oOoOoOoO(o0o00O0o00.getName(), i)) {
            list.add(o000oO000o2.m532oOooOoOooO(o0o00O0o00.getName()).m529O0Oo0O0Oo0(o0o00O0o00));
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public static boolean m1665oOOoooOOoo(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int m1666oOoOoOoO(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    /* renamed from: oOooOęoOooOၑę */
    public static PointF m1667oOooOoOooO(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static float m1668oOooooOooo(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }
}
