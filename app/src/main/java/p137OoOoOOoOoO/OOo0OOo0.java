package p137OoOoOOoOoO;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p118Oo0oOOo0oO.oOOoooOOoo;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;

/* renamed from: OoOoOƓOoOoOಢƓ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes3.dex */
public class OOo0OOo0 implements oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f3966oOooOoOooO;

    public OOo0OOo0(InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this.f3966oOooOoOooO = interfaceC1233oOooooOooo;
    }

    @Override // p118Oo0oOOo0oO.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2636oOooOoOooO(InputStream inputStream, File file, O0OOoO0OOo o0OOoO0OOo) throws Throwable {
        byte[] bArr = (byte[]) this.f3966oOooOoOooO.mo2864oOoOoOoO(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        this.f3966oOooOoOooO.put(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        this.f3966oOooOoOooO.put(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                this.f3966oOooOoOooO.put(bArr);
                return true;
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
