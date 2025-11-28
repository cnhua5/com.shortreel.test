package p253oOO00oOO00;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: oOO00ʮoOO00ࢣʮ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O000oO000o implements InvocationHandler {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f18037oOooOoOooO;

    public O000oO000o(Object obj) {
        this.f18037oOooOoOooO = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        name.getClass();
        switch (name) {
            case "cancelToast":
            case "enqueueToastEx":
            case "enqueueToast":
                objArr[0] = "android";
                break;
        }
        return method.invoke(this.f18037oOooOoOooO, objArr);
    }
}
