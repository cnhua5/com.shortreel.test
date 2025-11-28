package p066OOO0OOO0;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import p048O0oO0o.OOOoOOOo;
import p066OOO0OOO0.Ooo00Ooo00;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOO0ȻOOO0ůȻ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0o00O0o00 implements InterfaceC1059O0o0oO0o0o {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f1763O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f1764O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f1765O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public C4857o0o0o0o0 f1766O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f1767O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f1769oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String f1770oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f1772oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f1771oOooOoOooO = new C6454Oo0oOOo0oO(new byte[18]);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f1762O000oO000o = 0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f1768O0o00O0o00 = -9223372036854775807L;

    public O0o00O0o00(String str) {
        this.f1772oOooooOooo = str;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    private boolean m1366O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() > 0) {
            int i = this.f1764O0O0oO0O0o << 8;
            this.f1764O0O0oO0O0o = i;
            int iM17514OoOooOoOoo = i | c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            this.f1764O0O0oO0O0o = iM17514OoOooOoOoo;
            if (OOOoOOOo.m999oOOoooOOoo(iM17514OoOooOoOoo)) {
                byte[] bArrM17486O000oO000o = this.f1771oOooOoOooO.m17486O000oO000o();
                int i2 = this.f1764O0O0oO0O0o;
                bArrM17486O000oO000o[0] = (byte) ((i2 >> 24) & 255);
                bArrM17486O000oO000o[1] = (byte) ((i2 >> 16) & 255);
                bArrM17486O000oO000o[2] = (byte) ((i2 >> 8) & 255);
                bArrM17486O000oO000o[3] = (byte) (i2 & 255);
                this.f1763O00ooO00oo = 4;
                this.f1764O0O0oO0O0o = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    private void m1367oOOoooOOoo() {
        byte[] bArrM17486O000oO000o = this.f1771oOooOoOooO.m17486O000oO000o();
        if (this.f1766O0Oo0O0Oo0 == null) {
            C4857o0o0o0o0 c4857o0o0o0o0M998O0O0oO0O0o = OOOoOOOo.m998O0O0oO0O0o(bArrM17486O000oO000o, this.f1770oOoOoOoO, this.f1772oOooooOooo, null);
            this.f1766O0Oo0O0Oo0 = c4857o0o0o0o0M998O0O0oO0O0o;
            this.f1769oOOoooOOoo.mo3391oOoOoOoO(c4857o0o0o0o0M998O0O0oO0O0o);
        }
        this.f1767O0OooO0Ooo = OOOoOOOo.m1001oOooOoOooO(bArrM17486O000oO000o);
        this.f1765O0OOoO0OOo = (int) ((OOOoOOOo.m997O00ooO00oo(bArrM17486O000oO000o) * 1000000) / this.f1766O0Oo0O0Oo0.f10934OoO0oOoO0o);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    private boolean m1368oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, byte[] bArr, int i) {
        int iMin = Math.min(c6454Oo0oOOo0oO.m17533oOooOoOooO(), i - this.f1763O00ooO00oo);
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, this.f1763O00ooO00oo, iMin);
        int i2 = this.f1763O00ooO00oo + iMin;
        this.f1763O00ooO00oo = i2;
        return i2 == i;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1335oOoOoOoO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, Ooo00Ooo00.oOOoooOOoo oooooooooo) {
        oooooooooo.m1496oOooOoOooO();
        this.f1770oOoOoOoO = oooooooooo.m1497oOooooOooo();
        this.f1769oOOoooOOoo = interfaceC1314O0o0oO0o0o.track(oooooooooo.m1495oOoOoOoO(), 1);
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1336oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1769oOOoooOOoo);
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() > 0) {
            int i = this.f1762O000oO000o;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(c6454Oo0oOOo0oO.m17533oOooOoOooO(), this.f1767O0OooO0Ooo - this.f1763O00ooO00oo);
                    this.f1769oOOoooOOoo.m3445oOooOoOooO(c6454Oo0oOOo0oO, iMin);
                    int i2 = this.f1763O00ooO00oo + iMin;
                    this.f1763O00ooO00oo = i2;
                    int i3 = this.f1767O0OooO0Ooo;
                    if (i2 == i3) {
                        long j = this.f1768O0o00O0o00;
                        if (j != -9223372036854775807L) {
                            this.f1769oOOoooOOoo.mo3390oOOoooOOoo(j, 1, i3, 0, null);
                            this.f1768O0o00O0o00 += this.f1765O0OOoO0OOo;
                        }
                        this.f1762O000oO000o = 0;
                    }
                } else if (m1368oOooOoOooO(c6454Oo0oOOo0oO, this.f1771oOooOoOooO.m17486O000oO000o(), 18)) {
                    m1367oOOoooOOoo();
                    this.f1771oOooOoOooO.m17528o00O0o00O0(0);
                    this.f1769oOOoooOOoo.m3445oOooOoOooO(this.f1771oOooOoOooO, 18);
                    this.f1762O000oO000o = 2;
                }
            } else if (m1366O000oO000o(c6454Oo0oOOo0oO)) {
                this.f1762O000oO000o = 1;
            }
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetStarted(long j, int i) {
        if (j != -9223372036854775807L) {
            this.f1768O0o00O0o00 = j;
        }
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void seek() {
        this.f1762O000oO000o = 0;
        this.f1763O00ooO00oo = 0;
        this.f1764O0O0oO0O0o = 0;
        this.f1768O0o00O0o00 = -9223372036854775807L;
    }

    @Override // p066OOO0OOO0.InterfaceC1059O0o0oO0o0o
    public void packetFinished() {
    }
}
