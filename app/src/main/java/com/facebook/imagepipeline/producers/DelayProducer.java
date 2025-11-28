package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.oOooOoOooO;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/facebook/imagepipeline/producers/DelayProducer;", "Lcom/facebook/imagepipeline/producers/Producer;", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "consumer", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "context", "", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;Lcom/facebook/imagepipeline/producers/ProducerContext;)V", "Lcom/facebook/imagepipeline/producers/Producer;", "inputProducer", "Ljava/util/concurrent/ScheduledExecutorService;", "oOoooĚoOoooюĚ", "Ljava/util/concurrent/ScheduledExecutorService;", "backgroundTasksExecutor", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DelayProducer implements Producer<AbstractC6435oOooOoOooO> {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Producer inputProducer;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final ScheduledExecutorService backgroundTasksExecutor;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final void m7712oOoOoOoO(DelayProducer this$0, oOOoooOOoo consumer, ProducerContext context) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(consumer, "$consumer");
        Intrinsics.checkNotNullParameter(context, "$context");
        this$0.inputProducer.mo7690oOooOoOooO(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    /* renamed from: oOooOęoOooOၑę */
    public void mo7690oOooOoOooO(final oOOoooOOoo consumer, final ProducerContext context) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        oOooOoOooO ooooooooooMo7746O0o00O0o00 = context.mo7746O0o00O0o00();
        ScheduledExecutorService scheduledExecutorService = this.backgroundTasksExecutor;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.schedule(new Runnable() { // from class: com.facebook.imagepipeline.producers.O00ooťO00ooӂť
                @Override // java.lang.Runnable
                public final void run() {
                    DelayProducer.m7712oOoOoOoO(this.f9177oOOoooOOoo, consumer, context);
                }
            }, ooooooooooMo7746O0o00O0o00.m7837oOOoooOOoo(), TimeUnit.MILLISECONDS);
        } else {
            this.inputProducer.mo7690oOooOoOooO(consumer, context);
        }
    }
}
