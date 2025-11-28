package com.chartboost.sdk.impl;

import androidx.annotation.NonNull;
import com.chartboost.sdk.impl.o9;
import com.chartboost.sdk.privacy.model.CCPA;
import com.chartboost.sdk.privacy.model.COPPA;
import com.chartboost.sdk.privacy.model.DataUseConsent;
import com.chartboost.sdk.privacy.model.GDPR;
import com.chartboost.sdk.privacy.model.LGPD;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes4.dex */
public class l5 {
    public final p8 a;

    public l5(p8 p8Var) {
        this.a = p8Var;
    }

    public List<DataUseConsent> a(o9.b bVar) {
        HashMap<String, DataUseConsent> mapA = this.a.a();
        List<DataUseConsent> listA = a(mapA);
        ArrayList arrayList = new ArrayList();
        HashSet<String> hashSetB = b(bVar);
        if (hashSetB != null) {
            for (DataUseConsent dataUseConsent : listA) {
                if (a(hashSetB, dataUseConsent)) {
                    arrayList.add(dataUseConsent);
                }
            }
        } else {
            if (mapA.containsKey(CCPA.CCPA_STANDARD)) {
                arrayList.add(mapA.get(CCPA.CCPA_STANDARD));
            }
            if (mapA.containsKey(COPPA.COPPA_STANDARD)) {
                arrayList.add(mapA.get(COPPA.COPPA_STANDARD));
            }
            if (mapA.containsKey(LGPD.LGPD_STANDARD)) {
                arrayList.add(mapA.get(LGPD.LGPD_STANDARD));
            }
        }
        return arrayList;
    }

    public final HashSet<String> b(o9.b bVar) {
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    public final boolean a(@NonNull HashSet<String> hashSet, @NonNull DataUseConsent dataUseConsent) {
        if (hashSet.contains(dataUseConsent.getPrivacyStandardName())) {
            return true;
        }
        b7.b("DataUseConsent " + dataUseConsent.getPrivacyStandardName() + " is not whitelisted.", null);
        return false;
    }

    public final List<DataUseConsent> a(HashMap<String, DataUseConsent> map) {
        HashMap map2 = new HashMap(map);
        map2.remove(GDPR.GDPR_STANDARD);
        return new ArrayList(map2.values());
    }
}
