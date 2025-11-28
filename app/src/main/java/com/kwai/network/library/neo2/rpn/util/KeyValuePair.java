package com.kwai.network.library.neo2.rpn.util;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

@Keep
/* loaded from: classes6.dex */
public final class KeyValuePair {
    public final Object key;
    public final Object value;

    public KeyValuePair(Object obj, Object obj2) {
        this.key = obj;
        this.value = obj2;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof KeyValuePair) {
            KeyValuePair keyValuePair = (KeyValuePair) obj;
            if (Objects.equals(this.key, keyValuePair.key) && Objects.equals(this.value, keyValuePair.value)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.key;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.value;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        return this.key + ":" + this.value;
    }
}
