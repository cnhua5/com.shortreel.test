package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.exoplayer2.mediacodec.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public interface oOoOoOoO {

    /* renamed from: com.google.android.exoplayer2.mediacodec.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0268oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo8859oOooOoOooO(oOoOoOoO oooooooo, long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final MediaCrypto f10556O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int f10557O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Surface f10558oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final C4857o0o0o0o0 f10559oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOOoooOOoo f10560oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final MediaFormat f10561oOooooOooo;

        public oOooOoOooO(oOOoooOOoo oooooooooo, MediaFormat mediaFormat, C4857o0o0o0o0 c4857o0o0o0o0, Surface surface, MediaCrypto mediaCrypto, int i) {
            this.f10560oOooOoOooO = oooooooooo;
            this.f10561oOooooOooo = mediaFormat;
            this.f10559oOoOoOoO = c4857o0o0o0o0;
            this.f10558oOOoooOOoo = surface;
            this.f10556O000oO000o = mediaCrypto;
            this.f10557O00ooO00oo = i;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOooOoOooO m8860oOooOoOooO(oOOoooOOoo oooooooooo, MediaFormat mediaFormat, C4857o0o0o0o0 c4857o0o0o0o0, MediaCrypto mediaCrypto) {
            return new oOooOoOooO(oooooooooo, mediaFormat, c4857o0o0o0o0, null, mediaCrypto, 0);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static oOooOoOooO m8861oOooooOooo(oOOoooOOoo oooooooooo, MediaFormat mediaFormat, C4857o0o0o0o0 c4857o0o0o0o0, Surface surface, MediaCrypto mediaCrypto) {
            return new oOooOoOooO(oooooooooo, mediaFormat, c4857o0o0o0o0, surface, mediaCrypto, 0);
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4829oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        oOoOoOoO mo8824oOooOoOooO(oOooOoOooO oooooooooo);
    }

    int dequeueInputBufferIndex();

    int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo);

    void flush();

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    boolean needsReconfiguration();

    /* renamed from: oOooOęoOooOၑę */
    void mo8822oOooOoOooO(int i, int i2, p039O0ooOO0ooO.oOoOoOoO oooooooo, long j, int i3);

    /* renamed from: oOoooĚoOoooюĚ */
    void mo8823oOooooOooo(InterfaceC0268oOoOoOoO interfaceC0268oOoOoOoO, Handler handler);

    void queueInputBuffer(int i, int i2, int i3, long j, int i4);

    void release();

    void releaseOutputBuffer(int i, long j);

    void releaseOutputBuffer(int i, boolean z);

    void setOutputSurface(Surface surface);

    void setParameters(Bundle bundle);

    void setVideoScalingMode(int i);
}
