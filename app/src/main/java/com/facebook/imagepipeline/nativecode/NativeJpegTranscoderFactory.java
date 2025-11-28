package com.facebook.imagepipeline.nativecode;

import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.transcoder.ImageTranscoder;
import com.facebook.imagepipeline.transcoder.ImageTranscoderFactory;
import p215o0o0Oo0o0O.oOoOoOoO;

@oOoOoOoO
/* loaded from: classes4.dex */
public class NativeJpegTranscoderFactory implements ImageTranscoderFactory {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f9121oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f9122oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean f9123oOooooOooo;

    @oOoOoOoO
    public NativeJpegTranscoderFactory(int i, boolean z, boolean z2) {
        this.f9122oOooOoOooO = i;
        this.f9123oOooooOooo = z;
        this.f9121oOoOoOoO = z2;
    }

    @oOoOoOoO
    public ImageTranscoder createImageTranscoder(ImageFormat imageFormat, boolean z) {
        if (imageFormat != DefaultImageFormats.JPEG) {
            return null;
        }
        return new NativeJpegTranscoder(z, this.f9122oOooOoOooO, this.f9123oOooooOooo, this.f9121oOoOoOoO);
    }
}
