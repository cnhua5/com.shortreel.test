package p211o0Ooo0Oo;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import java.util.Map;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Oo0OOOo0OO implements InterfaceC4963oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f17232oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f17233oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f17234oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0OOoO0OOo f17235oOooooOooo;

    public Oo0OOOo0OO(InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, O0OOoO0OOo o0OOoO0OOo) {
        this.f17234oOooOoOooO = (InterfaceC4963oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC4963oOooOoOooO);
        this.f17235oOooooOooo = (O0OOoO0OOo) AbstractC6466oOooOoOooO.m17693O000oO000o(o0OOoO0OOo);
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        try {
            this.f17234oOooOoOooO.close();
        } finally {
            if (this.f17233oOoOoOoO) {
                this.f17233oOoOoOoO = false;
                this.f17235oOooooOooo.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Map getResponseHeaders() {
        return this.f17234oOooOoOooO.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f17234oOooOoOooO.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) {
        long jMo9786oOooOoOooO = this.f17234oOooOoOooO.mo9786oOooOoOooO(o0o00O0o00);
        this.f17232oOOoooOOoo = jMo9786oOooOoOooO;
        if (jMo9786oOooOoOooO == 0) {
            return 0L;
        }
        if (o0o00O0o00.f17159O0OOoO0OOo == -1 && jMo9786oOooOoOooO != -1) {
            o0o00O0o00 = o0o00O0o00.m16903O000oO000o(0L, jMo9786oOooOoOooO);
        }
        this.f17233oOoOoOoO = true;
        this.f17235oOooooOooo.mo10061oOooOoOooO(o0o00O0o00);
        return this.f17232oOOoooOOoo;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC6373Oo0OoOo0Oo);
        this.f17234oOooOoOooO.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) {
        if (this.f17232oOOoooOOoo == 0) {
            return -1;
        }
        int i3 = this.f17234oOooOoOooO.read(bArr, i, i2);
        if (i3 > 0) {
            this.f17235oOooooOooo.write(bArr, i, i3);
            long j = this.f17232oOOoooOOoo;
            if (j != -1) {
                this.f17232oOOoooOOoo = j - i3;
            }
        }
        return i3;
    }
}
