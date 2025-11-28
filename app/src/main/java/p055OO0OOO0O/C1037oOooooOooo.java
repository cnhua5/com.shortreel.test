package p055OO0OOO0O;

import java.util.Objects;
import p140OoOoOoOo.AbstractC1318O0oo0O0oo0;
import p140OoOoOoOo.AbstractC1329oOooOoOooO;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.OOOoOOOo;

/* renamed from: OO0OȲOO0OൊȲ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1037oOooooOooo extends AbstractC1329oOooOoOooO {

    /* renamed from: OO0OȲOO0OൊȲ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public static final class C0013oOooooOooo implements AbstractC1329oOooOoOooO.O00ooO00oo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final AbstractC1318O0oo0O0oo0.oOooOoOooO f1408oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final OOOoOOOo f1409oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f1410oOooooOooo;

        @Override // p140OoOoOoOo.AbstractC1329oOooOoOooO.O00ooO00oo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AbstractC1329oOooOoOooO.O000oO000o mo1162oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j) {
            long position = interfaceC1313O0o0OO0o0O.getPosition();
            long jM1163oOooooOooo = m1163oOooooOooo(interfaceC1313O0o0OO0o0O);
            long peekPosition = interfaceC1313O0o0OO0o0O.getPeekPosition();
            interfaceC1313O0o0OO0o0O.advancePeekPosition(Math.max(6, this.f1409oOooOoOooO.f4081oOoOoOoO));
            long jM1163oOooooOooo2 = m1163oOooooOooo(interfaceC1313O0o0OO0o0O);
            return (jM1163oOooooOooo > j || jM1163oOooooOooo2 <= j) ? jM1163oOooooOooo2 <= j ? AbstractC1329oOooOoOooO.O000oO000o.m3473O00ooO00oo(jM1163oOooooOooo2, interfaceC1313O0o0OO0o0O.getPeekPosition()) : AbstractC1329oOooOoOooO.O000oO000o.m3474oOOoooOOoo(jM1163oOooooOooo, position) : AbstractC1329oOooOoOooO.O000oO000o.m3472O000oO000o(peekPosition);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long m1163oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
            while (interfaceC1313O0o0OO0o0O.getPeekPosition() < interfaceC1313O0o0OO0o0O.getLength() - 6 && !AbstractC1318O0oo0O0oo0.m3402O0OOoO0OOo(interfaceC1313O0o0OO0o0O, this.f1409oOooOoOooO, this.f1410oOooooOooo, this.f1408oOoOoOoO)) {
                interfaceC1313O0o0OO0o0O.advancePeekPosition(1);
            }
            if (interfaceC1313O0o0OO0o0O.getPeekPosition() < interfaceC1313O0o0OO0o0O.getLength() - 6) {
                return this.f1408oOoOoOoO.f4068oOooOoOooO;
            }
            interfaceC1313O0o0OO0o0O.advancePeekPosition((int) (interfaceC1313O0o0OO0o0O.getLength() - interfaceC1313O0o0OO0o0O.getPeekPosition()));
            return this.f1409oOooOoOooO.f4077O0OooO0Ooo;
        }

        public C0013oOooooOooo(OOOoOOOo oOOoOOOo, int i) {
            this.f1409oOooOoOooO = oOOoOOOo;
            this.f1410oOooooOooo = i;
            this.f1408oOoOoOoO = new AbstractC1318O0oo0O0oo0.oOooOoOooO();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037oOooooOooo(final OOOoOOOo oOOoOOOo, int i, long j, long j2) {
        super(new AbstractC1329oOooOoOooO.oOOoooOOoo() { // from class: OO0OȲOO0OൊȲ.oOooOęoOooOၑę
            @Override // p140OoOoOoOo.AbstractC1329oOooOoOooO.oOOoooOOoo
            public final long timeUsToTargetTime(long j3) {
                return oOOoOOOo.m3425O0Oo0O0Oo0(j3);
            }
        }, new C0013oOooooOooo(oOOoOOOo, i), oOOoOOOo.m3422O00ooO00oo(), 0L, oOOoOOOo.f4077O0OooO0Ooo, j, j2, oOOoOOOo.m3426oOOoooOOoo(), Math.max(6, oOOoOOOo.f4081oOoOoOoO));
        Objects.requireNonNull(oOOoOOOo);
    }
}
