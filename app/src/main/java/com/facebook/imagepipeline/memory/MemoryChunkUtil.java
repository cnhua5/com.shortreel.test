package com.facebook.imagepipeline.memory;

import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import kotlin.Metadata;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/imagepipeline/memory/MemoryChunkUtil;", "", "<init>", "()V", "", "offset", MetricsSQLiteCacheKt.METRICS_COUNT, "memorySize", "oOooOęoOooOၑę", "(III)I", "otherLength", "otherOffset", "", "oOoooĚoOoooюĚ", "(IIIII)V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MemoryChunkUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final MemoryChunkUtil f9105oOooOoOooO = new MemoryChunkUtil();

    private MemoryChunkUtil() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int m7658oOooOoOooO(int offset, int count, int memorySize) {
        return Math.min(Math.max(0, memorySize - offset), count);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final void m7659oOooooOooo(int offset, int otherLength, int otherOffset, int count, int memorySize) {
        AbstractC6389O0OooO0Ooo.m17030oOoOoOoO(count >= 0, "count (%d) ! >= 0", Integer.valueOf(count));
        AbstractC6389O0OooO0Ooo.m17030oOoOoOoO(offset >= 0, "offset (%d) ! >= 0", Integer.valueOf(offset));
        AbstractC6389O0OooO0Ooo.m17030oOoOoOoO(otherOffset >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(otherOffset));
        AbstractC6389O0OooO0Ooo.m17030oOoOoOoO(offset + count <= memorySize, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(offset), Integer.valueOf(count), Integer.valueOf(memorySize));
        AbstractC6389O0OooO0Ooo.m17030oOoOoOoO(otherOffset + count <= otherLength, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(otherOffset), Integer.valueOf(count), Integer.valueOf(otherLength));
    }
}
