package p137OoOoOOoOoO;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;

/* renamed from: OoOoOƓOoOoOಢƓ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes3.dex */
public final class OOOoOOOo implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f3962oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0 f3963oOooooOooo;

    /* renamed from: OoOoOƓOoOoOಢƓ.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f3964oOooOoOooO;

        public oOooOoOooO(Context context) {
            this.f3964oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new OOOoOOOo(this.f3964oOooOoOooO, o0ooO0oo.m3309oOOoooOOoo(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.OOOoźOOOoօź$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1295oOooooOooo implements InterfaceC1289O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f3965oOooOoOooO;

        public C1295oOooooOooo(Context context) {
            this.f3965oOooOoOooO = context;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new OOOoOOOo(this.f3965oOooOoOooO, o0ooO0oo.m3309oOOoooOOoo(Integer.class, InputStream.class));
        }
    }

    public OOOoOOOo(Context context, InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0) {
        this.f3962oOooOoOooO = context.getApplicationContext();
        this.f3963oOooooOooo = interfaceC1288O0oO0O0oO0;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static InterfaceC1289O0oOOO0oOO m3316O000oO000o(Context context) {
        return new oOooOoOooO(context);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static InterfaceC1289O0oOOO0oOO m3317O00ooO00oo(Context context) {
        return new C1295oOooooOooo(context);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0.oOooOoOooO m3318O0O0oO0O0o(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) throws NumberFormatException {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.f3963oOooooOooo.mo3243oOooOoOooO(Integer.valueOf(i3), i, i2, o0OOoO0OOo);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e);
            }
            return null;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0.oOooOoOooO m3319O0OOoO0OOo(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f3962oOooOoOooO.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f3962oOooOoOooO.getPackageName());
        if (identifier != 0) {
            return this.f3963oOooooOooo.mo3243oOooOoOooO(Integer.valueOf(identifier), i, i2, o0OOoO0OOo);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f3962oOooOoOooO.getPackageName().equals(uri.getAuthority());
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return m3318O0O0oO0O0o(uri, i, i2, o0OOoO0OOo);
        }
        if (pathSegments.size() == 2) {
            return m3319O0OOoO0OOo(uri, i, i2, o0OOoO0OOo);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }
}
