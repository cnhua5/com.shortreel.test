package androidx.camera.core.impl;

import androidx.camera.core.CameraFilter;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class CameraFilters {
    public static final CameraFilter ANY = new CameraFilter() { // from class: androidx.camera.core.impl.O000oŠO000o͗Š
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            return CameraFilters.m4522oOooOoOooO(list);
        }
    };
    public static final CameraFilter NONE = new CameraFilter() { // from class: androidx.camera.core.impl.O00ooťO00ooӂť
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            return Collections.EMPTY_LIST;
        }
    };

    private CameraFilters() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ List m4522oOooOoOooO(List list) {
        return list;
    }
}
