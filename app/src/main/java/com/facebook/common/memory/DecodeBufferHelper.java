package com.facebook.common.memory;

import androidx.core.util.Pools;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class DecodeBufferHelper implements Pools.Pool<ByteBuffer> {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final DecodeBufferHelper f8524oOooOoOooO = new DecodeBufferHelper();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int f8525oOooooOooo = 16384;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final ThreadLocal f8523oOoOoOoO = new oOooOoOooO();

    /* renamed from: com.facebook.common.memory.DecodeBufferHelper$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ByteBuffer initialValue() {
            return ByteBuffer.allocate(DecodeBufferHelper.f8525oOooooOooo);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m7181oOoOoOoO() {
        return f8525oOooooOooo;
    }

    @Override // androidx.core.util.Pools.Pool
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean release(ByteBuffer byteBuffer) {
        return true;
    }

    @Override // androidx.core.util.Pools.Pool
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ByteBuffer acquire() {
        return (ByteBuffer) f8523oOoOoOoO.get();
    }
}
