package com.facebook.imagepipeline.producers;

import com.thinkup.expressad.foundation.o0.on;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p217o0o0o0o0.AbstractRunnableC6397oOooooOooo;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\r\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00172\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\"\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00178TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\"¨\u0006$"}, d2 = {"Lcom/facebook/imagepipeline/producers/StatefulProducerRunnable;", "T", "Lo0o0ƽo0o0Ȋƽ/oOoooĚoOoooюĚ;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "consumer", "Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;", "producerListener", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "producerContext", "", "producerName", "<init>", "(Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;)V", "result", "", "O00ooťO00ooӂť", "(Ljava/lang/Object;)V", "Ljava/lang/Exception;", "e", "O000oŠO000o͗Š", "(Ljava/lang/Exception;)V", "oOOooşoOOooವş", "()V", "", "O0Oo0ũO0Oo0ಒũ", "(Ljava/lang/Object;)Ljava/util/Map;", on.mo, "O0OOoŨO0OOoચŨ", "(Ljava/lang/Exception;)Ljava/util/Map;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;", "O0O0oŦO0O0oࢼŦ", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "Ljava/lang/String;", "()Ljava/util/Map;", "extraMapOnCancellation", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class StatefulProducerRunnable<T> extends AbstractRunnableC6397oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final oOOoooOOoo consumer;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final O0Oo0O0Oo0 producerListener;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final ProducerContext producerContext;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final String producerName;

    public StatefulProducerRunnable(oOOoooOOoo consumer, O0Oo0O0Oo0 producerListener, ProducerContext producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(producerListener, "producerListener");
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        this.consumer = consumer;
        this.producerListener = producerListener;
        this.producerContext = producerContext;
        this.producerName = producerName;
        producerListener.mo7621oOooooOooo(producerContext, producerName);
    }

    @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo7755O000oO000o(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener;
        ProducerContext producerContext = this.producerContext;
        String str = this.producerName;
        o0Oo0O0Oo0.mo7617O0Oo0O0Oo0(producerContext, str, e, o0Oo0O0Oo0.mo7614O00ooO00oo(producerContext, str) ? m7758O0OOoO0OOo(e) : null);
        this.consumer.onFailure(e);
    }

    @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void mo7756O00ooO00oo(Object result) {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener;
        ProducerContext producerContext = this.producerContext;
        String str = this.producerName;
        o0Oo0O0Oo0.mo7616O0OOoO0OOo(producerContext, str, o0Oo0O0Oo0.mo7614O00ooO00oo(producerContext, str) ? m7759O0Oo0O0Oo0(result) : null);
        this.consumer.mo7768oOooOoOooO(result, 1);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Map m7757O0O0oO0O0o() {
        return null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Map m7758O0OOoO0OOo(Exception exception) {
        return null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Map m7759O0Oo0O0Oo0(Object result) {
        return null;
    }

    @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo7760oOOoooOOoo() {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener;
        ProducerContext producerContext = this.producerContext;
        String str = this.producerName;
        o0Oo0O0Oo0.mo7618oOOoooOOoo(producerContext, str, o0Oo0O0Oo0.mo7614O00ooO00oo(producerContext, str) ? m7757O0O0oO0O0o() : null);
        this.consumer.mo7769oOooooOooo();
    }
}
