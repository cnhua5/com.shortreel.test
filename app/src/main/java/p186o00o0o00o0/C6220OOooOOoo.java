package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.encryptor.IEncryptorType;
import p194o0O0oo0O0o.oOooOoOooO;

/* renamed from: o00o0Ʃo00o0శƩ.OOooɅOOooӒɅ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6220OOooOOoo implements IEncryptorType, oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f16599oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f16600oOooooOooo;

    public C6220OOooOOoo(oOooOoOooO oooooooooo, String str) {
        this.f16599oOooOoOooO = oooooooooo;
        this.f16600oOooooOooo = str;
    }

    @Override // com.bytedance.applog.encryptor.IEncryptorType
    public String encryptorType() {
        return TextUtils.isEmpty(this.f16600oOooooOooo) ? "a" : this.f16600oOooooOooo;
    }

    @Override // p194o0O0oo0O0o.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public byte[] mo16486oOooOoOooO(byte[] bArr, int i) {
        oOooOoOooO oooooooooo = this.f16599oOooOoOooO;
        return oooooooooo == null ? bArr : oooooooooo.mo16486oOooOoOooO(bArr, i);
    }
}
