package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.mediacodec.O00ooO00oo;
import com.google.android.exoplayer2.mediacodec.oOoOoOoO;
import java.io.IOException;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6460Ooo0OOoo0O;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.mediacodec.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo implements oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public ByteBuffer[] f10542oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final MediaCodec f10543oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public ByteBuffer[] f10544oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.mediacodec.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C4828oOooooOooo implements oOoOoOoO.InterfaceC4829oOooooOooo {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.exoplayer2.mediacodec.O00ooťO00ooӂť$oOooOęoOooOၑę] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO.InterfaceC4829oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOoOoOoO mo8824oOooOoOooO(oOoOoOoO.oOooOoOooO oooooooooo) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM8825oOooooOooo = m8825oOooooOooo(oooooooooo);
                try {
                    AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("configureCodec");
                    mediaCodecM8825oOooooOooo.configure(oooooooooo.f10561oOooooOooo, oooooooooo.f10558oOOoooOOoo, oooooooooo.f10556O000oO000o, oooooooooo.f10557O00ooO00oo);
                    AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
                    AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("startCodec");
                    mediaCodecM8825oOooooOooo.start();
                    AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
                    return new O00ooO00oo(mediaCodecM8825oOooooOooo);
                } catch (IOException | RuntimeException e) {
                    e = e;
                    mediaCodec = mediaCodecM8825oOooooOooo;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (RuntimeException e3) {
                e = e3;
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public MediaCodec m8825oOooooOooo(oOoOoOoO.oOooOoOooO oooooooooo) throws IOException {
            AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo.f10560oOooOoOooO);
            String str = oooooooooo.f10560oOooOoOooO.f10554oOooOoOooO;
            AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
            return mediaCodecCreateByCodecName;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m8821oOoOoOoO(O00ooO00oo o00ooO00oo, oOoOoOoO.InterfaceC0268oOoOoOoO interfaceC0268oOoOoOoO, MediaCodec mediaCodec, long j, long j2) {
        o00ooO00oo.getClass();
        interfaceC0268oOoOoOoO.mo8859oOooOoOooO(o00ooO00oo, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public int dequeueInputBufferIndex() {
        return this.f10543oOooOoOooO.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f10543oOooOoOooO.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21) {
                this.f10542oOoOoOoO = this.f10543oOooOoOooO.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void flush() {
        this.f10543oOooOoOooO.flush();
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public ByteBuffer getInputBuffer(int i) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 ? this.f10543oOooOoOooO.getInputBuffer(i) : ((ByteBuffer[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10544oOooooOooo))[i];
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public ByteBuffer getOutputBuffer(int i) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 ? this.f10543oOooOoOooO.getOutputBuffer(i) : ((ByteBuffer[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10542oOoOoOoO))[i];
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public MediaFormat getOutputFormat() {
        return this.f10543oOooOoOooO.getOutputFormat();
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo8822oOooOoOooO(int i, int i2, p039O0ooOO0ooO.oOoOoOoO oooooooo, long j, int i3) throws MediaCodec.CryptoException {
        this.f10543oOooOoOooO.queueSecureInputBuffer(i, i2, oooooooo.m807oOooOoOooO(), j, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo8823oOooooOooo(final oOoOoOoO.InterfaceC0268oOoOoOoO interfaceC0268oOoOoOoO, Handler handler) {
        this.f10543oOooOoOooO.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: OO0oȽOO0oݨȽ.O0oOOŲO0oOOࢲŲ
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                O00ooO00oo.m8821oOoOoOoO(this.f1638oOooOoOooO, interfaceC0268oOoOoOoO, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) throws MediaCodec.CryptoException {
        this.f10543oOooOoOooO.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void release() {
        this.f10544oOooooOooo = null;
        this.f10542oOoOoOoO = null;
        this.f10543oOooOoOooO.release();
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void releaseOutputBuffer(int i, boolean z) {
        this.f10543oOooOoOooO.releaseOutputBuffer(i, z);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void setOutputSurface(Surface surface) {
        this.f10543oOooOoOooO.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void setParameters(Bundle bundle) {
        this.f10543oOooOoOooO.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void setVideoScalingMode(int i) {
        this.f10543oOooOoOooO.setVideoScalingMode(i);
    }

    public O00ooO00oo(MediaCodec mediaCodec) {
        this.f10543oOooOoOooO = mediaCodec;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21) {
            this.f10544oOooooOooo = mediaCodec.getInputBuffers();
            this.f10542oOoOoOoO = mediaCodec.getOutputBuffers();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void releaseOutputBuffer(int i, long j) {
        this.f10543oOooOoOooO.releaseOutputBuffer(i, j);
    }
}
