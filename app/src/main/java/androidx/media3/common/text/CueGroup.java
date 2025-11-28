package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.google.common.base.O0O0oO0O0o;
import com.google.common.collect.AbstractC5213OoooOooo;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class CueGroup {
    private static final AbstractC5213OoooOooo CUES_PRIORITY_COMPARATOR = AbstractC5213OoooOooo.m11062oOoOoOoO().m11064oOOoooOOoo(new O0O0oO0O0o() { // from class: androidx.media3.common.text.oOooOęoOooOၑę
        @Override // com.google.common.base.O0O0oO0O0o
        public final Object apply(Object obj) {
            return Integer.valueOf(((Cue) obj).zIndex);
        }
    });
    public static final CueGroup EMPTY_TIME_ZERO = new CueGroup(Oo00oOo00o.m10882O0oooO0ooo(), 0);
    private static final String FIELD_CUES = Util.intToStringMaxRadix(0);
    private static final String FIELD_PRESENTATION_TIME_US = Util.intToStringMaxRadix(1);
    public final Oo00oOo00o cues;
    public final long presentationTimeUs;

    public CueGroup(List<Cue> list, long j) {
        this.cues = Oo00oOo00o.m10889Oo0o0Oo0o0(CUES_PRIORITY_COMPARATOR, list);
        this.presentationTimeUs = j;
    }

    private static Oo00oOo00o filterOutBitmapCues(List<Cue> list) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).bitmap == null) {
                c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(list.get(i));
            }
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }

    public static CueGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUES);
        return new CueGroup(parcelableArrayList == null ? Oo00oOo00o.m10882O0oooO0ooo() : BundleCollectionUtil.fromBundleList(new C1991oOooooOooo(), parcelableArrayList), bundle.getLong(FIELD_PRESENTATION_TIME_US));
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(FIELD_CUES, BundleCollectionUtil.toBundleArrayList(filterOutBitmapCues(this.cues), new O0O0oO0O0o() { // from class: androidx.media3.common.text.oOoOŞoOoO๓Ş
            @Override // com.google.common.base.O0O0oO0O0o
            public final Object apply(Object obj) {
                return ((Cue) obj).toBinderBasedBundle();
            }
        }));
        bundle.putLong(FIELD_PRESENTATION_TIME_US, this.presentationTimeUs);
        return bundle;
    }
}
