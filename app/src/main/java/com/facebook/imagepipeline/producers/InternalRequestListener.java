package com.facebook.imagepipeline.producers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p274oOo0OoOo0O.InterfaceC6531oOooooOooo;
import p274oOo0OoOo0O.oOoOoOoO;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/facebook/imagepipeline/producers/InternalRequestListener;", "Lcom/facebook/imagepipeline/producers/InternalProducerListener;", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;", "requestListener", "requestListener2", "<init>", "(LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;)V", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "producerContext", "", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/producers/ProducerContext;)V", "O000oŠO000o͗Š", "", "throwable", "O0O0oŦO0O0oࢼŦ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/Throwable;)V", "LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;", "oOOooşoOOooವş", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InternalRequestListener extends InternalProducerListener implements InterfaceC6531oOooooOooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6531oOooooOooo requestListener2;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final oOoOoOoO requestListener;

    public InternalRequestListener(oOoOoOoO oooooooo, InterfaceC6531oOooooOooo interfaceC6531oOooooOooo) {
        super(oooooooo, interfaceC6531oOooooOooo);
        this.requestListener = oooooooo;
        this.requestListener2 = interfaceC6531oOooooOooo;
    }

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: O000oŠO000o͗Š */
    public void mo7613O000oO000o(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        oOoOoOoO oooooooo = this.requestListener;
        if (oooooooo != null) {
            oooooooo.mo7612oOooooOooo(producerContext.mo7746O0o00O0o00(), producerContext.getId(), producerContext.mo7750Oo0OOOo0OO());
        }
        InterfaceC6531oOooooOooo interfaceC6531oOooooOooo = this.requestListener2;
        if (interfaceC6531oOooooOooo != null) {
            interfaceC6531oOooooOooo.mo7613O000oO000o(producerContext);
        }
    }

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7615O0O0oO0O0o(ProducerContext producerContext, Throwable throwable) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        oOoOoOoO oooooooo = this.requestListener;
        if (oooooooo != null) {
            oooooooo.mo7608O0Oo0O0Oo0(producerContext.mo7746O0o00O0o00(), producerContext.getId(), throwable, producerContext.mo7750Oo0OOOo0OO());
        }
        InterfaceC6531oOooooOooo interfaceC6531oOooooOooo = this.requestListener2;
        if (interfaceC6531oOooooOooo != null) {
            interfaceC6531oOooooOooo.mo7615O0O0oO0O0o(producerContext, throwable);
        }
    }

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7619oOoOoOoO(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        oOoOoOoO oooooooo = this.requestListener;
        if (oooooooo != null) {
            oooooooo.mo7609oOOoooOOoo(producerContext.mo7746O0o00O0o00(), producerContext.mo7753oOooooOooo(), producerContext.getId(), producerContext.mo7750Oo0OOOo0OO());
        }
        InterfaceC6531oOooooOooo interfaceC6531oOooooOooo = this.requestListener2;
        if (interfaceC6531oOooooOooo != null) {
            interfaceC6531oOooooOooo.mo7619oOoOoOoO(producerContext);
        }
    }
}
