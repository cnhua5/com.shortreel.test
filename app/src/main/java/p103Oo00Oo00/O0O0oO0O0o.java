package p103Oo00Oo00;

import io.reactivex.rxjava3.core.O0OOoO0OOo;
import java.util.concurrent.TimeUnit;
import p070OOOOoOOOOo.C1086oOooooOooo;
import p070OOOOoOOOOo.oOoOoOoO;
import p073OOOOOOOO.AbstractC1090oOooooOooo;
import p079OOOoOOOo.O000oO000o;
import p079OOOoOOOo.oOOoooOOoo;

/* renamed from: Oo00̥Oo00ழ̥.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes6.dex */
public class O0O0oO0O0o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO f2772oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long f2773oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public C1086oOooooOooo f2774oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOoOoOoO f2775oOooooOooo;

    /* renamed from: Oo00̥Oo00ழ̥.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo2182oOooOoOooO(long j);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m2176O000oO000o() {
        m2179O0OOoO0OOo();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m2177O00ooO00oo() {
        m2178O0O0oO0O0o((int) this.f2773oOoOoOoO, this.f2772oOOoooOOoo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m2178O0O0oO0O0o(final int i, oOooOoOooO oooooooooo) {
        if (this.f2774oOooOoOooO == null) {
            this.f2774oOooOoOooO = new C1086oOooooOooo();
        }
        this.f2772oOOoooOOoo = oooooooooo;
        m2179O0OOoO0OOo();
        this.f2775oOooooOooo = O0OOoO0OOo.m13776O0OooO0Ooo(1L, i + 1, 0L, 1L, TimeUnit.SECONDS).m13783O0o0OO0o0O(new O000oO000o() { // from class: Oo00̥Oo00ழ̥.O000oŠO000o͗Š
            @Override // p079OOOoOOOo.O000oO000o
            public final Object apply(Object obj) {
                int i2 = i;
                return Long.valueOf((i2 + 1) - ((Long) obj).longValue());
            }
        }).m13794Oo00oOo00o(p080OOOoOOOo.oOooOoOooO.m1617oOOoooOOoo()).m13796Oo0OoOo0Oo(p080OOOoOOOo.oOooOoOooO.m1617oOOoooOOoo()).m13784O0o0oO0o0o(AbstractC1090oOooooOooo.m1531oOOoooOOoo()).m13789O0oooO0ooo(new oOOoooOOoo() { // from class: Oo00̥Oo00ழ̥.O00ooťO00ooӂť
            @Override // p079OOOoOOOo.oOOoooOOoo
            public final void accept(Object obj) {
                this.f2771oOOoooOOoo.m2180oOOoooOOoo((Long) obj);
            }
        });
        m2181oOoOoOoO();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m2179O0OOoO0OOo() {
        oOoOoOoO oooooooo;
        C1086oOooooOooo c1086oOooooOooo = this.f2774oOooOoOooO;
        if (c1086oOooooOooo == null || (oooooooo = this.f2775oOooooOooo) == null) {
            return;
        }
        c1086oOooooOooo.mo1519oOooOoOooO(oooooooo);
        this.f2775oOooooOooo = null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ void m2180oOOoooOOoo(Long l) {
        this.f2773oOoOoOoO = l.longValue();
        oOooOoOooO oooooooooo = this.f2772oOOoooOOoo;
        if (oooooooooo != null) {
            oooooooooo.mo2182oOooOoOooO(l.longValue());
        }
        if (l.longValue() <= 0) {
            m2179O0OOoO0OOo();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m2181oOoOoOoO() {
        oOoOoOoO oooooooo;
        C1086oOooooOooo c1086oOooooOooo = this.f2774oOooOoOooO;
        if (c1086oOooooOooo == null || (oooooooo = this.f2775oOooooOooo) == null) {
            return;
        }
        c1086oOooooOooo.mo1518oOoOoOoO(oooooooo);
    }
}
