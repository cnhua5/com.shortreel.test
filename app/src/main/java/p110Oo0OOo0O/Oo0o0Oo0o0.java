package p110Oo0OOo0O;

import com.google.android.exoplayer2.O0oO0o;
import com.google.common.collect.Oo00oOo00o;
import java.util.Arrays;
import java.util.List;
import p110Oo0OOo0O.OOOoOOOo;
import p120Oo0oOo0o.OoOoOOoOoO;
import p120Oo0oOo0o.Ooo00Ooo00;

/* renamed from: Oo0OɗOo0Oકɗ.Oo0o0ƄOo0o0కƄ */
/* loaded from: classes4.dex */
public abstract class Oo0o0Oo0o0 {
    /* renamed from: oOooOęoOooOၑę */
    public static O0oO0o m2503oOooOoOooO(OOOoOOOo.oOooOoOooO oooooooooo, OOo0OOo0[] oOo0OOo0Arr) {
        List[] listArr = new List[oOo0OOo0Arr.length];
        for (int i = 0; i < oOo0OOo0Arr.length; i++) {
            OOo0OOo0 oOo0OOo0 = oOo0OOo0Arr[i];
            listArr[i] = oOo0OOo0 != null ? Oo00oOo00o.m10883OOOoOOOo(oOo0OOo0) : Oo00oOo00o.m10882O0oooO0ooo();
        }
        return m2504oOooooOooo(oooooooooo, listArr);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static O0oO0o m2504oOooooOooo(OOOoOOOo.oOooOoOooO oooooooooo, List[] listArr) {
        boolean z;
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooO = new Oo00oOo00o.C5186oOooOoOooO();
        for (int i = 0; i < oooooooooo.m2440oOOoooOOoo(); i++) {
            Ooo00Ooo00 ooo00Ooo00M2437O00ooO00oo = oooooooooo.m2437O00ooO00oo(i);
            List list = listArr[i];
            for (int i2 = 0; i2 < ooo00Ooo00M2437O00ooO00oo.f3322oOOoooOOoo; i2++) {
                OoOoOOoOoO ooOoOOoOoOM2675oOooooOooo = ooo00Ooo00M2437O00ooO00oo.m2675oOooooOooo(i2);
                boolean z2 = oooooooooo.m2442oOooOoOooO(i, i2, false) != 0;
                int i3 = ooOoOOoOoOM2675oOooooOooo.f3316oOOoooOOoo;
                int[] iArr = new int[i3];
                boolean[] zArr = new boolean[i3];
                for (int i4 = 0; i4 < ooOoOOoOoOM2675oOooooOooo.f3316oOOoooOOoo; i4++) {
                    iArr[i4] = oooooooooo.m2438O0O0oO0O0o(i, i2, i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            z = false;
                            break;
                        }
                        OOo0OOo0 oOo0OOo0 = (OOo0OOo0) list.get(i5);
                        if (oOo0OOo0.getTrackGroup().equals(ooOoOOoOoOM2675oOooooOooo) && oOo0OOo0.indexOf(i4) != -1) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                    zArr[i4] = z;
                }
                c5186oOooOoOooO.mo10872oOooOoOooO(new O0oO0o.oOooOoOooO(ooOoOOoOoOM2675oOooooOooo, z2, iArr, zArr));
            }
        }
        Ooo00Ooo00 ooo00Ooo00M2439O0OOoO0OOo = oooooooooo.m2439O0OOoO0OOo();
        for (int i6 = 0; i6 < ooo00Ooo00M2439O0OOoO0OOo.f3322oOOoooOOoo; i6++) {
            OoOoOOoOoO ooOoOOoOoOM2675oOooooOooo2 = ooo00Ooo00M2439O0OOoO0OOo.m2675oOooooOooo(i6);
            int[] iArr2 = new int[ooOoOOoOoOM2675oOooooOooo2.f3316oOOoooOOoo];
            Arrays.fill(iArr2, 0);
            c5186oOooOoOooO.mo10872oOooOoOooO(new O0oO0o.oOooOoOooO(ooOoOOoOoOM2675oOooooOooo2, false, iArr2, new boolean[ooOoOOoOoOM2675oOooooOooo2.f3316oOOoooOOoo]));
        }
        return new O0oO0o(c5186oOooOoOooO.m10898O0o0oO0o0o());
    }
}
