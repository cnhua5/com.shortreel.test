package com.google.android.exoplayer2.audio;

import android.media.AudioDeviceInfo;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4906oo0O0oo0O0;
import java.nio.ByteBuffer;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p048O0oO0o.O0ooO0oo;

/* loaded from: classes4.dex */
public interface AudioSink {

    public static final class InitializationException extends Exception {
        public final int audioTrackState;
        public final C4857o0o0o0o0 format;
        public final boolean isRecoverable;

        public InitializationException(int i, int i2, int i3, int i4, C4857o0o0o0o0 c4857o0o0o0o0, boolean z, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(i4);
            sb.append(")");
            sb.append(" ");
            sb.append(c4857o0o0o0o0);
            sb.append(z ? " (recoverable)" : "");
            super(sb.toString(), exc);
            this.audioTrackState = i;
            this.isRecoverable = z;
            this.format = c4857o0o0o0o0;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        public UnexpectedDiscontinuityException(long j, long j2) {
            super("Unexpected audio track timestamp discontinuity: expected " + j2 + ", got " + j);
            this.actualPresentationTimeUs = j;
            this.expectedPresentationTimeUs = j2;
        }
    }

    public static final class WriteException extends Exception {
        public final int errorCode;
        public final C4857o0o0o0o0 format;
        public final boolean isRecoverable;

        public WriteException(int i, C4857o0o0o0o0 c4857o0o0o0o0, boolean z) {
            super("AudioTrack write failed: " + i);
            this.isRecoverable = z;
            this.errorCode = i;
            this.format = c4857o0o0o0o0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.AudioSink$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onAudioSinkError(Exception exc);

        void onOffloadBufferEmptying();

        void onOffloadBufferFull();

        void onPositionAdvancing(long j);

        void onPositionDiscontinuity();

        void onSkipSilenceEnabledChanged(boolean z);

        void onUnderrun(int i, long j, long j2);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    void mo8362O000oO000o();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    void mo8363O00ooO00oo(C0933o0oO0o0oO0 c0933o0oO0o0oO0);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    void mo8364O0O0oO0O0o(oOooOoOooO oooooooooo);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    int mo8365O0OOoO0OOo(C4857o0o0o0o0 c4857o0o0o0o0);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    void mo8366O0Oo0O0Oo0(C4857o0o0o0o0 c4857o0o0o0o0, int i, int[] iArr);

    void disableTunneling();

    void enableTunnelingV21();

    void flush();

    long getCurrentPositionUs(boolean z);

    C4906oo0O0oo0O0 getPlaybackParameters();

    boolean handleBuffer(ByteBuffer byteBuffer, long j, int i);

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    void mo8367oOOoooOOoo(O0ooO0oo o0ooO0oo);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    void mo8368oOoOoOoO(C4810oOooOoOooO c4810oOooOoOooO);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    boolean mo8369oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    void mo8370oOooooOooo(C4906oo0O0oo0O0 c4906oo0O0oo0O0);

    void pause();

    void play();

    void playToEndOfStream();

    void reset();

    void setAudioSessionId(int i);

    default void setOutputStreamOffsetUs(long j) {
    }

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    void setSkipSilenceEnabled(boolean z);

    void setVolume(float f);

    public static final class ConfigurationException extends Exception {
        public final C4857o0o0o0o0 format;

        public ConfigurationException(Throwable th, C4857o0o0o0o0 c4857o0o0o0o0) {
            super(th);
            this.format = c4857o0o0o0o0;
        }

        public ConfigurationException(String str, C4857o0o0o0o0 c4857o0o0o0o0) {
            super(str);
            this.format = c4857o0o0o0o0;
        }
    }
}
