package p137OoOoOOoOoO;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;

/* renamed from: OoOoOƓOoOoOಢƓ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1296OOoOOOoO implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0 f3967oOooOoOooO;

    /* renamed from: OoOoOƓOoOoOಢƓ.OOoOŽOOoOࣗŽ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO implements InterfaceC1289O0oOOO0oOO {
        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1296OOoOOOoO(o0ooO0oo.m3309oOOoooOOoo(Uri.class, InputStream.class));
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.OOoOŽOOoOࣗŽ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {
        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1296OOoOOOoO(o0ooO0oo.m3309oOOoooOOoo(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.OOoOŽOOoOࣗŽ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1297oOooooOooo implements InterfaceC1289O0oOOO0oOO {
        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1296OOoOOOoO(o0ooO0oo.m3309oOOoooOOoo(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public C1296OOoOOOoO(InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0) {
        this.f3967oOooOoOooO = interfaceC1288O0oO0O0oO0;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Uri m3323O000oO000o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m3324O00ooO00oo(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? m3324O00ooO00oo(str) : uri;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Uri m3324O00ooO00oo(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(String str) {
        return true;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(String str, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        Uri uriM3323O000oO000o = m3323O000oO000o(str);
        if (uriM3323O000oO000o == null || !this.f3967oOooOoOooO.mo3244oOooooOooo(uriM3323O000oO000o)) {
            return null;
        }
        return this.f3967oOooOoOooO.mo3243oOooOoOooO(uriM3323O000oO000o, i, i2, o0OOoO0OOo);
    }
}
