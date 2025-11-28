package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.ooo0ȇooo0एȇ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4926ooo0ooo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public oOoOoOoO f11480O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f11481O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f11482O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f11483O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AudioManager f11484oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC4927oOooooOooo f11485oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f11486oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Handler f11487oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.ooo0ȇooo0एȇ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO extends BroadcastReceiver {
        public oOoOoOoO() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = C4926ooo0ooo0.this.f11487oOooooOooo;
            final C4926ooo0ooo0 c4926ooo0ooo0 = C4926ooo0ooo0.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.ooo0oȈooo0oʹȈ
                @Override // java.lang.Runnable
                public final void run() {
                    c4926ooo0ooo0.m9708O0Oo0O0Oo0();
                }
            });
        }
    }

    /* renamed from: com.google.android.exoplayer2.ooo0ȇooo0एȇ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4927oOooooOooo {
        void onStreamTypeChanged(int i);

        void onStreamVolumeChanged(int i, boolean z);
    }

    public C4926ooo0ooo0(Context context, Handler handler, InterfaceC4927oOooooOooo interfaceC4927oOooooOooo) {
        Context applicationContext = context.getApplicationContext();
        this.f11486oOooOoOooO = applicationContext;
        this.f11487oOooooOooo = handler;
        this.f11485oOoOoOoO = interfaceC4927oOooooOooo;
        AudioManager audioManager = (AudioManager) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0((AudioManager) applicationContext.getSystemService("audio"));
        this.f11484oOOoooOOoo = audioManager;
        this.f11481O00ooO00oo = 3;
        this.f11482O0O0oO0O0o = m9703O00ooO00oo(audioManager, 3);
        this.f11483O0OOoO0OOo = m9702O000oO000o(audioManager, this.f11481O00ooO00oo);
        oOoOoOoO oooooooo = new oOoOoOoO();
        try {
            applicationContext.registerReceiver(oooooooo, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f11480O000oO000o = oooooooo;
        } catch (RuntimeException e) {
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m9702O000oO000o(AudioManager audioManager, int i) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23 ? audioManager.isStreamMute(i) : m9703O00ooO00oo(audioManager, i) == 0;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m9703O00ooO00oo(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i, e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m9706O0O0oO0O0o() {
        oOoOoOoO oooooooo = this.f11480O000oO000o;
        if (oooooooo != null) {
            try {
                this.f11486oOooOoOooO.unregisterReceiver(oooooooo);
            } catch (RuntimeException e) {
                AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.f11480O000oO000o = null;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m9707O0OOoO0OOo(int i) {
        if (this.f11481O00ooO00oo == i) {
            return;
        }
        this.f11481O00ooO00oo = i;
        m9708O0Oo0O0Oo0();
        this.f11485oOoOoOoO.onStreamTypeChanged(i);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m9708O0Oo0O0Oo0() {
        int iM9703O00ooO00oo = m9703O00ooO00oo(this.f11484oOOoooOOoo, this.f11481O00ooO00oo);
        boolean zM9702O000oO000o = m9702O000oO000o(this.f11484oOOoooOOoo, this.f11481O00ooO00oo);
        if (this.f11482O0O0oO0O0o == iM9703O00ooO00oo && this.f11483O0OOoO0OOo == zM9702O000oO000o) {
            return;
        }
        this.f11482O0O0oO0O0o = iM9703O00ooO00oo;
        this.f11483O0OOoO0OOo = zM9702O000oO000o;
        this.f11485oOoOoOoO.onStreamVolumeChanged(iM9703O00ooO00oo, zM9702O000oO000o);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m9709oOOoooOOoo() {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 28) {
            return this.f11484oOOoooOOoo.getStreamMinVolume(this.f11481O00ooO00oo);
        }
        return 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m9710oOoOoOoO() {
        return this.f11484oOOoooOOoo.getStreamMaxVolume(this.f11481O00ooO00oo);
    }
}
