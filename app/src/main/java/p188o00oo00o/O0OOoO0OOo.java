package p188o00oo00o;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: o00oɓo00oǚɓ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo implements O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long[] f16953O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Map f16954O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Map f16955O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Map f16956O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOOoooOOoo f16957oOOoooOOoo;

    public O0OOoO0OOo(oOOoooOOoo oooooooooo, Map map, Map map2, Map map3) {
        this.f16957oOOoooOOoo = oooooooooo;
        this.f16955O0O0oO0O0o = map2;
        this.f16956O0OOoO0OOo = map3;
        this.f16954O00ooO00oo = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f16953O000oO000o = oooooooooo.m16763O0OooO0Ooo();
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public List getCues(long j) {
        return this.f16957oOOoooOOoo.m16761O0OOoO0OOo(j, this.f16954O00ooO00oo, this.f16955O0O0oO0O0o, this.f16956O0OOoO0OOo);
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public long getEventTime(int i) {
        return this.f16953O000oO000o[i];
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getEventTimeCount() {
        return this.f16953O000oO000o.length;
    }

    @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
    public int getNextEventTimeIndex(long j) {
        int iM17584O000oO000o = AbstractC6462OooOoOooOo.m17584O000oO000o(this.f16953O000oO000o, j, false, false);
        if (iM17584O000oO000o < this.f16953O000oO000o.length) {
            return iM17584O000oO000o;
        }
        return -1;
    }
}
