package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p184o00Oo00O.C6182oOooOoOooO;
import p232o0ooo0oo.AbstractC6449OOoOOOoO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: com.google.android.exoplayer2.extractor.flv.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4824oOooooOooo extends TagPayloadReader {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f10454O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f10455O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f10456O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f10457oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f10458oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f10459oOooooOooo;

    public C4824oOooooOooo(InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0) {
        super(interfaceC1325OoO0OoO0);
        this.f10459oOooooOooo = new C6454Oo0oOOo0oO(AbstractC6449OOoOOOoO.f17605oOooOoOooO);
        this.f10458oOoOoOoO = new C6454Oo0oOOo0oO(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo2608oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j) throws ParserException {
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        long jM17500O0ooO0oo = j + (c6454Oo0oOOo0oO.m17500O0ooO0oo() * 1000);
        if (iM17514OoOooOoOoo == 0 && !this.f10454O000oO000o) {
            C6454Oo0oOOo0oO c6454Oo0oOOo0oO2 = new C6454Oo0oOOo0oO(new byte[c6454Oo0oOOo0oO.m17533oOooOoOooO()]);
            c6454Oo0oOOo0oO.m17493O0o0OO0o0O(c6454Oo0oOOo0oO2.m17486O000oO000o(), 0, c6454Oo0oOOo0oO.m17533oOooOoOooO());
            C6182oOooOoOooO c6182oOooOoOooOM16287oOooooOooo = C6182oOooOoOooO.m16287oOooooOooo(c6454Oo0oOOo0oO2);
            this.f10457oOOoooOOoo = c6182oOooOoOooOM16287oOooooOooo.f16381oOooooOooo;
            this.f10449oOooOoOooO.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("video/avc").m9246Ooo0oOoo0o(c6182oOooOoOooOM16287oOooooOooo.f16377O00ooO00oo).m9273o0o0Oo0o0O(c6182oOooOoOooOM16287oOooooOooo.f16379oOoOoOoO).m9253o000Oo000O(c6182oOooOoOooOM16287oOooooOooo.f16378oOOoooOOoo).m9263o0O0oo0O0o(c6182oOooOoOooOM16287oOooooOooo.f16376O000oO000o).m9259o00Oo00O(c6182oOooOoOooOM16287oOooooOooo.f16380oOooOoOooO).m9242OoOoOOoOoO());
            this.f10454O000oO000o = true;
            return false;
        }
        if (iM17514OoOooOoOoo != 1 || !this.f10454O000oO000o) {
            return false;
        }
        int i = this.f10456O0O0oO0O0o == 1 ? 1 : 0;
        if (!this.f10455O00ooO00oo && i == 0) {
            return false;
        }
        byte[] bArrM17486O000oO000o = this.f10458oOoOoOoO.m17486O000oO000o();
        bArrM17486O000oO000o[0] = 0;
        bArrM17486O000oO000o[1] = 0;
        bArrM17486O000oO000o[2] = 0;
        int i2 = 4 - this.f10457oOOoooOOoo;
        int i3 = 0;
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() > 0) {
            c6454Oo0oOOo0oO.m17493O0o0OO0o0O(this.f10458oOoOoOoO.m17486O000oO000o(), i2, this.f10457oOOoooOOoo);
            this.f10458oOoOoOoO.m17528o00O0o00O0(0);
            int iM17519OooOoOooOo = this.f10458oOoOoOoO.m17519OooOoOooOo();
            this.f10459oOooooOooo.m17528o00O0o00O0(0);
            this.f10449oOooOoOooO.m3445oOooOoOooO(this.f10459oOooooOooo, 4);
            this.f10449oOooOoOooO.m3445oOooOoOooO(c6454Oo0oOOo0oO, iM17519OooOoOooOo);
            i3 = i3 + 4 + iM17519OooOoOooOo;
        }
        this.f10449oOooOoOooO.mo3390oOOoooOOoo(jM17500O0ooO0oo, i, i3, 0, null);
        this.f10455O00ooO00oo = true;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo2609oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws TagPayloadReader.UnsupportedFormatException {
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int i = (iM17514OoOooOoOoo >> 4) & 15;
        int i2 = iM17514OoOooOoOoo & 15;
        if (i2 == 7) {
            this.f10456O0O0oO0O0o = i;
            return i != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }
}
