package com.facebook.imageutils;

import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import p222o0oO0o0oO0.oOooOoOooO;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/facebook/imageutils/HeifExifUtil;", "", "<init>", "()V", "Ljava/io/InputStream;", "inputStream", "", "oOooOęoOooOၑę", "(Ljava/io/InputStream;)I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class HeifExifUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final HeifExifUtil f9312oOooOoOooO = new HeifExifUtil();

    private HeifExifUtil() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int m7868oOooOoOooO(InputStream inputStream) {
        if (inputStream == null) {
            oOooOoOooO.m17249oOooooOooo("HeifExifUtil", "Trying to read Heif Exif from null inputStream -> ignoring");
            return 0;
        }
        try {
            return new ExifInterface(inputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        } catch (IOException e) {
            oOooOoOooO.m17247oOoOoOoO("HeifExifUtil", "Failed reading Heif Exif orientation -> ignoring", e);
            return 0;
        }
    }
}
