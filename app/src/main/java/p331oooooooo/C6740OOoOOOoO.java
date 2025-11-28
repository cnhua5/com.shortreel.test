package p331oooooooo;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p330oooooooooo.InterfaceC6727oOOoooOOoo;
import p332oooooooo.oOooOoOooO;

/* renamed from: ooooȏoooo࣢ȏ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6740OOoOOOoO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f19383oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Oo0OOOo0OO f19384oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Executor f19385oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC6727oOOoooOOoo f19386oOooooOooo;

    public C6740OOoOOOoO(Executor executor, InterfaceC6727oOOoooOOoo interfaceC6727oOOoooOOoo, Oo0OOOo0OO oo0OOOo0OO, oOooOoOooO oooooooooo) {
        this.f19385oOooOoOooO = executor;
        this.f19386oOooooOooo = interfaceC6727oOOoooOOoo;
        this.f19384oOoOoOoO = oo0OOOo0OO;
        this.f19383oOOoooOOoo = oooooooooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Object m19341oOooOoOooO(C6740OOoOOOoO c6740OOoOOOoO) {
        Iterator it = c6740OOoOOOoO.f19386oOooooOooo.mo19264O0oo0O0oo0().iterator();
        while (it.hasNext()) {
            c6740OOoOOOoO.f19384oOoOoOoO.mo19347oOooOoOooO((AbstractC6650O0oOoO0oOo) it.next(), 1);
        }
        return null;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m19343oOoOoOoO() {
        this.f19385oOooOoOooO.execute(new Runnable() { // from class: ooooȏoooo࣢ȏ.OOOoźOOOoօź
            @Override // java.lang.Runnable
            public final void run() {
                C6740OOoOOOoO c6740OOoOOOoO = this.f19381oOOoooOOoo;
                c6740OOoOOOoO.f19383oOOoooOOoo.mo19283oOOoooOOoo(new oOooOoOooO.InterfaceC0722oOooOoOooO() { // from class: ooooȏoooo࣢ȏ.OOo0ŻOOo0૭Ż
                    @Override // p332oooooooo.oOooOoOooO.InterfaceC0722oOooOoOooO
                    public final Object execute() {
                        return C6740OOoOOOoO.m19341oOooOoOooO(c6740OOoOOOoO);
                    }
                });
            }
        });
    }
}
