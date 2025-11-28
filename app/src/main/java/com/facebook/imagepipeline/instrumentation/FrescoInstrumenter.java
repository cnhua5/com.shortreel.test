package com.facebook.imagepipeline.instrumentation;

import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/facebook/imagepipeline/instrumentation/FrescoInstrumenter;", "", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "", ITTVideoEngineEventSource.KEY_TAG, "oOooOęoOooOၑę", "(Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Runnable;", "Lcom/facebook/imagepipeline/instrumentation/FrescoInstrumenter$Instrumenter;", "oOoooĚoOoooюĚ", "Lcom/facebook/imagepipeline/instrumentation/FrescoInstrumenter$Instrumenter;", "instance", "", "()Z", "isTracing", "Instrumenter", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FrescoInstrumenter {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final FrescoInstrumenter f9076oOooOoOooO = new FrescoInstrumenter();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public static volatile Instrumenter instance;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/imagepipeline/instrumentation/FrescoInstrumenter$Instrumenter;", "", "Ljava/lang/Runnable;", "runnable", "", ITTVideoEngineEventSource.KEY_TAG, "oOooOęoOooOၑę", "(Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Runnable;", "", "isTracing", "()Z", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Instrumenter {
        boolean isTracing();

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        Runnable m7603oOooOoOooO(Runnable runnable, String tag);
    }

    private FrescoInstrumenter() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Runnable m7601oOooOoOooO(Runnable runnable, String tag) {
        Instrumenter instrumenter = instance;
        if (instrumenter == null || runnable == null) {
            return runnable;
        }
        if (tag == null) {
            tag = "";
        }
        return instrumenter.m7603oOooOoOooO(runnable, tag);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final boolean m7602oOooooOooo() {
        Instrumenter instrumenter = instance;
        if (instrumenter == null) {
            return false;
        }
        return instrumenter.isTracing();
    }
}
