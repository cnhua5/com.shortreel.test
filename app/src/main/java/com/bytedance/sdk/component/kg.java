package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import com.bytedance.sdk.component.fxn;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class kg {
    private static final Object fxn = new Object();

    @GuardedBy("sLock")
    private static final LinkedList<Runnable> gff = new LinkedList<>();
    private static Object hm = new Object();

    @GuardedBy("sLock")
    private static volatile Handler kg;

    public static class fxn extends Handler {
        public fxn(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    kg.gff();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    public static void gff() {
        LinkedList linkedList;
        synchronized (hm) {
            try {
                synchronized (fxn) {
                    LinkedList<Runnable> linkedList2 = gff;
                    linkedList = (LinkedList) linkedList2.clone();
                    linkedList2.clear();
                    kg().removeMessages(1);
                }
                if (linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Handler kg() {
        Handler handler;
        if (kg != null) {
            return kg;
        }
        synchronized (fxn) {
            try {
                if (kg == null) {
                    fxn.InterfaceC0157fxn interfaceC0157fxn = com.bytedance.sdk.component.fxn.fxn;
                    HandlerThread safeHandlerThread = interfaceC0157fxn != null ? interfaceC0157fxn.getSafeHandlerThread("queued-work-looper", -2) : null;
                    if (safeHandlerThread == null) {
                        safeHandlerThread = new HandlerThread("queued-work-looper", -2);
                        safeHandlerThread.start();
                    }
                    kg = new fxn(safeHandlerThread.getLooper());
                }
                handler = kg;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static void fxn(Runnable runnable, boolean z) {
        try {
            Handler handlerKg = kg();
            synchronized (fxn) {
                try {
                    gff.add(runnable);
                    if (z) {
                        handlerKg.sendEmptyMessageDelayed(1, 100L);
                    } else {
                        handlerKg.sendEmptyMessage(1);
                    }
                } finally {
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }
}
