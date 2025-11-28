package com.kwai.network.a;

import android.util.Log;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public class nd {
    public static boolean a = true;
    public static final md b = new od();
    public static final List<md> c = new CopyOnWriteArrayList();

    public static String a(Throwable th) {
        return Log.getStackTraceString(th);
    }

    public static String b(String str) {
        return str + " ";
    }

    public static void c(Throwable th) {
        a0 a0Var;
        if (th == null || (a0Var = (a0) ServiceManager.get(a0.class)) == null) {
            return;
        }
        a0Var.a(th);
    }

    public static void d(String str, String str2) {
        String strB = b(str2);
        if (c.isEmpty() && ld.b()) {
            try {
                b.a(a(str), strB);
            } catch (Exception unused) {
            }
        }
        for (md mdVar : c) {
            if (mdVar != null) {
                try {
                    mdVar.a(a(str), strB);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public static void e(String str, String str2) {
        if (str2.length() <= 4000) {
            b(str, str2);
        } else {
            b(str, str2.substring(0, 4000));
            e(str, str2.substring(4000));
        }
    }

    public static void f(String str, String str2) {
        String strB = b(str2);
        if (c.isEmpty() && ld.b()) {
            try {
                b.c(a(str), strB);
            } catch (Exception unused) {
            }
        }
        for (md mdVar : c) {
            if (mdVar != null) {
                try {
                    mdVar.c(a(str), strB);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public static void a(boolean z) {
        a = z || ld.b();
        List<md> list = c;
        list.clear();
        list.add(b);
    }

    public static void b(String str, String str2) {
        if (c.isEmpty() && ld.b()) {
            try {
                b.d(str, str2);
            } catch (Exception unused) {
            }
        }
        for (md mdVar : c) {
            if (mdVar != null) {
                try {
                    mdVar.d(str, str2);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public static void c(String str, String str2) {
        String strB = b(str2);
        if (c.isEmpty() && ld.b()) {
            try {
                b.b(a(str), strB);
            } catch (Exception unused) {
            }
        }
        for (md mdVar : c) {
            if (mdVar != null) {
                try {
                    mdVar.b(a(str), strB);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public static /* synthetic */ String a(String str) {
        return "KwaiAdSdk[" + str + "]: ";
    }

    public static void a(String str, String str2) {
        if (a && ld.b()) {
            e("KwaiAdSdk[" + str + "]: ", b(str2));
        }
    }

    public static void d(Throwable th) {
        if (th != null) {
            if (c.isEmpty() && ld.b()) {
                try {
                    b.a(th);
                } catch (Exception unused) {
                }
            }
            for (md mdVar : c) {
                if (mdVar != null) {
                    try {
                        mdVar.a(th);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        String strB = b(str2 + '\n' + Log.getStackTraceString(th));
        if (c.isEmpty() && ld.b()) {
            try {
                b.d(a(str), strB);
            } catch (Exception unused) {
            }
        }
        for (md mdVar : c) {
            if (mdVar != null) {
                try {
                    mdVar.d(a(str), strB);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public static void b(String str, String str2, Throwable th) {
        String strB = b(str2 + '\n' + Log.getStackTraceString(th));
        if (c.isEmpty() && ld.b()) {
            try {
                b.b(a(str), strB);
            } catch (Exception unused) {
            }
        }
        for (md mdVar : c) {
            if (mdVar != null) {
                try {
                    mdVar.b(a(str), strB);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public static void a(String str, Throwable th) {
        String strB = b(Log.getStackTraceString(th));
        if (c.isEmpty() && ld.b()) {
            try {
                b.c(a(str), strB);
            } catch (Exception unused) {
            }
        }
        for (md mdVar : c) {
            if (mdVar != null) {
                try {
                    mdVar.c(a(str), strB);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public static void b(Throwable th) {
        if (th != null) {
            if (c.isEmpty() && ld.b()) {
                try {
                    b.a(th);
                } catch (Exception unused) {
                }
            }
            for (md mdVar : c) {
                if (mdVar != null) {
                    try {
                        mdVar.a(th);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }
}
