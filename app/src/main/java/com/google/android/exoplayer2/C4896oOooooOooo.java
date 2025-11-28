package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: com.google.android.exoplayer2.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4896oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f11276oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f11277oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f11278oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO extends BroadcastReceiver implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Handler f11279O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final InterfaceC0270oOooooOooo f11281oOOoooOOoo;

        public oOooOoOooO(Handler handler, InterfaceC0270oOooooOooo interfaceC0270oOooooOooo) {
            this.f11279O000oO000o = handler;
            this.f11281oOOoooOOoo = interfaceC0270oOooooOooo;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f11279O000oO000o.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4896oOooooOooo.this.f11276oOoOoOoO) {
                this.f11281oOOoooOOoo.onAudioBecomingNoisy();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0270oOooooOooo {
        void onAudioBecomingNoisy();
    }

    public C4896oOooooOooo(Context context, Handler handler, InterfaceC0270oOooooOooo interfaceC0270oOooooOooo) {
        this.f11277oOooOoOooO = context.getApplicationContext();
        this.f11278oOooooOooo = new oOooOoOooO(handler, interfaceC0270oOooooOooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m9509oOooooOooo(boolean z) {
        if (z && !this.f11276oOoOoOoO) {
            this.f11277oOooOoOooO.registerReceiver(this.f11278oOooooOooo, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f11276oOoOoOoO = true;
        } else {
            if (z || !this.f11276oOoOoOoO) {
                return;
            }
            this.f11277oOooOoOooO.unregisterReceiver(this.f11278oOooooOooo);
            this.f11276oOoOoOoO = false;
        }
    }
}
