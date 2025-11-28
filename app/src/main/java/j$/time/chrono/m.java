package j$.time.chrono;

import androidx.exifinterface.media.ExifInterface;
import j$.time.LocalDateTime;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public interface m extends Comparable {
    boolean equals(Object obj);

    int hashCode();

    String k();

    String o();

    n s(int i);

    String toString();

    b v(j$.time.temporal.m mVar);

    static m l(j$.time.temporal.m mVar) {
        Objects.requireNonNull(mVar, "temporal");
        m mVar2 = (m) mVar.b(j$.time.temporal.q.b);
        t tVar = t.c;
        if (mVar2 != null) {
            return mVar2;
        }
        Objects.requireNonNull(tVar, "defaultObj");
        return tVar;
    }

    static m of(String str) {
        ConcurrentHashMap concurrentHashMap = a.a;
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = a.a;
            m mVar = (m) concurrentHashMap2.get(str);
            if (mVar == null) {
                mVar = (m) a.b.get(str);
            }
            if (mVar != null) {
                return mVar;
            }
            if (concurrentHashMap2.get(ExifInterface.TAG_RW2_ISO) != null) {
                Iterator it = ServiceLoader.load(m.class).iterator();
                while (it.hasNext()) {
                    m mVar2 = (m) it.next();
                    if (str.equals(mVar2.k()) || str.equals(mVar2.o())) {
                        return mVar2;
                    }
                }
                throw new j$.time.c("Unknown chronology: ".concat(str));
            }
            p pVar = p.l;
            pVar.getClass();
            a.q(pVar, "Hijrah-umalqura");
            w wVar = w.c;
            wVar.getClass();
            a.q(wVar, "Japanese");
            b0 b0Var = b0.c;
            b0Var.getClass();
            a.q(b0Var, "Minguo");
            h0 h0Var = h0.c;
            h0Var.getClass();
            a.q(h0Var, "ThaiBuddhist");
            try {
                for (a aVar : Arrays.asList(new a[0])) {
                    if (!aVar.k().equals(ExifInterface.TAG_RW2_ISO)) {
                        a.q(aVar, aVar.k());
                    }
                }
                t tVar = t.c;
                tVar.getClass();
                a.q(tVar, ExifInterface.TAG_RW2_ISO);
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    default e w(LocalDateTime localDateTime) {
        try {
            return v(localDateTime).y(j$.time.k.B(localDateTime));
        } catch (j$.time.c e) {
            throw new j$.time.c("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e);
        }
    }
}
