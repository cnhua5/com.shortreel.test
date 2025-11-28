package p180o00OOo00OO;

/* renamed from: o00OOƧo00OOਹƧ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O000oO000o {

    /* renamed from: o00OOƧo00OOਹƧ.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements InterfaceC6159oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public volatile Object f16186oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC6159oOooooOooo f16187oOooooOooo;

        public oOooOoOooO(InterfaceC6159oOooooOooo interfaceC6159oOooooOooo) {
            this.f16187oOooooOooo = interfaceC6159oOooooOooo;
        }

        @Override // p180o00OOo00OO.O000oO000o.InterfaceC6159oOooooOooo
        public Object get() {
            if (this.f16186oOooOoOooO == null) {
                synchronized (this) {
                    try {
                        if (this.f16186oOooOoOooO == null) {
                            this.f16186oOooOoOooO = AbstractC6160O0OooO0Ooo.m16100O000oO000o(this.f16187oOooooOooo.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f16186oOooOoOooO;
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC6159oOooooOooo {
        Object get();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static InterfaceC6159oOooooOooo m16087oOooOoOooO(InterfaceC6159oOooooOooo interfaceC6159oOooooOooo) {
        return new oOooOoOooO(interfaceC6159oOooooOooo);
    }
}
