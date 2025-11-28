package com.google.android.exoplayer2.audio;

import com.google.common.base.O0o00O0o00;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public interface AudioProcessor {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final ByteBuffer f10108oOooOoOooO = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {
        public UnhandledAudioFormatException(oOooOoOooO oooooooooo) {
            super("Unhandled format: " + oooooooooo);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.AudioProcessor$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final oOooOoOooO f10109O000oO000o = new oOooOoOooO(-1, -1, -1);

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f10110oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f10111oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f10112oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f10113oOooooOooo;

        public oOooOoOooO(int i, int i2, int i3) {
            this.f10112oOooOoOooO = i;
            this.f10113oOooooOooo = i2;
            this.f10111oOoOoOoO = i3;
            this.f10110oOOoooOOoo = AbstractC6462OooOoOooOo.m17643o0o0Oo0o0O(i3) ? AbstractC6462OooOoOooOo.m17628o00Ooo00Oo(i3, i2) : -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof oOooOoOooO)) {
                return false;
            }
            oOooOoOooO oooooooooo = (oOooOoOooO) obj;
            return this.f10112oOooOoOooO == oooooooooo.f10112oOooOoOooO && this.f10113oOooooOooo == oooooooooo.f10113oOooooOooo && this.f10111oOoOoOoO == oooooooooo.f10111oOoOoOoO;
        }

        public int hashCode() {
            return O0o00O0o00.m10675oOooooOooo(Integer.valueOf(this.f10112oOooOoOooO), Integer.valueOf(this.f10113oOooooOooo), Integer.valueOf(this.f10111oOoOoOoO));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f10112oOooOoOooO + ", channelCount=" + this.f10113oOooooOooo + ", encoding=" + this.f10111oOoOoOoO + AbstractJsonLexerKt.END_LIST;
        }
    }

    void flush();

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    oOooOoOooO mo8361oOooOoOooO(oOooOoOooO oooooooooo);

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();
}
