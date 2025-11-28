package p040O0oooO0ooo;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p031O0oO0O0oO0.C0941oOooOoOooO;
import p033O0oOoO0oOo.C0955O0oOOO0oOO;
import p074OOOoOOOo.oOoOoOoO;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;

/* renamed from: O0oooŷO0oooـŷ.OoOooƔOoOooғƔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0986OoOooOoOoo implements InterfaceC0992OoooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final C0986OoOooOoOoo f1078oOooOoOooO = new C0986OoOooOoOoo();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final oOoOoOoO.oOooOoOooO f1079oOooooOooo = oOoOoOoO.oOooOoOooO.m1569oOooOoOooO("c", "v", "i", "o");

    @Override // p040O0oooO0ooo.InterfaceC0992OoooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0955O0oOOO0oOO mo825oOooOoOooO(oOoOoOoO oooooooo, float f) {
        if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.BEGIN_ARRAY) {
            oooooooo.mo1562oOOoooOOoo();
        }
        oooooooo.mo1535O0Oo0O0Oo0();
        List listM847O00ooO00oo = null;
        List listM847O00ooO00oo2 = null;
        List listM847O00ooO00oo3 = null;
        boolean zMo1539O0ooO0oo = false;
        while (oooooooo.mo1538O0oO0O0oO0()) {
            int iMo1545OoOooOoOoo = oooooooo.mo1545OoOooOoOoo(f1079oOooooOooo);
            if (iMo1545OoOooOoOoo == 0) {
                zMo1539O0ooO0oo = oooooooo.mo1539O0ooO0oo();
            } else if (iMo1545OoOooOoOoo == 1) {
                listM847O00ooO00oo = AbstractC0980O0oooO0ooo.m847O00ooO00oo(oooooooo, f);
            } else if (iMo1545OoOooOoOoo == 2) {
                listM847O00ooO00oo2 = AbstractC0980O0oooO0ooo.m847O00ooO00oo(oooooooo, f);
            } else if (iMo1545OoOooOoOoo != 3) {
                oooooooo.mo1546Ooo00Ooo00();
                oooooooo.mo1547Ooo0OOoo0O();
            } else {
                listM847O00ooO00oo3 = AbstractC0980O0oooO0ooo.m847O00ooO00oo(oooooooo, f);
            }
        }
        oooooooo.mo1537O0o00O0o00();
        if (oooooooo.mo1544OoO0OOoO0O() == oOoOoOoO.EnumC1091oOooooOooo.END_ARRAY) {
            oooooooo.mo1536O0OooO0Ooo();
        }
        if (listM847O00ooO00oo == null || listM847O00ooO00oo2 == null || listM847O00ooO00oo3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM847O00ooO00oo.isEmpty()) {
            return new C0955O0oOOO0oOO(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listM847O00ooO00oo.size();
        PointF pointF = (PointF) listM847O00ooO00oo.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) listM847O00ooO00oo.get(i);
            int i2 = i - 1;
            arrayList.add(new C0941oOooOoOooO(AbstractC1100O0OooO0Ooo.m1667oOooOoOooO((PointF) listM847O00ooO00oo.get(i2), (PointF) listM847O00ooO00oo3.get(i2)), AbstractC1100O0OooO0Ooo.m1667oOooOoOooO(pointF2, (PointF) listM847O00ooO00oo2.get(i)), pointF2));
        }
        if (zMo1539O0ooO0oo) {
            PointF pointF3 = (PointF) listM847O00ooO00oo.get(0);
            int i3 = size - 1;
            arrayList.add(new C0941oOooOoOooO(AbstractC1100O0OooO0Ooo.m1667oOooOoOooO((PointF) listM847O00ooO00oo.get(i3), (PointF) listM847O00ooO00oo3.get(i3)), AbstractC1100O0OooO0Ooo.m1667oOooOoOooO(pointF3, (PointF) listM847O00ooO00oo2.get(0)), pointF3));
        }
        return new C0955O0oOOO0oOO(pointF, zMo1539O0ooO0oo, arrayList);
    }
}
