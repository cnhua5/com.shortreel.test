package com.facebook.common.memory;

import java.io.Closeable;

/* loaded from: classes4.dex */
public interface PooledByteBuffer extends Closeable {

    public static class ClosedException extends RuntimeException {
        public ClosedException() {
            super("Invalid bytebuf. Already closed");
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    int m7186OOo0OOo0(int i, byte[] bArr, int i2, int i3);

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    byte m7187OoO0oOoO0o(int i);

    boolean isClosed();

    int size();
}
