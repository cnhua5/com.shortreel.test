package p230o0ooOo0ooO;

import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import androidx.webkit.ProxyConfig;
import p293oo00oo00.oOooOoOooO;

/* renamed from: o0ooOǇo0ooO݁Ǉ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Uri f17558oOooOoOooO = Uri.withAppendedPath((Uri) oOooOoOooO.m18554oOooOoOooO(ContactsContract.AUTHORITY_URI), "display_photo");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m17348O000oO000o(Uri uri) {
        String string = uri.toString();
        return string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m17349O00ooO00oo(Uri uri) {
        return uri.getPath() != null && m17350O0O0oO0O0o(uri) && "com.android.contacts".equals(uri.getAuthority()) && !uri.getPath().startsWith((String) oOooOoOooO.m18554oOooOoOooO(f17558oOooOoOooO.getPath()));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m17350O0O0oO0O0o(Uri uri) {
        return "content".equals(m17357oOooOoOooO(uri));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m17351O0OOoO0OOo(Uri uri) {
        return "file".equals(m17357oOooOoOooO(uri));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m17352O0Oo0O0Oo0(Uri uri) {
        return "res".equals(m17357oOooOoOooO(uri));
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m17353O0OooO0Ooo(Uri uri) {
        String strM17357oOooOoOooO = m17357oOooOoOooO(uri);
        return "https".equals(strM17357oOooOoOooO) || ProxyConfig.MATCH_HTTP.equals(strM17357oOooOoOooO);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m17354O0o00O0o00(Uri uri) {
        return "android.resource".equals(m17357oOooOoOooO(uri));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m17355oOOoooOOoo(Uri uri) {
        return "asset".equals(m17357oOooOoOooO(uri));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m17356oOoOoOoO(Uri uri) {
        return "data".equals(m17357oOooOoOooO(uri));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m17357oOooOoOooO(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getScheme();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Uri m17358oOooooOooo(int i) {
        return new Uri.Builder().scheme("res").path(String.valueOf(i)).build();
    }
}
