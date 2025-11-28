package p292oo00ooo00o;

import com.facebook.soloader.AbstractC4672O0o0oO0o0o;
import com.facebook.soloader.C4668O0OooO0Ooo;
import com.facebook.soloader.InterfaceC4686oOooooOooo;
import com.facebook.soloader.Oo0OOOo0OO;
import com.facebook.soloader.Oo0o0Oo0o0;

/* renamed from: oo00oǰoo00o݂ǰ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6586O0OooO0Ooo implements O00ooO00oo {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p292oo00ooo00o.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo18549oOooOoOooO(UnsatisfiedLinkError unsatisfiedLinkError, Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        String strM7949oOooOoOooO = unsatisfiedLinkError instanceof Oo0OOOo0OO ? ((Oo0OOOo0OO) unsatisfiedLinkError).m7949oOooOoOooO() : null;
        StringBuilder sb = new StringBuilder();
        sb.append("Waiting on SoSources due to ");
        sb.append(unsatisfiedLinkError);
        sb.append(strM7949oOooOoOooO == null ? "" : ", retrying for specific library " + strM7949oOooOoOooO);
        AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", sb.toString());
        for (C4668O0OooO0Ooo c4668O0OooO0Ooo : oo0o0Oo0o0Arr) {
            if (c4668O0OooO0Ooo instanceof InterfaceC4686oOooooOooo) {
                AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", "Waiting on SoSource " + c4668O0OooO0Ooo.mo7905oOoOoOoO());
                c4668O0OooO0Ooo.mo7965oOooOoOooO();
            }
        }
        return true;
    }
}
