package p213o0Oo0O;

import java.util.Stack;

/* renamed from: o0Oʉo0Oবʉ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O000oO000o f17330oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final StackTraceElement[] f17331oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f17332oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f17333oOooooOooo;

    public O000oO000o(String str, String str2, StackTraceElement[] stackTraceElementArr, O000oO000o o000oO000o) {
        this.f17332oOooOoOooO = str;
        this.f17333oOooooOooo = str2;
        this.f17331oOoOoOoO = stackTraceElementArr;
        this.f17330oOOoooOOoo = o000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m17011oOooOoOooO(Throwable th, oOOoooOOoo oooooooooo) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        O000oO000o o000oO000o = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            o000oO000o = new O000oO000o(th2.getLocalizedMessage(), th2.getClass().getName(), oooooooooo.mo17012oOooOoOooO(th2.getStackTrace()), o000oO000o);
        }
        return o000oO000o;
    }
}
