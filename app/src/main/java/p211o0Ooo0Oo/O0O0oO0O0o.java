package p211o0Ooo0Oo;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.common.base.O000oO000o;
import java.net.URLDecoder;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o extends O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public O0o00O0o00 f17146O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public byte[] f17147O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f17148O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f17149O0OOoO0OOo;

    public O0O0oO0O0o() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        if (this.f17147O00ooO00oo != null) {
            this.f17147O00ooO00oo = null;
            m16898oOOoooOOoo();
        }
        this.f17146O000oO000o = null;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        O0o00O0o00 o0o00O0o00 = this.f17146O000oO000o;
        if (o0o00O0o00 != null) {
            return o0o00O0o00.f17165oOooOoOooO;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) throws DataSourceException, ParserException {
        m16896O000oO000o(o0o00O0o00);
        this.f17146O000oO000o = o0o00O0o00;
        Uri uri = o0o00O0o00.f17165oOooOoOooO;
        String scheme = uri.getScheme();
        AbstractC6466oOooOoOooO.m17702oOooooOooo("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrM17661oOO00oOO00 = AbstractC6462OooOoOooOo.m17661oOO00oOO00(uri.getSchemeSpecificPart(), ",");
        if (strArrM17661oOO00oOO00.length != 2) {
            throw ParserException.m8357oOooooOooo("Unexpected URI format: " + uri, null);
        }
        String str = strArrM17661oOO00oOO00[1];
        if (strArrM17661oOO00oOO00[0].contains(";base64")) {
            try {
                this.f17147O00ooO00oo = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw ParserException.m8357oOooooOooo("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f17147O00ooO00oo = AbstractC6462OooOoOooOo.m17635o0OOOo0OOO(URLDecoder.decode(str, O000oO000o.f12352oOooOoOooO.name()));
        }
        long j = o0o00O0o00.f17158O0O0oO0O0o;
        byte[] bArr = this.f17147O00ooO00oo;
        if (j > bArr.length) {
            this.f17147O00ooO00oo = null;
            throw new DataSourceException(2008);
        }
        int i = (int) j;
        this.f17148O0O0oO0O0o = i;
        int length = bArr.length - i;
        this.f17149O0OOoO0OOo = length;
        long j2 = o0o00O0o00.f17159O0OOoO0OOo;
        if (j2 != -1) {
            this.f17149O0OOoO0OOo = (int) Math.min(length, j2);
        }
        m16897O00ooO00oo(o0o00O0o00);
        long j3 = o0o00O0o00.f17159O0OOoO0OOo;
        return j3 != -1 ? j3 : this.f17149O0OOoO0OOo;
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f17149O0OOoO0OOo;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f17147O00ooO00oo), this.f17148O0O0oO0O0o, bArr, i, iMin);
        this.f17148O0O0oO0O0o += iMin;
        this.f17149O0OOoO0OOo -= iMin;
        m16899oOoOoOoO(iMin);
        return iMin;
    }
}
