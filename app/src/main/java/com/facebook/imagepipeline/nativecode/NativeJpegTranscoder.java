package com.facebook.imagepipeline.nativecode;

import com.facebook.imagepipeline.transcoder.ImageTranscoder;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p215o0o0Oo0o0O.oOoOoOoO;

@oOoOoOoO
/* loaded from: classes4.dex */
public class NativeJpegTranscoder implements ImageTranscoder {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f9118oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean f9119oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f9120oOooooOooo;

    public NativeJpegTranscoder(boolean z, int i, boolean z2, boolean z3) {
        this.f9119oOooOoOooO = z;
        this.f9120oOooooOooo = i;
        this.f9118oOoOoOoO = z2;
        if (z3) {
            oOoOoOoO.m7678oOooOoOooO();
        }
    }

    @oOoOoOoO
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @oOoOoOoO
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;
}
