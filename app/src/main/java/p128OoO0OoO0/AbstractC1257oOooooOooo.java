package p128OoO0OoO0;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;

/* renamed from: OoO0ƊOoO0јƊ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1257oOooooOooo {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m3073O000oO000o(Uri uri) {
        return m3077oOOoooOOoo(uri) && m3075O0O0oO0O0o(uri);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m3074O00ooO00oo(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m3075O0O0oO0O0o(Uri uri) {
        return uri.getPathSegments().contains("video");
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static AssetFileDescriptor m3076O0OOoO0OOo(Uri uri, ContentResolver contentResolver) {
        return MediaStore.openAssetFileDescriptor(contentResolver, uri, "r", null);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m3077oOOoooOOoo(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m3078oOoOoOoO() {
        return Build.VERSION.SDK_INT >= 30 && SdkExtensions.getExtensionVersion(30) >= 17;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m3079oOooOoOooO(Uri uri) {
        return m3077oOOoooOOoo(uri) && uri.getPathSegments().contains("picker");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m3080oOooooOooo(Uri uri) {
        return m3077oOOoooOOoo(uri) && !m3075O0O0oO0O0o(uri);
    }
}
