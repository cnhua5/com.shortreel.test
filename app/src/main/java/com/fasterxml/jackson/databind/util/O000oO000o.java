package com.fasterxml.jackson.databind.util;

/* renamed from: com.fasterxml.jackson.databind.util.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m8138oOooOoOooO(Throwable th) {
        return (th instanceof VirtualMachineError) || (th instanceof ThreadDeath) || (th instanceof InterruptedException) || (th instanceof ClassCircularityError) || (th instanceof ClassFormatError) || (th instanceof IncompatibleClassChangeError) || oOOoooOOoo.m8229oOooOoOooO(th) || (th instanceof VerifyError);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m8139oOooooOooo(Throwable th) {
        if (m8138oOooOoOooO(th)) {
            if (th instanceof Error) {
                throw ((Error) th);
            }
            if (!(th instanceof RuntimeException)) {
                throw new RuntimeException(th);
            }
            throw ((RuntimeException) th);
        }
    }
}
