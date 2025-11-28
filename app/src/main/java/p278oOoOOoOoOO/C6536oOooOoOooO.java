package p278oOoOOoOoOO;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import com.facebook.imagepipeline.memory.MemoryChunk;
import com.facebook.imagepipeline.memory.MemoryChunkUtil;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oOoOOǫoOoOOͧǫ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6536oOooOoOooO implements MemoryChunk, Closeable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ByteBuffer f18295O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f18296O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public SharedMemory f18297oOOoooOOoo;

    public C6536oOooOoOooO(int i) throws ErrnoException {
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(i > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i);
            this.f18297oOOoooOOoo = sharedMemoryCreate;
            this.f18295O000oO000o = sharedMemoryCreate.mapReadWrite();
            this.f18296O00ooO00oo = System.identityHashCode(this);
        } catch (ErrnoException e) {
            throw new RuntimeException("Fail to create AshmemMemory", e);
        }
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7654O0Oo0O0Oo0(int i, MemoryChunk memoryChunk, int i2, int i3) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk);
        if (memoryChunk.mo7657oOooooOooo() == mo7657oOooooOooo()) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(mo7657oOooooOooo()) + " to AshmemMemoryChunk " + Long.toHexString(memoryChunk.mo7657oOooooOooo()) + " which are the same ");
            AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.FALSE);
        }
        if (memoryChunk.mo7657oOooooOooo() < mo7657oOooooOooo()) {
            synchronized (memoryChunk) {
                synchronized (this) {
                    m18213O0o00O0o00(i, memoryChunk, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (memoryChunk) {
                    m18213O0o00O0o00(i, memoryChunk, i2, i3);
                }
            }
        }
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: O0OooūO0Oooېū */
    public long mo7655O0OooO0Ooo() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m18213O0o00O0o00(int i, MemoryChunk memoryChunk, int i2, int i3) {
        if (!(memoryChunk instanceof C6536oOooOoOooO)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!isClosed());
        AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(!memoryChunk.isClosed());
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f18295O000oO000o);
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk.getByteBuffer());
        MemoryChunkUtil.m7659oOooooOooo(i, memoryChunk.getSize(), i2, i3, getSize());
        this.f18295O000oO000o.position(i);
        memoryChunk.getByteBuffer().position(i2);
        byte[] bArr = new byte[i3];
        this.f18295O000oO000o.get(bArr, 0, i3);
        memoryChunk.getByteBuffer().put(bArr, 0, i3);
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f18297oOOoooOOoo;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f18295O000oO000o;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f18295O000oO000o = null;
                this.f18297oOOoooOOoo = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public ByteBuffer getByteBuffer() {
        return this.f18295O000oO000o;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    public int getSize() {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f18297oOOoooOOoo);
        return this.f18297oOOoooOOoo.getSize();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000e  */
    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isClosed() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.nio.ByteBuffer r0 = r1.f18295O000oO000o     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            android.os.SharedMemory r0 = r1.f18297oOOoooOOoo     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto La
            goto Le
        La:
            r0 = 0
            goto Lf
        Lc:
            r0 = move-exception
            goto L11
        Le:
            r0 = 1
        Lf:
            monitor-exit(r1)
            return r0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p278oOoOOoOoOO.C6536oOooOoOooO.isClosed():boolean");
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: oOOooşoOOooವş */
    public synchronized int mo7656oOOoooOOoo(int i, byte[] bArr, int i2, int i3) {
        int iM7658oOooOoOooO;
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(bArr);
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f18295O000oO000o);
        iM7658oOooOoOooO = MemoryChunkUtil.m7658oOooOoOooO(i, i3, getSize());
        MemoryChunkUtil.m7659oOooooOooo(i, bArr.length, i2, iM7658oOooOoOooO, getSize());
        this.f18295O000oO000o.position(i);
        this.f18295O000oO000o.put(bArr, i2, iM7658oOooOoOooO);
        return iM7658oOooOoOooO;
    }

    @Override // com.facebook.imagepipeline.memory.MemoryChunk
    /* renamed from: oOoooĚoOoooюĚ */
    public long mo7657oOooooOooo() {
        return this.f18296O00ooO00oo;
    }
}
