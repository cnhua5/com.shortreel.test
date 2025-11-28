package com.thinkup.basead.exoplayer.mm;

import android.net.Uri;
import android.util.Base64;
import com.thinkup.basead.exoplayer.mn.m00;
import java.net.URLDecoder;

/* loaded from: classes7.dex */
public final class om implements m0 {
    public static final String o = "data";
    private mn m;
    private int n;
    private byte[] o0;

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() {
        this.m = null;
        this.o0 = null;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(mn mnVar) throws com.thinkup.basead.exoplayer.oo0 {
        this.m = mnVar;
        Uri uri = mnVar.n;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            throw new com.thinkup.basead.exoplayer.oo0("Unsupported scheme: ".concat(String.valueOf(scheme)));
        }
        String[] strArrO = m00.o(uri.getSchemeSpecificPart(), ",");
        if (strArrO.length != 2) {
            throw new com.thinkup.basead.exoplayer.oo0("Unexpected URI format: ".concat(String.valueOf(uri)));
        }
        String str = strArrO[1];
        if (strArrO[0].contains(";base64")) {
            try {
                this.o0 = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw new com.thinkup.basead.exoplayer.oo0("Error while parsing Base64 encoded string: ".concat(String.valueOf(str)), e);
            }
        } else {
            this.o0 = URLDecoder.decode(str, "US-ASCII").getBytes();
        }
        return this.o0.length;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.o0.length - this.n;
        if (length == 0) {
            return -1;
        }
        int iMin = Math.min(i2, length);
        System.arraycopy(this.o0, this.n, bArr, i, iMin);
        this.n += iMin;
        return iMin;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final Uri o() {
        mn mnVar = this.m;
        if (mnVar != null) {
            return mnVar.n;
        }
        return null;
    }
}
