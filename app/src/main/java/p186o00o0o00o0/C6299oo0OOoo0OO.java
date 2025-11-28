package p186o00o0o00o0;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oo0OOǴoo0OOݷǴ */
/* loaded from: classes3.dex */
public class C6299oo0OOoo0OO extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final C6210OOo0OOo0 f16836O000oO000o;

    public C6299oo0OOoo0OO(C6210OOo0OOo0 c6210OOo0OOo0) {
        super(true, false);
        this.f16836O000oO000o = c6210OOo0OOo0;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m16622oOoOoOoO(String str, JSONObject jSONObject) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class clsM16659Oo00oOo00o = AbstractC6307ooO0OooO0O.m16659Oo00oOo00o(str);
        if (clsM16659Oo00oOo00o == null) {
            this.f16836O000oO000o.f16562OoO0OOoO0O.debug("No " + str + " class, get id error", new Object[0]);
            return;
        }
        try {
            Method declaredMethod = clsM16659Oo00oOo00o.getDeclaredMethod("getIdAndSetIntoJson", JSONObject.class, Context.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(clsM16659Oo00oOo00o.newInstance(), jSONObject, this.f16836O000oO000o.f16548O0oO0O0oO0);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "business_conversion_id";
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) {
        try {
            m16622oOoOoOoO("com.bytedance.applog.convert.ClickIdProvider", jSONObject);
        } catch (Throwable th) {
            this.f16836O000oO000o.f16562OoO0OOoO0O.debug("ClickId find error", th);
        }
        try {
            m16622oOoOoOoO("com.bytedance.applog.convert.IPIDProvider", jSONObject);
            return true;
        } catch (Throwable th2) {
            this.f16836O000oO000o.f16562OoO0OOoO0O.debug("IPID find error", th2);
            return true;
        }
    }
}
