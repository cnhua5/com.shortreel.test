package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p211o0Ooo0Oo.O000oO000o;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class ContentDataSource extends O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ContentResolver f11849O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Uri f11850O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public AssetFileDescriptor f11851O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public FileInputStream f11852O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f11853O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f11854O0OooO0Ooo;

    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i) {
            super(iOException, i);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f11849O000oO000o = context.getContentResolver();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        this.f11850O00ooO00oo = null;
        try {
            try {
                FileInputStream fileInputStream = this.f11852O0OOoO0OOo;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f11852O0OOoO0OOo = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f11851O0O0oO0O0o;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e, 2000);
                    }
                } finally {
                    this.f11851O0O0oO0O0o = null;
                    if (this.f11854O0OooO0Ooo) {
                        this.f11854O0OooO0Ooo = false;
                        m16898oOOoooOOoo();
                    }
                }
            } catch (Throwable th) {
                this.f11852O0OOoO0OOo = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f11851O0O0oO0O0o;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f11851O0O0oO0O0o = null;
                        if (this.f11854O0OooO0Ooo) {
                            this.f11854O0OooO0Ooo = false;
                            m16898oOOoooOOoo();
                        }
                        throw th;
                    } finally {
                        this.f11851O0O0oO0O0o = null;
                        if (this.f11854O0OooO0Ooo) {
                            this.f11854O0OooO0Ooo = false;
                            m16898oOOoooOOoo();
                        }
                    }
                } catch (IOException e2) {
                    throw new ContentDataSourceException(e2, 2000);
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSourceException(e3, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f11850O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = o0o00O0o00.f17165oOooOoOooO;
            this.f11850O00ooO00oo = uri;
            m16896O000oO000o(o0o00O0o00);
            if ("content".equals(o0o00O0o00.f17165oOooOoOooO.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f11849O000oO000o.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f11849O000oO000o.openAssetFileDescriptor(uri, "r");
            }
            this.f11851O0O0oO0O0o = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uri), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f11852O0OOoO0OOo = fileInputStream;
            if (length != -1 && o0o00O0o00.f17158O0O0oO0O0o > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(o0o00O0o00.f17158O0O0oO0O0o + startOffset) - startOffset;
            if (jSkip != o0o00O0o00.f17158O0O0oO0O0o) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f11853O0Oo0O0Oo0 = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f11853O0Oo0O0Oo0 = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j = length - jSkip;
                this.f11853O0Oo0O0Oo0 = j;
                if (j < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long jMin = o0o00O0o00.f17159O0OOoO0OOo;
            if (jMin != -1) {
                long j2 = this.f11853O0Oo0O0Oo0;
                if (j2 != -1) {
                    jMin = Math.min(j2, jMin);
                }
                this.f11853O0Oo0O0Oo0 = jMin;
            }
            this.f11854O0OooO0Ooo = true;
            m16897O00ooO00oo(o0o00O0o00);
            long j3 = o0o00O0o00.f17159O0OOoO0OOo;
            return j3 != -1 ? j3 : this.f11853O0Oo0O0Oo0;
        } catch (ContentDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new ContentDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f11853O0Oo0O0Oo0;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new ContentDataSourceException(e, 2000);
            }
        }
        int i3 = ((FileInputStream) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11852O0OOoO0OOo)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.f11853O0Oo0O0Oo0;
        if (j2 != -1) {
            this.f11853O0Oo0O0Oo0 = j2 - i3;
        }
        m16899oOoOoOoO(i3);
        return i3;
    }
}
