package p184o00Oo00O;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.List;
import p232o0ooo0oo.AbstractC6449OOoOOOoO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.O00ooO00oo;

/* renamed from: o00Oɝo00Oඉɝ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6182oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final float f16376O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f16377O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f16378oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f16379oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f16380oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f16381oOooooOooo;

    public C6182oOooOoOooO(List list, int i, int i2, int i3, float f, String str) {
        this.f16380oOooOoOooO = list;
        this.f16381oOooooOooo = i;
        this.f16379oOoOoOoO = i2;
        this.f16378oOOoooOOoo = i3;
        this.f16376O000oO000o = f;
        this.f16377O00ooO00oo = str;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m16286oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        c6454Oo0oOOo0oO.m17530o00Oo00O(iM17523OoooOooo);
        return O00ooO00oo.m17364oOOoooOOoo(c6454Oo0oOOo0oO.m17486O000oO000o(), iM17487O00ooO00oo, iM17523OoooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C6182oOooOoOooO m16287oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws ParserException {
        float f;
        String strM17366oOooOoOooO;
        int i;
        int i2;
        try {
            c6454Oo0oOOo0oO.m17530o00Oo00O(4);
            int iM17514OoOooOoOoo = (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 3) + 1;
            if (iM17514OoOooOoOoo == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 31;
            for (int i3 = 0; i3 < iM17514OoOooOoOoo2; i3++) {
                arrayList.add(m16286oOooOoOooO(c6454Oo0oOOo0oO));
            }
            int iM17514OoOooOoOoo3 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            for (int i4 = 0; i4 < iM17514OoOooOoOoo3; i4++) {
                arrayList.add(m16286oOooOoOooO(c6454Oo0oOOo0oO));
            }
            if (iM17514OoOooOoOoo2 > 0) {
                AbstractC6449OOoOOOoO.oOoOoOoO ooooooooM17445O0o0OO0o0O = AbstractC6449OOoOOOoO.m17445O0o0OO0o0O((byte[]) arrayList.get(0), iM17514OoOooOoOoo, ((byte[]) arrayList.get(0)).length);
                int i5 = ooooooooM17445O0o0OO0o0O.f17608O00ooO00oo;
                int i6 = ooooooooM17445O0o0OO0o0O.f17609O0O0oO0O0o;
                f = ooooooooM17445O0o0OO0o0O.f17610O0OOoO0OOo;
                strM17366oOooOoOooO = O00ooO00oo.m17366oOooOoOooO(ooooooooM17445O0o0OO0o0O.f17619oOooOoOooO, ooooooooM17445O0o0OO0o0O.f17620oOooooOooo, ooooooooM17445O0o0OO0o0O.f17618oOoOoOoO);
                i = i5;
                i2 = i6;
            } else {
                f = 1.0f;
                strM17366oOooOoOooO = null;
                i = -1;
                i2 = -1;
            }
            return new C6182oOooOoOooO(arrayList, iM17514OoOooOoOoo, i, i2, f, strM17366oOooOoOooO);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.m8356oOooOoOooO("Error parsing AVC config", e);
        }
    }
}
