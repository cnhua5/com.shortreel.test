package com.google.android.exoplayer2;

import android.os.Bundle;
import android.view.SurfaceView;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O;
import com.google.android.exoplayer2.audio.C4810oOooOoOooO;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.base.O0o00O0o00;
import java.util.ArrayList;
import java.util.List;
import p084OOoO0OOoO0.O00ooO00oo;
import p110Oo0OOo0O.C1177Oo0OoOo0Oo;
import p184o00Oo00O.Oo0OOOo0OO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6440O0o0OO0o0O;

/* renamed from: com.google.android.exoplayer2.oo0Oǳoo0Oಪǳ */
/* loaded from: classes4.dex */
public interface InterfaceC4909oo0Ooo0O {

    /* renamed from: com.google.android.exoplayer2.oo0Oǳoo0Oಪǳ$O000oŠO000o͗Š */
    public static final class O000oO000o implements InterfaceC4777O0OooO0Ooo {

        /* renamed from: O000oŠO000o͗Š */
        public final int f11410O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final int f11411O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final C4863o0ooOo0ooO f11412O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final Object f11413O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final int f11414O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public final long f11415O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public final long f11416O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public final int f11417O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů */
        public final int f11418O0o0oO0o0o;

        /* renamed from: oOOooşoOOooವş */
        public final Object f11419oOOoooOOoo;

        /* renamed from: O0oO0űO0oO0ƙű */
        public static final String f11402O0oO0O0oO0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public static final String f11403O0oOOO0oOO = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

        /* renamed from: O0oOoųO0oOoৈų */
        public static final String f11404O0oOoO0oOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public static final String f11405O0oo0O0oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(3);

        /* renamed from: O0ooŵO0ooॷŵ */
        public static final String f11407O0ooO0oo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(4);

        /* renamed from: O0oooŷO0oooـŷ */
        public static final String f11406O0oooO0ooo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(5);

        /* renamed from: OOOoźOOOoօź */
        public static final String f11408OOOoOOOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(6);

        /* renamed from: OOo0ŻOOo0૭Ż */
        public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f11409OOo0OOo0 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oo0Ooǵoo0Ooũǵ
            @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
            public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
                return InterfaceC4909oo0Ooo0O.O000oO000o.m9645oOooooOooo(bundle);
            }
        };

        public O000oO000o(Object obj, int i, C4863o0ooOo0ooO c4863o0ooOo0ooO, Object obj2, int i2, long j, long j2, int i3, int i4) {
            this.f11419oOOoooOOoo = obj;
            this.f11410O000oO000o = i;
            this.f11411O00ooO00oo = i;
            this.f11412O0O0oO0O0o = c4863o0ooOo0ooO;
            this.f11413O0OOoO0OOo = obj2;
            this.f11414O0Oo0O0Oo0 = i2;
            this.f11415O0OooO0Ooo = j;
            this.f11416O0o00O0o00 = j2;
            this.f11417O0o0OO0o0O = i3;
            this.f11418O0o0oO0o0o = i4;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public static O000oO000o m9645oOooooOooo(Bundle bundle) {
            int i = bundle.getInt(f11402O0oO0O0oO0, 0);
            Bundle bundle2 = bundle.getBundle(f11403O0oOOO0oOO);
            return new O000oO000o(null, i, bundle2 == null ? null : (C4863o0ooOo0ooO) C4863o0ooOo0ooO.f10987O0ooO0oo.fromBundle(bundle2), null, bundle.getInt(f11404O0oOoO0oOo, 0), bundle.getLong(f11405O0oo0O0oo0, 0L), bundle.getLong(f11407O0ooO0oo, 0L), bundle.getInt(f11406O0oooO0ooo, -1), bundle.getInt(f11408OOOoOOOo, -1));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && O000oO000o.class == obj.getClass()) {
                O000oO000o o000oO000o = (O000oO000o) obj;
                if (this.f11411O00ooO00oo == o000oO000o.f11411O00ooO00oo && this.f11414O0Oo0O0Oo0 == o000oO000o.f11414O0Oo0O0Oo0 && this.f11415O0OooO0Ooo == o000oO000o.f11415O0OooO0Ooo && this.f11416O0o00O0o00 == o000oO000o.f11416O0o00O0o00 && this.f11417O0o0OO0o0O == o000oO000o.f11417O0o0OO0o0O && this.f11418O0o0oO0o0o == o000oO000o.f11418O0o0oO0o0o && O0o00O0o00.m10674oOooOoOooO(this.f11419oOOoooOOoo, o000oO000o.f11419oOOoooOOoo) && O0o00O0o00.m10674oOooOoOooO(this.f11413O0OOoO0OOo, o000oO000o.f11413O0OOoO0OOo) && O0o00O0o00.m10674oOooOoOooO(this.f11412O0O0oO0O0o, o000oO000o.f11412O0O0oO0O0o)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return O0o00O0o00.m10675oOooooOooo(this.f11419oOOoooOOoo, Integer.valueOf(this.f11411O00ooO00oo), this.f11412O0O0oO0O0o, this.f11413O0OOoO0OOo, Integer.valueOf(this.f11414O0Oo0O0Oo0), Long.valueOf(this.f11415O0OooO0Ooo), Long.valueOf(this.f11416O0o00O0o00), Integer.valueOf(this.f11417O0o0OO0o0O), Integer.valueOf(this.f11418O0o0oO0o0o));
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public Bundle m9646oOoOoOoO(boolean z, boolean z2) {
            Bundle bundle = new Bundle();
            bundle.putInt(f11402O0oO0O0oO0, z2 ? this.f11411O00ooO00oo : 0);
            C4863o0ooOo0ooO c4863o0ooOo0ooO = this.f11412O0O0oO0O0o;
            if (c4863o0ooOo0ooO != null && z) {
                bundle.putBundle(f11403O0oOOO0oOO, c4863o0ooOo0ooO.toBundle());
            }
            bundle.putInt(f11404O0oOoO0oOo, z2 ? this.f11414O0Oo0O0Oo0 : 0);
            bundle.putLong(f11405O0oo0O0oo0, z ? this.f11415O0OooO0Ooo : 0L);
            bundle.putLong(f11407O0ooO0oo, z ? this.f11416O0o00O0o00 : 0L);
            bundle.putInt(f11406O0oooO0ooo, z ? this.f11417O0o0OO0o0O : -1);
            bundle.putInt(f11408OOOoOOOo, z ? this.f11418O0o0oO0o0o : -1);
            return bundle;
        }

        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
        public Bundle toBundle() {
            return m9646oOoOoOoO(true, true);
        }
    }

    /* renamed from: com.google.android.exoplayer2.oo0Oǳoo0Oಪǳ$oOOooşoOOooವş */
    public interface oOOoooOOoo {
        default void onAudioAttributesChanged(C4810oOooOoOooO c4810oOooOoOooO) {
        }

        default void onAudioSessionIdChanged(int i) {
        }

        default void onAvailableCommandsChanged(C4911oOooooOooo c4911oOooooOooo) {
        }

        default void onCues(List list) {
        }

        default void onDeviceInfoChanged(C4784O0oo0O0oo0 c4784O0oo0O0oo0) {
        }

        default void onDeviceVolumeChanged(int i, boolean z) {
        }

        default void onEvents(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, oOoOoOoO oooooooo) {
        }

        default void onIsLoadingChanged(boolean z) {
        }

        void onIsPlayingChanged(boolean z);

        default void onLoadingChanged(boolean z) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j) {
        }

        default void onMediaItemTransition(C4863o0ooOo0ooO c4863o0ooOo0ooO, int i) {
        }

        default void onMediaMetadataChanged(C4870oO00ooO00o c4870oO00ooO00o) {
        }

        default void onMetadata(Metadata metadata) {
        }

        default void onPlayWhenReadyChanged(boolean z, int i) {
        }

        default void onPlaybackParametersChanged(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        }

        void onPlaybackStateChanged(int i);

        default void onPlaybackSuppressionReasonChanged(int i) {
        }

        void onPlayerError(PlaybackException playbackException);

        default void onPlayerErrorChanged(PlaybackException playbackException) {
        }

        default void onPlayerStateChanged(boolean z, int i) {
        }

        default void onPlaylistMetadataChanged(C4870oO00ooO00o c4870oO00ooO00o) {
        }

        default void onPositionDiscontinuity(int i) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onRepeatModeChanged(int i) {
        }

        default void onSeekBackIncrementChanged(long j) {
        }

        default void onSeekForwardIncrementChanged(long j) {
        }

        default void onSeekProcessed() {
        }

        default void onShuffleModeEnabledChanged(boolean z) {
        }

        default void onSkipSilenceEnabledChanged(boolean z) {
        }

        default void onSurfaceSizeChanged(int i, int i2) {
        }

        default void onTimelineChanged(AbstractC4930oooooooooo abstractC4930oooooooooo, int i) {
        }

        default void onTracksChanged(O0oO0o o0oO0o) {
        }

        default void onVolumeChanged(float f) {
        }

        default void onCues(O00ooO00oo o00ooO00oo) {
        }

        default void onPositionDiscontinuity(O000oO000o o000oO000o, O000oO000o o000oO000o2, int i) {
        }

        default void onTrackSelectionParametersChanged(C1177Oo0OoOo0Oo c1177Oo0OoOo0Oo) {
        }

        default void onVideoSizeChanged(Oo0OOOo0OO oo0OOOo0OO) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.oo0Oǳoo0Oಪǳ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę */
        public final C6440O0o0OO0o0O f11420oOooOoOooO;

        public oOoOoOoO(C6440O0o0OO0o0O c6440O0o0OO0o0O) {
            this.f11420oOooOoOooO = c6440O0o0OO0o0O;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof oOoOoOoO) {
                return this.f11420oOooOoOooO.equals(((oOoOoOoO) obj).f11420oOooOoOooO);
            }
            return false;
        }

        public int hashCode() {
            return this.f11420oOooOoOooO.hashCode();
        }
    }

    /* renamed from: com.google.android.exoplayer2.oo0Oǳoo0Oಪǳ$oOoooĚoOoooюĚ */
    public static final class C4911oOooooOooo implements InterfaceC4777O0OooO0Ooo {

        /* renamed from: O000oŠO000o͗Š */
        public static final C4911oOooooOooo f11421O000oO000o = new oOooOoOooO().m9650O000oO000o();

        /* renamed from: O00ooťO00ooӂť */
        public static final String f11422O00ooO00oo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f11423O0O0oO0O0o = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oo0OOǴoo0OOݷǴ
            @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
            public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
                return InterfaceC4909oo0Ooo0O.C4911oOooooOooo.m9647oOoOoOoO(bundle);
            }
        };

        /* renamed from: oOOooşoOOooವş */
        public final C6440O0o0OO0o0O f11424oOOoooOOoo;

        /* renamed from: com.google.android.exoplayer2.oo0Oǳoo0Oಪǳ$oOoooĚoOoooюĚ$oOooOęoOooOၑę */
        public static final class oOooOoOooO {

            /* renamed from: oOoooĚoOoooюĚ */
            public static final int[] f11425oOooooOooo = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};

            /* renamed from: oOooOęoOooOၑę */
            public final C6440O0o0OO0o0O.C6441oOooooOooo f11426oOooOoOooO = new C6440O0o0OO0o0O.C6441oOooooOooo();

            /* renamed from: O000oŠO000o͗Š */
            public C4911oOooooOooo m9650O000oO000o() {
                return new C4911oOooooOooo(this.f11426oOooOoOooO.m17386O000oO000o());
            }

            /* renamed from: oOOooşoOOooವş */
            public oOooOoOooO m9651oOOoooOOoo(int i, boolean z) {
                this.f11426oOooOoOooO.m17387oOOoooOOoo(i, z);
                return this;
            }

            /* renamed from: oOoOŞoOoO๓Ş */
            public oOooOoOooO m9652oOoOoOoO(int... iArr) {
                this.f11426oOooOoOooO.m17388oOoOoOoO(iArr);
                return this;
            }

            /* renamed from: oOooOęoOooOၑę */
            public oOooOoOooO m9653oOooOoOooO(int i) {
                this.f11426oOooOoOooO.m17389oOooOoOooO(i);
                return this;
            }

            /* renamed from: oOoooĚoOoooюĚ */
            public oOooOoOooO m9654oOooooOooo(C4911oOooooOooo c4911oOooooOooo) {
                this.f11426oOooOoOooO.m17390oOooooOooo(c4911oOooooOooo.f11424oOOoooOOoo);
                return this;
            }
        }

        public /* synthetic */ C4911oOooooOooo(C6440O0o0OO0o0O c6440O0o0OO0o0O, C4910oOooOoOooO c4910oOooOoOooO) {
            this(c6440O0o0OO0o0O);
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public static C4911oOooooOooo m9647oOoOoOoO(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f11422O00ooO00oo);
            if (integerArrayList == null) {
                return f11421O000oO000o;
            }
            oOooOoOooO oooooooooo = new oOooOoOooO();
            for (int i = 0; i < integerArrayList.size(); i++) {
                oooooooooo.m9653oOooOoOooO(integerArrayList.get(i).intValue());
            }
            return oooooooooo.m9650O000oO000o();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C4911oOooooOooo) {
                return this.f11424oOOoooOOoo.equals(((C4911oOooooOooo) obj).f11424oOOoooOOoo);
            }
            return false;
        }

        public int hashCode() {
            return this.f11424oOOoooOOoo.hashCode();
        }

        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i = 0; i < this.f11424oOOoooOOoo.m17383oOoOoOoO(); i++) {
                arrayList.add(Integer.valueOf(this.f11424oOOoooOOoo.m17385oOooooOooo(i)));
            }
            bundle.putIntegerArrayList(f11422O00ooO00oo, arrayList);
            return bundle;
        }

        public C4911oOooooOooo(C6440O0o0OO0o0O c6440O0o0OO0o0O) {
            this.f11424oOOoooOOoo = c6440O0o0OO0o0O;
        }
    }

    void addMediaItems(int i, List list);

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    AbstractC4930oooooooooo getCurrentTimeline();

    O0oO0o getCurrentTracks();

    long getDuration();

    boolean getPlayWhenReady();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    PlaybackException getPlayerError();

    int getRepeatMode();

    boolean getShuffleModeEnabled();

    long getTotalBufferedDuration();

    float getVolume();

    boolean hasNextMediaItem();

    boolean hasPreviousMediaItem();

    boolean isCurrentMediaItemDynamic();

    boolean isCurrentMediaItemLive();

    boolean isCurrentMediaItemSeekable();

    boolean isPlaying();

    boolean isPlayingAd();

    /* renamed from: oOooOęoOooOၑę */
    void mo8276oOooOoOooO(C4863o0ooOo0ooO c4863o0ooOo0ooO);

    /* renamed from: oOoooĚoOoooюĚ */
    void mo9054oOooooOooo(oOOoooOOoo oooooooooo);

    void pause();

    void play();

    void prepare();

    void release();

    void setPlayWhenReady(boolean z);

    void setVideoSurfaceView(SurfaceView surfaceView);

    void setVolume(float f);

    void stop();
}
