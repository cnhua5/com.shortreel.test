package com.facebook.imagepipeline.systrace;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/facebook/imagepipeline/systrace/FrescoSystrace;", "", "<init>", "()V", "", "name", "", "oOooOęoOooOၑę", "(Ljava/lang/String;)V", "oOoooĚoOoooюĚ", "", "oOOooşoOOooವş", "()Z", "Lcom/facebook/imagepipeline/systrace/FrescoSystrace$ArgsBuilder;", "Lcom/facebook/imagepipeline/systrace/FrescoSystrace$ArgsBuilder;", "NO_OP_ARGS_BUILDER", "Lcom/facebook/imagepipeline/systrace/FrescoSystrace$Systrace;", "oOoOŞoOoO๓Ş", "Lcom/facebook/imagepipeline/systrace/FrescoSystrace$Systrace;", "_instance", "()Lcom/facebook/imagepipeline/systrace/FrescoSystrace$Systrace;", "instance", "Systrace", "ArgsBuilder", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FrescoSystrace {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public static Systrace _instance;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final FrescoSystrace f9298oOooOoOooO = new FrescoSystrace();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public static final ArgsBuilder NO_OP_ARGS_BUILDER = new oOooOoOooO();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/imagepipeline/systrace/FrescoSystrace$ArgsBuilder;", "", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ArgsBuilder {
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/facebook/imagepipeline/systrace/FrescoSystrace$Systrace;", "", "", "name", "", "oOooOęoOooOၑę", "(Ljava/lang/String;)V", "oOoooĚoOoooюĚ", "()V", "", "isTracing", "()Z", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Systrace {
        boolean isTracing();

        /* renamed from: oOooOęoOooOၑę */
        void mo7843oOooOoOooO(String name);

        /* renamed from: oOoooĚoOoooюĚ */
        void mo7844oOooooOooo();
    }

    /* renamed from: com.facebook.imagepipeline.systrace.FrescoSystrace$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements ArgsBuilder {
    }

    private FrescoSystrace() {
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final boolean m7845oOOoooOOoo() {
        return f9298oOooOoOooO.m7848oOoOoOoO().isTracing();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final void m7846oOooOoOooO(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        f9298oOooOoOooO.m7848oOoOoOoO().mo7843oOooOoOooO(name);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final void m7847oOooooOooo() {
        f9298oOooOoOooO.m7848oOoOoOoO().mo7844oOooooOooo();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Systrace m7848oOoOoOoO() {
        DefaultFrescoSystrace defaultFrescoSystrace;
        Systrace systrace = _instance;
        if (systrace != null) {
            return systrace;
        }
        synchronized (FrescoSystrace.class) {
            defaultFrescoSystrace = new DefaultFrescoSystrace();
            _instance = defaultFrescoSystrace;
        }
        return defaultFrescoSystrace;
    }
}
