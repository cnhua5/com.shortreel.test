package com.google.android.exoplayer2;

import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.common.collect.Oo00oOo00o;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0O0oO0O0o implements InterfaceC4909oo0Ooo0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.oOOoooOOoo f9937oOooOoOooO = new AbstractC4930oooooooooo.oOOoooOOoo();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int m8271O000oO000o() {
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        if (currentTimeline.m9723OOo0OOo0()) {
            return -1;
        }
        return currentTimeline.mo2645O0Oo0O0Oo0(getCurrentMediaItemIndex(), m8273O0O0oO0O0o(), getShuffleModeEnabled());
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int m8272O00ooO00oo() {
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        if (currentTimeline.m9723OOo0OOo0()) {
            return -1;
        }
        return currentTimeline.mo2648O0oOoO0oOo(getCurrentMediaItemIndex(), m8273O0O0oO0O0o(), getShuffleModeEnabled());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m8273O0O0oO0O0o() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final boolean hasNextMediaItem() {
        return m8271O000oO000o() != -1;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final boolean hasPreviousMediaItem() {
        return m8272O00ooO00oo() != -1;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final boolean isCurrentMediaItemDynamic() {
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        return !currentTimeline.m9723OOo0OOo0() && currentTimeline.m9722O0ooO0oo(getCurrentMediaItemIndex(), this.f9937oOooOoOooO).f11523O0o0OO0o0O;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final boolean isCurrentMediaItemLive() {
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        return !currentTimeline.m9723OOo0OOo0() && currentTimeline.m9722O0ooO0oo(getCurrentMediaItemIndex(), this.f9937oOooOoOooO).m9730O0OOoO0OOo();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final boolean isCurrentMediaItemSeekable() {
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        return !currentTimeline.m9723OOo0OOo0() && currentTimeline.m9722O0ooO0oo(getCurrentMediaItemIndex(), this.f9937oOooOoOooO).f11522O0o00O0o00;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && getPlayWhenReady() && getPlaybackSuppressionReason() == 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long m8274oOOoooOOoo() {
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        if (currentTimeline.m9723OOo0OOo0()) {
            return -9223372036854775807L;
        }
        return currentTimeline.m9722O0ooO0oo(getCurrentMediaItemIndex(), this.f9937oOooOoOooO).m9728O00ooO00oo();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m8275oOoOoOoO(List list) {
        addMediaItems(Integer.MAX_VALUE, list);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void mo8276oOooOoOooO(C4863o0ooOo0ooO c4863o0ooOo0ooO) {
        m8275oOoOoOoO(Oo00oOo00o.m10883OOOoOOOo(c4863o0ooOo0ooO));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final void pause() {
        setPlayWhenReady(false);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public final void play() {
        setPlayWhenReady(true);
    }
}
