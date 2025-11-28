package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.google.android.exoplayer2.mediacodec.C4830oOooOoOooO;
import com.google.android.exoplayer2.mediacodec.oOoOoOoO;
import com.google.common.base.InterfaceC5165OOoOOOoO;
import java.nio.ByteBuffer;
import p061OO0oOO0o.O00ooO00oo;
import p061OO0oOO0o.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6460Ooo0OOoo0O;

/* renamed from: com.google.android.exoplayer2.mediacodec.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4830oOooOoOooO implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f10562O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f10563O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f10564oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOOoooOOoo f10565oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final MediaCodec f10566oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O00ooO00oo f10567oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.mediacodec.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo implements oOoOoOoO.InterfaceC4829oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final boolean f10568oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InterfaceC5165OOoOOOoO f10569oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC5165OOoOOOoO f10570oOooooOooo;

        public oOooooOooo(final int i, boolean z) {
            this(new InterfaceC5165OOoOOOoO() { // from class: OO0oȽOO0oݨȽ.oOoooĚoOoooюĚ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return C4830oOooOoOooO.oOooooOooo.m8872oOooooOooo(i);
                }
            }, new InterfaceC5165OOoOOOoO() { // from class: OO0oȽOO0oݨȽ.oOoOŞoOoO๓Ş
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return C4830oOooOoOooO.oOooooOooo.m8871oOoOoOoO(i);
                }
            }, z);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static /* synthetic */ HandlerThread m8871oOoOoOoO(int i) {
            return new HandlerThread(C4830oOooOoOooO.m8865O0OOoO0OOo(i));
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static /* synthetic */ HandlerThread m8872oOooooOooo(int i) {
            return new HandlerThread(C4830oOooOoOooO.m8864O0O0oO0O0o(i));
        }

        @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO.InterfaceC4829oOooooOooo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C4830oOooOoOooO mo8824oOooOoOooO(oOoOoOoO.oOooOoOooO oooooooooo) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            String str = oooooooooo.f10560oOooOoOooO.f10554oOooOoOooO;
            C4830oOooOoOooO c4830oOooOoOooO = null;
            try {
                AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    C4830oOooOoOooO c4830oOooOoOooO2 = new C4830oOooOoOooO(mediaCodecCreateByCodecName, (HandlerThread) this.f10569oOooOoOooO.get(), (HandlerThread) this.f10570oOooooOooo.get(), this.f10568oOoOoOoO);
                    try {
                        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
                        c4830oOooOoOooO2.m8869O0OooO0Ooo(oooooooooo.f10561oOooooOooo, oooooooooo.f10558oOOoooOOoo, oooooooooo.f10556O000oO000o, oooooooooo.f10557O00ooO00oo);
                        return c4830oOooOoOooO2;
                    } catch (Exception e) {
                        exc = e;
                        c4830oOooOoOooO = c4830oOooOoOooO2;
                        if (c4830oOooOoOooO != null) {
                            c4830oOooOoOooO.release();
                            throw exc;
                        }
                        if (mediaCodecCreateByCodecName == null) {
                            throw exc;
                        }
                        mediaCodecCreateByCodecName.release();
                        throw exc;
                    }
                } catch (Exception e2) {
                    exc = e2;
                }
            } catch (Exception e3) {
                exc = e3;
                mediaCodecCreateByCodecName = null;
            }
        }

        public oOooooOooo(InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO2, boolean z) {
            this.f10569oOooOoOooO = interfaceC5165OOoOOOoO;
            this.f10570oOooooOooo = interfaceC5165OOoOOOoO2;
            this.f10568oOoOoOoO = z;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static String m8864O0O0oO0O0o(int i) {
        return m8866O0Oo0O0Oo0(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m8865O0OOoO0OOo(int i) {
        return m8866O0Oo0O0Oo0(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String m8866O0Oo0O0Oo0(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m8868oOoOoOoO(C4830oOooOoOooO c4830oOooOoOooO, oOoOoOoO.InterfaceC0268oOoOoOoO interfaceC0268oOoOoOoO, MediaCodec mediaCodec, long j, long j2) {
        c4830oOooOoOooO.getClass();
        interfaceC0268oOoOoOoO.mo8859oOooOoOooO(c4830oOooOoOooO, j, j2);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m8869O0OooO0Ooo(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f10567oOooooOooo.m1273O0OOoO0OOo(this.f10566oOooOoOooO);
        AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("configureCodec");
        this.f10566oOooOoOooO.configure(mediaFormat, surface, mediaCrypto, i);
        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
        this.f10565oOoOoOoO.m1315O0oo0O0oo0();
        AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("startCodec");
        this.f10566oOooOoOooO.start();
        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
        this.f10563O00ooO00oo = 1;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m8870O0o00O0o00() {
        if (this.f10564oOOoooOOoo) {
            try {
                this.f10565oOoOoOoO.m1316O0ooO0oo();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public int dequeueInputBufferIndex() {
        this.f10565oOoOoOoO.m1311O0o0OO0o0O();
        return this.f10567oOooooOooo.m1282oOoOoOoO();
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        this.f10565oOoOoOoO.m1311O0o0OO0o0O();
        return this.f10567oOooooOooo.m1281oOOoooOOoo(bufferInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void flush() {
        this.f10565oOoOoOoO.m1309O0Oo0O0Oo0();
        this.f10566oOooOoOooO.flush();
        this.f10567oOooooOooo.m1270O000oO000o();
        this.f10566oOooOoOooO.start();
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public ByteBuffer getInputBuffer(int i) {
        return this.f10566oOooOoOooO.getInputBuffer(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public ByteBuffer getOutputBuffer(int i) {
        return this.f10566oOooOoOooO.getOutputBuffer(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public MediaFormat getOutputFormat() {
        return this.f10567oOooooOooo.m1272O0O0oO0O0o();
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo8822oOooOoOooO(int i, int i2, p039O0ooOO0ooO.oOoOoOoO oooooooo, long j, int i3) {
        this.f10565oOoOoOoO.m1313O0oO0O0oO0(i, i2, oooooooo, j, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo8823oOooooOooo(final oOoOoOoO.InterfaceC0268oOoOoOoO interfaceC0268oOoOoOoO, Handler handler) {
        m8870O0o00O0o00();
        this.f10566oOooOoOooO.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: OO0oȽOO0oݨȽ.oOooOęoOooOၑę
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                C4830oOooOoOooO.m8868oOoOoOoO(this.f1656oOooOoOooO, interfaceC0268oOoOoOoO, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.f10565oOoOoOoO.m1312O0o0oO0o0o(i, i2, i3, j, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void release() {
        try {
            if (this.f10563O00ooO00oo == 1) {
                this.f10565oOoOoOoO.m1314O0oOoO0oOo();
                this.f10567oOooooOooo.m1280O0oOOO0oOO();
            }
            this.f10563O00ooO00oo = 2;
            if (this.f10562O000oO000o) {
                return;
            }
            this.f10566oOooOoOooO.release();
            this.f10562O000oO000o = true;
        } catch (Throwable th) {
            if (!this.f10562O000oO000o) {
                this.f10566oOooOoOooO.release();
                this.f10562O000oO000o = true;
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void releaseOutputBuffer(int i, boolean z) {
        this.f10566oOooOoOooO.releaseOutputBuffer(i, z);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void setOutputSurface(Surface surface) {
        m8870O0o00O0o00();
        this.f10566oOooOoOooO.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void setParameters(Bundle bundle) {
        m8870O0o00O0o00();
        this.f10566oOooOoOooO.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void setVideoScalingMode(int i) {
        m8870O0o00O0o00();
        this.f10566oOooOoOooO.setVideoScalingMode(i);
    }

    public C4830oOooOoOooO(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z) {
        this.f10566oOooOoOooO = mediaCodec;
        this.f10567oOooooOooo = new O00ooO00oo(handlerThread);
        this.f10565oOoOoOoO = new oOOoooOOoo(mediaCodec, handlerThread2);
        this.f10564oOOoooOOoo = z;
        this.f10563O00ooO00oo = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO
    public void releaseOutputBuffer(int i, long j) {
        this.f10566oOooOoOooO.releaseOutputBuffer(i, j);
    }
}
