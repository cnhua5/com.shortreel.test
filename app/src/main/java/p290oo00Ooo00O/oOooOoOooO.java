package p290oo00Ooo00O;

/* renamed from: oo00Oǯoo00Oڻǯ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static InterfaceC6584oOooooOooo f18468oOooOoOooO;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m18534O000oO000o(String str, int i) {
        InterfaceC6584oOooooOooo interfaceC6584oOooooOooo;
        synchronized (oOooOoOooO.class) {
            interfaceC6584oOooooOooo = f18468oOooOoOooO;
            if (interfaceC6584oOooooOooo == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return interfaceC6584oOooooOooo.mo7944oOooOoOooO(str, i);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m18535oOOoooOOoo(String str) {
        return m18534O000oO000o(str, 0);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m18536oOoOoOoO() {
        boolean z;
        synchronized (oOooOoOooO.class) {
            z = f18468oOooOoOooO != null;
        }
        return z;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m18537oOooOoOooO(InterfaceC6584oOooooOooo interfaceC6584oOooooOooo) {
        synchronized (oOooOoOooO.class) {
            try {
                if (f18468oOooOoOooO != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                f18468oOooOoOooO = interfaceC6584oOooooOooo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m18538oOooooOooo(InterfaceC6584oOooooOooo interfaceC6584oOooooOooo) {
        if (m18536oOoOoOoO()) {
            return;
        }
        m18537oOooOoOooO(interfaceC6584oOooooOooo);
    }
}
