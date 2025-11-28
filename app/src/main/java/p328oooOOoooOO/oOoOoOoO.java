package p328oooOOoooOO;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p313ooOOoooOOo.O0Oo0O0Oo0;
import p313ooOOoooOOo.OOo0OOo0;
import p317ooOo0ooOo0.InterfaceC6671O0OooO0Ooo;
import p318ooOoOooOoO.InterfaceC6676O0o0oO0o0o;
import p318ooOoOooOoO.O000oO000o;
import p330oooooooooo.InterfaceC6727oOOoooOOoo;
import p331oooooooo.Oo0OOOo0OO;
import p332oooooooo.oOooOoOooO;

/* renamed from: oooOOȌoooOOšȌ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOoOoOoO implements O000oO000o {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final Logger f19235O00ooO00oo = Logger.getLogger(OOo0OOo0.class.getName());

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOooOoOooO f19236O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC6727oOOoooOOoo f19237oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f19238oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Oo0OOOo0OO f19239oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Executor f19240oOooooOooo;

    public oOoOoOoO(Executor executor, O000oO000o o000oO000o, Oo0OOOo0OO oo0OOOo0OO, InterfaceC6727oOOoooOOoo interfaceC6727oOOoooOOoo, oOooOoOooO oooooooooo) {
        this.f19240oOooooOooo = executor;
        this.f19238oOoOoOoO = o000oO000o;
        this.f19239oOooOoOooO = oo0OOOo0OO;
        this.f19237oOOoooOOoo = interfaceC6727oOOoooOOoo;
        this.f19236O000oO000o = oooooooooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m19190oOoOoOoO(final oOoOoOoO oooooooo, final AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, InterfaceC6671O0OooO0Ooo interfaceC6671O0OooO0Ooo, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        oooooooo.getClass();
        try {
            InterfaceC6676O0o0oO0o0o interfaceC6676O0o0oO0o0o = oooooooo.f19238oOoOoOoO.get(abstractC6650O0oOoO0oOo.mo18843oOooooOooo());
            if (interfaceC6676O0o0oO0o0o == null) {
                String str = String.format("Transport backend '%s' is not registered", abstractC6650O0oOoO0oOo.mo18843oOooooOooo());
                f19235O00ooO00oo.warning(str);
                interfaceC6671O0OooO0Ooo.mo16803oOooOoOooO(new IllegalArgumentException(str));
            } else {
                final O0Oo0O0Oo0 o0Oo0O0Oo0Mo18883oOooOoOooO = interfaceC6676O0o0oO0o0o.mo18883oOooOoOooO(o0Oo0O0Oo0);
                oooooooo.f19236O000oO000o.mo19283oOOoooOOoo(new oOooOoOooO.InterfaceC0722oOooOoOooO() { // from class: oooOOȌoooOOšȌ.oOoooĚoOoooюĚ
                    @Override // p332oooooooo.oOooOoOooO.InterfaceC0722oOooOoOooO
                    public final Object execute() {
                        return oOoOoOoO.m19191oOooooOooo(this.f19246oOooOoOooO, abstractC6650O0oOoO0oOo, o0Oo0O0Oo0Mo18883oOooOoOooO);
                    }
                });
                interfaceC6671O0OooO0Ooo.mo16803oOooOoOooO(null);
            }
        } catch (Exception e) {
            f19235O00ooO00oo.warning("Error scheduling event " + e.getMessage());
            interfaceC6671O0OooO0Ooo.mo16803oOooOoOooO(e);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ Object m19191oOooooOooo(oOoOoOoO oooooooo, AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        oooooooo.f19237oOOoooOOoo.mo19257O000oO000o(abstractC6650O0oOoO0oOo, o0Oo0O0Oo0);
        oooooooo.f19239oOooOoOooO.mo19347oOooOoOooO(abstractC6650O0oOoO0oOo, 1);
        return null;
    }

    @Override // p328oooOOoooOO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo19178oOooOoOooO(final AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, final O0Oo0O0Oo0 o0Oo0O0Oo0, final InterfaceC6671O0OooO0Ooo interfaceC6671O0OooO0Ooo) {
        this.f19240oOooooOooo.execute(new Runnable() { // from class: oooOOȌoooOOšȌ.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                oOoOoOoO.m19190oOoOoOoO(this.f19244oOOoooOOoo, abstractC6650O0oOoO0oOo, interfaceC6671O0OooO0Ooo, o0Oo0O0Oo0);
            }
        });
    }
}
