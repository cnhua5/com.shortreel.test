package com.facebook.imagepipeline.memory;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p224o0oOOo0oOO.O00ooO00oo;
import p278oOoOOoOoOO.O0OOoO0OOo;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferFactory;", "Lo0oOOǃo0oOO࣒ǃ/O00ooťO00ooӂť;", "Ljava/io/InputStream;", "inputStream", "LoOoOOǫoOoOOͧǫ/O0OOoŨO0OOoચŨ;", "oOOooşoOOooವş", "(Ljava/io/InputStream;)LoOoOOǫoOoOOͧǫ/O0OOoŨO0OOoચŨ;", "", "initialCapacity", "O000oŠO000o͗Š", "(Ljava/io/InputStream;I)LoOoOOǫoOoOOͧǫ/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream;", "outputStream", "oOoOŞoOoO๓Ş", "(Ljava/io/InputStream;Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream;)LoOoOOǫoOoOOͧǫ/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/memory/oOooOęoOooOၑę;", "oOooOęoOooOၑę", "Lcom/facebook/imagepipeline/memory/oOooOęoOooOၑę;", "pool", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MemoryPooledByteBufferFactory implements O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final oOooOoOooO pool;

    @Override // p224o0oOOo0oOO.O00ooO00oo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O0OOoO0OOo mo7664oOooooOooo(InputStream inputStream, int initialCapacity) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.pool, initialCapacity);
        try {
            return m7662oOoOoOoO(inputStream, memoryPooledByteBufferOutputStream);
        } finally {
            memoryPooledByteBufferOutputStream.close();
        }
    }

    @Override // p224o0oOOo0oOO.O00ooO00oo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O0OOoO0OOo mo7663oOooOoOooO(InputStream inputStream) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.pool, 0, 2, null);
        try {
            return m7662oOoOoOoO(inputStream, memoryPooledByteBufferOutputStream);
        } finally {
            memoryPooledByteBufferOutputStream.close();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0OOoO0OOo m7662oOoOoOoO(InputStream inputStream, MemoryPooledByteBufferOutputStream outputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        throw null;
    }
}
