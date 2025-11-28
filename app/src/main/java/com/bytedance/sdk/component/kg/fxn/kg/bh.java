package com.bytedance.sdk.component.kg.fxn.kg;

import android.support.v4.media.session.PlaybackStateCompat;

/* loaded from: classes3.dex */
final class bh {
    static rb fxn;
    static long kg;

    private bh() {
    }

    public static rb fxn() {
        synchronized (bh.class) {
            rb rbVar = fxn;
            if (rbVar == null) {
                return new rb();
            }
            fxn = rbVar.bh;
            rbVar.bh = null;
            kg -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return rbVar;
        }
    }

    public static void fxn(rb rbVar) {
        if (rbVar.bh == null && rbVar.f20013sg == null) {
            if (rbVar.hm) {
                return;
            }
            synchronized (bh.class) {
                try {
                    long j = kg;
                    if (j + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        return;
                    }
                    kg = j + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    rbVar.bh = fxn;
                    rbVar.gff = 0;
                    rbVar.kg = 0;
                    fxn = rbVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
