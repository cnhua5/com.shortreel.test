package com.thinkup.expressad.videocommon.m;

import android.text.TextUtils;
import com.thinkup.expressad.videocommon.m.on;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class m implements on.n {
    private static String o = "DownLoadH5SourceListener";
    private ConcurrentMap<String, m> m;
    private n0 n;
    private CopyOnWriteArrayList<on.o0> o0;
    private String om;
    private String oo;

    public m(ConcurrentMap<String, m> concurrentMap, n0 n0Var, on.o0 o0Var, String str, String str2) {
        CopyOnWriteArrayList<on.o0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.o0 = copyOnWriteArrayList;
        this.m = concurrentMap;
        this.n = n0Var;
        copyOnWriteArrayList.add(o0Var);
        this.oo = str;
        this.om = str2;
    }

    @Override // com.thinkup.expressad.videocommon.m.on.n
    public final void o() {
    }

    public final void o(on.o0 o0Var) {
        this.o0.add(o0Var);
    }

    @Override // com.thinkup.expressad.videocommon.m.on.n
    public final void o(String str, String str2) {
        String message;
        ConcurrentMap<String, m> concurrentMap;
        try {
            concurrentMap = this.m;
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
            try {
                message = e.getMessage();
            } catch (Throwable th) {
                th.getMessage();
                message = "";
            }
        }
        if (concurrentMap == null) {
            Iterator<on.o0> it = this.o0.iterator();
            while (it.hasNext()) {
                on.o0 next = it.next();
                if (next != null) {
                    next.o(str2, "mResDownloadingMap  is null");
                    this.o0.remove(next);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(this.om)) {
            this.m.remove(this.om);
        }
        if (!TextUtils.isEmpty(str)) {
            String strO = this.n.o(str2, str);
            if (TextUtils.isEmpty(strO)) {
                Iterator<on.o0> it2 = this.o0.iterator();
                while (it2.hasNext()) {
                    on.o0 next2 = it2.next();
                    if (next2 != null) {
                        next2.o(str2);
                        this.o0.remove(next2);
                    }
                }
                return;
            }
            message = "data save failed:".concat(String.valueOf(strO));
        } else {
            message = "response data is error";
        }
        Iterator<on.o0> it3 = this.o0.iterator();
        while (it3.hasNext()) {
            on.o0 next3 = it3.next();
            if (next3 != null) {
                next3.o(str2, message);
            }
        }
    }

    @Override // com.thinkup.expressad.videocommon.m.on.n
    public final void o(String str) {
        ConcurrentMap<String, m> concurrentMap;
        try {
            concurrentMap = this.m;
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
            try {
                str = e.getMessage();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        if (concurrentMap == null) {
            Iterator<on.o0> it = this.o0.iterator();
            while (it.hasNext()) {
                on.o0 next = it.next();
                if (next != null) {
                    next.o(this.oo, "mResDownloadingMap  is null");
                    this.o0.remove(next);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(this.om)) {
            this.m.remove(this.om);
        }
        Iterator<on.o0> it2 = this.o0.iterator();
        while (it2.hasNext()) {
            on.o0 next2 = it2.next();
            if (next2 != null) {
                next2.o(this.oo, str);
                this.o0.remove(next2);
            }
        }
    }
}
