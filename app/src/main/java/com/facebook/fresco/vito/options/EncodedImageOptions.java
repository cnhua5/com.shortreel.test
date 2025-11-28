package com.facebook.fresco.vito.options;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.oOooOoOooO;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p215o0o0Oo0o0O.O0OOoO0OOo;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0001#B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0011¨\u0006$"}, d2 = {"Lcom/facebook/fresco/vito/options/EncodedImageOptions;", "", "Lcom/facebook/fresco/vito/options/EncodedImageOptions$Builder;", "builder", "<init>", "(Lcom/facebook/fresco/vito/options/EncodedImageOptions$Builder;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "oOooOęoOooOၑę", "(Lcom/facebook/fresco/vito/options/EncodedImageOptions;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lo0o0Oƾo0o0Oĉƾ/O0OOoŨO0OOoચŨ$oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "()Lo0o0Oƾo0o0Oĉƾ/O0OOoŨO0OOoચŨ$oOooOęoOooOၑę;", "Lcom/facebook/imagepipeline/common/Priority;", "Lcom/facebook/imagepipeline/common/Priority;", "getPriority", "()Lcom/facebook/imagepipeline/common/Priority;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoooĚoOoooюĚ;", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoooĚoOoooюĚ;", "getCacheChoice", "()Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoooĚoOoooюĚ;", "cacheChoice", "oOoOŞoOoO๓Ş", "Ljava/lang/String;", "getDiskCacheId", "diskCacheId", "Builder", "options_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public class EncodedImageOptions {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final String diskCacheId;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Priority priority;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final oOooOoOooO.oOooooOooo cacheChoice;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\t\b\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00028\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\t\u0010\nR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/facebook/fresco/vito/options/EncodedImageOptions$Builder;", "T", "", "<init>", "()V", "Lcom/facebook/imagepipeline/common/Priority;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "O000oŠO000o͗Š", "(Lcom/facebook/imagepipeline/common/Priority;)Lcom/facebook/fresco/vito/options/EncodedImageOptions$Builder;", "oOOooşoOOooವş", "()Lcom/facebook/fresco/vito/options/EncodedImageOptions$Builder;", "oOooOęoOooOၑę", "Lcom/facebook/imagepipeline/common/Priority;", "oOoOŞoOoO๓Ş", "()Lcom/facebook/imagepipeline/common/Priority;", "setPriority$options_release", "(Lcom/facebook/imagepipeline/common/Priority;)V", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoooĚoOoooюĚ;", "oOoooĚoOoooюĚ", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoooĚoOoooюĚ;", "()Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoooĚoOoooюĚ;", "setCacheChoice$options_release", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę$oOoooĚoOoooюĚ;)V", "cacheChoice", "", "Ljava/lang/String;", "()Ljava/lang/String;", "setDiskCacheId$options_release", "(Ljava/lang/String;)V", "diskCacheId", "options_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEncodedImageOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EncodedImageOptions.kt\ncom/facebook/fresco/vito/options/EncodedImageOptions$Builder\n*L\n1#1,91:1\n86#1,2:92\n86#1,2:94\n86#1,2:96\n*S KotlinDebug\n*F\n+ 1 EncodedImageOptions.kt\ncom/facebook/fresco/vito/options/EncodedImageOptions$Builder\n*L\n75#1:92,2\n77#1:94,2\n79#1:96,2\n*E\n"})
    public static class Builder<T extends Builder<T>> {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
        public String diskCacheId;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
        public Priority priority;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
        public oOooOoOooO.oOooooOooo cacheChoice;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Builder m7424O000oO000o(Priority priority) {
            this.priority = priority;
            return m7425oOOoooOOoo();
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Builder m7425oOOoooOOoo() {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.facebook.fresco.vito.options.EncodedImageOptions.Builder");
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
        public final Priority getPriority() {
            return this.priority;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
        public final oOooOoOooO.oOooooOooo getCacheChoice() {
            return this.cacheChoice;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
        public final String getDiskCacheId() {
            return this.diskCacheId;
        }
    }

    public EncodedImageOptions(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.priority = builder.getPriority();
        this.cacheChoice = builder.getCacheChoice();
        String diskCacheId = builder.getDiskCacheId();
        this.diskCacheId = diskCacheId;
        if (builder.getCacheChoice() == oOooOoOooO.oOooooOooo.DYNAMIC) {
            if (diskCacheId == null) {
                throw new ImageRequestBuilder.BuilderException("Disk cache id must be set for dynamic cache choice");
            }
        } else if (diskCacheId != null && diskCacheId.length() != 0) {
            throw new ImageRequestBuilder.BuilderException("Ensure that if you want to use a disk cache id, you set the CacheChoice to DYNAMIC");
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(getClass(), other.getClass())) {
            return false;
        }
        return m7423oOooOoOooO((EncodedImageOptions) other);
    }

    public int hashCode() {
        Priority priority = this.priority;
        int iHashCode = (priority != null ? priority.hashCode() : 0) * 31;
        oOooOoOooO.oOooooOooo oooooooooo = this.cacheChoice;
        int iHashCode2 = (iHashCode + (oooooooooo != null ? oooooooooo.hashCode() : 0)) * 31;
        String str = this.diskCacheId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m7423oOooOoOooO(EncodedImageOptions other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return O0OOoO0OOo.m17018oOooOoOooO(this.priority, other.priority) && O0OOoO0OOo.m17018oOooOoOooO(this.cacheChoice, other.cacheChoice) && O0OOoO0OOo.m17018oOooOoOooO(this.diskCacheId, other.diskCacheId);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public O0OOoO0OOo.oOooOoOooO mo7409oOooooOooo() {
        O0OOoO0OOo.oOooOoOooO ooooooooooM17024oOooooOooo = O0OOoO0OOo.m17019oOooooOooo(this).m17024oOooooOooo(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, this.priority).m17024oOooooOooo("cacheChoice", this.cacheChoice).m17024oOooooOooo("diskCacheId", this.diskCacheId);
        Intrinsics.checkNotNullExpressionValue(ooooooooooM17024oOooooOooo, "add(...)");
        return ooooooooooM17024oOooooOooo;
    }

    public String toString() {
        String string = mo7409oOooooOooo().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
