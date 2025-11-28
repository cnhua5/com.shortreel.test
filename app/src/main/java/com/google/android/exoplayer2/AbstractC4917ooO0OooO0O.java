package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.ooO0OǻooO0O९ǻ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4917ooO0OooO0O implements InterfaceC4777O0OooO0Ooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final String f11464oOOoooOOoo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f11463O000oO000o = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oo0ooǸoo0ooໆǸ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return AbstractC4917ooO0OooO0O.m9698oOooooOooo(bundle);
        }
    };

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static AbstractC4917ooO0OooO0O m9698oOooooOooo(Bundle bundle) {
        int i = bundle.getInt(f11464oOOoooOOoo, -1);
        if (i == 0) {
            return (AbstractC4917ooO0OooO0O) C4861o0oOo0oO.f10978O0OooO0Ooo.fromBundle(bundle);
        }
        if (i == 1) {
            return (AbstractC4917ooO0OooO0O) C4897oOoooOoo.f11283O0OOoO0OOo.fromBundle(bundle);
        }
        if (i == 2) {
            return (AbstractC4917ooO0OooO0O) C4924ooOooooOoo.f11476O0OooO0Ooo.fromBundle(bundle);
        }
        if (i == 3) {
            return (AbstractC4917ooO0OooO0O) C4929oooOOoooOO.f11491O0OooO0Ooo.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i);
    }
}
