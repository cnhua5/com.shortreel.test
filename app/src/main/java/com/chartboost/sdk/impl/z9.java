package com.chartboost.sdk.impl;

import com.kuaishou.weapon.p0.bg;
import java.io.File;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\t\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/chartboost/sdk/impl/z9;", "", "Ljava/io/File;", "directory", "", "filename", "", "b", "(Ljava/io/File;Ljava/lang/String;)Z", "a", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "videoFile", "Ljava/io/RandomAccessFile;", "(Ljava/io/File;)Ljava/io/RandomAccessFile;", "<init>", "()V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTempFileDownloadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempFileDownloadHelper.kt\ncom/chartboost/sdk/internal/video/TempFileDownloadHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
/* loaded from: classes4.dex */
public final class z9 {
    @Nullable
    public final RandomAccessFile a(@Nullable File videoFile) {
        if (videoFile != null) {
            return new RandomAccessFile(videoFile, "rwd");
        }
        return null;
    }

    public final boolean b(@Nullable File directory, @Nullable String filename) {
        if (directory != null && filename != null) {
            try {
                File fileA = a(directory, filename);
                if (fileA != null) {
                    return fileA.exists();
                }
                return false;
            } catch (Exception e) {
                b7.a(e.toString(), (Throwable) null, 2, (Object) null);
            }
        }
        return false;
    }

    @Nullable
    public final File a(@Nullable File directory, @Nullable String filename) {
        if (directory == null || filename == null) {
            return null;
        }
        return new File(directory, filename + bg.k);
    }
}
