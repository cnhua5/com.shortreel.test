package com.fasterxml.jackson.core.util;

import com.ss.ttm.player.MediaPlayer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.fasterxml.jackson.core.util.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO extends ConcurrentHashMap {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final oOoOoOoO f9566oOOoooOOoo = new oOoOoOoO();
    private static final long serialVersionUID = 1;
    private final ReentrantLock lock;

    public oOoOoOoO() {
        this(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, 0.8f, 4);
    }

    public oOoOoOoO(int i, float f, int i2) {
        super(i, f, i2);
        this.lock = new ReentrantLock();
    }
}
