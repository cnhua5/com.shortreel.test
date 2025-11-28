package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BackgroundThreadStateHandler;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.StreamVolumeManager;
import com.google.common.base.O0O0oO0O0o;

/* loaded from: classes.dex */
final class StreamVolumeManager {
    private static final String TAG = "StreamVolumeManager";
    private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    private final Context applicationContext;
    private AudioManager audioManager;
    private final Listener listener;
    private VolumeChangeReceiver receiver;
    private final BackgroundThreadStateHandler<StreamVolumeState> stateHandler;
    private int volumeBeforeMute;

    public interface Listener {
        void onStreamTypeChanged(int i);

        void onStreamVolumeChanged(int i, boolean z);
    }

    public static final class StreamVolumeState {
        public final int maxVolume;
        public final int minVolume;
        public final boolean muted;
        public final int streamType;
        public final int volume;

        public StreamVolumeState(int i, int i2, boolean z, int i3, int i4) {
            this.streamType = i;
            this.volume = i2;
            this.muted = z;
            this.minVolume = i3;
            this.maxVolume = i4;
        }
    }

    public final class VolumeChangeReceiver extends BroadcastReceiver {
        private VolumeChangeReceiver() {
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static /* synthetic */ void m5217oOooOoOooO(VolumeChangeReceiver volumeChangeReceiver) {
            if (StreamVolumeManager.this.receiver == null) {
                return;
            }
            StreamVolumeManager.this.stateHandler.setStateInBackground(StreamVolumeManager.this.generateState(((StreamVolumeState) StreamVolumeManager.this.stateHandler.get()).streamType));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            StreamVolumeManager.this.stateHandler.runInBackground(new Runnable() { // from class: androidx.media3.exoplayer.O0O0oȘO0O0oಌȘ
                @Override // java.lang.Runnable
                public final void run() {
                    StreamVolumeManager.VolumeChangeReceiver.m5217oOooOoOooO(this.f6067oOOoooOOoo);
                }
            });
        }
    }

    public StreamVolumeManager(Context context, Listener listener, final int i, Looper looper, Looper looper2, Clock clock) {
        this.applicationContext = context.getApplicationContext();
        this.listener = listener;
        BackgroundThreadStateHandler<StreamVolumeState> backgroundThreadStateHandler = new BackgroundThreadStateHandler<>(new StreamVolumeState(i, 0, false, 0, 0), looper, looper2, clock, new BackgroundThreadStateHandler.StateChangeListener() { // from class: androidx.media3.exoplayer.ooOo0ǾooOo0পǾ
            @Override // androidx.media3.common.util.BackgroundThreadStateHandler.StateChangeListener
            public final void onStateChanged(Object obj, Object obj2) {
                this.f6502oOooOoOooO.onStreamVolumeStateChanged((StreamVolumeManager.StreamVolumeState) obj, (StreamVolumeManager.StreamVolumeState) obj2);
            }
        });
        this.stateHandler = backgroundThreadStateHandler;
        backgroundThreadStateHandler.runInBackground(new Runnable() { // from class: androidx.media3.exoplayer.ooOooȅooOooǻȅ
            @Override // java.lang.Runnable
            public final void run() {
                StreamVolumeManager.m5211O0o0oO0o0o(this.f6506oOOoooOOoo, i);
            }
        });
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5203O000oO000o(StreamVolumeState streamVolumeState) {
        int i = streamVolumeState.streamType;
        int i2 = streamVolumeState.volume;
        int i3 = streamVolumeState.minVolume;
        return new StreamVolumeState(i, i2 > i3 ? i2 - 1 : i3, i2 <= 1, i3, streamVolumeState.maxVolume);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5204O00ooO00oo(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.volume <= streamVolumeState.minVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).adjustStreamVolume(streamVolumeState.streamType, -1, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5205O0O0oO0O0o(StreamVolumeManager streamVolumeManager, int i, int i2, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (i == streamVolumeState.volume || i < streamVolumeState.minVolume || i > streamVolumeState.maxVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).setStreamVolume(streamVolumeState.streamType, i, i2);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5206O0OOoO0OOo(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        return streamVolumeState.streamType == i ? streamVolumeState : streamVolumeManager.generateState(i);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5207O0Oo0O0Oo0(StreamVolumeManager streamVolumeManager, StreamVolumeState streamVolumeState) {
        VolumeChangeReceiver volumeChangeReceiver = streamVolumeManager.receiver;
        if (volumeChangeReceiver != null) {
            try {
                streamVolumeManager.applicationContext.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e) {
                Log.w(TAG, "Error unregistering stream volume receiver", e);
            }
            streamVolumeManager.receiver = null;
        }
        return streamVolumeState;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5208O0OooO0Ooo(StreamVolumeManager streamVolumeManager, boolean z, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.muted == z) {
            return streamVolumeState;
        }
        Assertions.checkNotNull(streamVolumeManager.audioManager);
        streamVolumeManager.audioManager.adjustStreamVolume(streamVolumeState.streamType, z ? -100 : 100, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5209O0o00O0o00(StreamVolumeManager streamVolumeManager, int i, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        if (streamVolumeState.volume >= streamVolumeState.maxVolume) {
            return streamVolumeState;
        }
        ((AudioManager) Assertions.checkNotNull(streamVolumeManager.audioManager)).adjustStreamVolume(streamVolumeState.streamType, 1, i);
        return streamVolumeManager.generateState(streamVolumeState.streamType);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static /* synthetic */ void m5211O0o0oO0o0o(StreamVolumeManager streamVolumeManager, int i) {
        streamVolumeManager.audioManager = (AudioManager) Assertions.checkStateNotNull((AudioManager) streamVolumeManager.applicationContext.getSystemService("audio"));
        VolumeChangeReceiver volumeChangeReceiver = new VolumeChangeReceiver();
        try {
            streamVolumeManager.applicationContext.registerReceiver(volumeChangeReceiver, new IntentFilter(VOLUME_CHANGED_ACTION));
            streamVolumeManager.receiver = volumeChangeReceiver;
        } catch (RuntimeException e) {
            Log.w(TAG, "Error registering stream volume receiver", e);
        }
        streamVolumeManager.stateHandler.setStateInBackground(streamVolumeManager.generateState(i));
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5212O0oO0O0oO0(StreamVolumeState streamVolumeState) {
        int i = streamVolumeState.streamType;
        int i2 = streamVolumeState.volume;
        int i3 = streamVolumeState.maxVolume;
        return new StreamVolumeState(i, i2 < i3 ? i2 + 1 : i3, false, streamVolumeState.minVolume, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StreamVolumeState generateState(int i) {
        Assertions.checkNotNull(this.audioManager);
        return new StreamVolumeState(i, AudioManagerCompat.getStreamVolume(this.audioManager, i), AudioManagerCompat.isStreamMute(this.audioManager, i), AudioManagerCompat.getStreamMinVolume(this.audioManager, i), AudioManagerCompat.getStreamMaxVolume(this.audioManager, i));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5213oOOoooOOoo(int i, StreamVolumeState streamVolumeState) {
        int i2 = streamVolumeState.streamType;
        int i3 = streamVolumeState.minVolume;
        return new StreamVolumeState(i2, (i < i3 || i > streamVolumeState.maxVolume) ? streamVolumeState.volume : i, i == 0, i3, streamVolumeState.maxVolume);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5214oOoOoOoO(StreamVolumeState streamVolumeState) {
        return streamVolumeState;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5215oOooOoOooO(StreamVolumeManager streamVolumeManager, boolean z, StreamVolumeState streamVolumeState) {
        streamVolumeManager.getClass();
        return new StreamVolumeState(streamVolumeState.streamType, streamVolumeState.muted == z ? streamVolumeState.volume : z ? 0 : streamVolumeManager.volumeBeforeMute, z, streamVolumeState.minVolume, streamVolumeState.maxVolume);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ StreamVolumeState m5216oOooooOooo(int i, StreamVolumeState streamVolumeState) {
        return new StreamVolumeState(i, streamVolumeState.volume, streamVolumeState.muted, streamVolumeState.minVolume, streamVolumeState.maxVolume);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStreamVolumeStateChanged(StreamVolumeState streamVolumeState, StreamVolumeState streamVolumeState2) {
        boolean z = streamVolumeState.muted;
        if (!z && streamVolumeState2.muted) {
            this.volumeBeforeMute = streamVolumeState.volume;
        }
        int i = streamVolumeState.volume;
        int i2 = streamVolumeState2.volume;
        if (i != i2 || z != streamVolumeState2.muted) {
            this.listener.onStreamVolumeChanged(i2, streamVolumeState2.muted);
        }
        int i3 = streamVolumeState.streamType;
        int i4 = streamVolumeState2.streamType;
        if (i3 == i4 && streamVolumeState.minVolume == streamVolumeState2.minVolume && streamVolumeState.maxVolume == streamVolumeState2.maxVolume) {
            return;
        }
        this.listener.onStreamTypeChanged(i4);
    }

    public void decreaseVolume(final int i) {
        this.stateHandler.updateStateAsync(new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooo0ȇooo0एȇ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5203O000oO000o((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooo0oȈooo0oʹȈ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5204O00ooO00oo(this.f6508oOOoooOOoo, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public int getMaxVolume() {
        return this.stateHandler.get().maxVolume;
    }

    public int getMinVolume() {
        return this.stateHandler.get().minVolume;
    }

    public int getVolume() {
        return this.stateHandler.get().volume;
    }

    public void increaseVolume(final int i) {
        this.stateHandler.updateStateAsync(new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooOOoȂooOOoྔȂ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5212O0oO0O0oO0((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooOoOȄooOoOͿȄ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5209O0o00O0o00(this.f6504oOOoooOOoo, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public boolean isMuted() {
        return this.stateHandler.get().muted;
    }

    public void release() {
        this.stateHandler.updateStateAsync(new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooOOȀooOOǖȀ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5214oOoOoOoO((StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooOOOȁooOOOԚȁ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5207O0Oo0O0Oo0(this.f6501oOOoooOOoo, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public void setMuted(final boolean z, final int i) {
        this.stateHandler.updateStateAsync(new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooooȑooooސȑ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5215oOooOoOooO(this.f6517oOOoooOOoo, z, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.O00oȗO00oǁȗ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5208O0OooO0Ooo(this.f6066oOOoooOOoo, z, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public void setStreamType(final int i) {
        this.stateHandler.updateStateAsync(new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.ooooȏoooo࣢ȏ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5216oOooooOooo(i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.oooooȐoooooງȐ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5206O0OOoO0OOo(this.f6514oOOoooOOoo, i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }

    public void setVolume(final int i, final int i2) {
        this.stateHandler.updateStateAsync(new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.oooO0ȊoooO0ຼȊ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5213oOOoooOOoo(i, (StreamVolumeManager.StreamVolumeState) obj);
            }
        }, new O0O0oO0O0o() { // from class: androidx.media3.exoplayer.oooOOȌoooOOšȌ
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return StreamVolumeManager.m5205O0O0oO0O0o(this.f6512oOOoooOOoo, i, i2, (StreamVolumeManager.StreamVolumeState) obj);
            }
        });
    }
}
