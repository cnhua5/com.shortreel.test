package p066OOO0OOO0;

import android.util.SparseArray;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.common.collect.Oo00oOo00o;
import com.thinkup.core.common.o0m.o.n;
import java.util.ArrayList;
import java.util.List;
import p066OOO0OOO0.Ooo00Ooo00;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.O00ooO00oo;

/* renamed from: OOO0ȻOOO0ůȻ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1057O0OooO0Ooo implements Ooo00Ooo00.oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f1760oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f1761oOooooOooo;

    public C1057O0OooO0Ooo(int i) {
        this(i, Oo00oOo00o.m10882O0oooO0ooo());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean m1361O000oO000o(int i) {
        return (i & this.f1760oOooOoOooO) != 0;
    }

    @Override // p066OOO0OOO0.Ooo00Ooo00.oOoOoOoO
    public SparseArray createInitialPayloadReaders() {
        return new SparseArray();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List m1362oOOoooOOoo(Ooo00Ooo00.C1077oOooooOooo c1077oOooooOooo) {
        String str;
        int i;
        if (m1361O000oO000o(32)) {
            return this.f1761oOooooOooo;
        }
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(c1077oOooooOooo.f2048oOOoooOOoo);
        List arrayList = this.f1761oOooooOooo;
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() > 0) {
            int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo() + c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            if (iM17514OoOooOoOoo == 134) {
                arrayList = new ArrayList();
                int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 31;
                for (int i2 = 0; i2 < iM17514OoOooOoOoo2; i2++) {
                    String strM17512OoOO0OoOO0 = c6454Oo0oOOo0oO.m17512OoOO0OoOO0(3);
                    int iM17514OoOooOoOoo3 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    boolean z = (iM17514OoOooOoOoo3 & 128) != 0;
                    if (z) {
                        i = iM17514OoOooOoOoo3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bM17514OoOooOoOoo = (byte) c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    c6454Oo0oOOo0oO.m17530o00Oo00O(1);
                    arrayList.add(new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo(str).m9258o00Ooo00Oo(strM17512OoOO0OoOO0).m9243OoOooOoOoo(i).m9259o00Oo00O(z ? O00ooO00oo.m17367oOooooOooo((bM17514OoOooOoOoo & n.m) != 0) : null).m9242OoOoOOoOoO());
                }
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        }
        return arrayList;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C1079Ooo0oOoo0o m1363oOoOoOoO(Ooo00Ooo00.C1077oOooooOooo c1077oOooooOooo) {
        return new C1079Ooo0oOoo0o(m1362oOOoooOOoo(c1077oOooooOooo));
    }

    @Override // p066OOO0OOO0.Ooo00Ooo00.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Ooo00Ooo00 mo1364oOooOoOooO(int i, Ooo00Ooo00.C1077oOooooOooo c1077oOooooOooo) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new Oo00oOo00o(new OOOoOOOo(c1077oOooooOooo.f2051oOooooOooo));
            }
            if (i == 21) {
                return new Oo00oOo00o(new O0ooO0oo());
            }
            if (i == 27) {
                if (m1361O000oO000o(4)) {
                    return null;
                }
                return new Oo00oOo00o(new C1063O0oOoO0oOo(m1365oOooooOooo(c1077oOooooOooo), m1361O000oO000o(1), m1361O000oO000o(8)));
            }
            if (i == 36) {
                return new Oo00oOo00o(new C1065O0oo0O0oo0(m1365oOooooOooo(c1077oOooooOooo)));
            }
            if (i == 89) {
                return new Oo00oOo00o(new C1058O0o0OO0o0O(c1077oOooooOooo.f2049oOoOoOoO));
            }
            if (i != 138) {
                if (i == 172) {
                    return new Oo00oOo00o(new O00ooO00oo(c1077oOooooOooo.f2051oOooooOooo));
                }
                if (i == 257) {
                    return new C1071OoO0oOoO0o(new C1067OOoOOOoO(MimeTypes.APPLICATION_AIT));
                }
                if (i == 134) {
                    if (m1361O000oO000o(16)) {
                        return null;
                    }
                    return new C1071OoO0oOoO0o(new C1067OOoOOOoO("application/x-scte35"));
                }
                if (i != 135) {
                    switch (i) {
                        case 15:
                            if (!m1361O000oO000o(2)) {
                                break;
                            }
                            break;
                        case 16:
                            break;
                        case 17:
                            if (!m1361O000oO000o(2)) {
                                break;
                            }
                            break;
                        default:
                            switch (i) {
                                case 130:
                                    if (!m1361O000oO000o(64)) {
                                    }
                                    break;
                            }
                    }
                    return null;
                }
                return new Oo00oOo00o(new C1081oOoOoOoO(c1077oOooooOooo.f2051oOooooOooo));
            }
            return new Oo00oOo00o(new O0o00O0o00(c1077oOooooOooo.f2051oOooooOooo));
        }
        return new Oo00oOo00o(new C1060O0oO0O0oO0(m1363oOoOoOoO(c1077oOooooOooo)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final OoO0OOoO0O m1365oOooooOooo(Ooo00Ooo00.C1077oOooooOooo c1077oOooooOooo) {
        return new OoO0OOoO0O(m1362oOOoooOOoo(c1077oOooooOooo));
    }

    public C1057O0OooO0Ooo(int i, List list) {
        this.f1760oOooOoOooO = i;
        this.f1761oOooooOooo = list;
    }
}
