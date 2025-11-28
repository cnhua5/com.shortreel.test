package com.chartboost.sdk.impl;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u0005\u0010\tR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/chartboost/sdk/impl/x4;", "Lcom/chartboost/sdk/impl/w4;", "", "id", "Ljava/io/File;", "a", "(Ljava/lang/String;)Ljava/io/File;", "Ljava/io/File;", "c", "()Ljava/io/File;", "precacheDirectory", "b", "precacheQueueDirectory", "precachingInternalDirectory", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Ljava/io/File;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nExoPlayerFileCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExoPlayerFileCaching.kt\ncom/chartboost/sdk/internal/video/repository/exoplayer/ExoPlayerFileCachingImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,43:1\n1#2:44\n3792#3:45\n4307#3,2:46\n*S KotlinDebug\n*F\n+ 1 ExoPlayerFileCaching.kt\ncom/chartboost/sdk/internal/video/repository/exoplayer/ExoPlayerFileCachingImpl\n*L\n33#1:45\n33#1:46,2\n*E\n"})
/* loaded from: classes4.dex */
public final class x4 implements w4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final File precacheDirectory;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final File precacheQueueDirectory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final File precachingInternalDirectory;

    public x4(@NotNull Context context, @NotNull File precacheDirectory, @NotNull File precacheQueueDirectory, @NotNull File precachingInternalDirectory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(precacheDirectory, "precacheDirectory");
        Intrinsics.checkNotNullParameter(precacheQueueDirectory, "precacheQueueDirectory");
        Intrinsics.checkNotNullParameter(precachingInternalDirectory, "precachingInternalDirectory");
        this.precacheDirectory = precacheDirectory;
        this.precacheQueueDirectory = precacheQueueDirectory;
        this.precachingInternalDirectory = precachingInternalDirectory;
    }

    @Override // com.chartboost.sdk.impl.w4
    @NotNull
    public File a(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new File(getPrecacheDirectory(), id);
    }

    @Override // com.chartboost.sdk.impl.w4
    @NotNull
    /* renamed from: b, reason: from getter */
    public File getPrecachingInternalDirectory() {
        return this.precachingInternalDirectory;
    }

    @Override // com.chartboost.sdk.impl.w4
    @NotNull
    /* renamed from: c, reason: from getter */
    public File getPrecacheDirectory() {
        return this.precacheDirectory;
    }

    @Override // com.chartboost.sdk.impl.w4
    @NotNull
    /* renamed from: a, reason: from getter */
    public File getPrecacheQueueDirectory() {
        return this.precacheQueueDirectory;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ x4(Context context, File file, File file2, File file3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        file = (i & 2) != 0 ? v3.b(context) : file;
        this(context, file, (i & 4) != 0 ? v3.c(context) : file2, (i & 8) != 0 ? new File(file, "exoplayer-cache") : file3);
    }
}
