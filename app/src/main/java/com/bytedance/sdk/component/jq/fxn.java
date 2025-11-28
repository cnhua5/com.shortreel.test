package com.bytedance.sdk.component.jq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.jq;
import com.bytedance.sdk.component.utils.mve;
import com.bytedance.sdk.component.utils.zn;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class fxn extends gff implements mve.fxn {
    private final Context bh;
    private long dgx;
    private View.OnTouchListener dx;
    private final int gff;
    private final List<Integer> hm;
    private float je;
    private final int kg;
    private long mvp;
    private final int rb;
    private int rlu;
    private float rmu;

    /* renamed from: sg, reason: collision with root package name */
    private volatile float f20008sg;
    private volatile float tw;
    private String ud;
    private boolean xdg;
    private float jq = -1.0f;
    private float hie = -1.0f;
    private final Handler ckl = new mve(jq.fxn().getLooper(), this);
    InterfaceC0158fxn fxn = new InterfaceC0158fxn() { // from class: com.bytedance.sdk.component.jq.fxn.1
        @Override // com.bytedance.sdk.component.jq.fxn.InterfaceC0158fxn
        public void fxn() {
            if (fxn.this.jq == -1.0f && fxn.this.hie == -1.0f && fxn.this.mvp == -1) {
                float unused = fxn.this.jq;
                float unused2 = fxn.this.hie;
                fxn fxnVar = fxn.this;
                fxnVar.jq = fxnVar.f20008sg;
                fxn fxnVar2 = fxn.this;
                fxnVar2.hie = fxnVar2.tw;
                fxn fxnVar3 = fxn.this;
                fxnVar3.mvp = fxnVar3.dgx;
                fxn.this.xdg = true;
            }
            float unused3 = fxn.this.jq;
            float unused4 = fxn.this.hie;
        }

        @Override // com.bytedance.sdk.component.jq.fxn.InterfaceC0158fxn
        public void fxn(int i) {
            fxn.this.rlu = i;
            fxn.this.kg();
        }
    };
    private int ums = -1;
    private final List<Integer> zu = new ArrayList();

    /* renamed from: com.bytedance.sdk.component.jq.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0158fxn {
        void fxn();

        void fxn(int i);
    }

    public fxn(Context context, int i, int i2, List<Integer> list, int i3) {
        this.bh = context;
        if (i == -1) {
            this.kg = zn.fxn(context);
        } else {
            this.kg = zn.fxn(context, i);
        }
        this.gff = zn.fxn(context, i2);
        this.hm = list;
        this.rb = i3;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        fxn fxnVar;
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.dgx = SystemClock.elapsedRealtime();
        this.f20008sg = x;
        this.tw = y;
        if (action == 0) {
            fxnVar = this;
            fxnVar.rmu = x;
            fxnVar.je = y;
        } else if (action != 1) {
            fxnVar = this;
        } else {
            fxnVar = this;
            if (fxnVar.fxn(x, y, this.rmu, this.je, this.bh)) {
                int iFxn = fxn(fxnVar.f20008sg, fxnVar.tw, fxnVar.dgx);
                boolean zContains = fxnVar.zu.contains(Integer.valueOf(fxnVar.rlu));
                fxn(view, motionEvent, iFxn, !zContains);
                if (!zContains) {
                    fxnVar.zu.add(Integer.valueOf(fxnVar.rlu));
                }
                if (iFxn == 0) {
                    motionEvent.setAction(3);
                }
            }
        }
        View.OnTouchListener onTouchListener = fxnVar.dx;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg() {
        this.jq = -1.0f;
        this.hie = -1.0f;
        this.mvp = -1L;
    }

    @Override // com.bytedance.sdk.component.jq.gff
    public void fxn(View.OnTouchListener onTouchListener) {
        this.dx = onTouchListener;
    }

    public InterfaceC0158fxn fxn() {
        return this.fxn;
    }

    private void fxn(View view, MotionEvent motionEvent, int i, boolean z) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        jSONObject.put("is_interceptor", i == 0 ? 1 : 0);
        jSONObject.put("is_first_click", z ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i);
        jSONObject.put("current_url_index", this.rlu);
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = jSONObject;
        this.ckl.sendMessageDelayed(messageObtain, 200L);
    }

    public void fxn(String str) {
        this.ud = str;
    }

    private int fxn(float f, float f2, long j) {
        if (this.jq == -1.0f && this.hie == -1.0f && this.mvp == -1) {
            return 1;
        }
        if (!this.hm.contains(Integer.valueOf(this.rlu))) {
            return 2;
        }
        if (j - this.mvp > this.rb) {
            kg();
            return 3;
        }
        float fAbs = Math.abs(f - this.jq);
        float fAbs2 = Math.abs(f2 - this.hie);
        if (fAbs <= this.kg / 2.0f && fAbs2 <= this.gff / 2.0f) {
            return 0;
        }
        kg();
        return 4;
    }

    @Override // com.bytedance.sdk.component.utils.mve.fxn
    public void fxn(Message message) {
        int i = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.xdg ? 1 : 0);
                    this.xdg = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.jq.fxn.fxn.fxn().kg() != null) {
                com.bytedance.sdk.component.jq.fxn.fxn.fxn().kg().fxn(this.ud, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
