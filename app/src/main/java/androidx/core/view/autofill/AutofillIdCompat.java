package androidx.core.view.autofill;

import android.view.autofill.AutofillId;
import p000O000oO000o.oOooOoOooO;

/* loaded from: classes.dex */
public class AutofillIdCompat {
    private final Object mWrappedObj;

    private AutofillIdCompat(AutofillId autofillId) {
        this.mWrappedObj = autofillId;
    }

    public static AutofillIdCompat toAutofillIdCompat(AutofillId autofillId) {
        return new AutofillIdCompat(autofillId);
    }

    public AutofillId toAutofillId() {
        return oOooOoOooO.m0oOooOoOooO(this.mWrappedObj);
    }
}
