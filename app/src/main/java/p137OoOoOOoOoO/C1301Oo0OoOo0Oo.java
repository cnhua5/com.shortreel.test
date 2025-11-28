package p137OoOoOOoOoO;

import android.net.Uri;
import androidx.webkit.ProxyConfig;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0;

/* renamed from: OoOoOƓOoOoOಢƓ.Oo0OoƃOo0Oo෦ƃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1301Oo0OoOo0Oo implements InterfaceC1288O0oO0O0oO0 {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Set f3979oOooooOooo = Collections.unmodifiableSet(new HashSet(Arrays.asList(ProxyConfig.MATCH_HTTP, "https")));

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1288O0oO0O0oO0 f3980oOooOoOooO;

    /* renamed from: OoOoOƓOoOoOಢƓ.Oo0OoƃOo0Oo෦ƃ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements InterfaceC1289O0oOOO0oOO {
        @Override // p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public InterfaceC1288O0oO0O0oO0 mo3245oOoOoOoO(O0ooO0oo o0ooO0oo) {
            return new C1301Oo0OoOo0Oo(o0ooO0oo.m3309oOOoooOOoo(O0OOoO0OOo.class, InputStream.class));
        }
    }

    public C1301Oo0OoOo0Oo(InterfaceC1288O0oO0O0oO0 interfaceC1288O0oO0O0oO0) {
        this.f3980oOooOoOooO = interfaceC1288O0oO0O0oO0;
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo3244oOooooOooo(Uri uri) {
        return f3979oOooooOooo.contains(uri.getScheme());
    }

    @Override // p137OoOoOOoOoO.InterfaceC1288O0oO0O0oO0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InterfaceC1288O0oO0O0oO0.oOooOoOooO mo3243oOooOoOooO(Uri uri, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return this.f3980oOooOoOooO.mo3243oOooOoOooO(new O0OOoO0OOo(uri.toString()), i, i2, o0OOoO0OOo);
    }
}
