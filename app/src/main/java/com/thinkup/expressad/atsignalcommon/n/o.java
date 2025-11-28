package com.thinkup.expressad.atsignalcommon.n;

import com.thinkup.core.common.n.mo;
import com.thinkup.expressad.atsignalcommon.n.n;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class o extends Exception {
    private static final long o = 1;
    private List<n.m.o> m;

    private o(String str) {
        super(str);
        this.m = new ArrayList();
    }

    private void o(n.m.o oVar) {
        this.m.add(oVar);
    }

    @Override // java.lang.Throwable
    public final String toString() throws SecurityException {
        StringBuilder sb = new StringBuilder();
        for (n.m.o oVar : this.m) {
            sb.append(oVar.toString());
            sb.append(";");
            try {
                int i = 0;
                if (oVar.getCause() instanceof NoSuchFieldException) {
                    Field[] declaredFields = oVar.o().getDeclaredFields();
                    sb.append(oVar.o().getName());
                    sb.append(mo.on0);
                    sb.append(oVar.n());
                    sb.append(";");
                    while (i < declaredFields.length) {
                        sb.append(declaredFields[i].getName());
                        sb.append("/");
                        i++;
                    }
                } else if (oVar.getCause() instanceof NoSuchMethodException) {
                    Method[] declaredMethods = oVar.o().getDeclaredMethods();
                    sb.append(oVar.o().getName());
                    sb.append("->");
                    sb.append(oVar.m());
                    sb.append(";");
                    while (i < declaredMethods.length) {
                        if (oVar.m().equals(declaredMethods[i].getName())) {
                            sb.append(declaredMethods[i].toGenericString());
                            sb.append("/");
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            sb.append("@@@@");
        }
        return sb.toString();
    }

    private void o(List<n.m.o> list) {
        this.m.addAll(list);
    }

    private List<n.m.o> o() {
        return this.m;
    }

    private static o o(o oVar, o oVar2) {
        if (oVar == null) {
            return oVar2;
        }
        if (oVar2 == null) {
            return oVar;
        }
        o oVar3 = new o(oVar.getMessage() + ";" + oVar2.getMessage());
        oVar3.o(oVar.m);
        oVar3.o(oVar2.m);
        return oVar3;
    }
}
