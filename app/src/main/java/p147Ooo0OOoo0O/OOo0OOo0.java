package p147Ooo0OOoo0O;

import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p180o00OOo00OO.AbstractC6162oOooOoOooO;

/* renamed from: Ooo0OƗOoo0OઘƗ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes3.dex */
public final class OOo0OOo0 implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ImageHeaderParser.ImageType mo3581O000oO000o(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean mo3582O00ooO00oo(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return false;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean mo3583oOOoooOOoo(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return false;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int mo3584oOoOoOoO(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        int attributeInt = new ExifInterface(inputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        if (attributeInt == 0) {
            return -1;
        }
        return attributeInt;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int mo3585oOooOoOooO(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return mo3584oOoOoOoO(AbstractC6162oOooOoOooO.m16138O0O0oO0O0o(byteBuffer), interfaceC1233oOooooOooo);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public ImageHeaderParser.ImageType mo3586oOooooOooo(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
