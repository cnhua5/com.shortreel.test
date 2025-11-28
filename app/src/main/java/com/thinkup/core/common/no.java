package com.thinkup.core.common;

import android.content.Context;
import android.os.Handler;
import com.thinkup.core.common.on.mnm;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public abstract class no<T extends mnm> {
    protected Context o0;
    final String o = getClass().getSimpleName();
    ArrayList<T> m = new ArrayList<>();
    private final AtomicBoolean on = new AtomicBoolean(false);
    Runnable om = new Runnable() { // from class: com.thinkup.core.common.no.1
        @Override // java.lang.Runnable
        public final void run() {
            no.this.on.set(false);
            no.this.o(true);
        }
    };
    String n = com.thinkup.core.common.n.o0n.m().o00();
    protected final Handler oo = com.thinkup.core.common.ooo.m.m.o().o(9);

    public no(Context context) {
        this.o0 = context.getApplicationContext();
    }

    public abstract void o(List<T> list);

    public final synchronized void o(T t, boolean z) {
        Handler handler;
        if (!com.thinkup.core.common.n.o0n.m().o()) {
            this.m.add(t);
            return;
        }
        boolean z2 = true;
        if (z) {
            this.m.add(t);
            o(true);
            return;
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.o0).m(this.n);
        if (!this.on.compareAndSet(false, true)) {
            z2 = false;
        } else if (mVarM.o0o0() > 0 && (handler = this.oo) != null) {
            handler.removeCallbacks(this.om);
            this.oo.postDelayed(this.om, mVarM.o0o0());
            z2 = false;
        }
        this.m.add(t);
        o(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(boolean z) {
        Handler handler;
        try {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.m);
                if (arrayList.size() > 0) {
                    o(arrayList);
                }
                this.m.clear();
            } else {
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(this.o0).m(this.n);
                ArrayList arrayList2 = new ArrayList();
                if (this.m.size() >= mVarM.o00m()) {
                    for (int iO00m = mVarM.o00m() - 1; iO00m >= 0; iO00m--) {
                        arrayList2.add(this.m.get(iO00m));
                        this.m.remove(iO00m);
                    }
                    if (arrayList2.size() > 0) {
                        o(arrayList2);
                    }
                }
            }
            if (this.m.isEmpty() && (handler = this.oo) != null) {
                handler.removeCallbacks(this.om);
                this.on.set(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
