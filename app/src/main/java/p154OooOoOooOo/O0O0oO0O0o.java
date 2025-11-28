package p154OooOoOooOo;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p127OoO0oOoO0o.OOo0OOo0;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OooOoƛOooOo߰ƛ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0O0oO0O0o implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final p118Oo0oOOo0oO.O0O0oO0O0o f4606oOooooOooo = p118Oo0oOOo0oO.O0O0oO0O0o.m2620O000oO000o("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f4607oOooOoOooO;

    public O0O0oO0O0o(Context context) {
        this.f4607oOooOoOooO = context.getApplicationContext();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int m3968O000oO000o(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m3969O00ooO00oo(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m3970O0O0oO0O0o(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m3969O00ooO00oo(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m3968O000oO000o(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2634oOooooOooo(Uri uri, O0OOoO0OOo o0OOoO0OOo) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Context m3972oOOoooOOoo(Uri uri, String str) {
        if (str.equals(this.f4607oOooOoOooO.getPackageName())) {
            return this.f4607oOooOoOooO;
        }
        try {
            return this.f4607oOooOoOooO.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f4607oOooOoOooO.getPackageName())) {
                return this.f4607oOooOoOooO;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public OOo0OOo0 mo2633oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextM3972oOOoooOOoo = m3972oOOoooOOoo(uri, authority);
            int iM3970O0O0oO0O0o = m3970O0O0oO0O0o(contextM3972oOOoooOOoo, uri);
            Resources.Theme theme = ((String) AbstractC6160O0OooO0Ooo.m16100O000oO000o(authority)).equals(this.f4607oOooOoOooO.getPackageName()) ? (Resources.Theme) o0OOoO0OOo.m2631oOoOoOoO(f4606oOooooOooo) : null;
            return O00ooO00oo.m3967oOoOoOoO(theme == null ? oOOoooOOoo.m3980oOooooOooo(this.f4607oOooOoOooO, contextM3972oOOoooOOoo, iM3970O0O0oO0O0o) : oOOoooOOoo.m3979oOooOoOooO(this.f4607oOooOoOooO, iM3970O0O0oO0O0o, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }
}
