package p211o0Ooo0Oo;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import java.util.Collections;
import java.util.Map;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo00oOo00o implements InterfaceC4963oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f17230oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long f17231oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Uri f17229oOoOoOoO = Uri.EMPTY;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Map f17228oOOoooOOoo = Collections.EMPTY_MAP;

    public Oo00oOo00o(InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO) {
        this.f17230oOooOoOooO = (InterfaceC4963oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC4963oOooOoOooO);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Map m16950O000oO000o() {
        return this.f17228oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m16951O00ooO00oo() {
        this.f17231oOooooOooo = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        this.f17230oOooOoOooO.close();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Map getResponseHeaders() {
        return this.f17230oOooOoOooO.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f17230oOooOoOooO.getUri();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Uri m16952oOOoooOOoo() {
        return this.f17229oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long m16953oOoOoOoO() {
        return this.f17231oOooooOooo;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) {
        this.f17229oOoOoOoO = o0o00O0o00.f17165oOooOoOooO;
        this.f17228oOOoooOOoo = Collections.EMPTY_MAP;
        long jMo9786oOooOoOooO = this.f17230oOooOoOooO.mo9786oOooOoOooO(o0o00O0o00);
        this.f17229oOoOoOoO = (Uri) AbstractC6466oOooOoOooO.m17693O000oO000o(getUri());
        this.f17228oOOoooOOoo = getResponseHeaders();
        return jMo9786oOooOoOooO;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC6373Oo0OoOo0Oo);
        this.f17230oOooOoOooO.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) {
        int i3 = this.f17230oOooOoOooO.read(bArr, i, i2);
        if (i3 != -1) {
            this.f17231oOooooOooo += i3;
        }
        return i3;
    }
}
