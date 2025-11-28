package p140OoOoOoOo;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import java.io.EOFException;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p211o0Ooo0Oo.O00ooO00oo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoOoȮOoOoՏȮ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1312O0OooO0Ooo implements InterfaceC1325OoO0OoO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f4065oOooOoOooO = new byte[4096];

    @Override // p140OoOoOoOo.InterfaceC1325OoO0OoO0
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo3389O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(i);
    }

    @Override // p140OoOoOoOo.InterfaceC1325OoO0OoO0
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int mo3392oOooooOooo(O00ooO00oo o00ooO00oo, int i, boolean z, int i2) throws EOFException {
        int i3 = o00ooO00oo.read(this.f4065oOooOoOooO, 0, Math.min(this.f4065oOooOoOooO.length, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p140OoOoOoOo.InterfaceC1325OoO0OoO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo3391oOoOoOoO(C4857o0o0o0o0 c4857o0o0o0o0) {
    }

    @Override // p140OoOoOoOo.InterfaceC1325OoO0OoO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo3390oOOoooOOoo(long j, int i, int i2, int i3, InterfaceC1325OoO0OoO0.oOooOoOooO oooooooooo) {
    }
}
