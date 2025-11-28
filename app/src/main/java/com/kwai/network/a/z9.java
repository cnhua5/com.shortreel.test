package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.e0;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class z9 extends e0.a<String> {
    public final /* synthetic */ CountDownLatch b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(Class cls, n6 n6Var, List list, CountDownLatch countDownLatch) {
        super(cls);
        this.b = countDownLatch;
    }

    @Override // com.kwai.network.a.e0.b
    public void a(e0.c cVar, Exception exc, @NonNull e0.b.a aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("e = ");
        sb.append(exc == null ? "" : exc.toString());
        nd.a("AdExceptionCollector", sb.toString());
        CountDownLatch countDownLatch = this.b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // com.kwai.network.a.e0.b
    public void a(e0.c cVar, Object obj, @NonNull e0.b.a aVar) {
        CountDownLatch countDownLatch = this.b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
