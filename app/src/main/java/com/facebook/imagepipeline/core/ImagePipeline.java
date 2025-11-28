package com.facebook.imagepipeline.core;

import com.facebook.callercontext.CallerContextVerifier;
import com.facebook.datasource.InterfaceC4656oOooooOooo;
import com.facebook.imagepipeline.producers.InternalRequestListener;
import com.facebook.imagepipeline.producers.O0o00O0o00;
import com.facebook.imagepipeline.producers.Producer;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.oOooOoOooO;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p274oOo0OoOo0O.InterfaceC6531oOooooOooo;
import p274oOo0OoOo0O.oOoOoOoO;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u0001:\u00017Jc\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u000f\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011Jw\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u000f\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017JQ\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00040\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00040\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00040\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b \u0010!R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0016\u00101\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00100R\u0017\u00106\u001a\u0002028\u0006¢\u0006\f\n\u0004\b \u00103\u001a\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/facebook/imagepipeline/core/ImagePipeline;", "", "T", "Lcom/facebook/imagepipeline/producers/Producer;", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "producerSequence", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "lowestPermittedRequestLevelOnSubmit", "callerContext", "LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;", "requestListener", "", "uiComponentId", "Lcom/facebook/datasource/oOoooĚoOoooюĚ;", "O0O0oŦO0O0oࢼŦ", "(Lcom/facebook/imagepipeline/producers/Producer;Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;Ljava/lang/Object;LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;Ljava/lang/String;)Lcom/facebook/datasource/oOoooĚoOoooюĚ;", "", "extras", "O0OOoŨO0OOoચŨ", "(Lcom/facebook/imagepipeline/producers/Producer;Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;Ljava/lang/Object;LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;Ljava/lang/String;Ljava/util/Map;)Lcom/facebook/datasource/oOoooĚoOoooюĚ;", "O000oŠO000o͗Š", "()Ljava/lang/String;", "LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoOŞoOoO๓Ş;LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;Ljava/lang/String;)Lcom/facebook/datasource/oOoooĚoOoooюĚ;", "Lcom/facebook/common/memory/PooledByteBuffer;", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Ljava/lang/Object;)Lcom/facebook/datasource/oOoooĚoOoooюĚ;", "oOOooşoOOooವş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;Ljava/lang/Object;LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;)Lcom/facebook/datasource/oOoooĚoOoooюĚ;", "O00ooťO00ooӂť", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;)LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;", "Lcom/facebook/imagepipeline/core/ProducerSequenceFactory;", "Lcom/facebook/imagepipeline/core/ProducerSequenceFactory;", "getProducerSequenceFactory", "()Lcom/facebook/imagepipeline/core/ProducerSequenceFactory;", "producerSequenceFactory", "oOoooĚoOoooюĚ", "LoOo0OǨoOo0OకǨ/oOoOŞoOoO๓Ş;", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "requestListener2", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "idCounter", "Lcom/facebook/callercontext/CallerContextVerifier;", "Lcom/facebook/callercontext/CallerContextVerifier;", "callerContextVerifier", "Lcom/facebook/imagepipeline/core/ImagePipelineConfigInterface;", "Lcom/facebook/imagepipeline/core/ImagePipelineConfigInterface;", "getConfig", "()Lcom/facebook/imagepipeline/core/ImagePipelineConfigInterface;", m.nno, "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImagePipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePipeline.kt\ncom/facebook/imagepipeline/core/ImagePipeline\n+ 2 FrescoSystrace.kt\ncom/facebook/imagepipeline/systrace/FrescoSystrace\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1154:1\n40#2,9:1155\n40#2,9:1164\n40#2,9:1180\n40#2,9:1189\n40#2,9:1198\n40#2,9:1207\n216#3,2:1173\n216#3,2:1175\n216#3,2:1178\n1#4:1177\n*S KotlinDebug\n*F\n+ 1 ImagePipeline.kt\ncom/facebook/imagepipeline/core/ImagePipeline\n*L\n418#1:1155,9\n550#1:1164,9\n902#1:1180,9\n967#1:1189,9\n1005#1:1198,9\n1039#1:1207,9\n610#1:1173,2\n638#1:1175,2\n768#1:1178,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ImagePipeline {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final CancellationException f9012O0O0oO0O0o = new CancellationException("Prefetching is not enabled");

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final CancellationException f9013O0OOoO0OOo = new CancellationException("ImageRequest is null");

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final CancellationException f9014O0Oo0O0Oo0 = new CancellationException("Modified URL is null");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final CallerContextVerifier callerContextVerifier;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final ImagePipelineConfigInterface config;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final AtomicLong idCounter;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final InterfaceC6531oOooooOooo requestListener2;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final ProducerSequenceFactory producerSequenceFactory;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final oOoOoOoO requestListener;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[oOooOoOooO.oOooooOooo.values().length];
            try {
                iArr[oOooOoOooO.oOooooOooo.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oOooOoOooO.oOooooOooo.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[oOooOoOooO.oOooooOooo.DYNAMIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ InterfaceC4656oOooooOooo m7540oOooooOooo(ImagePipeline imagePipeline, oOooOoOooO oooooooooo, Object obj, oOooOoOooO.oOoOoOoO oooooooo, oOoOoOoO oooooooo2, String str, int i, Object obj2) {
        if ((i & 4) != 0) {
            oooooooo = null;
        }
        if ((i & 8) != 0) {
            oooooooo2 = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return imagePipeline.m7547oOooOoOooO(oooooooooo, obj, oooooooo, oooooooo2, str);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String m7541O000oO000o() {
        return String.valueOf(this.idCounter.getAndIncrement());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final oOoOoOoO m7542O00ooO00oo(oOooOoOooO imageRequest, oOoOoOoO requestListener) {
        if (imageRequest != null) {
            return requestListener == null ? imageRequest.m7829O0oO0O0oO0() == null ? this.requestListener : new p274oOo0OoOo0O.oOooOoOooO(this.requestListener, imageRequest.m7829O0oO0O0oO0()) : imageRequest.m7829O0oO0O0oO0() == null ? new p274oOo0OoOo0O.oOooOoOooO(this.requestListener, requestListener) : new p274oOo0OoOo0O.oOooOoOooO(this.requestListener, requestListener, imageRequest.m7829O0oO0O0oO0());
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final InterfaceC4656oOooooOooo m7543O0O0oO0O0o(Producer producerSequence, oOooOoOooO imageRequest, oOooOoOooO.oOoOoOoO lowestPermittedRequestLevelOnSubmit, Object callerContext, oOoOoOoO requestListener, String uiComponentId) {
        return m7544O0OOoO0OOo(producerSequence, imageRequest, lowestPermittedRequestLevelOnSubmit, callerContext, requestListener, uiComponentId, null);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC4656oOooooOooo m7544O0OOoO0OOo(Producer producerSequence, oOooOoOooO imageRequest, oOooOoOooO.oOoOoOoO lowestPermittedRequestLevelOnSubmit, Object callerContext, oOoOoOoO requestListener, String uiComponentId, Map extras) {
        InterfaceC4656oOooooOooo interfaceC4656oOooooOoooM7200oOooOoOooO;
        if (!FrescoSystrace.m7845oOOoooOOoo()) {
            InternalRequestListener internalRequestListener = new InternalRequestListener(m7542O00ooO00oo(imageRequest, requestListener), this.requestListener2);
            CallerContextVerifier callerContextVerifier = this.callerContextVerifier;
            if (callerContextVerifier != null) {
                callerContextVerifier.m7173oOooOoOooO(callerContext, false);
            }
            try {
                oOooOoOooO.oOoOoOoO ooooooooM7841oOooOoOooO = oOooOoOooO.oOoOoOoO.m7841oOooOoOooO(imageRequest.m7825O0OooO0Ooo(), lowestPermittedRequestLevelOnSubmit);
                Intrinsics.checkNotNullExpressionValue(ooooooooM7841oOooOoOooO, "getMax(...)");
                O0o00O0o00 o0o00O0o00 = new O0o00O0o00(imageRequest, m7541O000oO000o(), uiComponentId, internalRequestListener, callerContext, ooooooooM7841oOooOoOooO, false, imageRequest.m7828O0o0oO0o0o() || !p230o0ooOo0ooO.oOoOoOoO.m17353O0OooO0Ooo(imageRequest.m7833O0oooO0ooo()), imageRequest.m7827O0o0OO0o0O(), this.config);
                o0o00O0o00.mo7400O0oO0O0oO0(extras);
                return p265oOOo0oOOo0.oOooOoOooO.m18080OoO0oOoO0o(producerSequence, o0o00O0o00, internalRequestListener);
            } catch (Exception e) {
                return com.facebook.datasource.oOoOoOoO.m7200oOooOoOooO(e);
            }
        }
        FrescoSystrace.m7846oOooOoOooO("ImagePipeline#submitFetchRequest");
        try {
            InternalRequestListener internalRequestListener2 = new InternalRequestListener(m7542O00ooO00oo(imageRequest, requestListener), this.requestListener2);
            CallerContextVerifier callerContextVerifier2 = this.callerContextVerifier;
            if (callerContextVerifier2 != null) {
                callerContextVerifier2.m7173oOooOoOooO(callerContext, false);
            }
            try {
                oOooOoOooO.oOoOoOoO ooooooooM7841oOooOoOooO2 = oOooOoOooO.oOoOoOoO.m7841oOooOoOooO(imageRequest.m7825O0OooO0Ooo(), lowestPermittedRequestLevelOnSubmit);
                Intrinsics.checkNotNullExpressionValue(ooooooooM7841oOooOoOooO2, "getMax(...)");
                O0o00O0o00 o0o00O0o002 = new O0o00O0o00(imageRequest, m7541O000oO000o(), uiComponentId, internalRequestListener2, callerContext, ooooooooM7841oOooOoOooO2, false, imageRequest.m7828O0o0oO0o0o() || !p230o0ooOo0ooO.oOoOoOoO.m17353O0OooO0Ooo(imageRequest.m7833O0oooO0ooo()), imageRequest.m7827O0o0OO0o0O(), this.config);
                o0o00O0o002.mo7400O0oO0O0oO0(extras);
                interfaceC4656oOooooOoooM7200oOooOoOooO = p265oOOo0oOOo0.oOooOoOooO.m18080OoO0oOoO0o(producerSequence, o0o00O0o002, internalRequestListener2);
            } catch (Exception e2) {
                interfaceC4656oOooooOoooM7200oOooOoOooO = com.facebook.datasource.oOoOoOoO.m7200oOooOoOooO(e2);
            }
            FrescoSystrace.m7847oOooooOooo();
            return interfaceC4656oOooooOoooM7200oOooOoOooO;
        } catch (Throwable th) {
            FrescoSystrace.m7847oOooooOooo();
            throw th;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC4656oOooooOooo m7545oOOoooOOoo(oOooOoOooO imageRequest, Object callerContext, oOoOoOoO requestListener) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (imageRequest.m7833O0oooO0ooo() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        try {
            Producer producerM7563O00ooO00oo = this.producerSequenceFactory.m7563O00ooO00oo(imageRequest);
            if (imageRequest.m7830O0oOOO0oOO() != null) {
                imageRequest = ImageRequestBuilder.m7776oOooooOooo(imageRequest).m7809Oooo0Oooo0(null).m7818oOooOoOooO();
            }
            return m7544O0OOoO0OOo(producerM7563O00ooO00oo, imageRequest, oOooOoOooO.oOoOoOoO.FULL_FETCH, callerContext, requestListener, null, null);
        } catch (Exception e) {
            return com.facebook.datasource.oOoOoOoO.m7200oOooOoOooO(e);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC4656oOooooOooo m7546oOoOoOoO(oOooOoOooO imageRequest, Object callerContext) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        return m7545oOOoooOOoo(imageRequest, callerContext, null);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC4656oOooooOooo m7547oOooOoOooO(oOooOoOooO imageRequest, Object callerContext, oOooOoOooO.oOoOoOoO lowestPermittedRequestLevelOnSubmit, oOoOoOoO requestListener, String uiComponentId) {
        if (imageRequest == null) {
            InterfaceC4656oOooooOooo interfaceC4656oOooooOoooM7200oOooOoOooO = com.facebook.datasource.oOoOoOoO.m7200oOooOoOooO(new NullPointerException());
            Intrinsics.checkNotNullExpressionValue(interfaceC4656oOooooOoooM7200oOooOoOooO, "immediateFailedDataSource(...)");
            return interfaceC4656oOooooOoooM7200oOooOoOooO;
        }
        try {
            Producer producerM7576oOOoooOOoo = this.producerSequenceFactory.m7576oOOoooOOoo(imageRequest);
            if (lowestPermittedRequestLevelOnSubmit == null) {
                lowestPermittedRequestLevelOnSubmit = oOooOoOooO.oOoOoOoO.FULL_FETCH;
            }
            return m7543O0O0oO0O0o(producerM7576oOOoooOOoo, imageRequest, lowestPermittedRequestLevelOnSubmit, callerContext, requestListener, uiComponentId);
        } catch (Exception e) {
            return com.facebook.datasource.oOoOoOoO.m7200oOooOoOooO(e);
        }
    }
}
