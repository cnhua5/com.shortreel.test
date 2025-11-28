package com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import com.google.android.exoplayer2.drm.O0O0oO0O0o;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p039O0ooOO0ooO.InterfaceC0972oOooooOooo;

/* renamed from: com.google.android.exoplayer2.drm.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o implements O0O0oO0O0o {
    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public void closeSession(byte[] bArr) {
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public InterfaceC0972oOooooOooo createCryptoConfig(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public int getCryptoType() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public O0O0oO0O0o.C4817oOooOoOooO getKeyRequest(byte[] bArr, List list, int i, HashMap map) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public O0O0oO0O0o.oOOoooOOoo getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo8660oOooooOooo(O0O0oO0O0o.InterfaceC4818oOooooOooo interfaceC4818oOooooOooo) {
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public Map queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public void release() {
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }
}
