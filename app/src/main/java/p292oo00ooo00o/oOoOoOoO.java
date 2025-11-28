package p292oo00ooo00o;

import com.facebook.soloader.Oo0o0Oo0o0;

/* renamed from: oo00oǰoo00o݂ǰ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOoOoOoO implements O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O00ooO00oo[] f18520oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f18521oOooooOooo = 0;

    public oOoOoOoO(O00ooO00oo... o00ooO00ooArr) {
        this.f18520oOooOoOooO = o00ooO00ooArr;
    }

    @Override // p292oo00ooo00o.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo18549oOooOoOooO(UnsatisfiedLinkError unsatisfiedLinkError, Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        int i;
        O00ooO00oo[] o00ooO00ooArr;
        do {
            i = this.f18521oOooooOooo;
            o00ooO00ooArr = this.f18520oOooOoOooO;
            if (i >= o00ooO00ooArr.length) {
                return false;
            }
            this.f18521oOooooOooo = i + 1;
        } while (!o00ooO00ooArr[i].mo18549oOooOoOooO(unsatisfiedLinkError, oo0o0Oo0o0Arr));
        return true;
    }
}
