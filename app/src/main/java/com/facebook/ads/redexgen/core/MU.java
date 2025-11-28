package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* loaded from: assets/audience_network.dex */
public final class MU {
    public static MP A00;

    public final MP A00(final C3917dL c3917dL, AdPlacementType adPlacementType) {
        if (A00 != null) {
            return A00;
        }
        switch (adPlacementType) {
            case BANNER:
                return new C7L();
            case MEDIUM_RECTANGLE:
                if (U7.A1N(c3917dL)) {
                    return new C7K();
                }
                return new C7L();
            case INTERSTITIAL:
                return new C4218iS();
            case NATIVE:
                return new C4213iN(c3917dL);
            case NATIVE_BANNER:
                return new C4213iN(c3917dL) { // from class: com.facebook.ads.redexgen.X.7F
                    @Override // com.facebook.ads.redexgen.core.C4213iN, com.facebook.ads.redexgen.core.MP
                    public final AdPlacementType A8c() {
                        return AdPlacementType.NATIVE_BANNER;
                    }
                };
            case REWARDED_VIDEO:
                return new C7B();
            default:
                return null;
        }
    }
}
