package androidx.media3.common;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* renamed from: androidx.media3.common.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes.dex */
public final /* synthetic */ class Oo0OOOo0OO implements ListenerSet.Event {
    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }
}
