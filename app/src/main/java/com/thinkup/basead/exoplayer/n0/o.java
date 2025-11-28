package com.thinkup.basead.exoplayer.n0;

import com.thinkup.basead.exoplayer.mn.o00;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.oo0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class o {
    public final int m;
    public final int n;
    public final List<byte[]> o;
    public final int o0;
    public final float oo;

    private o(List<byte[]> list, int i, int i2, int i3, float f) {
        this.o = list;
        this.m = i;
        this.n = i2;
        this.o0 = i3;
        this.oo = f;
    }

    private static byte[] m(o0n o0nVar) {
        int iOo = o0nVar.oo();
        int iN = o0nVar.n();
        o0nVar.o0(iOo);
        return com.thinkup.basead.exoplayer.mn.o0.o(o0nVar.o, iN, iOo);
    }

    public static o o(o0n o0nVar) throws oo0 {
        float f;
        int i;
        int i2;
        try {
            o0nVar.o0(4);
            int iO0 = (o0nVar.o0() & 3) + 1;
            if (iO0 == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iO02 = o0nVar.o0() & 31;
            for (int i3 = 0; i3 < iO02; i3++) {
                arrayList.add(m(o0nVar));
            }
            int iO03 = o0nVar.o0();
            for (int i4 = 0; i4 < iO03; i4++) {
                arrayList.add(m(o0nVar));
            }
            if (iO02 > 0) {
                o00.m mVarO = o00.o((byte[]) arrayList.get(0), iO0, ((byte[]) arrayList.get(0)).length);
                int i5 = mVarO.m;
                int i6 = mVarO.n;
                f = mVarO.o0;
                i = i5;
                i2 = i6;
            } else {
                f = 1.0f;
                i = -1;
                i2 = -1;
            }
            return new o(arrayList, iO0, i, i2, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new oo0("Error parsing AVC config", e);
        }
    }
}
