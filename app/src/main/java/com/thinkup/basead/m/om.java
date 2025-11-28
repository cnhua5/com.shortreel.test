package com.thinkup.basead.m;

import com.thinkup.basead.m.n.n;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.n0m;
import com.thinkup.core.common.on.n0n;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.nn;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* loaded from: classes7.dex */
public class om {
    private static volatile om m = null;
    public static final String o = "om";

    private om() {
    }

    private static FileInputStream m(int i, String str) throws NoSuchAlgorithmException {
        return com.thinkup.core.common.res.o0.o(o0n.m().on()).o(i, nn.o(str));
    }

    public static om o() {
        if (m == null) {
            synchronized (om.class) {
                try {
                    if (m == null) {
                        m = new om();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private static boolean o(String str, InputStream inputStream) {
        return o(str, inputStream, 1);
    }

    private static void o(n0m n0mVar, List<n0o> list, n0n n0nVar) {
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            oom oomVar = new oom();
            oomVar.nn = n0nVar;
            TUAdRequest tUAdRequest = n0mVar.o;
            if (tUAdRequest != null) {
                oomVar.ooo = tUAdRequest.getChannelSource();
            }
            o(n0mVar.m, true, list.get(i), oomVar, null);
        }
    }

    public static void o(String str, ooo oooVar, oom oomVar, n.m mVar) {
        o(str, false, oooVar, oomVar, mVar);
    }

    public static void o(String str, boolean z, ooo oooVar, oom oomVar, n.m mVar) {
        new com.thinkup.basead.m.n.n(str, z, oooVar, oomVar).o(mVar);
    }

    public static boolean o(n0o n0oVar, oom oomVar) {
        return com.thinkup.basead.m.n.o0.o(n0oVar, oomVar);
    }

    public static boolean o(n0o n0oVar, int i, oon oonVar) {
        return com.thinkup.basead.m.n.o0.o(n0oVar, i, oonVar);
    }

    public static boolean o(String str, InputStream inputStream, int i) throws NoSuchAlgorithmException {
        if (str == null || inputStream == null) {
            return false;
        }
        return com.thinkup.core.common.res.o0.o(o0n.m().on()).o(i, nn.o(str), inputStream);
    }

    public static String o(int i, String str) throws NoSuchAlgorithmException {
        return com.thinkup.core.common.res.o0.o(o0n.m().on()).n(i, nn.o(str));
    }
}
