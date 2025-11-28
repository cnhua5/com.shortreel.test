package com.google.android.exoplayer2.audio;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.audio.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4808O0OooO0Ooo extends oOOoooOOoo {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final long f10237O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final long f10238O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final short f10239O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f10240O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f10241O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public byte[] f10242O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public byte[] f10243O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f10244O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f10245O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean f10246O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f10247O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public long f10248OOOoOOOo;

    public C4808O0OooO0Ooo() {
        this(150000L, 20000L, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo8490O000oO000o() {
        int i = this.f10245O0oo0O0oo0;
        if (i > 0) {
            m8496O0o0oO0o0o(this.f10242O0oO0O0oO0, i);
        }
        if (this.f10246O0oooO0ooo) {
            return;
        }
        this.f10248OOOoOOOo += this.f10247O0ooO0oo / this.f10240O0o0OO0o0O;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: O00ooťO00ooӂť */
    public void mo8445O00ooO00oo() {
        this.f10241O0o0oO0o0o = false;
        this.f10247O0ooO0oo = 0;
        byte[] bArr = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
        this.f10242O0oO0O0oO0 = bArr;
        this.f10243O0oOOO0oOO = bArr;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m8491O0OOoO0OOo(long j) {
        return (int) ((j * this.f10277oOooooOooo.f10112oOooOoOooO) / 1000000);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int m8492O0Oo0O0Oo0(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f10239O0o00O0o00);
        int i = this.f10240O0o0OO0o0O;
        return ((iLimit / i) * i) + i;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int m8493O0OooO0Ooo(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f10239O0o00O0o00) {
                int i = this.f10240O0o0OO0o0O;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long m8494O0o00O0o00() {
        return this.f10248OOOoOOOo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m8495O0o0OO0o0O(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m8508O0O0oO0O0o(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f10246O0oooO0ooo = true;
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m8496O0o0oO0o0o(byte[] bArr, int i) {
        m8508O0O0oO0O0o(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.f10246O0oooO0ooo = true;
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m8497O0oO0O0oO0(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM8493O0OooO0Ooo = m8493O0OooO0Ooo(byteBuffer);
        int iPosition = iM8493O0OooO0Ooo - byteBuffer.position();
        byte[] bArr = this.f10242O0oO0O0oO0;
        int length = bArr.length;
        int i = this.f10245O0oo0O0oo0;
        int i2 = length - i;
        if (iM8493O0OooO0Ooo < iLimit && iPosition < i2) {
            m8496O0o0oO0o0o(bArr, i);
            this.f10245O0oo0O0oo0 = 0;
            this.f10244O0oOoO0oOo = 0;
            return;
        }
        int iMin = Math.min(iPosition, i2);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f10242O0oO0O0oO0, this.f10245O0oo0O0oo0, iMin);
        int i3 = this.f10245O0oo0O0oo0 + iMin;
        this.f10245O0oo0O0oo0 = i3;
        byte[] bArr2 = this.f10242O0oO0O0oO0;
        if (i3 == bArr2.length) {
            if (this.f10246O0oooO0ooo) {
                m8496O0o0oO0o0o(bArr2, this.f10247O0ooO0oo);
                this.f10248OOOoOOOo += (this.f10245O0oo0O0oo0 - (this.f10247O0ooO0oo * 2)) / this.f10240O0o0OO0o0O;
            } else {
                this.f10248OOOoOOOo += (i3 - this.f10247O0ooO0oo) / this.f10240O0o0OO0o0O;
            }
            m8501O0ooO0oo(byteBuffer, this.f10242O0oO0O0oO0, this.f10245O0oo0O0oo0);
            this.f10245O0oo0O0oo0 = 0;
            this.f10244O0oOoO0oOo = 2;
        }
        byteBuffer.limit(iLimit);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m8498O0oOOO0oOO(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f10242O0oO0O0oO0.length));
        int iM8492O0Oo0O0Oo0 = m8492O0Oo0O0Oo0(byteBuffer);
        if (iM8492O0Oo0O0Oo0 == byteBuffer.position()) {
            this.f10244O0oOoO0oOo = 1;
        } else {
            byteBuffer.limit(iM8492O0Oo0O0Oo0);
            m8495O0o0OO0o0O(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m8499O0oOoO0oOo(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM8493O0OooO0Ooo = m8493O0OooO0Ooo(byteBuffer);
        byteBuffer.limit(iM8493O0OooO0Ooo);
        this.f10248OOOoOOOo += byteBuffer.remaining() / this.f10240O0o0OO0o0O;
        m8501O0ooO0oo(byteBuffer, this.f10243O0oOOO0oOO, this.f10247O0ooO0oo);
        if (iM8493O0OooO0Ooo < iLimit) {
            m8496O0o0oO0o0o(this.f10243O0oOOO0oOO, this.f10247O0ooO0oo);
            this.f10244O0oOoO0oOo = 0;
            byteBuffer.limit(iLimit);
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m8500O0oo0O0oo0(boolean z) {
        this.f10241O0o0oO0o0o = z;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m8501O0ooO0oo(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int iMin = Math.min(byteBuffer.remaining(), this.f10247O0ooO0oo);
        int i2 = this.f10247O0ooO0oo - iMin;
        System.arraycopy(bArr, i - i2, this.f10243O0oOOO0oOO, 0, i2);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f10243O0oOOO0oOO, i2, iMin);
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f10241O0o0oO0o0o;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public void mo8447oOOoooOOoo() {
        if (this.f10241O0o0oO0o0o) {
            this.f10240O0o0OO0o0O = this.f10277oOooooOooo.f10110oOOoooOOoo;
            int iM8491O0OOoO0OOo = m8491O0OOoO0OOo(this.f10237O0Oo0O0Oo0) * this.f10240O0o0OO0o0O;
            if (this.f10242O0oO0O0oO0.length != iM8491O0OOoO0OOo) {
                this.f10242O0oO0O0oO0 = new byte[iM8491O0OOoO0OOo];
            }
            int iM8491O0OOoO0OOo2 = m8491O0OOoO0OOo(this.f10238O0OooO0Ooo) * this.f10240O0o0OO0o0O;
            this.f10247O0ooO0oo = iM8491O0OOoO0OOo2;
            if (this.f10243O0oOOO0oOO.length != iM8491O0OOoO0OOo2) {
                this.f10243O0oOOO0oOO = new byte[iM8491O0OOoO0OOo2];
            }
        }
        this.f10244O0oOoO0oOo = 0;
        this.f10248OOOoOOOo = 0L;
        this.f10245O0oo0O0oo0 = 0;
        this.f10246O0oooO0ooo = false;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public AudioProcessor.oOooOoOooO mo8448oOoOoOoO(AudioProcessor.oOooOoOooO oooooooooo) throws AudioProcessor.UnhandledAudioFormatException {
        if (oooooooooo.f10111oOoOoOoO == 2) {
            return this.f10241O0o0oO0o0o ? oooooooooo : AudioProcessor.oOooOoOooO.f10109O000oO000o;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(oooooooooo);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m8509oOooooOooo()) {
            int i = this.f10244O0oOoO0oOo;
            if (i == 0) {
                m8498O0oOOO0oOO(byteBuffer);
            } else if (i == 1) {
                m8497O0oO0O0oO0(byteBuffer);
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                m8499O0oOoO0oOo(byteBuffer);
            }
        }
    }

    public C4808O0OooO0Ooo(long j, long j2, short s) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(j2 <= j);
        this.f10237O0Oo0O0Oo0 = j;
        this.f10238O0OooO0Ooo = j2;
        this.f10239O0o00O0o00 = s;
        byte[] bArr = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
        this.f10242O0oO0O0oO0 = bArr;
        this.f10243O0oOOO0oOO = bArr;
    }
}
