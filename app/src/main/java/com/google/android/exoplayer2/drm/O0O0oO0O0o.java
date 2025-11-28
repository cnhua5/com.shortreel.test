package com.google.android.exoplayer2.drm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p039O0ooOO0ooO.InterfaceC0972oOooooOooo;

/* renamed from: com.google.android.exoplayer2.drm.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface O0O0oO0O0o {

    /* renamed from: com.google.android.exoplayer2.drm.O0O0oŦO0O0oࢼŦ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final byte[] f10423oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String f10424oOooooOooo;

        public oOOoooOOoo(byte[] bArr, String str) {
            this.f10423oOooOoOooO = bArr;
            this.f10424oOooooOooo = str;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public byte[] m8662oOooOoOooO() {
            return this.f10423oOooOoOooO;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String m8663oOooooOooo() {
            return this.f10424oOooooOooo;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.O0O0oŦO0O0oࢼŦ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        O0O0oO0O0o acquireExoMediaDrm(UUID uuid);
    }

    /* renamed from: com.google.android.exoplayer2.drm.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static final class C4817oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f10425oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final byte[] f10426oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final String f10427oOooooOooo;

        public C4817oOooOoOooO(byte[] bArr, String str, int i) {
            this.f10426oOooOoOooO = bArr;
            this.f10427oOooooOooo = str;
            this.f10425oOoOoOoO = i;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public byte[] m8664oOooOoOooO() {
            return this.f10426oOooOoOooO;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String m8665oOooooOooo() {
            return this.f10427oOooooOooo;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4818oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo8644oOooOoOooO(O0O0oO0O0o o0O0oO0O0o, byte[] bArr, int i, int i2, byte[] bArr2);
    }

    void closeSession(byte[] bArr);

    InterfaceC0972oOooooOooo createCryptoConfig(byte[] bArr);

    int getCryptoType();

    C4817oOooOoOooO getKeyRequest(byte[] bArr, List list, int i, HashMap map);

    oOOoooOOoo getProvisionRequest();

    /* renamed from: oOoooĚoOoooюĚ */
    void mo8660oOooooOooo(InterfaceC4818oOooooOooo interfaceC4818oOooooOooo);

    byte[] openSession();

    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2);

    void provideProvisionResponse(byte[] bArr);

    Map queryKeyStatus(byte[] bArr);

    void release();

    boolean requiresSecureDecoder(byte[] bArr, String str);

    void restoreKeys(byte[] bArr, byte[] bArr2);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    default void mo8661oOooOoOooO(byte[] bArr, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
    }
}
