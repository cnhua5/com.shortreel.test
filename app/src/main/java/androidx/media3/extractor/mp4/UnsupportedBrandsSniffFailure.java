package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;
import com.google.common.primitives.O000oO000o;

@UnstableApi
/* loaded from: classes3.dex */
public final class UnsupportedBrandsSniffFailure implements SniffFailure {
    public final O000oO000o compatibleBrands;
    public final int majorBrand;

    public UnsupportedBrandsSniffFailure(int i, @Nullable int[] iArr) {
        this.majorBrand = i;
        this.compatibleBrands = iArr != null ? O000oO000o.m11161oOooOoOooO(iArr) : O000oO000o.m11160O00ooO00oo();
    }
}
