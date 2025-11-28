package com.facebook.imagepipeline.producers;

import com.ss.ttvideoengine.log.IVideoEventLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/imagepipeline/producers/DelegatingConsumer;", "I", "O", "Lcom/facebook/imagepipeline/producers/oOooOęoOooOၑę;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "consumer", "<init>", "(Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;)V", "", IVideoEventLogger.LOG_CALLBACK_TIME, "", "O0O0oŦO0O0oࢼŦ", "(Ljava/lang/Throwable;)V", "O00ooťO00ooӂť", "()V", "", "progress", "O0Oo0ũO0Oo0ಒũ", "(F)V", "oOoooĚoOoooюĚ", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "O0o0OŮO0o0OࢎŮ", "()Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class DelegatingConsumer<I, O> extends AbstractC4665oOooOoOooO {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final oOOoooOOoo consumer;

    public DelegatingConsumer(oOOoooOOoo consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.consumer = consumer;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
    /* renamed from: O00ooťO00ooӂť */
    public void mo7593O00ooO00oo() {
        this.consumer.mo7769oOooooOooo();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7594O0O0oO0O0o(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.consumer.onFailure(t);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7596O0Oo0O0Oo0(float progress) {
        this.consumer.mo7767oOoOoOoO(progress);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from getter */
    public final oOOoooOOoo getConsumer() {
        return this.consumer;
    }
}
