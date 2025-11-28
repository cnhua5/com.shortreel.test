package com.facebook.imagepipeline.producers;

import com.facebook.fresco.middleware.HasExtraData;
import com.facebook.imagepipeline.core.ImagePipelineConfigInterface;
import com.facebook.imagepipeline.request.oOooOoOooO;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/facebook/imagepipeline/producers/ProducerContext;", "Lcom/facebook/fresco/middleware/HasExtraData;", "Lcom/facebook/imagepipeline/producers/ProducerContextCallbacks;", "callbacks", "", "O0ooŵO0ooॷŵ", "(Lcom/facebook/imagepipeline/producers/ProducerContextCallbacks;)V", "", "origin", "subcategory", "OOOoźOOOoօź", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "O0o00ŬO0o00̹Ŭ", "()Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "getId", "()Ljava/lang/String;", "id", "Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;", "O0OooūO0Oooېū", "()Lcom/facebook/imagepipeline/producers/O0Oo0ũO0Oo0ಒũ;", "producerListener", "", "oOoooĚoOoooюĚ", "()Ljava/lang/Object;", "callerContext", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "Oo0oOƆOo0oOࡂƆ", "()Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "lowestPermittedRequestLevel", "", "Oo0OOƂOo0OOஐƂ", "()Z", "isPrefetch", "Oo00oƀOo00oરƀ", "isIntermediateResultExpected", "Lcom/facebook/imagepipeline/core/ImagePipelineConfigInterface;", "oOOooşoOOooವş", "()Lcom/facebook/imagepipeline/core/ImagePipelineConfigInterface;", "imagePipelineConfig", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ProducerContext extends HasExtraData {
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    O0Oo0O0Oo0 mo7745O0OooO0Ooo();

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    oOooOoOooO mo7746O0o00O0o00();

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    void mo7747O0ooO0oo(ProducerContextCallbacks callbacks);

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    void mo7748OOOoOOOo(String origin, String subcategory);

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    boolean mo7749Oo00oOo00o();

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    boolean mo7750Oo0OOOo0OO();

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    oOooOoOooO.oOoOoOoO mo7751Oo0oOOo0oO();

    String getId();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    ImagePipelineConfigInterface mo7752oOOoooOOoo();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    Object mo7753oOooooOooo();
}
