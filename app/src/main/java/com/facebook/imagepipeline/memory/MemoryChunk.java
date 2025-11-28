package com.facebook.imagepipeline.memory;

import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001a¨\u0006\""}, d2 = {"Lcom/facebook/imagepipeline/memory/MemoryChunk;", "", "", "close", "()V", "", "isClosed", "()Z", "", "memoryOffset", "", "byteArray", "byteArrayOffset", MetricsSQLiteCacheKt.METRICS_COUNT, "oOOooşoOOooವş", "(I[BII)I", "offset", "other", "otherOffset", "O0Oo0ũO0Oo0ಒũ", "(ILcom/facebook/imagepipeline/memory/MemoryChunk;II)V", "getSize", "()I", "size", "", "O0OooūO0Oooېū", "()J", "nativePtr", "Ljava/nio/ByteBuffer;", "getByteBuffer", "()Ljava/nio/ByteBuffer;", "byteBuffer", "oOoooĚoOoooюĚ", "uniqueId", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface MemoryChunk {
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    void mo7654O0Oo0O0Oo0(int offset, MemoryChunk other, int otherOffset, int count);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    long mo7655O0OooO0Ooo();

    void close();

    ByteBuffer getByteBuffer();

    int getSize();

    boolean isClosed();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    int mo7656oOOoooOOoo(int memoryOffset, byte[] byteArray, int byteArrayOffset, int count);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    long mo7657oOooooOooo();
}
