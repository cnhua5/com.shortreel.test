package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import com.facebook.imagepipeline.request.oOooOoOooO;
import java.io.FileNotFoundException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p273oOo00oOo00.O0OOoO0OOo;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/producers/QualifiedResourceFetchProducer;", "Lcom/facebook/imagepipeline/producers/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "", "O000oŠO000o͗Š", "()Ljava/lang/String;", "Landroid/content/ContentResolver;", "Landroid/content/ContentResolver;", "contentResolver", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class QualifiedResourceFetchProducer extends O0OOoO0OOo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final ContentResolver contentResolver;

    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: O000oŠO000o͗Š */
    public String mo7717O000oO000o() {
        return "QualifiedResourceFetchProducer";
    }

    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public O0OOoO0OOo mo7719oOoOoOoO(oOooOoOooO imageRequest) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        InputStream inputStreamOpenInputStream = this.contentResolver.openInputStream(imageRequest.m7833O0oooO0ooo());
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException("ContentResolver returned null InputStream");
        }
        O0OOoO0OOo o0OOoO0OOoM7739oOOoooOOoo = m7739oOOoooOOoo(inputStreamOpenInputStream, -1);
        Intrinsics.checkNotNullExpressionValue(o0OOoO0OOoM7739oOOoooOOoo, "getEncodedImage(...)");
        return o0OOoO0OOoM7739oOOoooOOoo;
    }
}
