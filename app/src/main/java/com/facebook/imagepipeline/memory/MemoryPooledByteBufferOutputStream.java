package com.facebook.imagepipeline.memory;

import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p224o0oOOo0oOO.O0OOoO0OOo;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream;", "Lo0oOOǃo0oOO࣒ǃ/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/memory/oOooOęoOooOၑę;", "pool", "", "initialCapacity", "<init>", "(Lcom/facebook/imagepipeline/memory/oOooOęoOooOၑę;I)V", "oneByte", "", "write", "(I)V", "", "buffer", "offset", MetricsSQLiteCacheKt.METRICS_COUNT, "([BII)V", "close", "()V", "newLength", "oOOooşoOOooವş", "oOoooĚoOoooюĚ", "Lcom/facebook/imagepipeline/memory/oOooOęoOooOၑę;", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Lcom/facebook/imagepipeline/memory/MemoryChunk;", "O000oŠO000o͗Š", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "bufRef", "O00ooťO00ooӂť", "I", "InvalidStreamException", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MemoryPooledByteBufferOutputStream extends O0OOoO0OOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public AbstractC6435oOooOoOooO bufRef;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public int count;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public final oOooOoOooO pool;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0002j\u0002`\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException;", "Lkotlin/RuntimeException;", "Ljava/lang/RuntimeException;", "<init>", "()V", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class InvalidStreamException extends RuntimeException {
        public InvalidStreamException() {
            super("OutputStream no longer valid");
        }
    }

    public /* synthetic */ MemoryPooledByteBufferOutputStream(oOooOoOooO oooooooooo, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(oooooooooo, (i2 & 2) != 0 ? oooooooooo.m7676O0ooO0oo() : i);
    }

    @Override // p224o0oOOo0oOO.O0OOoO0OOo, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        AbstractC6435oOooOoOooO.m17337O0o00O0o00(this.bufRef);
        this.bufRef = null;
        this.count = -1;
        super.close();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m7665oOOoooOOoo(int newLength) throws Throwable {
        m7666oOooooOooo();
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO = this.bufRef;
        if (abstractC6435oOooOoOooO == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.checkNotNull(abstractC6435oOooOoOooO);
        if (newLength <= ((MemoryChunk) abstractC6435oOooOoOooO.m17344O0oO0O0oO0()).getSize()) {
            return;
        }
        Object obj = this.pool.get(newLength);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        MemoryChunk memoryChunk = (MemoryChunk) obj;
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO2 = this.bufRef;
        if (abstractC6435oOooOoOooO2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.checkNotNull(abstractC6435oOooOoOooO2);
        ((MemoryChunk) abstractC6435oOooOoOooO2.m17344O0oO0O0oO0()).mo7654O0Oo0O0Oo0(0, memoryChunk, 0, this.count);
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO3 = this.bufRef;
        Intrinsics.checkNotNull(abstractC6435oOooOoOooO3);
        abstractC6435oOooOoOooO3.close();
        this.bufRef = AbstractC6435oOooOoOooO.m17340Oo0OOOo0OO(memoryChunk, this.pool);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m7666oOooooOooo() {
        if (!AbstractC6435oOooOoOooO.m17338OOOoOOOo(this.bufRef)) {
            throw new InvalidStreamException();
        }
    }

    @Override // java.io.OutputStream
    public void write(int oneByte) throws IOException {
        write(new byte[]{(byte) oneByte});
    }

    public MemoryPooledByteBufferOutputStream(oOooOoOooO pool, int i) {
        Intrinsics.checkNotNullParameter(pool, "pool");
        if (i > 0) {
            this.pool = pool;
            this.count = 0;
            this.bufRef = AbstractC6435oOooOoOooO.m17340Oo0OOOo0OO(pool.get(i), pool);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int offset, int count) throws Throwable {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (offset >= 0 && count >= 0 && offset + count <= buffer.length) {
            m7666oOooooOooo();
            m7665oOOoooOOoo(this.count + count);
            AbstractC6435oOooOoOooO abstractC6435oOooOoOooO = this.bufRef;
            if (abstractC6435oOooOoOooO != null) {
                ((MemoryChunk) abstractC6435oOooOoOooO.m17344O0oO0O0oO0()).mo7656oOOoooOOoo(this.count, buffer, offset, count);
                this.count += count;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new ArrayIndexOutOfBoundsException("length=" + buffer.length + "; regionStart=" + offset + "; regionLength=" + count);
    }
}
