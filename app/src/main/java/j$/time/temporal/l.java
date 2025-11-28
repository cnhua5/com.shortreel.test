package j$.time.temporal;

/* loaded from: classes2.dex */
public interface l extends m {
    l g(long j, p pVar);

    /* renamed from: h */
    l u(j$.time.h hVar);

    l j(long j, r rVar);

    default l a(long j, r rVar) {
        return j == Long.MIN_VALUE ? j(Long.MAX_VALUE, rVar).j(1L, rVar) : j(-j, rVar);
    }
}
