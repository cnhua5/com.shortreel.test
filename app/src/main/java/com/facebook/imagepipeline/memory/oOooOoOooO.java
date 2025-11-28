package com.facebook.imagepipeline.memory;

import com.facebook.imagepipeline.memory.BasePool;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p224o0oOOo0oOO.oOoOoOoO;
import p278oOoOOoOoOO.O0Oo0O0Oo0;

/* renamed from: com.facebook.imagepipeline.memory.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO extends BasePool {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int[] f9114O0Oo0O0Oo0;

    public oOooOoOooO(oOoOoOoO oooooooo, O0Oo0O0Oo0 o0Oo0O0Oo0, PoolStatsTracker poolStatsTracker) {
        super(oooooooo, o0Oo0O0Oo0, poolStatsTracker);
        throw null;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int mo7630O0O0oO0O0o(int i) {
        if (i <= 0) {
            throw new BasePool.InvalidSizeException(Integer.valueOf(i));
        }
        for (int i2 : this.f9114O0Oo0O0Oo0) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public int mo7632O0Oo0O0Oo0(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo7639oOOoooOOoo(MemoryChunk memoryChunk) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk);
        memoryChunk.close();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo7631O0OOoO0OOo(MemoryChunk memoryChunk) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk);
        return memoryChunk.getSize();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo7635O0o0OO0o0O(MemoryChunk memoryChunk) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(memoryChunk);
        return !memoryChunk.isClosed();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int m7676O0ooO0oo() {
        return this.f9114O0Oo0O0Oo0[0];
    }
}
