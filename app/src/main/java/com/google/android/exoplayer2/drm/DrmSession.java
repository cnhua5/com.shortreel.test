package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import p039O0ooOO0ooO.InterfaceC0972oOooooOooo;

/* loaded from: classes4.dex */
public interface DrmSession {

    public static class DrmSessionException extends IOException {
        public final int errorCode;

        public DrmSessionException(Throwable th, int i) {
            super(th);
            this.errorCode = i;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    static void m8659oOooooOooo(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.mo8598oOoOoOoO(null);
        }
        if (drmSession != null) {
            drmSession.mo8599oOooOoOooO(null);
        }
    }

    InterfaceC0972oOooooOooo getCryptoConfig();

    DrmSessionException getError();

    UUID getSchemeUuid();

    int getState();

    /* renamed from: oOoOŞoOoO๓Ş */
    void mo8598oOoOoOoO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo);

    /* renamed from: oOooOęoOooOၑę */
    void mo8599oOooOoOooO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo);

    boolean playClearSamplesWithoutKeys();

    Map queryKeyStatus();

    boolean requiresSecureDecoder(String str);
}
