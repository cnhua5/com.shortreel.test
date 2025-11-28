package p121Oo0oOo0o;

import android.net.Uri;
import androidx.media3.datasource.cache.ContentMetadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0oɚOo0oϨɚ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C1218O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f3370oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f3371oOooooOooo = new ArrayList();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static C1218O0OooO0Ooo m2740O0O0oO0O0o(C1218O0OooO0Ooo c1218O0OooO0Ooo, long j) {
        return c1218O0OooO0Ooo.m2742O000oO000o(ContentMetadata.KEY_CONTENT_LENGTH, j);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static C1218O0OooO0Ooo m2741O0OOoO0OOo(C1218O0OooO0Ooo c1218O0OooO0Ooo, Uri uri) {
        return uri == null ? c1218O0OooO0Ooo.m2744oOOoooOOoo(ContentMetadata.KEY_REDIRECTED_URI) : c1218O0OooO0Ooo.m2743O00ooO00oo(ContentMetadata.KEY_REDIRECTED_URI, uri.toString());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public C1218O0OooO0Ooo m2742O000oO000o(String str, long j) {
        return m2746oOooOoOooO(str, Long.valueOf(j));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C1218O0OooO0Ooo m2743O00ooO00oo(String str, String str2) {
        return m2746oOooOoOooO(str, str2);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public C1218O0OooO0Ooo m2744oOOoooOOoo(String str) {
        this.f3371oOooooOooo.add(str);
        this.f3370oOooOoOooO.remove(str);
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public List m2745oOoOoOoO() {
        return Collections.unmodifiableList(new ArrayList(this.f3371oOooooOooo));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1218O0OooO0Ooo m2746oOooOoOooO(String str, Object obj) {
        this.f3370oOooOoOooO.put((String) AbstractC6466oOooOoOooO.m17693O000oO000o(str), AbstractC6466oOooOoOooO.m17693O000oO000o(obj));
        this.f3371oOooooOooo.remove(str);
        return this;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Map m2747oOooooOooo() {
        HashMap map = new HashMap(this.f3370oOooOoOooO);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }
}
