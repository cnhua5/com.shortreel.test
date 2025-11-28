package com.chartboost.sdk.impl;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013\u0012\f\b\u0002\u0010\u001e\u001a\u00060\u001aj\u0002`\u001b\u0012\b\b\u0002\u0010 \u001a\u00020\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0010\u0010\u0017R\u001b\u0010\u001e\u001a\u00060\u001aj\u0002`\u001b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\f\u0010\u001dR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001f\u0010\u0004R\"\u0010\"\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d\"\u0004\b\f\u0010!¨\u0006%"}, d2 = {"Lcom/chartboost/sdk/impl/gb;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "g", "url", "b", "d", "filename", "Ljava/io/File;", "c", "Ljava/io/File;", "e", "()Ljava/io/File;", "localFile", "directory", "", "Lcom/chartboost/sdk/internal/utils/TimeStamp;", "J", "()J", "creationDate", "f", "queueFilePath", "(J)V", "expectedFileSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/io/File;JLjava/lang/String;J)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* renamed from: com.chartboost.sdk.impl.gb, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class VideoAsset {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String filename;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final File localFile;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final File directory;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long creationDate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String queueFilePath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public long expectedFileSize;

    public VideoAsset(@NotNull String url, @NotNull String filename, @Nullable File file, @Nullable File file2, long j, @NotNull String queueFilePath, long j2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(queueFilePath, "queueFilePath");
        this.url = url;
        this.filename = filename;
        this.localFile = file;
        this.directory = file2;
        this.creationDate = j;
        this.queueFilePath = queueFilePath;
        this.expectedFileSize = j2;
    }

    /* renamed from: a, reason: from getter */
    public final long getCreationDate() {
        return this.creationDate;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final File getDirectory() {
        return this.directory;
    }

    /* renamed from: c, reason: from getter */
    public final long getExpectedFileSize() {
        return this.expectedFileSize;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getFilename() {
        return this.filename;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final File getLocalFile() {
        return this.localFile;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoAsset)) {
            return false;
        }
        VideoAsset videoAsset = (VideoAsset) other;
        return Intrinsics.areEqual(this.url, videoAsset.url) && Intrinsics.areEqual(this.filename, videoAsset.filename) && Intrinsics.areEqual(this.localFile, videoAsset.localFile) && Intrinsics.areEqual(this.directory, videoAsset.directory) && this.creationDate == videoAsset.creationDate && Intrinsics.areEqual(this.queueFilePath, videoAsset.queueFilePath) && this.expectedFileSize == videoAsset.expectedFileSize;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getQueueFilePath() {
        return this.queueFilePath;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + this.filename.hashCode()) * 31;
        File file = this.localFile;
        int iHashCode2 = (iHashCode + (file == null ? 0 : file.hashCode())) * 31;
        File file2 = this.directory;
        return ((((((iHashCode2 + (file2 != null ? file2.hashCode() : 0)) * 31) + Long.hashCode(this.creationDate)) * 31) + this.queueFilePath.hashCode()) * 31) + Long.hashCode(this.expectedFileSize);
    }

    @NotNull
    public String toString() {
        return "VideoAsset(url=" + this.url + ", filename=" + this.filename + ", localFile=" + this.localFile + ", directory=" + this.directory + ", creationDate=" + this.creationDate + ", queueFilePath=" + this.queueFilePath + ", expectedFileSize=" + this.expectedFileSize + ')';
    }

    public final void a(long j) {
        this.expectedFileSize = j;
    }

    public /* synthetic */ VideoAsset(String str, String str2, File file, File file2, long j, String str3, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, file, file2, (i & 16) != 0 ? x9.a() : j, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? 0L : j2);
    }
}
