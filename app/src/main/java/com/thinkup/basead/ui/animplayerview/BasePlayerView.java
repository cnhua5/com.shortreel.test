package com.thinkup.basead.ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.o0.om;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class BasePlayerView extends RelativeLayout {
    protected long mm;
    protected int mn;
    protected long mo;
    protected int n0;
    protected boolean nm;
    protected boolean nn;
    protected int no;
    private int o;
    protected boolean o00;
    protected boolean o0m;
    protected boolean o0n;
    protected boolean o0o;
    protected ooo om0;
    protected boolean omm;
    protected oom omo;
    protected boolean oo0;
    protected Handler oom;
    protected o oon;
    protected Thread ooo;

    public interface o {
        void m();

        void m(int i);

        void m(long j);

        void n();

        void o();

        void o(int i);

        void o(long j);

        void o(om omVar);

        void o0();

        void om();

        void oo();
    }

    public BasePlayerView(Context context) {
        super(context);
        this.mo = 5000L;
        this.mm = -1L;
        this.o0m = false;
        this.o0n = false;
        this.oo0 = false;
        this.omm = false;
    }

    public abstract long getCurrentPosition();

    public abstract long getVideoLength();

    public int getViewType() {
        return this.o;
    }

    public abstract boolean hasVideo();

    public void init(ooo oooVar, oom oomVar, boolean z, List<Bitmap> list, oo ooVar) {
        this.om0 = oooVar;
        this.omo = oomVar;
    }

    public abstract boolean isMute();

    public boolean isPlayCompletion() {
        return this.oo0;
    }

    public abstract boolean isPlaying();

    public final void m(om omVar) {
        o oVar = this.oon;
        if (oVar != null) {
            oVar.o(omVar);
        }
        if (this.omm) {
            return;
        }
        this.oon = null;
    }

    public final void m0() {
        this.oon = null;
    }

    public void o(om omVar) {
        o oVar = this.oon;
        if (oVar != null) {
            oVar.o(omVar);
        }
        this.oon = null;
    }

    public abstract void pause();

    public void rePlayVideo() {
    }

    public void release(int i) {
    }

    public abstract void setListener(o oVar);

    public abstract void setMute(boolean z);

    public void setNeedInterruptRelease(boolean z) {
        this.omm = z;
    }

    public void setViewType(int i) {
        this.o = i;
    }

    public abstract void start();

    public abstract void stop();

    public BasePlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mo = 5000L;
        this.mm = -1L;
        this.o0m = false;
        this.o0n = false;
        this.oo0 = false;
        this.omm = false;
    }

    public BasePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mo = 5000L;
        this.mm = -1L;
        this.o0m = false;
        this.o0n = false;
        this.oo0 = false;
        this.omm = false;
    }
}
