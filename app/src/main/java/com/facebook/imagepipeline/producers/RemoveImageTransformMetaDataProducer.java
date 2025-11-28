package com.facebook.imagepipeline.producers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;
import p273oOo00oOo00.O0OOoO0OOo;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\tJ+\u0010\t\u001a\u00020\b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/producers/RemoveImageTransformMetaDataProducer;", "Lcom/facebook/imagepipeline/producers/Producer;", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Lcom/facebook/common/memory/PooledByteBuffer;", "Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;", "consumer", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "context", "", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/producers/oOOooşoOOooವş;Lcom/facebook/imagepipeline/producers/ProducerContext;)V", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/producers/Producer;", "inputProducer", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RemoveImageTransformMetaDataProducer implements Producer<AbstractC6435oOooOoOooO> {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Producer inputProducer;

    /* renamed from: com.facebook.imagepipeline.producers.RemoveImageTransformMetaDataProducer$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO extends DelegatingConsumer {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ RemoveImageTransformMetaDataProducer f9208oOoOoOoO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(RemoveImageTransformMetaDataProducer removeImageTransformMetaDataProducer, oOOoooOOoo consumer) {
            super(consumer);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            this.f9208oOoOoOoO = removeImageTransformMetaDataProducer;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4665oOooOoOooO
        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7595O0OOoO0OOo(O0OOoO0OOo o0OOoO0OOo, int i) {
            AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM18126O0o00O0o00 = null;
            try {
                if (O0OOoO0OOo.m18123OoooOooo(o0OOoO0OOo) && o0OOoO0OOo != null) {
                    abstractC6435oOooOoOooOM18126O0o00O0o00 = o0OOoO0OOo.m18126O0o00O0o00();
                }
                getConsumer().mo7768oOooOoOooO(abstractC6435oOooOoOooOM18126O0o00O0o00, i);
                AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM18126O0o00O0o00);
            } catch (Throwable th) {
                AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM18126O0o00O0o00);
                throw th;
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    /* renamed from: oOooOęoOooOၑę */
    public void mo7690oOooOoOooO(oOOoooOOoo consumer, ProducerContext context) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.inputProducer.mo7690oOooOoOooO(new oOooOoOooO(this, consumer), context);
    }
}
