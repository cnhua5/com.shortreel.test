package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.O0o00O0o00;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import java.util.Map;
import java.util.UUID;
import p039O0ooOO0ooO.InterfaceC0972oOooooOooo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.drm.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O00ooO00oo implements DrmSession {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final DrmSession.DrmSessionException f10422oOooOoOooO;

    public O00ooO00oo(DrmSession.DrmSessionException drmSessionException) {
        this.f10422oOooOoOooO = (DrmSession.DrmSessionException) AbstractC6466oOooOoOooO.m17693O000oO000o(drmSessionException);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public InterfaceC0972oOooooOooo getCryptoConfig() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public DrmSession.DrmSessionException getError() {
        return this.f10422oOooOoOooO;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID getSchemeUuid() {
        return O0o00O0o00.f9956oOooOoOooO;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public int getState() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo8598oOoOoOoO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo) {
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: oOooOęoOooOၑę */
    public void mo8599oOooOoOooO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo) {
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public Map queryKeyStatus() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        return false;
    }
}
