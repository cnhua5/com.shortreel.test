package com.kwai.network.a;

import com.kwai.network.a.us;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class ct<K, T extends us> {
    public final HashMap<K, HashMap<String, ArrayList<T>>> a = new HashMap<>();

    public ct() {
    }

    public void a(K k, String str, T t) {
        HashMap<String, ArrayList<T>> map = this.a.get(k);
        if (map == null) {
            map = new HashMap<>();
            this.a.put(k, map);
        }
        ArrayList<T> arrayList = map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(str, arrayList);
        }
        arrayList.add(t);
    }

    public ct(ct<K, T> ctVar) {
        for (Map.Entry<K, HashMap<String, ArrayList<T>>> entry : ctVar.a.entrySet()) {
            HashMap<String, ArrayList<T>> map = new HashMap<>();
            for (Map.Entry<String, ArrayList<T>> entry2 : entry.getValue().entrySet()) {
                map.put(entry2.getKey(), new ArrayList<>(entry2.getValue()));
            }
            this.a.put(entry.getKey(), map);
        }
    }
}
