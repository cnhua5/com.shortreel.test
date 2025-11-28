package p292oo00ooo00o;

import com.facebook.soloader.AbstractC4672O0o0oO0o0o;
import com.facebook.soloader.AbstractC4681OoO0OoO0;
import com.facebook.soloader.C4684oOoOoOoO;
import com.facebook.soloader.Oo00oOo00o;
import com.facebook.soloader.Oo0OOOo0OO;
import com.facebook.soloader.Oo0o0Oo0o0;

/* renamed from: oo00oǰoo00o݂ǰ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0Oo0O0Oo0 implements O00ooO00oo {
    @Override // p292oo00ooo00o.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo18549oOooOoOooO(UnsatisfiedLinkError unsatisfiedLinkError, Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        if (!(unsatisfiedLinkError instanceof Oo0OOOo0OO) || (unsatisfiedLinkError instanceof Oo00oOo00o)) {
            return false;
        }
        String strM7949oOooOoOooO = ((Oo0OOOo0OO) unsatisfiedLinkError).m7949oOooOoOooO();
        StringBuilder sb = new StringBuilder();
        sb.append("Reunpacking NonApk UnpackingSoSources due to ");
        sb.append(unsatisfiedLinkError);
        sb.append(strM7949oOooOoOooO == null ? "" : ", retrying for specific library " + strM7949oOooOoOooO);
        AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", sb.toString());
        for (Oo0o0Oo0o0 oo0o0Oo0o0 : oo0o0Oo0o0Arr) {
            if (oo0o0Oo0o0 instanceof AbstractC4681OoO0OoO0) {
                AbstractC4681OoO0OoO0 abstractC4681OoO0OoO0 = (AbstractC4681OoO0OoO0) oo0o0Oo0o0;
                if (abstractC4681OoO0OoO0 instanceof C4684oOoOoOoO) {
                    continue;
                } else {
                    try {
                        AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", "Runpacking " + abstractC4681OoO0OoO0.mo7905oOoOoOoO());
                        abstractC4681OoO0OoO0.m7962O0oOoO0oOo();
                    } catch (Exception e) {
                        AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("SoLoader", "Encountered an exception while reunpacking " + abstractC4681OoO0OoO0.mo7905oOoOoOoO() + " for library " + strM7949oOooOoOooO + ": ", e);
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
