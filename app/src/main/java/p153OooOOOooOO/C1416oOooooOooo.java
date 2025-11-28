package p153OooOOOooOO;

import java.io.File;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: OooOOɲOooOOҍɲ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1416oOooooOooo extends AbstractC1400OoO0OoO0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final File f4602oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo f4603oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f4604oOooooOooo;

    public C1416oOooooOooo(AbstractC6781OoOoOoOo abstractC6781OoOoOoOo, String str, File file) {
        if (abstractC6781OoOoOoOo == null) {
            throw new NullPointerException("Null report");
        }
        this.f4603oOooOoOooO = abstractC6781OoOoOoOo;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f4604oOooooOooo = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f4602oOoOoOoO = file;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1400OoO0OoO0) {
            AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0 = (AbstractC1400OoO0OoO0) obj;
            if (this.f4603oOooOoOooO.equals(abstractC1400OoO0OoO0.mo3889oOooooOooo()) && this.f4604oOooooOooo.equals(abstractC1400OoO0OoO0.mo3887oOOoooOOoo()) && this.f4602oOoOoOoO.equals(abstractC1400OoO0OoO0.mo3888oOoOoOoO())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f4603oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f4604oOooooOooo.hashCode()) * 1000003) ^ this.f4602oOoOoOoO.hashCode();
    }

    @Override // p153OooOOOooOO.AbstractC1400OoO0OoO0
    /* renamed from: oOOooşoOOooವş */
    public String mo3887oOOoooOOoo() {
        return this.f4604oOooooOooo;
    }

    @Override // p153OooOOOooOO.AbstractC1400OoO0OoO0
    /* renamed from: oOoOŞoOoO๓Ş */
    public File mo3888oOoOoOoO() {
        return this.f4602oOoOoOoO;
    }

    @Override // p153OooOOOooOO.AbstractC1400OoO0OoO0
    /* renamed from: oOoooĚoOoooюĚ */
    public AbstractC6781OoOoOoOo mo3889oOooooOooo() {
        return this.f4603oOooOoOooO;
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f4603oOooOoOooO + ", sessionId=" + this.f4604oOooooOooo + ", reportFile=" + this.f4602oOoOoOoO + "}";
    }
}
