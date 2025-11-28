package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;

/* renamed from: com.google.android.exoplayer2.source.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class OOOoOOOo extends AbstractC4954oOoOoOoO {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final Void f11797O0o0OO0o0O = null;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f11798O0o00O0o00;

    public OOOoOOOo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f11798O0o00O0o00 = o0Oo0O0Oo0;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO, com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: OOOoźOOOoօź */
    public final void mo9778OOOoOOOo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        super.mo9778OOOoOOOo(interfaceC6373Oo0OoOo0Oo);
        mo9803OooOoOooOo();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO
    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final O0Oo0O0Oo0.C4936oOooooOooo mo9779Oo0OOOo0OO(Void r1, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        return mo9802OoO0oOoO0o(c4936oOooooOooo);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public O0Oo0O0Oo0.C4936oOooooOooo mo9802OoO0oOoO0o(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        return c4936oOooooOooo;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public long m9980OoOO0OoOO0(long j) {
        return j;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public int m9981OoOoOOoOoO(int i) {
        return i;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO
    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final int mo9978Oo0o0Oo0o0(Void r1, int i) {
        return m9981OoOoOOoOoO(i);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO
    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final long mo9977Oo0OoOo0Oo(Void r1, long j) {
        return m9980OoOO0OoOO0(j);
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public abstract void mo9774Ooo00Ooo00(AbstractC4930oooooooooo abstractC4930oooooooooo);

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO
    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo9780Oo0oOOo0oO(Void r1, O0Oo0O0Oo0 o0Oo0O0Oo0, AbstractC4930oooooooooo abstractC4930oooooooooo) {
        mo9774Ooo00Ooo00(abstractC4930oooooooooo);
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final void m9985Ooo0oOoo0o() {
        m10008OoO0OoO0(f11797O0o0OO0o0O, this.f11798O0o00O0o00);
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public void mo9803OooOoOooOo() {
        m9985Ooo0oOoo0o();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    public AbstractC4930oooooooooo getInitialTimeline() {
        return this.f11798O0o00O0o00.getInitialTimeline();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    public C4863o0ooOo0ooO getMediaItem() {
        return this.f11798O0o00O0o00.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    public boolean isSingleWindow() {
        return this.f11798O0o00O0o00.isSingleWindow();
    }
}
