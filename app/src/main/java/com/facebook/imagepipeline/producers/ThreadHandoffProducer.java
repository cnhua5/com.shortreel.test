package com.facebook.imagepipeline.producers;

import android.os.Looper;
import com.facebook.imagepipeline.instrumentation.FrescoInstrumenter;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0013J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/facebook/imagepipeline/producers/ThreadHandoffProducer;", "T", "Lcom/facebook/imagepipeline/producers/Producer;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "consumer", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "context", "", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;Lcom/facebook/imagepipeline/producers/ProducerContext;)V", "Lcom/facebook/imagepipeline/producers/Producer;", "oOoooĚoOoooюĚ", "()Lcom/facebook/imagepipeline/producers/Producer;", "inputProducer", "Lcom/facebook/imagepipeline/producers/O0o0OŮO0o0OࢎŮ;", "Lcom/facebook/imagepipeline/producers/O0o0OŮO0o0OࢎŮ;", "oOoOŞoOoO๓Ş", "()Lcom/facebook/imagepipeline/producers/O0o0OŮO0o0OࢎŮ;", "threadHandoffProducerQueue", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThreadHandoffProducer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadHandoffProducer.kt\ncom/facebook/imagepipeline/producers/ThreadHandoffProducer\n+ 2 FrescoSystrace.kt\ncom/facebook/imagepipeline/systrace/FrescoSystrace\n*L\n1#1,72:1\n40#2,9:73\n*S KotlinDebug\n*F\n+ 1 ThreadHandoffProducer.kt\ncom/facebook/imagepipeline/producers/ThreadHandoffProducer\n*L\n22#1:73,9\n*E\n"})
/* loaded from: classes4.dex */
public final class ThreadHandoffProducer<T> implements Producer<T> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Producer inputProducer;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC4664O0o0OO0o0O threadHandoffProducerQueue;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/producers/ThreadHandoffProducer$Companion;", "", "<init>", "()V", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "context", "", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/producers/ProducerContext;)Ljava/lang/String;", "", "oOOooşoOOooವş", "(Lcom/facebook/imagepipeline/producers/ProducerContext;)Z", "PRODUCER_NAME", "Ljava/lang/String;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final boolean m7765oOOoooOOoo(ProducerContext context) {
            return context.mo7752oOOoooOOoo().getExperiments().getHandOffOnUiThreadOnly() && Looper.getMainLooper().getThread() != Thread.currentThread();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final String m7766oOoOoOoO(ProducerContext context) {
            if (!FrescoInstrumenter.m7602oOooooOooo()) {
                return null;
            }
            return "ThreadHandoffProducer_produceResults_" + context.getId();
        }

        private Companion() {
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
    public final InterfaceC4664O0o0OO0o0O getThreadHandoffProducerQueue() {
        return this.threadHandoffProducerQueue;
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    /* renamed from: oOooOęoOooOၑę */
    public void mo7690oOooOoOooO(final oOOoooOOoo consumer, final ProducerContext context) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!FrescoSystrace.m7845oOOoooOOoo()) {
            final O0Oo0O0Oo0 o0Oo0O0Oo0Mo7745O0OooO0Ooo = context.mo7745O0OooO0Ooo();
            Companion companion = INSTANCE;
            if (companion.m7765oOOoooOOoo(context)) {
                o0Oo0O0Oo0Mo7745O0OooO0Ooo.mo7621oOooooOooo(context, "BackgroundThreadHandoffProducer");
                o0Oo0O0Oo0Mo7745O0OooO0Ooo.mo7616O0OOoO0OOo(context, "BackgroundThreadHandoffProducer", null);
                this.inputProducer.mo7690oOooOoOooO(consumer, context);
                return;
            } else {
                final StatefulProducerRunnable<T> statefulProducerRunnable = new StatefulProducerRunnable<T>(o0Oo0O0Oo0Mo7745O0OooO0Ooo, context, this) { // from class: com.facebook.imagepipeline.producers.ThreadHandoffProducer$produceResults$1$statefulRunnable$1

                    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
                    public final /* synthetic */ O0Oo0O0Oo0 f9218O0OooO0Ooo;

                    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
                    public final /* synthetic */ ProducerContext f9219O0o00O0o00;

                    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
                    public final /* synthetic */ ThreadHandoffProducer f9220O0o0OO0o0O;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.f9217O0Oo0O0Oo0, o0Oo0O0Oo0Mo7745O0OooO0Ooo, context, "BackgroundThreadHandoffProducer");
                        this.f9218O0OooO0Ooo = o0Oo0O0Oo0Mo7745O0OooO0Ooo;
                        this.f9219O0o00O0o00 = context;
                        this.f9220O0o0OO0o0O = this;
                    }

                    @Override // com.facebook.imagepipeline.producers.StatefulProducerRunnable, p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
                    /* renamed from: O00ooťO00ooӂť */
                    public void mo7756O00ooO00oo(Object ignored) {
                        this.f9218O0OooO0Ooo.mo7616O0OOoO0OOo(this.f9219O0o00O0o00, "BackgroundThreadHandoffProducer", null);
                        this.f9220O0o0OO0o0O.getInputProducer().mo7690oOooOoOooO(this.f9217O0Oo0O0Oo0, this.f9219O0o00O0o00);
                    }

                    @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
                    /* renamed from: oOoOŞoOoO๓Ş */
                    public Object mo7743oOoOoOoO() {
                        return null;
                    }

                    @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
                    /* renamed from: oOoooĚoOoooюĚ */
                    public void mo7744oOooooOooo(Object ignored) {
                    }
                };
                context.mo7747O0ooO0oo(new BaseProducerContextCallbacks() { // from class: com.facebook.imagepipeline.producers.ThreadHandoffProducer$produceResults$1$1
                    @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
                    /* renamed from: oOooOęoOooOၑę */
                    public void mo7682oOooOoOooO() {
                        statefulProducerRunnable.m17073oOooOoOooO();
                        this.getThreadHandoffProducerQueue().mo7715oOooOoOooO(statefulProducerRunnable);
                    }
                });
                this.threadHandoffProducerQueue.mo7716oOooooOooo(FrescoInstrumenter.m7601oOooOoOooO(statefulProducerRunnable, companion.m7766oOoOoOoO(context)));
                return;
            }
        }
        FrescoSystrace.m7846oOooOoOooO("ThreadHandoffProducer#produceResults");
        try {
            final O0Oo0O0Oo0 o0Oo0O0Oo0Mo7745O0OooO0Ooo2 = context.mo7745O0OooO0Ooo();
            Companion companion2 = INSTANCE;
            if (companion2.m7765oOOoooOOoo(context)) {
                o0Oo0O0Oo0Mo7745O0OooO0Ooo2.mo7621oOooooOooo(context, "BackgroundThreadHandoffProducer");
                o0Oo0O0Oo0Mo7745O0OooO0Ooo2.mo7616O0OOoO0OOo(context, "BackgroundThreadHandoffProducer", null);
                this.inputProducer.mo7690oOooOoOooO(consumer, context);
            } else {
                final StatefulProducerRunnable<T> statefulProducerRunnable2 = new StatefulProducerRunnable<T>(o0Oo0O0Oo0Mo7745O0OooO0Ooo2, context, this) { // from class: com.facebook.imagepipeline.producers.ThreadHandoffProducer$produceResults$1$statefulRunnable$1

                    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
                    public final /* synthetic */ O0Oo0O0Oo0 f9218O0OooO0Ooo;

                    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
                    public final /* synthetic */ ProducerContext f9219O0o00O0o00;

                    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
                    public final /* synthetic */ ThreadHandoffProducer f9220O0o0OO0o0O;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.f9217O0Oo0O0Oo0, o0Oo0O0Oo0Mo7745O0OooO0Ooo2, context, "BackgroundThreadHandoffProducer");
                        this.f9218O0OooO0Ooo = o0Oo0O0Oo0Mo7745O0OooO0Ooo2;
                        this.f9219O0o00O0o00 = context;
                        this.f9220O0o0OO0o0O = this;
                    }

                    @Override // com.facebook.imagepipeline.producers.StatefulProducerRunnable, p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
                    /* renamed from: O00ooťO00ooӂť */
                    public void mo7756O00ooO00oo(Object ignored) {
                        this.f9218O0OooO0Ooo.mo7616O0OOoO0OOo(this.f9219O0o00O0o00, "BackgroundThreadHandoffProducer", null);
                        this.f9220O0o0OO0o0O.getInputProducer().mo7690oOooOoOooO(this.f9217O0Oo0O0Oo0, this.f9219O0o00O0o00);
                    }

                    @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
                    /* renamed from: oOoOŞoOoO๓Ş */
                    public Object mo7743oOoOoOoO() {
                        return null;
                    }

                    @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
                    /* renamed from: oOoooĚoOoooюĚ */
                    public void mo7744oOooooOooo(Object ignored) {
                    }
                };
                context.mo7747O0ooO0oo(new BaseProducerContextCallbacks() { // from class: com.facebook.imagepipeline.producers.ThreadHandoffProducer$produceResults$1$1
                    @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
                    /* renamed from: oOooOęoOooOၑę */
                    public void mo7682oOooOoOooO() {
                        statefulProducerRunnable2.m17073oOooOoOooO();
                        this.getThreadHandoffProducerQueue().mo7715oOooOoOooO(statefulProducerRunnable2);
                    }
                });
                this.threadHandoffProducerQueue.mo7716oOooooOooo(FrescoInstrumenter.m7601oOooOoOooO(statefulProducerRunnable2, companion2.m7766oOoOoOoO(context)));
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            FrescoSystrace.m7847oOooooOooo();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
    public final Producer getInputProducer() {
        return this.inputProducer;
    }
}
