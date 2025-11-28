package com.thinkup.basead.exoplayer.mn;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes7.dex */
final class on0 implements mn {
    private final Handler o;

    public on0(Handler handler) {
        this.o = handler;
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final boolean m(int i) {
        return this.o.sendEmptyMessage(i);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final Looper o() {
        return this.o.getLooper();
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final void m() {
        this.o.removeMessages(2);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final Message o(int i) {
        return this.o.obtainMessage(i);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final Message o(int i, Object obj) {
        return this.o.obtainMessage(i, obj);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final Message o(int i, int i2) {
        return this.o.obtainMessage(i, i2, 0);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final Message o(int i, int i2, Object obj) {
        return this.o.obtainMessage(0, i, i2, obj);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final boolean o(long j) {
        return this.o.sendEmptyMessageAtTime(2, j);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final void o(Object obj) {
        this.o.removeCallbacksAndMessages(obj);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final boolean o(Runnable runnable) {
        return this.o.post(runnable);
    }

    @Override // com.thinkup.basead.exoplayer.mn.mn
    public final boolean o(Runnable runnable, long j) {
        return this.o.postDelayed(runnable, j);
    }
}
