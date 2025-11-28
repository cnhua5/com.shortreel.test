package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.oOooOoOooO;
import java.io.FileInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p273oOo00oOo00.O0OOoO0OOo;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/imagepipeline/producers/LocalFileFetchProducer;", "Lcom/facebook/imagepipeline/producers/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "", "O000oŠO000o͗Š", "()Ljava/lang/String;", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LocalFileFetchProducer extends O0OOoO0OOo {
    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: O000oŠO000o͗Š */
    public String mo7717O000oO000o() {
        return "LocalFileFetchProducer";
    }

    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public O0OOoO0OOo mo7719oOoOoOoO(oOooOoOooO imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        return m7739oOOoooOOoo(new FileInputStream(imageRequest.m7834O0ooO0oo().toString()), (int) imageRequest.m7834O0ooO0oo().length());
    }
}
