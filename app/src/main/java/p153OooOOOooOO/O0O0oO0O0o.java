package p153OooOOOooOO;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: OooOOɲOooOOҍɲ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0O0oO0O0o implements InterfaceC1406OooOoOooOo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f4429oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final byte[] f4430oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f4431oOooooOooo;

    public O0O0oO0O0o(String str, String str2, byte[] bArr) {
        this.f4431oOooooOooo = str;
        this.f4429oOoOoOoO = str2;
        this.f4430oOooOoOooO = bArr;
    }

    @Override // p153OooOOOooOO.InterfaceC1406OooOoOooOo
    public InputStream getStream() {
        if (m3722oOOoooOOoo()) {
            return null;
        }
        return new ByteArrayInputStream(this.f4430oOooOoOooO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m3722oOOoooOOoo() {
        byte[] bArr = this.f4430oOooOoOooO;
        return bArr == null || bArr.length == 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final byte[] m3723oOoOoOoO() throws IOException {
        if (m3722oOOoooOOoo()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f4430oOooOoOooO);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p153OooOOOooOO.InterfaceC1406OooOoOooOo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String mo3724oOooOoOooO() {
        return this.f4429oOoOoOoO;
    }

    @Override // p153OooOOOooOO.InterfaceC1406OooOoOooOo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo mo3725oOooooOooo() throws IOException {
        byte[] bArrM3723oOoOoOoO = m3723oOoOoOoO();
        if (bArrM3723oOoOoOoO == null) {
            return null;
        }
        return AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.m19639oOooOoOooO().mo19365oOooooOooo(bArrM3723oOoOoOoO).mo19363oOoOoOoO(this.f4431oOooooOooo).mo19364oOooOoOooO();
    }
}
