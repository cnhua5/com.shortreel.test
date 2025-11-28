package p278oOoOOoOoOO;

import android.util.Log;
import com.facebook.imagepipeline.memory.MemoryChunk;
import com.facebook.imagepipeline.memory.MemoryChunkUtil;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oOoOOǫoOoOOͧǫ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public class O000oO000o implements MemoryChunk, Closeable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f18289O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f18290O00ooO00oo = System.identityHashCode(this);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public ByteBuffer f18291oOOoooOOoo;

    public O000oO000o(int i) {
        this.f18291oOOoooOOoo = ByteBuffer.allocateDirect(i);
        this.f18289O000oO000o = i;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    private void m18207O0o00O0o00(int i, MemoryChunk memoryChunk, int i2, int i3) {
        if (!(memoryChunk instanceof O000oO000o)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!isClosed());
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!memoryChunk.isClosed());
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f18291oOOoooOOoo);
        MemoryChunkUtil.m7659oOooooOooo(i, memoryChunk.getSize(), i2, i3, this.f18289O000oO000o);
        this.f18291oOOoooOOoo.position(i);
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk.getByteBuffer());
        byteBuffer.position(i2);
        byte[] bArr = new byte[i3];
        this.f18291oOOoooOOoo.get(bArr, 0, i3);
        byteBuffer.put(bArr, 0, i3);
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7654O0Oo0O0Oo0(int i, MemoryChunk memoryChunk, int i2, int i3) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk);
        if (memoryChunk.mo7657oOooooOooo() == mo7657oOooooOooo()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(mo7657oOooooOooo()) + " to BufferMemoryChunk " + Long.toHexString(memoryChunk.mo7657oOooooOooo()) + " which are the same ");
            AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.FALSE);
        }
        if (memoryChunk.mo7657oOooooOooo() < mo7657oOooooOooo()) {
            synchronized (memoryChunk) {
                synchronized (this) {
                    m18207O0o00O0o00(i, memoryChunk, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (memoryChunk) {
                    m18207O0o00O0o00(i, memoryChunk, i2, i3);
                }
            }
        }
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: O0OooūO0Oooېū */
    public long mo7655O0OooO0Ooo() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f18291oOOoooOOoo = null;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public synchronized ByteBuffer getByteBuffer() {
        return this.f18291oOOoooOOoo;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public int getSize() {
        return this.f18289O000oO000o;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public synchronized boolean isClosed() {
        return this.f18291oOOoooOOoo == null;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: oOOooşoOOooವş */
    public synchronized int mo7656oOOoooOOoo(int i, byte[] bArr, int i2, int i3) {
        int iM7658oOooOoOooO;
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(bArr);
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!isClosed());
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f18291oOOoooOOoo);
        iM7658oOooOoOooO = MemoryChunkUtil.m7658oOooOoOooO(i, i3, this.f18289O000oO000o);
        MemoryChunkUtil.m7659oOooooOooo(i, bArr.length, i2, iM7658oOooOoOooO, this.f18289O000oO000o);
        this.f18291oOOoooOOoo.position(i);
        this.f18291oOOoooOOoo.put(bArr, i2, iM7658oOooOoOooO);
        return iM7658oOooOoOooO;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: oOoooĚoOoooюĚ */
    public long mo7657oOooooOooo() {
        return this.f18290O00ooO00oo;
    }
}
