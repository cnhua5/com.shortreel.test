package com.facebook.imagepipeline.producers;

import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ;\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0018\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011JE\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0018\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0018\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J)\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/facebook/imagepipeline/producers/InternalProducerListener;", "Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;", "Lcom/facebook/imagepipeline/producers/O0OooūO0Oooېū;", "producerListener", "producerListener2", "<init>", "(Lcom/facebook/imagepipeline/producers/O0OooūO0Oooېū;Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;)V", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "context", "", "producerName", "", "oOoooĚoOoooюĚ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;)V", "", "extraMap", "O0OOoŨO0OOoચŨ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Ljava/util/Map;)V", "", IVideoEventLogger.LOG_CALLBACK_TIME, "O0Oo0ũO0Oo0ಒũ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "oOOooşoOOooವş", "", "successful", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Z)V", "O00ooťO00ooӂť", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;)Z", "Lcom/facebook/imagepipeline/producers/O0OooūO0Oooېū;", "getProducerListener", "()Lcom/facebook/imagepipeline/producers/O0OooūO0Oooېū;", "Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;", "getProducerListener2", "()Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public class InternalProducerListener implements O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC4663O0OooO0Ooo producerListener;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final O0Oo0O0Oo0 producerListener2;

    public InternalProducerListener(InterfaceC4663O0OooO0Ooo interfaceC4663O0OooO0Ooo, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.producerListener = interfaceC4663O0OooO0Ooo;
        this.producerListener2 = o0Oo0O0Oo0;
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo7614O00ooO00oo(ProducerContext context, String producerName) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4663O0OooO0Ooo interfaceC4663O0OooO0Ooo = this.producerListener;
        Boolean boolValueOf = interfaceC4663O0OooO0Ooo != null ? Boolean.valueOf(interfaceC4663O0OooO0Ooo.mo7604O000oO000o(context.getId())) : null;
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener2;
            boolValueOf = o0Oo0O0Oo0 != null ? Boolean.valueOf(o0Oo0O0Oo0.mo7614O00ooO00oo(context, producerName)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo7616O0OOoO0OOo(ProducerContext context, String producerName, Map extraMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4663O0OooO0Ooo interfaceC4663O0OooO0Ooo = this.producerListener;
        if (interfaceC4663O0OooO0Ooo != null) {
            interfaceC4663O0OooO0Ooo.mo7605O00ooO00oo(context.getId(), producerName, extraMap);
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener2;
        if (o0Oo0O0Oo0 != null) {
            o0Oo0O0Oo0.mo7616O0OOoO0OOo(context, producerName, extraMap);
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7617O0Oo0O0Oo0(ProducerContext context, String producerName, Throwable t, Map extraMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4663O0OooO0Ooo interfaceC4663O0OooO0Ooo = this.producerListener;
        if (interfaceC4663O0OooO0Ooo != null) {
            interfaceC4663O0OooO0Ooo.mo7610oOoOoOoO(context.getId(), producerName, t, extraMap);
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener2;
        if (o0Oo0O0Oo0 != null) {
            o0Oo0O0Oo0.mo7617O0Oo0O0Oo0(context, producerName, t, extraMap);
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOOooşoOOooವş */
    public void mo7618oOOoooOOoo(ProducerContext context, String producerName, Map extraMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4663O0OooO0Ooo interfaceC4663O0OooO0Ooo = this.producerListener;
        if (interfaceC4663O0OooO0Ooo != null) {
            interfaceC4663O0OooO0Ooo.mo7606O0O0oO0O0o(context.getId(), producerName, extraMap);
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener2;
        if (o0Oo0O0Oo0 != null) {
            o0Oo0O0Oo0.mo7618oOOoooOOoo(context, producerName, extraMap);
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public void mo7620oOooOoOooO(ProducerContext context, String producerName, boolean successful) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4663O0OooO0Ooo interfaceC4663O0OooO0Ooo = this.producerListener;
        if (interfaceC4663O0OooO0Ooo != null) {
            interfaceC4663O0OooO0Ooo.mo7607O0OOoO0OOo(context.getId(), producerName, successful);
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener2;
        if (o0Oo0O0Oo0 != null) {
            o0Oo0O0Oo0.mo7620oOooOoOooO(context, producerName, successful);
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo7621oOooooOooo(ProducerContext context, String producerName) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC4663O0OooO0Ooo interfaceC4663O0OooO0Ooo = this.producerListener;
        if (interfaceC4663O0OooO0Ooo != null) {
            interfaceC4663O0OooO0Ooo.mo7611oOooOoOooO(context.getId(), producerName);
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.producerListener2;
        if (o0Oo0O0Oo0 != null) {
            o0Oo0O0Oo0.mo7621oOooooOooo(context, producerName);
        }
    }
}
