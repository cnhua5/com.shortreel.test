package p068OOOOOOOOOO;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p071OOOOOOOO.O000oO000o;
import p071OOOOOOOO.oOoOoOoO;
import p232o0ooo0oo.Oo0o0Oo0o0;

/* renamed from: OOOOOɀOOOOO४ɀ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends O000oO000o {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Metadata m1512oOoOoOoO(Oo0o0Oo0o0 oo0o0Oo0o0) {
        oo0o0Oo0o0.m17481O0ooO0oo(12);
        int iM17482oOOoooOOoo = (oo0o0Oo0o0.m17482oOOoooOOoo() + oo0o0Oo0o0.m17470O0OOoO0OOo(12)) - 4;
        oo0o0Oo0o0.m17481O0ooO0oo(44);
        oo0o0Oo0o0.m17480O0oooO0ooo(oo0o0Oo0o0.m17470O0OOoO0OOo(12));
        oo0o0Oo0o0.m17481O0ooO0oo(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM17474O0o0OO0o0O = null;
            if (oo0o0Oo0o0.m17482oOOoooOOoo() >= iM17482oOOoooOOoo) {
                break;
            }
            oo0o0Oo0o0.m17481O0ooO0oo(48);
            int iM17470O0OOoO0OOo = oo0o0Oo0o0.m17470O0OOoO0OOo(8);
            oo0o0Oo0o0.m17481O0ooO0oo(4);
            int iM17482oOOoooOOoo2 = oo0o0Oo0o0.m17482oOOoooOOoo() + oo0o0Oo0o0.m17470O0OOoO0OOo(12);
            String strM17474O0o0OO0o0O2 = null;
            while (oo0o0Oo0o0.m17482oOOoooOOoo() < iM17482oOOoooOOoo2) {
                int iM17470O0OOoO0OOo2 = oo0o0Oo0o0.m17470O0OOoO0OOo(8);
                int iM17470O0OOoO0OOo3 = oo0o0Oo0o0.m17470O0OOoO0OOo(8);
                int iM17482oOOoooOOoo3 = oo0o0Oo0o0.m17482oOOoooOOoo() + iM17470O0OOoO0OOo3;
                if (iM17470O0OOoO0OOo2 == 2) {
                    int iM17470O0OOoO0OOo4 = oo0o0Oo0o0.m17470O0OOoO0OOo(16);
                    oo0o0Oo0o0.m17481O0ooO0oo(8);
                    if (iM17470O0OOoO0OOo4 == 3) {
                        while (oo0o0Oo0o0.m17482oOOoooOOoo() < iM17482oOOoooOOoo3) {
                            strM17474O0o0OO0o0O = oo0o0Oo0o0.m17474O0o0OO0o0O(oo0o0Oo0o0.m17470O0OOoO0OOo(8), com.google.common.base.O000oO000o.f12352oOooOoOooO);
                            int iM17470O0OOoO0OOo5 = oo0o0Oo0o0.m17470O0OOoO0OOo(8);
                            for (int i = 0; i < iM17470O0OOoO0OOo5; i++) {
                                oo0o0Oo0o0.m17480O0oooO0ooo(oo0o0Oo0o0.m17470O0OOoO0OOo(8));
                            }
                        }
                    }
                } else if (iM17470O0OOoO0OOo2 == 21) {
                    strM17474O0o0OO0o0O2 = oo0o0Oo0o0.m17474O0o0OO0o0O(iM17470O0OOoO0OOo3, com.google.common.base.O000oO000o.f12352oOooOoOooO);
                }
                oo0o0Oo0o0.m17478O0oOoO0oOo(iM17482oOOoooOOoo3 * 8);
            }
            oo0o0Oo0o0.m17478O0oOoO0oOo(iM17482oOOoooOOoo2 * 8);
            if (strM17474O0o0OO0o0O != null && strM17474O0o0OO0o0O2 != null) {
                arrayList.add(new AppInfoTable(iM17470O0OOoO0OOo, strM17474O0o0OO0o0O + strM17474O0o0OO0o0O2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // p071OOOOOOOO.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Metadata mo1513oOooooOooo(oOoOoOoO oooooooo, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m1512oOoOoOoO(new Oo0o0Oo0o0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
