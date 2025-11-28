package p137OoOoOOoOoO;

import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.data.C2747O0o0oO0o0o;
import com.bumptech.glide.load.data.O0OOoO0OOo;
import com.bumptech.glide.load.data.oOOoooOOoo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: OoOoOƓOoOoOಢƓ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1304oOooOoOooO implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int f3982oOoOoOoO = 22;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AssetManager f3983oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC0049oOooOoOooO f3984oOooooOooo;

    /* renamed from: OoOoOƓOoOoOಢƓ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO implements InterfaceC1289O0oOOO0oOO, InterfaceC0049oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AssetManager f3985oOooOoOooO;

        public oOoOoOoO(AssetManager assetManager) {
            this.f3985oOooOoOooO = assetManager;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1304oOooOoOooO(this.f3985oOooOoOooO, this);
        }

        @Override // p137OoOoOOoOoO.C1304oOooOoOooO.InterfaceC0049oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public oOOoooOOoo mo3339oOooOoOooO(AssetManager assetManager, String str) {
            return new C2747O0o0oO0o0o(assetManager, str);
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0049oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        oOOoooOOoo mo3339oOooOoOooO(AssetManager assetManager, String str);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static class oOooooOooo implements InterfaceC1289O0oOOO0oOO, InterfaceC0049oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AssetManager f3986oOooOoOooO;

        public oOooooOooo(AssetManager assetManager) {
            this.f3986oOooOoOooO = assetManager;
        }

        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1304oOooOoOooO(this.f3986oOooOoOooO, this);
        }

        @Override // p137OoOoOOoOoO.C1304oOooOoOooO.InterfaceC0049oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public oOOoooOOoo mo3339oOooOoOooO(AssetManager assetManager, String str) {
            return new O0OOoO0OOo(assetManager, str);
        }
    }

    public C1304oOooOoOooO(AssetManager assetManager, InterfaceC0049oOooOoOooO interfaceC0049oOooOoOooO) {
        this.f3983oOooOoOooO = assetManager;
        this.f3984oOooooOooo = interfaceC0049oOooOoOooO;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Uri uri, int i, int i2, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo) {
        return new InterfaceC1288O0oO0O0oO0.oOooOoOooO(new C6167oOooooOooo(uri), this.f3984oOooooOooo.mo3339oOooOoOooO(this.f3983oOooOoOooO, uri.toString().substring(f3982oOoOoOoO)));
    }
}
