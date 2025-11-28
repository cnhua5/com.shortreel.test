package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p211o0Ooo0Oo.O000oO000o;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class AssetDataSource extends O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AssetManager f11844O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Uri f11845O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public InputStream f11846O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f11847O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f11848O0Oo0O0Oo0;

    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th, int i) {
            super(th, i);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f11844O000oO000o = context.getAssets();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        this.f11845O00ooO00oo = null;
        try {
            try {
                InputStream inputStream = this.f11846O0O0oO0O0o;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new AssetDataSourceException(e, 2000);
            }
        } finally {
            this.f11846O0O0oO0O0o = null;
            if (this.f11848O0Oo0O0Oo0) {
                this.f11848O0Oo0O0Oo0 = false;
                m16898oOOoooOOoo();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f11845O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) throws IOException {
        try {
            Uri uri = o0o00O0o00.f17165oOooOoOooO;
            this.f11845O00ooO00oo = uri;
            String strSubstring = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            m16896O000oO000o(o0o00O0o00);
            InputStream inputStreamOpen = this.f11844O000oO000o.open(strSubstring, 1);
            this.f11846O0O0oO0O0o = inputStreamOpen;
            if (inputStreamOpen.skip(o0o00O0o00.f17158O0O0oO0O0o) < o0o00O0o00.f17158O0O0oO0O0o) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j = o0o00O0o00.f17159O0OOoO0OOo;
            if (j != -1) {
                this.f11847O0OOoO0OOo = j;
            } else {
                long jAvailable = this.f11846O0O0oO0O0o.available();
                this.f11847O0OOoO0OOo = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f11847O0OOoO0OOo = -1L;
                }
            }
            this.f11848O0Oo0O0Oo0 = true;
            m16897O00ooO00oo(o0o00O0o00);
            return this.f11847O0OOoO0OOo;
        } catch (AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f11847O0OOoO0OOo;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new AssetDataSourceException(e, 2000);
            }
        }
        int i3 = ((InputStream) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f11846O0O0oO0O0o)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.f11847O0OOoO0OOo;
        if (j2 != -1) {
            this.f11847O0OOoO0OOo = j2 - i3;
        }
        m16899oOoOoOoO(i3);
        return i3;
    }
}
