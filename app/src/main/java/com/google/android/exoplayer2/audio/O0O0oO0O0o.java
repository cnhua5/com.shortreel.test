package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import kotlin.UByte;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.audio.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o extends oOOoooOOoo {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final int f10222O0Oo0O0Oo0 = Float.floatToIntBits(Float.NaN);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static void m8462O0OOoO0OOo(int i, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (i * 4.656612875245797E-10d));
        if (iFloatToIntBits == f10222O0Oo0O0Oo0) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public AudioProcessor.oOooOoOooO mo8448oOoOoOoO(AudioProcessor.oOooOoOooO oooooooooo) throws AudioProcessor.UnhandledAudioFormatException {
        int i = oooooooooo.f10111oOoOoOoO;
        if (AbstractC6462OooOoOooOo.m17644o0o0o0o0(i)) {
            return i != 4 ? new AudioProcessor.oOooOoOooO(oooooooooo.f10112oOooOoOooO, oooooooooo.f10113oOooooOooo, 4) : AudioProcessor.oOooOoOooO.f10109O000oO000o;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(oooooooooo);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM8508O0O0oO0O0o;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.f10277oOooooOooo.f10111oOoOoOoO;
        if (i2 == 536870912) {
            byteBufferM8508O0O0oO0O0o = m8508O0O0oO0O0o((i / 3) * 4);
            while (iPosition < iLimit) {
                m8462O0OOoO0OOo(((byteBuffer.get(iPosition) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 24), byteBufferM8508O0O0oO0O0o);
                iPosition += 3;
            }
        } else {
            if (i2 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferM8508O0O0oO0O0o = m8508O0O0oO0O0o(i);
            while (iPosition < iLimit) {
                m8462O0OOoO0OOo((byteBuffer.get(iPosition) & UByte.MAX_VALUE) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 3) & UByte.MAX_VALUE) << 24), byteBufferM8508O0O0oO0O0o);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM8508O0O0oO0O0o.flip();
    }
}
