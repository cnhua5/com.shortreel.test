package p121Oo0oOo0o;

import android.net.Uri;
import androidx.media3.datasource.cache.ContentMetadata;

/* renamed from: Oo0oɚOo0oϨɚ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface O0Oo0O0Oo0 {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    static long m2738oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        return o0Oo0O0Oo0.get(ContentMetadata.KEY_CONTENT_LENGTH, -1L);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    static Uri m2739oOooooOooo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        String str = o0Oo0O0Oo0.get(ContentMetadata.KEY_REDIRECTED_URI, (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    long get(String str, long j);

    String get(String str, String str2);
}
