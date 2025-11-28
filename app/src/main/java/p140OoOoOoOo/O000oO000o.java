package p140OoOoOoOo;

import com.google.android.exoplayer2.AbstractC4853o0Oooo0Ooo;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p211o0Ooo0Oo.O00ooO00oo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: OoOoȮOoOoՏȮ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o implements InterfaceC1313O0o0OO0o0O {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f4040O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f4041O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f4042oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f4043oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O00ooO00oo f4045oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public byte[] f4039O000oO000o = new byte[65536];

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f4044oOooOoOooO = new byte[4096];

    static {
        AbstractC4853o0Oooo0Ooo.m9197oOooOoOooO("goog.exo.extractor");
    }

    public O000oO000o(O00ooO00oo o00ooO00oo, long j, long j2) {
        this.f4045oOooooOooo = o00ooO00oo;
        this.f4042oOOoooOOoo = j;
        this.f4043oOoOoOoO = j2;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int m3375O000oO000o(byte[] bArr, int i, int i2) {
        int i3 = this.f4041O0O0oO0O0o;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.f4039O000oO000o, 0, bArr, i, iMin);
        m3379O0Oo0O0Oo0(iMin);
        return iMin;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m3376O00ooO00oo(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.f4045oOooooOooo.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m3377O0O0oO0O0o(int i) {
        int iMin = Math.min(this.f4041O0O0oO0O0o, i);
        m3379O0Oo0O0Oo0(iMin);
        return iMin;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m3378O0OOoO0OOo(int i, boolean z) throws EOFException, InterruptedIOException {
        int iM3377O0O0oO0O0o = m3377O0O0oO0O0o(i);
        while (iM3377O0O0oO0O0o < i && iM3377O0O0oO0O0o != -1) {
            iM3377O0O0oO0O0o = m3376O00ooO00oo(this.f4044oOooOoOooO, -iM3377O0O0oO0O0o, Math.min(i, this.f4044oOooOoOooO.length + iM3377O0O0oO0O0o), iM3377O0O0oO0O0o, z);
        }
        m3381oOoOoOoO(iM3377O0O0oO0O0o);
        return iM3377O0O0oO0O0o != -1;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m3379O0Oo0O0Oo0(int i) {
        int i2 = this.f4041O0O0oO0O0o - i;
        this.f4041O0O0oO0O0o = i2;
        this.f4040O00ooO00oo = 0;
        byte[] bArr = this.f4039O000oO000o;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f4039O000oO000o = bArr2;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public boolean advancePeekPosition(int i, boolean z) throws EOFException, InterruptedIOException {
        m3380oOOoooOOoo(i);
        int iM3376O00ooO00oo = this.f4041O0O0oO0O0o - this.f4040O00ooO00oo;
        while (iM3376O00ooO00oo < i) {
            int i2 = i;
            boolean z2 = z;
            iM3376O00ooO00oo = m3376O00ooO00oo(this.f4039O000oO000o, this.f4040O00ooO00oo, i2, iM3376O00ooO00oo, z2);
            if (iM3376O00ooO00oo == -1) {
                return false;
            }
            this.f4041O0O0oO0O0o = this.f4040O00ooO00oo + iM3376O00ooO00oo;
            i = i2;
            z = z2;
        }
        this.f4040O00ooO00oo += i;
        return true;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public long getLength() {
        return this.f4043oOoOoOoO;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public long getPeekPosition() {
        return this.f4042oOOoooOOoo + this.f4040O00ooO00oo;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public long getPosition() {
        return this.f4042oOOoooOOoo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m3380oOOoooOOoo(int i) {
        int i2 = this.f4040O00ooO00oo + i;
        byte[] bArr = this.f4039O000oO000o;
        if (i2 > bArr.length) {
            this.f4039O000oO000o = Arrays.copyOf(this.f4039O000oO000o, AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m3381oOoOoOoO(int i) {
        if (i != -1) {
            this.f4042oOOoooOOoo += i;
        }
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public int peek(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        O000oO000o o000oO000o;
        int iMin;
        m3380oOOoooOOoo(i2);
        int i3 = this.f4041O0O0oO0O0o;
        int i4 = this.f4040O00ooO00oo;
        int i5 = i3 - i4;
        if (i5 == 0) {
            o000oO000o = this;
            iMin = o000oO000o.m3376O00ooO00oo(this.f4039O000oO000o, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            o000oO000o.f4041O0O0oO0O0o += iMin;
        } else {
            o000oO000o = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(o000oO000o.f4039O000oO000o, o000oO000o.f4040O00ooO00oo, bArr, i, iMin);
        o000oO000o.f4040O00ooO00oo += iMin;
        return iMin;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) {
        if (!advancePeekPosition(i2, z)) {
            return false;
        }
        System.arraycopy(this.f4039O000oO000o, this.f4040O00ooO00oo - i2, bArr, i, i2);
        return true;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O, p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iM3375O000oO000o = m3375O000oO000o(bArr, i, i2);
        if (iM3375O000oO000o == 0) {
            iM3375O000oO000o = m3376O00ooO00oo(bArr, i, i2, 0, true);
        }
        m3381oOoOoOoO(iM3375O000oO000o);
        return iM3375O000oO000o;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iM3375O000oO000o = m3375O000oO000o(bArr, i, i2);
        while (iM3375O000oO000o < i2 && iM3375O000oO000o != -1) {
            iM3375O000oO000o = m3376O00ooO00oo(bArr, i, i2, iM3375O000oO000o, z);
        }
        m3381oOoOoOoO(iM3375O000oO000o);
        return iM3375O000oO000o != -1;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public void resetPeekPosition() {
        this.f4040O00ooO00oo = 0;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public int skip(int i) throws EOFException, InterruptedIOException {
        int iM3377O0O0oO0O0o = m3377O0O0oO0O0o(i);
        if (iM3377O0O0oO0O0o == 0) {
            byte[] bArr = this.f4044oOooOoOooO;
            iM3377O0O0oO0O0o = m3376O00ooO00oo(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m3381oOoOoOoO(iM3377O0O0oO0O0o);
        return iM3377O0O0oO0O0o;
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public void skipFully(int i) throws EOFException, InterruptedIOException {
        m3378O0OOoO0OOo(i, false);
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public void peekFully(byte[] bArr, int i, int i2) {
        peekFully(bArr, i, i2, false);
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        readFully(bArr, i, i2, false);
    }

    @Override // p140OoOoOoOo.InterfaceC1313O0o0OO0o0O
    public void advancePeekPosition(int i) throws EOFException, InterruptedIOException {
        advancePeekPosition(i, false);
    }
}
