package com.thinkup.basead.exoplayer.m;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes7.dex */
public interface om {
    public static final ByteBuffer o = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class o extends Exception {
        public o(int i, int i2, int i3) {
            super("Unhandled format: " + i + " Hz, " + i2 + " channels in encoding " + i3);
        }
    }

    int m();

    void m0();

    void mo();

    int n();

    void o(ByteBuffer byteBuffer);

    boolean o();

    boolean o(int i, int i2, int i3);

    int o0();

    ByteBuffer om();

    boolean on();

    void oo();
}
