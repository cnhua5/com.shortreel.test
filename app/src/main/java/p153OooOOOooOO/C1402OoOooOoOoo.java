package p153OooOOOooOO;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: OooOOɲOooOOҍɲ.OoOooƔOoOooғƔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1402OoOooOoOoo implements InterfaceC1406OooOoOooOo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f4558oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final File f4559oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f4560oOooooOooo;

    public C1402OoOooOoOoo(String str, String str2, File file) {
        this.f4560oOooooOooo = str;
        this.f4558oOoOoOoO = str2;
        this.f4559oOooOoOooO = file;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    private byte[] m3905oOoOoOoO() throws IOException {
        byte[] bArr = new byte[8192];
        try {
            InputStream stream = getStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (stream == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (stream != null) {
                            stream.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i = stream.read(bArr);
                            if (i <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                stream.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i);
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p153OooOOOooOO.InterfaceC1406OooOoOooOo
    public InputStream getStream() {
        if (this.f4559oOooOoOooO.exists() && this.f4559oOooOoOooO.isFile()) {
            try {
                return new FileInputStream(this.f4559oOooOoOooO);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // p153OooOOOooOO.InterfaceC1406OooOoOooOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo3724oOooOoOooO() {
        return this.f4558oOoOoOoO;
    }

    @Override // p153OooOOOooOO.InterfaceC1406OooOoOooOo
    /* renamed from: oOoooĚoOoooюĚ */
    public AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo mo3725oOooooOooo() throws IOException {
        byte[] bArrM3905oOoOoOoO = m3905oOoOoOoO();
        if (bArrM3905oOoOoOoO != null) {
            return AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo.m19639oOooOoOooO().mo19365oOooooOooo(bArrM3905oOoOoOoO).mo19363oOoOoOoO(this.f4560oOooooOooo).mo19364oOooOoOooO();
        }
        return null;
    }
}
