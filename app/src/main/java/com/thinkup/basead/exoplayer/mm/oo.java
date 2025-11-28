package com.thinkup.basead.exoplayer.mm;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes7.dex */
public final class oo implements m0 {
    private final omn<? super oo> m;
    private Uri n;
    private final ContentResolver o;
    private AssetFileDescriptor o0;
    private long om;
    private boolean on;
    private FileInputStream oo;

    public static class o extends IOException {
        public o(IOException iOException) {
            super(iOException);
        }
    }

    private oo(Context context) {
        this(context, null);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() {
        this.n = null;
        try {
            try {
                FileInputStream fileInputStream = this.oo;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.oo = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.o0;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new o(e);
                    }
                } finally {
                    this.o0 = null;
                    if (this.on) {
                        this.on = false;
                        omn<? super oo> omnVar = this.m;
                        if (omnVar != null) {
                            omnVar.n();
                        }
                    }
                }
            } catch (IOException e2) {
                throw new o(e2);
            }
        } catch (Throwable th) {
            this.oo = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.o0;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.o0 = null;
                    if (this.on) {
                        this.on = false;
                        omn<? super oo> omnVar2 = this.m;
                        if (omnVar2 != null) {
                            omnVar2.n();
                        }
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new o(e3);
                }
            } finally {
                this.o0 = null;
                if (this.on) {
                    this.on = false;
                    omn<? super oo> omnVar3 = this.m;
                    if (omnVar3 != null) {
                        omnVar3.n();
                    }
                }
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(mn mnVar) throws IOException {
        try {
            Uri uri = mnVar.n;
            this.n = uri;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.o.openAssetFileDescriptor(uri, "r");
            this.o0 = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.n);
            }
            this.oo = new FileInputStream(this.o0.getFileDescriptor());
            long startOffset = this.o0.getStartOffset();
            long jSkip = this.oo.skip(mnVar.om + startOffset) - startOffset;
            if (jSkip != mnVar.om) {
                throw new EOFException();
            }
            long j = mnVar.on;
            long jPosition = -1;
            if (j != -1) {
                this.om = j;
            } else {
                long length = this.o0.getLength();
                if (length == -1) {
                    FileChannel channel = this.oo.getChannel();
                    long size = channel.size();
                    if (size != 0) {
                        jPosition = size - channel.position();
                    }
                    this.om = jPosition;
                } else {
                    this.om = length - jSkip;
                }
            }
            this.on = true;
            omn<? super oo> omnVar = this.m;
            if (omnVar != null) {
                omnVar.m();
            }
            return this.om;
        } catch (IOException e) {
            throw new o(e);
        }
    }

    public oo(Context context, omn<? super oo> omnVar) {
        this.o = context.getContentResolver();
        this.m = omnVar;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.om;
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
        int i3 = this.oo.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.om == -1) {
                return -1;
            }
            throw new o(new EOFException());
        }
        long j2 = this.om;
        if (j2 != -1) {
            this.om = j2 - i3;
        }
        omn<? super oo> omnVar = this.m;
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
