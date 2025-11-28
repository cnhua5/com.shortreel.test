package androidx.camera.camera2.impl;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;

/* renamed from: androidx.camera.camera2.impl.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes.dex */
public abstract /* synthetic */ class O0OOoO0OOo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m4254oOooOoOooO(Object obj) throws Exception {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            O0Oo0O0Oo0.m4255oOooOoOooO((ExecutorService) obj);
            return;
        }
        if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
            return;
        }
        if (obj instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) obj).release();
        } else if (obj instanceof MediaDrm) {
            ((MediaDrm) obj).release();
        } else {
            AbstractC1473O0oOOO0oOO.m4256oOooOoOooO(obj);
        }
    }
}
