package androidx.media3.common.util;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.common.base.O0O0oO0O0o;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class BundleCollectionUtil {
    private BundleCollectionUtil() {
    }

    public static HashMap<String, String> bundleToStringHashMap(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        if (bundle != Bundle.EMPTY) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    map.put(str, string);
                }
            }
        }
        return map;
    }

    public static AbstractC5188Oo0OoOo0Oo bundleToStringImmutableMap(Bundle bundle) {
        return bundle == Bundle.EMPTY ? AbstractC5188Oo0OoOo0Oo.m10902O0OooO0Ooo() : AbstractC5188Oo0OoOo0Oo.m10911oOoOoOoO(bundleToStringHashMap(bundle));
    }

    public static void ensureClassLoader(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) Util.castNonNull(BundleCollectionUtil.class.getClassLoader()));
        }
    }

    public static <T> Oo00oOo00o fromBundleList(O0O0oO0O0o o0O0oO0O0o, List<Bundle> list) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        for (int i = 0; i < list.size(); i++) {
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(o0O0oO0O0o.apply((Bundle) Assertions.checkNotNull(list.get(i))));
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }

    public static <T> SparseArray<T> fromBundleSparseArray(O0O0oO0O0o o0O0oO0O0o, SparseArray<Bundle> sparseArray) {
        ParcelableSparseArray parcelableSparseArray = (SparseArray<T>) new SparseArray(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            parcelableSparseArray.put(sparseArray.keyAt(i), o0O0oO0O0o.apply(sparseArray.valueAt(i)));
        }
        return parcelableSparseArray;
    }

    public static Bundle getBundleWithDefault(Bundle bundle, String str, Bundle bundle2) {
        Bundle bundle3 = bundle.getBundle(str);
        return bundle3 != null ? bundle3 : bundle2;
    }

    public static ArrayList<Integer> getIntegerArrayListWithDefault(Bundle bundle, String str, ArrayList<Integer> arrayList) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
        return integerArrayList != null ? integerArrayList : arrayList;
    }

    public static Bundle stringMapToBundle(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public static <T> ArrayList<Bundle> toBundleArrayList(Collection<T> collection, O0O0oO0O0o o0O0oO0O0o) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) o0O0oO0O0o.apply(it.next()));
        }
        return arrayList;
    }

    public static <T> Oo00oOo00o toBundleList(List<T> list, O0O0oO0O0o o0O0oO0O0o) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        for (int i = 0; i < list.size(); i++) {
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO((Bundle) o0O0oO0O0o.apply(list.get(i)));
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }

    public static <T> SparseArray<Bundle> toBundleSparseArray(SparseArray<T> sparseArray, O0O0oO0O0o o0O0oO0O0o) {
        SparseArray<Bundle> sparseArray2 = new SparseArray<>(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), (Bundle) o0O0oO0O0o.apply(sparseArray.valueAt(i)));
        }
        return sparseArray2;
    }
}
