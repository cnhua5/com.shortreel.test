package com.facebook.imagepipeline.memory;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/facebook/imagepipeline/memory/PoolStatsTracker;", "", "", "bucketedSize", "", "oOoooĚoOoooюĚ", "(I)V", "size", "oOooOęoOooOၑę", "sizeInBytes", "oOoOŞoOoO๓Ş", "oOOooşoOOooವş", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface PoolStatsTracker {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f9113oOooOoOooO;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/imagepipeline/memory/PoolStatsTracker$Companion;", "", "<init>", "()V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ Companion f9113oOooOoOooO = new Companion();

        private Companion() {
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    void m7669oOOoooOOoo(int sizeInBytes);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    void m7670oOoOoOoO(int sizeInBytes);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    void m7671oOooOoOooO(int size);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    void m7672oOooooOooo(int bucketedSize);
}
