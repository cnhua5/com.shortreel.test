package j$.time.format;

import j$.time.ZoneId;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class p {
    public final j$.time.temporal.m a;
    public final DateTimeFormatter b;
    public int c;

    public p(j$.time.temporal.m mVar, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.m mVar2 = dateTimeFormatter.d;
        if (mVar2 != null) {
            j$.time.chrono.m mVar3 = (j$.time.chrono.m) mVar.b(j$.time.temporal.q.b);
            ZoneId zoneId = (ZoneId) mVar.b(j$.time.temporal.q.a);
            j$.time.chrono.b bVarV = null;
            mVar2 = Objects.equals(mVar2, mVar3) ? null : mVar2;
            if (mVar2 != null) {
                j$.time.chrono.m mVar4 = mVar2 != null ? mVar2 : mVar3;
                if (mVar2 != null) {
                    if (mVar.e(j$.time.temporal.a.EPOCH_DAY)) {
                        bVarV = mVar4.v(mVar);
                    } else if (mVar2 != j$.time.chrono.t.c || mVar3 != null) {
                        for (j$.time.temporal.a aVar : j$.time.temporal.a.values()) {
                            if (aVar.isDateBased() && mVar.e(aVar)) {
                                throw new j$.time.c("Unable to apply override chronology '" + mVar2 + "' because the temporal object being formatted contains date fields but does not represent a whole date: " + mVar);
                            }
                        }
                    }
                }
                mVar = new o(bVarV, mVar, mVar4, zoneId);
            }
        }
        this.a = mVar;
        this.b = dateTimeFormatter;
    }

    public final Long a(j$.time.temporal.p pVar) {
        int i = this.c;
        j$.time.temporal.m mVar = this.a;
        if (i <= 0 || mVar.e(pVar)) {
            return Long.valueOf(mVar.f(pVar));
        }
        return null;
    }

    public final String toString() {
        return this.a.toString();
    }
}
