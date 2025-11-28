package com.bytedance.sdk.openadsdk.core.widget.fxn;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.openadsdk.ckl.fxn.fxn;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class bh implements mve.fxn {
    private long ax;
    private boolean ci;
    float ckl;
    float dgx;
    Context fxn;
    int hie;
    WebView hm;
    boolean je;
    String jq;
    jz kg;
    private final boolean mve;
    float mvp;
    float rlu;
    boolean rmu;

    /* renamed from: sg */
    boolean f20169sg;
    boolean tw;
    long ud;
    long xdg;
    float zu;
    private final Handler ke = new mve(zu.kg().getLooper(), this);
    String gff = "landingpage";
    int bh = 0;
    private final String zn = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String ggo = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    fxn bx = new fxn() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.bh.1
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.bh.fxn
        public void fxn() {
            bh bhVar = bh.this;
            bhVar.tw = true;
            bhVar.bh();
            bh bhVar2 = bh.this;
            bhVar2.fxn(2, bhVar2.jq, bhVar2.hie);
        }
    };
    GestureDetector uhw = new GestureDetector(rmu.fxn(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.bh.2
        public AnonymousClass2() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            bh.this.rmu = true;
            return false;
        }
    });
    int rb = rmu.hm().rns();
    Map<Integer, Long> dx = new HashMap();
    Map<Integer, Float> ums = new HashMap();
    Map<Integer, Long> iwp = new HashMap();
    List<Integer> jz = new ArrayList();

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.fxn.bh$1 */
    public class AnonymousClass1 implements fxn {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.bh.fxn
        public void fxn() {
            bh bhVar = bh.this;
            bhVar.tw = true;
            bhVar.bh();
            bh bhVar2 = bh.this;
            bhVar2.fxn(2, bhVar2.jq, bhVar2.hie);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.fxn.bh$2 */
    public class AnonymousClass2 extends GestureDetector.SimpleOnGestureListener {
        public AnonymousClass2() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            bh.this.rmu = true;
            return false;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.fxn.bh$3 */
    public class AnonymousClass3 implements ViewTreeObserver.OnWindowFocusChangeListener {
        public AnonymousClass3() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(boolean z) {
            if (!z) {
                bh bhVar = bh.this;
                if (!bhVar.tw) {
                    bhVar.bh();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - bh.this.ax >= 50) {
                        bh bhVar2 = bh.this;
                        bhVar2.fxn(3, bhVar2.jq, bhVar2.hie);
                        bh.this.ax = jElapsedRealtime;
                        return;
                    }
                    return;
                }
                bhVar.tw = false;
            }
            if (z) {
                bh.this.tw();
                bh bhVar3 = bh.this;
                bhVar3.dx.put(Integer.valueOf(bhVar3.hie), Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
    }

    public interface fxn {
        void fxn();
    }

    public bh(WebView webView, jz jzVar, Context context, boolean z) {
        this.kg = jzVar;
        this.hm = webView;
        this.fxn = context;
        this.mve = z;
    }

    @MainThread
    public void bh() {
        if (this.ums.get(Integer.valueOf(this.hie)) != null) {
            return;
        }
        float height = this.hm.getHeight() / wc.kg(this.fxn, this.hm.getContentHeight());
        if (height < 0.0f || height > 1.0f) {
            height = 0.0f;
        }
        this.ums.put(Integer.valueOf(this.hie), Float.valueOf(height));
    }

    private void hm(String str) {
        if (sg()) {
            return;
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(this.kg, new fxn.C0174fxn().fxn(this.jq).kg(Uri.decode(str)).fxn(), this.gff);
    }

    private boolean rb() {
        try {
            int i = this.hie;
            if (i != 2 && i != 3) {
                return false;
            }
            if (Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.jq)) {
                return true;
            }
            return Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.jq);
        } catch (Throwable th) {
            dx.gff("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    private boolean sg() {
        int i = this.bh + 1;
        this.bh = i;
        if (i > this.rb) {
            return true;
        }
        return ("landingpage".equals(this.gff) || "landingpage_endcard".equals(this.gff) || "landingpage_split_screen".equals(this.gff) || "landingpage_direct".equals(this.gff) || "landingpage_split_ceiling".equals(this.gff)) ? false : true;
    }

    public void tw() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.hm.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
            this.hie = currentIndex + 1;
            if (this.mve) {
                this.hie = currentIndex + 2;
            }
        }
    }

    public void gff(String str) {
        if (this.f20169sg) {
            this.je = true;
        }
        if (this.hie == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int iIndexOf = str.indexOf("query=") + 6;
            int iIndexOf2 = str.indexOf("&", iIndexOf);
            if (iIndexOf < 0 || iIndexOf2 >= str.length() || iIndexOf2 <= iIndexOf) {
                return;
            }
            hm(str.substring(iIndexOf, iIndexOf2));
        }
    }

    public void kg(String str) {
        this.jq = str;
        tw();
        this.dx.put(Integer.valueOf(this.hie), Long.valueOf(SystemClock.elapsedRealtime()));
        this.iwp.put(Integer.valueOf(this.hie), Long.valueOf(SystemClock.elapsedRealtime()));
        this.ci = rb();
    }

    public void fxn(String str) {
        this.gff = str;
    }

    public void fxn() {
        kg(this.hie);
    }

    public void fxn(int i) {
        float height = (i + this.hm.getHeight()) / wc.kg(this.fxn, this.hm.getContentHeight());
        Float f = this.ums.get(Integer.valueOf(this.hie));
        if (height > (f == null ? 0.0f : f.floatValue())) {
            this.ums.put(Integer.valueOf(this.hie), Float.valueOf(height));
        }
    }

    public void kg() {
        this.hm.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.fxn.bh.3
            public AnonymousClass3() {
            }

            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z) {
                if (!z) {
                    bh bhVar = bh.this;
                    if (!bhVar.tw) {
                        bhVar.bh();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - bh.this.ax >= 50) {
                            bh bhVar2 = bh.this;
                            bhVar2.fxn(3, bhVar2.jq, bhVar2.hie);
                            bh.this.ax = jElapsedRealtime;
                            return;
                        }
                        return;
                    }
                    bhVar.tw = false;
                }
                if (z) {
                    bh.this.tw();
                    bh bhVar3 = bh.this;
                    bhVar3.dx.put(Integer.valueOf(bhVar3.hie), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void hm() {
        if (sg()) {
            return;
        }
        com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVarFxn = new fxn.C0174fxn().fxn(this.jq).fxn(this.hie).hm(this.dgx).rb(this.mvp).bh(this.ckl).sg(this.ud).fxn();
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = fxnVarFxn;
        this.ke.sendMessageDelayed(messageObtain, 20L);
    }

    private void kg(int i) {
        if (sg() || this.jz.contains(Integer.valueOf(i))) {
            return;
        }
        this.jz.add(Integer.valueOf(i));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.hm.gff.kg(this.kg, new fxn.C0174fxn().fxn(this.jq).fxn(this.hie).hie(jElapsedRealtime - (this.iwp.get(Integer.valueOf(i)) != null ? r6.longValue() : jElapsedRealtime)).fxn(), this.gff);
    }

    public fxn gff() {
        return this.bx;
    }

    private void gff(int i) {
        if (sg()) {
            return;
        }
        bh();
        this.f20169sg = true;
        com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVarFxn = new fxn.C0174fxn().fxn(this.jq).fxn(this.hie).fxn(this.dgx).kg(this.mvp).gff(this.ud).gff(i).fxn();
        try {
            if (this.ci) {
                WebView.HitTestResult hitTestResult = this.hm.getHitTestResult();
                fxnVarFxn.fxn(hitTestResult.getExtra());
                fxnVarFxn.fxn(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 200;
        messageObtain.obj = fxnVarFxn;
        this.ke.sendMessageDelayed(messageObtain, 100L);
    }

    public void fxn(MotionEvent motionEvent) {
        this.uhw.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.dgx = motionEvent.getX();
            this.mvp = motionEvent.getY();
            this.xdg = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            gff(2);
        } else {
            this.ud = SystemClock.elapsedRealtime() - this.xdg;
            if (kg(motionEvent)) {
                hm();
            } else {
                gff(1);
            }
        }
    }

    private boolean kg(MotionEvent motionEvent) {
        this.rlu = motionEvent.getX();
        float y = motionEvent.getY();
        this.zu = y;
        float f = this.mvp;
        if (y - f == 0.0f) {
            return false;
        }
        this.ckl = y - f;
        return true;
    }

    public void fxn(int i, String str, int i2) {
        if (sg()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.dx.get(Integer.valueOf(i2));
        long jLongValue = l != null ? l.longValue() : jElapsedRealtime;
        Float f = this.ums.get(Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.hm.gff.gff(this.kg, new fxn.C0174fxn().fxn(str).fxn(i2).tw(jElapsedRealtime - jLongValue).jq(f == null ? 0.0f : f.floatValue()).kg(i).fxn(), this.gff);
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        int i = message.what;
        com.bytedance.sdk.openadsdk.ckl.fxn.fxn fxnVar = (com.bytedance.sdk.openadsdk.ckl.fxn.fxn) message.obj;
        if (i == 100) {
            fxnVar.hm(this.rmu ? 2 : 1);
            com.bytedance.sdk.openadsdk.hm.gff.hm(this.kg, fxnVar, this.gff);
            this.rmu = false;
        } else if (i == 200) {
            if (this.je) {
                fxn(1, fxnVar.gff(), fxnVar.hm());
            }
            fxnVar.gff(this.je ? 1 : 0);
            com.bytedance.sdk.openadsdk.hm.gff.rb(this.kg, fxnVar, this.gff);
            this.f20169sg = false;
            this.je = false;
        }
    }
}
