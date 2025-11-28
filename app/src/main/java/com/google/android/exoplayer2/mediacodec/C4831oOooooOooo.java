package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.C4830oOooOoOooO;
import com.google.android.exoplayer2.mediacodec.O00ooO00oo;
import com.google.android.exoplayer2.mediacodec.oOoOoOoO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: com.google.android.exoplayer2.mediacodec.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4831oOooooOooo implements oOoOoOoO.InterfaceC4829oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f10571oOooOoOooO = 0;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f10572oOooooOooo;

    @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO.InterfaceC4829oOooooOooo
    /* renamed from: oOooOęoOooOၑę */
    public oOoOoOoO mo8824oOooOoOooO(oOoOoOoO.oOooOoOooO oooooooooo) {
        int i;
        int i2 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i2 < 23 || ((i = this.f10571oOooOoOooO) != 1 && (i != 0 || i2 < 31))) {
            return new O00ooO00oo.C4828oOooooOooo().mo8824oOooOoOooO(oooooooooo);
        }
        int iM17426O00ooO00oo = OOo0OOo0.m17426O00ooO00oo(oooooooooo.f10559oOoOoOoO.f10920O0oOOO0oOO);
        AbstractC6447O0oo0O0oo0.m17407O00ooO00oo("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + AbstractC6462OooOoOooOo.m17637o0OOo0OO(iM17426O00ooO00oo));
        return new C4830oOooOoOooO.oOooooOooo(iM17426O00ooO00oo, this.f10572oOooooOooo).mo8824oOooOoOooO(oooooooooo);
    }
}
