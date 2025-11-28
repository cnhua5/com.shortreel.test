package p195o0O0o0O0;

import java.util.Collections;
import java.util.List;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0O0ɕo0O0݅ɕ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6334oOooooOooo implements O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final C6334oOooooOooo f17036O000oO000o = new C6334oOooooOooo();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f17037oOOoooOOoo;

    public C6334oOooooOooo(C1116oOooooOooo c1116oOooooOooo) {
        this.f17037oOOoooOOoo = Collections.singletonList(c1116oOooooOooo);
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public List getCues(long j) {
        return j >= 0 ? this.f17037oOOoooOOoo : Collections.EMPTY_LIST;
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

    public C6334oOooooOooo() {
        this.f17037oOOoooOOoo = Collections.EMPTY_LIST;
    }
}
