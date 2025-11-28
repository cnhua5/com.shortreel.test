package p092OOooOOoo;

import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOooȹOOooપȹ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1132O0oOoO0oOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final byte[] f2556O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f2557oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC1325OoO0OoO0.oOooOoOooO f2558oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean f2559oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f2560oOooooOooo;

    public C1132O0oOoO0oOo(boolean z, String str, int i, byte[] bArr, int i2, int i3, byte[] bArr2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO((bArr2 == null) ^ (i == 0));
        this.f2559oOooOoOooO = z;
        this.f2560oOooooOooo = str;
        this.f2557oOOoooOOoo = i;
        this.f2556O000oO000o = bArr2;
        this.f2558oOoOoOoO = new InterfaceC1325OoO0OoO0.oOooOoOooO(m2007oOooOoOooO(str), bArr, i2, i3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m2007oOooOoOooO(String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    c = 0;
                    break;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    c = 1;
                    break;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    c = 2;
                    break;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return 2;
            default:
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
