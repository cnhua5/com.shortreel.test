package p303oo0ooo0o;

import com.airbnb.lottie.O0ooO0oo;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p233o0ooo0oo.oOooOoOooO;
import p325ooo0ooo0.C6692O0o0oO0o0o;

/* renamed from: oo0oɮoo0oႆɮ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0Oo0O0Oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f18589oOooOoOooO;

    public O0Oo0O0Oo0(oOooOoOooO oooooooooo) {
        this.f18589oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m18612oOooOoOooO(CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener, InterfaceC6468oOooooOooo interfaceC6468oOooooOooo) {
        O0ooO0oo.m6003oOooOoOooO(interfaceC6468oOooooOooo.get());
        throw null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m18613oOooooOooo(C6692O0o0oO0o0o c6692O0o0oO0o0o) {
        if (c6692O0o0oO0o0o == null) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener = new CrashlyticsRemoteConfigListener(c6692O0o0oO0o0o);
            this.f18589oOooOoOooO.mo17709oOooOoOooO(new oOooOoOooO.InterfaceC0697oOooOoOooO() { // from class: oo0oɮoo0oႆɮ.O0OOoŨO0OOoચŨ
                @Override // p233o0ooo0oo.oOooOoOooO.InterfaceC0697oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo17710oOooOoOooO(InterfaceC6468oOooooOooo interfaceC6468oOooooOooo) {
                    O0Oo0O0Oo0.m18612oOooOoOooO(crashlyticsRemoteConfigListener, interfaceC6468oOooooOooo);
                }
            });
        }
    }
}
