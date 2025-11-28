package p227o0oOo0oO;

import android.webkit.MimeTypeMap;
import androidx.media3.common.MimeTypes;
import java.util.Map;
import p215o0o0Oo0o0O.O00ooO00oo;

/* renamed from: o0oOǂo0oOЪǂ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final MimeTypeMap f17544oOooOoOooO = MimeTypeMap.getSingleton();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Map f17545oOooooOooo = O00ooO00oo.of(MimeTypes.IMAGE_HEIF, "heif", MimeTypes.IMAGE_HEIC, "heic");

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Map f17543oOoOoOoO = O00ooO00oo.of("heif", MimeTypes.IMAGE_HEIF, "heic", MimeTypes.IMAGE_HEIC);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m17316oOooOoOooO(String str) {
        String str2 = (String) f17543oOoOoOoO.get(str);
        return str2 != null ? str2 : f17544oOooOoOooO.getMimeTypeFromExtension(str);
    }
}
