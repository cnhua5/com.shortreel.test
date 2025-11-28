package p213o0Oo0O;

/* renamed from: o0Oʉo0Oবʉ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C6387oOooOoOooO implements oOOoooOOoo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6388oOooooOooo f17335oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f17336oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOOoooOOoo[] f17337oOooooOooo;

    public C6387oOooOoOooO(int i, oOOoooOOoo... ooooooooooArr) {
        this.f17336oOooOoOooO = i;
        this.f17337oOooooOooo = ooooooooooArr;
        this.f17335oOoOoOoO = new C6388oOooooOooo(i);
    }

    @Override // p213o0Oo0O.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public StackTraceElement[] mo17012oOooOoOooO(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f17336oOooOoOooO) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrMo17012oOooOoOooO = stackTraceElementArr;
        for (oOOoooOOoo oooooooooo : this.f17337oOooooOooo) {
            if (stackTraceElementArrMo17012oOooOoOooO.length <= this.f17336oOooOoOooO) {
                break;
            }
            stackTraceElementArrMo17012oOooOoOooO = oooooooooo.mo17012oOooOoOooO(stackTraceElementArr);
        }
        return stackTraceElementArrMo17012oOooOoOooO.length > this.f17336oOooOoOooO ? this.f17335oOoOoOoO.mo17012oOooOoOooO(stackTraceElementArrMo17012oOooOoOooO) : stackTraceElementArrMo17012oOooOoOooO;
    }
}
