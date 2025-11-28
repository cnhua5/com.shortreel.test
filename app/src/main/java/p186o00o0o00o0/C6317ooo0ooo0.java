package p186o00o0o00o0;

import android.app.Activity;
import com.bytedance.applog.exposure.ViewExposureManager;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: o00o0Ʃo00o0శƩ.ooo0ȇooo0एȇ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6317ooo0ooo0 extends Lambda implements Function2 {
    public final /* synthetic */ ViewExposureManager a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6317ooo0ooo0(ViewExposureManager viewExposureManager) {
        super(2);
        this.a = viewExposureManager;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        WeakHashMap weakHashMap;
        Activity activity = (Activity) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (activity != null && (weakHashMap = (WeakHashMap) this.a.a.get(activity)) != null) {
            Intrinsics.checkExpressionValueIsNotNull(weakHashMap, "activitiesMap[activity] …erActivityStoppedCallback");
            Iterator it = weakHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C6289oOoOOoOoOO c6289oOoOOoOoOO = (C6289oOoOOoOoOO) ((Map.Entry) it.next()).getValue();
                if (c6289oOoOOoOoOO != null) {
                    EnumC6320oooooooooo enumC6320oooooooooo = c6289oOoOOoOoOO.f16800oOoOoOoO;
                    EnumC6320oooooooooo enumC6320oooooooooo2 = EnumC6320oooooooooo.NOT_EXPOSURE;
                    if (enumC6320oooooooooo != enumC6320oooooooooo2) {
                        enumC6320oooooooooo2 = zBooleanValue ? EnumC6320oooooooooo.RESUME_FORM_BACK : EnumC6320oooooooooo.RESUME_FORM_PAGE;
                    }
                    c6289oOoOOoOoOO.f16800oOoOoOoO = enumC6320oooooooooo2;
                    c6289oOoOOoOoOO.f16802oOooooOooo = false;
                    c6289oOoOOoOoOO.f16799oOOoooOOoo = 0L;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
