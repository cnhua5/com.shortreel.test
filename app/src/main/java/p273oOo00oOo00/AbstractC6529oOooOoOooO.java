package p273oOo00oOo00;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: oOo00ǦoOo00ႎǦ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6529oOooOoOooO implements oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Set f18219O000oO000o = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "original_url", "modified_url", "image_color_space"));

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Map f18220oOOoooOOoo = new HashMap();

    @Override // com.facebook.fresco.middleware.HasExtraData
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo7400O0oO0O0oO0(Map map) {
        if (map == null) {
            return;
        }
        for (String str : f18219O000oO000o) {
            Object obj = map.get(str);
            if (obj != null) {
                this.f18220oOOoooOOoo.put(str, obj);
            }
        }
    }

    @Override // p273oOo00oOo00.O0Oo0O0Oo0, com.facebook.fresco.middleware.HasExtraData
    public Map getExtras() {
        return this.f18220oOOoooOOoo;
    }
}
