package com.thinkup.expressad.foundation.on.om.on;

/* loaded from: classes7.dex */
public final class o {
    public static final int m = 1;
    public static final int m0 = 7;
    public static final int mm = 9;
    public static final int mn = 10;
    public static final int mo = 8;
    public static final int n = 2;
    public static final int n0 = 11;
    public static final int nm = 13;
    public static final int nn = 14;
    public static final int no = 12;
    public static final int o = -2;
    public static final int o0 = 3;
    public static final int o00 = 15;
    public static final int om = 5;
    public static final int on = 6;
    public static final int oo = 4;

    public static String o(com.thinkup.expressad.foundation.on.om.o.o oVar) {
        if (oVar == null) {
            return "Network error,Load failed";
        }
        try {
            int i = oVar.o;
            com.thinkup.expressad.foundation.on.om.om.n nVar = oVar.n;
            int i2 = nVar != null ? nVar.o : 0;
            if (i == -2) {
                return "Network is canceled";
            }
            if (i == 1) {
                return "Network error,Load failed";
            }
            if (i == 880023) {
                return "timeout";
            }
            if (i == 880041) {
                return "Network error,UnknownHostException";
            }
            if (i == 14) {
                return "Network error,I/O exception response null";
            }
            if (i == 15) {
                return "Network error,I/O exception contents null";
            }
            switch (i) {
                case 3:
                    return "Network error,timeout exception";
                case 4:
                    return "Network unknown error";
                case 5:
                    return "Network error,https is not work,please check your phone time";
                case 6:
                    return i2 != 0 ? "Network error,please check state code".concat(String.valueOf(i2)) : "Network error,please check ";
                case 7:
                    return i2 != 0 ? "The server returns an exception state code ".concat(String.valueOf(i2)) : "The server returns an exception ";
                case 8:
                    return "Cast exception, return data can't be casted correctly";
                case 9:
                case 12:
                    return "Network error,disconnected network exception";
                case 10:
                    return "Network error,socket timeout exception";
                case 11:
                    return "Network error,sslp exception";
                default:
                    return "Network error,I/O exception";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Network error,Load failed";
        }
    }
}
