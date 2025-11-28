package com.thinkup.basead.exoplayer.mm;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes7.dex */
public final class omo implements m0 {
    public static final String o = "rawresource";
    private final Resources m;
    private boolean m0;
    private final omn<? super omo> n;
    private Uri o0;
    private InputStream om;
    private long on;
    private AssetFileDescriptor oo;

    public static class o extends IOException {
        public o(String str) {
            super(str);
        }

        public o(IOException iOException) {
            super(iOException);
        }
    }

    private omo(Context context) {
        this(context, null);
    }

    private static Uri o(int i) {
        return Uri.parse("rawresource:///".concat(String.valueOf(i)));
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() {
        this.o0 = null;
        try {
            try {
                InputStream inputStream = this.om;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.om = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.oo;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new o(e);
                    }
                } finally {
                    this.oo = null;
                    if (this.m0) {
                        this.m0 = false;
                        omn<? super omo> omnVar = this.n;
                        if (omnVar != null) {
                            omnVar.n();
                        }
                    }
                }
            } catch (IOException e2) {
                throw new o(e2);
            }
        } catch (Throwable th) {
            this.om = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.oo;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.oo = null;
                    if (this.m0) {
                        this.m0 = false;
                        omn<? super omo> omnVar2 = this.n;
                        if (omnVar2 != null) {
                            omnVar2.n();
                        }
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new o(e3);
                }
            } finally {
                this.oo = null;
                if (this.m0) {
                    this.m0 = false;
                    omn<? super omo> omnVar3 = this.n;
                    if (omnVar3 != null) {
                        omnVar3.n();
                    }
                }
            }
        }
    }

    public omo(Context context, omn<? super omo> omnVar) {
        this.m = context.getResources();
        this.n = omnVar;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(mn mnVar) throws NumberFormatException, IOException {
        try {
            Uri uri = mnVar.n;
            this.o0 = uri;
            if (!TextUtils.equals("rawresource", uri.getScheme())) {
                throw new o("URI must use scheme rawresource");
            }
            try {
                this.oo = this.m.openRawResourceFd(Integer.parseInt(this.o0.getLastPathSegment()));
                FileInputStream fileInputStream = new FileInputStream(this.oo.getFileDescriptor());
                this.om = fileInputStream;
                fileInputStream.skip(this.oo.getStartOffset());
                if (this.om.skip(mnVar.om) < mnVar.om) {
                    throw new EOFException();
                }
                long j = mnVar.on;
                long j2 = -1;
                if (j != -1) {
                    this.on = j;
                } else {
                    long length = this.oo.getLength();
                    if (length != -1) {
                        j2 = length - mnVar.om;
                    }
                    this.on = j2;
                }
                this.m0 = true;
                omn<? super omo> omnVar = this.n;
                if (omnVar != null) {
                    omnVar.m();
                }
                return this.on;
            } catch (NumberFormatException unused) {
                throw new o("Resource identifier must be an integer.");
            }
        } catch (IOException e) {
            throw new o(e);
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.on;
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
        int i3 = this.om.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.on == -1) {
                return -1;
            }
            throw new o(new EOFException());
        }
        long j2 = this.on;
        if (j2 != -1) {
            this.on = j2 - i3;
        }
        omn<? super omo> omnVar = this.n;
        if (omnVar != null) {
            omnVar.o(i3);
        }
        return i3;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final Uri o() {
        return this.o0;
    }
}
