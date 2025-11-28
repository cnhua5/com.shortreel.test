package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import kotlin.UByte;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.audio.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0Oo0O0Oo0 extends oOOoooOOoo {
    @Override // com.google.android.exoplayer2.audio.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public AudioProcessor.oOooOoOooO mo8448oOoOoOoO(AudioProcessor.oOooOoOooO oooooooooo) throws AudioProcessor.UnhandledAudioFormatException {
        int i = oooooooooo.f10111oOoOoOoO;
        if (i == 3 || i == 2 || i == 268435456 || i == 536870912 || i == 805306368 || i == 4) {
            return i != 2 ? new AudioProcessor.oOooOoOooO(oooooooooo.f10112oOooOoOooO, oooooooooo.f10113oOooooOooo, 2) : AudioProcessor.oOooOoOooO.f10109O000oO000o;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(oooooooooo);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.f10277oOooooOooo.f10111oOoOoOoO;
        if (i2 == 3) {
            i *= 2;
        } else if (i2 == 4) {
            i /= 2;
        } else if (i2 != 268435456) {
            if (i2 != 536870912) {
                if (i2 != 805306368) {
                    throw new IllegalStateException();
                }
                i /= 2;
            } else {
                i /= 3;
                i *= 2;
            }
        }
        ByteBuffer byteBufferM8508O0O0oO0O0o = m8508O0O0oO0O0o(i);
        int i3 = this.f10277oOooooOooo.f10111oOoOoOoO;
        if (i3 == 3) {
            while (iPosition < iLimit) {
                byteBufferM8508O0O0oO0O0o.put((byte) 0);
                byteBufferM8508O0O0oO0O0o.put((byte) ((byteBuffer.get(iPosition) & UByte.MAX_VALUE) - 128));
                iPosition++;
            }
        } else if (i3 == 4) {
            while (iPosition < iLimit) {
                short sM17594O0oOOO0oOO = (short) (AbstractC6462OooOoOooOo.m17594O0oOOO0oOO(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM8508O0O0oO0O0o.put((byte) (sM17594O0oOOO0oOO & 255));
                byteBufferM8508O0O0oO0O0o.put((byte) ((sM17594O0oOOO0oOO >> 8) & 255));
                iPosition += 4;
            }
        } else if (i3 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM8508O0O0oO0O0o.put(byteBuffer.get(iPosition + 1));
                byteBufferM8508O0O0oO0O0o.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i3 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferM8508O0O0oO0O0o.put(byteBuffer.get(iPosition + 1));
                byteBufferM8508O0O0oO0O0o.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i3 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM8508O0O0oO0O0o.put(byteBuffer.get(iPosition + 2));
                byteBufferM8508O0O0oO0O0o.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM8508O0O0oO0O0o.flip();
    }
}
