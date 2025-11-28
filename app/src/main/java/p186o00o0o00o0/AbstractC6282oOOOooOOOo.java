package p186o00o0o00o0;

import java.util.Objects;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oOOOoǢoOOOoӿǢ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6282oOOOooOOOo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean f16771oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f16772oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean f16773oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f16774oOooooOooo;

    public AbstractC6282oOOOooOOOo(boolean z, boolean z2) {
        this.f16774oOooooOooo = z;
        this.f16772oOoOoOoO = z2;
        this.f16771oOOoooOOoo = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC6282oOOOooOOOo) {
            return Objects.equals(mo16365oOooOoOooO(), ((AbstractC6282oOOOooOOOo) obj).mo16365oOooOoOooO());
        }
        return false;
    }

    public int hashCode() {
        return mo16365oOooOoOooO().hashCode();
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract String mo16365oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract boolean mo16366oOooooOooo(JSONObject jSONObject);

    public AbstractC6282oOOOooOOOo(boolean z, boolean z2, boolean z3) {
        this.f16774oOooooOooo = z;
        this.f16772oOoOoOoO = z2;
        this.f16771oOOoooOOoo = z3;
    }
}
