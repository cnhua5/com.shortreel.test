package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* renamed from: com.facebook.ads.redexgen.X.6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C29816x {
    public static final C4441mL A0E = new C4441mL(new Object());
    public final int A00;
    public final long A01;
    public final long A02;
    public final Timeline A03;
    public final C4441mL A04;
    public final C4441mL A05;
    public final C4431mA A06;
    public final EL A07;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Start Stall Logging")
    public final EnumC4170hX A08;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Determine if stall is from Audio for logging")
    public final boolean A09;
    public final boolean A0A;
    public volatile long A0B;
    public volatile long A0C;
    public volatile long A0D;

    public C29816x(Timeline timeline, long j, C4431mA c4431mA, EL el) {
        this(timeline, A0E, j, -9223372036854775807L, 1, false, c4431mA, el, A0E, j, j, j, EnumC4170hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to call base constructor")
    public C29816x(Timeline timeline, C4441mL c4441mL, long j, long j2, int i, boolean z, C4431mA c4431mA, EL el, C4441mL c4441mL2, long j3, long j4, long j5) {
        this(timeline, c4441mL, j, j2, i, z, c4431mA, el, c4441mL2, j3, j4, j5, EnumC4170hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to add new parameters")
    public C29816x(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) Timeline timeline, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) C4441mL c4441mL, long j, long j2, int i, boolean z, C4431mA c4431mA, EL el, C4441mL c4441mL2, long j3, long j4, long j5, EnumC4170hX enumC4170hX, boolean z2) {
        this.A03 = timeline;
        this.A05 = c4441mL;
        this.A02 = j;
        this.A01 = j2;
        this.A0C = j;
        this.A00 = i;
        this.A0A = z;
        this.A06 = c4431mA;
        this.A07 = el;
        this.A04 = c4441mL2;
        this.A0B = j3;
        this.A0D = j4;
        this.A0C = j5;
        this.A08 = enumC4170hX;
        this.A09 = z2;
    }

    public static void A00(C29816x c29816x, C29816x c29816x2) {
        c29816x2.A0C = c29816x.A0C;
        c29816x2.A0B = c29816x.A0B;
        c29816x2.A0D = c29816x.A0D;
    }

    public final C29816x A01(int i) {
        C29816x c29816x = new C29816x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c29816x);
        return c29816x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Stall Reason Logging in Hero")
    public final C29816x A02(int i, EnumC4170hX enumC4170hX, boolean z) {
        C29816x c29816x = new C29816x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, enumC4170hX, z);
        A00(this, c29816x);
        return c29816x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "To track Audio Stalls for Logging")
    public final C29816x A03(int i, boolean z) {
        C29816x c29816x = new C29816x(this.A03, this.A05, this.A02, this.A01, i, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, z);
        A00(this, c29816x);
        return c29816x;
    }

    public final C29816x A04(Timeline timeline) {
        C29816x c29816x = new C29816x(timeline, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c29816x);
        return c29816x;
    }

    public final C29816x A05(C4441mL c4441mL) {
        return new C29816x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, c4441mL, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
    }

    public final C29816x A06(C4441mL c4441mL, long j, long j2, long j3) {
        long j4 = j2;
        Timeline timeline = this.A03;
        if (!c4441mL.A00()) {
            j4 = -9223372036854775807L;
        }
        return new C29816x(timeline, c4441mL, j, j4, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, j3, j);
    }

    public final C29816x A07(C4431mA c4431mA, EL el) {
        C29816x c29816x = new C29816x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, c4431mA, el, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c29816x);
        return c29816x;
    }

    public final C29816x A08(boolean z) {
        C29816x c29816x = new C29816x(this.A03, this.A05, this.A02, this.A01, this.A00, z, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c29816x);
        return c29816x;
    }
}
