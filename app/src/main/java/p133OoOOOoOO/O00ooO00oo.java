package p133OoOOOoOO;

import java.util.Collections;
import java.util.List;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOOɋOoOOਜ਼ɋ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo implements O0Oo0O0Oo0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f3746oOOoooOOoo;

    public O00ooO00oo(List list) {
        this.f3746oOOoooOOoo = list;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public List getCues(long j) {
        return j >= 0 ? this.f3746oOOoooOOoo : Collections.EMPTY_LIST;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public long getEventTime(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i == 0);
        return 0L;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getEventTimeCount() {
        return 1;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }
}
