package p163OoooOooo;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.oOooOoOooO;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p127OoO0oOoO0o.OOo0OOo0;

/* renamed from: OoooƝOoooैƝ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC1233oOooooOooo f4703oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f4704oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1193O0OooO0Ooo f4705oOooooOooo;

    public O0OOoO0OOo(List list, InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0Ooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this.f4704oOooOoOooO = list;
        this.f4705oOooooOooo = interfaceC1193O0OooO0Ooo;
        this.f4703oOoOoOoO = interfaceC1233oOooooOooo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static byte[] m4081O000oO000o(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e);
            return null;
        }
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2634oOooooOooo(InputStream inputStream, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo) {
        return !((Boolean) o0OOoO0OOo.m2631oOoOoOoO(O0O0oO0O0o.f4702oOooooOooo)).booleanValue() && oOooOoOooO.m6811O00ooO00oo(this.f4704oOooOoOooO, inputStream, this.f4703oOoOoOoO) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public OOo0OOo0 mo2633oOooOoOooO(InputStream inputStream, int i, int i2, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo) throws IOException {
        byte[] bArrM4081O000oO000o = m4081O000oO000o(inputStream);
        if (bArrM4081O000oO000o == null) {
            return null;
        }
        return this.f4705oOooooOooo.mo2633oOooOoOooO(ByteBuffer.wrap(bArrM4081O000oO000o), i, i2, o0OOoO0OOo);
    }
}
