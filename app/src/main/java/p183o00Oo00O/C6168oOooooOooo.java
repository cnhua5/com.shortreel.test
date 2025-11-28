package p183o00Oo00O;

import java.util.Collections;
import java.util.List;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o00Oɒo00Oฝɒ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6168oOooooOooo implements O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long[] f16228O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C1116oOooooOooo[] f16229oOOoooOOoo;

    public C6168oOooooOooo(C1116oOooooOooo[] c1116oOooooOoooArr, long[] jArr) {
        this.f16229oOOoooOOoo = c1116oOooooOoooArr;
        this.f16228O000oO000o = jArr;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public List getCues(long j) {
        C1116oOooooOooo c1116oOooooOooo;
        int iM17588O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17588O0Oo0O0Oo0(this.f16228O000oO000o, j, true, false);
        return (iM17588O0Oo0O0Oo0 == -1 || (c1116oOooooOooo = this.f16229oOOoooOOoo[iM17588O0Oo0O0Oo0]) == C1116oOooooOooo.f2290OOo0OOo0) ? Collections.EMPTY_LIST : Collections.singletonList(c1116oOooooOooo);
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public long getEventTime(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i < this.f16228O000oO000o.length);
        return this.f16228O000oO000o[i];
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getEventTimeCount() {
        return this.f16228O000oO000o.length;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getNextEventTimeIndex(long j) {
        int iM17584O000oO000o = AbstractC6462OooOoOooOo.m17584O000oO000o(this.f16228O000oO000o, j, false, false);
        if (iM17584O000oO000o < this.f16228O000oO000o.length) {
            return iM17584O000oO000o;
        }
        return -1;
    }
}
