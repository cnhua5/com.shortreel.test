package com.thinkup.core.common.no.m.o.n;

import com.thinkup.core.common.no.m.m00;
import com.thinkup.core.common.no.m.on0;
import java.net.ProtocolException;

/* loaded from: classes7.dex */
public final class mn {
    public static final int m = 308;
    public static final int n = 100;
    public static final int o = 307;
    public final on0 o0;
    public final String om;
    public final int oo;

    public mn(on0 on0Var, int i, String str) {
        this.o0 = on0Var;
        this.oo = i;
        this.om = str;
    }

    private static mn o(m00 m00Var) {
        return new mn(m00Var.m(), m00Var.n(), m00Var.o0());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.o0 == on0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.oo);
        if (this.om != null) {
            sb.append(' ');
            sb.append(this.om);
        }
        return sb.toString();
    }

    public static mn o(String str) throws ProtocolException, NumberFormatException {
        on0 on0Var;
        int i;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                on0Var = on0.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                on0Var = on0.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            on0Var = on0.HTTP_1_0;
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new mn(on0Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }
}
