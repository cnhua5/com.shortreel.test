package com.kwai.network.a;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public abstract class e {
    public abstract e a(a aVar);

    public Object clone() {
        return (e) super.clone();
    }

    public String toString() throws SecurityException, IllegalArgumentException {
        StringBuilder sb;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            f.a((String) null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            e = e;
            sb = new StringBuilder();
            sb.append("Error printing proto: ");
            sb.append(e.getMessage());
            return sb.toString();
        } catch (InvocationTargetException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("Error printing proto: ");
            sb.append(e.getMessage());
            return sb.toString();
        }
    }
}
