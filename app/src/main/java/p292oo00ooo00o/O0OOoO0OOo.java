package p292oo00ooo00o;

import com.facebook.soloader.AbstractC4672O0o0oO0o0o;
import com.facebook.soloader.C4684oOoOoOoO;
import com.facebook.soloader.Oo00oOo00o;
import com.facebook.soloader.Oo0OOOo0OO;
import com.facebook.soloader.Oo0o0Oo0o0;

/* renamed from: oo00oǰoo00o݂ǰ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0OOoO0OOo implements O00ooO00oo {
    @Override // p292oo00ooo00o.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo18549oOooOoOooO(UnsatisfiedLinkError unsatisfiedLinkError, Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        Oo0OOOo0OO oo0OOOo0OO;
        String message;
        if (!(unsatisfiedLinkError instanceof Oo0OOOo0OO) || (unsatisfiedLinkError instanceof Oo00oOo00o) || (message = (oo0OOOo0OO = (Oo0OOOo0OO) unsatisfiedLinkError).getMessage()) == null || (!message.contains("/app/") && !message.contains("/mnt/"))) {
            return false;
        }
        String strM7949oOooOoOooO = oo0OOOo0OO.m7949oOooOoOooO();
        StringBuilder sb = new StringBuilder();
        sb.append("Reunpacking BackupSoSources due to ");
        sb.append(unsatisfiedLinkError);
        sb.append(strM7949oOooOoOooO == null ? "" : ", retrying for specific library " + strM7949oOooOoOooO);
        AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", sb.toString());
        for (Oo0o0Oo0o0 oo0o0Oo0o0 : oo0o0Oo0o0Arr) {
            if (oo0o0Oo0o0 instanceof C4684oOoOoOoO) {
                C4684oOoOoOoO c4684oOoOoOoO = (C4684oOoOoOoO) oo0o0Oo0o0;
                try {
                    AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoLoader", "Runpacking BackupSoSource " + c4684oOoOoOoO.mo7905oOoOoOoO());
                    c4684oOoOoOoO.m7962O0oOoO0oOo();
                } catch (Exception e) {
                    AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("SoLoader", "Encountered an exception while reunpacking BackupSoSource " + c4684oOoOoOoO.mo7905oOoOoOoO() + " for library " + strM7949oOooOoOooO + ": ", e);
                    return false;
                }
            }
        }
        return true;
    }
}
