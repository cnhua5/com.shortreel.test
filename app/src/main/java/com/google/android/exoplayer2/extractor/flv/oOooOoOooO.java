package com.google.android.exoplayer2.extractor.flv;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.Collections;
import p048O0oO0o.AbstractC1026oOooOoOooO;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: com.google.android.exoplayer2.extractor.flv.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends TagPayloadReader {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final int[] f10450O000oO000o = {AVMDLDataLoader.KeyIsIsMaxTlsVersion, 11025, 22050, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f10451oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f10452oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f10453oOooooOooo;

    public oOooOoOooO(InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0) {
        super(interfaceC1325OoO0OoO0);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: oOoOŞoOoO๓Ş */
    public boolean mo2608oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j) {
        if (this.f10451oOOoooOOoo == 2) {
            int iM17533oOooOoOooO = c6454Oo0oOOo0oO.m17533oOooOoOooO();
            this.f10449oOooOoOooO.m3445oOooOoOooO(c6454Oo0oOOo0oO, iM17533oOooOoOooO);
            this.f10449oOooOoOooO.mo3390oOOoooOOoo(j, 1, iM17533oOooOoOooO, 0, null);
            return true;
        }
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        if (iM17514OoOooOoOoo != 0 || this.f10452oOoOoOoO) {
            if (this.f10451oOOoooOOoo == 10 && iM17514OoOooOoOoo != 1) {
                return false;
            }
            int iM17533oOooOoOooO2 = c6454Oo0oOOo0oO.m17533oOooOoOooO();
            this.f10449oOooOoOooO.m3445oOooOoOooO(c6454Oo0oOOo0oO, iM17533oOooOoOooO2);
            this.f10449oOooOoOooO.mo3390oOOoooOOoo(j, 1, iM17533oOooOoOooO2, 0, null);
            return true;
        }
        int iM17533oOooOoOooO3 = c6454Oo0oOOo0oO.m17533oOooOoOooO();
        byte[] bArr = new byte[iM17533oOooOoOooO3];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, iM17533oOooOoOooO3);
        AbstractC1026oOooOoOooO.oOooooOooo ooooooooooM1055O000oO000o = AbstractC1026oOooOoOooO.m1055O000oO000o(bArr);
        this.f10449oOooOoOooO.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/mp4a-latm").m9246Ooo0oOoo0o(ooooooooooM1055O000oO000o.f1279oOoOoOoO).m9245Ooo0OOoo0O(ooooooooooM1055O000oO000o.f1281oOooooOooo).m9268o0Oo0o0Oo0(ooooooooooM1055O000oO000o.f1280oOooOoOooO).m9259o00Oo00O(Collections.singletonList(bArr)).m9242OoOoOOoOoO());
        this.f10452oOoOoOoO = true;
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo2609oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f10453oOooooOooo) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        } else {
            int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            int i = (iM17514OoOooOoOoo >> 4) & 15;
            this.f10451oOOoooOOoo = i;
            if (i == 2) {
                this.f10449oOooOoOooO.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/mpeg").m9245Ooo0OOoo0O(1).m9268o0Oo0o0Oo0(f10450O000oO000o[(iM17514OoOooOoOoo >> 2) & 3]).m9242OoOoOOoOoO());
                this.f10452oOoOoOoO = true;
            } else if (i == 7 || i == 8) {
                this.f10449oOooOoOooO.mo3391oOoOoOoO(new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m9245Ooo0OOoo0O(1).m9268o0Oo0o0Oo0(8000).m9242OoOoOOoOoO());
                this.f10452oOoOoOoO = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f10451oOOoooOOoo);
            }
            this.f10453oOooooOooo = true;
        }
        return true;
    }
}
