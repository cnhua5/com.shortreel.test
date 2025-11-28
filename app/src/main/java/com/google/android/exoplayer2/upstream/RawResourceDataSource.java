package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import p211o0Ooo0Oo.O000oO000o;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class RawResourceDataSource extends O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Resources f11886O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f11887O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Uri f11888O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public AssetFileDescriptor f11889O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public InputStream f11890O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public long f11891O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f11892O0o00O0o00;

    public static class RawResourceDataSourceException extends DataSourceException {
        public RawResourceDataSourceException(String str, Throwable th, int i) {
            super(str, th, i);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f11886O000oO000o = context.getResources();
        this.f11887O00ooO00oo = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        this.f11888O0O0oO0O0o = null;
        try {
            try {
                InputStream inputStream = this.f11890O0Oo0O0Oo0;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f11890O0Oo0O0Oo0 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f11889O0OOoO0OOo;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(null, e, 2000);
                    }
                } finally {
                    this.f11889O0OOoO0OOo = null;
                    if (this.f11892O0o00O0o00) {
                        this.f11892O0o00O0o00 = false;
                        m16898oOOoooOOoo();
                    }
                }
            } catch (Throwable th) {
                this.f11890O0Oo0O0Oo0 = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f11889O0OOoO0OOo;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f11889O0OOoO0OOo = null;
                        if (this.f11892O0o00O0o00) {
                            this.f11892O0o00O0o00 = false;
                            m16898oOOoooOOoo();
                        }
                        throw th;
                    } finally {
                        this.f11889O0OOoO0OOo = null;
                        if (this.f11892O0o00O0o00) {
                            this.f11892O0o00O0o00 = false;
                            m16898oOOoooOOoo();
                        }
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(null, e2, 2000);
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSourceException(null, e3, 2000);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f11888O0O0oO0O0o;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) throws DataSourceException, Resources.NotFoundException, NumberFormatException {
        int identifier;
        String str;
        Uri uri = o0o00O0o00.f17165oOooOoOooO;
        this.f11888O0O0oO0O0o = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) AbstractC6466oOooOoOooO.m17693O000oO000o(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new RawResourceDataSourceException("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(uri.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(host)) {
                str = "";
            } else {
                str = host + ":";
            }
            sb.append(str);
            sb.append(strSubstring);
            identifier = this.f11886O000oO000o.getIdentifier(sb.toString(), "raw", this.f11887O00ooO00oo);
            if (identifier == 0) {
                throw new RawResourceDataSourceException("Resource not found.", null, 2005);
            }
        }
        m16896O000oO000o(o0o00O0o00);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f11886O000oO000o.openRawResourceFd(identifier);
            this.f11889O0OOoO0OOo = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                throw new RawResourceDataSourceException("Resource is compressed: " + uri, null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.f11890O0Oo0O0Oo0 = fileInputStream;
            if (length != -1) {
                try {
                    if (o0o00O0o00.f17158O0O0oO0O0o > length) {
                        throw new RawResourceDataSourceException(null, null, 2008);
                    }
                } catch (RawResourceDataSourceException e) {
                    throw e;
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(null, e2, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(o0o00O0o00.f17158O0O0oO0O0o + startOffset) - startOffset;
            if (jSkip != o0o00O0o00.f17158O0O0oO0O0o) {
                throw new RawResourceDataSourceException(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.f11891O0OooO0Ooo = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.f11891O0OooO0Ooo = size;
                    if (size < 0) {
                        throw new RawResourceDataSourceException(null, null, 2008);
                    }
                }
            } else {
                long j = length - jSkip;
                this.f11891O0OooO0Ooo = j;
                if (j < 0) {
                    throw new DataSourceException(2008);
                }
            }
            long jMin = o0o00O0o00.f17159O0OOoO0OOo;
            if (jMin != -1) {
                long j2 = this.f11891O0OooO0Ooo;
                if (j2 != -1) {
                    jMin = Math.min(j2, jMin);
                }
                this.f11891O0OooO0Ooo = jMin;
            }
            this.f11892O0o00O0o00 = true;
            m16897O00ooO00oo(o0o00O0o00);
            long j3 = o0o00O0o00.f17159O0OOoO0OOo;
            return j3 != -1 ? j3 : this.f11891O0OooO0Ooo;
        } catch (Resources.NotFoundException e3) {
            throw new RawResourceDataSourceException(null, e3, 2005);
        }
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f11891O0OooO0Ooo;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new RawResourceDataSourceException(null, e, 2000);
            }
        }
        int i3 = ((InputStream) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11890O0Oo0O0Oo0)).read(bArr, i, i2);
        if (i3 == -1) {
            if (this.f11891O0OooO0Ooo == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j2 = this.f11891O0OooO0Ooo;
        if (j2 != -1) {
            this.f11891O0OooO0Ooo = j2 - i3;
        }
        m16899oOoOoOoO(i3);
        return i3;
    }
}
