package com.thinkup.expressad.foundation.on.n;

import android.util.Log;
import com.thinkup.expressad.foundation.m0.oo0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class om {
    private static final String o = "TUDirManager";
    private static om o0;
    private m m;
    private ArrayList<o> n = new ArrayList<>();

    public static final class o {
        public File m;
        public n o;

        public o(n nVar, File file) {
            this.o = nVar;
            this.m = file;
        }
    }

    private om(m mVar) {
        this.m = mVar;
    }

    public static String m(n nVar) {
        File fileO = o(nVar);
        if (fileO != null) {
            return fileO.getAbsolutePath();
        }
        return null;
    }

    public static synchronized void o(m mVar) {
        if (o0 == null) {
            o0 = new om(mVar);
        }
    }

    public final boolean m() {
        return o(this.m.o());
    }

    public static synchronized om o() {
        try {
            if (o0 == null && com.thinkup.expressad.foundation.m.m.n().oo() != null) {
                oo0.o(com.thinkup.expressad.foundation.m.m.n().oo());
            }
            if (o0 == null) {
                Log.e(o, "mDirectoryManager == null");
            }
        } catch (Throwable th) {
            throw th;
        }
        return o0;
    }

    public static File o(n nVar) {
        try {
            if (o() == null || o().n == null || o().n.size() <= 0) {
                return null;
            }
            Iterator<o> it = o().n.iterator();
            while (it.hasNext()) {
                o next = it.next();
                if (next.o.equals(nVar)) {
                    return next.m;
                }
            }
            return null;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private boolean o(com.thinkup.expressad.foundation.on.n.o oVar) {
        String strM;
        com.thinkup.expressad.foundation.on.n.o oVarN = oVar.n();
        if (oVarN == null) {
            strM = oVar.m();
        } else {
            File fileO = o(oVarN.o());
            if (fileO == null) {
                return false;
            }
            strM = fileO.getAbsolutePath() + File.separator + oVar.m();
        }
        File file = new File(strM);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.n.add(new o(oVar.o(), file));
        List<com.thinkup.expressad.foundation.on.n.o> listO0 = oVar.o0();
        if (listO0 != null) {
            Iterator<com.thinkup.expressad.foundation.on.n.o> it = listO0.iterator();
            while (it.hasNext()) {
                if (!o(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
