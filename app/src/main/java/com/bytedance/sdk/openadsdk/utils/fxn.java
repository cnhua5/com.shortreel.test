package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class fxn implements Application.ActivityLifecycleCallbacks {
    public static boolean fxn = false;
    public static long gff;
    public static long kg;
    private final hm jq;
    private final hm tw;
    private volatile WeakReference<Activity> zu;
    private final AtomicBoolean hm = new AtomicBoolean(false);
    private final RunnableC0230fxn rb = new RunnableC0230fxn();
    private final bh bh = new bh();

    /* renamed from: sg, reason: collision with root package name */
    private final rb f20210sg = new rb();
    private int hie = 0;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.fxn>> dgx = new CopyOnWriteArrayList<>();
    private HandlerThread mvp = null;
    private Handler rlu = null;
    private final LinkedList<Activity> ckl = new LinkedList<>();

    public class bh implements Runnable {
        public bh() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.zu.kg().removeMessages(1001);
            com.bytedance.sdk.openadsdk.core.rmu.fxn();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.fxn$fxn, reason: collision with other inner class name */
    public static class RunnableC0230fxn implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            yws.gff(new com.bytedance.sdk.component.tw.tw("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.fxn.fxn.1
                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    public static class gff extends hm {
        private gff() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.fxn.hm, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.utils.rb.fxn();
        }
    }

    public static class hm implements Runnable {
        private hm() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.hm.fxn.zu zuVarIg = com.bytedance.sdk.openadsdk.core.settings.rlu.jt().ig();
            if (zuVarIg == null || zuVarIg.fxn() || !com.bytedance.sdk.component.utils.je.tw(com.bytedance.sdk.openadsdk.core.rmu.fxn())) {
                return;
            }
            com.bytedance.sdk.openadsdk.hm.fxn.hm.fxn(com.bytedance.sdk.openadsdk.core.mvp.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn()));
        }
    }

    public static class kg extends hm {
        private kg() {
            super();
        }

        @Override // com.bytedance.sdk.openadsdk.utils.fxn.hm, java.lang.Runnable
        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.bh.kg.fxn().kg();
            com.bytedance.sdk.openadsdk.utils.rb.kg();
        }
    }

    public class rb implements Runnable {
        public rb() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler handlerKg = com.bytedance.sdk.openadsdk.core.zu.kg();
                Message messageObtain = Message.obtain(handlerKg, fxn.this.rb);
                messageObtain.what = 1001;
                handlerKg.sendMessageDelayed(messageObtain, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            }
        }
    }

    public class sg implements Runnable {
        private long gff;
        private boolean hm;
        private long kg;

        public sg(long j, long j2, boolean z) {
            this.kg = j;
            this.gff = j2;
            this.hm = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.hm) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn(this.kg / 1000, this.gff / 1000);
            }
            fxn.this.hm();
        }
    }

    public fxn() {
        this.tw = new kg();
        this.jq = new gff();
        gff();
    }

    private void gff() {
        this.mvp = com.bytedance.sdk.component.utils.tw.fxn("lifecycle", 10);
        this.rlu = new Handler(this.mvp.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm() {
        com.bytedance.sdk.openadsdk.hm.fxn.fxn.fxn();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.ckl.addFirst(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.dgx != null && this.dgx.size() > 0) {
            Iterator<WeakReference<com.bytedance.sdk.component.adexpress.fxn>> it = this.dgx.iterator();
            while (it.hasNext()) {
                WeakReference<com.bytedance.sdk.component.adexpress.fxn> next = it.next();
                if (next != null && next.get() != null) {
                    try {
                        next.get().fxn(activity);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.zu != null && this.zu.get() == activity) {
            this.zu = null;
        }
        this.ckl.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i = this.hie - 1;
        this.hie = i;
        if (i < 0) {
            this.hie = 0;
        }
        if (ApmHelper.isIsInit()) {
            fxn(this.f20210sg);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        fxn(this.bh);
        if (!fxn) {
            kg = System.currentTimeMillis();
            fxn = true;
        }
        this.zu = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        Window window;
        try {
            if (wc.kg() && (window = activity.getWindow()) != null) {
                final View decorView = window.getDecorView();
                decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.fxn.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                        if (wc.hm(activity)) {
                            wc.fxn(true);
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                    }
                });
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.dx.fxn("TTAD.ActivityLifecycle", th);
        }
        this.hie++;
        if (this.hm.get()) {
            this.rlu.removeCallbacks(this.jq);
            this.rlu.removeCallbacks(this.tw);
            fxn(this.jq);
        }
        this.hm.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.hie <= 0) {
            this.hm.set(true);
        }
        if (fxn()) {
            fxn = false;
            com.bytedance.sdk.openadsdk.core.zu.kg.set(false);
            gff = System.currentTimeMillis();
            this.rlu.removeCallbacks(this.jq);
            this.rlu.removeCallbacks(this.tw);
            fxn(this.tw);
        }
        fxn(new sg(kg, gff, fxn()));
    }

    private void fxn(Runnable runnable) {
        if (!this.mvp.isAlive()) {
            gff();
        }
        this.rlu.postDelayed(runnable, 1000L);
    }

    public boolean kg(com.bytedance.sdk.component.adexpress.fxn fxnVar) {
        return this.dgx.remove(new WeakReference(fxnVar));
    }

    public Activity kg() {
        if (this.ckl.isEmpty()) {
            return null;
        }
        return this.ckl.getFirst();
    }

    public void fxn(com.bytedance.sdk.component.adexpress.fxn fxnVar) {
        this.dgx.add(new WeakReference<>(fxnVar));
    }

    public boolean fxn() {
        return this.hm.get();
    }

    public boolean fxn(boolean z) {
        Activity activity;
        Window window;
        return (this.zu == null || (activity = this.zu.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }
}
