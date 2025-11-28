package j$.time.format;

import j$.time.ZoneId;

/* loaded from: classes2.dex */
public final class o implements j$.time.temporal.m {
    public final /* synthetic */ j$.time.chrono.b a;
    public final /* synthetic */ j$.time.temporal.m b;
    public final /* synthetic */ j$.time.chrono.m c;
    public final /* synthetic */ ZoneId d;

    public o(j$.time.chrono.b bVar, j$.time.temporal.m mVar, j$.time.chrono.m mVar2, ZoneId zoneId) {
        this.a = bVar;
        this.b = mVar;
        this.c = mVar2;
        this.d = zoneId;
    }

    @Override // j$.time.temporal.m
    public final boolean e(j$.time.temporal.p pVar) {
        j$.time.chrono.b bVar = this.a;
        if (bVar != null && pVar.isDateBased()) {
            return bVar.e(pVar);
        }
        return this.b.e(pVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.t i(j$.time.temporal.p pVar) {
        j$.time.chrono.b bVar = this.a;
        if (bVar != null && pVar.isDateBased()) {
            return bVar.i(pVar);
        }
        return this.b.i(pVar);
    }

    @Override // j$.time.temporal.m
    public final long f(j$.time.temporal.p pVar) {
        j$.time.chrono.b bVar = this.a;
        if (bVar != null && pVar.isDateBased()) {
            return bVar.f(pVar);
        }
        return this.b.f(pVar);
    }

    @Override // j$.time.temporal.m
    public final Object b(a aVar) {
        if (aVar == j$.time.temporal.q.b) {
            return this.c;
        }
        if (aVar == j$.time.temporal.q.a) {
            return this.d;
        }
        if (aVar == j$.time.temporal.q.c) {
            return this.b.b(aVar);
        }
        return aVar.a(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.m mVar = this.c;
        if (mVar != null) {
            str = " with chronology " + mVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.b + str + str2;
    }
}
