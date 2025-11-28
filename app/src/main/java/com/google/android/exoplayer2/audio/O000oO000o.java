package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.audio.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o extends oOOoooOOoo {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int[] f10208O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int[] f10209O0OooO0Ooo;

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void mo8445O00ooO00oo() {
        this.f10209O0OooO0Ooo = null;
        this.f10208O0Oo0O0Oo0 = null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m8446O0OOoO0OOo(int[] iArr) {
        this.f10208O0Oo0O0Oo0 = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo8447oOOoooOOoo() {
        this.f10209O0OooO0Ooo = this.f10208O0Oo0O0Oo0;
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public AudioProcessor.oOooOoOooO mo8448oOoOoOoO(AudioProcessor.oOooOoOooO oooooooooo) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f10208O0Oo0O0Oo0;
        if (iArr == null) {
            return AudioProcessor.oOooOoOooO.f10109O000oO000o;
        }
        if (oooooooooo.f10111oOoOoOoO != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(oooooooooo);
        }
        boolean z = oooooooooo.f10113oOooooOooo != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= oooooooooo.f10113oOooooOooo) {
                throw new AudioProcessor.UnhandledAudioFormatException(oooooooooo);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new AudioProcessor.oOooOoOooO(oooooooooo.f10112oOooOoOooO, iArr.length, 2) : AudioProcessor.oOooOoOooO.f10109O000oO000o;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10209O0OooO0Ooo);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM8508O0O0oO0O0o = m8508O0O0oO0O0o(((iLimit - iPosition) / this.f10277oOooooOooo.f10110oOOoooOOoo) * this.f10276oOoOoOoO.f10110oOOoooOOoo);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferM8508O0O0oO0O0o.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.f10277oOooooOooo.f10110oOOoooOOoo;
        }
        byteBuffer.position(iLimit);
        byteBufferM8508O0O0oO0O0o.flip();
    }
}
