package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwai.network.library.base.constants.CleanablePaths;
import java.lang.reflect.Field;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public class px extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002005;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "RecoverTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("try to recover failed. t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    public final void a(String str) {
        String str2 = "init-RecoverTask";
        nd.d(str2, "clean path:" + str + " result:" + l8.a(str));
    }

    @Override // com.kwai.network.a.bx
    public void a(Context context) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        nd.d("init-RecoverTask", "RecoverTask start");
        try {
            for (Field field : CleanablePaths.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(CleanablePaths.INSTANCE);
                if (obj instanceof String) {
                    a((String) obj);
                }
            }
        } catch (Exception e) {
            nd.b(e);
        }
        try {
            for (Field field2 : CleanablePaths.SharedPreferencePath.class.getDeclaredFields()) {
                field2.setAccessible(true);
                Object obj2 = field2.get(CleanablePaths.INSTANCE);
                if (obj2 instanceof String) {
                    a(context.getFilesDir().getParent() + "/shared_prefs/" + obj2 + ".xml");
                }
            }
        } catch (Exception e2) {
            nd.b(e2);
        }
    }
}
