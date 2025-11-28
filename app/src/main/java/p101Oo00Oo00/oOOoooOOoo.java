package p101Oo00Oo00;

import java.util.Collections;
import java.util.List;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo00ɑOo00ɭɑ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo implements O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final List f2730O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f2731oOOoooOOoo;

    public oOOoooOOoo(List list, List list2) {
        this.f2731oOOoooOOoo = list;
        this.f2730O000oO000o = list2;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public List getCues(long j) {
        int iM17585O00ooO00oo = AbstractC6462OooOoOooOo.m17585O00ooO00oo(this.f2730O000oO000o, Long.valueOf(j), true, false);
        return iM17585O00ooO00oo == -1 ? Collections.EMPTY_LIST : (List) this.f2731oOOoooOOoo.get(iM17585O00ooO00oo);
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public long getEventTime(int i) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i < this.f2730O000oO000o.size());
        return ((Long) this.f2730O000oO000o.get(i)).longValue();
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getEventTimeCount() {
        return this.f2730O000oO000o.size();
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getNextEventTimeIndex(long j) {
        int iM17669oOOoooOOoo = AbstractC6462OooOoOooOo.m17669oOOoooOOoo(this.f2730O000oO000o, Long.valueOf(j), false, false);
        if (iM17669oOOoooOOoo < this.f2730O000oO000o.size()) {
            return iM17669oOOoooOOoo;
        }
        return -1;
    }
}
