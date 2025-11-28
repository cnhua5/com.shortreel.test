package com.facebook.imagepipeline.producers;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/imagepipeline/producers/ExperimentalThreadHandoffProducerQueueImpl;", "Lcom/facebook/imagepipeline/producers/O0o0OŮO0o0OࢎŮ;", "Ljava/lang/Runnable;", "runnable", "", "oOoooĚoOoooюĚ", "(Ljava/lang/Runnable;)V", "oOooOęoOooOၑę", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "executor", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ExperimentalThreadHandoffProducerQueueImpl implements InterfaceC4664O0o0OO0o0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Executor executor;

    @Override // com.facebook.imagepipeline.producers.InterfaceC4664O0o0OO0o0O
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7715oOooOoOooO(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4664O0o0OO0o0O
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo7716oOooooOooo(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.executor.execute(runnable);
    }
}
