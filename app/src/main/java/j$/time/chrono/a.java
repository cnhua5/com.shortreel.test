package j$.time.chrono;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public abstract class a implements m {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return k().compareTo(((m) obj).k());
    }

    static {
        new Locale(com.thinkup.expressad.video.dynview.o.o.mnm, "JP", "JP");
    }

    public static m q(m mVar, String str) {
        String strO;
        m mVar2 = (m) a.putIfAbsent(str, mVar);
        if (mVar2 == null && (strO = mVar.o()) != null) {
            b.putIfAbsent(strO, mVar);
        }
        return mVar2;
    }

    @Override // j$.time.chrono.m
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && k().compareTo(((a) obj).k()) == 0;
    }

    @Override // j$.time.chrono.m
    public final int hashCode() {
        return getClass().hashCode() ^ k().hashCode();
    }

    @Override // j$.time.chrono.m
    public final String toString() {
        return k();
    }
}
