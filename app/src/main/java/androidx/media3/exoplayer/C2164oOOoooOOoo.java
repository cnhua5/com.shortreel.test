package androidx.media3.exoplayer;

import android.media.AudioManager;

/* renamed from: androidx.media3.exoplayer.oOOooşoOOooವş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2164oOOoooOOoo implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ AudioFocusManager f6436oOooOoOooO;

    public /* synthetic */ C2164oOOoooOOoo(AudioFocusManager audioFocusManager) {
        this.f6436oOooOoOooO = audioFocusManager;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.f6436oOooOoOooO.handlePlatformAudioFocusChange(i);
    }
}
