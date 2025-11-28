package p084OOoO0OOoO0;

import java.util.List;
import p039O0ooOO0ooO.O00ooO00oo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOoO0ɊOOoO0ͼɊ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1112O0oO0O0oO0 extends O00ooO00oo implements O0Oo0O0Oo0 {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f2271O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f2272O0OOoO0OOo;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m1765O0o0oO0o0o(long j, O0Oo0O0Oo0 o0Oo0O0Oo0, long j2) {
        this.f992O000oO000o = j;
        this.f2271O0O0oO0O0o = o0Oo0O0Oo0;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f2272O0OOoO0OOo = j;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public List getCues(long j) {
        return ((O0Oo0O0Oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2271O0O0oO0O0o)).getCues(j - this.f2272O0OOoO0OOo);
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public long getEventTime(int i) {
        return ((O0Oo0O0Oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2271O0O0oO0O0o)).getEventTime(i) + this.f2272O0OOoO0OOo;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getEventTimeCount() {
        return ((O0Oo0O0Oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2271O0O0oO0O0o)).getEventTimeCount();
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getNextEventTimeIndex(long j) {
        return ((O0Oo0O0Oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f2271O0O0oO0O0o)).getNextEventTimeIndex(j - this.f2272O0OOoO0OOo);
    }

    @Override // p039O0ooOO0ooO.AbstractC0971oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo821oOooooOooo() {
        super.mo821oOooooOooo();
        this.f2271O0O0oO0O0o = null;
    }
}
