package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;

/* loaded from: classes6.dex */
public class gr implements g0 {
    @Override // com.kwai.network.a.g0
    public int a(@NonNull j0 j0Var, int i) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(j0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.d;
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i;
    }

    @Nullable
    public final AllianceSwitchModel.SwitchItemModel e(String str) {
        fr frVar = fr.b;
        if (frVar.a.containsKey(str)) {
            return frVar.a.get(str);
        }
        return null;
    }

    @Override // com.kwai.network.a.g0
    public long a(@NonNull j0 j0Var, long j) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(j0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.d;
            if (obj instanceof Long) {
                return ((Long) obj).longValue();
            }
        }
        if (switchItemModelE != null) {
            if (switchItemModelE.d instanceof Integer) {
                return ((Integer) r3).intValue();
            }
        }
        return j;
    }

    @Override // com.kwai.network.a.g0
    @Nullable
    public String a(@NonNull j0 j0Var, @Nullable String str) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(j0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.d;
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return str;
    }

    @Override // com.kwai.network.a.g0
    public boolean a(@NonNull j0 j0Var, boolean z) {
        AllianceSwitchModel.SwitchItemModel switchItemModelE = e(j0Var.a());
        if (switchItemModelE != null) {
            Object obj = switchItemModelE.d;
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    @Override // com.kwai.network.a.g0
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(@androidx.annotation.NonNull com.kwai.network.a.j0 r3, @androidx.annotation.NonNull java.lang.reflect.Type r4, @androidx.annotation.Nullable T r5) {
        /*
            r2 = this;
            java.lang.String r3 = r3.a()
            com.kwai.network.library.switchconfig.model.AllianceSwitchModel$SwitchItemModel r3 = r2.e(r3)
            if (r3 == 0) goto L4d
            java.lang.Object r0 = r3.d
            boolean r0 = r0 instanceof org.json.JSONObject
            if (r0 != 0) goto L11
            goto L4d
        L11:
            java.lang.Object r0 = r3.e     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L29
            boolean r1 = r4 instanceof java.lang.Class     // Catch: java.lang.Exception -> L4d
            if (r1 == 0) goto L29
            r1 = r4
            java.lang.Class r1 = (java.lang.Class) r1     // Catch: java.lang.Exception -> L4d
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> L4d
            boolean r0 = r1.isAssignableFrom(r0)     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L29
            java.lang.Object r5 = r3.e     // Catch: java.lang.Exception -> L4d
            goto L4d
        L29:
            java.lang.Object r0 = r3.d     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L48
            boolean r0 = r0 instanceof org.json.JSONObject     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L48
            java.lang.Class r4 = (java.lang.Class) r4     // Catch: java.lang.Exception -> L4d
            java.lang.Object r4 = r4.newInstance()     // Catch: java.lang.Exception -> L4d
            boolean r0 = r4 instanceof com.kwai.network.a.z8     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L48
            r0 = r4
            com.kwai.network.a.z8 r0 = (com.kwai.network.a.z8) r0     // Catch: java.lang.Exception -> L4d
            java.lang.Object r1 = r3.d     // Catch: java.lang.Exception -> L4d
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Exception -> L4d
            r0.parseJson(r1)     // Catch: java.lang.Exception -> L4d
            r3.e = r4     // Catch: java.lang.Exception -> L4d
            goto L49
        L48:
            r4 = 0
        L49:
            if (r4 != 0) goto L4c
            goto L4d
        L4c:
            return r4
        L4d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.gr.a(com.kwai.network.a.j0, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
