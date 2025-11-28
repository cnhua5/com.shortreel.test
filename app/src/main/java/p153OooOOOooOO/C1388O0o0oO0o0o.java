package p153OooOOOooOO;

import com.google.firebase.sessions.api.SessionSubscriber;
import p185o00Oo00O.O0O0oO0O0o;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1388O0o0oO0o0o implements SessionSubscriber {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final OoOO0OoOO0 f4453oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C1387O0o0OO0o0O f4454oOooooOooo;

    public C1388O0o0oO0o0o(OoOO0OoOO0 ooOO0OoOO0, O0O0oO0O0o o0O0oO0O0o) {
        this.f4453oOooOoOooO = ooOO0OoOO0;
        this.f4454oOooooOooo = new C1387O0o0OO0o0O(o0O0oO0O0o);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m3769O000oO000o(String str) {
        this.f4454oOooooOooo.m3767O0O0oO0O0o(str);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String m3770oOOoooOOoo(String str) {
        return this.f4454oOooooOooo.m3768oOoOoOoO(str);
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo3771oOoOoOoO(SessionSubscriber.SessionDetails sessionDetails) {
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("App Quality Sessions session changed: " + sessionDetails);
        this.f4454oOooooOooo.m3766O00ooO00oo(sessionDetails.getSessionId());
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean mo3772oOooOoOooO() {
        return this.f4453oOooOoOooO.m3895oOOoooOOoo();
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public SessionSubscriber.Name mo3773oOooooOooo() {
        return SessionSubscriber.Name.f12888oOOoooOOoo;
    }
}
