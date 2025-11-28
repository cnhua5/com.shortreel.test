package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/facebook/imageutils/StreamProcessor;", "", "<init>", "()V", "Ljava/io/InputStream;", "stream", "", "numBytes", "", "isLittleEndian", "oOooOęoOooOၑę", "(Ljava/io/InputStream;IZ)I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StreamProcessor {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final StreamProcessor f9316oOooOoOooO = new StreamProcessor();

    private StreamProcessor() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int m7876oOooOoOooO(InputStream stream, int numBytes, boolean isLittleEndian) throws IOException {
        int i;
        Intrinsics.checkNotNullParameter(stream, "stream");
        int i2 = 0;
        for (int i3 = 0; i3 < numBytes; i3++) {
            int i4 = stream.read();
            if (i4 == -1) {
                throw new IOException("no more bytes");
            }
            if (isLittleEndian) {
                i = (i4 & 255) << (i3 * 8);
            } else {
                i2 <<= 8;
                i = i4 & 255;
            }
            i2 |= i;
        }
        return i2;
    }
}
