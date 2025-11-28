package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.audio.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4809O0o0OO0o0O extends oOOoooOOoo {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f10264O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f10265O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f10266O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f10267O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public byte[] f10268O0o0oO0o0o = AbstractC6462OooOoOooOo.f17690O00ooO00oo;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public int f10269O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public long f10270O0oOOO0oOO;

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: O000oŠO000o͗Š */
    public void mo8490O000oO000o() {
        if (this.f10266O0o00O0o00) {
            if (this.f10269O0oO0O0oO0 > 0) {
                this.f10270O0oOOO0oOO += r0 / this.f10277oOooooOooo.f10110oOOoooOOoo;
            }
            this.f10269O0oO0O0oO0 = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: O00ooťO00ooӂť */
    public void mo8445O00ooO00oo() {
        this.f10268O0o0oO0o0o = AbstractC6462OooOoOooOo.f17690O00ooO00oo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long m8505O0OOoO0OOo() {
        return this.f10270O0oOOO0oOO;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m8506O0Oo0O0Oo0() {
        this.f10270O0oOOO0oOO = 0L;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m8507O0OooO0Ooo(int i, int i2) {
        this.f10264O0Oo0O0Oo0 = i;
        this.f10265O0OooO0Ooo = i2;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo, com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.f10269O0oO0O0oO0) > 0) {
            m8508O0O0oO0O0o(i).put(this.f10268O0o0oO0o0o, 0, this.f10269O0oO0O0oO0).flip();
            this.f10269O0oO0O0oO0 = 0;
        }
        return super.getOutput();
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded() && this.f10269O0oO0O0oO0 == 0;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public void mo8447oOOoooOOoo() {
        if (this.f10266O0o00O0o00) {
            this.f10266O0o00O0o00 = false;
            int i = this.f10265O0OooO0Ooo;
            int i2 = this.f10277oOooooOooo.f10110oOOoooOOoo;
            this.f10268O0o0oO0o0o = new byte[i * i2];
            this.f10267O0o0OO0o0O = this.f10264O0Oo0O0Oo0 * i2;
        }
        this.f10269O0oO0O0oO0 = 0;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public AudioProcessor.oOooOoOooO mo8448oOoOoOoO(AudioProcessor.oOooOoOooO oooooooooo) throws AudioProcessor.UnhandledAudioFormatException {
        if (oooooooooo.f10111oOoOoOoO != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(oooooooooo);
        }
        this.f10266O0o00O0o00 = true;
        return (this.f10264O0Oo0O0Oo0 == 0 && this.f10265O0OooO0Ooo == 0) ? AudioProcessor.oOooOoOooO.f10109O000oO000o : oooooooooo;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.f10267O0o0OO0o0O);
        this.f10270O0oOOO0oOO += iMin / this.f10277oOooooOooo.f10110oOOoooOOoo;
        this.f10267O0o0OO0o0O -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f10267O0o0OO0o0O > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.f10269O0oO0O0oO0 + i2) - this.f10268O0o0oO0o0o.length;
        ByteBuffer byteBufferM8508O0O0oO0O0o = m8508O0O0oO0O0o(length);
        int iM17595O0oOoO0oOo = AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(length, 0, this.f10269O0oO0O0oO0);
        byteBufferM8508O0O0oO0O0o.put(this.f10268O0o0oO0o0o, 0, iM17595O0oOoO0oOo);
        int iM17595O0oOoO0oOo2 = AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(length - iM17595O0oOoO0oOo, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iM17595O0oOoO0oOo2);
        byteBufferM8508O0O0oO0O0o.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iM17595O0oOoO0oOo2;
        int i4 = this.f10269O0oO0O0oO0 - iM17595O0oOoO0oOo;
        this.f10269O0oO0O0oO0 = i4;
        byte[] bArr = this.f10268O0o0oO0o0o;
        System.arraycopy(bArr, iM17595O0oOoO0oOo, bArr, 0, i4);
        byteBuffer.get(this.f10268O0o0oO0o0o, this.f10269O0oO0O0oO0, i3);
        this.f10269O0oO0O0oO0 += i3;
        byteBufferM8508O0O0oO0O0o.flip();
    }
}
