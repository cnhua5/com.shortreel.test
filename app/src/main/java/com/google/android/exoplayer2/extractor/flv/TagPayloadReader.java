package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* loaded from: classes4.dex */
public abstract class TagPayloadReader {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1325OoO0OoO0 f10449oOooOoOooO;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    public TagPayloadReader(InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0) {
        this.f10449oOooOoOooO = interfaceC1325OoO0OoO0;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract boolean mo2608oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m8711oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j) {
        return mo2609oOooooOooo(c6454Oo0oOOo0oO) && mo2608oOoOoOoO(c6454Oo0oOOo0oO, j);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract boolean mo2609oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO);
}
