package p213o0Oo0O;

/* renamed from: o0Oʉo0Oবʉ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6388oOooooOooo implements oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f17338oOooOoOooO;

    public C6388oOooooOooo(int i) {
        this.f17338oOooOoOooO = i;
    }

    @Override // p213o0Oo0O.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public StackTraceElement[] mo17012oOooOoOooO(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i = this.f17338oOooOoOooO;
        if (length <= i) {
            return stackTraceElementArr;
        }
        int i2 = i / 2;
        int i3 = i - i2;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i3);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i2, stackTraceElementArr2, i3, i2);
        return stackTraceElementArr2;
    }
}
