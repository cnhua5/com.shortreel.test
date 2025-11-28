package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public class MediaCodecDecoderException extends DecoderException {

    @Nullable
    public final oOOoooOOoo codecInfo;

    @Nullable
    public final String diagnosticInfo;

    public MediaCodecDecoderException(Throwable th, oOOoooOOoo oooooooooo) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(oooooooooo == null ? null : oooooooooo.f10554oOooOoOooO);
        super(sb.toString(), th);
        this.codecInfo = oooooooooo;
        this.diagnosticInfo = AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 ? m8712oOooOoOooO(th) : null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m8712oOooOoOooO(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
