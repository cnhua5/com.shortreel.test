package com.thinkup.basead.exoplayer.mm;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes7.dex */
public final class n implements m0 {
    private final omn<? super n> m;
    private Uri n;
    private final AssetManager o;
    private InputStream o0;
    private boolean om;
    private long oo;

    public static final class o extends IOException {
        public o(IOException iOException) {
            super(iOException);
        }
    }

    private n(Context context) {
        this(context, null);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() {
        this.n = null;
        try {
            try {
                InputStream inputStream = this.o0;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new o(e);
            }
        } finally {
            this.o0 = null;
            if (this.om) {
                this.om = false;
                omn<? super n> omnVar = this.m;
                if (omnVar != null) {
                    omnVar.n();
                }
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(mn mnVar) throws IOException {
        try {
            Uri uri = mnVar.n;
            this.n = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.o.open(path, 1);
            this.o0 = inputStreamOpen;
            if (inputStreamOpen.skip(mnVar.om) < mnVar.om) {
                throw new EOFException();
            }
            long j = mnVar.on;
            if (j != -1) {
                this.oo = j;
            } else {
                long jAvailable = this.o0.available();
                this.oo = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.oo = -1L;
                }
            }
            this.om = true;
            omn<? super n> omnVar = this.m;
            if (omnVar != null) {
                omnVar.m();
            }
            return this.oo;
        } catch (IOException e) {
            throw new o(e);
        }
    }

    public n(Context context, omn<? super n> omnVar) {
        this.o = context.getAssets();
        this.m = omnVar;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.oo;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new o(e);
            }
        }
        int i3 = this.o0.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.oo == -1) {
                return -1;
            }
            throw new o(new EOFException());
        }
        long j2 = this.oo;
        if (j2 != -1) {
            this.oo = j2 - i3;
        }
        omn<? super n> omnVar = this.m;
        if (omnVar != null) {
            omnVar.o(i3);
        }
        return i3;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final Uri o() {
        return this.n;
    }
}
