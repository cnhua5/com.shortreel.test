package com.facebook.imagepipeline.datasource;

import com.facebook.datasource.AbstractC4654oOooOoOooO;
import com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO;
import com.facebook.imagepipeline.producers.O0o00O0o00;
import com.facebook.imagepipeline.producers.Producer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.oOOoooOOoo;
import com.facebook.imagepipeline.request.HasImageRequest;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p274oOo0OoOo0O.InterfaceC6531oOooooOooo;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000e\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B'\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/facebook/imagepipeline/datasource/AbstractProducerToDataSourceAdapter;", "T", "Lcom/facebook/datasource/oOooOęoOooOၑę;", "Lcom/facebook/imagepipeline/request/HasImageRequest;", "Lcom/facebook/imagepipeline/producers/Producer;", "producer", "Lcom/facebook/imagepipeline/producers/O0o00ŬO0o00̹Ŭ;", "settableProducerContext", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "requestListener", "<init>", "(Lcom/facebook/imagepipeline/producers/Producer;Lcom/facebook/imagepipeline/producers/O0o00ŬO0o00̹Ŭ;LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;)V", "result", "", "status", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "producerContext", "", "Oo0oOƆOo0oOࡂƆ", "(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/ProducerContext;)V", "", "", "", "Oo00oƀOo00oરƀ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;)Ljava/util/Map;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "OOoOŽOOoOࣗŽ", "()Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "", "throwable", "Oo0o0ƄOo0o0కƄ", "(Ljava/lang/Throwable;)V", "Oo0OoƃOo0Oo෦ƃ", "()V", "O0OOoŨO0OOoચŨ", "Lcom/facebook/imagepipeline/producers/O0o00ŬO0o00̹Ŭ;", "Oo0OOƂOo0OOஐƂ", "()Lcom/facebook/imagepipeline/producers/O0o00ŬO0o00̹Ŭ;", "O0Oo0ũO0Oo0ಒũ", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "getRequestListener", "()LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractProducerToDataSourceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractProducerToDataSourceAdapter.kt\ncom/facebook/imagepipeline/datasource/AbstractProducerToDataSourceAdapter\n+ 2 FrescoSystrace.kt\ncom/facebook/imagepipeline/systrace/FrescoSystrace\n*L\n1#1,106:1\n40#2,2:107\n40#2,9:109\n40#2,9:118\n44#2,3:127\n40#2,9:130\n40#2,9:139\n48#2:148\n*S KotlinDebug\n*F\n+ 1 AbstractProducerToDataSourceAdapter.kt\ncom/facebook/imagepipeline/datasource/AbstractProducerToDataSourceAdapter\n*L\n95#1:107,2\n97#1:109,9\n100#1:118,9\n95#1:127,3\n97#1:130,9\n100#1:139,9\n95#1:148\n*E\n"})
/* loaded from: classes4.dex */
public abstract class AbstractProducerToDataSourceAdapter<T> extends AbstractC4654oOooOoOooO implements HasImageRequest {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final O0o00O0o00 settableProducerContext;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6531oOooooOooo requestListener;

    public AbstractProducerToDataSourceAdapter(Producer producer, O0o00O0o00 settableProducerContext, InterfaceC6531oOooooOooo requestListener) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        Intrinsics.checkNotNullParameter(settableProducerContext, "settableProducerContext");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        this.settableProducerContext = settableProducerContext;
        this.requestListener = requestListener;
        if (!FrescoSystrace.m7845oOOoooOOoo()) {
            m7206O0Oo0O0Oo0(settableProducerContext.getExtras());
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.mo7619oOoOoOoO(settableProducerContext);
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            } else {
                requestListener.mo7619oOoOoOoO(settableProducerContext);
            }
            if (!FrescoSystrace.m7845oOOoooOOoo()) {
                producer.mo7690oOooOoOooO(m7587OOoOOOoO(), settableProducerContext);
                return;
            }
            FrescoSystrace.m7846oOooOoOooO("AbstractProducerToDataSourceAdapter()->produceResult");
            try {
                producer.mo7690oOooOoOooO(m7587OOoOOOoO(), settableProducerContext);
                Unit unit2 = Unit.INSTANCE;
                return;
            } finally {
            }
        }
        FrescoSystrace.m7846oOooOoOooO("AbstractProducerToDataSourceAdapter()");
        try {
            m7206O0Oo0O0Oo0(settableProducerContext.getExtras());
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    requestListener.mo7619oOoOoOoO(settableProducerContext);
                    Unit unit3 = Unit.INSTANCE;
                    FrescoSystrace.m7847oOooooOooo();
                } finally {
                }
            } else {
                requestListener.mo7619oOoOoOoO(settableProducerContext);
            }
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("AbstractProducerToDataSourceAdapter()->produceResult");
                try {
                    producer.mo7690oOooOoOooO(m7587OOoOOOoO(), settableProducerContext);
                    Unit unit4 = Unit.INSTANCE;
                    FrescoSystrace.m7847oOooooOooo();
                } finally {
                }
            } else {
                producer.mo7690oOooOoOooO(m7587OOoOOOoO(), settableProducerContext);
            }
            Unit unit5 = Unit.INSTANCE;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final oOOoooOOoo m7587OOoOOOoO() {
        return new AbstractC4665oOooOoOooO() { // from class: com.facebook.imagepipeline.datasource.AbstractProducerToDataSourceAdapter$createConsumer$1
            @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
            /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
            public void mo7593O00ooO00oo() {
                this.f9069oOooooOooo.m7590Oo0OoOo0Oo();
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
            /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
            public void mo7594O0O0oO0O0o(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.f9069oOooooOooo.m7591Oo0o0Oo0o0(throwable);
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
            /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
            public void mo7595O0OOoO0OOo(Object newResult, int status) {
                AbstractProducerToDataSourceAdapter abstractProducerToDataSourceAdapter = this.f9069oOooooOooo;
                abstractProducerToDataSourceAdapter.mo7592Oo0oOOo0oO(newResult, status, abstractProducerToDataSourceAdapter.getSettableProducerContext());
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
            /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
            public void mo7596O0Oo0O0Oo0(float progress) {
                this.f9069oOooooOooo.m7209O0o0oO0o0o(progress);
            }
        };
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final Map m7588Oo00oOo00o(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        return producerContext.getExtras();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters and from getter */
    public final O0o00O0o00 getSettableProducerContext() {
        return this.settableProducerContext;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final synchronized void m7590Oo0OoOo0Oo() {
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(m7214oOOoooOOoo());
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m7591Oo0o0Oo0o0(Throwable throwable) {
        if (super.m7207O0o00O0o00(throwable, m7588Oo00oOo00o(this.settableProducerContext))) {
            this.requestListener.mo7615O0O0oO0O0o(this.settableProducerContext, throwable);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public void mo7592Oo0oOOo0oO(Object result, int status, ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        boolean zM7772oOOoooOOoo = AbstractC4665oOooOoOooO.m7772oOOoooOOoo(status);
        if (super.mo7199O0oOoO0oOo(result, zM7772oOOoooOOoo, m7588Oo00oOo00o(producerContext)) && zM7772oOOoooOOoo) {
            this.requestListener.mo7613O000oO000o(this.settableProducerContext);
        }
    }
}
