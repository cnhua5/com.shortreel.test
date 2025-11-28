package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.pf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4627pf {
    public final InterfaceC4632pk A00;
    public final String A01;
    public final Collection<C4641pu> A02;
    public final Collection<C4641pu> A03;
    public final List<Rect> A04;

    public C4627pf(String str, InterfaceC4632pk interfaceC4632pk, List<Rect> rects, Collection<C4641pu> collection, Collection<C4641pu> collection2) {
        this.A01 = str;
        this.A00 = interfaceC4632pk;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
