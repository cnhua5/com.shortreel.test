package com.ss.ttvideoengine;

import com.ss.ttm.player.TraitObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class TraitObjectManager {
    private Map<Integer, TraitObject> mTraitObjects = new HashMap();

    public TraitObject get(int i) {
        return this.mTraitObjects.get(Integer.valueOf(i));
    }

    public Map<Integer, TraitObject> getAll() {
        return new HashMap(this.mTraitObjects);
    }

    public void put(int i, TraitObject traitObject) {
        synchronized (this) {
            try {
                TraitObject traitObject2 = this.mTraitObjects.get(Integer.valueOf(i));
                if (traitObject2 == null && traitObject == null) {
                    return;
                }
                if (traitObject2 != traitObject && (traitObject2 == null || !traitObject2.sameAs(traitObject))) {
                    this.mTraitObjects.put(Integer.valueOf(i), traitObject);
                    if (traitObject2 != null) {
                        traitObject2.release();
                    }
                }
            } finally {
            }
        }
    }

    public int remove(int i) {
        synchronized (this) {
            try {
                TraitObject traitObject = this.mTraitObjects.get(Integer.valueOf(i));
                if (traitObject == null) {
                    return -1;
                }
                this.mTraitObjects.remove(Integer.valueOf(i));
                traitObject.release();
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAll() {
        if (this.mTraitObjects.size() <= 0) {
            return;
        }
        HashMap map = new HashMap();
        synchronized (this) {
            map.putAll(this.mTraitObjects);
            this.mTraitObjects.clear();
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((TraitObject) ((Map.Entry) it.next()).getValue()).release();
        }
    }
}
