package p274oOo0OoOo0O;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: oOo0OǨoOo0OకǨ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOooOoOooO implements oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f18227oOooOoOooO;

    public oOooOoOooO(oOoOoOoO... ooooooooArr) {
        this.f18227oOooOoOooO = new ArrayList(ooooooooArr.length);
        for (oOoOoOoO oooooooo : ooooooooArr) {
            if (oooooooo != null) {
                this.f18227oOooOoOooO.add(oooooooo);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O000oŠO000o͗Š */
    public boolean mo7604O000oO000o(String str) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            if (((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7604O000oO000o(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O00ooťO00ooӂť */
    public void mo7605O00ooO00oo(String str, String str2, Map map) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7605O00ooO00oo(str, str2, map);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7606O0O0oO0O0o(String str, String str2, Map map) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7606O0O0oO0O0o(str, str2, map);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo7607O0OOoO0OOo(String str, String str2, boolean z) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7607O0OOoO0OOo(str, str2, z);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // p274oOo0OoOo0O.oOoOoOoO
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7608O0Oo0O0Oo0(com.facebook.imagepipeline.request.oOooOoOooO oooooooooo, String str, Throwable th, boolean z) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7608O0Oo0O0Oo0(oooooooooo, str, th, z);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onRequestFailure", e);
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m18153O0OooO0Ooo(String str, Throwable th) {
        p222o0oO0o0oO0.oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener", str, th);
    }

    @Override // p274oOo0OoOo0O.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public void mo7609oOOoooOOoo(com.facebook.imagepipeline.request.oOooOoOooO oooooooooo, Object obj, String str, boolean z) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7609oOOoooOOoo(oooooooooo, obj, str, z);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7610oOoOoOoO(String str, String str2, Throwable th, Map map) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7610oOoOoOoO(str, str2, th, map);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4663O0OooO0Ooo
    /* renamed from: oOooOęoOooOၑę */
    public void mo7611oOooOoOooO(String str, String str2) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7611oOooOoOooO(str, str2);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // p274oOo0OoOo0O.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo7612oOooooOooo(com.facebook.imagepipeline.request.oOooOoOooO oooooooooo, String str, boolean z) {
        int size = this.f18227oOooOoOooO.size();
        for (int i = 0; i < size; i++) {
            try {
                ((oOoOoOoO) this.f18227oOooOoOooO.get(i)).mo7612oOooooOooo(oooooooooo, str, z);
            } catch (Exception e) {
                m18153O0OooO0Ooo("InternalListener exception in onRequestSuccess", e);
            }
        }
    }
}
