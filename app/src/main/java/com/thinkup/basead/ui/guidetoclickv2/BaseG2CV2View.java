package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.n.o0n;

/* loaded from: classes7.dex */
public abstract class BaseG2CV2View extends RelativeLayout {
    protected Runnable m;
    protected m.o n;
    protected m o;
    private long o0;
    private boolean om;
    private boolean on;
    private long oo;

    public interface m {
        void m();

        void o();
    }

    public class o {
        public static final int m = 2;
        public static final int m0 = 8;
        public static final int mm = 10;
        public static final int mn = 11;
        public static final int mo = 9;
        public static final int n = 3;
        public static final int n0 = 12;
        public static final int no = 13;
        public static final int o = 1;
        public static final int o0 = 4;
        public static final int om = 6;
        public static final int on = 7;
        public static final int oo = 5;

        private o() {
        }
    }

    public BaseG2CV2View(Context context) {
        this(context, null);
    }

    public boolean canStartNextAnim() {
        return true;
    }

    public void init(long j, int i, int i2, m.o oVar, m mVar) {
        this.o0 = j;
        this.n = oVar;
        this.o = mVar;
        this.om = false;
        this.m = new Runnable() { // from class: com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View.1
            @Override // java.lang.Runnable
            public final void run() {
                BaseG2CV2View.this.n();
            }
        };
        o(i, i2);
    }

    public void m() {
    }

    public final void n() {
        if (this.o == null || this.om || !canStartNextAnim()) {
            return;
        }
        this.om = true;
        this.o.o();
        m();
    }

    public void o() {
    }

    public abstract void o(int i, int i2);

    public void pauseAnimPlay() {
        if (this.on) {
            this.on = false;
            long j = this.o0;
            if (j > 0) {
                this.o0 = Math.max(j - (SystemClock.elapsedRealtime() - this.oo), 0L);
            }
            o0n.m().o0(this.m);
            m();
        }
    }

    public void release() {
    }

    public void resumeAnimPlay() {
        if (this.on) {
            return;
        }
        this.on = true;
        this.oo = SystemClock.elapsedRealtime();
        if (this.o0 <= 0) {
            this.o.o();
        } else {
            o();
            o0n.m().o(this.m, this.o0);
        }
    }

    public BaseG2CV2View(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = 5000L;
        this.on = false;
    }
}
