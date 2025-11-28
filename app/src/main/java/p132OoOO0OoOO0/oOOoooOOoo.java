package p132OoOO0OoOO0;

import java.io.File;
import p132OoOO0OoOO0.InterfaceC1262oOooOoOooO;

/* renamed from: OoOO0ƏOoOO0ҞƏ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOOoooOOoo implements InterfaceC1262oOooOoOooO.InterfaceC0041oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f3731oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f3732oOooooOooo;

    /* renamed from: OoOO0ƏOoOO0ҞƏ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        File mo3088oOooOoOooO();
    }

    public oOOoooOOoo(oOooOoOooO oooooooooo, long j) {
        this.f3731oOooOoOooO = j;
        this.f3732oOooooOooo = oooooooooo;
    }

    @Override // p132OoOO0OoOO0.InterfaceC1262oOooOoOooO.InterfaceC0041oOooOoOooO
    public InterfaceC1262oOooOoOooO build() {
        File fileMo3088oOooOoOooO = this.f3732oOooooOooo.mo3088oOooOoOooO();
        if (fileMo3088oOooOoOooO == null) {
            return null;
        }
        if (fileMo3088oOooOoOooO.isDirectory() || fileMo3088oOooOoOooO.mkdirs()) {
            return O000oO000o.m3084oOoOoOoO(fileMo3088oOooOoOooO, this.f3731oOooOoOooO);
        }
        return null;
    }
}
