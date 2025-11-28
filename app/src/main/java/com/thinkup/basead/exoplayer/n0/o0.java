package com.thinkup.basead.exoplayer.n0;

import com.thinkup.basead.exoplayer.mn.o00;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.oo0;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class o0 {
    public final int m;
    public final List<byte[]> o;

    private o0(List<byte[]> list, int i) {
        this.o = list;
        this.m = i;
    }

    public static o0 o(o0n o0nVar) throws oo0 {
        try {
            o0nVar.o0(21);
            int iO0 = o0nVar.o0() & 3;
            int iO02 = o0nVar.o0();
            int iN = o0nVar.n();
            int i = 0;
            for (int i2 = 0; i2 < iO02; i2++) {
                o0nVar.o0(1);
                int iOo = o0nVar.oo();
                for (int i3 = 0; i3 < iOo; i3++) {
                    int iOo2 = o0nVar.oo();
                    i += iOo2 + 4;
                    o0nVar.o0(iOo2);
                }
            }
            o0nVar.n(iN);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < iO02; i5++) {
                o0nVar.o0(1);
                int iOo3 = o0nVar.oo();
                for (int i6 = 0; i6 < iOo3; i6++) {
                    int iOo4 = o0nVar.oo();
                    byte[] bArr2 = o00.o;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(o0nVar.o, o0nVar.n(), bArr, length, iOo4);
                    i4 = length + iOo4;
                    o0nVar.o0(iOo4);
                }
            }
            return new o0(i == 0 ? null : Collections.singletonList(bArr), iO0 + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new oo0("Error parsing HEVC config", e);
        }
    }
}
