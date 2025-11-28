package p032O0oOOO0oOO;

import java.util.Arrays;
import java.util.List;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.O000oO000o;
import p033O0oOoO0oOo.oOOoooOOoo;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oOOŲO0oOOࢲŲ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOoOoOoO extends AbstractC0948O0oOoO0oOo {
    public oOoOoOoO(List list) {
        super(m574oOOoooOOoo(list));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static float[] m573O000oO000o(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static List m574oOOoooOOoo(List list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, m575oOoOoOoO((C1117oOooOoOooO) list.get(i)));
        }
        return list;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C1117oOooOoOooO m575oOoOoOoO(C1117oOooOoOooO c1117oOooOoOooO) {
        oOOoooOOoo oooooooooo = (oOOoooOOoo) c1117oOooOoOooO.f2363oOooooOooo;
        oOOoooOOoo oooooooooo2 = (oOOoooOOoo) c1117oOooOoOooO.f2361oOoOoOoO;
        if (oooooooooo == null || oooooooooo2 == null || oooooooooo.m676O000oO000o().length == oooooooooo2.m676O000oO000o().length) {
            return c1117oOooOoOooO;
        }
        float[] fArrM573O000oO000o = m573O000oO000o(oooooooooo.m676O000oO000o(), oooooooooo2.m676O000oO000o());
        return c1117oOooOoOooO.m1820oOooooOooo(oooooooooo.m682oOooooOooo(fArrM573O000oO000o), oooooooooo2.m682oOooooOooo(fArrM573O000oO000o));
    }

    @Override // p032O0oOOO0oOO.AbstractC0948O0oOoO0oOo, p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    public /* bridge */ /* synthetic */ boolean isStatic() {
        return super.isStatic();
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    /* renamed from: oOooOęoOooOၑę */
    public AbstractC0887oOooOoOooO mo556oOooOoOooO() {
        return new O000oO000o(this.f691oOooOoOooO);
    }

    @Override // p032O0oOOO0oOO.AbstractC0948O0oOoO0oOo, p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public /* bridge */ /* synthetic */ List mo557oOooooOooo() {
        return super.mo557oOooooOooo();
    }

    @Override // p032O0oOOO0oOO.AbstractC0948O0oOoO0oOo
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
