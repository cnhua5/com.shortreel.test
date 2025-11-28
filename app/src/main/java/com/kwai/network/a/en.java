package com.kwai.network.a;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.webkit.ProxyConfig;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.j3;
import com.kwai.network.a.lt;
import com.kwai.network.a.n2;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes6.dex */
public class en {
    public static boolean b;
    public final Set<String> a = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(e3 e3Var) {
        w0[] w0VarArr;
        n1 n1Var;
        if (e3Var == null) {
            return;
        }
        p1[] p1VarArr = e3Var.b;
        if (p1VarArr != null) {
            for (p1 p1Var : p1VarArr) {
                if (p1Var != null && (n1Var = p1Var.b) != null) {
                    a(n1Var.a);
                }
            }
        }
        b2[] b2VarArr = e3Var.d;
        if (b2VarArr != null) {
            for (b2 b2Var : b2VarArr) {
                u1 u1Var = b2Var.a;
                if (u1Var != null) {
                    a(u1Var.c);
                }
                b1 b1Var = b2Var.f;
                if (b1Var != null) {
                    a(b1Var.d);
                }
                g1 g1Var = b2Var.b;
                if (g1Var != null) {
                    a(g1Var.d);
                }
                f1 f1Var = b2Var.c;
                if (f1Var != null) {
                    a(f1Var.b);
                }
                g2 g2Var = b2Var.e;
                if (g2Var != null) {
                    a(g2Var.d);
                }
                y0 y0Var = b2Var.d;
                if (y0Var != null && (w0VarArr = y0Var.b) != null) {
                    for (w0 w0Var : w0VarArr) {
                        a(w0Var.c);
                    }
                }
            }
        }
    }

    public final void a(@Nullable b3 b3Var) {
        if (b3Var == null) {
            return;
        }
        b3[] b3VarArr = b3Var.f;
        if (b3VarArr == null || b3VarArr.length <= 0) {
            a(b3Var.e);
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(b3Var);
        while (!linkedList.isEmpty()) {
            b3 b3Var2 = (b3) linkedList.removeFirst();
            if (b3Var2 != null) {
                int i = 0;
                while (true) {
                    b3[] b3VarArr2 = b3Var2.f;
                    if (i < b3VarArr2.length) {
                        b3 b3Var3 = b3VarArr2[i];
                        if (b3Var3 != null) {
                            b3[] b3VarArr3 = b3Var3.f;
                            if (b3VarArr3 == null || b3VarArr3.length <= 0) {
                                a(b3Var3.e);
                            } else {
                                linkedList.addLast(b3Var3);
                            }
                        }
                        i++;
                    }
                }
            }
        }
    }

    @WorkerThread
    public void a(@Nullable final e3 e3Var) {
        h0 h0Var;
        if (b && (h0Var = (h0) ServiceManager.get(h0.class)) != null) {
            h0Var.e().submit(new Runnable() { // from class: com.kwai.network.a.Oo00oƀOo00oરƀ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13165oOOoooOOoo.b(e3Var);
                }
            });
        }
    }

    public final void a(String str) {
        String scheme;
        if (TextUtils.isEmpty(str) || (scheme = Uri.parse(str).getScheme()) == null) {
            return;
        }
        if ((scheme.equalsIgnoreCase(ProxyConfig.MATCH_HTTP) || scheme.equalsIgnoreCase("https")) && !this.a.contains(str)) {
            try {
                b0 b0Var = (b0) ServiceManager.get(b0.class);
                if (b0Var != null && b0Var.get() != null) {
                    ((lt.a) b0Var.get()).a(str);
                }
                this.a.add(str);
            } catch (Exception unused) {
            }
        }
    }

    public final void a(@Nullable m0[] m0VarArr) {
        y1[] y1VarArr;
        j2 j2Var;
        if (m0VarArr == null) {
            return;
        }
        for (m0 m0Var : m0VarArr) {
            p0 p0Var = m0Var.n;
            if (p0Var != null) {
                a(p0Var.a);
            }
            x1 x1Var = m0Var.a;
            if (x1Var != null && (y1VarArr = x1Var.a) != null) {
                for (y1 y1Var : y1VarArr) {
                    m1 m1Var = y1Var.g;
                    if (m1Var != null && (j2Var = m1Var.b) != null) {
                        a(j2Var);
                    }
                }
            }
        }
    }

    public final void a(@Nullable j2 j2Var) {
        j3.b[] bVarArr;
        if (j2Var == null) {
            return;
        }
        w2 w2Var = j2Var.c;
        if (w2Var != null) {
            a(w2Var.a);
            a(w2Var.b);
            a(w2Var.d);
            a(w2Var.e);
        }
        n2 n2Var = j2Var.f;
        if (n2Var != null) {
            a(n2Var.a);
            n2.a[] aVarArr = n2Var.b;
            if (aVarArr != null) {
                for (n2.a aVar : aVarArr) {
                    if (aVar != null) {
                        a(aVar.b);
                    }
                }
            }
        }
        j3 j3Var = j2Var.b;
        if (j3Var == null || (bVarArr = j3Var.m) == null) {
            return;
        }
        for (j3.b bVar : bVarArr) {
            if (bVar != null) {
                a(bVar.b);
            }
        }
    }
}
