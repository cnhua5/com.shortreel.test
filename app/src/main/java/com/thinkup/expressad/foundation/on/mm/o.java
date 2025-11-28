package com.thinkup.expressad.foundation.on.mm;

import android.media.MediaPlayer;

/* loaded from: classes7.dex */
public final class o {
    private String m;
    private MediaPlayer n;
    private volatile boolean o0;
    private volatile MediaPlayer.OnPreparedListener om;
    Object o = new Object();
    private volatile boolean oo = false;

    private String n() {
        return this.m;
    }

    public static /* synthetic */ boolean o(o oVar) {
        oVar.oo = true;
        return true;
    }

    private MediaPlayer o0() {
        return this.n;
    }

    private boolean m() {
        boolean z;
        synchronized (this.o) {
            z = this.oo;
        }
        return z;
    }

    private void o(MediaPlayer mediaPlayer, String str) {
        this.n = mediaPlayer;
        this.m = str;
        this.o0 = true;
        this.n.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.thinkup.expressad.foundation.on.mm.o.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                synchronized (o.this.o) {
                    try {
                        o.o(o.this);
                        if (o.this.om != null) {
                            o.this.om.onPrepared(mediaPlayer2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        try {
            this.n.prepareAsync();
        } catch (Throwable unused) {
        }
    }

    private boolean o() {
        boolean z;
        synchronized (this.o) {
            z = this.o0;
        }
        return z;
    }

    private void o(MediaPlayer.OnPreparedListener onPreparedListener) {
        synchronized (this.o) {
            this.om = onPreparedListener;
        }
    }
}
