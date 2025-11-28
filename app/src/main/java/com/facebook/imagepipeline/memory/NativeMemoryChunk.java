package com.facebook.imagepipeline.memory;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.oOoOoOoO;
import p290oo00Ooo00O.oOooOoOooO;

@oOoOoOoO
/* loaded from: classes4.dex */
public class NativeMemoryChunk implements MemoryChunk, Closeable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f9110O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f9111O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f9112oOOoooOOoo;

    static {
        oOooOoOooO.m18535oOOoooOOoo("imagepipeline");
    }

    public NativeMemoryChunk(int i) {
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(i > 0));
        this.f9110O000oO000o = i;
        this.f9112oOOoooOOoo = nativeAllocate(i);
        this.f9111O00ooO00oo = false;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    private void m7667O0o00O0o00(int i, MemoryChunk memoryChunk, int i2, int i3) {
        if (!(memoryChunk instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!isClosed());
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!memoryChunk.isClosed());
        MemoryChunkUtil.m7659oOooooOooo(i, memoryChunk.getSize(), i2, i3, this.f9110O000oO000o);
        nativeMemcpy(memoryChunk.mo7655O0OooO0Ooo() + i2, this.f9112oOOoooOOoo + i, i3);
    }

    @oOoOoOoO
    private static native long nativeAllocate(int i);

    @oOoOoOoO
    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    @oOoOoOoO
    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    @oOoOoOoO
    private static native void nativeFree(long j);

    @oOoOoOoO
    private static native void nativeMemcpy(long j, long j2, int i);

    @oOoOoOoO
    private static native byte nativeReadByte(long j);

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7654O0Oo0O0Oo0(int i, MemoryChunk memoryChunk, int i2, int i3) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk);
        if (memoryChunk.mo7657oOooooOooo() == mo7657oOooooOooo()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(memoryChunk)) + " which share the same address " + Long.toHexString(this.f9112oOOoooOOoo));
            AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.FALSE);
        }
        if (memoryChunk.mo7657oOooooOooo() < mo7657oOooooOooo()) {
            synchronized (memoryChunk) {
                synchronized (this) {
                    m7667O0o00O0o00(i, memoryChunk, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (memoryChunk) {
                    m7667O0o00O0o00(i, memoryChunk, i2, i3);
                }
            }
        }
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: O0OooūO0Oooېū */
    public long mo7655O0OooO0Ooo() {
        return this.f9112oOOoooOOoo;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f9111O00ooO00oo) {
            this.f9111O00ooO00oo = true;
            nativeFree(this.f9112oOOoooOOoo);
        }
    }

    public void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public ByteBuffer getByteBuffer() {
        return null;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public int getSize() {
        return this.f9110O000oO000o;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public synchronized boolean isClosed() {
        return this.f9111O00ooO00oo;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: oOOooşoOOooವş */
    public synchronized int mo7656oOOoooOOoo(int i, byte[] bArr, int i2, int i3) {
        int iM7658oOooOoOooO;
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(bArr);
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!isClosed());
        iM7658oOooOoOooO = MemoryChunkUtil.m7658oOooOoOooO(i, i3, this.f9110O000oO000o);
        MemoryChunkUtil.m7659oOooooOooo(i, bArr.length, i2, iM7658oOooOoOooO, this.f9110O000oO000o);
        nativeCopyFromByteArray(this.f9112oOOoooOOoo + i, bArr, i2, iM7658oOooOoOooO);
        return iM7658oOooOoOooO;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: oOoooĚoOoooюĚ */
    public long mo7657oOooooOooo() {
        return this.f9112oOOoooOOoo;
    }

    @VisibleForTesting
    public NativeMemoryChunk() {
        this.f9110O000oO000o = 0;
        this.f9112oOOoooOOoo = 0L;
        this.f9111O00ooO00oo = true;
    }
}
