package com.shortreel.base.util.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p070OOOOoOOOOo.oOoOoOoO;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/shortreel/base/util/utils/CountdownTime;", "", "", "oOooOęoOooOၑę", "()V", "LOOOOoΊOOOOoඋΊ/oOoOŞoOoO๓Ş;", "LOOOOoΊOOOOoඋΊ/oOoOŞoOoO๓Ş;", "countdownDisposable", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CountdownTime {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public oOoOoOoO countdownDisposable;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m12227oOooOoOooO() {
        oOoOoOoO oooooooo = this.countdownDisposable;
        if (oooooooo != null) {
            Intrinsics.checkNotNull(oooooooo);
            if (oooooooo.isDisposed()) {
                return;
            }
            oOoOoOoO oooooooo2 = this.countdownDisposable;
            Intrinsics.checkNotNull(oooooooo2);
            oooooooo2.dispose();
        }
    }
}
