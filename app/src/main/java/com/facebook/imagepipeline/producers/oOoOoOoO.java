package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.systrace.FrescoSystrace;

/* renamed from: com.facebook.imagepipeline.producers.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO implements Producer {
    @Override // com.facebook.imagepipeline.producers.Producer
    /* renamed from: oOooOęoOooOၑę */
    public void mo7690oOooOoOooO(oOOoooOOoo oooooooooo, ProducerContext producerContext) {
        try {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("BitmapMemoryCacheProducer#produceResults");
            }
            producerContext.mo7745O0OooO0Ooo().mo7621oOooooOooo(producerContext, mo7683oOooooOooo());
            producerContext.mo7746O0o00O0o00();
            producerContext.mo7753oOooooOooo();
            throw null;
        } catch (Throwable th) {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract String mo7683oOooooOooo();
}
